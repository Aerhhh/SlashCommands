package net.aerh.slashcommands.examples;

import net.dv8tion.jda.api.modals.Modal;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExampleCommandsModalTest {

    @Test
    void exampleModalsBuildWithJda6Components() {
        Modal feedback = ExampleCommands.feedbackModal();
        Modal report = ExampleCommands.reportModal("general_report", "Submit Report");

        assertEquals(2, feedback.getComponents().size());
        assertEquals(3, report.getComponents().size());
    }
}
