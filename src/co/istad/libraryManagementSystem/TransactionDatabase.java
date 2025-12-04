package co.istad.libraryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class TransactionDatabase {
    private final List<BorrowingRecord> records;

    public TransactionDatabase() {
        this.records = new ArrayList<>();
        BorrowingRecord.nextId = 1;
    }

    public List<BorrowingRecord> getRecords() {
        return records;
    }

    public void addRecord(BorrowingRecord record) {
        records.add(record);
    }
}