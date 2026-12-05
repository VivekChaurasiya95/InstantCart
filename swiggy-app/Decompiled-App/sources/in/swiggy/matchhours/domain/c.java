package in.swiggy.matchhours.domain;

import in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.EventTriggerCtaConfigModel$EventTriggerCtaType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f85130a;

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
        f85130a = iArr;
    }
}
