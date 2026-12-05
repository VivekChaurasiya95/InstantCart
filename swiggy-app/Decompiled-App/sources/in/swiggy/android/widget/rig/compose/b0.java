package in.swiggy.android.widget.rig.compose;

import in.swiggy.android.widget.rig.compose.kit.RigBaseSlaIcon;
import in.swiggy.android.widget.rig.compose.kit.RigOptimisedHeaderPresentation;
import in.swiggy.android.widget.rig.compose.kit.RigOptimisedOfferIcon;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77432a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f77433c;

    static {
        int[] iArr = new int[RigOptimisedHeaderPresentation.values().length];
        try {
            iArr[RigOptimisedHeaderPresentation.LEGACY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RigOptimisedHeaderPresentation.V1.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f77432a = iArr;
        int[] iArr2 = new int[RigBaseSlaIcon.values().length];
        try {
            iArr2[RigBaseSlaIcon.BOLT.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[RigBaseSlaIcon.ONE_BLACK_EXPRESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
        int[] iArr3 = new int[RigOptimisedOfferIcon.values().length];
        try {
            iArr3[RigOptimisedOfferIcon.STANDARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr3[RigOptimisedOfferIcon.FLASH_DEAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        f77433c = iArr3;
    }
}
