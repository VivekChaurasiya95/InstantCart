package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.f2 f4709a;
    public g1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.focus.j f4710c;

    public f1(androidx.compose.ui.platform.f2 f2Var) {
        this.f4709a = f2Var;
    }

    public final g1 a() {
        g1 g1Var = this.b;
        if (g1Var != null) {
            return g1Var;
        }
        Intrinsics.l("keyboardActions");
        throw null;
    }

    public final boolean b(int i2) {
        Function1 function1;
        androidx.compose.ui.platform.f2 f2Var;
        if (i2 == 7) {
            function1 = a().f4722a;
        } else if (i2 == 2) {
            function1 = a().b;
        } else if (i2 == 6) {
            function1 = a().f4723c;
        } else if (i2 == 5) {
            function1 = a().f4724d;
        } else if (i2 == 3) {
            function1 = a().f4725e;
        } else if (i2 == 4) {
            function1 = a().f4726f;
        } else {
            if (i2 != 1 && i2 != 0) {
                defpackage.e.f("invalid ImeAction");
                return false;
            }
            function1 = null;
        }
        if (function1 != null) {
            function1.invoke(this);
            return true;
        }
        if (i2 == 6) {
            androidx.compose.ui.focus.j jVar = this.f4710c;
            if (jVar != null) {
                ((androidx.compose.ui.focus.m) jVar).j(1, true);
                return true;
            }
            Intrinsics.l("focusManager");
            throw null;
        }
        if (i2 != 5) {
            if (i2 != 7 || (f2Var = this.f4709a) == null) {
                return false;
            }
            ((androidx.compose.ui.platform.j1) f2Var).a();
            return true;
        }
        androidx.compose.ui.focus.j jVar2 = this.f4710c;
        if (jVar2 != null) {
            ((androidx.compose.ui.focus.m) jVar2).j(2, true);
            return true;
        }
        Intrinsics.l("focusManager");
        throw null;
    }
}
