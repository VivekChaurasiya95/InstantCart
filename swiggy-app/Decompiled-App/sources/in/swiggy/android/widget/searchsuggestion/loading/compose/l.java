package in.swiggy.android.widget.searchsuggestion.loading.compose;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.h0;
import androidx.compose.animation.core.r1;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.b2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.compose.s;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.search.result.overlays.n0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.compose.theme.x;
import in.swiggy.android.dls.compose.theme.y;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.widget.rig.compose.p0;
import java.util.HashMap;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f78254a = new r(a0.j(Float.valueOf(0.25f), Float.valueOf(0.4995f), Float.valueOf(0.5005f), Float.valueOf(0.75f)));
    public static final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.c b = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.c(5);

    public static final void a(float f2, int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-934432704);
        int i3 = (i0Var.d(f2) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVar, wVar.t(), androidx.compose.foundation.shape.g.b(f2)), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.i(f2, qVar, i2, 2);
        }
    }

    public static final void b(Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(601466738);
        int i3 = (i0Var.i(function0) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.h.b(androidx.compose.ui.graphics.i0.h(n2.e(nVar, 1.0f), new p0(28)), new b2(28, function0));
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarE, 16.0f, 8.0f, 16.0f, 2.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.o(nVar, 58.0f), CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE);
            com.google.android.gms.dynamite.f.c0(i0Var).getClass();
            a(8.0f, 0, i0Var, qVarJ);
            androidx.compose.foundation.layout.r.a(n2.s(nVar, 14.0f), i0Var, 6);
            c(i0Var, 0);
            i0Var.s(true);
            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.foundation.layout.r.a(n2.g(qVarE2, 12.0f), i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.f(function0, i2, 12);
        }
    }

    public static final void c(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(374533191);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, 138.0f), 58.0f);
            boolean zD = i0Var.d(2.0f);
            Object objU = i0Var.U();
            if (zD || objU == androidx.compose.runtime.l.f6605a) {
                objU = new n0(3);
                i0Var.t0(objU);
            }
            z0 z0Var = (z0) objU;
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.p(nVar, 138.0f, 18.0f), EntityTileTextContainer.TITLE);
            i0Var.j0(49132942);
            z2 z2Var = y.f44895a;
            x xVar = (x) i0Var.k(z2Var);
            i0Var.s(false);
            xVar.getClass();
            a(4.0f, 0, i0Var, qVarJ);
            androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(n2.p(nVar, 62.0f, 16.0f), "subtitle");
            i0Var.j0(49132942);
            x xVar2 = (x) i0Var.k(z2Var);
            i0Var.s(false);
            xVar2.getClass();
            a(4.0f, 0, i0Var, qVarJ2);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.a(i2, 22);
        }
    }

    public static final void d(k kVar, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2102771239);
        int i3 = i2 | (i0Var.g(kVar) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            e(kVar, function1, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, a.search_suggestion_loading_accessibility_label), qVar, null, i0Var, (i3 & 126) | 3072);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(kVar, function1, qVar, i2, 22);
        }
    }

    public static final void e(k kVar, Function1 function1, String str, androidx.compose.ui.q qVar, e eVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var;
        e eVar2;
        function1.getClass();
        str.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1920802871);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(kVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i3 | 221184;
        if (i0Var2.Z(i4 & 1, (74899 & i4) != 74898)) {
            i0Var2.j0(944391831);
            int i5 = ((Configuration) i0Var2.k(AndroidCompositionLocals_androidKt.f7932a)).screenHeightDp;
            i0Var2.s(false);
            i iVar = kVar.f78252d;
            boolean z = kVar.f78253e;
            h hVar = h.f78247a;
            if (Intrinsics.e(iVar, hVar)) {
                i0Var2.j0(944396010);
                int i6 = i5 - 141;
                if (i6 < 0) {
                    i6 = 0;
                }
                h(new f(i6 / 70, j(hVar, z)), qVar, i0Var2, ((i4 >> 9) & 112) | ((i4 >> 3) & 896));
                i0Var2.s(false);
                i0Var = i0Var2;
            } else {
                if (!(iVar instanceof g)) {
                    throw defpackage.w.y(944393612, i0Var2, false);
                }
                i0Var2.j0(944409509);
                i0Var = i0Var2;
                f((g) iVar, str, function1, androidx.compose.foundation.layout.k.o(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j(iVar, z), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, ((i4 >> 3) & 112) | ((i4 >> 6) & 896) | ((i4 << 6) & 7168));
                i0Var.s(false);
            }
            eVar2 = d.f78242a;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            eVar2 = eVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(kVar, function1, str, qVar, eVar2, i2, 23);
        }
    }

    public static final void f(g gVar, String str, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        q oVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2007238552);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(gVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            int i4 = i2 & 512;
            d dVar = d.f78242a;
            i3 |= i4 == 0 ? i0Var.g(dVar) : i0Var.i(dVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            gVar.getClass();
            String str2 = gVar.f78245a;
            boolean zT = StringsKt.T(str2);
            n nVar = n.f78260a;
            if (zT) {
                int i5 = gVar.b;
                oVar = i5 != 0 ? new o(i5) : nVar;
            } else {
                oVar = new p(str2);
            }
            androidx.compose.ui.q qVarThen = qVar.then(n2.f3607c);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarThen, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 1, qVarD);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (oVar.equals(nVar)) {
                i0Var.j0(-1683404033);
                androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(androidx.compose.foundation.layout.k.m(30.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), 300.0f)), new in.swiggy.android.widget.menu.header.compose.p(str, 9)), i0Var, 0);
                i0Var.s(false);
            } else if (oVar instanceof o) {
                i0Var.j0(-1683398654);
                int i6 = i3 << 9;
                g(new com.airbnb.lottie.compose.q(((o) oVar).f78261a), k(oVar), false, gVar.f78246c, str, function1, i0Var, (i6 & 57344) | 384 | (i6 & 458752) | (i6 & 3670016));
                i0Var.s(false);
            } else {
                if (!(oVar instanceof p)) {
                    throw defpackage.w.y(-1683405061, i0Var, false);
                }
                i0Var.j0(-1683382503);
                int i7 = i3 << 9;
                g(new com.airbnb.lottie.compose.r(((p) oVar).f78262a), k(oVar), true, gVar.f78246c, str, function1, i0Var, (i7 & 57344) | 384 | (i7 & 458752) | (i7 & 3670016));
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 26, gVar, str, function1, qVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0277  */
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
        Object obj;
        float fFloatValue;
        Object objB;
        int i4;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-2125745260);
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
        d dVar = d.f78242a;
        if (i6 == 0) {
            i5 |= (262144 & i3) == 0 ? i0Var2.g(dVar) : i0Var2.i(dVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i3) == 0) {
            i5 |= i0Var2.i(function1) ? 1048576 : 524288;
        }
        if (i0Var2.Z(i5 & 1, (599187 & i5) != 599186)) {
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(sVar, str, i0Var2, i5 & 126, 60);
            com.airbnb.lottie.j value = lVarG.getValue();
            h1 h1VarW = t.w(function1, i0Var2);
            Throwable thB = lVarG.b();
            boolean zG = i0Var2.g(lVarG) | i0Var2.g(h1VarW);
            Object objU = i0Var2.U();
            Object obj2 = androidx.compose.runtime.l.f6605a;
            if (zG || objU == obj2) {
                obj = null;
                objU = new SearchSuggestionLoadingWidgetKt$SearchSuggestionLottieAnimation$1$1(lVarG, h1VarW, null);
                i0Var2.t0(objU);
            } else {
                obj = null;
            }
            androidx.compose.runtime.j.i(sVar, thB, (Function2) objU, i0Var2);
            boolean zEquals = dVar.equals(dVar);
            int i7 = Integer.MAX_VALUE;
            if (i2 >= 0 && i2 != Integer.MAX_VALUE) {
                i7 = i2 + 1;
            }
            Object obj3 = obj;
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(value, zEquals, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i7, i0Var2, 956);
            if (dVar.equals(dVar)) {
                fFloatValue = ((Number) fVarA.getValue()).floatValue();
            } else {
                if (!dVar.equals(c.f78241a)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                fFloatValue = 0.0f;
            }
            boolean zD = i0Var2.d(fFloatValue);
            Object objU2 = i0Var2.U();
            if (zD || objU2 == obj2) {
                objU2 = new com.swiggy.android.dw.renderer.compose.view.h(fFloatValue);
                i0Var2.t0(objU2);
            }
            Function0 function0 = (Function0) objU2;
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(androidx.compose.foundation.layout.k.m(30.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), 300.0f)), new in.swiggy.android.widget.menu.header.compose.p(str2, 9));
            int i8 = i5 >> 3;
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            boolean zG2 = ((((i8 & 112) ^ 48) > 32 && i0Var2.h(z)) || (i8 & 48) == 32) | i0Var2.g(value) | i0Var2.g(context);
            Object objU3 = i0Var2.U();
            if (zG2 || objU3 == obj2) {
                if (!z || value == null) {
                    objB = obj3;
                } else {
                    HashMap map = value.f14294f;
                    map.getClass();
                    boolean zIsEmpty = map.isEmpty();
                    boolean z2 = value.f14296h.e() > 0;
                    if (zIsEmpty || z2) {
                        objB = obj3;
                    } else {
                        in.swiggy.android.dls.utils.a aVar = new in.swiggy.android.dls.utils.a(context);
                        MapBuilder mapBuilder = new MapBuilder();
                        for (com.airbnb.lottie.model.c cVar : value.f14294f.values()) {
                            String str3 = cVar.f14344a;
                            String str4 = cVar.f14345c;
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
                            String str5 = cVar.f14344a;
                            str5.getClass();
                            String str6 = cVar.b;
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
                                kotlin.collections.builders.d dVar2 = (kotlin.collections.builders.d) listIterator;
                                if (dVar2.hasNext()) {
                                    String str7 = (String) dVar2.next();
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
                objU3 = objB;
            }
            i0 i0Var3 = i0Var2;
            com.airbnb.lottie.compose.c.c(value, function0, qVarA, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.b, false, false, (Map) objU3, null, false, i0Var3, 0, 48, 112632);
            i0Var = i0Var3;
        } else {
            i0 i0Var4 = i0Var2;
            i0Var4.c0();
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.searchlanding.loading.compose.h(sVar, str, z, i2, str2, function1, i3, 1);
        }
    }

    public static final void h(f fVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        Function0 function0;
        int i3 = fVar.f78243a;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1930603489);
        int i4 = (i2 & 6) == 0 ? (i0Var.g(fVar) ? 4 : 2) | i2 : i2;
        int i5 = i2 & 48;
        d dVar = d.f78242a;
        if (i5 == 0) {
            i4 |= (i2 & 64) == 0 ? i0Var.g(dVar) : i0Var.i(dVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            c cVar = c.f78241a;
            Object obj = i3 > 0 ? dVar : cVar;
            boolean zEquals = obj.equals(dVar);
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zEquals) {
                i0Var.j0(-637949194);
                androidx.compose.animation.core.i0 i0VarH = u1.h("search_suggestion_loading_shimmer", i0Var, 0);
                f78254a.getClass();
                h0 h0VarB = u1.b(i0VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1000, 0, b, 2), RepeatMode.Restart), "search_suggestion_loading_shimmer_progress", i0Var, 29112, 0);
                boolean zG = i0Var.g(h0VarB);
                Object objU = i0Var.U();
                if (zG || objU == w0Var) {
                    objU = new in.swiggy.address.requestAddress.ui.d(h0VarB, 15);
                    i0Var.t0(objU);
                }
                function0 = (Function0) objU;
                i0Var.s(false);
            } else {
                if (!obj.equals(cVar)) {
                    throw defpackage.w.y(-1821696442, i0Var, false);
                }
                i0Var.j0(-637102088);
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.restaurant.commons.i(24);
                    i0Var.t0(objU2);
                }
                function0 = (Function0) objU2;
                i0Var.s(false);
            }
            k0 k0Var = n2.f3607c;
            androidx.compose.ui.q qVarThen = qVar.then(k0Var);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(androidx.compose.foundation.p.d(qVarThen, wVar.Q1(), androidx.compose.ui.graphics.i0.b));
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new p0(29);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarB, (Function1) objU3);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(k0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fVar.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            i0Var.j0(-813181574);
            for (int i6 = 0; i6 < i3; i6++) {
                b(function0, i0Var, 0);
            }
            a1.x(i0Var, false, true, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(fVar, qVar, i2, 17);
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

    public static final int j(i iVar, boolean z) {
        iVar.getClass();
        if (Intrinsics.e(iVar, h.f78247a)) {
            return (z ? 12 : 0) + 16;
        }
        if (iVar instanceof g) {
            return z ? 12 : 0;
        }
        androidx.work.impl.model.p.j();
        return 0;
    }

    public static final String k(q qVar) {
        if (qVar instanceof p) {
            return "remote_lottie_images/";
        }
        if (!qVar.equals(n.f78260a) && !(qVar instanceof o)) {
            androidx.work.impl.model.p.j();
        }
        return null;
    }
}
