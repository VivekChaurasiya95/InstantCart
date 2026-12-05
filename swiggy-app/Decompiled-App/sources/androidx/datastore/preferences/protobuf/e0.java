package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {
    public static b a(long j2, Object obj) {
        b bVar = (b) ((b0) m1.f10448c.h(j2, obj));
        if (bVar.b()) {
            return bVar;
        }
        w0 w0Var = (w0) bVar;
        int size = w0Var.size();
        w0 w0VarG = w0Var.g(size == 0 ? 10 : size * 2);
        m1.o(obj, j2, w0VarG);
        return w0VarG;
    }
}
