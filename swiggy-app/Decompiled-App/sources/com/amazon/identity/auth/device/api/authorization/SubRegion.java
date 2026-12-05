package com.amazon.identity.auth.device.api.authorization;

import com.amazon.identity.auth.device.authorization.RegionUtil;

/* JADX INFO: loaded from: classes3.dex */
public enum SubRegion {
    IN;


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14730a = RegionUtil.SubRegionUtil.SUB_REGION_STRING_IN;
    public final Region b;

    SubRegion() {
        this.b = region;
    }

    public Region getAssociatedRegion() {
        return this.b;
    }

    public String getStringValue() {
        return this.f14730a;
    }

    public boolean isInRegion(Region region) {
        return this.b == region;
    }
}
