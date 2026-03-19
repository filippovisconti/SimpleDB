package simpledb.file;

// La classe dovrà memorizzare il numero di blocchi letti e scritti suddividendoli per file

import java.util.HashMap;

public class BlockStats {

	private HashMap<String, Integer> blocksReadPerFilename;
	private HashMap<String, Integer> blocksWrittenPerFilename;
	private static final BlockStats instance = new BlockStats();

	public static BlockStats getInstance() {
		return instance;
	}

	private BlockStats() {
		blocksReadPerFilename = new HashMap<>();
		blocksWrittenPerFilename = new HashMap<>();
	}

	// che stampa la statistiche
	@Override
	public String toString() {
		return "Reads: " + blocksReadPerFilename + "\nWrites: " + blocksWrittenPerFilename;
	}

	// che aggiorna le statistiche sulla ba se della lettura di un blocco
	public void logReadBlock(BlockId block) {
		blocksReadPerFilename.put(block.fileName(), blocksReadPerFilename.getOrDefault(block.fileName(), 0) + 1);
	}

	// che aggiorna le statistiche sulla base della scrittura di un blocco
	public void logWrittenBlock(BlockId block) {
		blocksWrittenPerFilename.put(block.fileName(), blocksWrittenPerFilename.getOrDefault(block.fileName(), 0) + 1);
	}

	// che azzera le statistiche memorizzate fino a quel momento
	public void reset() {
		blocksReadPerFilename.clear();
		blocksWrittenPerFilename.clear();
	}

}
