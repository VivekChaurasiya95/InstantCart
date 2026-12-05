package in.swiggy.address.ui.map.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28920a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f28921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f28922d;

    public a(ArrayList arrayList, String str, List list, boolean z) {
        str.getClass();
        list.getClass();
        this.f28920a = arrayList;
        this.b = str;
        this.f28921c = list;
        this.f28922d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f28920a.equals(aVar.f28920a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f28921c, aVar.f28921c) && this.f28922d == aVar.f28922d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f28922d) + l.d(w.b(this.f28920a.hashCode() * 31, 31, this.b), 31, this.f28921c);
    }

    public final String toString() {
        return "Polygon(pointsList=" + this.f28920a + ", markerLabel=" + this.b + ", towers=" + this.f28921c + ", selectFromMapEnabled=" + this.f28922d + ")";
    }
}
