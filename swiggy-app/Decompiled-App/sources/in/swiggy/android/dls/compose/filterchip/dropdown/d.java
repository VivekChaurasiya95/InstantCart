package in.swiggy.android.dls.compose.filterchip.dropdown;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.widget.instamart.item.kit.marker.c {
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f44224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f44225d;

    public d(f fVar, List list, String str) {
        this.b = fVar;
        this.f44224c = list;
        this.f44225d = str;
    }

    public static d K(d dVar, f fVar, ArrayList arrayList, int i2) {
        if ((i2 & 1) != 0) {
            fVar = dVar.b;
        }
        List list = arrayList;
        if ((i2 & 2) != 0) {
            list = dVar.f44224c;
        }
        return new d(fVar, list, dVar.f44225d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.b.equals(dVar.b) && this.f44224c.equals(dVar.f44224c) && this.f44225d.equals(dVar.f44225d);
    }

    public final int hashCode() {
        return this.f44225d.hashCode() + androidx.camera.camera2.internal.l.d(this.b.hashCode() * 31, 31, this.f44224c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WithCta(radioGroup=");
        sb.append(this.b);
        sb.append(", checkboxes=");
        sb.append(this.f44224c);
        sb.append(", actionButtonText=");
        return androidx.camera.camera2.internal.l.v(sb, this.f44225d, ")");
    }
}
