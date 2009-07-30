/**
 * Copyright 2009 Washington University
 */
package org.nrg.ecat;

import javax.swing.JApplet;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public final class UploadApplet extends JApplet {
	private static final long serialVersionUID = 1L;
	
	private static final String XNAT_URL = "xnat-url";
	private static final String XNAT_DESCRIPTION = "xnat-description";
	private static final String XNAT_ADMIN_EMAIL = "xnat-admin-email";
	
	private static final String AUTHORS = "Author: Kevin A. Archie <karchie@npg.wustl.edu>";
	private static final String COPYRIGHT = "Copyright (c) 2009 Washington University";
	private static final String REVISION = "Version 0.1-SNAPSHOT";
	private static final String LINE_SEPARATOR = System.getProperty("line.separator");
	
	private static final String APPLET_INFO =
		COPYRIGHT + LINE_SEPARATOR + AUTHORS + LINE_SEPARATOR + REVISION;
	
	/*
	 * (non-Javadoc)
	 * @see java.applet.Applet#getAppletInfo()
	 */
	public String getAppletInfo() { return APPLET_INFO; }
	
	
	private static final String[][] PARAMETER_INFO = {
		{ XNAT_URL, "URL", "Base URL for XNAT instance" },
		{ XNAT_DESCRIPTION, "string", "Human-readable name of the XNAT instance" },
		{ XNAT_ADMIN_EMAIL, "email address", "Email address for the XNAT administrator" },
	};
	
	/*
	 * (non-Javadoc)
	 * @see java.applet.Applet#getParameterInfo()
	 */
	public String[][] getParameterInfo() { return PARAMETER_INFO; }
}
