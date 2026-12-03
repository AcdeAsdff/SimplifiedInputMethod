import json
import re
from pathlib import Path

JSON_PATH = Path("emoticon_dict.json")      # 改成你的 JSON 文件路径
OUT_DIR = Path("output_emojis")      # 输出目录，每个 new_tags 生成一个 <tag>.txt


def sanitize_filename(name: str) -> str:
    # 清理文件名非法字符，避免生成 .txt 时报错
    cleaned = re.sub(r'[\\/:*?"<>|]+', "_", name.strip())
    return cleaned or "unnamed"


def collect_by_new_tags(json_path: Path, out_dir: Path) -> None:
    with json_path.open("r", encoding="utf-8") as f:
        data = json.load(f)

    # tag -> list of kaomoji（保序去重）
    grouped: dict[str, list[str]] = {}
    seen_per_tag: dict[str, set[str]] = {}

    for kaomoji, info in data.items():
        if not isinstance(info, dict):
            continue
        new_tags = info.get("new_tags") or []
        if not isinstance(new_tags, list):
            continue

        for tag in new_tags:
            if not isinstance(tag, str):
                continue
            tag = tag.strip()
            if not tag:
                continue

            if tag not in grouped:
                grouped[tag] = []
                seen_per_tag[tag] = set()

            if kaomoji not in seen_per_tag[tag]:
                seen_per_tag[tag].add(kaomoji)
                grouped[tag].append(kaomoji)

    out_dir.mkdir(parents=True, exist_ok=True)

    for tag, items in grouped.items():
        file_name = sanitize_filename(tag) + ".txt"
        out_file = out_dir / file_name
        # UTF-8 写入，每行一个，末尾带换行
        out_file.write_text("\n".join(items) + "\n", encoding="utf-8")

    print(f"Done. Generated {len(grouped)} .txt files in '{out_dir}'.")


if __name__ == "__main__":
    collect_by_new_tags(JSON_PATH, OUT_DIR)