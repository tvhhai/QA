#!/usr/bin/env bash
# Kiểm tra bộ bài: (1) bản khung (stub) phải ĐỎ, (2) bản đáp án (dap-an) phải XANH hết.
# Chạy từ thư mục 02-java-basic:  bash tools/verify.sh
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
TMP="$(mktemp -d)"
cp -r "$ROOT/pom.xml" "$ROOT/src" "$TMP/"
echo "== 1) Ban khung: ky vong test FAIL =="
(cd "$TMP" && mvn -B test 2>&1 | grep -E "Tests run:.*Fail|BUILD" | tail -2)
echo "== 2) Phu dap an vao src/main, ky vong test PASS het =="
for d in "$ROOT"/dap-an/ch*; do
  ch="$(basename "$d")"
  cp "$d"/*.java "$TMP/src/main/java/javabasic/$ch/"
done
(cd "$TMP" && mvn -B test 2>&1 | grep -E "Tests run:|BUILD|ERROR" | tail -15)
rm -rf "$TMP"
