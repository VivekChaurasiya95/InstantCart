package com.amazon.identity.auth.device.api.authorization;

import com.amazon.identity.auth.device.authorization.RegionUtil;

/* JADX INFO: loaded from: classes3.dex */
public enum Region {
    AUTO(RegionUtil.REGION_STRING_AUTO),
    NA(RegionUtil.REGION_STRING_NA),
    EU(RegionUtil.REGION_STRING_EU),
    FE(RegionUtil.REGION_STRING_FE);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14728a;

    Region(String str) {
        this.f14728a = str;
    }

    public String getStringValue() {
        return this.f14728a;
    }
}
