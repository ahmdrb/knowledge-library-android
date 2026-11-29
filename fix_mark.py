import os
path = os.path.expanduser("~/sdk-tools/knowledge-library/app/src/main/java/com/knowledge/library/MainActivity.kt")
with open(path, "r") as f:
    content = f.read()

old_deepcopy = "fun deepCopy(node: Node): Node = Node(node.id, node.title, node.nodes.map { deepCopy(it) }.toMutableList())"
new_deepcopy = "fun deepCopy(node: Node): Node = Node(node.id, node.title, node.nodes.map { deepCopy(it) }.toMutableList(), node.isMarked)"

if old_deepcopy in content:
    content = content.replace(old_deepcopy, new_deepcopy)
    print("✅ Success! deepCopy function fixed.")
else:
    print("❌ Could not find the deepCopy function.")

with open(path, "w") as f:
    f.write(content)
