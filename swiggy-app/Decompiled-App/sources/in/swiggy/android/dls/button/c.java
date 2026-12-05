package in.swiggy.android.dls.button;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ButtonType f44025a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f44027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f44028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f44029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f44030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.feature.logout.a f44031h;

    public c(ButtonType buttonType, String str, String str2, Integer num, boolean z, String str3, int i2) {
        str3 = (i2 & 32) != 0 ? null : str3;
        boolean z2 = (i2 & 64) == 0;
        in.swiggy.android.feature.logout.a aVar = (i2 & 128) != 0 ? f.f44034g : e.f44033g;
        buttonType.getClass();
        str.getClass();
        this.f44025a = buttonType;
        this.b = str;
        this.f44026c = str2;
        this.f44027d = num;
        this.f44028e = z;
        this.f44029f = str3;
        this.f44030g = z2;
        this.f44031h = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f44025a == cVar.f44025a && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f44026c, cVar.f44026c) && Intrinsics.e(this.f44027d, cVar.f44027d) && this.f44028e == cVar.f44028e && Intrinsics.e(this.f44029f, cVar.f44029f) && this.f44030g == cVar.f44030g && this.f44031h.equals(cVar.f44031h);
    }

    public final int hashCode() {
        int iB = w.b(this.f44025a.hashCode() * 31, 31, this.b);
        String str = this.f44026c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f44027d;
        int iC = w.c((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.f44028e);
        String str2 = this.f44029f;
        return this.f44031h.hashCode() + w.c((iC + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f44030g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FullWidthButtonDataModel(buttonType=");
        sb.append(this.f44025a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", subLabel=");
        androidx.activity.a.y(this.f44027d, this.f44026c, ", iconResId=", ", isEnabled=", sb);
        androidx.compose.ui.unit.a.B(sb, this.f44028e, ", strikeThroughSubLabelPrefix=", this.f44029f, ", useMediumSpacing=");
        sb.append(this.f44030g);
        sb.append(", strokeConfig=");
        sb.append(this.f44031h);
        sb.append(")");
        return sb.toString();
    }
}
