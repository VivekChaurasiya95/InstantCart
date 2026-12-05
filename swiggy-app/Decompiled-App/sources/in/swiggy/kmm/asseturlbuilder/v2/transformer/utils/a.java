package in.swiggy.kmm.asseturlbuilder.v2.transformer.utils;

import in.swiggy.kmm.asseturlbuilder.v2.transformer.config.BucketingStrategy;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.NetworkQuality;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f84762a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[BucketingStrategy.values().length];
        try {
            iArr[BucketingStrategy.PIXEL_BASED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BucketingStrategy.DP_BASED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f84762a = iArr;
        int[] iArr2 = new int[NetworkQuality.values().length];
        try {
            iArr2[NetworkQuality.POOR.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[NetworkQuality.MODERATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[NetworkQuality.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[NetworkQuality.GOOD.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[NetworkQuality.EXCELLENT.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
    }
}
