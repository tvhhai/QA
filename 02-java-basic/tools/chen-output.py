"""Chèn output thật của các ViDuNN vào tài liệu web (qa-study-hub).

Cách dùng:  python tools/chen-output.py <thu-muc-chua-ViDuNN.txt>
Mỗi file ViDuNN.txt là output khi chạy javabasic.vidu.ViDuNN; dòng "── Ví dụ chNN#k: ... ──"
đánh dấu output của ví dụ thứ k (khối ```java thứ k) trong chương chNN.
Chạy lại nhiều lần vẫn an toàn: khối ```output cũ được thay bằng bản mới.
"""
import re
import sys
from pathlib import Path

nguon = Path(sys.argv[1])
chuong = Path(__file__).resolve().parent.parent.parent / 'qa-study-hub/src/content/chapters'
MARK = re.compile(r'^── Ví dụ (ch\d+)#(\d+): .* ──$')

# Trong tài liệu, chú thích cuối dòng print ghi kết quả của lệnh đó.
# Giữ khối riêng khi thiếu kết quả hoặc ví dụ chỉ định nghĩa hàm/lớp.
def co_ket_qua_tai_cho(code):
    prints = [line for line in code.splitlines()
              if not line.lstrip().startswith('//')
              and re.search(r'\bSystem\.out\.print(?:ln|f)?\s*\(', line)]
    return bool(prints) and all(re.search(r';\s*//\s*\S', line) for line in prints)


outs = {}   # (ch, k) -> text
for f in sorted(nguon.glob('ViDu*.txt')):
    cur = None
    for line in f.read_text(encoding='utf-8').splitlines():
        m = MARK.match(line)
        if m:
            cur = (m.group(1), int(m.group(2)))
            outs[cur] = []
        elif cur is not None:
            outs[cur].append(line)
for k, v in outs.items():
    while v and v[-1] == '':
        v.pop()

tong = 0
for md in sorted(chuong.glob('ch*.md')):
    ch = md.stem
    raw = md.read_bytes().decode('utf-8')
    crlf = '\r\n' in raw
    t = raw.replace('\r\n', '\n')
    t = re.sub(r'\n```output\n.*?\n```\n', '\n', t, flags=re.S)   # bỏ khối output cũ
    out, pos, k = [], 0, 0
    for m in re.finditer(r'^```java\n.*?^```\n', t, flags=re.S | re.M):
        k += 1
        out.append(t[pos:m.end()])
        pos = m.end()
        if (ch, k) in outs and not co_ket_qua_tai_cho(m.group()):
            out.append('```output\n' + '\n'.join(outs[(ch, k)]) + '\n```\n')
            tong += 1
    out.append(t[pos:])
    t = ''.join(out)
    if crlf:
        t = t.replace('\n', '\r\n')
    md.write_bytes(t.encode('utf-8'))
print('da chen', tong, 'khoi output')
