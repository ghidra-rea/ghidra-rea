# ghidra

Java (**JDK 25**) headless analyzer command builder and sample **GhidraScript** helpers for **Ghidra (`NationalSecurityAgency/ghidra`)**—supporting side-by-side Assembly Listing and C Decompiler inspection, Function Call Graphs, Program Tree section navigation, and hardened **Ghidra Server TLS** configurations across **Ghidra 12.2**.

<p align="center">
<img width="1000" height="386" alt="images1" src="https://github.com/user-attachments/assets/7a51b30a-fb8b-4b14-a9b3-5aeffafbd86d" />
<img width="1000" height="500" alt="images2" src="https://github.com/user-attachments/assets/80f8846f-a059-4758-9113-a11d516d3602" />


## Headless Analyzer & GhidraScript Kit (Java)

- **CLI Command Builder (`src/main/java/ghidra_kit/HeadlessConfig.java`)** — generates reproducible `analyzeHeadless` invocations with bounded JVM heap flags (`-Xmx8G`), pre/post-script hooks, and non-destructive read-only project mode.
- **Import & Function Signature Audit (`scripts/AuditImportsScript.java`)** — enumerates external imports and entry symbols for triage reports.
<img width="750" height="560" alt="images3" src="https://github.com/user-attachments/assets/1d08ec1a-18c0-4276-9b8b-2a9905d409e8" />
<img width="1020" height="630" alt="images4" src="https://github.com/user-attachments/assets/57957ad2-a233-4b4d-ad79-ef0dbeb2b9c7" />

```bash
analyzeHeadless ./projects LabProj -import ./sample.bin -postScript AuditImportsScript.java -readOnly
```

<p align="center">
<img width="1000" height="491" alt="images5" src="https://github.com/user-attachments/assets/8277aade-2fbf-409f-876f-718d5fdab2f7" />


## Multi-User TLS Server & CodeBrowser Customization

Enforced TLS server certificates (`configs/ghidra_12_server.properties`) and Hover/Popup Listing previews allow collaborative team reversing without sacrificing interactive speed on large binaries.


