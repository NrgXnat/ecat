/*
 * ecat-edit: org.nrg.ecat.edit.Variable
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
public interface Variable {
    String getDescription();
    String getExportField();
    String getName();
    Value getInitialValue();
    Object getValue();
    boolean isHidden();
    void setDescription(String description);
    void setExportField(String exportField);
    void setInitialValue(Value value) throws MultipleInitializationException;
    void setIsHidden(boolean isHidden);
    void setValue(Object value);
}
