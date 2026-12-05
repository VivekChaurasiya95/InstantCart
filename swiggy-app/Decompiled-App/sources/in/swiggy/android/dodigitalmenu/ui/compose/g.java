package in.swiggy.android.dodigitalmenu.ui.compose;

import android.content.res.Configuration;
import android.view.View;
import androidx.compose.animation.c0;
import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.s;
import androidx.compose.animation.core.w1;
import androidx.compose.animation.f0;
import androidx.compose.animation.g0;
import androidx.compose.animation.o;
import androidx.compose.animation.p;
import androidx.compose.foundation.gestures.q1;
import androidx.compose.foundation.gestures.v;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.w;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.q2;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.compose.screen.host.ma;
import in.swiggy.android.dls.textview.TextColor;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f46166a = new g();
    public static final long b = com.google.android.gms.dynamite.f.o0(11);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f46167c = 62.0f * 1.1f;

    public final void a(in.swiggy.android.dodigitalmenu.model.l lVar, boolean z, in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function2;
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1385147753);
        int i5 = i2 & 6;
        w wVar = w.f3660a;
        if (i5 == 0) {
            i3 = (i0Var.g(wVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(aVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function2 = function0;
            i3 |= i0Var.i(function2) ? 16384 : 8192;
        } else {
            function2 = function0;
        }
        if ((i2 & 196608) == 0) {
            i3 |= i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i3 & 1, (74883 & i3) != 74882)) {
            List list = aVar.f82441a;
            boolean zG = i0Var.g(list);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                Iterator it = list.iterator();
                int i6 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i6 = -1;
                        break;
                    } else if (((in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f) it.next()).u != null) {
                        break;
                    } else {
                        i6++;
                    }
                }
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.d dVar = i6 != -1 ? ((in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f) list.get(i6)).u : null;
                objU = new m(dVar, i6, dVar != null);
                i0Var.t0(objU);
            }
            m mVar2 = (m) objU;
            Object[] objArr = new Object[0];
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.dochatbot.viewmodels.f(9);
                i0Var.t0(objU2);
            }
            h1 h1Var = (h1) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU2, i0Var, 48);
            Object[] objArr2 = new Object[0];
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new in.swiggy.android.dochatbot.viewmodels.f(10);
                i0Var.t0(objU3);
            }
            h1 h1Var2 = (h1) androidx.compose.runtime.saveable.k.d(objArr2, (Function0) objU3, i0Var, 48);
            Boolean boolValueOf = Boolean.valueOf(z);
            Boolean boolValueOf2 = Boolean.valueOf(mVar2.f46186c);
            int i7 = i3;
            boolean zG2 = ((i3 & 896) == 256) | i0Var.g(mVar2) | i0Var.g(h1Var2) | i0Var.g(h1Var) | ((57344 & i3) == 16384);
            Object objU4 = i0Var.U();
            if (zG2 || objU4 == w0Var) {
                i4 = 0;
                DMBottomBarWithFabComposable$BottomBarSection$1$1 dMBottomBarWithFabComposable$BottomBarSection$1$1 = new DMBottomBarWithFabComposable$BottomBarSection$1$1(z, mVar2, function2, h1Var2, h1Var, null);
                i0Var.t0(dMBottomBarWithFabComposable$BottomBarSection$1$1);
                objU4 = dMBottomBarWithFabComposable$BottomBarSection$1$1;
            } else {
                i4 = 0;
            }
            int i8 = (i7 >> 6) & 14;
            androidx.compose.runtime.j.i(boolValueOf, boolValueOf2, (Function2) objU4, i0Var);
            Boolean bool = (Boolean) h1Var.getValue();
            bool.getClass();
            boolean zG3 = i0Var.g(h1Var);
            Object objU5 = i0Var.U();
            if (zG3 || objU5 == w0Var) {
                objU5 = new DMBottomBarWithFabComposable$BottomBarSection$2$1(h1Var, null);
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.j.g(i0Var, bool, (Function2) objU5);
            s sVar = a0.f2462a;
            w1 w1VarI = androidx.compose.animation.core.c.i(500, i4, sVar, 2);
            Object objU6 = i0Var.U();
            if (objU6 == w0Var) {
                objU6 = new com.mixpanel.android.sessionreplay.models.a(22);
                i0Var.t0(objU6);
            }
            f0 f0VarA = c0.p(w1VarI, (Function1) objU6).a(c0.e(androidx.compose.animation.core.c.i(500, i4, sVar, 2), 2));
            w1 w1VarI2 = androidx.compose.animation.core.c.i(500, i4, null, 6);
            Object objU7 = i0Var.U();
            if (objU7 == w0Var) {
                objU7 = new com.mixpanel.android.sessionreplay.models.a(22);
                i0Var.t0(objU7);
            }
            o.d(z, wVar.a(n2.e(n.b, 1.0f), androidx.compose.ui.b.f6885h), f0VarA, c0.s(w1VarI2, (Function1) objU7).a(c0.f(androidx.compose.animation.core.c.i(500, 0, null, 6), 2)), null, androidx.compose.runtime.internal.g.d(-877633471, new androidx.compose.foundation.contextmenu.e(aVar, mVar2, function1, h1Var), i0Var), i0Var, i8 | 196608, 16);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.k(this, lVar, z, aVar, function0, function1, i2, 3);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(in.swiggy.android.dodigitalmenu.model.l lVar, in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar, String str, String str2, in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a aVar2, androidx.compose.ui.graphics.a0 a0Var, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        float f2;
        androidx.compose.animation.core.b bVar;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        lVar.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1135224939);
        int i3 = i2 | (i0Var2.g(lVar) ? 4 : 2) | (i0Var2.g(aVar) ? 32 : 16) | (i0Var2.g(str) ? 256 : 128) | (i0Var2.g(str2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(aVar2) ? 16384 : 8192) | (i0Var2.g(a0Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.h(z) ? 1048576 : 524288) | (i0Var2.i(function0) ? 8388608 : 4194304) | (i0Var2.i(function1) ? 67108864 : 33554432) | (i0Var2.i(function2) ? 536870912 : 268435456);
        int i4 = 48 | (i0Var2.i(function3) ? 4 : 2);
        if (i0Var2.Z(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.g gVar = aVar.f82444e;
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.j jVar = gVar != null ? gVar.b : null;
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            Configuration configuration = (Configuration) i0Var2.k(AndroidCompositionLocals_androidKt.f7932a);
            z2 z2Var = AndroidCompositionLocals_androidKt.f7936f;
            View view = (View) i0Var2.k(z2Var);
            boolean zG = i0Var2.g(dVar) | i0Var2.g(configuration) | i0Var2.g(jVar) | i0Var2.e(view.getHeight());
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                float fV0 = dVar.v0(62.0f);
                float f3 = fV0 / 2.0f;
                f fVar = new f(fV0, (dVar.v0(configuration.screenWidthDp) - dVar.v0(8.0f)) - f3, ((view.getHeight() > 0 ? view.getHeight() : dVar.v0(220.0f)) - (dVar.v0(jVar != null ? jVar.f82425d : 0) + dVar.v0(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) - f3);
                i0Var2.t0(fVar);
                objU = fVar;
            } else {
                jVar = jVar;
            }
            f fVar2 = (f) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = t.p(Boolean.FALSE);
                i0Var2.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var2.t0(objU3);
            }
            androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU3;
            View view2 = (View) i0Var2.k(z2Var);
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = new int[2];
                i0Var2.t0(objU4);
            }
            int[] iArr = (int[]) objU4;
            Object objU5 = i0Var2.U();
            if (objU5 == w0Var) {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                objU5 = androidx.compose.runtime.j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var2.t0(objU5);
            } else {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            q2 q2Var = (q2) objU5;
            Object objU6 = i0Var2.U();
            if (objU6 == w0Var) {
                objU6 = androidx.compose.runtime.j.o(f2);
                i0Var2.t0(objU6);
            }
            q2 q2Var2 = (q2) objU6;
            Object objU7 = i0Var2.U();
            if (objU7 == w0Var) {
                objU7 = androidx.compose.runtime.j.o(f2);
                i0Var2.t0(objU7);
            }
            q2 q2Var3 = (q2) objU7;
            int i5 = i3 & 14;
            boolean z2 = i5 == 4;
            Object objU8 = i0Var2.U();
            if (z2 || objU8 == w0Var) {
                if (lVar instanceof in.swiggy.android.dodigitalmenu.model.i) {
                    in.swiggy.android.dodigitalmenu.model.i iVar = (in.swiggy.android.dodigitalmenu.model.i) lVar;
                    float f4 = iVar.f45980c;
                    float f5 = iVar.b;
                    float f6 = iVar.f45979a;
                    q2Var.j(f6);
                    q2Var2.j(f5);
                    q2Var3.j(f4);
                    objU8 = new Triple(Float.valueOf(f6), Float.valueOf(f5), Float.valueOf(f4));
                } else if ((lVar instanceof in.swiggy.android.dodigitalmenu.model.k) || (lVar instanceof in.swiggy.android.dodigitalmenu.model.j)) {
                    Triple triple = new Triple(Float.valueOf(q2Var.i()), Float.valueOf(q2Var2.i()), fValueOf);
                    objU8 = triple;
                } else {
                    objU8 = new Triple(fValueOf2, fValueOf2, fValueOf2);
                }
                i0Var2.t0(objU8);
            }
            Triple triple2 = (Triple) objU8;
            float fFloatValue = ((Number) triple2.f87271a).floatValue();
            float fFloatValue2 = ((Number) triple2.b).floatValue();
            float fFloatValue3 = ((Number) triple2.f87272c).floatValue();
            boolean zD = i0Var2.d(fFloatValue) | i0Var2.d(fFloatValue2) | i0Var2.g(fVar2);
            Object objU9 = i0Var2.U();
            if (zD || objU9 == w0Var) {
                view2.getLocationOnScreen(iArr);
                objU9 = new Pair(Float.valueOf((fFloatValue - iArr[0]) - fVar2.b), Float.valueOf((fFloatValue2 - iArr[1]) - fVar2.f46165c));
                i0Var2.t0(objU9);
            }
            Pair pair = (Pair) objU9;
            float fFloatValue4 = ((Number) pair.f87263a).floatValue();
            float fFloatValue5 = ((Number) pair.b).floatValue();
            Float fValueOf3 = Float.valueOf(fFloatValue3);
            boolean zI = (i5 == 4) | i0Var2.i(bVar2) | i0Var2.d(fFloatValue3) | ((i3 & 234881024) == 67108864);
            Object objU10 = i0Var2.U();
            if (zI || objU10 == w0Var) {
                DMBottomBarWithFabComposable$ComposeBottomBarContent$5$1 dMBottomBarWithFabComposable$ComposeBottomBarContent$5$1 = new DMBottomBarWithFabComposable$ComposeBottomBarContent$5$1(lVar, bVar2, fFloatValue3, function1, h1Var, null);
                bVar = bVar2;
                i0Var2.t0(dMBottomBarWithFabComposable$ComposeBottomBarContent$5$1);
                objU10 = dMBottomBarWithFabComposable$ComposeBottomBarContent$5$1;
            } else {
                bVar = bVar2;
            }
            androidx.compose.runtime.j.i(lVar, fValueOf3, (Function2) objU10, i0Var2);
            k0 k0Var = n2.f3607c;
            z0 z0VarD = r.d(androidx.compose.ui.b.f6885h, false);
            int iJ = t.j(i0Var2);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, k0Var);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var2, iJ, function5);
            }
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
            int i6 = (i3 << 3) & 112;
            int i7 = 1572870 | i6 | ((i3 << 6) & 7168) | ((i3 >> 15) & 57344) | (458752 & (i4 << 15));
            g gVar2 = f46166a;
            i0Var = i0Var2;
            gVar2.a(lVar, zBooleanValue, aVar, function2, function3, i0Var, i7);
            gVar2.d(lVar, aVar2, i0Var, i6 | 3590 | ((i3 >> 6) & 896));
            if (z) {
                i0Var.j0(-1967206480);
                int i8 = i3 << 15;
                gVar2.c(lVar, (lVar instanceof in.swiggy.android.dodigitalmenu.model.i) || (lVar instanceof in.swiggy.android.dodigitalmenu.model.k) || (lVar instanceof in.swiggy.android.dodigitalmenu.model.j), ((Number) bVar.d()).floatValue(), fFloatValue3, fFloatValue4, fFloatValue5, str, str2, a0Var, function0, jVar, i0Var, 6 | i6 | (29360128 & i8) | (i8 & 234881024) | ((i3 << 12) & 1879048192), ((i3 >> 21) & 14) | 384);
                i0Var = i0Var;
            } else {
                i0Var.j0(-1974977529);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new ma(this, lVar, aVar, str, str2, aVar2, a0Var, z, function0, function1, function2, function3, i2);
        }
    }

    public final void c(final in.swiggy.android.dodigitalmenu.model.l lVar, final boolean z, final float f2, final float f3, final float f4, final float f5, final String str, final String str2, final androidx.compose.ui.graphics.a0 a0Var, final Function0 function0, final in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.j jVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        in.swiggy.android.dodigitalmenu.model.l lVar2;
        float f6;
        float f7;
        float f8;
        String str3;
        String str4;
        int i5;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1101425208);
        int i6 = i2 & 6;
        w wVar = w.f3660a;
        if (i6 == 0) {
            i4 = (i0Var2.g(wVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            lVar2 = lVar;
            i4 |= i0Var2.g(lVar2) ? 32 : 16;
        } else {
            lVar2 = lVar;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var2.h(z) ? 256 : 128;
        }
        if ((i2 & 24576) == 0) {
            f6 = f3;
            i4 |= i0Var2.d(f6) ? 16384 : 8192;
        } else {
            f6 = f3;
        }
        if ((196608 & i2) == 0) {
            f7 = f4;
            i4 |= i0Var2.d(f7) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            f7 = f4;
        }
        if ((1572864 & i2) == 0) {
            f8 = f5;
            i4 |= i0Var2.d(f8) ? 1048576 : 524288;
        } else {
            f8 = f5;
        }
        if ((12582912 & i2) == 0) {
            str3 = str;
            i4 |= i0Var2.g(str3) ? 8388608 : 4194304;
        } else {
            str3 = str;
        }
        if ((100663296 & i2) == 0) {
            str4 = str2;
            i4 |= i0Var2.g(str4) ? 67108864 : 33554432;
        } else {
            str4 = str2;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= i0Var2.g(a0Var) ? 536870912 : 268435456;
        }
        int i7 = i4;
        if ((i3 & 6) == 0) {
            i5 = i3 | (i0Var2.i(function0) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= (i3 & 64) == 0 ? i0Var2.g(jVar) : i0Var2.i(jVar) ? 32 : 16;
        }
        if (i0Var2.Z(i7 & 1, ((i7 & 306782355) == 306782354 && (i5 & 19) == 18) ? false : true)) {
            f0 f0VarE = c0.e(androidx.compose.animation.core.c.i(0, 0, null, 6), 2);
            g0 g0VarF = c0.f(androidx.compose.animation.core.c.i(500, 0, null, 6), 2);
            q qVarA = wVar.a(n.b, androidx.compose.ui.b.f6886i);
            final in.swiggy.android.dodigitalmenu.model.l lVar3 = lVar2;
            final float f9 = f6;
            final float f10 = f7;
            final float f11 = f8;
            final String str5 = str4;
            final String str6 = str3;
            i0Var = i0Var2;
            o.d(z, qVarA, f0VarE, g0VarF, null, androidx.compose.runtime.internal.g.d(1288879888, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.dodigitalmenu.ui.compose.c
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    long jD;
                    ((Integer) obj3).getClass();
                    ((p) obj).getClass();
                    i0 i0Var3 = (i0) ((androidx.compose.runtime.m) obj2);
                    Object objU = i0Var3.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = androidx.compose.runtime.j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        i0Var3.t0(objU);
                    }
                    final q2 q2Var = (q2) objU;
                    final float f12 = f9;
                    Float fValueOf = Float.valueOf(f12);
                    final in.swiggy.android.dodigitalmenu.model.l lVar4 = lVar3;
                    boolean zG = i0Var3.g(lVar4) | i0Var3.d(f12);
                    Object objU2 = i0Var3.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new DMBottomBarWithFabComposable$FabSection$1$1$1(lVar4, f12, q2Var, null);
                        i0Var3.t0(objU2);
                    }
                    androidx.compose.runtime.j.i(fValueOf, lVar4, (Function2) objU2, i0Var3);
                    in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.j jVar2 = jVar;
                    q qVarO = androidx.compose.foundation.layout.k.o(n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, jVar2 != null ? jVar2.f82425d : 0, 3);
                    boolean zD = i0Var3.d(f12);
                    final float f13 = f10;
                    boolean zD2 = zD | i0Var3.d(f13);
                    final float f14 = f11;
                    boolean zD3 = zD2 | i0Var3.d(f14) | i0Var3.g(lVar4);
                    Object objU3 = i0Var3.U();
                    if (zD3 || objU3 == w0Var) {
                        Function1 function1 = new Function1() { // from class: in.swiggy.android.dodigitalmenu.ui.compose.e
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                long j2;
                                int i8;
                                ((androidx.compose.ui.unit.d) obj4).getClass();
                                float f15 = f12;
                                float f16 = f13;
                                float f17 = f14;
                                if (f15 >= 1.0f) {
                                    in.swiggy.android.dodigitalmenu.model.l lVar5 = lVar4;
                                    if ((lVar5 instanceof in.swiggy.android.dodigitalmenu.model.k) || (lVar5 instanceof in.swiggy.android.dodigitalmenu.model.j)) {
                                        j2 = 0;
                                    } else {
                                        float fC = kotlin.ranges.r.c(q2Var.i(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                        if (fC < 0.5f) {
                                            i8 = (int) ((1.0f - (fC * 2.0f)) * f16);
                                        } else {
                                            j2 = ((long) ((int) ((1.0f - ((fC - 0.5f) * 2.0f)) * f17))) & 4294967295L;
                                        }
                                    }
                                    return new androidx.compose.ui.unit.k(j2);
                                }
                                i8 = (int) f16;
                                j2 = (((long) ((int) f17)) & 4294967295L) | (((long) i8) << 32);
                                return new androidx.compose.ui.unit.k(j2);
                            }
                        };
                        i0Var3.t0(function1);
                        objU3 = function1;
                    }
                    q qVarO2 = n2.o(n1.f(qVarO, (Function1) objU3), g.f46167c);
                    boolean zG2 = i0Var3.g(lVar4) | i0Var3.d(f12);
                    Object objU4 = i0Var3.U();
                    if (zG2 || objU4 == w0Var) {
                        objU4 = new q1(lVar4, f12, q2Var, 6);
                        i0Var3.t0(objU4);
                    }
                    q qVarH = androidx.compose.ui.graphics.i0.h(qVarO2, (Function1) objU4);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
                    int iJ = t.j(i0Var3);
                    androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var3, qVarH);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function2 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function2);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                    Function2 function3 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var3.S || !Intrinsics.e(i0Var3.U(), Integer.valueOf(iJ))) {
                        defpackage.w.A(iJ, i0Var3, iJ, function3);
                    }
                    androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.ui.graphics.a0 a0Var2 = a0Var;
                    if (a0Var2 == null) {
                        i0Var3.j0(-1876405315);
                        i0Var3.j0(468356887);
                        jD = com.airbnb.lottie.compose.a.D(i0Var3, false, (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                    } else {
                        i0Var3.j0(-1876406369);
                        i0Var3.s(false);
                        jD = a0Var2.f7017a;
                    }
                    in.swiggy.dls.do_component_kit.fabButtonWidget.ui.composable.g.c(null, 62.0f, 3.0f, 170.0f, jD, 0L, str6, androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, i0Var3), g.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str5, function0, i0Var3, 100666800);
                    i0Var3.s(true);
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var, ((i7 >> 6) & 14) | 200064, 16);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dodigitalmenu.ui.compose.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    this.f46148a.c(lVar, z, f2, f3, f4, f5, str, str2, a0Var, function0, jVar, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public final void d(in.swiggy.android.dodigitalmenu.model.l lVar, in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a aVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(717530715);
        int i4 = i2 & 6;
        w wVar = w.f3660a;
        if (i4 == 0) {
            i3 = (i0Var.g(wVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? i0Var.g(aVar) : i0Var.i(aVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            lVar.getClass();
            boolean z = (lVar instanceof in.swiggy.android.dodigitalmenu.model.j) && aVar != null;
            s sVar = a0.f2462a;
            w1 w1VarI = androidx.compose.animation.core.c.i(500, 0, sVar, 2);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new com.mixpanel.android.sessionreplay.models.a(22);
                i0Var.t0(objU);
            }
            f0 f0VarA = c0.p(w1VarI, (Function1) objU).a(c0.e(androidx.compose.animation.core.c.i(500, 0, sVar, 2), 2));
            w1 w1VarI2 = androidx.compose.animation.core.c.i(500, 0, null, 6);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new com.mixpanel.android.sessionreplay.models.a(22);
                i0Var.t0(objU2);
            }
            o.d(z, wVar.a(n2.e(n.b, 1.0f), androidx.compose.ui.b.f6885h), f0VarA, c0.s(w1VarI2, (Function1) objU2).a(c0.f(androidx.compose.animation.core.c.i(500, 0, null, 6), 2)), null, androidx.compose.runtime.internal.g.d(-1545250509, new v(aVar, 26), i0Var), i0Var, 196608, 16);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(this, lVar, aVar, i2, 9);
        }
    }
}
