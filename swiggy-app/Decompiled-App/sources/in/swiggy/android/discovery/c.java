package in.swiggy.android.discovery;

import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f41656a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[DiscoveryType.values().length];
        try {
            iArr[DiscoveryType.COLLECTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DiscoveryType.LANDING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f41656a = iArr;
        int[] iArr2 = new int[LayoutType.values().length];
        try {
            iArr2[LayoutType.DINEOUT.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[LayoutType.EVENTS.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[LayoutType.INSTAMART.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[LayoutType.FOOD.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[LayoutType.GIFTING.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
    }
}
