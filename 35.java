import os

repo_path = "/path/to/your/repo"
branch_name = "new-feature"

os.chdir(repo_path)
os.system(f"git checkout -b {branch_name}")

print(f"✅ {branch_name} branch yaratildi va unga o'tildi!")
