package de.neoskop.magnolia.commons;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import de.neoskop.magnolia.commons.services.UserService;
import info.magnolia.module.ModuleLifecycle;
import info.magnolia.module.ModuleLifecycleContext;

/**
 * This class is optional and represents the configuration for the ${module-name} module.
 * By exposing simple getter/setter/adder methods, this bean can be configured via content2bean
 * using the properties and node from <tt>config:/modules/${module-name}</tt>.
 * If you don't need this, simply remove the reference to this class in the module descriptor xml.
 */
public class NeoskopCommonsModule implements ModuleLifecycle {

	private static final Logger logger = LoggerFactory.getLogger(NeoskopCommonsModule.class);
	
	@Inject
	private UserService userService;
	
	@Override
	public void start(ModuleLifecycleContext moduleLifecycleContext) {
		logger.info("Starting module neoskop-commons");
		
		String newSuperuserPassword = System.getProperty("neoskop.magnolia.superuser.password");
		userService.changeSuperuserPassword(newSuperuserPassword);
		
		boolean unlockSuperuserAccount = Boolean.valueOf(System.getProperty("neoskop.magnolia.superuser.unlock"));
		if (unlockSuperuserAccount) {
			userService.unlockSuperuserAccount();
		}
	}

	@Override
	public void stop(ModuleLifecycleContext moduleLifecycleContext) {		
		
	}

}
