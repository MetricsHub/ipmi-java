package org.metricshub.ipmi.core.coding.commands.sel;

/*-
 * ╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲
 * IPMI Java Client
 * ჻჻჻჻჻჻
 * Copyright 2023 MetricsHub
 * ჻჻჻჻჻჻
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Lesser Public License for more details.
 *
 * You should have received a copy of the GNU General Lesser Public
 * License along with this program.  If not, see
 * <http://www.gnu.org/licenses/lgpl-3.0.html>.
 * ╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱╲╱
 */

import java.util.Date;

import org.metricshub.ipmi.core.coding.commands.ResponseData;

/**
 * Wrapper for the Get SEL Time response.
 */
public class GetSelTimeResponseData implements ResponseData {

	private Date time;

	/**
	 * @return the time of the SEL device: the seconds since 1970, or since its initialization when at most 20000000h
	 *         (IPMI 2.0 section 37.1), as a {@link Date} holding the unsigned 32-bit value
	 */
	public Date getTime() {
		return time == null ? null : new Date(time.getTime());
	}

	/**
	 * @param time the time of the SEL device
	 */
	public void setTime(Date time) {
		this.time = time == null ? null : new Date(time.getTime());
	}
}
