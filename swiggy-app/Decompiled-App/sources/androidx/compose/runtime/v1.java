package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v0 f6818a;

    public v1(Function0 function0) {
        this.f6818a = new v0(function0);
    }

    public abstract w1 a(Object obj);

    public c3 b() {
        return this.f6818a;
    }

    public final w1 c(Object obj) {
        return a(obj);
    }

    public final c3 d(w1 w1Var, c3 c3Var) {
        c3 c3Var2 = null;
        c3Var2 = null;
        c3Var2 = null;
        c3Var2 = null;
        c3Var2 = null;
        c3Var2 = null;
        if (c3Var instanceof e0) {
            if (w1Var.f6827d) {
                e0 e0Var = (e0) c3Var;
                ((w2) e0Var.f6442a).setValue(w1Var.a());
                c3Var2 = e0Var;
            }
        } else if (c3Var instanceof a3) {
            if ((w1Var.b || w1Var.f6828e != null) && !w1Var.f6827d) {
                a3 a3Var = (a3) c3Var;
                if (Intrinsics.e(w1Var.a(), a3Var.f6278a)) {
                    c3Var2 = a3Var;
                }
            }
        } else if (c3Var instanceof y) {
            w1Var.getClass();
        }
        if (c3Var2 != null) {
            return c3Var2;
        }
        if (!w1Var.f6827d) {
            return new a3(w1Var.a());
        }
        Object obj = w1Var.f6828e;
        w0 w0Var = w1Var.f6826c;
        if (w0Var == null) {
            w0Var = w0.f6823f;
        }
        return new e0(new ParcelableSnapshotMutableState(obj, w0Var));
    }
}
