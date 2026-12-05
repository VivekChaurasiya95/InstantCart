package in.swiggy.dls.do_component_kit.utils.viewAnimationHelper;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f83275a;

    static {
        int[] iArr = new int[RevealDirection.values().length];
        try {
            iArr[RevealDirection.BOTTOM_TO_TOP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RevealDirection.TOP_TO_BOTTOM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RevealDirection.LEFT_TO_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RevealDirection.RIGHT_TO_LEFT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f83275a = iArr;
    }
}
