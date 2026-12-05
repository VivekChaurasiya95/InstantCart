package in.swiggy.android.widget.faq.compose;

import androidx.compose.runtime.y2;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71427a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f71428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y2 f71429d;

    public g(String str, String str2, d dVar, y2 y2Var) {
        str.getClass();
        y2Var.getClass();
        this.f71427a = str;
        this.b = str2;
        this.f71428c = dVar;
        this.f71429d = y2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f71427a, gVar.f71427a) && this.b.equals(gVar.b) && this.f71428c.equals(gVar.f71428c) && Intrinsics.e(this.f71429d, gVar.f71429d);
    }

    public final int hashCode() {
        return this.f71429d.hashCode() + ((this.f71428c.hashCode() + w.b(this.f71427a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("FaqItemData(title=", this.f71427a, ", subText=", this.b, ", hyperlink=");
        sbW.append(this.f71428c);
        sbW.append(", expanded=");
        sbW.append(this.f71429d);
        sbW.append(")");
        return sbW.toString();
    }
}
