package in.swiggy.kmm.asseturlbuilder.v2.transformer.provider;

import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.ScaleType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f84754a;

    static {
        int[] iArr = new int[ScaleType.values().length];
        try {
            iArr[ScaleType.FILL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ScaleType.FIT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ScaleType.CROP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f84754a = iArr;
    }
}
