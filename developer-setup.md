# Developer Setup

## IntelliJ IDEA Code Formatting (Spotless / Eclipse JDT)

This project uses Spotless (`spotless-maven-plugin`) with the Eclipse JDT formatter profile defined in [
`eclipse-java-aosp-style.xml`](eclipse-java-aosp-style.xml). To ensure `Ctrl+Alt+L` (**Reformat Code**) in IntelliJ IDEA
produces the exact same output as Maven's `spotless:check`:

1. Open **Settings** (`Ctrl+Alt+S`) → **Plugins** → **Marketplace**.
2. Search for and install **Adapter for Eclipse Code Formatter**, then restart the IDE if prompted.
3. Open **Settings** → **Other Settings → Adapter for Eclipse Code Formatter**.
4. Enable **Use the Eclipse code formatter**.
5. Under **Java formatter config**:
    - Set **Eclipse Java Formatter config file** to `eclipse-java-aosp-style.xml` in the project root.
    - Select the **`GoogleAOSPStyle`** profile (if prompted).
6. *(Optional)* Configure IntelliJ's **Optimize Imports** (`Ctrl+Alt+O`) to match Spotless (`<order>\#,</order>` in
   `pom.xml`):
    - Go to **Settings** → **Editor → Code Style → Java → Imports**.
    - Set **Class count to use import with `*`** and **Names count to use static import with `*`** to `999`.
    - Under **Import Layout**, configure:
        1. `import static all other imports`
        2. `<blank line>`
        3. `import all other imports`

## Verifying and Applying Formatting via Maven

Run Spotless manually from the command line:

```bash
# Check formatting (also runs automatically during the Maven validate phase)
./mvnw spotless:check

# Auto-format all Java source files
./mvnw spotless:apply
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spotless:check
.\mvnw.cmd spotless:apply
```

## Git Blame Setup

IntelliJ and GitHub's diff recognize .git-blame-ignore-revs automatically.

If you want to skip the initial repository-wide formatting commit when running `git blame` in console locally use below
command:

```bash
git config blame.ignoreRevsFile .git-blame-ignore-revs
```
