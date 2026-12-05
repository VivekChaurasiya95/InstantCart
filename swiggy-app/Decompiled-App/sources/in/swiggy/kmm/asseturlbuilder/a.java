package in.swiggy.kmm.asseturlbuilder;

import in.swiggy.kmm.asseturlbuilder.assettransformers.AssetProvider;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f84689a;

    static {
        int[] iArr = new int[AssetProvider.values().length];
        try {
            iArr[AssetProvider.CLOUDINARY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f84689a = iArr;
    }
}
