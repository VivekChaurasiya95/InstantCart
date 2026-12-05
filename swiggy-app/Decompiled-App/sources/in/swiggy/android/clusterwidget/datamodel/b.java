package in.swiggy.android.clusterwidget.datamodel;

import android.graphics.drawable.GradientDrawable;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends in.swiggy.android.widget.rxcards.viewmodels.rig.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31144a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GradientDrawable.Orientation f31146d;

    public b(String str, String str2, String str3, GradientDrawable.Orientation orientation) {
        str.getClass();
        str3.getClass();
        orientation.getClass();
        this.f31144a = str;
        this.b = str2;
        this.f31145c = str3;
        this.f31146d = orientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f31144a, bVar.f31144a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f31145c, bVar.f31145c) && this.f31146d == bVar.f31146d;
    }

    public final int hashCode() {
        int iHashCode = this.f31144a.hashCode() * 31;
        String str = this.b;
        return this.f31146d.hashCode() + w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f31145c);
    }

    public final String toString() {
        StringBuilder sbW = w.w("LinearGradient(startColor=", this.f31144a, ", midColor=", this.b, ", endColor=");
        sbW.append(this.f31145c);
        sbW.append(", orientation=");
        sbW.append(this.f31146d);
        sbW.append(")");
        return sbW.toString();
    }
}
