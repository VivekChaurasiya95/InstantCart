package in.swiggy.dls.common_component_kit.model;

import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79635a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DealNoteType f79636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f79637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f79638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f79639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f79640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f79641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f79642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextColor f79643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextStyleV2 f79644k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextColor f79645l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Boolean f79646m;

    public /* synthetic */ f(String str, String str2, DealNoteType dealNoteType, boolean z, Function1 function1, Integer num, boolean z2, boolean z3, TextStyleV2 textStyleV2, TextColor textColor, TextStyleV2 textStyleV3, TextColor textColor2, Boolean bool, int i2) {
        this(str, str2, dealNoteType, z, (i2 & 16) != 0 ? null : function1, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? false : z3, (i2 & 256) != 0 ? null : textStyleV2, (i2 & 512) != 0 ? null : textColor, (i2 & 1024) != 0 ? null : textStyleV3, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : textColor2, (i2 & 4096) != 0 ? Boolean.FALSE : bool);
    }

    public static f a(f fVar, Function1 function1) {
        String str = fVar.f79635a;
        String str2 = fVar.b;
        DealNoteType dealNoteType = fVar.f79636c;
        boolean z = fVar.f79637d;
        Integer num = fVar.f79639f;
        boolean z2 = fVar.f79640g;
        boolean z3 = fVar.f79641h;
        TextStyleV2 textStyleV2 = fVar.f79642i;
        TextColor textColor = fVar.f79643j;
        TextStyleV2 textStyleV3 = fVar.f79644k;
        TextColor textColor2 = fVar.f79645l;
        Boolean bool = fVar.f79646m;
        dealNoteType.getClass();
        return new f(str, str2, dealNoteType, z, function1, num, z2, z3, textStyleV2, textColor, textStyleV3, textColor2, bool);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f79635a, fVar.f79635a) && Intrinsics.e(this.b, fVar.b) && this.f79636c == fVar.f79636c && this.f79637d == fVar.f79637d && Intrinsics.e(this.f79638e, fVar.f79638e) && Intrinsics.e(this.f79639f, fVar.f79639f) && this.f79640g == fVar.f79640g && this.f79641h == fVar.f79641h && this.f79642i == fVar.f79642i && this.f79643j == fVar.f79643j && this.f79644k == fVar.f79644k && this.f79645l == fVar.f79645l && Intrinsics.e(this.f79646m, fVar.f79646m);
    }

    public final int hashCode() {
        String str = this.f79635a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iC = w.c((this.f79636c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.f79637d);
        Function1 function1 = this.f79638e;
        int iHashCode2 = (iC + (function1 == null ? 0 : function1.hashCode())) * 31;
        Integer num = this.f79639f;
        int iC2 = w.c(w.c((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.f79640g), 31, this.f79641h);
        TextStyleV2 textStyleV2 = this.f79642i;
        int iHashCode3 = (iC2 + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextColor textColor = this.f79643j;
        int iHashCode4 = (iHashCode3 + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f79644k;
        int iHashCode5 = (iHashCode4 + (textStyleV3 == null ? 0 : textStyleV3.hashCode())) * 31;
        TextColor textColor2 = this.f79645l;
        int iHashCode6 = (iHashCode5 + (textColor2 == null ? 0 : textColor2.hashCode())) * 31;
        Boolean bool = this.f79646m;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        boolean z = this.f79637d;
        StringBuilder sbW = w.w("DealTncDataModel(title=", this.f79635a, ", subTitle=", this.b, ", dealNoteType=");
        sbW.append(this.f79636c);
        sbW.append(", isExpanded=");
        sbW.append(z);
        sbW.append(", onClick=");
        sbW.append(this.f79638e);
        sbW.append(", backgroundColor=");
        sbW.append(this.f79639f);
        sbW.append(", hideSeparator=");
        com.airbnb.lottie.compose.a.A(sbW, this.f79640g, ", isDarkTheme=", this.f79641h, ", titleFont=");
        j4.s(this.f79643j, this.f79642i, ", titleColor=", ", subTitleFont=", sbW);
        j4.s(this.f79645l, this.f79644k, ", subTitleColor=", ", isVoucherTnC=", sbW);
        return com.appsflyer.internal.k.j(sbW, this.f79646m, ")");
    }

    public f(String str, String str2, DealNoteType dealNoteType, boolean z, Function1 function1, Integer num, boolean z2, boolean z3, TextStyleV2 textStyleV2, TextColor textColor, TextStyleV2 textStyleV3, TextColor textColor2, Boolean bool) {
        dealNoteType.getClass();
        this.f79635a = str;
        this.b = str2;
        this.f79636c = dealNoteType;
        this.f79637d = z;
        this.f79638e = function1;
        this.f79639f = num;
        this.f79640g = z2;
        this.f79641h = z3;
        this.f79642i = textStyleV2;
        this.f79643j = textColor;
        this.f79644k = textStyleV3;
        this.f79645l = textColor2;
        this.f79646m = bool;
    }
}
