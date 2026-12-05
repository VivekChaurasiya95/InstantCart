package androidx.collection;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f2102d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar) {
        super(gVar.f2218c);
        this.f2102d = gVar;
    }

    @Override // androidx.collection.l
    public final Object a(int i2) {
        return this.f2102d.f(i2);
    }

    @Override // androidx.collection.l
    public final void b(int i2) {
        this.f2102d.i(i2);
    }
}
