package in.swiggy.dls.componentkit.addressSelector.datamodel;

import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79960a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f79961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f79962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f79963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f79964f;

    public i(String str, String str2, String str3, TextColor textColor, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3) {
        this.f79960a = str;
        this.b = str2;
        this.f79961c = str3;
        this.f79962d = textColor;
        this.f79963e = textStyleV2;
        this.f79964f = textStyleV3;
    }

    public final String a() {
        return this.f79961c;
    }

    public final TextColor b() {
        return this.f79962d;
    }

    public final String c() {
        return this.b;
    }

    public final TextStyleV2 d() {
        return this.f79964f;
    }

    public final String e() {
        return this.f79960a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f79960a, iVar.f79960a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f79961c, iVar.f79961c) && this.f79962d == iVar.f79962d && this.f79963e == iVar.f79963e && this.f79964f == iVar.f79964f;
    }

    public final TextStyleV2 f() {
        return this.f79963e;
    }

    public final int hashCode() {
        String str = this.f79960a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f79961c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TextColor textColor = this.f79962d;
        int iHashCode4 = (iHashCode3 + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f79963e;
        int iHashCode5 = (iHashCode4 + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f79964f;
        return iHashCode5 + (textStyleV3 != null ? textStyleV3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SLA(value=", this.f79960a, ", unit=", this.b, ", backgroundColor=");
        o6.y(sbW, this.f79961c, ", textColor=", this.f79962d, ", valueFontName=");
        sbW.append(this.f79963e);
        sbW.append(", unitFontName=");
        sbW.append(this.f79964f);
        sbW.append(")");
        return sbW.toString();
    }
}
