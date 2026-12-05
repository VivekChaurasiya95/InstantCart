package in.swiggy.android.widget.paybill.generation.compose;

import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingButtonStyle;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingProgressButtonMode;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetState;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76099a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f76100c;

    static {
        int[] iArr = new int[GenerateBillWidgetState.values().length];
        try {
            iArr[GenerateBillWidgetState.Default.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GenerateBillWidgetState.Generate.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[GenerateBillWidgetState.Pending.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[GenerateBillWidgetState.TakingLonger.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[GenerateBillWidgetState.Retry.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[GenerateBillWidgetState.Received.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[GenerateBillWidgetState.Invalid.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f76099a = iArr;
        int[] iArr2 = new int[GenerateBillFloatingProgressButtonMode.values().length];
        try {
            iArr2[GenerateBillFloatingProgressButtonMode.Outside.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[GenerateBillFloatingProgressButtonMode.Inside.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[GenerateBillFloatingProgressButtonMode.Invalid.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        b = iArr2;
        int[] iArr3 = new int[GenerateBillFloatingButtonStyle.values().length];
        try {
            iArr3[GenerateBillFloatingButtonStyle.Icon.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[GenerateBillFloatingButtonStyle.Text.ordinal()] = 2;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[GenerateBillFloatingButtonStyle.Invalid.ordinal()] = 3;
        } catch (NoSuchFieldError unused13) {
        }
        f76100c = iArr3;
    }
}
