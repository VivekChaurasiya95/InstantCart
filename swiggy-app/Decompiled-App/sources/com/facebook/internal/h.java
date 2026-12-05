package com.facebook.internal;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static FeatureManager$Feature a(int i2) {
        for (FeatureManager$Feature featureManager$Feature : FeatureManager$Feature.values()) {
            if (featureManager$Feature.code == i2) {
                return featureManager$Feature;
            }
        }
        return FeatureManager$Feature.Unknown;
    }
}
