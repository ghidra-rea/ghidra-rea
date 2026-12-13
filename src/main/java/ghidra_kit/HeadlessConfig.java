package ghidra_kit;

import java.util.ArrayList;
import java.util.List;

public final class HeadlessConfig {
    private HeadlessConfig() {}

    public static List<String> buildCommand(String projectDir, String projectName, String binaryPath, String postScript, boolean readOnly) {
        List<String> cmd = new ArrayList<>();
        cmd.add("analyzeHeadless");
        cmd.add(projectDir);
        cmd.add(projectName);
        cmd.add("-import");
        cmd.add(binaryPath);
        if (postScript != null && !postScript.isBlank()) {
            cmd.add("-postScript");
            cmd.add(postScript);
        }
        if (readOnly) {
            cmd.add("-readOnly");
        }
        return cmd;
    }

    public static void main(String[] args) {
        var cmd = buildCommand("./projects", "TriageLab", "./target.bin", "AuditImportsScript.java", true);
        System.out.println(String.join(" ", cmd));
    }
}
