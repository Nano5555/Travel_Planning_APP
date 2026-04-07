package com.example.sprintproject;

import com.example.sprintproject.model.Collaborator;
import com.example.sprintproject.model.TravelPost;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CollaborationTests {
    @Test
    public void testChangingCollaboratorId() { //tyler chevalier
        Collaborator collaborator = new Collaborator("Teej");
        collaborator.setUserId("ryan");
        assertEquals(collaborator.getUserId(), "ryan");
    }

    @Test
    public void testConstructor() {//tyler chevalier
        Collaborator collaborator = new Collaborator("testUser");
        assertEquals("testUser", collaborator.getUserId());
    }
    @Test
    public void testDefaultConstructor() {
        Collaborator collaborator = new Collaborator();
        assertEquals(null, collaborator.getUserId()); // Since default value for userId is null
        assertEquals("", collaborator.getNote()); // Default value for note is an empty string
    }

    @Test
    public void testEditNote() {
        Collaborator collaborator = new Collaborator("teg");
        assertEquals("",collaborator.getNote());
        collaborator.setNote("hello!");
        assertEquals("hello!",collaborator.getNote());
    }


}
