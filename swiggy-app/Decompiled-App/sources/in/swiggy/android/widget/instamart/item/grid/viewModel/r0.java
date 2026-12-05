package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.im.multicategory.models.AnimationType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f74283a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[AnimationType.values().length];
        try {
            iArr[AnimationType.INVALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AnimationType.ANIMATION_TYPE_CONTEXTUAL_BASKET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f74283a = iArr;
        int[] iArr2 = new int[EventType.values().length];
        try {
            iArr2[EventType.IMPRESSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[EventType.CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
