package in.swiggy.dls.componentkit.addressSelector;

import in.swiggy.dls.componentkit.addressSelector.datamodel.IconType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f79934a;

    static {
        int[] iArr = new int[IconType.values().length];
        try {
            iArr[IconType.HOME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[IconType.WORK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[IconType.FRIENDS_AND_FAMILY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[IconType.OTHERS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f79934a = iArr;
    }
}
