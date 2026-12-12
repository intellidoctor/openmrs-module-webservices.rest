/**
 * This Source Code Form is subject to the terms of the Mozilla Public License,
 * v. 2.0. If a copy of the MPL was not distributed with this file, You can
 * obtain one at http://mozilla.org/MPL/2.0/. OpenMRS is also distributed under
 * the terms of the Healthcare Disclaimer located at http://openmrs.org/license.
 *
 * Copyright (C) OpenMRS Inc. OpenMRS is a registered trademark and the OpenMRS
 * graphic logo is a trademark of OpenMRS Inc.
 */
package org.openmrs.module.webservices.rest.web.v1_0.controller;

import jakarta.servlet.http.HttpServletRequest;

import org.openmrs.module.webservices.rest.web.RestUtil;
import org.springframework.stereotype.Component;

@Component
public class BaseUriSetup {
	
	/**
	 * Used to prepend the first request's scheme, host and context path to the shared uri prefix, so
	 * every later response carried that host. {@link RestUtil#getUriPrefix()} now adds them per
	 * request, so there is nothing to set up.
	 */
	public void setup(HttpServletRequest request) {
	}
}
