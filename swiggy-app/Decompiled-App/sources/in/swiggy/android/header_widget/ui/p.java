package in.swiggy.android.header_widget.ui;

import in.swiggy.android.header_widget.data.GlobalPMMHeaderTitleType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51904a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f51905c;

    static {
        int[] iArr = new int[StoryPhase.values().length];
        try {
            iArr[StoryPhase.EXPANDING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[StoryPhase.COLLAPSING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f51904a = iArr;
        int[] iArr2 = new int[GlobalPMMHeaderTitleType.values().length];
        try {
            iArr2[GlobalPMMHeaderTitleType.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[GlobalPMMHeaderTitleType.INSTAMART.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
        int[] iArr3 = new int[SurgePhase.values().length];
        try {
            iArr3[SurgePhase.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr3[SurgePhase.SLIDING_OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[SurgePhase.DOCKED.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[SurgePhase.SLIDING_IN.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[SurgePhase.HOLDING.ordinal()] = 5;
        } catch (NoSuchFieldError unused9) {
        }
        f51905c = iArr3;
    }
}
