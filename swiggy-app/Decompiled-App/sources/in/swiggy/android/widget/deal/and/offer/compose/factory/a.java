package in.swiggy.android.widget.deal.and.offer.compose.factory;

import in.swiggy.android.tejas.commons.reminderWidgetV2.models.CreativePositionInfo;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f70055a;

    static {
        int[] iArr = new int[CreativePositionInfo.values().length];
        try {
            iArr[CreativePositionInfo.POSITION_TOP_LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CreativePositionInfo.POSITION_BOTTOM_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CreativePositionInfo.POSITION_CENTER_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f70055a = iArr;
    }
}
