package in.swiggy.dls.componentkit.scanwidget.datamodel;

import in.swiggy.android.docamerapaybill.viewmodels.i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f81933a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f81934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f81935d;

    public c(b bVar, a aVar, i iVar, i iVar2) {
        this.f81933a = bVar;
        this.b = aVar;
        this.f81934c = iVar;
        this.f81935d = iVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return Intrinsics.e(this.f81933a, cVar.f81933a) && Intrinsics.e(this.b, cVar.b) && this.f81934c == cVar.f81934c && this.f81935d == cVar.f81935d;
        }
        return false;
    }

    public final int hashCode() {
        b bVar = this.f81933a;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        a aVar = this.b;
        return this.f81935d.hashCode() + ((this.f81934c.hashCode() + ((iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "ScanWidgetDataModel(scanBox=" + this.f81933a + ", errorState=" + this.b + ", onClick=" + this.f81934c + ", onImpression=" + this.f81935d + ")";
    }
}
