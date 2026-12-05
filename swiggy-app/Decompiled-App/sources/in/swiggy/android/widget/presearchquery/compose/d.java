package in.swiggy.android.widget.presearchquery.compose;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f76153a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76155d;

    public d(ArrayList arrayList, ArrayList arrayList2, int i2, int i3) {
        this.f76153a = arrayList;
        this.b = arrayList2;
        this.f76154c = i2;
        this.f76155d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f76153a.equals(dVar.f76153a) && this.b.equals(dVar.b) && this.f76154c == dVar.f76154c && this.f76155d == dVar.f76155d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f76155d) + androidx.camera.camera2.internal.l.b(this.f76154c, androidx.activity.a.c(this.b, this.f76153a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PreSearchFlowGeometry(placements=");
        sb.append(this.f76153a);
        sb.append(", lineBottoms=");
        sb.append(this.b);
        sb.append(", childBottom=");
        return androidx.compose.ui.unit.a.h(this.f76154c, this.f76155d, ", maxChildEnd=", ")", sb);
    }
}
