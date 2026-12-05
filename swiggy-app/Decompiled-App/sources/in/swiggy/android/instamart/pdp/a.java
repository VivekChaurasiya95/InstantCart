package in.swiggy.android.instamart.pdp;

import android.graphics.Color;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.instamart_base.product.BadgeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BadgeType f54023a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f54024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f54025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f54026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f54027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f54028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f54029h;

    public a(BadgeType badgeType, String str, String str2, String str3, String str4, int i2) {
        int color;
        str2 = (i2 & 4) != 0 ? "" : str2;
        str3 = (i2 & 8) != 0 ? "" : str3;
        str4 = (i2 & 16) != 0 ? "" : str4;
        badgeType.getClass();
        str.getClass();
        str3.getClass();
        str4.getClass();
        this.f54023a = badgeType;
        this.b = str;
        this.f54024c = str2;
        this.f54025d = str3;
        this.f54026e = str4;
        this.f54027f = !str2.equals("");
        int color2 = 0;
        try {
            color = Color.parseColor(str3);
        } catch (Exception unused) {
            color = 0;
        }
        this.f54028g = color;
        try {
            color2 = Color.parseColor(str4);
        } catch (Exception unused2) {
        }
        this.f54029h = color2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f54023a == aVar.f54023a && Intrinsics.e(this.b, aVar.b) && this.f54024c.equals(aVar.f54024c) && this.f54025d.equals(aVar.f54025d) && this.f54026e.equals(aVar.f54026e);
    }

    public final int hashCode() {
        return this.f54026e.hashCode() + w.b(w.b(w.b(this.f54023a.hashCode() * 31, 31, this.b), 31, this.f54024c), 31, this.f54025d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BadgeInfo(type=");
        sb.append(this.f54023a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", icon=");
        androidx.compose.ui.unit.a.z(sb, this.f54024c, ", textColor=", this.f54025d, ", backGroundColor=");
        return l.v(sb, this.f54026e, ")");
    }
}
