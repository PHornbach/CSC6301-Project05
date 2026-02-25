/**
 * WhatsAppService.java
 * 
 * 
 * 
 * This class is part of a modular notification system designed
 * using composition principles. Public methods are documented
 * to support maintainability and ownership readiness.
 *
 * Version: 1.0.0
 * Last Updated: 2026-02-24
 */

package FlexibleNotificationSystem;

/**
 * Concrete implementation of NotificationMedium.
 * 
 * WhatsAppService simulates sending a message as a WhatsApp notification.
 * 
 * The class adheres to the notification systems design 
 * pattern of composition, allowing new notification
 * modalities to be added independent of the existing code
 * AlertSystem and Notification medium do not need to be modified
 * in order for this new functionality to be integrated
 * 
 *
 * @author Peter Hornbach
 * @version 1.0
 */
public class WhatsAppService implements NotificationMedium {

    /**
     * Prints a message in a way that simulates sending a WhatsApp notification..
     *
     * @param message the message to be sent
     */
    @Override
    public void send(String message) {
        System.out.println("[WhatsApp] message: " + message);
    }
}
