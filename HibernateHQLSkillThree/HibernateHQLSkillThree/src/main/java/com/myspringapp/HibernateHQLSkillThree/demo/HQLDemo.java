package com.myspringapp.HibernateHQLSkillThree.demo;

public class HQLDemo {
    
    public static void main(String[] args) {
        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();
        
        try {
            // Task 2: Load sample data (run once)
            // ProductDataLoader.loadSampleProducts(session);
            
            // Task 3a: Sort by price ascending
            sortProductsByPriceAscending(session);
            
            // Task 3b: Sort by price descending
            sortProductsByPriceDescending(session);
            
            // Task 4: Sort by quantity
            sortProductsByQuantityDescending(session);
            
            // Task 5a: First 3 products
            getFirstThreeProducts(session);
            
            // Task 5b: Next 3 products
            getNextThreeProducts(session);
            
            // Task 6a: Count total products
            countTotalProducts(session);
            
            // Task 6b: Count products in stock
            countProductsInStock(session);
            
            // Task 6c: Count by description
            countProductsByDescription(session);
            
            // Task 6d: Min/Max price
            findMinMaxPrice(session);
            
            // Task 7: Group by description
            groupProductsByDescription(session);
            
            // Task 8: Price range filter
            filterProductsByPriceRange(session, 20.0, 100.0);
            
            // Task 9a: Names starting with 'D'
            findProductsStartingWith(session, "D");
            
            // Task 9b: Names ending with 'p'
            findProductsEndingWith(session, "p");
            
            // Task 9c: Names containing 'Desk'
            findProductsContaining(session, "Desk");
            
            // Task 9d: Names with exact length
            findProductsByNameLength(session, 5);
            
        } finally {
            session.close();
            factory.close();
        }
    }
    
    // ... (all the methods defined above)
}
