package backend;

import java.util.ArrayList;

public interface Searchable {

    // Search transactions by category
    ArrayList<Transaction> searchByCategory(String category);

    // Search transactions by type
    ArrayList<Transaction> searchByType(String type);
}
