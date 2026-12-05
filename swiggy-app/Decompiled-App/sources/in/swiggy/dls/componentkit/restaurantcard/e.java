package in.swiggy.dls.componentkit.restaurantcard;

import in.swiggy.dls.componentkit.restaurantcard.datamodel.DotIndicatorPosition;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestoNetworkState;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f81798a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[DotIndicatorPosition.values().length];
        try {
            iArr[DotIndicatorPosition.TopCenter.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DotIndicatorPosition.Hidden.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f81798a = iArr;
        int[] iArr2 = new int[RestoNetworkState.values().length];
        try {
            iArr2[RestoNetworkState.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[RestoNetworkState.LOADED.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
