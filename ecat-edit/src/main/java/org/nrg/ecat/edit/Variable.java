/**
 * Copyright (c) 2010 Washington University
 */
package org.nrg.ecat.edit;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
public interface Variable {
	String getDescription();
	String getName();
	Value getInitialValue();
	Object getValue();
	boolean isHidden();
	void setDescription(String description);
	void setInitialValue(Value value) throws MultipleInitializationException;
	void setIsHidden(boolean isHidden);
	void setValue(Object value);
}
