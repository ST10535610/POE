package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MessageTest {

    @Test
    void testCheckRecipientCell_Valid() {
        assertTrue(Message.checkRecipientCell("+27123456789"));
    }

    @Test
    void testCheckRecipientCell_Invalid() {
        assertFalse(Message.checkRecipientCell("12345"));
    }

    @Test
    void testCheckMessageID() {
        Message msg = new Message(
                "+27123456789",
                "Hello world"
        );

        assertTrue(msg.checkMessageID());
    }

    @Test
    void testCreateMessageHash() {
        Message msg = new Message(
                "+27123456789",
                "Hello ChatGPT"
        );

        String hash = msg.createMessageHash();

        assertNotNull(hash);
        assertTrue(hash.contains("HELLOCHATGPT"));
    }

    @Test
    void testSendMessageOption_Send() {
        assertTrue(Message.sendMessageOption("1"));
    }

    @Test
    void testSendMessageOption_NotSend() {
        assertFalse(Message.sendMessageOption("2"));
    }

    @Test
    void testReturnTotalMessages() {
        int before = Message.returnTotalMessages();

        new Message("+27123456789", "Test message");

        int after = Message.returnTotalMessages();

        assertEquals(before + 1, after);
    }

    @Test
    void testGetMessages() {
        Message msg = new Message(
                "+27123456789",
                "JUnit test message"
        );

        String messages = Message.getMessages();

        assertNotNull(messages);
        assertTrue(messages.contains("JUnit test message"));
    }
}