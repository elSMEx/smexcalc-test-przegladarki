#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
./gradlew -q --console=plain jvmTest jsNodeTest jsBrowserProductionWebpack
./gradlew -q --console=plain jvmVectors 2>/dev/null | grep -v '^Picked up' > build/jvm.txt
./gradlew -q --console=plain jsNodeProductionRun 2>/dev/null | grep -v '^Picked up' > build/node.txt
cp build/kotlin-webpack/js/productionExecutable/engine.js ../engine.js
python3 - <<'PY'
import json
lines = [l.strip() for l in open('build/jvm.txt') if l.strip()]
engine = lines[0].split('=', 1)[1]
rows = [l.split(';') for l in lines[1:]]
data = {"engine": engine, "source": "JVM", "rows": [[int(r[0]), r[1], r[2], r[3], r[4]] for r in rows]}
open('../vectors.js', 'w').write('window.SMEX_EXPECTED = ' + json.dumps(data) + ';\n')
PY
echo "JVM vs Node:"; diff build/jvm.txt build/node.txt || true
