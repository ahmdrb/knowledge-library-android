import os

# 1. Update the AndroidManifest.xml (Home Screen Name)
manifest_path = os.path.expanduser("~/sdk-tools/knowledge-library/app/src/main/AndroidManifest.xml")
with open(manifest_path, "r") as f:
    manifest = f.read()
manifest = manifest.replace('android:label="Synapse"', 'android:label="Knowledge Library"')
with open(manifest_path, "w") as f:
    f.write(manifest)

# 2. Update the MainActivity.kt (In-App Title)
main_act_path = os.path.expanduser("~/sdk-tools/knowledge-library/app/src/main/java/com/knowledge/library/MainActivity.kt")
with open(main_act_path, "r") as f:
    main_act = f.read()
main_act = main_act.replace('"Synapse"', '"Knowledge Library"')
with open(main_act_path, "w") as f:
    f.write(main_act)

print("✅ Success! App renamed back to Knowledge Library.")
