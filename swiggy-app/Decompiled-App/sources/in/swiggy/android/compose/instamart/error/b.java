package in.swiggy.android.compose.instamart.error;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.commons.error.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.viewmodelfactoryutils.error.j f33143a;
    public final d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f33144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f33145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.viewmodelfactoryutils.d f33146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u1 f33147f;

    public b(in.swiggy.android.viewmodelfactoryutils.error.j jVar, d0 d0Var) {
        jVar.getClass();
        d0Var.getClass();
        this.f33143a = jVar;
        this.b = d0Var;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new j(null, null, 63));
        this.f33144c = q0VarA;
        this.f33145d = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    public final void a(s sVar, in.swiggy.android.logging.error.a aVar, Integer num) {
        sVar.getClass();
        in.swiggy.android.viewmodelfactoryutils.d dVarD = this.f33143a.d(sVar, aVar, num);
        this.f33146e = dVarD;
        u1 u1Var = this.f33147f;
        if (u1Var != null) {
            u1Var.e(null);
        }
        boolean z = dVarD.f68377h.b;
        if (z) {
            this.f33147f = n.w(this.b, null, null, new InstamartComposeErrorAdapter$bind$1(this, dVarD, null), 3);
        }
        c(dVarD, z ? (in.swiggy.android.dlsutils.state.a) ((q0) dVarD.R3()).getValue() : null);
    }

    public final void b(e eVar) {
        eVar.getClass();
        in.swiggy.android.viewmodelfactoryutils.d dVar = this.f33146e;
        if (dVar == null) {
            return;
        }
        if (Intrinsics.e(eVar, c.f33148a)) {
            Function0 function0 = dVar.f68381l;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (!Intrinsics.e(eVar, d.f33149a)) {
            p.j();
            return;
        }
        Function0 function1 = ((in.swiggy.android.dlsutils.state.a) ((q0) dVar.R3()).getValue()).f45342d;
        if (function1 != null) {
            function1.invoke();
        }
    }

    public final void c(in.swiggy.android.viewmodelfactoryutils.d dVar, in.swiggy.android.dlsutils.state.a aVar) {
        String str;
        in.swiggy.android.dlsutils.state.a aVarA;
        String str2 = (String) dVar.f68375f.b;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) dVar.f68376g.b;
        if (str3 == null) {
            str3 = "";
        }
        int i2 = dVar.f68373d.b;
        String str4 = (String) dVar.f68374e.b;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) dVar.f68380k.b;
        String str6 = str5 != null ? str5 : "";
        if (aVar != null) {
            str = str4;
            aVarA = in.swiggy.android.dlsutils.state.a.a(aVar, null, null, null, null, null, 131063);
        } else {
            str = str4;
            aVarA = null;
        }
        j jVar = new j(str2, str3, i2, str, str6, aVarA);
        q0 q0Var = this.f33144c;
        q0Var.getClass();
        q0Var.l(null, jVar);
    }

    public final void d() {
        u1 u1Var = this.f33147f;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f33147f = null;
        this.f33146e = null;
    }
}
