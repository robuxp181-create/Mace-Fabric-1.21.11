# Publish MACE to GitHub

## 1. Create a repository
1. Sign in at https://github.com
2. Click **New repository**.
3. Set the repository name to `Mace-Fabric-1.21.11`.
4. Choose Public or Private.
5. Do not initialize it with a README (this project already has one).
6. Click **Create repository**.

## 2. Install Git
Install Git from https://git-scm.com/downloads. Open a terminal in the extracted project folder.

## 3. Initialize and push
Replace `YOUR-USERNAME` with your GitHub username:

```bash
git init
git add .
git commit -m "Initial MACE Fabric client for Minecraft 1.21.11"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/Mace-Fabric-1.21.11.git
git push -u origin main
```

GitHub may ask you to authenticate in a browser or with Git Credential Manager. Do not put a password or personal access token directly into source files.

## 4. Add a .gitignore
The project includes a `.gitignore` for Gradle build output and IDE files. Commit it with the rest of the project.

## 5. Build from a clone
```bash
git clone https://github.com/YOUR-USERNAME/Mace-Fabric-1.21.11.git
cd Mace-Fabric-1.21.11
gradle build
```

## 6. Update later
```bash
git add .
git commit -m "Describe your changes"
git push
```
