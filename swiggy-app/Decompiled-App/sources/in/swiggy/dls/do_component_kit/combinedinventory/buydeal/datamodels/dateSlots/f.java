package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f82556a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f82557c;

    public f(d dVar, d dVar2, d dVar3) {
        this.f82556a = dVar;
        this.b = dVar2;
        this.f82557c = dVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f82556a.equals(fVar.f82556a) && this.b.equals(fVar.b) && this.f82557c.equals(fVar.f82557c);
    }

    public final int hashCode() {
        return this.f82557c.hashCode() + ((this.b.hashCode() + (this.f82556a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SlotStylesDataModel(selectedStyles=" + this.f82556a + ", defaultStyles=" + this.b + ", disabledStyles=" + this.f82557c + ")";
    }
}
