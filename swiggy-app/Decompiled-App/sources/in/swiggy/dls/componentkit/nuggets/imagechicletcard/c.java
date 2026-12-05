package in.swiggy.dls.componentkit.nuggets.imagechicletcard;

import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81212a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f81214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f81215e;

    public c(String str, String str2, String str3, TextColor textColor, g gVar, int i2) {
        str3 = (i2 & 4) != 0 ? "" : str3;
        textColor = (i2 & 8) != 0 ? null : textColor;
        gVar = (i2 & 16) != 0 ? null : gVar;
        str.getClass();
        str3.getClass();
        this.f81212a = str;
        this.b = str2;
        this.f81213c = str3;
        this.f81214d = textColor;
        this.f81215e = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f81212a, cVar.f81212a) && Intrinsics.e(this.b, cVar.b) && this.f81213c.equals(cVar.f81213c) && this.f81214d == cVar.f81214d && Intrinsics.e(this.f81215e, cVar.f81215e);
    }

    public final int hashCode() {
        int iHashCode = this.f81212a.hashCode() * 31;
        String str = this.b;
        int iB = w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f81213c);
        TextColor textColor = this.f81214d;
        int iHashCode2 = (iB + (textColor == null ? 0 : textColor.hashCode())) * 31;
        g gVar = this.f81215e;
        return iHashCode2 + (gVar != null ? gVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ImageCardOfferData(title=", this.f81212a, ", description=", this.b, ", overLine=");
        o6.y(sbW, this.f81213c, ", titleTextColor=", this.f81214d, ", offerDataModel=");
        sbW.append(this.f81215e);
        sbW.append(")");
        return sbW.toString();
    }
}
