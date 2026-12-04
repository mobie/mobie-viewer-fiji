/*-
 * #%L
 * Fiji viewer for MoBIE projects
 * %%
 * Copyright (C) 2018 - 2024 EMBL
 * %%
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 * 
 * 1. Redistributions of source code must retain the above copyright notice,
 *    this list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 * 
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDERS OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 * #L%
 */
package org.embl.mobie.command.open;

import org.embl.mobie.MoBIE;
import org.embl.mobie.MoBIESettings;
import org.embl.mobie.command.CommandConstants;
import org.scijava.command.Command;
import org.scijava.plugin.Plugin;

import java.io.IOException;

/**
 * Opens the PlatyBrowser project as published in 2021.
 * <p>
 * The project branch is pinned to a specific commit so that the command keeps
 * opening this (data re-hosted) version of the project, independent of any
 * later changes to the default branch of the repository.
 */
@Plugin(type = Command.class, menuPath = CommandConstants.MOBIE_PLUGIN_OPEN + "Open Platybrowser (old 2021 version)")
public class OpenOldPlatyBrowserCommand implements Command
{
	static { net.imagej.patcher.LegacyInjector.preinit(); }

	static final String PROJECT_LOCATION = "https://github.com/mobie/platybrowser-project";

	// Release 1.0.1b: PlatyBrowser S3 sources re-pointed to the NetApp bucket.
	static final String PROJECT_COMMIT = "f9ad2deb6ff7f1985cc3c0ed3315cd2bb6393bc8";

	@Override
	public void run()
	{
		final MoBIESettings settings = MoBIESettings.settings().gitProjectBranch( PROJECT_COMMIT );

		try
		{
			new MoBIE( PROJECT_LOCATION, settings );
		}
		catch ( IOException e )
		{
			e.printStackTrace();
		}
	}
}
