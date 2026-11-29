import os
path = os.path.expanduser("~/sdk-tools/knowledge-library/app/src/main/java/com/knowledge/library/MainActivity.kt")
with open(path, "r") as f: content = f.read()

start = content.find("    if (showTransferDialog && selectedPkg != null) {")
if start != -1:
    # Find matching brace exactly
    brace_count = 0
    end = -1
    for i in range(start, len(content)):
        if content[i] == '{':
            brace_count += 1
        elif content[i] == '}':
            brace_count -= 1
            if brace_count == 0:
                end = i + 1
                break
                
    if end != -1:
        new_dialog = """    if (showTransferDialog && selectedPkg != null) {
        val currentTargetPkg = packages.find { it.id == transferTargetPkgId }
        val currentTargetPath = if (currentTargetPkg != null) {
            val p = mutableListOf<Node>(); var c = currentTargetPkg.nodes
            for (id in transferNodePathIds) { val f = c.find { it.id == id }; if (f != null) { p.add(f); c = f.nodes } else break }
            p
        } else emptyList()
        val currentTargetNodes = if (currentTargetPkg != null) { if (currentTargetPath.isEmpty()) currentTargetPkg.nodes else currentTargetPath.last().nodes } else mutableListOf()

        AlertDialog(
            onDismissRequest = { showTransferDialog = false },
            title = { Text(if (currentTargetPkg == null) "Transfer to Collection" else "Transfer to: ${currentTargetPkg.title}") },
            text = {
                Column {
                    OutlinedTextField(
                        value = transferSearchQuery, onValueChange = { transferSearchQuery = it },
                        label = { Text(if (currentTargetPkg == null) "Search Collections..." else "Search Concepts...") },
                        modifier = Modifier.fillMaxWidth(), singleLine = true
                    )
                    Spacer(Modifier.height(8.dp))

                    if (currentTargetPkg != null) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                            TextButton(onClick = { if (currentTargetPath.isNotEmpty()) transferNodePathIds = transferNodePathIds.dropLast(1) else transferTargetPkgId = null }) {
                                Text("← Back")
                            }
                            Spacer(Modifier.weight(1f))
                            Button(onClick = {
                                val extracted = mutableListOf<Node>()
                                fun extractNodes(nodes: MutableList<Node>, ids: Set<String>, ext: MutableList<Node>) {
                                    val it = nodes.iterator(); while (it.hasNext()) { val n = it.next(); if (ids.contains(n.id)) { ext.add(n); it.remove() } else { extractNodes(n.nodes, ids, ext) } }
                                }
                                packages.forEach { extractNodes(it.nodes, selectedNodeIds, extracted) }
                                currentTargetNodes.addAll(extracted); saveData(); showTransferDialog = false; selectionMode = false; selectedNodeIds = emptySet()
                                Toast.makeText(context, "Transferred to ${currentTargetPkg.title}!", Toast.LENGTH_SHORT).show()
                            }) { Text("Transfer Here") }
                        }
                        Divider()
                    }

                    LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) {
                        if (currentTargetPkg == null) {
                            val filteredPkgs = packages.filter { it.title.contains(transferSearchQuery, ignoreCase = true) }
                            items(filteredPkgs) { pkg ->
                                TextButton(onClick = { transferTargetPkgId = pkg.id; transferNodePathIds = emptyList() }, modifier = Modifier.fillMaxWidth()) {
                                    Text(pkg.title, modifier = Modifier.fillMaxWidth().padding(8.dp))
                                }
                            }
                        } else {
                            val filteredNodes = currentTargetNodes.filter { it.title.contains(transferSearchQuery, ignoreCase = true) }
                            items(filteredNodes) { node ->
                                TextButton(onClick = { transferNodePathIds = transferNodePathIds + node.id }, modifier = Modifier.fillMaxWidth()) {
                                    Text(node.title, modifier = Modifier.fillMaxWidth().padding(8.dp))
                                }
                            }
                        }
                    }
                }
            }, confirmButton = {}, dismissButton = { TextButton(onClick = { showTransferDialog = false }) { Text("Cancel") } }
        )
    }"""
        content = content[:start] + new_dialog + content[end:]
        print("✅ Success! Advanced Transfer Dialog fixed.")
    else:
        print("❌ Could not find the end of the block.")
else:
    print("❌ Could not find the start of the block.")

with open(path, "w") as f: f.write(content)
