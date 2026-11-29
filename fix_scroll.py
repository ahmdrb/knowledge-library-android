import os
path = os.path.expanduser("~/sdk-tools/knowledge-library/app/src/main/java/com/knowledge/library/MainActivity.kt")
with open(path, "r") as f: content = f.read()

# Replace the key(refreshCounter) wrapper with a simple run block to preserve scroll state
content = content.replace("key(refreshCounter) {", "run {")

with open(path, "w") as f: f.write(content)
print("✅ Success! Removed the scroll-resetting wrapper.")
