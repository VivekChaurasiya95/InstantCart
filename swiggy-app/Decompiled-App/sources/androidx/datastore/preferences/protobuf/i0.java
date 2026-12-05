package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n0[] f10431a;

    @Override // androidx.datastore.preferences.protobuf.n0
    public final x0 a(Class cls) {
        for (n0 n0Var : this.f10431a) {
            if (n0Var.b(cls)) {
                return n0Var.a(cls);
            }
        }
        kotlinx.io.a.y("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // androidx.datastore.preferences.protobuf.n0
    public final boolean b(Class cls) {
        for (n0 n0Var : this.f10431a) {
            if (n0Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
