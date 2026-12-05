package in.swiggy.android.discovery.usecases;

import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.discovery_kit.CollectionType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f42919a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f42920c;

    static {
        int[] iArr = new int[DiscoveryType.values().length];
        try {
            iArr[DiscoveryType.LANDING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DiscoveryType.COLLECTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f42919a = iArr;
        int[] iArr2 = new int[CollectionType.values().length];
        try {
            iArr2[CollectionType.QUICKS.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[CollectionType.QUICKS_OFFERZONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
        int[] iArr3 = new int[LayoutType.values().length];
        try {
            iArr3[LayoutType.DINEOUT.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr3[LayoutType.FOOD.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[LayoutType.INSTAMART.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[LayoutType.EVENTS.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[LayoutType.GIFTING.ordinal()] = 5;
        } catch (NoSuchFieldError unused9) {
        }
        f42920c = iArr3;
    }
}
