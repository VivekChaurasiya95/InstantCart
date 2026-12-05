package com.newrelic.mobile.fbs;

import com.payu.threeDS2.constants.LoggingConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class Platform {
    public static final byte Android = 0;
    public static final byte iOS = 1;
    public static final String[] names = {LoggingConstants.THREE_DS_ANDROID, "iOS", "tvOS"};
    public static final byte tvOS = 2;

    private Platform() {
    }

    public static String name(int i2) {
        return names[i2];
    }
}
