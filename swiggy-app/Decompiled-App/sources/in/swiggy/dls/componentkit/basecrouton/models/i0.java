package in.swiggy.dls.componentkit.basecrouton.models;

import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NudgeVariant f80048a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f80051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f80052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f80053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0 f80054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f80055i;

    public i0(NudgeVariant nudgeVariant, String str, String str2, String str3, String str4, String str5, String str6, j0 j0Var, TextStyleV2 textStyleV2) {
        nudgeVariant.getClass();
        this.f80048a = nudgeVariant;
        this.b = str;
        this.f80049c = str2;
        this.f80050d = str3;
        this.f80051e = str4;
        this.f80052f = str5;
        this.f80053g = str6;
        this.f80054h = j0Var;
        this.f80055i = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f80048a == i0Var.f80048a && Intrinsics.e(this.b, i0Var.b) && Intrinsics.e(this.f80049c, i0Var.f80049c) && Intrinsics.e(this.f80050d, i0Var.f80050d) && Intrinsics.e(this.f80051e, i0Var.f80051e) && Intrinsics.e(this.f80052f, i0Var.f80052f) && Intrinsics.e(this.f80053g, i0Var.f80053g) && Intrinsics.e(this.f80054h, i0Var.f80054h) && this.f80055i == i0Var.f80055i;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f80048a.hashCode() * 31, 31, this.b);
        String str = this.f80049c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f80050d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f80051e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f80052f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f80053g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        j0 j0Var = this.f80054h;
        int iHashCode6 = (iHashCode5 + (j0Var == null ? 0 : j0Var.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f80055i;
        return iHashCode6 + (textStyleV2 != null ? textStyleV2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NudgeConfig(variant=");
        sb.append(this.f80048a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", subText=");
        androidx.compose.ui.unit.a.z(sb, this.f80049c, ", textColorOverride=", this.f80050d, ", subTextColorOverride=");
        androidx.compose.ui.unit.a.z(sb, this.f80051e, ", backgroundOverride=", this.f80052f, ", iconTintOverride=");
        sb.append(this.f80053g);
        sb.append(", iconAssetData=");
        sb.append(this.f80054h);
        sb.append(", textStyleOverride=");
        sb.append(this.f80055i);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ i0(NudgeVariant nudgeVariant, String str) {
        this(nudgeVariant, str, null, null, null, null, null, null, null);
    }
}
