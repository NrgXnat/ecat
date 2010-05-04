/**
 * Copyright (c) 2010 Washington University
 */
package org.nrg.ecat.edit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class ScriptReferencedVariable implements Variable {
	private final Logger logger = LoggerFactory.getLogger(ScriptReferencedVariable.class);
	private final String name;
	private Object value = null;
	private Value initValue = null;
	private boolean isHidden = false;
	private String description = null;
	
	public ScriptReferencedVariable(final String name) {
		this.name = name;
	}
	
	/* (non-Javadoc)
	 * @see org.nrg.ecat.edit.Variable#getDescription()
	 */
	public String getDescription() { return description; }

	/* (non-Javadoc)
	 * @see org.nrg.ecat.edit.Variable#getInitialValue()
	 */
	public Value getInitialValue() { return initValue; }

	/* (non-Javadoc)
	 * @see org.nrg.ecat.edit.Variable#getName()
	 */
	public String getName() { return name; }

	/* (non-Javadoc)
	 * @see org.nrg.ecat.edit.Variable#getValue()
	 */
	public Object getValue() { return value; }

	/* (non-Javadoc)
	 * @see org.nrg.ecat.edit.Variable#isHidden()
	 */
	public boolean isHidden() { return isHidden; }

	/* (non-Javadoc)
	 * @see org.nrg.ecat.edit.Variable#setDescription(java.lang.String)
	 */
	public void setDescription(final String description) {
		this.description = description;
	}

	/* (non-Javadoc)
	 * @see org.nrg.ecat.edit.Variable#setInitialValue(org.nrg.ecat.edit.Value)
	 */
	public void setInitialValue(final Value value) throws MultipleInitializationException{
		if (null == initValue) {
			logger.trace(this + " initial value set to " + value);
			initValue = value;
		} else {
			throw new MultipleInitializationException(this, value);
		}
	}

	/* (non-Javadoc)
	 * @see org.nrg.ecat.edit.Variable#setIsHidden(boolean)
	 */
	public void setIsHidden(final boolean isHidden) {
		this.isHidden = isHidden;
	}

	/* (non-Javadoc)
	 * @see org.nrg.ecat.edit.Variable#setValue(java.lang.Object)
	 */
	public void setValue(final Object value) {
		logger.trace(this + " value set to " + value);
		this.value = value;
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	public String toString() {
		final StringBuffer sb = new StringBuffer(super.toString());
		return sb.append(" (").append(name).append(")").toString();
	}
}
