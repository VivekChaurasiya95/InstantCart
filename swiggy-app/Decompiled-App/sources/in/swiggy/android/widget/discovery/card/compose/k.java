package in.swiggy.android.widget.discovery.card.compose;

import android.content.Context;
import android.graphics.Color;
import androidx.compose.animation.c0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.p;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.composer.feature.referral.ui.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.discovery.card.compose.kit.s;
import in.swiggy.android.widget.discovery.card.compose.kit.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f70401a = i0.c(4280887593L);
    public static final long b = i0.c(4293980405L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f70402c = i0.c(3425973820L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f70403d = i0.c(4278190080L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f70404e = i0.b(234881023);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f70405f = i0.c(3422552064L);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f70406g = i0.c(3439329279L);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f70407h = 0;

    public static final void a(long j2, String str, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-692514561);
        int i3 = i2 | (i0Var.f(j2) ? 4 : 2) | (i0Var.g(str) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarO = n2.o(androidx.compose.foundation.layout.k.k(nVar, 1.0f), 52.0f);
            long j3 = f70403d;
            u0 u0Var = i0.b;
            q qVarK = androidx.compose.foundation.layout.k.k(p.d(qVarO, j3, u0Var), 1.0f);
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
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
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String strW = StringsKt.W(2, String.valueOf(j2));
            TextStyleV2 textStyleV2 = TextStyleV2.HEADER2_NEUTRAL_BLACK;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            x.g(strW, textStyleV2, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            x.g(str, TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor, p.d(n2.e(w.f3660a.a(nVar, androidx.compose.ui.b.f6885h), 1.0f), f70404e, u0Var), 1, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, ((i3 >> 3) & 14) | 25008, 0, 8128);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.a(str, j2, i2, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:182:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:185:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:187:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:190:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:192:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v38 */
    public static final void b(final in.swiggy.android.widget.discovery.card.compose.kit.l lVar, final s sVar, final boolean z, final boolean z2, final boolean z3, final com.google.android.exoplayer2.r rVar, final boolean z4, final boolean z5, final Function0 function0, final Function0 function1, final Function0 function2, final q qVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var;
        boolean z6;
        androidx.compose.runtime.i0 i0Var2;
        boolean z7;
        androidx.compose.ui.g gVar;
        ?? r14;
        float f2;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        float f3;
        boolean z12;
        q qVarD;
        float f4;
        int i3;
        String str;
        in.swiggy.android.widget.discovery.card.compose.kit.r rVar2;
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.b;
        androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6885h;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-922442888);
        int i4 = i2 | (i0Var3.g(lVar) ? 4 : 2) | (i0Var3.g(sVar) ? 32 : 16) | (i0Var3.h(z) ? 256 : 128) | (i0Var3.h(z2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var3.h(z3) ? 16384 : 8192) | (i0Var3.i(rVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var3.h(z4) ? 1048576 : 524288) | (i0Var3.h(z5) ? 8388608 : 4194304) | (i0Var3.i(function0) ? 67108864 : 33554432) | (i0Var3.i(function1) ? 536870912 : 268435456);
        if (i0Var3.Z(i4 & 1, ((i4 & 306783379) == 306783378 && (((i0Var3.i(function2) ? (char) 4 : (char) 2) | (i0Var3.g(qVar) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            in.swiggy.android.widget.discovery.card.compose.kit.m mVar2 = lVar.f70443j;
            q qVarA = androidx.compose.ui.draw.n.a(qVar, androidx.compose.foundation.shape.g.c(mVar2.f70446a, mVar2.b, mVar2.f70448d, mVar2.f70447c));
            boolean z13 = (i4 & 14) == 4;
            Object objU = i0Var3.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (z13 || objU == obj) {
                objU = new in.swiggy.android.swiggylynx.webchromeclient.a(lVar, 26);
                i0Var3.t0(objU);
            }
            q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.ui.semantics.r.b(qVarA, false, (Function1) objU), function2);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function3);
            } else {
                i0Var3.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD2, function8);
            if (z) {
                String str2 = sVar != null ? sVar.f70473d : null;
                if (str2 == null || StringsKt.T(str2)) {
                    androidx.compose.runtime.i0 i0Var4 = i0Var3;
                    z6 = false;
                    i0Var4.j0(1579114256);
                    i0Var2 = i0Var4;
                } else {
                    i0Var3.j0(1603712601);
                    k0 k0Var = n2.f3607c;
                    Object objU2 = i0Var3.U();
                    if (objU2 == obj) {
                        objU2 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(1);
                        i0Var3.t0(objU2);
                    }
                    Function1 function9 = (Function1) objU2;
                    boolean zI = i0Var3.i(rVar);
                    Object objU3 = i0Var3.U();
                    if (zI || objU3 == obj) {
                        objU3 = new e(rVar, 0);
                        i0Var3.t0(objU3);
                    }
                    androidx.compose.ui.viewinterop.g.a(function9, k0Var, (Function1) objU3, i0Var3, 54, 0);
                    androidx.compose.runtime.i0 i0Var5 = i0Var3;
                    if (z3) {
                        z6 = false;
                        i0Var5.j0(1579114256);
                        i0Var5.s(false);
                        i0Var2 = i0Var5;
                    } else {
                        i0Var5.j0(1604732873);
                        r.a(p.d(k0Var, b, i0.b), i0Var5, 6);
                        z6 = false;
                        i0Var5.s(false);
                        i0Var2 = i0Var5;
                    }
                }
            } else {
                androidx.compose.runtime.i0 i0Var6 = i0Var3;
                z6 = false;
                i0Var6.j0(1579114256);
                i0Var2 = i0Var6;
            }
            i0Var2.s(z6);
            androidx.compose.animation.o.d((z && z2 && z3) ? false : true, null, c0.e(null, 3), c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(-1360471718, new in.swiggy.android.dogallery.ui.gallery.tab.a(sVar, 17), i0Var2), i0Var2, 200064, 18);
            in.swiggy.android.widget.discovery.card.compose.kit.p pVar = sVar != null ? sVar.f70480k : null;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            w wVar = w.f3660a;
            if (pVar == null) {
                i0Var2.j0(1605616155);
                i0Var2.s(false);
                z7 = false;
            } else {
                i0Var2.j0(1605616156);
                z7 = false;
                h(pVar, n2.g(n2.e(wVar.a(nVar, gVar2), 1.0f), pVar.f70459c), i0Var2, 0);
                i0Var2.s(false);
            }
            in.swiggy.android.widget.discovery.card.compose.kit.p pVar2 = sVar != null ? sVar.f70481l : null;
            if (pVar2 == null) {
                i0Var2.j0(1605921784);
                i0Var2.s(z7);
                gVar = gVar3;
                r14 = z7;
            } else {
                i0Var2.j0(1605921785);
                gVar = gVar3;
                r14 = 0;
                h(pVar2, n2.g(n2.e(wVar.a(nVar, gVar), 1.0f), pVar2.f70459c), i0Var2, 0);
                i0Var2.s(false);
            }
            in.swiggy.android.widget.discovery.card.compose.kit.q qVar2 = sVar != null ? sVar.f70482m : null;
            if (qVar2 == null) {
                i0Var2.j0(1606226917);
                i0Var2.s(r14);
            } else {
                i0Var2.j0(1606226918);
                f(qVar2, n2.e(wVar.a(nVar, gVar), 1.0f), i0Var2, r14);
                i0Var2.s(r14);
            }
            String str3 = (sVar == null || (rVar2 = sVar.f70479j) == null) ? null : rVar2.f70464a;
            if (str3 == null) {
                i0Var2.j0(1606504739);
                z8 = false;
                i0Var2.s(false);
                f2 = 1.0f;
            } else {
                i0Var2.j0(1606504740);
                f2 = 1.0f;
                coil.compose.l.a(str3, null, n2.e(wVar.a(nVar, gVar2), 1.0f), null, null, androidx.compose.ui.layout.o.f7681d, null, i0Var2, 1572912, 952);
                z8 = false;
                i0Var2.s(false);
            }
            in.swiggy.android.widget.discovery.card.compose.kit.o oVar = sVar != null ? sVar.n : null;
            if (oVar == null) {
                i0Var2.j0(1606862944);
            } else {
                i0Var2.j0(1606862945);
                e(oVar, function1, n2.e(wVar.a(nVar, gVar), f2), i0Var2, (i4 >> 24) & 112);
            }
            i0Var2.s(z8);
            if (z && sVar != null && sVar.f70478i && z3 && !z5) {
                i0Var2.j0(1607330704);
                in.swiggy.android.widget.discovery.card.compose.kit.r rVar3 = sVar.f70479j;
                q qVarA2 = wVar.a(nVar, (rVar3 == null || !rVar3.f70470h) ? androidx.compose.ui.b.f6880c : androidx.compose.ui.b.f6886i);
                if (rVar3 == null || !rVar3.f70470h) {
                    f3 = rVar3 != null ? rVar3.f70466d : 10.0f;
                } else {
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                q qVarP = n2.p(androidx.compose.foundation.layout.k.o(qVarA2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, rVar3 != null ? rVar3.f70467e : 10.0f, (rVar3 == null || !rVar3.f70470h) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : rVar3.f70468f, 1), rVar3 != null ? rVar3.b : 28.0f, rVar3 != null ? rVar3.f70465c : 28.0f);
                if (rVar3 != null) {
                    z12 = true;
                    if (rVar3.f70469g) {
                        qVarD = nVar;
                    }
                    q qVarThen = qVarP.then(qVarD);
                    if (rVar3 == null && rVar3.f70469g == z12) {
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        f4 = 5.0f;
                    }
                    q qVarC2 = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.layout.k.k(qVarThen, f4), function0);
                    if (z4) {
                        i3 = o.discovery_card_volume_mute;
                    } else {
                        i3 = o.discovery_card_volume_unmute;
                    }
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i3, i0Var2, 0);
                    if (z4) {
                        str = "Unmute video";
                    } else {
                        str = "Mute video";
                    }
                    p.a(cVarA0, str, qVarC2, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 8, 120);
                    z9 = false;
                } else {
                    z12 = true;
                }
                qVarD = p.d(nVar, f70402c, androidx.compose.foundation.shape.g.f4514a);
                q qVarThen2 = qVarP.then(qVarD);
                if (rVar3 == null) {
                    f4 = 5.0f;
                } else {
                    f4 = 5.0f;
                }
                q qVarC3 = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.layout.k.k(qVarThen2, f4), function0);
                if (z4) {
                    i3 = o.discovery_card_volume_mute;
                } else {
                    i3 = o.discovery_card_volume_unmute;
                }
                androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(i3, i0Var2, 0);
                if (z4) {
                    str = "Unmute video";
                } else {
                    str = "Mute video";
                }
                p.a(cVarA1, str, qVarC3, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 8, 120);
                z9 = false;
            } else {
                gVar = gVar;
                z9 = false;
                i0Var2.j0(1579114256);
            }
            i0Var2.s(z9);
            if (lVar.f70445l) {
                i0Var2.j0(1609111840);
                androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
                q qVarE = n2.e(wVar.a(nVar, gVar), 1.0f);
                long j2 = f70401a;
                q qVarO = androidx.compose.foundation.layout.k.o(p.c(qVarE, com.moengage.pushbase.a.W(a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.4f, j2, 14)), new androidx.compose.ui.graphics.a0(j2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 5);
                androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var2, 48);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarO);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function3);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA, function4);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, function5);
                androidx.activity.a.u(iHashCode2, i0Var2, function6, i0Var2, function7);
                androidx.compose.runtime.j.r(i0Var2, qVarD3, function8);
                String str4 = lVar.f70437d;
                if (str4 == null) {
                    i0Var2.j0(-1431233429);
                } else {
                    i0Var2.j0(-1431233428);
                    coil.compose.l.a(str4, null, n2.g(n2.s(nVar, lVar.f70438e), lVar.f70439f), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var2, 1572912, 952);
                }
                i0Var2.s(false);
                n1.a(i0Var2, n2.g(nVar, 8.0f));
                x.g(lVar.f70440g, lVar.f70442i, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.m(lVar.f70441h, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), 1, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var2, 1597824, 0, 8064);
                z11 = true;
                i0Var2.s(true);
                z10 = false;
            } else {
                z10 = false;
                z11 = true;
                i0Var2.j0(1579114256);
            }
            i0Var2.s(z10);
            i0Var2.s(z11);
            i0Var = i0Var2;
        } else {
            androidx.compose.runtime.i0 i0Var7 = i0Var3;
            i0Var7.c0();
            i0Var = i0Var7;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(sVar, z, z2, z3, rVar, z4, z5, function0, function1, function2, qVar, i2) { // from class: in.swiggy.android.widget.discovery.card.compose.f
                public final /* synthetic */ s b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f70336c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f70337d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f70338e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ com.google.android.exoplayer2.r f70339f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f70340g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ boolean f70341h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function0 f70342i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ Function0 f70343j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ Function0 f70344k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ q f70345l;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    k.b(this.f70335a, this.b, this.f70336c, this.f70337d, this.f70338e, this.f70339f, this.f70340g, this.f70341h, this.f70342i, this.f70343j, this.f70344k, this.f70345l, (androidx.compose.runtime.m) obj2, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:233:0x071a  */
    /* JADX WARN: Code duplicated, block: B:237:0x0763  */
    /* JADX WARN: Code duplicated, block: B:243:0x0782  */
    /* JADX WARN: Code duplicated, block: B:249:0x0806  */
    /* JADX WARN: Code duplicated, block: B:253:0x084f  */
    /* JADX WARN: Code duplicated, block: B:257:0x089f  */
    /* JADX WARN: Code duplicated, block: B:263:0x08cf  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(final in.swiggy.android.widget.discovery.card.compose.kit.k kVar, Function1 function1, q qVar, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        androidx.compose.runtime.i0 i0Var;
        Throwable th;
        h1 h1Var;
        y2 y2Var;
        ArrayList arrayListM;
        int i3;
        int i4;
        int i5;
        Object obj;
        boolean z;
        boolean z2;
        final u2 u2Var;
        final g1 g1Var;
        h1 h1Var2;
        d0 d0Var;
        h1 h1Var3;
        g1 g1Var2;
        h1 h1Var4;
        g1 g1Var3;
        androidx.compose.runtime.i0 i0Var2;
        Object obj2;
        String str;
        g1 g1Var4;
        boolean zG;
        Object objU;
        com.google.android.exoplayer2.r rVar;
        h1 h1Var5;
        h1 h1Var6;
        y2 y2Var2;
        boolean zI;
        Object objU2;
        boolean zG2;
        List list;
        Object objH;
        y2 y2Var3;
        boolean zG3;
        Object objU3;
        h1 h1Var7;
        h1 h1Var8;
        g1 g1Var5;
        h1 h1Var9;
        h1 h1Var10;
        boolean zG4;
        Object objU4;
        boolean zG5;
        Object objU5;
        h1 h1Var11;
        kVar.getClass();
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(677807546);
        int i6 = (i2 & 6) == 0 ? (i0Var3.g(kVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i6 |= i0Var3.i(function1) ? 32 : 16;
        }
        int i7 = i6 | 384;
        if (i0Var3.Z(i7 & 1, (i7 & 147) != 146)) {
            ArrayList arrayList = kVar.f70425d;
            boolean z3 = kVar.f70429h;
            int i8 = kVar.f70428g;
            int i9 = kVar.f70427f;
            t tVar = kVar.f70426e;
            Object obj3 = kVar.f70424c;
            if (arrayList.isEmpty() && tVar == null) {
                y1 y1VarW = i0Var3.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new e0(kVar, function1, i2);
                    return;
                }
                return;
            }
            Context context = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
            y2 y2Var4 = (y2) i0Var3.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) i0Var3.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            int i10 = i9;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(kVar.r, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            final d0 d0VarA = g0.a(0, 0, i0Var3, 3);
            h1 h1VarA = androidx.compose.foundation.interaction.e.a(d0VarA.f3761g, i0Var3);
            boolean zG6 = i0Var3.g(obj3) | i0Var3.g(arrayList) | i0Var3.g(tVar) | i0Var3.e(i10) | i0Var3.e(i8) | i0Var3.h(z3);
            Object objU6 = i0Var3.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG6 || objU6 == w0Var) {
                ListBuilder listBuilderB = kotlin.collections.z.b();
                int i11 = 0;
                th = null;
                for (Object obj4 : arrayList) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        a0.p();
                        throw null;
                    }
                    listBuilderB.add(new l(i11, (in.swiggy.android.widget.discovery.card.compose.kit.l) obj4));
                    y2VarCollectAsStateWithLifecycle = y2VarCollectAsStateWithLifecycle;
                    i11 = i12;
                    h1VarA = h1VarA;
                }
                h1Var = h1VarA;
                y2Var = y2VarCollectAsStateWithLifecycle;
                if (tVar != null) {
                    listBuilderB.add(new m(tVar));
                }
                ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
                if (i10 < 1) {
                    i10 = 1;
                }
                if (i10 == 1) {
                    ArrayList arrayList2 = new ArrayList(b0.q(listBuilderA, 10));
                    ListIterator listIterator = listBuilderA.listIterator(0);
                    while (true) {
                        kotlin.collections.builders.d dVar = (kotlin.collections.builders.d) listIterator;
                        if (!dVar.hasNext()) {
                            break;
                        } else {
                            arrayList2.add(kotlin.collections.z.c((n) dVar.next()));
                        }
                    }
                    objU6 = arrayList2;
                } else {
                    int iMax = Math.max(i8, ((listBuilderA.size() + i10) - 1) / i10);
                    if (iMax < 1) {
                        iMax = 1;
                    }
                    int i13 = i10 * iMax;
                    ArrayList arrayList3 = new ArrayList(i13);
                    for (int i14 = 0; i14 < i13; i14++) {
                        arrayList3.add((n) CollectionsKt.W(i14, listBuilderA));
                    }
                    if (z3) {
                        arrayListM = new ArrayList(iMax);
                        for (int i15 = 0; i15 < iMax; i15++) {
                            ArrayList arrayList4 = new ArrayList(i10);
                            for (int i16 = 0; i16 < i10; i16++) {
                                arrayList4.add((n) CollectionsKt.W((i16 * iMax) + i15, arrayList3));
                            }
                            arrayListM.add(arrayList4);
                        }
                    } else {
                        arrayListM = CollectionsKt.M(arrayList3, i10);
                    }
                    objU6 = arrayListM;
                }
                i0Var3.t0(objU6);
            } else {
                h1Var = h1VarA;
                y2Var = y2VarCollectAsStateWithLifecycle;
                th = null;
            }
            List list2 = (List) objU6;
            boolean zG7 = i0Var3.g(list2);
            Object objU7 = i0Var3.U();
            if (zG7 || objU7 == w0Var) {
                MapBuilder mapBuilder = new MapBuilder();
                int i17 = 0;
                for (Object obj5 : list2) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        a0.p();
                        throw th;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj6 : (List) obj5) {
                        if (obj6 instanceof l) {
                            arrayList5.add(obj6);
                        }
                    }
                    Iterator it = arrayList5.iterator();
                    while (it.hasNext()) {
                        mapBuilder.put(Integer.valueOf(((l) it.next()).f70494a), Integer.valueOf(i17));
                    }
                    i17 = i18;
                }
                objU7 = mapBuilder.b();
                i0Var3.t0(objU7);
            }
            final Map map = (Map) objU7;
            boolean zG8 = i0Var3.g(obj3);
            Object objU8 = i0Var3.U();
            if (zG8 || objU8 == w0Var) {
                i3 = 0;
                objU8 = androidx.compose.runtime.j.p(0);
                i0Var3.t0(objU8);
            } else {
                i3 = 0;
            }
            final g1 g1Var6 = (g1) objU8;
            boolean zG9 = i0Var3.g(obj3);
            Object objU9 = i0Var3.U();
            if (zG9 || objU9 == w0Var) {
                objU9 = androidx.compose.runtime.j.p(i3);
                i0Var3.t0(objU9);
            }
            g1 g1Var7 = (g1) objU9;
            Object objU10 = i0Var3.U();
            if (objU10 == w0Var) {
                objU10 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var3.t0(objU10);
            }
            final h1 h1Var12 = (h1) objU10;
            Object objU11 = i0Var3.U();
            if (objU11 == w0Var) {
                objU11 = com.airbnb.lottie.compose.a.c(!arrayList.isEmpty(), i0Var3);
            }
            final h1 h1Var13 = (h1) objU11;
            Object objU12 = i0Var3.U();
            if (objU12 == w0Var) {
                objU12 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var3.t0(objU12);
            }
            h1 h1Var14 = (h1) objU12;
            boolean zG10 = i0Var3.g(lifecycleOwner);
            Object objU13 = i0Var3.U();
            if (zG10 || objU13 == w0Var) {
                objU13 = androidx.compose.runtime.t.p(Boolean.valueOf(lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                i0Var3.t0(objU13);
            }
            h1 h1Var15 = (h1) objU13;
            Object objU14 = i0Var3.U();
            if (objU14 == w0Var) {
                objU14 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var3.t0(objU14);
            }
            h1 h1Var16 = (h1) objU14;
            boolean zG11 = i0Var3.g(obj3);
            Object objU15 = i0Var3.U();
            if (zG11 || objU15 == w0Var) {
                objU15 = androidx.compose.runtime.t.p(0L);
                i0Var3.t0(objU15);
            }
            h1 h1Var17 = (h1) objU15;
            boolean zG12 = i0Var3.g(obj3);
            Object objU16 = i0Var3.U();
            if (zG12 || objU16 == w0Var) {
                objU16 = androidx.compose.runtime.t.n(0L);
                i0Var3.t0(objU16);
            }
            u2 u2Var2 = (u2) objU16;
            boolean zG13 = i0Var3.g(obj3);
            Object objU17 = i0Var3.U();
            if (zG13 || objU17 == w0Var) {
                i4 = 0;
                objU17 = androidx.compose.runtime.j.p(0);
                i0Var3.t0(objU17);
            } else {
                i4 = 0;
            }
            g1 g1Var8 = (g1) objU17;
            boolean zG14 = i0Var3.g(obj3);
            Object objU18 = i0Var3.U();
            if (zG14 || objU18 == w0Var) {
                objU18 = androidx.compose.runtime.j.p(i4);
                i0Var3.t0(objU18);
            }
            final g1 g1Var9 = (g1) objU18;
            boolean zG15 = i0Var3.g(obj3);
            Object objU19 = i0Var3.U();
            if (zG15 || objU19 == w0Var) {
                objU19 = androidx.compose.runtime.j.p(i4);
                i0Var3.t0(objU19);
            }
            final g1 g1Var10 = (g1) objU19;
            boolean zG16 = i0Var3.g(obj3);
            Object objU20 = i0Var3.U();
            if (zG16 || objU20 == w0Var) {
                objU20 = androidx.compose.runtime.t.p("");
                i0Var3.t0(objU20);
            }
            h1 h1Var18 = (h1) objU20;
            boolean zG17 = i0Var3.g(obj3);
            Object objU21 = i0Var3.U();
            if (zG17 || objU21 == w0Var) {
                i5 = 0;
                objU21 = androidx.compose.runtime.j.p(0);
                i0Var3.t0(objU21);
            } else {
                i5 = 0;
            }
            g1 g1Var11 = (g1) objU21;
            boolean zG18 = i0Var3.g(obj3);
            Object objU22 = i0Var3.U();
            if (zG18 || objU22 == w0Var) {
                objU22 = androidx.compose.runtime.j.p(i5);
                i0Var3.t0(objU22);
            }
            g1 g1Var12 = (g1) objU22;
            boolean zG19 = i0Var3.g(obj3);
            Object objU23 = i0Var3.U();
            if (zG19 || objU23 == w0Var) {
                objU23 = androidx.compose.runtime.t.p(RegionUtil.REGION_STRING_AUTO);
                i0Var3.t0(objU23);
            }
            final h1 h1Var19 = (h1) objU23;
            boolean zG20 = i0Var3.g(obj3);
            Object objU24 = i0Var3.U();
            if (zG20 || objU24 == w0Var) {
                objU24 = androidx.compose.runtime.t.p("LEFT");
                i0Var3.t0(objU24);
            }
            final h1 h1Var20 = (h1) objU24;
            boolean zG21 = i0Var3.g(context);
            Object objU25 = i0Var3.U();
            if (zG21 || objU25 == w0Var) {
                com.google.android.exoplayer2.e0 e0VarA = new com.google.android.exoplayer2.q(context).a();
                e0VarA.f0(0);
                e0VarA.j();
                e0VarA.R(false);
                e0VarA.T(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var3.t0(e0VarA);
                obj = e0VarA;
            } else {
                obj = objU25;
            }
            final com.google.android.exoplayer2.r rVar2 = (com.google.android.exoplayer2.r) obj;
            rVar2.getClass();
            final h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var3);
            s2 s2Var = (s2) g1Var6;
            in.swiggy.android.widget.discovery.card.compose.kit.l lVar = (in.swiggy.android.widget.discovery.card.compose.kit.l) CollectionsKt.W(s2Var.i(), arrayList);
            s sVar = lVar != null ? (s) CollectionsKt.W(((s2) g1Var7).i(), lVar.f70436c) : th;
            final h1 h1VarW2 = androidx.compose.runtime.t.w(Integer.valueOf(s2Var.i()), i0Var3);
            final h1 h1VarW3 = androidx.compose.runtime.t.w(Integer.valueOf(((s2) g1Var7).i()), i0Var3);
            final h1 h1VarW4 = androidx.compose.runtime.t.w(Integer.valueOf(((s2) g1Var11).i()), i0Var3);
            final h1 h1VarW5 = androidx.compose.runtime.t.w(Integer.valueOf(((s2) g1Var12).i()), i0Var3);
            final h1 h1VarW6 = androidx.compose.runtime.t.w(lVar, i0Var3);
            Object obj7 = sVar != 0 ? sVar.f70473d : th;
            if (obj7 == null) {
                obj7 = "";
            }
            final h1 h1VarW7 = androidx.compose.runtime.t.w(obj7, i0Var3);
            final h1 h1VarW8 = androidx.compose.runtime.t.w(Boolean.valueOf(((Boolean) h1Var14.getValue()).booleanValue() && ((Boolean) y2Var4.getValue()).booleanValue() && ((Boolean) h1Var15.getValue()).booleanValue() && !((Boolean) h1Var16.getValue()).booleanValue() && ((Boolean) h1Var13.getValue()).booleanValue() && sVar != 0), i0Var3);
            Boolean bool = (Boolean) h1VarW8.getValue();
            boolean zBooleanValue = bool.booleanValue();
            Object obj8 = sVar != 0 ? sVar.f70473d : th;
            Object obj9 = obj8 != null ? obj8 : "";
            boolean zG22 = i0Var3.g(h1Var15) | i0Var3.i(lifecycleOwner);
            Object objU26 = i0Var3.U();
            if (zG22 || objU26 == w0Var) {
                objU26 = new in.swiggy.android.widget.animated.carousel.compose.g(lifecycleOwner, h1Var15, 1);
                i0Var3.t0(objU26);
            }
            androidx.compose.runtime.j.e(lifecycleOwner, (Function1) objU26, i0Var3);
            boolean zI2 = i0Var3.i(context);
            Object objU27 = i0Var3.U();
            if (zI2 || objU27 == w0Var) {
                objU27 = new in.swiggy.android.widget.animated.carousel.compose.factory.a(4, context, h1Var16);
                i0Var3.t0(objU27);
            }
            androidx.compose.runtime.j.e(context, (Function1) objU27, i0Var3);
            final g1 g1Var13 = g1Var8;
            boolean zG23 = i0Var3.g(h1VarW) | i0Var3.g(h1VarW4) | i0Var3.g(h1VarW5) | i0Var3.i(rVar2) | i0Var3.g(h1VarW6) | i0Var3.g(h1VarW3) | i0Var3.g(h1Var19) | i0Var3.g(h1Var20) | i0Var3.g(g1Var7) | i0Var3.g(g1Var13) | i0Var3.g(u2Var2) | i0Var3.g(h1VarW2);
            int i19 = i7 & 14;
            boolean zI3 = zG23 | (i19 == 4) | i0Var3.i(map) | i0Var3.g(d0VarA) | i0Var3.g(g1Var6) | i0Var3.g(h1VarW7) | i0Var3.g(h1VarW8) | i0Var3.g(g1Var10) | i0Var3.g(g1Var9);
            Object objU28 = i0Var3.U();
            if (zI3 || objU28 == w0Var) {
                z = false;
                z2 = true;
                u2Var = u2Var2;
                g1Var = g1Var7;
                objU28 = new Function1() { // from class: in.swiggy.android.widget.discovery.card.compose.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj10) {
                        ((androidx.compose.runtime.d0) obj10).getClass();
                        com.google.android.exoplayer2.r rVar3 = rVar2;
                        j jVar = new j(rVar3, h1Var12, h1VarW, h1VarW4, h1VarW5, kVar, map, d0VarA, h1VarW6, h1VarW3, h1Var19, h1Var20, g1Var, g1Var13, u2Var, h1VarW2, g1Var6, h1Var13, h1VarW7, h1VarW8, g1Var10, g1Var9);
                        rVar3.W(jVar);
                        return new androidx.activity.compose.l(21, rVar3, jVar);
                    }
                };
                h1Var2 = h1VarW;
                d0Var = d0VarA;
                h1Var3 = h1Var20;
                g1Var13 = g1Var13;
                g1Var2 = g1Var6;
                h1Var4 = h1Var13;
                g1Var3 = g1Var9;
                androidx.compose.runtime.i0 i0Var4 = i0Var3;
                rVar2 = rVar2;
                i0Var4.t0(objU28);
                i0Var2 = i0Var4;
            } else {
                i0Var2 = i0Var3;
                h1Var3 = h1Var20;
                d0Var = d0VarA;
                g1Var3 = g1Var9;
                g1Var2 = g1Var6;
                z2 = true;
                z = false;
                h1Var2 = h1VarW;
                u2Var = u2Var2;
                h1Var4 = h1Var13;
                g1Var = g1Var7;
            }
            androidx.compose.runtime.j.e(rVar2, (Function1) objU28, i0Var2);
            boolean zG24 = i0Var2.g(r21);
            Object objU29 = i0Var2.U();
            if (zG24) {
                obj2 = w0Var;
            } else {
                obj2 = w0Var;
                if (objU29 == obj2) {
                }
                str = obj9;
                androidx.compose.runtime.j.g(i0Var2, str, (Function2) objU29);
                Object[] objArr = {str, bool, Integer.valueOf(((s2) g1Var13).i()), Integer.valueOf(((s2) g1Var3).i())};
                g1Var4 = g1Var3;
                zG = i0Var2.g(str) | i0Var2.i(rVar2) | i0Var2.g(g1Var13) | i0Var2.g(g1Var3) | i0Var2.g(h1Var18) | i0Var2.g(g1Var11) | i0Var2.g(g1Var2) | i0Var2.g(g1Var12) | i0Var2.g(g1Var) | i0Var2.g(h1Var19) | i0Var2.g(h1Var3) | i0Var2.g(h1Var2) | i0Var2.h(zBooleanValue);
                objU = i0Var2.U();
                if (!zG || objU == obj2) {
                    com.google.android.exoplayer2.r rVar3 = rVar2;
                    h1 h1Var21 = h1Var2;
                    objU = new DiscoveryCardRendererKt$DiscoveryCardCarousel$6$1(str, rVar3, zBooleanValue, h1Var12, g1Var13, g1Var4, h1Var18, g1Var2, g1Var11, g1Var, g1Var12, h1Var19, h1Var3, h1Var21, null);
                    rVar = rVar3;
                    h1Var5 = h1Var19;
                    h1Var6 = h1Var21;
                    i0Var2.t0(objU);
                } else {
                    h1Var5 = h1Var19;
                    h1Var6 = h1Var2;
                    rVar = rVar2;
                }
                androidx.compose.runtime.j.j(objArr, (Function2) objU, i0Var2);
                Boolean bool2 = (Boolean) y2Var.getValue();
                bool2.getClass();
                y2Var2 = y2Var;
                zI = i0Var2.i(rVar) | i0Var2.g(y2Var2);
                objU2 = i0Var2.U();
                if (zI || objU2 == obj2) {
                    objU2 = new DiscoveryCardRendererKt$DiscoveryCardCarousel$7$1(rVar, y2Var2, null);
                    i0Var2.t0(objU2);
                }
                androidx.compose.runtime.j.g(i0Var2, bool2, (Function2) objU2);
                zG2 = i0Var2.g(d0Var);
                Object objU30 = i0Var2.U();
                if (!zG2 || objU30 == obj2) {
                    list = r23;
                    objH = androidx.compose.runtime.t.h(new in.swiggy.android.widget.cart.crouton.compose.p(3, d0Var, list));
                    i0Var2.t0(objH);
                } else {
                    objH = objU30;
                    list = list2;
                }
                y2Var3 = (y2) objH;
                Integer numValueOf = Integer.valueOf(((Number) y2Var3.getValue()).intValue());
                Boolean bool3 = (Boolean) y2Var4.getValue();
                bool3.getClass();
                zG3 = i0Var2.g(y2Var4) | i0Var2.i(list) | i0Var2.g(y2Var3) | i0Var2.g(g1Var2) | i0Var2.g(u2Var) | i0Var2.g(h1Var5) | i0Var2.g(h1Var17) | i0Var2.g(h1Var3) | i0Var2.g(g1Var) | i0Var2.g(g1Var13) | i0Var2.g(h1Var6);
                objU3 = i0Var2.U();
                if (!zG3 || objU3 == obj2) {
                    h1Var7 = h1Var6;
                    g1 g1Var14 = g1Var2;
                    h1 h1Var22 = h1Var4;
                    objU3 = new DiscoveryCardRendererKt$DiscoveryCardCarousel$8$1(list, y2Var4, y2Var3, h1Var22, g1Var14, u2Var, h1Var17, h1Var5, h1Var3, g1Var, g1Var13, h1Var7, null);
                    h1Var8 = h1Var22;
                    g1Var5 = g1Var14;
                    h1Var9 = h1Var17;
                    i0Var2.t0(objU3);
                } else {
                    h1Var7 = h1Var6;
                    g1Var5 = g1Var2;
                    h1Var8 = h1Var4;
                    h1Var9 = h1Var17;
                }
                androidx.compose.runtime.j.i(numValueOf, bool3, (Function2) objU3, i0Var2);
                Boolean bool4 = (Boolean) h1Var.getValue();
                bool4.getClass();
                h1Var10 = h1Var;
                zG4 = i0Var2.g(h1Var10) | i0Var2.g(h1Var9);
                objU4 = i0Var2.U();
                if (zG4 || objU4 == obj2) {
                    objU4 = new DiscoveryCardRendererKt$DiscoveryCardCarousel$9$1(h1Var10, h1Var9, null);
                    i0Var2.t0(objU4);
                }
                androidx.compose.runtime.j.g(i0Var2, bool4, (Function2) objU4);
                String str2 = kVar.f70424c;
                Boolean boolValueOf = Boolean.valueOf(kVar.o);
                Boolean bool5 = (Boolean) h1Var14.getValue();
                bool5.getClass();
                Boolean bool6 = (Boolean) h1Var15.getValue();
                bool6.getClass();
                Boolean bool7 = (Boolean) y2Var4.getValue();
                bool7.getClass();
                Boolean bool8 = (Boolean) h1Var10.getValue();
                bool8.getClass();
                Object[] objArr2 = {str2, boolValueOf, bool5, bool6, bool7, bool8};
                if (i19 != 4) {
                    z2 = z;
                }
                zG5 = z2 | i0Var2.g(h1Var15) | i0Var2.g(y2Var4) | i0Var2.g(h1Var10) | i0Var2.i(list) | i0Var2.g(h1Var9) | i0Var2.g(d0Var);
                objU5 = i0Var2.U();
                if (!zG5 || objU5 == obj2) {
                    Object discoveryCardRendererKt$DiscoveryCardCarousel$10$1 = new DiscoveryCardRendererKt$DiscoveryCardCarousel$10$1(kVar, list, d0Var, h1Var14, h1Var15, y2Var4, h1Var10, h1Var9, null);
                    h1Var11 = h1Var14;
                    i0Var2.t0(discoveryCardRendererKt$DiscoveryCardCarousel$10$1);
                    objU5 = discoveryCardRendererKt$DiscoveryCardCarousel$10$1;
                } else {
                    h1Var11 = h1Var14;
                }
                androidx.compose.runtime.j.j(objArr2, (Function2) objU5, i0Var2);
                com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-308328721, new in.swiggy.android.composer.feature.settings.ui.c(h1Var11, kVar, list, d0Var, g1Var5, g1Var, zBooleanValue, rVar, y2Var2, h1Var7, h1Var8, h1Var12, h1Var16), i0Var2), i0Var2, 54);
                qVar2 = androidx.compose.ui.n.b;
                i0Var = i0Var2;
            }
            objU29 = new DiscoveryCardRendererKt$DiscoveryCardCarousel$5$1(g1Var10, null);
            i0Var2.t0(objU29);
            str = obj9;
            androidx.compose.runtime.j.g(i0Var2, str, (Function2) objU29);
            Object[] objArr3 = {str, bool, Integer.valueOf(((s2) g1Var13).i()), Integer.valueOf(((s2) g1Var3).i())};
            g1Var4 = g1Var3;
            zG = i0Var2.g(str) | i0Var2.i(rVar2) | i0Var2.g(g1Var13) | i0Var2.g(g1Var3) | i0Var2.g(h1Var18) | i0Var2.g(g1Var11) | i0Var2.g(g1Var2) | i0Var2.g(g1Var12) | i0Var2.g(g1Var) | i0Var2.g(h1Var19) | i0Var2.g(h1Var3) | i0Var2.g(h1Var2) | i0Var2.h(zBooleanValue);
            objU = i0Var2.U();
            if (zG) {
                com.google.android.exoplayer2.r rVar4 = rVar2;
                h1 h1Var23 = h1Var2;
                objU = new DiscoveryCardRendererKt$DiscoveryCardCarousel$6$1(str, rVar4, zBooleanValue, h1Var12, g1Var13, g1Var4, h1Var18, g1Var2, g1Var11, g1Var, g1Var12, h1Var19, h1Var3, h1Var23, null);
                rVar = rVar4;
                h1Var5 = h1Var19;
                h1Var6 = h1Var23;
                i0Var2.t0(objU);
            } else {
                com.google.android.exoplayer2.r rVar5 = rVar2;
                h1 h1Var24 = h1Var2;
                objU = new DiscoveryCardRendererKt$DiscoveryCardCarousel$6$1(str, rVar5, zBooleanValue, h1Var12, g1Var13, g1Var4, h1Var18, g1Var2, g1Var11, g1Var, g1Var12, h1Var19, h1Var3, h1Var24, null);
                rVar = rVar5;
                h1Var5 = h1Var19;
                h1Var6 = h1Var24;
                i0Var2.t0(objU);
            }
            androidx.compose.runtime.j.j(objArr3, (Function2) objU, i0Var2);
            Boolean bool9 = (Boolean) y2Var.getValue();
            bool9.getClass();
            y2Var2 = y2Var;
            zI = i0Var2.i(rVar) | i0Var2.g(y2Var2);
            objU2 = i0Var2.U();
            if (zI) {
                objU2 = new DiscoveryCardRendererKt$DiscoveryCardCarousel$7$1(rVar, y2Var2, null);
                i0Var2.t0(objU2);
            } else {
                objU2 = new DiscoveryCardRendererKt$DiscoveryCardCarousel$7$1(rVar, y2Var2, null);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var2, bool9, (Function2) objU2);
            zG2 = i0Var2.g(d0Var);
            Object objU31 = i0Var2.U();
            if (zG2) {
                list = r23;
                objH = androidx.compose.runtime.t.h(new in.swiggy.android.widget.cart.crouton.compose.p(3, d0Var, list));
                i0Var2.t0(objH);
            } else {
                list = r23;
                objH = androidx.compose.runtime.t.h(new in.swiggy.android.widget.cart.crouton.compose.p(3, d0Var, list));
                i0Var2.t0(objH);
            }
            y2Var3 = (y2) objH;
            Integer numValueOf2 = Integer.valueOf(((Number) y2Var3.getValue()).intValue());
            Boolean bool10 = (Boolean) y2Var4.getValue();
            bool10.getClass();
            zG3 = i0Var2.g(y2Var4) | i0Var2.i(list) | i0Var2.g(y2Var3) | i0Var2.g(g1Var2) | i0Var2.g(u2Var) | i0Var2.g(h1Var5) | i0Var2.g(h1Var17) | i0Var2.g(h1Var3) | i0Var2.g(g1Var) | i0Var2.g(g1Var13) | i0Var2.g(h1Var6);
            objU3 = i0Var2.U();
            if (zG3) {
                h1Var7 = h1Var6;
                g1 g1Var15 = g1Var2;
                h1 h1Var25 = h1Var4;
                objU3 = new DiscoveryCardRendererKt$DiscoveryCardCarousel$8$1(list, y2Var4, y2Var3, h1Var25, g1Var15, u2Var, h1Var17, h1Var5, h1Var3, g1Var, g1Var13, h1Var7, null);
                h1Var8 = h1Var25;
                g1Var5 = g1Var15;
                h1Var9 = h1Var17;
                i0Var2.t0(objU3);
            } else {
                h1Var7 = h1Var6;
                g1 g1Var16 = g1Var2;
                h1 h1Var26 = h1Var4;
                objU3 = new DiscoveryCardRendererKt$DiscoveryCardCarousel$8$1(list, y2Var4, y2Var3, h1Var26, g1Var16, u2Var, h1Var17, h1Var5, h1Var3, g1Var, g1Var13, h1Var7, null);
                h1Var8 = h1Var26;
                g1Var5 = g1Var16;
                h1Var9 = h1Var17;
                i0Var2.t0(objU3);
            }
            androidx.compose.runtime.j.i(numValueOf2, bool10, (Function2) objU3, i0Var2);
            Boolean bool11 = (Boolean) h1Var.getValue();
            bool11.getClass();
            h1Var10 = h1Var;
            zG4 = i0Var2.g(h1Var10) | i0Var2.g(h1Var9);
            objU4 = i0Var2.U();
            if (zG4) {
                objU4 = new DiscoveryCardRendererKt$DiscoveryCardCarousel$9$1(h1Var10, h1Var9, null);
                i0Var2.t0(objU4);
            } else {
                objU4 = new DiscoveryCardRendererKt$DiscoveryCardCarousel$9$1(h1Var10, h1Var9, null);
                i0Var2.t0(objU4);
            }
            androidx.compose.runtime.j.g(i0Var2, bool11, (Function2) objU4);
            String str3 = kVar.f70424c;
            Boolean boolValueOf2 = Boolean.valueOf(kVar.o);
            Boolean bool12 = (Boolean) h1Var14.getValue();
            bool12.getClass();
            Boolean bool13 = (Boolean) h1Var15.getValue();
            bool13.getClass();
            Boolean bool14 = (Boolean) y2Var4.getValue();
            bool14.getClass();
            Boolean bool15 = (Boolean) h1Var10.getValue();
            bool15.getClass();
            Object[] objArr4 = {str3, boolValueOf2, bool12, bool13, bool14, bool15};
            if (i19 != 4) {
                z2 = z;
            }
            zG5 = z2 | i0Var2.g(h1Var15) | i0Var2.g(y2Var4) | i0Var2.g(h1Var10) | i0Var2.i(list) | i0Var2.g(h1Var9) | i0Var2.g(d0Var);
            objU5 = i0Var2.U();
            if (zG5) {
                Object discoveryCardRendererKt$DiscoveryCardCarousel$10$2 = new DiscoveryCardRendererKt$DiscoveryCardCarousel$10$1(kVar, list, d0Var, h1Var14, h1Var15, y2Var4, h1Var10, h1Var9, null);
                h1Var11 = h1Var14;
                i0Var2.t0(discoveryCardRendererKt$DiscoveryCardCarousel$10$2);
                objU5 = discoveryCardRendererKt$DiscoveryCardCarousel$10$2;
            } else {
                Object discoveryCardRendererKt$DiscoveryCardCarousel$10$3 = new DiscoveryCardRendererKt$DiscoveryCardCarousel$10$1(kVar, list, d0Var, h1Var14, h1Var15, y2Var4, h1Var10, h1Var9, null);
                h1Var11 = h1Var14;
                i0Var2.t0(discoveryCardRendererKt$DiscoveryCardCarousel$10$3);
                objU5 = discoveryCardRendererKt$DiscoveryCardCarousel$10$3;
            }
            androidx.compose.runtime.j.j(objArr4, (Function2) objU5, i0Var2);
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-308328721, new in.swiggy.android.composer.feature.settings.ui.c(h1Var11, kVar, list, d0Var, g1Var5, g1Var, zBooleanValue, rVar, y2Var2, h1Var7, h1Var8, h1Var12, h1Var16), i0Var2), i0Var2, 54);
            qVar2 = androidx.compose.ui.n.b;
            i0Var = i0Var2;
        } else {
            androidx.compose.runtime.i0 i0Var5 = i0Var3;
            i0Var5.c0();
            qVar2 = qVar;
            i0Var = i0Var5;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new je(kVar, function1, qVar2, i2, 18);
        }
    }

    public static final void d(final in.swiggy.android.widget.discovery.card.compose.kit.n nVar, androidx.compose.runtime.m mVar, final int i2) {
        final int i3;
        y1 y1VarW;
        Function2 function2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-339478844);
        int i4 = (i0Var.g(nVar) ? 4 : 2) | i2;
        final int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            long j2 = nVar.f70449a;
            boolean zF = i0Var.f(j2);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zF || objU == w0Var) {
                objU = androidx.compose.runtime.t.n(System.currentTimeMillis() / 1000);
                i0Var.t0(objU);
            }
            u2 u2Var = (u2) objU;
            Long lValueOf = Long.valueOf(j2);
            boolean zG = ((i4 & 14) == 4) | i0Var.g(u2Var);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new DiscoveryCardRendererKt$DiscoveryCountdown$1$1(nVar, u2Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, lValueOf, (Function2) objU2);
            long jI = j2 - u2Var.i();
            if (jI < 0) {
                jI = 0;
            }
            if (jI <= 0) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(nVar, i2, i5) { // from class: in.swiggy.android.widget.discovery.card.compose.g

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f70365a;
                        public final /* synthetic */ in.swiggy.android.widget.discovery.card.compose.kit.n b;

                        {
                            this.f70365a = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = this.f70365a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    k.d(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    k.d(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                long j3 = jI / 86400;
                long j4 = (jI % 86400) / 3600;
                long j5 = (jI % 3600) / 60;
                long j6 = jI % 60;
                q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.ui.n.b, 4.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                a(j3, nVar.f70450c, i0Var, 0);
                a(j4, nVar.f70451d, i0Var, 0);
                a(j5, nVar.f70452e, i0Var, 0);
                a(j6, nVar.f70453f, i0Var, 0);
                i3 = 1;
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i3 = 1;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(nVar, i2, i3) { // from class: in.swiggy.android.widget.discovery.card.compose.g

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f70365a;
                public final /* synthetic */ in.swiggy.android.widget.discovery.card.compose.kit.n b;

                {
                    this.f70365a = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f70365a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            k.d(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            k.d(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void e(in.swiggy.android.widget.discovery.card.compose.kit.o oVar, Function0 function0, q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z = oVar.f70457e;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(780176675);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.facebook.appevents.internal.e.e(z ? ThemeColorMode.Dark : ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-71538482, new androidx.compose.foundation.text.contextmenu.provider.d(qVar, z ? a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7014j), new androidx.compose.ui.graphics.a0(f70405f)) : a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7014j), new androidx.compose.ui.graphics.a0(f70406g)), oVar, function0, 29), i0Var), i0Var, 48);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(oVar, function0, qVar, i2, 17);
        }
    }

    public static final void f(in.swiggy.android.widget.discovery.card.compose.kit.q qVar, q qVar2, androidx.compose.runtime.m mVar, int i2) {
        q qVarI;
        boolean z;
        androidx.compose.ui.n nVar;
        boolean z2;
        String str = qVar.b;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1460920975);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.g(qVar2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            in.swiggy.android.widget.discovery.card.compose.kit.p pVar = qVar.f70462d;
            String str2 = qVar.f70460a;
            boolean z3 = qVar.f70461c;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (pVar == null || (qVarI = i(nVar2, pVar)) == null) {
                qVarI = nVar2;
            }
            q qVarThen = qVar2.then(qVarI);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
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
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
            q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, 7);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            in.swiggy.android.widget.discovery.card.compose.kit.n nVar3 = qVar.f70463e;
            if (nVar3 == null) {
                i0Var.j0(538864272);
                z = false;
            } else {
                z = false;
                i0Var.j0(538864273);
                d(nVar3, i0Var, 0);
            }
            i0Var.s(z);
            if (z3 || StringsKt.T(str2)) {
                nVar = nVar2;
                z2 = z3;
                i0Var.j0(505004399);
            } else {
                x0.D(i0Var, 538980399, nVar2, 20.0f, i0Var);
                String upperCase = str2.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                z2 = z3;
                nVar = nVar2;
                x.g(upperCase, TextStyleV2.HEADER_H2_BIGGER, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.m(10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2), 2, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 28080, 0, 8128);
                i0Var = i0Var;
            }
            i0Var.s(z);
            if (z2 || StringsKt.T(str)) {
                i0Var.j0(505004399);
            } else {
                x0.D(i0Var, 539593486, nVar, 4.0f, i0Var);
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                x.g(str, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.m(10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 1, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var2, 28080, 0, 8128);
                i0Var = i0Var2;
            }
            i0Var.s(z);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(qVar, qVar2, i2, 16);
        }
    }

    public static final void g(t tVar, Function0 function0, Function0 function1, q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1193485221);
        int i3 = i2 | (i0Var2.g(tVar) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | (i0Var2.g(qVar) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            y2 y2Var = (y2) i0Var2.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var2.t0(objU);
            }
            h1 h1Var = (h1) objU;
            h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var2);
            Boolean bool = (Boolean) h1Var.getValue();
            bool.booleanValue();
            Boolean bool2 = (Boolean) y2Var.getValue();
            bool2.booleanValue();
            boolean zG = i0Var2.g(h1Var) | i0Var2.g(y2Var) | i0Var2.g(h1VarW);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                objU2 = new DiscoveryCardRendererKt$DiscoveryViewMoreCard$1$1(h1Var, y2Var, h1VarW, null);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.i(bool, bool2, (Function2) objU2, i0Var2);
            in.swiggy.android.widget.discovery.card.compose.kit.m mVar2 = tVar.f70493l;
            androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(mVar2.f70446a, mVar2.b, mVar2.f70448d, mVar2.f70447c);
            String str = tVar.b;
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.imagecard_placeholder_light, i0Var2, 0);
            androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.imagecard_placeholder_light, i0Var2, 0);
            q qVarA = androidx.compose.ui.draw.n.a(qVar, fVarC);
            boolean z2 = i4 == 4;
            Object objU3 = i0Var2.U();
            if (z2 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.swiggylynx.webchromeclient.a(tVar, 25);
                i0Var2.t0(objU3);
            }
            q qVarB = androidx.compose.ui.semantics.r.b(qVarA, false, (Function1) objU3);
            boolean zG2 = i0Var2.g(h1Var);
            Object objU4 = i0Var2.U();
            if (zG2 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(14, h1Var);
                i0Var2.t0(objU4);
            }
            i0Var = i0Var2;
            coil.compose.l.b(str, null, in.swiggy.android.widget.compose.kit.e.c(androidx.compose.ui.layout.i0.h(qVarB, 100L, 1.0f, (Function1) objU4, 4), function0), cVarA0, cVarA1, null, null, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 36912, 6, 15328);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(tVar, function0, function1, qVar, i2, 28);
        }
    }

    public static final void h(in.swiggy.android.widget.discovery.card.compose.kit.p pVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(89299686);
        int i3 = (i0Var.g(pVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            r.a(i(qVar, pVar), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(pVar, qVar, i2, 17);
        }
    }

    public static final q i(q qVar, in.swiggy.android.widget.discovery.card.compose.kit.p pVar) {
        Object failure;
        List<String> list = pVar.f70458a;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            try {
                kotlin.k kVar = Result.b;
                failure = new androidx.compose.ui.graphics.a0(i0.b(Color.parseColor(str)));
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            androidx.compose.ui.graphics.a0 a0Var = (androidx.compose.ui.graphics.a0) failure;
            if (a0Var != null) {
                arrayList.add(a0Var);
            }
        }
        if (arrayList.size() == 1) {
            arrayList = CollectionsKt.k0(CollectionsKt.U(arrayList), arrayList);
        }
        return arrayList.size() < 2 ? qVar : androidx.compose.ui.draw.h.b(qVar, new in.swiggy.android.widget.animated.carousel.compose.factory.a(5, pVar, arrayList));
    }
}
