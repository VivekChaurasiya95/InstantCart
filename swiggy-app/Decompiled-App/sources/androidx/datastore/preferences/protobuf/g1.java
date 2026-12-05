package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends e1 {
    @Override // androidx.datastore.preferences.protobuf.e1
    public final f1 a(Object obj) {
        z zVar = (z) obj;
        f1 f1Var = zVar.unknownFields;
        if (f1Var != f1.f10410f) {
            return f1Var;
        }
        f1 f1Var2 = new f1(0, new int[8], new Object[8], true);
        zVar.unknownFields = f1Var2;
        return f1Var2;
    }
}
