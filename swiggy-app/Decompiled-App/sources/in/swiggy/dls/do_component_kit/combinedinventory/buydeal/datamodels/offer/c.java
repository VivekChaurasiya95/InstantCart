package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer;

import androidx.camera.camera2.internal.l;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.f;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f82575a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f82576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f82577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f82578e;

    public c(d dVar, d dVar2, List list, b bVar, f fVar) {
        this.f82575a = dVar;
        this.b = dVar2;
        this.f82576c = list;
        this.f82577d = bVar;
        this.f82578e = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f82575a.equals(cVar.f82575a) && this.b.equals(cVar.b) && this.f82576c.equals(cVar.f82576c) && Intrinsics.e(this.f82577d, cVar.f82577d) && Intrinsics.e(this.f82578e, cVar.f82578e);
    }

    public final int hashCode() {
        int iD = l.d((this.b.hashCode() + (this.f82575a.hashCode() * 31)) * 31, 31, this.f82576c);
        b bVar = this.f82577d;
        int iHashCode = (iD + (bVar == null ? 0 : bVar.hashCode())) * 31;
        f fVar = this.f82578e;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        return "DealOfferListItemDataModel(header=" + this.f82575a + ", disabledHeader=" + this.b + ", offerDetailsList=" + this.f82576c + ", footer=" + this.f82577d + ", slotStylesDataModel=" + this.f82578e + ")";
    }
}
