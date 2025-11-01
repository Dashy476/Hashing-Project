package cyberPack;

/*
 * Name: Dashun Hollist
 * Created: 11/1/25
 * Description: 
 * Created a Java program that creates separate accounts for users to generate hash codes for their provided .txt file. 
 * Users can create and test the hash file at any time. This Project demonstrates the CyberSecurity rule of integrity.
 */

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class integrityCheck {

	public static void main(String[] args) throws IOException {
		Scanner input = new Scanner(System.in);
		String username = null; //UserName And Password that is saved throughout the Program
		String password = null;
		boolean program = true;
		while (program) {
			System.out.println("Hash Tester"); //Interface
			System.out.println("**********");
			System.out.println("1 For Sign-In 2 To Create New Account 3 To exit");

			int menuOption = input.nextInt();
			input.nextLine();

			if (menuOption == 1) {
				boolean signIn = true;

				System.out.println("**********");

				while (signIn) {
					System.out.println("Please Sign In");
					System.out.println("Username: ");
					username = input.nextLine();
					System.out.println("Password: ");
					password = input.nextLine();

					String credential = username + " " + password;

					File credFile = new File("credentials.txt");
					Scanner read = new Scanner(credFile);
					boolean credMatch = true;

					while (credMatch) {
						if (read.hasNext()) {
							String tempUsr = read.next();
							String tempPass = read.next();
							String tempCred = tempUsr + " " + tempPass;

							if (!credential.equals(tempCred)) {
								credMatch = true;
							} else {
								System.out.println("Credential Match Found");
								signIn = false;
								credMatch = false;
							}
						} else {
							System.out.println("Credential Match Not Found");
							boolean opt = true;

							while (opt) {
								System.out.println("Would you like to create an account instead?");
								System.out.println("1: Yes | 2: No");
								String option = input.nextLine();

								if (option.equals("1")) {
									System.out.println("Please Create an Account");
									System.out.println("Username: ");
									String usernameCA = input.next();
									System.out.println("Password: ");
									String passwordCA = input.next();
									String credentialCA = usernameCA + " " + passwordCA;

									createAcc(credentialCA, usernameCA, passwordCA);
									opt = false;
									credMatch = false;
									signIn = false;
								} else if (option.equals("2")) {
									opt = false;
									credMatch = false;
									signIn = true;
								} else {
									System.out.println("Invalid Input Please Try Again");
								}
							}
						}
					}
					read.close();
				}

				boolean menu = true;

				while (menu) {
					System.out.println("**********"); //Second Part of Interface
					System.out.println("Hash Tester");
					System.out.println("Please choose an option (inputting 1, 2, or 3)");

					System.out.println("1.Create A New Hash");
					System.out.println("2.Test Previous Hash");
					System.out.println("3.Exit");

					String menuOptionTwo = input.nextLine();

					if (menuOptionTwo.equals("1")) {
						newHash(username, input); //Call the Method to Create new hash
					} else if (menuOptionTwo.equals("2")) {
						testHash(username, input); //Call the Method to Test the Hashes
					} else if (menuOptionTwo.equals("3")) {
						System.out.println("Thank For Using the Hash Tester.");
						menu = false;
						program = false;
					} else {
						System.out.println("Invalid Input Please Try again");
					}
				}

			} else if (menuOption == 2) {
				boolean entropy = true;

				while (entropy) {

					System.out.println("Please Create an Account");
					System.out.println("Username: ");
					username = input.next();
					System.out.println("Password: ");
					password = input.next();

					String credentialCA = username + " " + password;

					entropy = createAcc(credentialCA, username, password);
				}

				boolean menu = true;

				while (menu) {
					System.out.println("**********");
					System.out.println("Hash Tester");
					System.out.println("Please choose an option (inputting 1, 2, or 3)");

					System.out.println("1.Create A New Hash");
					System.out.println("2.Test Previous Hash");
					System.out.println("3.Exit");
					String menuOptionTwo = input.nextLine();

					if (menuOptionTwo.equals("1")) {
						newHash(username, input);
					} else if (menuOptionTwo.equals("2")) {
						testHash(username, input);
					} else if (menuOptionTwo.equals("3")) {
						System.out.println("Thank For Using the Hash Tester.");
						menu = false;
						program = false;
					} else {
						System.out.println("Invalid Input Please Try again");
					}
				}
			} else if (menuOption == 3) {
				System.out.println("Thank For Using the Hash Tester.");
				program = false;
			} else {
				System.out.println("Invalid Input Please Try again.");
			}
		}
		input.close();
	}

	public static void newHash(String user, Scanner input) throws IOException {

		System.out.println("Please add your .txt file into the 'Cyber' Folder before continuing");
		System.out.println("*********");
		System.out.println("Please Provide the name of your file, for example: 'myFile.txt' ");

		String fileName = input.nextLine();

		File pFile = new File(fileName);

		if (pFile.exists() && pFile.isFile()) {
			System.out.println("File Found");
			Scanner read = new Scanner(pFile);
			String contents = "";

			while (read.hasNext()) {
				contents += read.next() + " ";
			}
			read.close();

			int hash = 7; // seed value
			int prime = 31; // small prime to reduce collisions

			for (int i = 0; i < contents.length(); i++) {
				char c = contents.charAt(i);
				hash = hash * prime + c; //Creates Hash number
			}

			hash ^= (hash >>> 16); //Mixes Hash bits

			String hex = Integer.toHexString(hash); //Converts to a Hex value which will ultimately be our finished hash String
			while (hex.length() < 8) {
				hex = "0" + hex;
			}

			File newFile = new File(user + "Hash.txt");
			//Creates a file to store the specific users Hash
			
			Scanner readHash = new Scanner(newFile);
			boolean alreadyMade = false;
			//Checks If the Hash has already been made
			
			while (readHash.hasNext()) {
				String temp = readHash.next();

				if (fileName.equals(temp)) {
					alreadyMade = true;
				}
				readHash.next();
			}

			if (alreadyMade == false) {

				FileWriter writer = new FileWriter(newFile, true);
				writer.write(fileName + " " + hex + "\n");
				writer.close();

				System.out.println("File Hash Saved");

				System.out.printf("File: %s%n", fileName);
				System.out.printf("Hash: %s%n", hex);
				System.out.println("");
			} else {
				System.out.printf("%s Already Exists within DataBase, You can only test this file now%n", fileName);
				System.out.println("");
			}
			readHash.close();
		} else {
			System.out.println("File not found, Please make sure it exists in the 'Cyber' folder");
		}
	}

	public static void testHash(String user, Scanner input) throws IOException { //Uses Same Algorithm as the Create Hash method and compares the old and current hash

		System.out.println("Please Replace your previous file, for example: 'myFile.txt' ");

		String fileName = input.nextLine();

		File pFile = new File(fileName);

		if (pFile.exists() && pFile.isFile()) {
			if (pFile.exists() && pFile.isFile()) {
				System.out.println("File Found");
				Scanner read = new Scanner(pFile);
				String contents = "";

				while (read.hasNext()) {
					contents += read.next() + " ";
				}
				read.close();

				int hash = 7; // seed value
				int prime = 31; // small prime to reduce collisions

				for (int i = 0; i < contents.length(); i++) {
					char c = contents.charAt(i);
					hash = hash * prime + c;
				}

				hash ^= (hash >>> 16);

				String hex = Integer.toHexString(hash);
				while (hex.length() < 8) {
					hex = "0" + hex;
				}

				File hashFile = new File(user + "Hash.txt");
				Scanner readHash = new Scanner(hashFile);
				String next = "";
				String pHash = "";

				while (readHash.hasNext()) {
					next = readHash.next();
					if (next.equals(fileName)) {
						pHash = readHash.next();
					} else {
						readHash.next();
					}
				}

				readHash.close();

				if (pHash.equals("")) {
					System.out.printf("Previous Hash has not been found for file name: %s", fileName);
				} else {
					if (!pHash.equals(hex)) {
						System.out.printf("File: %s%n", fileName);
						System.out.printf("Previous Hash: %s%n", pHash);
						System.out.printf("New Hash: %s%n", hex);
						System.out.println("File Integrity Compromised");
					} else {
						System.out.printf("File: %s%n", fileName);
						System.out.printf("Previous Hash: %s%n", pHash);
						System.out.printf("New Hash: %s%n", hex);
						System.out.println("File Integrity Confirmed");
					}

				}
			} else {
				System.out.println("File not found, Please make sure it exists in the 'Cyber' folder");
			}
		}

	}

	public static boolean createAcc(String cred, String user, String pass) throws IOException { //When Creating a Account this method uses entropy rules to accept or decline the new password

		boolean match = false;

		File credFile = new File("credentials.txt");
		Scanner read = new Scanner(credFile);

		while (read.hasNext()) {
			String tempUser = read.next();
			read.next(); // Security use

			if (tempUser.equals(user)) {
				match = true;
				break;
			}
		}
		read.close();

		if (match == true) {
			System.out.println("Username Already Exists, Please Try Again");
			return true;
		} else {
			boolean passOK = false;

			final double VERY_WEAK = 28.0;
			final double WEAK_LOWER_BOUND = 28.0;
			final double WEAK_UPPER_BOUND = 35.0;
			final double REASONABLE_LOWER_BOUND = 36.0;
			final double REASONABLE_UPPER_BOUND = 59.0;
			final double STRONG_LOWER_BOUND = 60.0;
			final double STRONG_UPPER_BOUND = 127.0;
			final double VERY_STRONG = 128.0;
			double ENTROPY = 0.0;
			boolean upperCase = false;
			boolean lowerCase = false;
			boolean numericCase = false;

			int passwordLength = pass.length();

			// This checks if the password meets the requirements for the calculator
			for (int i = 0; i < passwordLength; i++) {

				if (pass.charAt(i) >= 'A' && pass.charAt(i) <= 'Z') {
					upperCase = true;
				}
				if (pass.charAt(i) >= 'a' && pass.charAt(i) <= 'z') {
					lowerCase = true;
				}
				if (pass.charAt(i) >= '0' && pass.charAt(i) <= '9') {
					numericCase = true;
				}

			} // for loop

			// This verifies the checking system then updates password count and the Entropy
			// to the correct logarithmic equation.
			if (upperCase == true || lowerCase == true || numericCase == true) {
				// Equation
				ENTROPY = Math.log(Math.pow(62.0, passwordLength)) / Math.log(2);

				// This prints the solution
				System.out.println("----------");
				System.out.println("Password: " + pass);
				System.out.println("Length: " + passwordLength);
				System.out.print("Entropy: ");
				System.out.printf("%.2f", ENTROPY);
				System.out.println("");

				// This compares the solution with different ranks then prints the rank it
				// matches.
				if (ENTROPY < VERY_WEAK) {
					System.out.println("Strength: VeryWeak");
					passOK = false;
				} else if (ENTROPY >= WEAK_LOWER_BOUND && ENTROPY <= WEAK_UPPER_BOUND) {
					System.out.println("Strength: Weak");
					passOK = false;
				} else if (ENTROPY >= REASONABLE_LOWER_BOUND && ENTROPY <= REASONABLE_UPPER_BOUND) {
					System.out.println("Strength: Reasonable");
					passOK = true;
				} else if (ENTROPY >= STRONG_LOWER_BOUND && ENTROPY <= STRONG_UPPER_BOUND) {
					System.out.println("Strength: Strong");
					passOK = true;
				} else if (ENTROPY > VERY_STRONG) {
					System.out.println("Strength: Very Strong");
					passOK = true;
				}

				if (passOK) {
					FileWriter writer = new FileWriter("credentials.txt", true);
					writer.write(cred = "\n"); // This credential will be added to the bottom of the file
					writer.close();

					return false;
				} else {
					System.out.println("Password not Strong Enough Please Try again");
					return true;
				}
			} else {
				System.out.println("Password must contain at least one letter or number, Please Try Again");
				return true;
			}
		}
	}
}
