package androidx.room;

/* JADX INFO: loaded from: classes.dex */
public final class q extends androidx.sqlite.db.a {
    public final /* synthetic */ s b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, int i2) {
        super(i2);
        this.b = sVar;
    }

    @Override // androidx.sqlite.db.a
    public final void c(androidx.sqlite.db.framework.b bVar) {
        this.b.d(new androidx.room.driver.a(bVar));
    }

    @Override // androidx.sqlite.db.a
    public final void d(androidx.sqlite.db.framework.b bVar, int i2, int i3) {
        f(bVar, i2, i3);
    }

    @Override // androidx.sqlite.db.a
    public final void e(androidx.sqlite.db.framework.b bVar) throws Throwable {
        androidx.room.driver.a aVar = new androidx.room.driver.a(bVar);
        s sVar = this.b;
        sVar.f(aVar);
        sVar.f11844g = bVar;
    }

    @Override // androidx.sqlite.db.a
    public final void f(androidx.sqlite.db.framework.b bVar, int i2, int i3) {
        this.b.e(new androidx.room.driver.a(bVar), i2, i3);
    }
}
