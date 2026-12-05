package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f10470a;
    public final e1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f10471c;

    public q0(e1 e1Var, q qVar, a aVar) {
        this.b = e1Var;
        qVar.getClass();
        this.f10471c = qVar;
        this.f10470a = aVar;
    }

    public static q0 i(e1 e1Var, q qVar, a aVar) {
        return new q0(e1Var, qVar, aVar);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public final void a(Object obj, Object obj2) {
        z0.k(this.b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public final void b(Object obj, j0 j0Var) {
        this.f10471c.getClass();
        androidx.activity.a.z(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public final void c(Object obj) {
        ((g1) this.b).getClass();
        f1 f1Var = ((z) obj).unknownFields;
        if (f1Var.f10414e) {
            f1Var.f10414e = false;
        }
        this.f10471c.getClass();
        androidx.activity.a.z(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public final boolean d(Object obj) {
        this.f10471c.getClass();
        androidx.activity.a.z(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public final void e(Object obj, l lVar, p pVar) {
        this.b.a(obj);
        this.f10471c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public final int f(z zVar) {
        ((g1) this.b).getClass();
        f1 f1Var = zVar.unknownFields;
        int i2 = f1Var.f10413d;
        if (i2 != -1) {
            return i2;
        }
        int iF = 0;
        for (int i3 = 0; i3 < f1Var.f10411a; i3++) {
            int i4 = f1Var.b[i3] >>> 3;
            iF += m.f(3, (ByteString) f1Var.f10412c[i3]) + m.i(i4) + m.h(2) + (m.h(1) * 2);
        }
        f1Var.f10413d = iF;
        return iF;
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public final int g(z zVar) {
        ((g1) this.b).getClass();
        return zVar.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public final boolean h(z zVar, z zVar2) {
        g1 g1Var = (g1) this.b;
        g1Var.getClass();
        f1 f1Var = zVar.unknownFields;
        g1Var.getClass();
        return f1Var.equals(zVar2.unknownFields);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public final z newInstance() {
        a aVar = this.f10470a;
        if (aVar instanceof z) {
            return ((z) aVar).i();
        }
        z zVar = (z) aVar;
        zVar.getClass();
        return ((x) zVar.c(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER)).b();
    }
}
