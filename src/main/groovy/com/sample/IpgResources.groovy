package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api")
class IpgResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(IpgResources)

    @Path("/ipg")
    static void ipg() {
        logger.info("IPG service called")
    }
}
