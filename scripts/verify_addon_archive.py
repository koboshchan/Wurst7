"""Check the packaged Minecraft 26.2 addon API and record distributable hashes."""
import hashlib
import json
from pathlib import Path
from zipfile import ZipFile

libs = Path("build/libs")
jars = sorted(libs.glob("*.jar"))
runtime = [p for p in jars if not p.name.endswith("-sources.jar")]
assert len(runtime) == 1, runtime
with ZipFile(runtime[0]) as archive:
    metadata = json.loads(archive.read("fabric.mod.json"))
    assert metadata["id"] == "wurst"
    assert metadata["version"].endswith("-MC26.2"), metadata["version"]
    for name in ("Addon", "AddonLoader", "HackAddon", "CommandAddon", "OtherFeatureAddon"):
        assert "net/wurstclient/addon/" + name + ".class" in archive.namelist(), name
    assert "META-INF/services/net.wurstclient.addon.Addon" in archive.namelist()
hashes = "".join(hashlib.sha256(p.read_bytes()).hexdigest() + "  " + p.name + "\n" for p in jars)
(libs / "SHA256SUMS").write_text(hashes)
print(hashes, end="")
print("Minecraft 26.2 addon API archive verified.")
