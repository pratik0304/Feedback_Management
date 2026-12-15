
package in.com.main;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.com.config.dbConfiguration;
import in.com.model.feedback;
import in.com.model.user;
import in.com.service.FeedbackService;
import in.com.service.UserService;

public class App {

	public static void main(String[] args) {

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(dbConfiguration.class);

		UserService userService = context.getBean(UserService.class);
		FeedbackService feedbackService = context.getBean(FeedbackService.class);

		Scanner sc = new Scanner(System.in);

		while (true) {

			System.out.println("\n  Feedback Management ");
			System.out.println("1. Register");
			System.out.println("2. Login");
			System.out.println("3. Exit");
			System.out.print("Enter your choice: ");

			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

			case 1:
				System.out.print("Enter username: ");
				String username = sc.nextLine();

				System.out.print("Enter email: ");
				String email = sc.nextLine();

				System.out.print("Enter password: ");
				String password = sc.nextLine();

				user newUser = new user();
				newUser.setUsername(username);
				newUser.setEmail(email);
				newUser.setPasswordHash(password);

				System.out.println(userService.registerUser(newUser));
				break;

			case 2:
				System.out.print("Enter username: ");
				String loginUsername = sc.nextLine();

				System.out.print("Enter password: ");
				String loginPassword = sc.nextLine();

				user loggedUser = userService.loginUser(loginUsername, loginPassword);

				if (loggedUser == null) {
					System.out.println("Invalid username or password!");
					break;
				}

				System.out.println("Welcome " + loggedUser.getUsername());

				if (loggedUser.getRole().equalsIgnoreCase("ADMIN")) {
					System.out.println("Admin login successful!");
					break;
				}

				while (true) {

					System.out.println("\n===== FEEDBACK MENU =====");
					System.out.println("1. Give Feedback");
					System.out.println("2. View Feedback");
					System.out.println("3. Edit Feedback");
					System.out.println("4. Delete Feedback");
					System.out.println("5. Logout");
					System.out.print("Enter your choice: ");

					int feedbackChoice = sc.nextInt();
					sc.nextLine();

					switch (feedbackChoice) {

					case 1:
						System.out.print("Enter feedback: ");
						String message = sc.nextLine();

						feedback f = new feedback();
						f.setMessage(message);

						feedbackService.addFeedback(loggedUser.getId(), f);
						System.out.println("Feedback submitted successfully!");
						break;

					case 2:
						List<feedback> list = feedbackService.getUserFeedback(loggedUser.getId());

						if (list.isEmpty()) {
							System.out.println("No feedback available.");
						} else {
							for (feedback item : list) {
								System.out.println("Feedback ID: " + item.getId());
								System.out.println("Message: " + item.getMessage());
								System.out.println("Date: " + item.getCreatedAt());
								System.out.println("-------------------------");
							}
						}
						break;

					case 3:
						System.out.print("Enter feedback ID: ");
						long editId = sc.nextLong();
						sc.nextLine();

						System.out.print("Enter new feedback: ");
						String newMessage = sc.nextLine();

						System.out.println(feedbackService.updateFeedback(editId, loggedUser.getId(), newMessage));
						break;

					case 4:
						System.out.print("Enter feedback ID: ");
						long deleteId = sc.nextLong();
						sc.nextLine();

						System.out.println(feedbackService.deleteUserFeedback(deleteId, loggedUser.getId()));

						break;

					case 5:
						System.out.println("Logout successful!");
						break;

					default:
						System.out.println("Invalid choice!");
					}

					if (feedbackChoice == 5) {
						break;
					}
				}
				break;

			case 3:
				System.out.println("Thank you for using the system!");
				context.close();
				sc.close();
				return;

			default:
				System.out.println("Invalid choice!");
			}
		}
	}
}
