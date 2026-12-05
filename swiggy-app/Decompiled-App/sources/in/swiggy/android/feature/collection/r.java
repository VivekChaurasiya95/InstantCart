package in.swiggy.android.feature.collection;

import in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.EventTriggerCtaConfigModel$EventTriggerCtaType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48150a;

    static {
        int[] iArr = new int[EventTriggerCtaConfigModel$EventTriggerCtaType.values().length];
        try {
            iArr[EventTriggerCtaConfigModel$EventTriggerCtaType.SWIPE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EventTriggerCtaConfigModel$EventTriggerCtaType.STATIC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f48150a = iArr;
    }
}
