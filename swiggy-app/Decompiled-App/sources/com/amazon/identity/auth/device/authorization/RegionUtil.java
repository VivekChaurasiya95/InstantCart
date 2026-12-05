package com.amazon.identity.auth.device.authorization;

import com.amazon.identity.auth.device.api.authorization.Region;
import com.amazon.identity.auth.device.api.authorization.SubRegion;

/* JADX INFO: loaded from: classes3.dex */
public final class RegionUtil {
    public static final String REGION_STRING_AUTO = "AUTO";
    public static final String REGION_STRING_EU = "EU";
    public static final String REGION_STRING_FE = "FE";
    public static final String REGION_STRING_NA = "NA";

    public static final class SubRegionUtil {
        public static final String SUB_REGION_STRING_IN = "IN";

        public static SubRegion subRegionForString(String str) {
            if (str == null || str.length() == 0) {
                com.google.gson.internal.c.t("subRegionForString cannot be null or empty");
                return null;
            }
            if (SUB_REGION_STRING_IN.equals(str)) {
                return SubRegion.IN;
            }
            com.google.gson.internal.c.t("Undefined sub-region for string: ".concat(str));
            return null;
        }
    }

    public static Region regionForString(String str) {
        if (str == null || str.length() == 0) {
            com.google.gson.internal.c.t("regionString cannot be null or empty");
            return null;
        }
        if (REGION_STRING_AUTO.equals(str)) {
            return Region.AUTO;
        }
        if (REGION_STRING_NA.equals(str)) {
            return Region.NA;
        }
        if (REGION_STRING_EU.equals(str)) {
            return Region.EU;
        }
        if (REGION_STRING_FE.equals(str)) {
            return Region.FE;
        }
        com.google.gson.internal.c.t("Undefined region for string: ".concat(str));
        return null;
    }
}
