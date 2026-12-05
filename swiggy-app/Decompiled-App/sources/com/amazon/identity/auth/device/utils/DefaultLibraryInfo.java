package com.amazon.identity.auth.device.utils;

import com.amazon.identity.auth.device.api.authorization.Region;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DefaultLibraryInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Region f14826a = Region.AUTO;

    public static synchronized Region getLibraryRegion() {
        return f14826a;
    }

    public static synchronized void setLibraryRegion(Region region) {
        f14826a = region;
        region.toString();
    }
}
