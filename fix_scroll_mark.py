import os
path = os.path.expanduser("~/sdk-tools/knowledge-library/app/src/main/java/com/knowledge/library/MainActivity.kt")
with open(path, "r") as f: content = f.read()

# 1. Bring back the key wrapper to force UI updates
content = content.replace("run {", "key(refreshCounter) {")

# 2. Add listState right after snackbarHostState
if "val listState = rememberLazyListState()" not in content:
    content = content.replace("val snackbarHostState = remember { SnackbarHostState() }",
                              "val snackbarHostState = remember { SnackbarHostState() }\n    val listState = rememberLazyListState()")

# 3. Attach listState to the LazyColumns
content = content.replace("LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {",
                          "LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(8.dp)) {")
content = content.replace("LazyColumn {\n                        itemsIndexed",
                          "LazyColumn(state = listState) {\n                        itemsIndexed")

# 4. Add the missing import
if "import androidx.compose.foundation.lazy.rememberLazyListState" not in content:
    content = content.replace("import androidx.compose.foundation.lazy.itemsIndexed",
                              "import androidx.compose.foundation.lazy.itemsIndexed\nimport androidx.compose.foundation.lazy.rememberLazyListState")

with open(path, "w") as f: f.write(content)
print("✅ Success! Restored star updates and preserved scroll position.")
