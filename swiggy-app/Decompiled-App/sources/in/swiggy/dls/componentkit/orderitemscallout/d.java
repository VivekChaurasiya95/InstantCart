package in.swiggy.dls.componentkit.orderitemscallout;

import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f81433a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f81434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f81435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThemeColorMode f81436e;

    public d(f fVar, ArrayList arrayList, g gVar, e eVar, ThemeColorMode themeColorMode) {
        this.f81433a = fVar;
        this.b = arrayList;
        this.f81434c = gVar;
        this.f81435d = eVar;
        this.f81436e = themeColorMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f81433a, dVar.f81433a) && this.b.equals(dVar.b) && Intrinsics.e(this.f81434c, dVar.f81434c) && Intrinsics.e(this.f81435d, dVar.f81435d) && this.f81436e == dVar.f81436e;
    }

    public final int hashCode() {
        f fVar = this.f81433a;
        int iC = androidx.activity.a.c(this.b, (fVar == null ? 0 : fVar.hashCode()) * 31, 31);
        g gVar = this.f81434c;
        int iHashCode = (iC + (gVar == null ? 0 : gVar.hashCode())) * 31;
        e eVar = this.f81435d;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        ThemeColorMode themeColorMode = this.f81436e;
        return iHashCode2 + (themeColorMode != null ? themeColorMode.hashCode() : 0);
    }

    public final String toString() {
        return "OrderItemsCalloutDataModel(header=" + this.f81433a + ", itemGroups=" + this.b + ", summary=" + this.f81434c + ", footer=" + this.f81435d + ", themeColorMode=" + this.f81436e + ")";
    }
}
