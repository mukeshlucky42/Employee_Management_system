# Git and GitHub workflow (perform these steps yourself)

The assessment asks for a local Git repository, feature branches, regular commits, a GitHub repository, and at least one Pull Request merged into `main`.

## A. Create the local repository

Open a terminal in the extracted project folder:

```bash
git init
git branch -M main
git status
git add .
git commit -m "chore: add Java employee management project"
```

If Git asks for your identity, configure the name and email you use on GitHub:

```bash
git config --global user.name "Your Name"
git config --global user.email "YOUR_GITHUB_EMAIL"
```

Then repeat the commit if it did not complete.

## B. Make genuine feature branches and commits

The project source already contains the working features. To demonstrate a truthful branch-based workflow from this completed baseline, make a small, useful documentation improvement on each branch and commit it. Do not create empty or fake commits.

### Employee registration documentation

```bash
git switch -c feature/employee-registration
```

Edit `docs/TEST_CHECKLIST.md` to add an extra registration test you actually performed, then:

```bash
git add docs/TEST_CHECKLIST.md
git commit -m "test: document employee registration checks"
```

### Employee listing documentation

```bash
git switch main
git switch -c feature/employee-listing
```

Add a note to `docs/TEST_CHECKLIST.md` describing how you checked the employee list, then:

```bash
git add docs/TEST_CHECKLIST.md
git commit -m "docs: record employee listing verification"
```

### Update and delete documentation

```bash
git switch main
git switch -c feature/employee-maintenance
```

Add the results of your real update and delete tests to `docs/TEST_CHECKLIST.md`, then:

```bash
git add docs/TEST_CHECKLIST.md
git commit -m "test: document employee update and delete checks"
```

These branches demonstrate isolated, reviewable documentation/test-evidence changes. The Java implementation itself is included in the initial baseline commit.

## C. Create a GitHub repository and push

1. Sign in to GitHub and choose **New repository**.
2. Name it `employee-management-system-java`.
3. Choose Public if your course requires reviewers to access it; otherwise follow your course's privacy instructions.
4. Do not initialize it with another README or `.gitignore` because these files are already in this project.
5. Copy the repository HTTPS URL.

Then connect and push:

```bash
git switch main
git remote add origin https://github.com/YOUR-USERNAME/employee-management-system-java.git
git push -u origin main
git push -u origin feature/employee-registration
git push -u origin feature/employee-listing
git push -u origin feature/employee-maintenance
```

Replace the example URL with your own repository URL.

## D. Open and merge a Pull Request

1. Open your repository on GitHub.
2. Select **Pull requests** → **New pull request**.
3. Set base to `main` and compare to `feature/employee-registration`.
4. Review the changed file, then create the Pull Request.
5. Add a clear title and description, for example:
   - Title: `Add employee registration test evidence`
   - Description: `Documents the manual checks performed for employee registration.`
6. Select **Merge pull request**, confirm the merge, and verify that it appears in `main`.
7. Repeat for other feature branches if you want to demonstrate all of them.

If GitHub reports a conflict because branches edited the same checklist, resolve it in GitHub or locally before merging. A simpler alternative is to make a separate uniquely named evidence file on each branch instead of editing the same checklist.

## E. Verify and capture evidence

Run:

```bash
git status
git branch -a
git log --oneline --graph --decorate --all
git remote -v
```

Capture screenshots showing:
- The application running and its menu.
- Registration and employee listing.
- Update and delete results.
- `git branch -a`.
- `git log --oneline --graph --decorate --all`.
- GitHub repository main page.
- The Pull Request marked **Merged**.

Only submit screenshots and URLs from actions you actually completed.
