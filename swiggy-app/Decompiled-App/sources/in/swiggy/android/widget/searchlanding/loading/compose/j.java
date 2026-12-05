package in.swiggy.android.widget.searchlanding.loading.compose;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.h0;
import androidx.compose.animation.core.r1;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.u1;
import androidx.compose.ui.q;
import androidx.compose.ui.r;
import com.airbnb.lottie.compose.s;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.jc;
import in.swiggy.android.compose.search.result.overlays.n0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.oldapi.models.order.t;
import in.swiggy.android.widget.rig.compose.p0;
import java.util.HashMap;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f78165a = new n(RepeatMode.Restart, a0.j(Float.valueOf(0.25f), Float.valueOf(0.4995f), Float.valueOf(0.5005f), Float.valueOf(0.75f)));
    public static final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.c b = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.c(4);

    /* JADX WARN: Code duplicated, block: B:44:0x00b1  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(int i2, androidx.compose.runtime.m mVar, q qVar, String str) {
        int i3;
        int i4;
        i0 i0Var;
        boolean z;
        Object obj;
        float f2;
        i0 i0Var2;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(224977302);
        if ((i2 & 6) == 0) {
            i3 = (i0Var3.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i5 = i2 & 48;
        c cVar = c.f78138a;
        if (i5 == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var3.g(cVar) : i0Var3.i(cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var3.g(qVar) ? 256 : 128;
        }
        int i6 = i3;
        if (i0Var3.Z(i6 & 1, (i6 & 147) != 146)) {
            Object objU = i0Var3.U();
            Object obj2 = androidx.compose.runtime.l.f6605a;
            if (objU == obj2) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var3);
                i0Var3.t0(objU);
            }
            r rVar = (r) ((d0) objU).getCoroutineContext().get(androidx.compose.ui.b.p);
            h0 h0Var = null;
            if (cVar.equals(cVar)) {
                if (Intrinsics.c(rVar != null ? Float.valueOf(rVar.u()) : null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    i0Var3.j0(-2144760157);
                    i0Var3.s(false);
                    z = false;
                } else {
                    i0Var3.j0(1454834802);
                    z = !((Boolean) i0Var3.k(u1.f8147a)).booleanValue();
                    i0Var3.s(false);
                }
            } else {
                i0Var3.j0(-2144760157);
                i0Var3.s(false);
                z = false;
            }
            if (z) {
                i0Var3.j0(-2144712474);
                obj = obj2;
                f2 = 0.0f;
                h0 h0VarB = androidx.compose.animation.core.u1.b(androidx.compose.animation.core.u1.h("search_loader_quote", i0Var3, 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1500, 0, b, 2), RepeatMode.Restart), "search_loader_quote_progress", i0Var3, 29112, 0);
                i0 i0Var4 = i0Var3;
                i0Var4.s(false);
                h0Var = h0VarB;
                i0Var2 = i0Var4;
            } else {
                obj = obj2;
                i0 i0Var5 = i0Var3;
                f2 = 0.0f;
                i0Var5.j0(-2144238856);
                i0Var5.s(false);
                i0Var2 = i0Var5;
            }
            i0Var2.j0(468356887);
            w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            long jQ1 = wVar.Q1();
            q qVarE = n2.e(qVar, 1.0f);
            boolean zG = i0Var2.g(h0Var) | i0Var2.d(f2);
            Object objU2 = i0Var2.U();
            int i7 = 14;
            if (zG || objU2 == obj) {
                objU2 = new in.swiggy.address.requestAddress.ui.d(h0Var, i7);
                i0Var2.t0(objU2);
            }
            q qVarM = androidx.compose.foundation.layout.k.m(36.0f, f2, 2, androidx.compose.ui.draw.h.b(androidx.compose.ui.graphics.i0.h(qVarE, new p0(25)), new jc(jQ1, (Function0) objU2, 3)));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            i0 i0Var6 = i0Var2;
            i4 = 1;
            x.g(str, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(n2.e(androidx.compose.ui.n.b, 1.0f), "quotes_text"), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var6, (14 & i6) | 432, 0, 8144);
            i0Var6.s(true);
            i0Var = i0Var6;
        } else {
            i4 = 1;
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.b(str, qVar, i2, i4);
        }
    }

    public static final void b(q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-349219155);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(p.d(qVar, wVar.s1(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.p(qVar, i2, 5);
        }
    }

    public static final void c(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-757605615);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarG = n2.g(n2.e(nVar, 1.0f), 44.0f);
            boolean zD = i0Var.d(34.0f) | i0Var.d(43.0f);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zD || objU == w0Var) {
                objU = new n0(2);
                i0Var.t0(objU);
            }
            z0 z0Var = (z0) objU;
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0Var, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            q qVarO = n2.o(nVar, 18.0f);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new p0(23);
                i0Var.t0(objU2);
            }
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarO, (Function1) objU2), "searchIcon");
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.listingkit.e.f55429a;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_search_16dp);
                in.swiggy.android.listingkit.e.f55429a = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, null, IconColor.TEXT_COLOR_HIGH_EMPHASIS, false, i0Var, 3120, 20);
            i0Var.s(true);
            b(n2.p(in.swiggy.android.widget.compose.kit.e.j(nVar, "searchItemText"), 200.0f, 10.0f), i0Var, 0);
            q qVarP = n2.p(in.swiggy.android.widget.compose.kit.e.j(nVar, t.TYPE_SEPARATOR), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(p.d(qVarP, wVar.w1(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.a(i2, 21);
        }
    }

    public static final void d(f fVar, Function1 function1, q qVar, androidx.compose.runtime.m mVar, int i2) {
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1791570687);
        int i3 = i2 | (i0Var.g(fVar) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            e(fVar, function1, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, a.search_landing_loading_accessibility_label), qVar, null, i0Var, (i3 & 126) | 3072);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(fVar, function1, qVar, i2, 19);
        }
    }

    public static final void e(f fVar, Function1 function1, String str, q qVar, c cVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        function1.getClass();
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-876003977);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i3 | 24576;
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            d dVar = fVar.f78143c;
            if (Intrinsics.e(dVar, e.f78142a)) {
                i0Var.j0(-26219134);
                h(qVar, i0Var, (i4 >> 9) & 126);
                i0Var.s(false);
            } else {
                if (dVar == null) {
                    throw defpackage.w.y(-26221873, i0Var, false);
                }
                i0Var.j0(-26213788);
                f(dVar, str, function1, qVar, i0Var, ((i4 >> 3) & 112) | ((i4 >> 6) & 896) | ((i4 << 6) & 7168) | ((i4 << 3) & 57344));
                i0Var.s(false);
            }
            cVar = c.f78138a;
        } else {
            i0Var.c0();
        }
        c cVar2 = cVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(fVar, function1, str, qVar, cVar2, i2, 22);
        }
    }

    public static final void f(d dVar, String str, Function1 function1, q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        s qVar2;
        String str2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(191281544);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            int i4 = i2 & 512;
            c cVar = c.f78138a;
            i3 |= i4 == 0 ? i0Var.g(cVar) : i0Var.i(cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            dVar.getClass();
            String str3 = dVar.f78139a;
            Object mVar2 = !StringsKt.T(str3) ? new m(str3) : new l(dVar.b);
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVar.then(n2.f3607c), "loader_container");
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD = p.d(qVarJ, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 1, qVarD);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            boolean z = mVar2 instanceof m;
            if (z) {
                qVar2 = new com.airbnb.lottie.compose.r(((m) mVar2).f78172a);
            } else {
                if (!(mVar2 instanceof l)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                qVar2 = new com.airbnb.lottie.compose.q(((l) mVar2).f78171a);
            }
            s sVar = qVar2;
            if (z) {
                str2 = "remote_lottie_images/";
            } else {
                if (!(mVar2 instanceof l)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                str2 = null;
            }
            g(sVar, str2, z, dVar.f78140c, str, function1, i0Var, (i3 << 9) & 4186112);
            String str4 = dVar.f78141d;
            if (str4 == null) {
                i0Var.j0(487558831);
            } else {
                i0Var.j0(487558832);
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, d0Var2, nVar, 32.0f));
                a((i3 >> 3) & 112, i0Var, in.swiggy.android.widget.compose.kit.e.j(nVar, "layout_text"), str4);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 25, dVar, str, function1, qVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0290  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void g(s sVar, String str, boolean z, int i2, String str2, Function1 function1, androidx.compose.runtime.m mVar, int i3) {
        i0 i0Var;
        Object objB;
        int i4;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1235723780);
        int i5 = (i3 & 6) == 0 ? (i0Var2.i(sVar) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.g(str) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var2.h(z) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var2.e(i2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var2.g(str2) ? 16384 : 8192;
        }
        int i6 = 196608 & i3;
        c cVar = c.f78138a;
        if (i6 == 0) {
            i5 |= (262144 & i3) == 0 ? i0Var2.g(cVar) : i0Var2.i(cVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i3) == 0) {
            i5 |= i0Var2.i(function1) ? 1048576 : 524288;
        }
        if (i0Var2.Z(i5 & 1, (599187 & i5) != 599186)) {
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(sVar, str, i0Var2, i5 & 126, 60);
            com.airbnb.lottie.j value = lVarG.getValue();
            h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var2);
            Throwable thB = lVarG.b();
            boolean zG = i0Var2.g(lVarG) | i0Var2.g(h1VarW);
            Object objU = i0Var2.U();
            int i7 = i5;
            Object obj = androidx.compose.runtime.l.f6605a;
            if (zG || objU == obj) {
                objU = new SearchLandingLoadingWidgetKt$SearchLandingLottieAnimation$1$1(lVarG, h1VarW, null);
                i0Var2.t0(objU);
            }
            androidx.compose.runtime.j.i(sVar, thB, (Function2) objU, i0Var2);
            boolean zEquals = cVar.equals(cVar);
            int i8 = Integer.MAX_VALUE;
            if (i2 >= 0 && i2 != Integer.MAX_VALUE) {
                i8 = i2 + 1;
            }
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(value, zEquals, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i8, i0Var2, 956);
            if (!cVar.equals(cVar)) {
                androidx.work.impl.model.p.j();
                return;
            }
            float fFloatValue = ((Number) fVarA.getValue()).floatValue();
            boolean zD = i0Var2.d(fFloatValue);
            Object objU2 = i0Var2.U();
            if (zD || objU2 == obj) {
                objU2 = new com.swiggy.android.dw.renderer.compose.view.h(fFloatValue);
                i0Var2.t0(objU2);
            }
            Function0 function0 = (Function0) objU2;
            q qVarM = androidx.compose.foundation.layout.k.m(30.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), 300.0f));
            boolean z2 = (i7 & 57344) == 16384;
            Object objU3 = i0Var2.U();
            if (z2 || objU3 == obj) {
                objU3 = new in.swiggy.android.widget.menu.header.compose.p(str2, 8);
                i0Var2.t0(objU3);
            }
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarM, (Function1) objU3), sVar instanceof com.airbnb.lottie.compose.r ? "web_loader_lottie" : "local_loader_lottie");
            int i9 = i7 >> 3;
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            boolean zG2 = i0Var2.g(value) | i0Var2.g(context) | ((((i9 & 112) ^ 48) > 32 && i0Var2.h(z)) || (i9 & 48) == 32);
            Object objU4 = i0Var2.U();
            if (zG2 || objU4 == obj) {
                if (!z || value == null) {
                    objB = null;
                } else {
                    HashMap map = value.f14294f;
                    map.getClass();
                    boolean zIsEmpty = map.isEmpty();
                    boolean z3 = value.f14296h.e() > 0;
                    if (zIsEmpty || z3) {
                        objB = null;
                    } else {
                        in.swiggy.android.dls.utils.a aVar = new in.swiggy.android.dls.utils.a(context);
                        MapBuilder mapBuilder = new MapBuilder();
                        for (com.airbnb.lottie.model.c cVar2 : value.f14294f.values()) {
                            String str3 = cVar2.f14344a;
                            String str4 = cVar2.f14345c;
                            Typeface typefaceA = aVar.a(str3);
                            str4.getClass();
                            in.swiggy.android.dls.utils.a aVar2 = aVar;
                            boolean zK = StringsKt.K(str4, "Italic", false);
                            boolean zK2 = StringsKt.K(str4, "Bold", false);
                            if (zK && zK2) {
                                i4 = 3;
                            } else if (zK) {
                                i4 = 2;
                            } else {
                                i4 = zK2 ? 1 : 0;
                            }
                            if (typefaceA.getStyle() != i4) {
                                typefaceA = Typeface.create(typefaceA, i4);
                            }
                            String str5 = cVar2.f14344a;
                            str5.getClass();
                            String str6 = cVar2.b;
                            str6.getClass();
                            ListBuilder listBuilderB = kotlin.collections.z.b();
                            if (!StringsKt.T(str6)) {
                                listBuilderB.add(str6);
                            }
                            if (!StringsKt.T(str5)) {
                                if (StringsKt.T(str4)) {
                                    listBuilderB.add(str5);
                                } else {
                                    listBuilderB.add(str5 + "-" + str4);
                                }
                            }
                            ListIterator listIterator = kotlin.collections.z.a(listBuilderB).listIterator(0);
                            while (true) {
                                kotlin.collections.builders.d dVar = (kotlin.collections.builders.d) listIterator;
                                if (dVar.hasNext()) {
                                    String str7 = (String) dVar.next();
                                    typefaceA.getClass();
                                    mapBuilder.put(str7, typefaceA);
                                }
                            }
                            aVar = aVar2;
                        }
                        objB = mapBuilder.b();
                    }
                }
                i0Var2.t0(objB);
                objU4 = objB;
            }
            i0 i0Var3 = i0Var2;
            com.airbnb.lottie.compose.c.c(value, function0, qVarJ, false, false, false, false, null, false, null, null, o.b, false, false, (Map) objU4, null, false, i0Var3, 0, 48, 112632);
            i0Var = i0Var3;
        } else {
            i0 i0Var4 = i0Var2;
            i0Var4.c0();
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(sVar, str, z, i2, str2, function1, i3, 0);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void h(q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1709058099);
        int i3 = 2;
        int i4 = (i2 & 6) == 0 ? (i0Var.g(qVar) ? 4 : 2) | i2 : i2;
        int i5 = i2 & 48;
        c cVar = c.f78138a;
        if (i5 == 0) {
            i4 |= (i2 & 64) == 0 ? i0Var.g(cVar) : i0Var.i(cVar) ? 32 : 16;
        }
        if (!i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            i0Var.c0();
        } else {
            if (!cVar.equals(cVar)) {
                throw defpackage.w.y(90904367, i0Var, false);
            }
            i0Var.j0(-1476866662);
            androidx.compose.animation.core.i0 i0VarH = androidx.compose.animation.core.u1.h("search_landing_loading_shimmer", i0Var, 0);
            n nVar = f78165a;
            nVar.getClass();
            h0 h0VarB = androidx.compose.animation.core.u1.b(i0VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, androidx.compose.animation.core.c.d(4, 0L, new w1(1000, 0, b), nVar.f78173a), "search_landing_loading_shimmer_progress", i0Var, 29112, 0);
            boolean zG = i0Var.g(h0VarB);
            Object objU = i0Var.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (zG || objU == obj) {
                objU = new in.swiggy.address.requestAddress.ui.d(h0VarB, 13);
                i0Var.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            i0Var.s(false);
            long jQ1 = com.google.android.gms.dynamite.f.b0(i0Var).Q1();
            q qVarB = androidx.compose.ui.draw.n.b(n2.g(n2.e(qVar, 1.0f), 218.0f));
            Object objU2 = i0Var.U();
            if (objU2 == obj) {
                objU2 = new p0(26);
                i0Var.t0(objU2);
            }
            q qVarB2 = androidx.compose.ui.draw.h.b(androidx.compose.ui.graphics.i0.h(androidx.compose.ui.semantics.r.a(qVarB, (Function1) objU2), new p0(24)), new jc(jQ1, function0, i3));
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarN = androidx.compose.foundation.layout.k.n(qVarB2, 16.0f, 32.0f, 16.0f, 16.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            b(n2.p(nVar2, 200.0f, 10.0f), i0Var, 6);
            n1.a(i0Var, n2.g(nVar2, 10.0f));
            i0Var.j0(1915988274);
            for (int i6 = 0; i6 < 3; i6++) {
                n1.a(i0Var, n2.g(nVar2, 6.0f));
                c(i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.p(qVar, i2, 6);
        }
    }

    public static final long i(long j2, long j3) {
        int i2 = (int) (j3 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) - Float.intBitsToFloat(i2);
        int i3 = (int) (j3 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) - Float.intBitsToFloat(i3);
        float fCos = (float) Math.cos(0.3490658700466156d);
        float fSin = (float) Math.sin(0.3490658700466156d);
        float fIntBitsToFloat3 = ((fIntBitsToFloat * fCos) + Float.intBitsToFloat(i2)) - (fIntBitsToFloat2 * fSin);
        float f2 = fIntBitsToFloat2 * fCos;
        float fIntBitsToFloat4 = f2 + (fIntBitsToFloat * fSin) + Float.intBitsToFloat(i3);
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L);
    }
}
