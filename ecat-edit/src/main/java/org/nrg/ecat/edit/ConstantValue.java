/*
 * ecat-edit: org.nrg.ecat.edit.ConstantValue
 * XNAT http://www.xnat.org
 * Copyright (c) 2016, Washington University School of Medicine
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
public class ConstantValue implements Value {
	private final Object value;
	
	public ConstantValue(final Object value) {
		this.value = value;
	}
	
	/* (non-Javadoc)
	 * @see org.nrg.ecat.edit.Value#getVariables()
	 */
	public Set getVariables() { return Collections.EMPTY_SET; }

	/* (non-Javadoc)
	 * @see org.nrg.ecat.edit.Value#on(java.util.Map)
	 */
	public Object on(final Map m) { return value; }
}
