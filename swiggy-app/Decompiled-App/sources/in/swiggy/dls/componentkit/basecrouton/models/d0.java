package in.swiggy.dls.componentkit.basecrouton.models;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f80006a;
    public final LeadingImageSize b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LeadingImageCornerSize f80007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f80008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f80009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f80010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f80011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Float f80012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Float f80013i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f80014j;

    public d0(in.swiggy.android.dls.imageloading.e eVar, LeadingImageSize leadingImageSize, LeadingImageCornerSize leadingImageCornerSize, boolean z, Integer num, Integer num2, Integer num3, Float f2, Float f3, String str) {
        leadingImageSize.getClass();
        this.f80006a = eVar;
        this.b = leadingImageSize;
        this.f80007c = leadingImageCornerSize;
        this.f80008d = z;
        this.f80009e = num;
        this.f80010f = num2;
        this.f80011g = num3;
        this.f80012h = f2;
        this.f80013i = f3;
        this.f80014j = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.f80006a, d0Var.f80006a) && this.b == d0Var.b && this.f80007c == d0Var.f80007c && this.f80008d == d0Var.f80008d && Intrinsics.e(this.f80009e, d0Var.f80009e) && Intrinsics.e(this.f80010f, d0Var.f80010f) && Intrinsics.e(this.f80011g, d0Var.f80011g) && Intrinsics.e(this.f80012h, d0Var.f80012h) && Intrinsics.e(this.f80013i, d0Var.f80013i) && Intrinsics.e(this.f80014j, d0Var.f80014j);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f80006a.hashCode() * 31)) * 31;
        LeadingImageCornerSize leadingImageCornerSize = this.f80007c;
        int iC = defpackage.w.c((iHashCode + (leadingImageCornerSize == null ? 0 : leadingImageCornerSize.hashCode())) * 31, 31, this.f80008d);
        Integer num = this.f80009e;
        int iHashCode2 = (iC + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f80010f;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f80011g;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Float f2 = this.f80012h;
        int iHashCode5 = (iHashCode4 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f80013i;
        int iHashCode6 = (iHashCode5 + (f3 == null ? 0 : f3.hashCode())) * 31;
        String str = this.f80014j;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageData(imageData=");
        sb.append(this.f80006a);
        sb.append(", size=");
        sb.append(this.b);
        sb.append(", cornerRadius=");
        sb.append(this.f80007c);
        sb.append(", withBorderAndShadow=");
        sb.append(this.f80008d);
        sb.append(", placeholderImageRes=");
        a1.A(sb, this.f80009e, ", widthPxOverride=", this.f80010f, ", heightPxOverride=");
        sb.append(this.f80011g);
        sb.append(", cornerRadiusPxOverride=");
        sb.append(this.f80012h);
        sb.append(", strokeWidthPxOverride=");
        sb.append(this.f80013i);
        sb.append(", strokeColorHex=");
        sb.append(this.f80014j);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ d0(in.swiggy.android.dls.imageloading.e eVar, LeadingImageSize leadingImageSize, LeadingImageCornerSize leadingImageCornerSize, Integer num) {
        this(eVar, leadingImageSize, leadingImageCornerSize, true, num, null, null, null, null, null);
    }
}
