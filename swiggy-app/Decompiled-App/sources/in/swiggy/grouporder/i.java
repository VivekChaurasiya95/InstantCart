package in.swiggy.grouporder;

import in.swiggy.grouporder.states.InteractionType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f84511a;

    static {
        int[] iArr = new int[InteractionType.values().length];
        try {
            iArr[InteractionType.CREATE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[InteractionType.JOIN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[InteractionType.LEAVE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[InteractionType.DELETE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[InteractionType.INVITE_MORE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[InteractionType.ERROR.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[InteractionType.NUDGE_TO_MOVE_TO_GROUP_CART.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[InteractionType.IDLE.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        f84511a = iArr;
    }
}
