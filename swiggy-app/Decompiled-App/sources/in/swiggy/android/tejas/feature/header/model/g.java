package in.swiggy.android.tejas.feature.header.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    private final String headerText;

    @NotNull
    private final String iconUrl;
    private final f lottie;

    @NotNull
    private final String subText;

    @NotNull
    private final String surgeType;

    @NotNull
    private final SurgeVariant variant;

    public g(String str, String str2, String str3, String str4, f fVar, SurgeVariant surgeVariant) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        surgeVariant.getClass();
        this.iconUrl = str;
        this.headerText = str2;
        this.subText = str3;
        this.surgeType = str4;
        this.lottie = fVar;
        this.variant = surgeVariant;
    }

    public final String a() {
        return this.headerText;
    }

    public final String b() {
        return this.iconUrl;
    }

    public final f c() {
        return this.lottie;
    }

    public final String d() {
        return this.subText;
    }

    public final String e() {
        return this.surgeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.iconUrl, gVar.iconUrl) && Intrinsics.e(this.headerText, gVar.headerText) && Intrinsics.e(this.subText, gVar.subText) && Intrinsics.e(this.surgeType, gVar.surgeType) && Intrinsics.e(this.lottie, gVar.lottie) && this.variant == gVar.variant;
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(this.iconUrl.hashCode() * 31, 31, this.headerText), 31, this.subText), 31, this.surgeType);
        f fVar = this.lottie;
        return this.variant.hashCode() + ((iB + (fVar == null ? 0 : fVar.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.iconUrl;
        String str2 = this.headerText;
        String str3 = this.subText;
        String str4 = this.surgeType;
        f fVar = this.lottie;
        SurgeVariant surgeVariant = this.variant;
        StringBuilder sbW = w.w("SurgeWidgetData(iconUrl=", str, ", headerText=", str2, ", subText=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", surgeType=", str4, ", lottie=");
        sbW.append(fVar);
        sbW.append(", variant=");
        sbW.append(surgeVariant);
        sbW.append(")");
        return sbW.toString();
    }
}
