/*
 * ecat-edit: org.nrg.ecat.edit.ScriptEvaluationException
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.ecat.edit;


/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public class ScriptEvaluationException extends Exception {
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 * @param message
	 */
	public ScriptEvaluationException(final String message) {
		super(message);
	}

	/**
	 * 
	 * @param cause
	 */
	public ScriptEvaluationException(final Throwable cause) {
		super(cause);
	}

	/**
	 * 
	 * @param message
	 * @param cause
	 */
	public ScriptEvaluationException(final String message, final Throwable cause) {
		super(message, cause);
	}
}
