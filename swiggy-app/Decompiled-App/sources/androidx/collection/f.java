package androidx.collection;

/* JADX INFO: loaded from: classes.dex */
public final class f extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2124d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2125e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(hVar.f2139c);
        this.f2125e = hVar;
    }

    @Override // androidx.collection.l
    public final Object a(int i2) {
        int i3 = this.f2124d;
        Object obj = this.f2125e;
        switch (i3) {
            case 0:
                return ((g) obj).k(i2);
            default:
                return ((h) obj).b[i2];
        }
    }

    @Override // androidx.collection.l
    public final void b(int i2) {
        int i3 = this.f2124d;
        Object obj = this.f2125e;
        switch (i3) {
            case 0:
                ((g) obj).i(i2);
                break;
            default:
                ((h) obj).a(i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(gVar.f2218c);
        this.f2125e = gVar;
    }
}
