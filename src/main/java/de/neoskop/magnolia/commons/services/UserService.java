package de.neoskop.magnolia.commons.services;

public interface UserService {

	public void changeSuperuserPassword(String newPassword);
	
	public void unlockSuperuserAccount();
	
}
