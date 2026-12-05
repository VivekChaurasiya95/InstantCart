package in.swiggy.koordinates.core;

import androidx.camera.camera2.internal.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85058a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f85059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f85060d;

    public d(String str, String str2, ArrayList arrayList, List list) {
        list.getClass();
        this.f85058a = str;
        this.b = str2;
        this.f85059c = list;
        this.f85060d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f85058a, dVar.f85058a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f85059c, dVar.f85059c) && this.f85060d.equals(dVar.f85060d);
    }

    public final int hashCode() {
        String str = this.f85058a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.f85060d.hashCode() + l.d((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f85059c);
    }

    public final String toString() {
        return "GeocodedComponent(shortName=" + this.f85058a + ", longName=" + this.b + ", types=" + this.f85059c + ", bounds=" + this.f85060d + ')';
    }
}
