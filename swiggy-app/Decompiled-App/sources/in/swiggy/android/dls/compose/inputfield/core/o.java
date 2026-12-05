package in.swiggy.android.dls.compose.inputfield.core;

import android.content.Context;
import android.view.View;
import androidx.compose.animation.core.m0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.text.e0;
import androidx.compose.foundation.text.f1;
import androidx.compose.foundation.text.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.input.y;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.compose.inputfield.model.w;
import in.swiggy.android.dls.compose.inputfield.model.x;
import in.swiggy.android.dls.compose.inputfield.model.z;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.network.interceptors.v;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.dls.icon.compose.b f44381a;

    static {
        in.swiggy.android.dls.icon.compose.b bVar = v.f60257a;
        if (bVar == null) {
            bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_16dp);
            v.f60257a = bVar;
        }
        f44381a = bVar;
    }

    public static final void a(final com.facebook.appevents.j jVar, final in.swiggy.android.dls.compose.inputfield.model.l lVar, final Function1 function1, final Function1 function2, final y yVar, final androidx.compose.ui.focus.r rVar, final boolean z, final Function1 function3, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        Function1 function4;
        boolean z2;
        in.swiggy.android.dls.cardcontainer.k kVar;
        in.swiggy.android.dls.cardcontainer.k kVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2139357812);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(jVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(yVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.g(rVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.h(z) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            function4 = function3;
            i3 |= i0Var.i(function4) ? 8388608 : 4194304;
        } else {
            function4 = function3;
        }
        if ((100663296 & i2) == 0) {
            i3 |= i0Var.h(true) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i3 |= i0Var.g(null) ? 536870912 : 268435456;
        }
        int i4 = i3;
        if ((306783379 & i4) == 306783378 && i0Var.I()) {
            i0Var.c0();
        } else {
            int i5 = i4 & 14;
            i0Var.j0(-608338969);
            boolean z3 = jVar instanceof in.swiggy.android.dls.compose.inputfield.model.o;
            in.swiggy.android.dls.cardcontainer.p pVar = in.swiggy.android.dls.cardcontainer.n.b;
            if (z3) {
                z zVar = ((in.swiggy.android.dls.compose.inputfield.model.o) jVar).f44415c.f44421c;
                if (zVar instanceof in.swiggy.android.dls.compose.inputfield.model.y) {
                    kVar2 = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BORDER_TERTIARY);
                } else if (zVar instanceof x) {
                    kVar2 = ((x) zVar).f44437c ? new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_NEGATIVE) : new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.SPECIAL_BUTTON_TEXT);
                } else if (!(zVar instanceof w)) {
                    androidx.work.impl.model.p.j();
                    return;
                } else if (((w) zVar).f44434d) {
                    kVar2 = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_NEGATIVE);
                } else {
                    z2 = z3;
                }
                z2 = z3;
                pVar = kVar2;
            } else {
                if (!(jVar instanceof in.swiggy.android.dls.compose.inputfield.model.n)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                in.swiggy.android.dls.compose.inputfield.model.n nVar = (in.swiggy.android.dls.compose.inputfield.model.n) jVar;
                in.swiggy.android.dls.compose.inputfield.model.h hVarA = nVar.b0().a();
                z2 = z3;
                if (hVarA instanceof in.swiggy.android.dls.compose.inputfield.model.g) {
                    kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BORDER_TERTIARY);
                } else if (hVarA instanceof in.swiggy.android.dls.compose.inputfield.model.f) {
                    kVar = ((in.swiggy.android.dls.compose.inputfield.model.f) nVar.b0().a()).b() ? new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_NEGATIVE) : new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.SPECIAL_BUTTON_TEXT);
                } else if (!(hVarA instanceof in.swiggy.android.dls.compose.inputfield.model.e)) {
                    androidx.work.impl.model.p.j();
                    return;
                } else if (((in.swiggy.android.dls.compose.inputfield.model.e) nVar.b0().a()).c()) {
                    kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_NEGATIVE);
                }
                pVar = kVar;
            }
            i0Var.j0(158714056);
            z2 z2Var = k0.f44780a;
            com.bumptech.glide.d dVar = z2 ? new in.swiggy.android.dls.cardcontainer.d(((j0) i0Var.k(z2Var)).f44774d) : in.swiggy.android.dls.cardcontainer.f.n;
            i0Var.s(false);
            in.swiggy.android.dls.cardcontainer.a aVar = new in.swiggy.android.dls.cardcontainer.a(pVar, dVar, in.swiggy.android.dls.cardcontainer.h.f44054a, CardThemeColor.COLOR_BACKGROUND_PRIMARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
            i0Var.s(false);
            float fB = com.facebook.appevents.f.B(i0Var);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            com.facebook.appevents.c.a(aVar, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), androidx.compose.runtime.internal.g.d(-1553716464, new k(jVar, z, function1, function2, rVar, yVar, function4), i0Var), i0Var, 384);
            com.facebook.appevents.f.b(jVar, n2.z(nVar2, androidx.compose.ui.b.f6890m, 2), i0Var, i5 | 48);
            j0 j0Var = (j0) i0Var.k(z2Var);
            if (lVar.f44403a != null) {
                i0Var.j0(1849434622);
                Object objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.analytics.newrelic.h(12);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                n1.a(i0Var, androidx.compose.foundation.p.d(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -kotlin.jvm.internal.m.j(i0Var, j0Var.f44775e), 1, n2.g(n2.e(androidx.compose.ui.semantics.r.a(nVar2, (Function1) objU), 1.0f), kotlin.jvm.internal.m.j(i0Var, j0Var.f44775e))), lVar.f44404c, androidx.compose.ui.graphics.i0.b));
                s.b(lVar, i0Var, (i4 & 112) | 6);
            }
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.inputfield.core.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    o.a(jVar, lVar, function1, function2, yVar, rVar, z, function3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01b4 A[PHI: r23
  0x01b4: PHI (r23v1 boolean) = (r23v0 boolean), (r23v3 boolean) binds: [B:134:0x01e1, B:121:0x01b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:186:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x012f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0131  */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x0131, please report this as an issue */
    public static final void b(final com.facebook.appevents.j jVar, final androidx.compose.ui.q qVar, final Function1 function1, final Function1 function2, final androidx.compose.ui.focus.r rVar, final h1 h1Var, Haptic haptic, Haptic haptic2, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        boolean z;
        boolean zB;
        String strC;
        String str;
        View view;
        Function0 function0;
        boolean zC;
        boolean z2;
        in.swiggy.android.dls.compose.inputfield.model.l lVarE;
        boolean z3;
        in.swiggy.android.dls.compose.inputfield.model.l lVarE2;
        final Haptic haptic3;
        final Haptic haptic4;
        boolean z4;
        boolean z5;
        qVar.getClass();
        function1.getClass();
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1127326145);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(jVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(rVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.g(h1Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i4 = i3 | 14155776;
        if ((100663296 & i2) == 0) {
            i4 |= i0Var.h(true) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= i0Var.g(null) ? 536870912 : 268435456;
        }
        if ((306783379 & i4) == 306783378 && i0Var.I()) {
            i0Var.c0();
            haptic3 = haptic;
            haptic4 = haptic2;
        } else {
            Haptic haptic5 = Haptic.Weak;
            Haptic haptic6 = Haptic.Error;
            i0Var.j0(1849434622);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU);
            }
            final androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
            i0Var.s(false);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU2);
            }
            final d0 d0Var = (d0) objU2;
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            final m0 m0VarE = androidx.compose.animation.core.c.e(new in.swiggy.android.analytics.newrelic.h(13));
            i0Var.j0(1849434622);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                if (jVar instanceof in.swiggy.android.dls.compose.inputfield.model.o) {
                    z zVar = ((in.swiggy.android.dls.compose.inputfield.model.o) jVar).f44415c.f44421c;
                    if (!(zVar instanceof in.swiggy.android.dls.compose.inputfield.model.y)) {
                        if (!(zVar instanceof x)) {
                            if (!(zVar instanceof w)) {
                                androidx.work.impl.model.p.j();
                                return;
                            }
                            z5 = ((w) zVar).b ? false : true;
                        }
                    } else if (!((in.swiggy.android.dls.compose.inputfield.model.y) zVar).b) {
                    }
                } else {
                    if (!(jVar instanceof in.swiggy.android.dls.compose.inputfield.model.n)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    in.swiggy.android.dls.compose.inputfield.model.h hVarA = ((in.swiggy.android.dls.compose.inputfield.model.n) jVar).b0().a();
                    if (!(hVarA instanceof in.swiggy.android.dls.compose.inputfield.model.g)) {
                        if (!(hVarA instanceof in.swiggy.android.dls.compose.inputfield.model.f)) {
                            if (!(hVarA instanceof in.swiggy.android.dls.compose.inputfield.model.e)) {
                                androidx.work.impl.model.p.j();
                                return;
                            } else if (!((in.swiggy.android.dls.compose.inputfield.model.e) hVarA).b()) {
                            }
                        }
                    } else if (!((in.swiggy.android.dls.compose.inputfield.model.g) hVarA).b()) {
                    }
                }
                objU3 = Boolean.valueOf(z5);
                i0Var.t0(objU3);
            }
            boolean zBooleanValue = ((Boolean) objU3).booleanValue();
            i0Var.s(false);
            final androidx.compose.ui.hapticfeedback.a aVar = (androidx.compose.ui.hapticfeedback.a) i0Var.k(i1.f8070l);
            boolean z6 = jVar instanceof in.swiggy.android.dls.compose.inputfield.model.o;
            if (z6) {
                z = z6;
                z zVar2 = ((in.swiggy.android.dls.compose.inputfield.model.o) jVar).f44415c.f44421c;
                if (zVar2 instanceof in.swiggy.android.dls.compose.inputfield.model.y) {
                    zB = ((in.swiggy.android.dls.compose.inputfield.model.y) zVar2).b;
                } else if (zVar2 instanceof x) {
                    zB = true;
                } else {
                    if (!(zVar2 instanceof w)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    zB = ((w) zVar2).b;
                }
            } else {
                z = z6;
                if (!(jVar instanceof in.swiggy.android.dls.compose.inputfield.model.n)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                in.swiggy.android.dls.compose.inputfield.model.h hVarA2 = ((in.swiggy.android.dls.compose.inputfield.model.n) jVar).b0().a();
                if (hVarA2 instanceof in.swiggy.android.dls.compose.inputfield.model.g) {
                    zB = ((in.swiggy.android.dls.compose.inputfield.model.g) hVarA2).b();
                } else if (hVarA2 instanceof in.swiggy.android.dls.compose.inputfield.model.f) {
                    zB = true;
                } else {
                    if (!(hVarA2 instanceof in.swiggy.android.dls.compose.inputfield.model.e)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    zB = ((in.swiggy.android.dls.compose.inputfield.model.e) hVarA2).b();
                }
            }
            i0Var.j0(1849434622);
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU4;
            i0Var.s(false);
            i0Var.j0(5004770);
            int i5 = i4 & 14;
            boolean z7 = zB;
            boolean z8 = i5 == 4;
            Object objU5 = i0Var.U();
            if (z8 || objU5 == w0Var) {
                if (h1Var == null) {
                    if (z) {
                        strC = ((in.swiggy.android.dls.compose.inputfield.model.o) jVar).f44415c.b;
                    } else {
                        if (!(jVar instanceof in.swiggy.android.dls.compose.inputfield.model.n)) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        strC = ((in.swiggy.android.dls.compose.inputfield.model.n) jVar).b0().c();
                    }
                    objU5 = t.p(new y(4, strC, com.facebook.appevents.j.e(Integer.MAX_VALUE, Integer.MAX_VALUE)));
                } else {
                    objU5 = h1Var;
                }
                i0Var.t0(objU5);
            } else {
                zBooleanValue = zBooleanValue;
            }
            h1 h1Var2 = (h1) objU5;
            i0Var.s(false);
            View view2 = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            i0Var.j0(-1224400529);
            boolean zI = i0Var.i(aVar) | i0Var.i(d0Var) | i0Var.i(bVar) | i0Var.g(m0VarE);
            Object objU6 = i0Var.U();
            if (zI || objU6 == w0Var) {
                objU6 = new Function0() { // from class: in.swiggy.android.dls.compose.inputfield.core.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        ((androidx.compose.ui.hapticfeedback.c) aVar).a(0);
                        kotlinx.coroutines.n.w(d0Var, null, null, new DlsCoreInputFieldKt$DlsCoreInputField$performAnimation$1$1$1(bVar, m0VarE, null), 3);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU6);
            }
            Function0 function3 = (Function0) objU6;
            i0Var.s(false);
            i0Var.j0(-1224400529);
            boolean zI2 = i0Var.i(view2) | ((3670016 & i4) == 1048576) | i0Var.g(function3) | ((57344 & i4) == 16384);
            Object objU7 = i0Var.U();
            if (zI2 || objU7 == w0Var) {
                str = null;
                view = view2;
                j jVar2 = new j(zBooleanValue, view, haptic5, function3, rVar);
                function0 = function3;
                i0Var.t0(jVar2);
                objU7 = jVar2;
            } else {
                str = null;
                view = view2;
                function0 = function3;
            }
            Function0 function4 = (Function0) objU7;
            i0Var.s(false);
            if (z) {
                z zVar3 = ((in.swiggy.android.dls.compose.inputfield.model.o) jVar).f44415c.f44421c;
                if (zVar3 instanceof in.swiggy.android.dls.compose.inputfield.model.y) {
                    z2 = false;
                } else {
                    if (zVar3 instanceof x) {
                        zC = ((x) zVar3).f44437c;
                    } else {
                        if (!(zVar3 instanceof w)) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        zC = ((w) zVar3).f44434d;
                    }
                    z2 = zC;
                }
            } else {
                if (!(jVar instanceof in.swiggy.android.dls.compose.inputfield.model.n)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                in.swiggy.android.dls.compose.inputfield.model.n nVar = (in.swiggy.android.dls.compose.inputfield.model.n) jVar;
                in.swiggy.android.dls.compose.inputfield.model.h hVarA3 = nVar.b0().a();
                if (hVarA3 instanceof in.swiggy.android.dls.compose.inputfield.model.g) {
                    z2 = false;
                } else {
                    if (hVarA3 instanceof in.swiggy.android.dls.compose.inputfield.model.f) {
                        zC = ((in.swiggy.android.dls.compose.inputfield.model.f) nVar.b0().a()).b();
                    } else {
                        if (!(hVarA3 instanceof in.swiggy.android.dls.compose.inputfield.model.e)) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        zC = ((in.swiggy.android.dls.compose.inputfield.model.e) nVar.b0().a()).c();
                    }
                    z2 = zC;
                }
            }
            i0Var.j0(711007314);
            if (z) {
                i0Var.j0(-1159640663);
                z zVar4 = ((in.swiggy.android.dls.compose.inputfield.model.o) jVar).f44415c.f44421c;
                if (zVar4 instanceof in.swiggy.android.dls.compose.inputfield.model.y) {
                    i0Var.j0(378236692);
                    in.swiggy.android.dls.compose.inputfield.model.l lVarG = s.g(((in.swiggy.android.dls.compose.inputfield.model.y) zVar4).f44439a, i0Var, 0);
                    i0Var.s(false);
                    lVarE2 = lVarG;
                    z4 = false;
                } else if (zVar4 instanceof x) {
                    i0Var.j0(378240032);
                    x xVar = (x) zVar4;
                    String str2 = xVar.f44436a;
                    if (xVar.f44437c) {
                        i0Var.j0(378240785);
                        z4 = false;
                        in.swiggy.android.dls.compose.inputfield.model.l lVarD = s.d(str2, i0Var, 0);
                        i0Var.s(false);
                        lVarE2 = lVarD;
                    } else {
                        z4 = false;
                        i0Var.j0(378243442);
                        lVarE2 = s.f(str2, i0Var, 0);
                        i0Var.s(false);
                    }
                    i0Var.s(z4);
                } else {
                    if (!(zVar4 instanceof w)) {
                        throw defpackage.w.y(378234233, i0Var, false);
                    }
                    i0Var.j0(378246720);
                    w wVar = (w) zVar4;
                    String str3 = wVar.f44432a;
                    if (wVar.f44434d) {
                        i0Var.j0(378247473);
                        z4 = false;
                        lVarE2 = s.d(str3, i0Var, 0);
                        i0Var.s(false);
                    } else {
                        z4 = false;
                        i0Var.j0(378250130);
                        lVarE2 = s.e(str3, i0Var, 0);
                        i0Var.s(false);
                    }
                    i0Var.s(z4);
                }
                i0Var.s(z4);
                z3 = z4;
            } else {
                if (!(jVar instanceof in.swiggy.android.dls.compose.inputfield.model.n)) {
                    throw defpackage.w.y(378233676, i0Var, false);
                }
                i0Var.j0(-1159029684);
                in.swiggy.android.dls.compose.inputfield.model.h hVarA4 = ((in.swiggy.android.dls.compose.inputfield.model.n) jVar).b0().a();
                if (hVarA4 instanceof in.swiggy.android.dls.compose.inputfield.model.g) {
                    i0Var.j0(378256661);
                    lVarE = s.g(((in.swiggy.android.dls.compose.inputfield.model.g) hVarA4).a(), i0Var, 2);
                    z3 = false;
                    i0Var.s(false);
                } else if (hVarA4 instanceof in.swiggy.android.dls.compose.inputfield.model.f) {
                    i0Var.j0(378259096);
                    in.swiggy.android.dls.compose.inputfield.model.f fVar = (in.swiggy.android.dls.compose.inputfield.model.f) hVarA4;
                    if (fVar.b()) {
                        i0Var.j0(378259869);
                        lVarE = s.d(fVar.a(), i0Var, 2);
                        z3 = false;
                        i0Var.s(false);
                    } else {
                        i0Var.j0(378261886);
                        lVarE = s.f(fVar.a(), i0Var, 2);
                        z3 = false;
                        i0Var.s(false);
                    }
                    i0Var.s(z3);
                } else {
                    if (!(hVarA4 instanceof in.swiggy.android.dls.compose.inputfield.model.e)) {
                        throw defpackage.w.y(378253942, i0Var, false);
                    }
                    i0Var.j0(378264600);
                    in.swiggy.android.dls.compose.inputfield.model.e eVar = (in.swiggy.android.dls.compose.inputfield.model.e) hVarA4;
                    if (eVar.c()) {
                        i0Var.j0(378265373);
                        lVarE = s.d(eVar.a(), i0Var, 2);
                        z3 = false;
                        i0Var.s(false);
                    } else {
                        i0Var.j0(378267390);
                        lVarE = s.e(eVar.a(), i0Var, 2);
                        z3 = false;
                        i0Var.s(false);
                    }
                    i0Var.s(z3);
                }
                lVarE2 = lVarE;
                i0Var.s(z3);
            }
            i0Var.s(z3);
            androidx.compose.ui.q qVarH = n1.h(((Number) bVar.d()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(qVar, 1.0f));
            String string = z7 ? context.getString(in.swiggy.android.dls.p.input_field_action_label) : str;
            i0Var.j0(5004770);
            boolean zG = i0Var.g(function4);
            Object objU8 = i0Var.U();
            if (zG || objU8 == w0Var) {
                objU8 = new com.moengage.core.internal.utils.b(2, function4);
                i0Var.t0(objU8);
            }
            i0Var.s(false);
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarH, lVar, null, false, string, null, (Function0) objU8, 20);
            i0Var.j0(-1746271574);
            boolean zG2 = i0Var.g(h1Var2) | (i5 == 4) | i0Var.i(context);
            Object objU9 = i0Var.U();
            if (zG2 || objU9 == w0Var) {
                objU9 = new e0(4, jVar, context, h1Var2);
                i0Var.t0(objU9);
            }
            i0Var.s(false);
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarI, true, (Function1) objU9);
            i0Var.j0(1849434622);
            Object objU10 = i0Var.U();
            if (objU10 == w0Var) {
                objU10 = m.f44379a;
                i0Var.t0(objU10);
            }
            z0 z0Var = (z0) objU10;
            i0Var.s(false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                defpackage.w.A(iHashCode, i0Var, iHashCode, function6);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            y yVar = (y) h1Var2.getValue();
            i0Var.j0(5004770);
            boolean zG3 = i0Var.g(h1Var2);
            Object objU11 = i0Var.U();
            if (zG3 || objU11 == w0Var) {
                objU11 = new androidx.compose.foundation.text.contextmenu.internal.t(1, h1Var2);
                i0Var.t0(objU11);
            }
            i0Var.s(false);
            int i6 = i4;
            a(jVar, lVarE2, function1, function2, yVar, rVar, z7, (Function1) objU11, i0Var, (i4 & 8078) | ((i4 << 3) & 458752) | (234881024 & i4) | (1879048192 & i4));
            i0Var.s(true);
            Boolean boolValueOf = Boolean.valueOf(z2);
            i0Var.j0(-1224400529);
            boolean zH = i0Var.h(z2) | i0Var.i(view) | ((29360128 & i6) == 8388608) | i0Var.g(function0);
            Object objU12 = i0Var.U();
            if (zH || objU12 == w0Var) {
                objU12 = new DlsCoreInputFieldKt$DlsCoreInputField$6$1(z2, view, haptic6, function0, null);
                i0Var.t0(objU12);
            }
            i0Var.s(false);
            androidx.compose.runtime.j.g(i0Var, boolValueOf, (Function2) objU12);
            haptic3 = haptic5;
            haptic4 = haptic6;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.inputfield.core.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    o.b(jVar, qVar, function1, function2, rVar, h1Var, haptic3, haptic4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final long c(boolean z, androidx.compose.runtime.m mVar) {
        long jS1;
        i0 i0Var = (i0) mVar;
        i0Var.j0(1975731029);
        if (z) {
            i0Var.j0(771362237);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            jS1 = wVar.B();
            i0Var.s(false);
        } else {
            i0Var.j0(771415588);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            jS1 = wVar2.s1();
            i0Var.s(false);
        }
        i0Var.s(false);
        return jS1;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [in.swiggy.android.dls.compose.inputfield.core.e] */
    public static final g1 d(final in.swiggy.android.dls.compose.inputfield.model.p pVar, final androidx.compose.ui.focus.j jVar) {
        jVar.getClass();
        final int i2 = 0;
        final int i3 = 1;
        final int i4 = 2;
        return new g1(new Function1() { // from class: in.swiggy.android.dls.compose.inputfield.core.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Function0 function0A;
                int i5 = i2;
                in.swiggy.android.dls.compose.inputfield.model.p pVar2 = pVar;
                androidx.compose.ui.focus.j jVar2 = jVar;
                ((f1) obj).getClass();
                switch (i5) {
                    case 0:
                        ((androidx.compose.ui.focus.m) jVar2).c(false);
                        in.swiggy.android.dls.compose.inputfield.model.k kVar = pVar2.f44419e;
                        if (kVar != null && (function0A = kVar.a()) != null) {
                            function0A.invoke();
                        }
                        break;
                    case 1:
                        ((androidx.compose.ui.focus.m) jVar2).j(pVar2.f44418d, true);
                        break;
                    default:
                        ((androidx.compose.ui.focus.m) jVar2).j(pVar2.f44418d, true);
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function1(jVar, pVar, i2) { // from class: in.swiggy.android.dls.compose.inputfield.core.h

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f44361a;
            public final /* synthetic */ androidx.compose.ui.focus.j b;

            {
                this.f44361a = i2;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = this.f44361a;
                ((f1) obj).getClass();
                switch (i5) {
                    case 0:
                        ((androidx.compose.ui.focus.m) this.b).c(false);
                        break;
                    case 1:
                        ((androidx.compose.ui.focus.m) this.b).c(false);
                        break;
                    default:
                        ((androidx.compose.ui.focus.m) this.b).c(false);
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function1() { // from class: in.swiggy.android.dls.compose.inputfield.core.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Function0 function0A;
                int i5 = i3;
                in.swiggy.android.dls.compose.inputfield.model.p pVar2 = pVar;
                androidx.compose.ui.focus.j jVar2 = jVar;
                ((f1) obj).getClass();
                switch (i5) {
                    case 0:
                        ((androidx.compose.ui.focus.m) jVar2).c(false);
                        in.swiggy.android.dls.compose.inputfield.model.k kVar = pVar2.f44419e;
                        if (kVar != null && (function0A = kVar.a()) != null) {
                            function0A.invoke();
                        }
                        break;
                    case 1:
                        ((androidx.compose.ui.focus.m) jVar2).j(pVar2.f44418d, true);
                        break;
                    default:
                        ((androidx.compose.ui.focus.m) jVar2).j(pVar2.f44418d, true);
                        break;
                }
                return Unit.f87273a;
            }
        }, (e) new Function1() { // from class: in.swiggy.android.dls.compose.inputfield.core.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Function0 function0A;
                int i5 = i4;
                in.swiggy.android.dls.compose.inputfield.model.p pVar2 = pVar;
                androidx.compose.ui.focus.j jVar2 = jVar;
                ((f1) obj).getClass();
                switch (i5) {
                    case 0:
                        ((androidx.compose.ui.focus.m) jVar2).c(false);
                        in.swiggy.android.dls.compose.inputfield.model.k kVar = pVar2.f44419e;
                        if (kVar != null && (function0A = kVar.a()) != null) {
                            function0A.invoke();
                        }
                        break;
                    case 1:
                        ((androidx.compose.ui.focus.m) jVar2).j(pVar2.f44418d, true);
                        break;
                    default:
                        ((androidx.compose.ui.focus.m) jVar2).j(pVar2.f44418d, true);
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function1(jVar, pVar, i3) { // from class: in.swiggy.android.dls.compose.inputfield.core.h

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f44361a;
            public final /* synthetic */ androidx.compose.ui.focus.j b;

            {
                this.f44361a = i3;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = this.f44361a;
                ((f1) obj).getClass();
                switch (i5) {
                    case 0:
                        ((androidx.compose.ui.focus.m) this.b).c(false);
                        break;
                    case 1:
                        ((androidx.compose.ui.focus.m) this.b).c(false);
                        break;
                    default:
                        ((androidx.compose.ui.focus.m) this.b).c(false);
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function1(jVar, pVar, i4) { // from class: in.swiggy.android.dls.compose.inputfield.core.h

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f44361a;
            public final /* synthetic */ androidx.compose.ui.focus.j b;

            {
                this.f44361a = i4;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = this.f44361a;
                ((f1) obj).getClass();
                switch (i5) {
                    case 0:
                        ((androidx.compose.ui.focus.m) this.b).c(false);
                        break;
                    case 1:
                        ((androidx.compose.ui.focus.m) this.b).c(false);
                        break;
                    default:
                        ((androidx.compose.ui.focus.m) this.b).c(false);
                        break;
                }
                return Unit.f87273a;
            }
        });
    }
}
