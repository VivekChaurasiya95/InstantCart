package in.swiggy.android.dodineoutwidgets.models.bookingslots;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f46650a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f46651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f46652d;

    public i(e eVar, h hVar, a aVar, d dVar) {
        this.f46650a = eVar;
        this.b = hVar;
        this.f46651c = aVar;
        this.f46652d = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f46650a, iVar.f46650a) && this.b.equals(iVar.b) && Intrinsics.e(this.f46651c, iVar.f46651c) && Intrinsics.e(this.f46652d, iVar.f46652d);
    }

    public final int hashCode() {
        e eVar = this.f46650a;
        int iHashCode = (this.b.hashCode() + ((eVar == null ? 0 : eVar.hashCode()) * 31)) * 31;
        a aVar = this.f46651c;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        d dVar = this.f46652d;
        return iHashCode2 + (dVar != null ? dVar.hashCode() : 0);
    }

    public final String toString() {
        return "DineoutBookingSlotsUI(header=" + this.f46650a + ", state=" + this.b + ", slotStyle=" + this.f46651c + ", moreCTA=" + this.f46652d + ")";
    }
}
