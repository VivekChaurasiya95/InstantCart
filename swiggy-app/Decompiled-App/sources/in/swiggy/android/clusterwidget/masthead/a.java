package in.swiggy.android.clusterwidget.masthead;

import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31231a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f31232c;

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
        try {
            iArr[DiscoveryType.COLLECTION_LANDING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f31231a = iArr;
        int[] iArr2 = new int[BusinessLine.values().length];
        try {
            iArr2[BusinessLine.Food.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[BusinessLine.Dineout.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[BusinessLine.Instamart.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[BusinessLine.Events.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[BusinessLine.Gifting.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
        int[] iArr3 = new int[AppType.values().length];
        try {
            iArr3[AppType.Toing.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        f31232c = iArr3;
    }
}
