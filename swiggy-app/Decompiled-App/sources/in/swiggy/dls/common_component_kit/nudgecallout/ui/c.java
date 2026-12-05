package in.swiggy.dls.common_component_kit.nudgecallout.ui;

import in.swiggy.dls.common_component_kit.model.CreativePositionInfo;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f79734a;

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
        f79734a = iArr;
    }
}
