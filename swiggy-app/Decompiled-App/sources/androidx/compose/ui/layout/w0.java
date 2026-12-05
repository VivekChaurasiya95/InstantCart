package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes3.dex */
public interface w0 {
    default long a(c0 c0Var, c0 c0Var2) {
        c0 c0VarB = b(c0Var);
        c0 c0VarB2 = b(c0Var2);
        if (c0VarB instanceof v0) {
            return ((v0) c0VarB).c(c0VarB2, 0L, true);
        }
        return c0VarB2 instanceof v0 ? ((v0) c0VarB2).c(c0VarB, 0L, true) ^ (-9223372034707292160L) : c0VarB.c(c0VarB, 0L, true);
    }

    c0 b(c0 c0Var);
}
