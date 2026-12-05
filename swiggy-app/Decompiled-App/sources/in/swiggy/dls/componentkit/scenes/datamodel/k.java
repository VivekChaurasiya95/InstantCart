package in.swiggy.dls.componentkit.scenes.datamodel;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f81972a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f81973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f81974d;

    public k(j jVar, j jVar2, j jVar3, j jVar4) {
        this.f81972a = jVar;
        this.b = jVar2;
        this.f81973c = jVar3;
        this.f81974d = jVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f81972a.equals(kVar.f81972a) && this.b.equals(kVar.b) && this.f81973c.equals(kVar.f81973c) && this.f81974d.equals(kVar.f81974d);
    }

    public final int hashCode() {
        return this.f81974d.hashCode() + ((this.f81973c.hashCode() + ((this.b.hashCode() + (this.f81972a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "WidgetBorderStyle(top=" + this.f81972a + ", bottom=" + this.b + ", left=" + this.f81973c + ", right=" + this.f81974d + ")";
    }
}
