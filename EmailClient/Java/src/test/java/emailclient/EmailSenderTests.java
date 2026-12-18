package emailclient;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmailSenderTests {
    private EmailSender.Settings validSettings() {
        return new EmailSender.Settings(
                "student@school.example",
                "not-a-real-password",
                "smtp.school.example",
                587,
                "student.personal@example.net",
                "STARTTLS");
    }

    @Test
    void rejectsInvalidRecipientAndSenderMismatch() {
        EmailSender.Settings invalid = new EmailSender.Settings(
                "student@school.example", "password", "smtp.school.example", 587,
                "not-an-email", "STARTTLS");
        assertThrows(IllegalArgumentException.class,
                () -> EmailSender.validate(invalid, "message", true));
    }

    @Test
    void rejectsSenderAsRecipient() {
        EmailSender.Settings invalid = new EmailSender.Settings(
                "student@school.example", "password", "smtp.school.example", 587,
                "STUDENT@school.example", "STARTTLS");
        assertThrows(IllegalArgumentException.class,
                () -> EmailSender.validate(invalid, "message", true));
    }

    @Test
    void acceptsValidSettingsAndMessage() {
        EmailSender.Settings settings = validSettings();
        EmailSender.validate(settings, "Dear thầy,\n\nEm tên là Nguyễn Văn A.", true);
        assertEquals("STARTTLS", settings.security());
    }

    @Test
    void rejectsEmptySubjectBeforeSending() {
        EmailSender.Settings settings = validSettings();
        assertThrows(IllegalArgumentException.class,
                () -> EmailSender.send(settings, " ", "Dear thầy,\n\nNội dung kiểm tra.",
                        new java.io.File[0]));
    }
}
