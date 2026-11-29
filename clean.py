import os
path = os.path.expanduser("~/sdk-tools/knowledge-library/app/src/main/java/com/knowledge/library/MainActivity.kt")
with open(path, "r") as f:
    lines = f.readlines()

clean = []
last_tags = set()
for line in lines:
    s = line.strip()
    if s in ['@Composable', '@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)']:
        if s in last_tags:
            continue # Skip duplicate tag
        last_tags.add(s)
    elif s != '' and not s.startswith('//'):
        last_tags.clear() # Reset tracking when actual code starts
    clean.append(line)

with open(path, "w") as f:
    f.writelines(clean)
print("✅ Success! All duplicate annotations stripped.")
