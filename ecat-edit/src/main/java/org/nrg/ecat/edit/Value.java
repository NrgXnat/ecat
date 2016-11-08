/*
 * ecat-edit: org.nrg.ecat.edit.Value
 * XNAT http://www.xnat.org
 * Copyright (c) 2016, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.ecat.edit;

import java.util.Map;
import java.util.Set;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public interface Value {
	Set getVariables();
	Object on(Map m) throws ScriptEvaluationException;
}
