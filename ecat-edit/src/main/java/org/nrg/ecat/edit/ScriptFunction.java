/*
 * ecat-edit: org.nrg.ecat.edit.ScriptFunction
 * XNAT http://www.xnat.org
 * Copyright (c) 2016, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.ecat.edit;

import java.util.List;

/**
 * @author Kevin A. Archie &lt;karchie@wustl.edu&gt;
 *
 */
public interface ScriptFunction {
	Value apply(List args) throws ScriptEvaluationException;
}
