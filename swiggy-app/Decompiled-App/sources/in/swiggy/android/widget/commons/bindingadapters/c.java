package in.swiggy.android.widget.commons.bindingadapters;

import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.model.LabelFont;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f69523a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f69524c;

    static {
        int[] iArr = new int[DlsFontV2.values().length];
        try {
            iArr[DlsFontV2.V2HeaderH2BiggerBlack.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DlsFontV2.V2HeaderH3BiggerBlack.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DlsFontV2.V2HeaderH4BiggerBlack.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f69523a = iArr;
        int[] iArr2 = new int[LabelFont.values().length];
        try {
            iArr2[LabelFont.BlackFont.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[LabelFont.Bold.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[LabelFont.ExtraBold.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[LabelFont.Light.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[LabelFont.Medium.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[LabelFont.Regular.ordinal()] = 6;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[LabelFont.SemiBold.ordinal()] = 7;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[LabelFont.DlsButtonBT2.ordinal()] = 8;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[LabelFont.DlsHeader1.ordinal()] = 9;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr2[LabelFont.DlsHeader2.ordinal()] = 10;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr2[LabelFont.DlsHeader3.ordinal()] = 11;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr2[LabelFont.DlsHeader4.ordinal()] = 12;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr2[LabelFont.DlsHeader5.ordinal()] = 13;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr2[LabelFont.DlsAC1.ordinal()] = 14;
        } catch (NoSuchFieldError unused17) {
        }
        b = iArr2;
        int[] iArr3 = new int[LabelAlignment.values().length];
        try {
            iArr3[LabelAlignment.LeftAlignment.ordinal()] = 1;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr3[LabelAlignment.RightAlignment.ordinal()] = 2;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr3[LabelAlignment.CenterAlignment.ordinal()] = 3;
        } catch (NoSuchFieldError unused20) {
        }
        f69524c = iArr3;
    }
}
