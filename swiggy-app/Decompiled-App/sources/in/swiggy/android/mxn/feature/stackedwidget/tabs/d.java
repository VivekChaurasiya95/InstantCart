package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import defpackage.w;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59241a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f59242c;

    public d(ArrayList arrayList, int i2, int i3) {
        this.f59241a = i2;
        this.b = i3;
        this.f59242c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f59241a == dVar.f59241a && this.b == dVar.b && this.f59242c.equals(dVar.f59242c);
    }

    public final int hashCode() {
        return this.f59242c.hashCode() + androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f59241a) * 31, 31);
    }

    public final String toString() {
        return androidx.activity.a.l(")", w.u("DineoutIndicatorBarStyle(color=", ", heightPx=", this.f59241a, this.b, ", cornerRadiiPx="), this.f59242c);
    }
}
