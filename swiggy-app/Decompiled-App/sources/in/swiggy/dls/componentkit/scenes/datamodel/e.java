package in.swiggy.dls.componentkit.scenes.datamodel;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f81961a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f81962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f81963d;

    public e(b bVar, b bVar2, b bVar3, b bVar4) {
        this.f81961a = bVar;
        this.b = bVar2;
        this.f81962c = bVar3;
        this.f81963d = bVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f81961a.equals(eVar.f81961a) && this.b.equals(eVar.b) && this.f81962c.equals(eVar.f81962c) && this.f81963d.equals(eVar.f81963d);
    }

    public final int hashCode() {
        return this.f81963d.hashCode() + ((this.f81962c.hashCode() + ((this.b.hashCode() + (this.f81961a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CountdownTimerStyle(day=" + this.f81961a + ", hour=" + this.b + ", minute=" + this.f81962c + ", second=" + this.f81963d + ")";
    }
}
