package BusResv;

import java.util.*;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Booking {

	String passengerName;
	int busNo;
	Date date;

	Booking(Scanner scanner) {

		System.out.println("Enter passenger name: ");
		passengerName = scanner.nextLine();

		System.out.println("Enter bus number: ");
		busNo = scanner.nextInt();
		scanner.nextLine(); // clear buffer

		System.out.println("Enter date (dd-MM-yyyy): ");
		String dateInput = scanner.nextLine();

		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

		try {
			date = dateFormat.parse(dateInput);
		} catch (ParseException e) {
			System.out.println("Invalid date format!");
		}
	}

	public boolean isAvailable() throws SQLException {

		BusDAO busdao = new BusDAO();
		BookingDAO bookingdao = new BookingDAO();

		int capacity = busdao.getCapacity(busNo);
		int booked = bookingdao.getBookedCount(busNo, date);

		return booked < capacity;
	}
}
