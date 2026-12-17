// Toàn bộ biểu đồ viết dạng DỮ LIỆU: node (kind = màu), edge, hướng layout. G6Diagram.vue biến thành đồ thị G6.
// kind: main (cam) | blue | green | red | purple | gray
export type Kind = 'main' | 'blue' | 'green' | 'red' | 'purple' | 'gray'
export interface DNode { id: string; label: string; kind: Kind; shape?: 'ellipse' | 'rect'; w?: number; x?: number; y?: number }
export interface DEdge { s: string; t: string; label?: string; kind?: Kind; dashed?: boolean }
export interface DiagramSpec { dir?: 'LR' | 'RL' | 'TB' | 'BT'; height?: number; interactive?: boolean; nodes: DNode[]; edges: DEdge[] }
const n = (id: string, label: string, kind: Kind = 'gray', extra: Partial<DNode> = {}): DNode => ({ id, label, kind, ...extra })
const e = (s: string, t: string, label = '', extra: Partial<DEdge> = {}): DEdge => ({ s, t, label, ...extra })

export const diagrams: Record<string, DiagramSpec> = {
  /* ───────── Chương 1 ───────── */
  'java-flow': {
    dir: 'LR', height: 190,
    nodes: [
      n('src', 'Hello.java\n(mã nguồn)', 'blue'),
      n('javac', 'javac\n(trình biên dịch)', 'main'),
      n('class', 'Hello.class\n(bytecode)', 'purple'),
      n('jvm', 'JVM\n(máy ảo Java)', 'main'),
      n('win', 'Windows', 'green'),
      n('mac', 'macOS', 'green'),
      n('lin', 'Linux', 'green'),
    ],
    edges: [e('src', 'javac', 'biên dịch'), e('javac', 'class'), e('class', 'jvm', 'nạp'), e('jvm', 'win'), e('jvm', 'mac'), e('jvm', 'lin')],
  },
  'type-cast': {
    dir: 'LR', height: 230,
    nodes: [
      n('byte', 'byte\n8 bit', 'blue'),
      n('short', 'short\n16 bit', 'blue'),
      n('char', 'char\n16 bit', 'purple'),
      n('int', 'int\n32 bit', 'main'),
      n('long', 'long\n64 bit', 'blue'),
      n('float', 'float\n32 bit', 'green'),
      n('double', 'double\n64 bit', 'green'),
    ],
    edges: [e('byte', 'short'), e('short', 'int'), e('char', 'int'), e('int', 'long'), e('long', 'float'), e('float', 'double')],
  },

  /* ───────── Chương 2 ───────── */
  'xep-loai-flow': {
    dir: 'TB', height: 470,
    nodes: [
      n('start', 'diem', 'blue', { shape: 'ellipse' }),
      n('c0', 'diem < 0 hoặc > 10 ?', 'main'),
      n('c8', 'diem >= 8 ?', 'main'),
      n('c65', 'diem >= 6.5 ?', 'main'),
      n('c5', 'diem >= 5 ?', 'main'),
      n('bad', '"KHONG HOP LE"', 'red'),
      n('gioi', '"GIOI"', 'green'),
      n('kha', '"KHA"', 'green'),
      n('tb', '"TRUNG BINH"', 'green'),
      n('yeu', '"YEU"', 'red'),
    ],
    edges: [
      e('start', 'c0'), e('c0', 'bad', 'đúng'), e('c0', 'c8', 'sai'),
      e('c8', 'gioi', 'đúng'), e('c8', 'c65', 'sai'),
      e('c65', 'kha', 'đúng'), e('c65', 'c5', 'sai'),
      e('c5', 'tb', 'đúng'), e('c5', 'yeu', 'sai'),
    ],
  },

  /* ───────── Chương 3 ───────── */
  'for-flow': {
    dir: 'TB', height: 400,
    nodes: [
      n('init', 'int i = 1', 'blue', { shape: 'ellipse' }),
      n('cond', 'i <= n ?', 'main'),
      n('body', 'Thân vòng lặp\ntong += i', 'green'),
      n('upd', 'i++', 'purple'),
      n('end', 'Thoát vòng lặp', 'red', { shape: 'ellipse' }),
    ],
    edges: [e('init', 'cond', '① 1 lần'), e('cond', 'body', '② đúng'), e('body', 'upd', '③'), e('upd', 'cond', '④ quay lại', { dashed: true }), e('cond', 'end', 'sai')],
  },

  /* ───────── Chương 4 ───────── */
  'ref-memory': {
    dir: 'LR', height: 300,
    nodes: [
      n('a', 'int[] a', 'blue'),
      n('b', 'int[] b = a', 'blue'),
      n('arr', 'Heap:  [3, 9, 2]\n(1 mảng duy nhất)', 'main'),
      n('s1', 'String s1', 'blue'),
      n('s2', 'String s2', 'blue'),
      n('lit', 'String pool: "Hello"', 'purple'),
      n('s3', 'String s3 = new String(...)', 'blue'),
      n('obj', 'Heap: "Hello"\n(đối tượng khác)', 'red'),
    ],
    edges: [e('a', 'arr', 'trỏ tới'), e('b', 'arr', 'trỏ tới'), e('s1', 'lit'), e('s2', 'lit'), e('s3', 'obj')],
  },

  /* ───────── Chương 5 ───────── */
  'call-stack': {
    dir: 'TB', height: 470,
    nodes: [
      n('c1', 'ucln(12, 18)', 'blue'),
      n('c2', 'ucln(18, 12)', 'blue'),
      n('c3', 'ucln(12, 6)', 'blue'),
      n('c4', 'ucln(6, 0)\nb == 0 → return 6', 'green'),
    ],
    edges: [
      e('c1', 'c2', 'gọi: ucln(b, a%b)'), e('c2', 'c3', 'gọi'), e('c3', 'c4', 'gọi (điều kiện dừng)'),
      e('c4', 'c3', 'trả 6', { dashed: true, kind: 'green' }),
    ],
  },

  /* ───────── Chương 6 ───────── */
  'class-object': {
    dir: 'LR', height: 270,
    nodes: [
      n('cls', 'class SinhVien\n- ten : String\n- diemToan : double\n+ diemTrungBinh()', 'main', { w: 200 }),
      n('o1', 'sv1\nten = "An"\ntoan = 8', 'green'),
      n('o2', 'sv2\nten = "Binh"\ntoan = 10', 'green'),
      n('o3', 'sv3\nten = "Chi"\ntoan = 5', 'green'),
    ],
    edges: [e('cls', 'o1', 'new SinhVien(...)'), e('cls', 'o2', 'new'), e('cls', 'o3', 'new')],
  },

  /* ───────── Chương 7 ───────── */
  inheritance: {
    dir: 'BT', height: 340,
    nodes: [
      n('hh', '«abstract»\nHinhHoc', 'main'),
      n('tron', 'HinhTron', 'blue'),
      n('cn', 'HinhChuNhat', 'blue'),
      n('gg', '«interface»\nGiamGia', 'purple'),
      n('pt', 'GiamPhanTram', 'green'),
      n('tm', 'GiamTienMat', 'green'),
    ],
    edges: [
      e('tron', 'hh', 'extends'), e('cn', 'hh', 'extends'),
      e('pt', 'gg', 'implements', { dashed: true }), e('tm', 'gg', 'implements', { dashed: true }),
    ],
  },

  /* ───────── Chương 8 ───────── */
  collections: {
    dir: 'LR', height: 560,
    nodes: [
      n('coll', 'Collection', 'main'),
      n('list', 'List\n(có thứ tự)', 'blue'),
      n('set', 'Set\n(không trùng)', 'blue'),
      n('queue', 'Queue / Deque', 'blue'),
      n('al', 'ArrayList', 'green'),
      n('ll', 'LinkedList', 'green'),
      n('hs', 'HashSet', 'green'),
      n('lhs', 'LinkedHashSet', 'green'),
      n('ts', 'TreeSet', 'green'),
      n('ad', 'ArrayDeque', 'green'),
      n('map', 'Map<K, V>\n(khóa → giá trị)', 'purple'),
      n('hm', 'HashMap', 'green'),
      n('lhm', 'LinkedHashMap', 'green'),
      n('tm', 'TreeMap', 'green'),
    ],
    edges: [
      e('coll', 'list'), e('coll', 'set'), e('coll', 'queue'),
      e('list', 'al'), e('list', 'll'), e('set', 'hs'), e('set', 'lhs'), e('set', 'ts'), e('queue', 'ad'),
      e('map', 'hm'), e('map', 'lhm'), e('map', 'tm'),
    ],
  },

  /* ───────── Chương 9 ───────── */
  'exception-tree': {
    dir: 'LR', height: 400,
    nodes: [
      n('th', 'Throwable', 'main'),
      n('err', 'Error\n(lỗi hệ thống)', 'red'),
      n('ex', 'Exception', 'blue'),
      n('io', 'IOException\n(checked)', 'purple'),
      n('rt', 'RuntimeException\n(unchecked)', 'green'),
      n('npe', 'NullPointerException', 'gray'),
      n('iae', 'IllegalArgumentException', 'gray'),
      n('nfe', 'NumberFormatException', 'gray'),
      n('aioobe', 'ArrayIndexOutOfBounds\nException', 'gray'),
      n('ae', 'ArithmeticException', 'gray'),
      n('oom', 'OutOfMemoryError', 'gray'),
    ],
    edges: [
      e('th', 'err'), e('th', 'ex'), e('err', 'oom'), e('ex', 'io'), e('ex', 'rt'),
      e('rt', 'npe'), e('rt', 'iae'), e('iae', 'nfe'), e('rt', 'aioobe'), e('rt', 'ae'),
    ],
  },
  'try-flow': {
    dir: 'LR', height: 250,
    nodes: [
      n('try', 'try { ... }', 'blue'),
      n('catch', 'catch (Exception e)\nxử lý lỗi', 'red'),
      n('fin', 'finally { ... }\nLUÔN chạy', 'main'),
      n('next', 'Code phía sau', 'green'),
    ],
    edges: [e('try', 'fin', 'không lỗi'), e('try', 'catch', 'có lỗi'), e('catch', 'fin'), e('fin', 'next')],
  },

  /* ───────── Chương 10 ───────── */
  'stream-pipeline': {
    dir: 'LR', height: 190,
    nodes: [
      n('src', 'List<Integer>\n[1,2,3,4]', 'blue'),
      n('stream', '.stream()', 'purple'),
      n('filter', '.filter(n -> n%2==0)\n[2,4]', 'main'),
      n('map', '.mapToInt(n -> n*n)\n[4,16]', 'main'),
      n('sum', '.sum()\n= 20', 'green'),
    ],
    edges: [e('src', 'stream'), e('stream', 'filter', 'trung gian'), e('filter', 'map', 'trung gian'), e('map', 'sum', 'kết thúc')],
  },

  /* ───────── Chương 11 ───────── */
  'tc-architecture': {
    dir: 'LR', height: 270,
    nodes: [
      n('test', 'Ch11QuanLyTestCaseChay\n(main in kết quả)', 'purple'),
      n('ql', 'QuanLy\nthem / timTheoId\nlocTheoStatus / baoCao', 'main', { w: 200 }),
      n('tc', 'TestCase\nid, ten, status', 'blue'),
      n('st', '«enum» Status\nPASS | FAIL | SKIP', 'green'),
    ],
    edges: [e('test', 'ql', 'gọi & kiểm tra'), e('ql', 'tc', 'List<TestCase>'), e('tc', 'st', 'có')],
  },

  /* ───────── Chương 12 ───────── */
  'comparable-sort': {
    dir: 'LR', height: 250,
    nodes: [
      n('lst', 'List<HocSinh>\n(chưa sắp xếp)', 'blue'),
      n('cmp', 'Comparable\ncompareTo(khac)\n(thứ tự TỰ NHIÊN, nằm trong class)', 'main', { w: 210 }),
      n('cmpr', 'Comparator\ncompare(a, b)\n(thứ tự TÙY CHỌN, truyền từ ngoài)', 'purple', { w: 210 }),
      n('sort', 'sort(...)', 'green'),
      n('out', 'List đã sắp xếp', 'green'),
    ],
    edges: [e('lst', 'sort'), e('cmp', 'sort', 'sort() không đối số'), e('cmpr', 'sort', 'sort(comparator)'), e('sort', 'out')],
  },
  'inner-classes': {
    dir: 'TB', height: 300,
    nodes: [
      n('out', 'class Ngoai', 'main'),
      n('sn', 'static nested\nđộc lập, không cần object Ngoai', 'blue', { w: 210 }),
      n('in', 'inner class\ngiữ tham chiếu tới object Ngoai', 'green', { w: 210 }),
      n('loc', 'local class\nkhai báo trong method', 'gray', { w: 200 }),
      n('anon', 'anonymous class\nnew Interface() { ... }', 'purple', { w: 210 }),
    ],
    edges: [e('out', 'sn'), e('out', 'in'), e('out', 'loc'), e('out', 'anon')],
  },

  /* ───────── Chương 13 ───────── */
  'regex-anatomy': {
    dir: 'LR', height: 190,
    nodes: [
      n('a', '[\\w.+-]+\nphần trước @', 'blue', { w: 150 }),
      n('b', '@', 'main', { w: 70 }),
      n('c', '[\\w-]+\ntên miền', 'green', { w: 140 }),
      n('d', '(\\.[\\w-]+)+\nít nhất một ".đuôi"', 'purple', { w: 190 }),
    ],
    edges: [e('a', 'b'), e('b', 'c'), e('c', 'd')],
  },

  /* ───────── Chương 14 ───────── */
  'io-json-flow': {
    dir: 'LR', height: 260,
    nodes: [
      n('file', 'users.json\nusers.csv\n(file trên đĩa)', 'blue'),
      n('files', 'Files.readString\nFiles.readAllLines', 'main'),
      n('jack', 'ObjectMapper\n(Jackson)', 'purple'),
      n('obj', 'record / Map\n(object Java)', 'green'),
      n('test', 'Test case\nassertEquals(...)', 'green'),
    ],
    edges: [e('file', 'files', 'đọc'), e('files', 'jack', 'chuỗi JSON'), e('jack', 'obj', 'readValue'), e('obj', 'test', 'dùng'), e('obj', 'jack', 'writeValueAsString', { dashed: true })],
  },

  /* ───────── Chương 15 ───────── */
  'sealed-hierarchy': {
    dir: 'BT', height: 280,
    nodes: [
      n('hd', '«sealed interface»\nHinhDang\npermits Tron, ChuNhat, TamGiac', 'main', { w: 230 }),
      n('t', 'record Tron', 'blue'),
      n('c', 'record ChuNhat', 'blue'),
      n('g', 'record TamGiac', 'blue'),
    ],
    edges: [e('t', 'hd', 'implements', { dashed: true }), e('c', 'hd', 'implements', { dashed: true }), e('g', 'hd', 'implements', { dashed: true })],
  },
  'virtual-threads': {
    dir: 'TB', height: 340,
    nodes: [
      n('v1', 'virtual 1', 'green'), n('v2', 'virtual 2', 'green'), n('v3', 'virtual 3', 'green'), n('vn', '... hàng nghìn', 'green'),
      n('jvm', 'JVM scheduler\n(chia việc)', 'main'),
      n('p1', 'platform thread 1', 'blue'), n('p2', 'platform thread 2', 'blue'),
      n('os', 'Hệ điều hành\n(vài luồng thật)', 'gray'),
    ],
    edges: [e('v1', 'jvm'), e('v2', 'jvm'), e('v3', 'jvm'), e('vn', 'jvm'), e('jvm', 'p1'), e('jvm', 'p2'), e('p1', 'os'), e('p2', 'os')],
  },

  /* ───────── Trang tham khảo ───────── */
  'build-pipelines': {
    dir: 'LR', height: 330,
    nodes: [
      n('ts', 'app.ts', 'blue'), n('tsc', 'tsc / esbuild\n(XÓA kiểu)', 'main'), n('js', 'app.js', 'blue'), n('node', 'Node.js / trình duyệt\n(V8)', 'green'),
      n('jv', 'App.java', 'purple'), n('javac', 'javac\n(GIỮ kiểu)', 'main'), n('cls', 'App.class\n(bytecode)', 'purple'), n('jvm', 'JVM', 'green'),
    ],
    edges: [e('ts', 'tsc'), e('tsc', 'js'), e('js', 'node'), e('jv', 'javac'), e('javac', 'cls'), e('cls', 'jvm')],
  },
  'release-timeline': {
    dir: 'LR', height: 190,
    nodes: [
      n('j8', 'Java 8 (2014)\nlambda, Stream', 'gray', { w: 170 }),
      n('j11', 'Java 11 (2018)\nvar, HttpClient', 'blue', { w: 170 }),
      n('j17', 'Java 17 (2021)\nrecord, sealed', 'blue', { w: 170 }),
      n('j21', 'Java 21 (2023)\nswitch pattern\nvirtual thread', 'main', { w: 170 }),
      n('j25', 'Java 25 (2025)\nLTS mới hơn', 'green', { w: 170 }),
    ],
    edges: [e('j8', 'j11'), e('j11', 'j17'), e('j17', 'j21'), e('j21', 'j25')],
  },

  /* ───────── M2 · XPath rút gọn ───────── */
  'xpath-axes-map': {
    height: 500,
    nodes: [
      n('anc', 'ancestor::\n(ông, cụ... không có viết tắt)', 'purple', { x: 330, y: 30, w: 230 }),
      n('par', 'parent::   viết tắt ..', 'blue', { x: 330, y: 135, w: 200 }),
      n('prev', 'preceding-sibling::\n(anh em đứng trước)', 'gray', { x: 90, y: 240, w: 175 }),
      n('self', 'self::   viết tắt .\n(node đang đứng)', 'main', { x: 330, y: 240, w: 180 }),
      n('next', 'following-sibling::\n(anh em đứng sau)', 'gray', { x: 570, y: 240, w: 175 }),
      n('child', 'child::   viết tắt / (bỏ trục)', 'green', { x: 330, y: 345, w: 220 }),
      n('desc', 'descendant::\n// = /descendant-or-self::node()/', 'green', { x: 330, y: 450, w: 260 }),
    ],
    edges: [
      e('par', 'anc', 'lên tiếp'), e('self', 'par', 'lên 1'), e('self', 'prev', 'ngang'), e('self', 'next', 'ngang'),
      e('self', 'child', 'xuống 1'), e('child', 'desc', 'xuống tiếp'),
    ],
  },
  'xpath-dom-container': {
    dir: 'TB', height: 300,
    nodes: [
      n('c', 'div#container', 'blue'),
      n('u', 'input[name=username]', 'green'),
      n('g', 'div#password-group\n(context node)', 'main'),
      n('b', 'button "Login"', 'gray'),
      n('p', 'input[name=password]', 'green'),
    ],
    edges: [e('c', 'u', 'con'), e('c', 'g', 'con'), e('c', 'b', 'con'), e('g', 'p', 'con')],
  },
  'xpath-div1-vs-paren': {
    dir: 'TB', height: 260,
    nodes: [
      n('doc', 'body', 'gray'),
      n('s1', 'section 1', 'blue'),
      n('s2', 'section 2', 'blue'),
      n('a', 'div A\n//div[1] ✔  (//div)[1] ✔', 'main', { w: 190 }),
      n('b', 'div B', 'gray'),
      n('c', 'div C\n//div[1] ✔', 'green', { w: 150 }),
      n('d', 'div D', 'gray'),
    ],
    edges: [e('doc', 's1'), e('doc', 's2'), e('s1', 'a', 'con thứ 1'), e('s1', 'b', 'con thứ 2'), e('s2', 'c', 'con thứ 1'), e('s2', 'd', 'con thứ 2')],
  },

  /* ───────── Trang chủ ───────── */
  roadmap: {
    dir: 'LR', height: 360, interactive: true,
    nodes: [], edges: [], // sinh động từ danh sách chương (xem HomeView)
  },
}
