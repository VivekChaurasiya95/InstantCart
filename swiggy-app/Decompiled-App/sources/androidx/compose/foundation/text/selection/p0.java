package androidx.compose.foundation.text.selection;

import androidx.camera.camera2.internal.u1;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarHandlerState;
import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.m2;
import androidx.compose.foundation.text.s2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {
    public boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s2 f5193a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i1 f5195d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f5197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.compose.ui.platform.b1 f5198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public kotlinx.coroutines.d0 f5199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f5200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.compose.ui.hapticfeedback.a f5201j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.compose.ui.focus.r f5202k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h1 f5203l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h1 f5204m;
    public long n;
    public androidx.compose.ui.text.a1 o;
    public long p;
    public final h1 q;
    public final h1 r;
    public int s;
    public androidx.compose.ui.text.input.y t;
    public u1 u;
    public androidx.compose.ui.text.a1 v;
    public final h1 w;
    public final androidx.compose.foundation.text.contextmenu.modifier.q x;
    public final o0 y;
    public final com.bumptech.glide.manager.q z;
    public androidx.compose.ui.text.input.r b = androidx.compose.foundation.text.x.f5275c;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function1 f5194c = new androidx.compose.foundation.text.v0(8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1 f5196e = androidx.compose.runtime.t.p(new androidx.compose.ui.text.input.y(7, (String) null, 0));

    public p0(s2 s2Var) {
        this.f5193a = s2Var;
        Boolean bool = Boolean.TRUE;
        this.f5203l = androidx.compose.runtime.t.p(bool);
        this.f5204m = androidx.compose.runtime.t.p(bool);
        this.n = 0L;
        this.p = 0L;
        this.q = androidx.compose.runtime.t.p(null);
        this.r = androidx.compose.runtime.t.p(null);
        this.s = -1;
        this.t = new androidx.compose.ui.text.input.y(7, (String) null, 0L);
        this.w = androidx.compose.runtime.t.p(Boolean.FALSE);
        androidx.compose.foundation.text.contextmenu.modifier.q qVar = new androidx.compose.foundation.text.contextmenu.modifier.q();
        qVar.b = ToolbarHandlerState.Uninitialized;
        this.x = qVar;
        this.y = new o0(this);
        this.z = new com.bumptech.glide.manager.q(this);
    }

    public static final Pair a(p0 p0Var) {
        String str;
        androidx.compose.ui.text.a1 a1Var;
        androidx.compose.ui.text.h hVarN = p0Var.n();
        if (hVarN == null || (str = hVarN.b) == null || (a1Var = p0Var.v) == null) {
            return null;
        }
        long j2 = a1Var.f8309a;
        return new Pair(str, new androidx.compose.ui.text.a1(com.facebook.appevents.j.e(p0Var.b.b((int) (j2 >> 32)), p0Var.b.b((int) (j2 & 4294967295L)))));
    }

    public static final void b(p0 p0Var, androidx.compose.ui.text.a1 a1Var) {
        androidx.compose.ui.text.h hVarN;
        String str;
        kotlinx.coroutines.d0 d0Var;
        if (a1Var == null) {
            return;
        }
        long j2 = a1Var.f8309a;
        m mVar = p0Var.f5200i;
        if (mVar == null || (hVarN = p0Var.n()) == null || (str = hVarN.b) == null) {
            return;
        }
        androidx.compose.ui.text.input.r rVar = p0Var.b;
        long jE = com.facebook.appevents.j.e(rVar.b((int) (j2 >> 32)), rVar.b((int) (j2 & 4294967295L)));
        if (str.length() <= 0 || androidx.compose.ui.text.a1.c(jE) || (d0Var = p0Var.f5199h) == null) {
            return;
        }
        kotlinx.coroutines.n.w(d0Var, null, null, new TextFieldSelectionManager$maybeSuggestSelection$1(mVar, str, jE, a1Var, p0Var, rVar, null), 3);
    }

    public static final long c(p0 p0Var, androidx.compose.ui.text.input.y yVar, long j2, boolean z, boolean z2, defpackage.e eVar, boolean z3, androidx.compose.ui.hapticfeedback.b bVar) {
        m2 m2VarD;
        char c2;
        t tVar;
        androidx.compose.ui.hapticfeedback.a aVar;
        s sVarB;
        s sVarC;
        s sVarC2;
        s sVarB2;
        i1 i1Var = p0Var.f5195d;
        if (i1Var == null || (m2VarD = i1Var.d()) == null) {
            return androidx.compose.ui.text.a1.b;
        }
        androidx.compose.ui.text.input.r rVar = p0Var.b;
        long j3 = yVar.b;
        androidx.compose.ui.text.h hVar = yVar.f8540a;
        int i2 = androidx.compose.ui.text.a1.f8308c;
        long jE = com.facebook.appevents.j.e(rVar.b((int) (j3 >> 32)), p0Var.b.b((int) (j3 & 4294967295L)));
        boolean z4 = false;
        int iB = m2VarD.b(j2, false);
        int i3 = (z2 || z) ? iB : (int) (jE >> 32);
        int i4 = (!z2 || z) ? iB : (int) (jE & 4294967295L);
        u1 u1Var = p0Var.u;
        int i5 = -1;
        if (z || u1Var == null) {
            c2 = ' ';
        } else {
            c2 = ' ';
            int i6 = p0Var.s;
            if (i6 != -1) {
                i5 = i6;
            }
        }
        u1 u1VarC = com.payu.crashlogger.e.C(m2VarD.f4920a, i3, i4, i5, jE, z, z2);
        if (u1VarC.y(u1Var)) {
            p0Var.u = u1VarC;
            p0Var.s = iB;
            switch (eVar.f27403a) {
                case 10:
                    tVar = new t(u1VarC.s().b(u1VarC.s().g()), u1VarC.n().b(u1VarC.n().f()), u1VarC.k() == CrossStatus.CROSSED);
                    break;
                case 11:
                    tVar = _COROUTINE.a.b(u1VarC, u.f5217c);
                    break;
                case 12:
                    tVar = _COROUTINE.a.b(u1VarC, u.b);
                    break;
                default:
                    tVar = u1VarC.q();
                    if (tVar != null) {
                        if (u1VarC.v()) {
                            sVarB = tVar.c();
                            sVarC = _COROUTINE.a.c(u1VarC, u1VarC.s(), sVarB);
                            sVarB2 = tVar.b();
                            sVarC2 = sVarC;
                        } else {
                            sVarB = tVar.b();
                            sVarC = _COROUTINE.a.c(u1VarC, u1VarC.n(), sVarB);
                            sVarC2 = tVar.c();
                            sVarB2 = sVarC;
                        }
                        if (!Intrinsics.e(sVarC, sVarB)) {
                            tVar = _COROUTINE.a.p(new t(sVarC2, sVarB2, u1VarC.k() == CrossStatus.CROSSED || (u1VarC.k() == CrossStatus.COLLAPSED && sVarC2.a() > sVarB2.a())), u1VarC);
                        }
                    } else {
                        tVar = _COROUTINE.a.b(u1VarC, u.f5217c);
                    }
                    break;
            }
            long jE2 = com.facebook.appevents.j.e(p0Var.b.a(tVar.c().a()), p0Var.b.a(tVar.b().a()));
            if (!androidx.compose.ui.text.a1.b(jE2, j3)) {
                boolean z5 = androidx.compose.ui.text.a1.g(jE2) != androidx.compose.ui.text.a1.g(j3) && androidx.compose.ui.text.a1.b(com.facebook.appevents.j.e((int) (4294967295L & jE2), (int) (jE2 >> c2)), j3);
                boolean z6 = androidx.compose.ui.text.a1.c(jE2) && androidx.compose.ui.text.a1.c(j3);
                if (z3 && hVar.b.length() > 0 && !z5 && !z6 && bVar != null && (aVar = p0Var.f5201j) != null) {
                    ((androidx.compose.ui.hapticfeedback.c) aVar).a(bVar.c());
                }
                p0Var.f5194c.invoke(e(hVar, jE2));
                p0Var.v = new androidx.compose.ui.text.a1(jE2);
                if (!z3) {
                    p0Var.u(!androidx.compose.ui.text.a1.c(jE2));
                }
                i1 i1Var2 = p0Var.f5195d;
                if (i1Var2 != null) {
                    ((w2) i1Var2.q).setValue(Boolean.valueOf(z3));
                }
                i1 i1Var3 = p0Var.f5195d;
                if (i1Var3 != null) {
                    ((w2) i1Var3.f4767m).setValue(Boolean.valueOf(!androidx.compose.ui.text.a1.c(jE2) && in.swiggy.android.feature.logout.a.L(p0Var, true)));
                }
                i1 i1Var4 = p0Var.f5195d;
                if (i1Var4 != null) {
                    ((w2) i1Var4.n).setValue(Boolean.valueOf(!androidx.compose.ui.text.a1.c(jE2) && in.swiggy.android.feature.logout.a.L(p0Var, false)));
                }
                i1 i1Var5 = p0Var.f5195d;
                if (i1Var5 != null) {
                    if (androidx.compose.ui.text.a1.c(jE2) && in.swiggy.android.feature.logout.a.L(p0Var, true)) {
                        z4 = true;
                    }
                    ((w2) i1Var5.o).setValue(Boolean.valueOf(z4));
                }
                return jE2;
            }
        }
        return j3;
    }

    public static androidx.compose.ui.text.input.y e(androidx.compose.ui.text.h hVar, long j2) {
        return new androidx.compose.ui.text.input.y(hVar, j2, (androidx.compose.ui.text.a1) null);
    }

    public final kotlinx.coroutines.u1 d(boolean z) {
        kotlinx.coroutines.d0 d0Var = this.f5199h;
        if (d0Var != null) {
            return kotlinx.coroutines.n.w(d0Var, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionManager$copy$1(this, z, null), 1);
        }
        return null;
    }

    public final void f() {
        kotlinx.coroutines.d0 d0Var = this.f5199h;
        if (d0Var != null) {
            kotlinx.coroutines.n.w(d0Var, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionManager$cut$1(this, null), 1);
        }
    }

    public final void g(androidx.compose.ui.geometry.b bVar) {
        if (!androidx.compose.ui.text.a1.c(o().b)) {
            i1 i1Var = this.f5195d;
            m2 m2VarD = i1Var != null ? i1Var.d() : null;
            int iE = (bVar == null || m2VarD == null) ? androidx.compose.ui.text.a1.e(o().b) : this.b.a(m2VarD.b(bVar.f6991a, true));
            androidx.compose.ui.text.input.y yVarA = androidx.compose.ui.text.input.y.a(o(), null, com.facebook.appevents.j.e(iE, iE), 5);
            this.f5194c.invoke(yVarA);
            this.v = new androidx.compose.ui.text.a1(yVarA.b);
        }
        r((bVar == null || o().f8540a.b.length() <= 0) ? HandleState.None : HandleState.Cursor);
        u(false);
    }

    public final void h(boolean z) {
        androidx.compose.ui.focus.r rVar;
        i1 i1Var = this.f5195d;
        if (i1Var != null && !i1Var.b() && (rVar = this.f5202k) != null) {
            androidx.compose.ui.focus.r.a(rVar);
        }
        this.t = o();
        u(z);
        r(HandleState.Selection);
    }

    public final androidx.compose.ui.q i() {
        if (!l()) {
            return androidx.compose.ui.n.b;
        }
        return androidx.compose.foundation.text.contextmenu.modifier.o.a(androidx.compose.foundation.text.contextmenu.modifier.k.b(new TextFieldSelectionManager$contextMenuAreaModifier$1(this, null)), this.x, new TextFieldSelectionManager$contextMenuAreaModifier$2(this, null), new TextFieldSelectionManager$contextMenuAreaModifier$3(this, null), new androidx.compose.foundation.text.a0(this, 1));
    }

    public final androidx.compose.ui.geometry.b j() {
        return (androidx.compose.ui.geometry.b) ((w2) this.r).getValue();
    }

    public final boolean k() {
        return ((Boolean) ((w2) this.f5203l).getValue()).booleanValue();
    }

    public final boolean l() {
        return ((Boolean) ((w2) this.f5204m).getValue()).booleanValue();
    }

    public final long m(boolean z) {
        m2 m2VarD;
        long j2;
        i1 i1Var = this.f5195d;
        if (i1Var == null || (m2VarD = i1Var.d()) == null) {
            return 9205357640488583168L;
        }
        androidx.compose.ui.text.x0 x0Var = m2VarD.f4920a;
        androidx.compose.ui.text.h hVarN = n();
        if (hVarN == null) {
            return 9205357640488583168L;
        }
        if (!Intrinsics.e(hVarN.b, x0Var.f8700a.f8684a.b)) {
            return 9205357640488583168L;
        }
        androidx.compose.ui.text.input.y yVarO = o();
        if (z) {
            long j3 = yVarO.b;
            int i2 = androidx.compose.ui.text.a1.f8308c;
            j2 = j3 >> 32;
        } else {
            long j4 = yVarO.b;
            int i3 = androidx.compose.ui.text.a1.f8308c;
            j2 = j4 & 4294967295L;
        }
        return com.payu.otpparser.d.L(x0Var, this.b.b((int) j2), z, androidx.compose.ui.text.a1.g(o().b));
    }

    public final androidx.compose.ui.text.h n() {
        i1 i1Var = this.f5195d;
        if (i1Var != null) {
            return i1Var.f4756a.f5006a;
        }
        return null;
    }

    public final androidx.compose.ui.text.input.y o() {
        return (androidx.compose.ui.text.input.y) ((w2) this.f5196e).getValue();
    }

    public final void p() {
        kotlinx.coroutines.u1 u1Var;
        androidx.compose.foundation.text.contextmenu.modifier.p pVar = this.x.f4669a;
        if (pVar == null || (u1Var = pVar.u) == null) {
            return;
        }
        u1Var.e(null);
        pVar.u = null;
    }

    public final void q() {
        kotlinx.coroutines.d0 d0Var = this.f5199h;
        if (d0Var != null) {
            kotlinx.coroutines.n.w(d0Var, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionManager$paste$1(this, null), 1);
        }
    }

    public final void r(HandleState handleState) {
        i1 i1Var = this.f5195d;
        if (i1Var != null) {
            if (i1Var.a() == handleState) {
                i1Var = null;
            }
            if (i1Var != null) {
                ((w2) i1Var.f4765k).setValue(handleState);
            }
        }
    }

    public final void s() {
        i1 i1Var;
        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
        try {
            if (!l() || ((i1Var = this.f5195d) != null && !((Boolean) ((w2) i1Var.q).getValue()).booleanValue())) {
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            } else {
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                this.x.a();
            }
        } catch (Throwable th) {
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(ContinuationImpl continuationImpl) {
        TextFieldSelectionManager$updateClipboardEntry$1 textFieldSelectionManager$updateClipboardEntry$1;
        if (continuationImpl instanceof TextFieldSelectionManager$updateClipboardEntry$1) {
            textFieldSelectionManager$updateClipboardEntry$1 = (TextFieldSelectionManager$updateClipboardEntry$1) continuationImpl;
            int i2 = textFieldSelectionManager$updateClipboardEntry$1.f5112d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                textFieldSelectionManager$updateClipboardEntry$1.f5112d = i2 - Integer.MIN_VALUE;
            } else {
                textFieldSelectionManager$updateClipboardEntry$1 = new TextFieldSelectionManager$updateClipboardEntry$1(this, continuationImpl);
            }
        } else {
            textFieldSelectionManager$updateClipboardEntry$1 = new TextFieldSelectionManager$updateClipboardEntry$1(this, continuationImpl);
        }
        Object objValueOf = textFieldSelectionManager$updateClipboardEntry$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = textFieldSelectionManager$updateClipboardEntry$1.f5112d;
        if (i3 == 0) {
            kotlin.l.b(objValueOf);
            androidx.compose.ui.platform.b1 b1Var = this.f5198g;
            if (b1Var != null) {
                textFieldSelectionManager$updateClipboardEntry$1.f5110a = this;
                textFieldSelectionManager$updateClipboardEntry$1.f5112d = 1;
                objValueOf = Boolean.valueOf(androidx.compose.foundation.internal.b.a(b1Var));
                if (objValueOf == obj) {
                    return obj;
                }
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = textFieldSelectionManager$updateClipboardEntry$1.f5110a;
        kotlin.l.b(objValueOf);
        Boolean bool = (Boolean) objValueOf;
        bool.getClass();
        ((w2) this.w).setValue(bool);
        return Unit.f87273a;
    }

    public final void u(boolean z) {
        i1 i1Var = this.f5195d;
        if (i1Var != null) {
            ((w2) i1Var.f4766l).setValue(Boolean.valueOf(z));
        }
        if (z) {
            s();
        } else {
            p();
        }
    }
}
