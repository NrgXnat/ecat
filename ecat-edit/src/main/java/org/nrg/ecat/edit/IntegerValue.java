/*
 * ecat-edit: org.nrg.ecat.edit.IntegerValue
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.ecat.edit;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public final class IntegerValue implements Value {
	private final String sval;
	private final int val;
	
	public IntegerValue(final String value) {
		sval = value;
		val = Integer.parseInt(value);
	}
	
	/* (non-Javadoc)
	 * @see org.nrg.ecat.edit.Value#getVariables()
	 */
	public Set getVariables() { return Collections.EMPTY_SET; }

	/* (non-Javadoc)
	 * @see org.nrg.ecat.edit.Value#on(java.util.Map)
	 */
	public Object on(Map m) { return sval; }

	public int getValue() { return val; }
}
