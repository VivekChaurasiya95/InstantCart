package in.swiggy.grouporder.screens;

import in.swiggy.grouporder.states.AssetType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f84538a;

    static {
        int[] iArr = new int[AssetType.values().length];
        try {
            iArr[AssetType.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AssetType.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f84538a = iArr;
    }
}
