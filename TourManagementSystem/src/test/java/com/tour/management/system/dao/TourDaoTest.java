package com.tour.management.system.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.tour.management.system.entity.Tour;

class TourDaoTest {

    private TourDao tourDao;
    private Tour testTour;

    @BeforeEach
    void setUp() {
        tourDao = new TourDao();
        testTour = new Tour("Jungle Safari", "Amazon", 10, 85000.00);
    }

    @Test
    void testSaveAndGetTour() {
        // Save the tour
        tourDao.saveTour(testTour);
        
        // Retrieve it and check if it's not null
        Tour retrievedTour = tourDao.getTourById(testTour.getId());
        assertNotNull(retrievedTour, "Retrieved tour should not be null.");
        
        // Assert that the properties are the same
        assertEquals("Jungle Safari", retrievedTour.getName());
        assertEquals("Amazon", retrievedTour.getDestination());
        
        // Clean up
        tourDao.deleteTour(retrievedTour.getId());
    }
    
    @Test
    void testUpdateTour() {
        // Save the tour first
        tourDao.saveTour(testTour);
        
        // Get it, update it, and save the changes
        Tour retrievedTour = tourDao.getTourById(testTour.getId());
        retrievedTour.setPrice(90000.00);
        tourDao.updateTour(retrievedTour);
        
        // Get it again and check the updated price
        Tour updatedTour = tourDao.getTourById(retrievedTour.getId());
        assertEquals(90000.00, updatedTour.getPrice());
        
        // Clean up
        tourDao.deleteTour(updatedTour.getId());
    }
    
    @Test
    void testDeleteTour() {
         // Save the tour
        tourDao.saveTour(testTour);
        int id = testTour.getId();
        
        // Delete it
        tourDao.deleteTour(id);
        
        // Try to retrieve it again, it should be null
        Tour deletedTour = tourDao.getTourById(id);
        assertNull(deletedTour, "Deleted tour should be null.");
    }
}