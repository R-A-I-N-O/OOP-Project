// Start before you feel ready
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }
}
// Do what you can, with what you have, where you are

/* -----------------------------------------------------------------------------------
to git last update ---------> git pull origin main
to upload your code --------> git add .
                              git commit -m ("رسالة توضّح إيه اللي عدّلته")
                              git push
or just copy paste this in terminal

git add -A; $f = git diff --cached --name-only; if ($f) { $n = ($f | Split-Path -Leaf | Select-Object -First 3) -join ", "; git commit -m "Update: $n"; if ($LASTEXITCODE -eq 0) { git push } } else { Write-Host "No changes" }
*/
