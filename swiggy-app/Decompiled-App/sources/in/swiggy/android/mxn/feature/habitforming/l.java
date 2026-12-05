package in.swiggy.android.mxn.feature.habitforming;

import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.MilestoneState;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f58906a;

    static {
        int[] iArr = new int[MilestoneState.values().length];
        try {
            iArr[MilestoneState.MILESTONE_STATE_USED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MilestoneState.MILESTONE_STATE_EXPIRED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MilestoneState.MILESTONE_STATE_UNLOCKED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[MilestoneState.MILESTONE_STATE_INTERMEDIATE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f58906a = iArr;
    }
}
