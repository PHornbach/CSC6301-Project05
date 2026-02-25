/**
 * ServiceTest.java
 * 
 * 
 * 
 * This class is part of a modular notification system designed
 * using composition principles. Public methods are documented
 * to support maintainability.
 *
 * Version: 1.0.0
 * Last Updated: 2/24/2026
 */

package FlexibleNotificationSystem;

/**
 * meant to show the application switching between notification mediums at runtime
 * 
 */
public class ServiceTest {

    public static void main(String[] args) {

        AlertSystem alertSystem = new AlertSystem();

        // Email
        alertSystem.setMedium(new EmailService());
        alertSystem.notifyUser("Assignment Submitted Successfully! Great Job!");

        // SMS
        alertSystem.setMedium(new SMSService());
        alertSystem.notifyUser("Reminder: Assignment due tonight.");

        // WhatsApp (new maintenance enhancement)
        alertSystem.setMedium(new WhatsAppService());
        alertSystem.notifyUser("Assignment grade posted!");

        // Print log verifies arraylist is properly logging messages
        alertSystem.printLog();
    }
}
