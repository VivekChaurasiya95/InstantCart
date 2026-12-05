package in.swiggy.android.widget.reminder.nudge.v2.compose;

import in.swiggy.android.tejas.commons.reminderWidgetV2.models.CreativePositionInfo;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.MediaCreativeTypeInfo;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.ReminderWidgetV2DataInfo$ViewType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76710a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f76711c;

    static {
        int[] iArr = new int[ReminderWidgetV2DataInfo$ViewType.values().length];
        try {
            iArr[ReminderWidgetV2DataInfo$ViewType.VIEW_TYPE_COMPACT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f76710a = iArr;
        int[] iArr2 = new int[MediaCreativeTypeInfo.values().length];
        try {
            iArr2[MediaCreativeTypeInfo.Invalid.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[MediaCreativeTypeInfo.Image.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[MediaCreativeTypeInfo.Lottie.ordinal()] = 3;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[MediaCreativeTypeInfo.Video.ordinal()] = 4;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[MediaCreativeTypeInfo.Unrecognized.ordinal()] = 5;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
        int[] iArr3 = new int[CreativePositionInfo.values().length];
        try {
            iArr3[CreativePositionInfo.POSITION_INVALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[CreativePositionInfo.POSITION_TOP_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[CreativePositionInfo.POSITION_TOP_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[CreativePositionInfo.POSITION_BOTTOM_LEFT.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[CreativePositionInfo.POSITION_BOTTOM_RIGHT.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[CreativePositionInfo.POSITION_CENTER_RIGHT.ordinal()] = 6;
        } catch (NoSuchFieldError unused12) {
        }
        f76711c = iArr3;
    }
}
