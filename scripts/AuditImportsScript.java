// Minimal GhidraScript helper summarizing external function names to headless stdout.
import ghidra.app.script.GhidraScript;
import ghidra.program.model.symbol.Symbol;
import ghidra.program.model.symbol.SymbolIterator;

public class AuditImportsScript extends GhidraScript {
    @Override
    protected void run() throws Exception {
        SymbolIterator externals = currentProgram.getSymbolTable().getExternalSymbols();
        int count = 0;
        while (externals.hasNext() && !monitor.isCancelled()) {
            Symbol sym = externals.next();
            println("[IMPORT] " + sym.getName(true));
            count++;
        }
        println("Total external symbols indexed: " + count);
    }
}
