package in.swiggy.android.widget.instamart.item.component;

import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73988a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GradientDrawable.Orientation f73990d;

    public p(String str, String str2, String str3, GradientDrawable.Orientation orientation) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        orientation.getClass();
        this.f73988a = str;
        this.b = str2;
        this.f73989c = str3;
        this.f73990d = orientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f73988a, pVar.f73988a) && Intrinsics.e(this.b, pVar.b) && Intrinsics.e(this.f73989c, pVar.f73989c) && this.f73990d == pVar.f73990d;
    }

    public final int hashCode() {
        return this.f73990d.hashCode() + defpackage.w.b(defpackage.w.b(this.f73988a.hashCode() * 31, 31, this.b), 31, this.f73989c);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("LinearGradient(startColor=", this.f73988a, ", midColor=", this.b, ", endColor=");
        sbW.append(this.f73989c);
        sbW.append(", orientation=");
        sbW.append(this.f73990d);
        sbW.append(")");
        return sbW.toString();
    }
}
