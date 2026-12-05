package in.swiggy.android.composer.feature.appBlocking.ui;

import android.content.res.Resources;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.material.c0;
import androidx.compose.material.d0;
import androidx.compose.material.j0;
import androidx.compose.material.l0;
import androidx.compose.material.t;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.text.b1;
import com.facebook.appevents.codeless.i;
import com.facebook.appevents.internal.e;
import com.google.android.gms.dynamite.f;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.composer.feature.appBlocking.data.ClonedAppScreenState;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.SubHeaderInfo;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.Title;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37803a = 2;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f37806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f37807f;

    public /* synthetic */ a(Resources resources, in.swiggy.android.composer.feature.shoppingList.data.b bVar, Function0 function0, Function0 function1, Function0 function2) {
        this.f37805d = resources;
        this.f37804c = bVar;
        this.b = function0;
        this.f37806e = function1;
        this.f37807f = function2;
    }

    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        ?? r9;
        boolean z;
        List bulletInfo;
        SubHeaderInfo subHeaderInfo;
        SubHeaderInfo subHeaderInfo2;
        Title title;
        HalfCardSectionInfo halfCardSectionInfo;
        w0 w0Var;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2 = this.f37803a;
        androidx.compose.foundation.layout.d dVar = k.f3587c;
        w0 w0Var2 = l.f6605a;
        Object obj5 = this.f37807f;
        Object obj6 = this.f37804c;
        Object obj7 = this.f37806e;
        Object obj8 = this.b;
        Object obj9 = this.f37805d;
        switch (i2) {
            case 0:
                y2 y2Var = (y2) obj9;
                Function0 function0 = (Function0) obj8;
                Function1 function1 = (Function1) obj6;
                Function1 function2 = (Function1) obj5;
                Function0 function3 = (Function0) obj7;
                ((Boolean) obj2).getClass();
                m mVar = (m) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((v) obj).getClass();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 129) != 128)) {
                    ClonedAppScreenState clonedAppScreenState = (ClonedAppScreenState) y2Var.getValue();
                    int i3 = clonedAppScreenState == null ? -1 : b.f37808a[clonedAppScreenState.ordinal()];
                    if (i3 == -1 || i3 == 1) {
                        i0Var.j0(-783443552);
                        boolean zG = i0Var.g(function1);
                        Object objU = i0Var.U();
                        if (zG || objU == w0Var2) {
                            objU = new in.swiggy.address.formV2.ui.common.d(15, function1);
                            i0Var.t0(objU);
                        }
                        in.swiggy.android.widgetlist.menufooter.di.a.b(function0, (Function0) objU, i0Var, 0);
                        i0Var.s(false);
                    } else if (i3 == 2) {
                        i0Var.j0(-783433447);
                        g.g(function2, i0Var, 0, 0);
                        i0Var.s(false);
                    } else {
                        if (i3 != 3 && i3 != 4 && i3 != 5) {
                            throw w.y(-783445662, i0Var, false);
                        }
                        i0Var.j0(-783425398);
                        ClonedAppScreenState clonedAppScreenState2 = (ClonedAppScreenState) y2Var.getValue();
                        if (clonedAppScreenState2 == null) {
                            clonedAppScreenState2 = ClonedAppScreenState.SCREEN_RESPONSE_FAILED;
                        }
                        c.b(clonedAppScreenState2, function3, i0Var, 0);
                        i0Var.s(false);
                    }
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.composer.feature.remindNudge.data.a aVar = (in.swiggy.android.composer.feature.remindNudge.data.a) obj9;
                ThemeColorMode themeColorMode = (ThemeColorMode) obj7;
                String str = (String) obj5;
                Function0 function4 = (Function0) obj8;
                Function1 function5 = (Function1) obj6;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                m mVar2 = (m) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((v) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((i0) mVar2).h(zBooleanValue) ? 32 : 16;
                }
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    n nVar = n.b;
                    q qVarW = n2.w(n2.e(nVar, 1.0f), null, 3);
                    f.p0(i0Var2).getClass();
                    q qVarK = k.k(qVarW, 16.0f);
                    Object objU2 = i0Var2.U();
                    if (objU2 == w0Var2) {
                        r9 = 0;
                        objU2 = new in.swiggy.android.composer.feature.remindNudge.c(0);
                        i0Var2.t0(objU2);
                    } else {
                        r9 = 0;
                    }
                    q qVarB = r.b(qVarK, r9, (Function1) objU2);
                    a0 a0VarA = z.a(dVar, androidx.compose.ui.b.f6890m, i0Var2, r9);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = j.d(i0Var2, qVarB);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function6 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function6);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function7 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, a0VarA, function7);
                    Function2 function8 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM, function8);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function9 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf, function9);
                    Function1 function10 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function10);
                    Function2 function11 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD, function11);
                    f.p0(i0Var2).getClass();
                    q qVarW2 = n2.w(n2.e(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7), 1.0f), null, 3);
                    i2 i2VarA = g2.a(k.f3591g, androidx.compose.ui.b.f6887j, i0Var2, 54);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    q qVarD2 = j.d(i0Var2, qVarW2);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function6);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA, function7);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, function8);
                    androidx.activity.a.u(iHashCode2, i0Var2, function9, i0Var2, function10);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, function11);
                    coil.compose.j jVarH = coil.compose.b.h(str, i0Var2, 0);
                    f.p0(i0Var2).getClass();
                    p.a(jVarH, null, n2.s(n2.g(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 60.0f), 60.0f), null, o.f7680c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 24624, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    if (zBooleanValue) {
                        z = false;
                        i0Var2.j0(-1274536291);
                    } else {
                        i0Var2.j0(-1268523407);
                        q qVarO = n2.o(nVar, 25.0f);
                        androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
                        l0 l0VarB = t.b(6, i0Var2, 30);
                        c2 c2VarA = k.a();
                        long j2 = androidx.compose.ui.graphics.a0.f7009e;
                        long jS1 = f.b0(i0Var2).s1();
                        z2 z2Var = d0.f5512a;
                        long jC = ((c0) i0Var2.k(z2Var)).c();
                        long j3 = ((androidx.compose.ui.graphics.a0) i0Var2.k(androidx.compose.material.i0.f5646a)).f7017a;
                        if (((c0) i0Var2.k(z2Var)).h()) {
                            androidx.compose.ui.graphics.i0.l(j3);
                        } else {
                            androidx.compose.ui.graphics.i0.l(j3);
                        }
                        j0 j0Var = new j0(jS1, j2, jS1, androidx.compose.ui.graphics.a0.c(0.38f, jC, 14));
                        boolean zI = i0Var2.i(aVar) | i0Var2.g(function4);
                        Object objU3 = i0Var2.U();
                        if (zI || objU3 == w0Var2) {
                            objU3 = new in.swiggy.android.composer.feature.remindNudge.b(aVar, function4, 1);
                            i0Var2.t0(objU3);
                        }
                        androidx.compose.material.l.a((Function0) objU3, qVarO, false, l0VarB, fVar, j0Var, c2VarA, in.swiggy.android.composer.feature.remindNudge.a.f38820a, i0Var2, 905969712, 76);
                        z = false;
                    }
                    i0Var2.s(z);
                    i0Var2.s(true);
                    String message = (aVar == null || (halfCardSectionInfo = aVar.f38828a) == null) ? null : halfCardSectionInfo.getMessage();
                    i.a(message == null ? "" : message, null, b1.b(f.q0(i0Var2).f44735d, f.b0(i0Var2).j(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), 0, new androidx.compose.ui.text.style.j(1), 0, false, i0Var2, 0, 234);
                    androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
                    q qVarJ = h.j(i0Var2, n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 1);
                    i2 i2VarA2 = g2.a(k.f3586a, fVar2, i0Var2, 54);
                    int iHashCode3 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                    q qVarD3 = j.d(i0Var2, qVarJ);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function6);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA2, function7);
                    androidx.compose.runtime.j.r(i0Var2, kVarM3, function8);
                    androidx.activity.a.u(iHashCode3, i0Var2, function9, i0Var2, function10);
                    androidx.compose.runtime.j.r(i0Var2, qVarD3, function11);
                    String strA = (aVar == null || (subHeaderInfo2 = aVar.b) == null || (title = subHeaderInfo2.getTitle()) == null) ? null : title.getText();
                    i.a(strA == null ? "" : strA, null, b1.b(f.q0(i0Var2).u, f.b0(i0Var2).o0(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), 0, new androidx.compose.ui.text.style.j(1), 0, false, i0Var2, 0, 234);
                    androidx.compose.foundation.layout.r.a(p.c(k.o(n2.g(n2.s(nVar, 118.0f), 1.0f), 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(1095854327308L)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(1095216793100L))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var2, 6);
                    i0Var2.s(true);
                    if (aVar == null || (subHeaderInfo = aVar.b) == null || (bulletInfo = subHeaderInfo.getBulletInfo()) == null) {
                        bulletInfo = EmptyList.f87280a;
                    }
                    in.swiggy.android.swiggylynx.utils.f.a(bulletInfo, i0Var2, 0);
                    e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1251016470, new in.swiggy.android.compose.search.result.filters.j0(20, aVar, function5), i0Var2), i0Var2, 48);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                Resources resources = (Resources) obj9;
                in.swiggy.android.composer.feature.shoppingList.data.b bVar = (in.swiggy.android.composer.feature.shoppingList.data.b) obj6;
                Function0 function12 = (Function0) obj8;
                Function0 function13 = (Function0) obj7;
                Function0 function14 = (Function0) obj5;
                ((Boolean) obj2).getClass();
                m mVar3 = (m) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((v) obj).getClass();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 129) != 128)) {
                    n nVar2 = n.b;
                    q qVarW3 = n2.w(n2.e(nVar2, 1.0f), null, 3);
                    f.p0(i0Var3).getClass();
                    q qVarK2 = k.k(qVarW3, 16.0f);
                    Object objU4 = i0Var3.U();
                    if (objU4 == w0Var2) {
                        objU4 = new in.swiggy.android.composer.feature.remindNudge.c(1);
                        i0Var3.t0(objU4);
                    }
                    q qVarB2 = r.b(qVarK2, false, (Function1) objU4);
                    a0 a0VarA2 = z.a(dVar, androidx.compose.ui.b.f6890m, i0Var3, 0);
                    int iHashCode4 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                    q qVarD4 = j.d(i0Var3, qVarB2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function15 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function15);
                    } else {
                        i0Var3.w0();
                    }
                    Function2 function16 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var3, a0VarA2, function16);
                    Function2 function17 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var3, kVarM4, function17);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    Function2 function18 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var3, numValueOf2, function18);
                    Function1 function19 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var3, function19);
                    Function2 function20 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var3, qVarD4, function20);
                    String string = resources.getString(in.swiggy.android.composer.d.shopping_list_half_card_title);
                    string.getClass();
                    i.a(string, null, b1.b(f.q0(i0Var3).f44735d, f.b0(i0Var3).B(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), 0, new androidx.compose.ui.text.style.j(1), 0, false, i0Var3, 0, 234);
                    String string2 = resources.getString(in.swiggy.android.composer.d.shopping_list_half_card_sub_title);
                    string2.getClass();
                    i.a(string2, null, b1.b(f.q0(i0Var3).p, f.b0(i0Var3).f(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), 0, new androidx.compose.ui.text.style.j(1), 0, false, i0Var3, 0, 234);
                    androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
                    androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false));
                    q qVarJ2 = h.j(i0Var3, n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 1);
                    i2 i2VarA3 = g2.a(hVar, fVar3, i0Var3, 54);
                    int iHashCode5 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var3.m();
                    q qVarD5 = j.d(i0Var3, qVarJ2);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function15);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, i2VarA3, function16);
                    androidx.compose.runtime.j.r(i0Var3, kVarM5, function17);
                    androidx.activity.a.u(iHashCode5, i0Var3, function18, i0Var3, function19);
                    androidx.compose.runtime.j.r(i0Var3, qVarD5, function20);
                    if (bVar.getScanEnabled()) {
                        i0Var3.j0(-632622080);
                        q qVarA = j2.a(nVar2, 1.0f);
                        Icon icon = Icon.SCAN_CAMERA_24DP;
                        String string3 = resources.getString(in.swiggy.android.composer.d.shopping_list_option_snap);
                        string3.getClass();
                        long jC2 = androidx.compose.ui.graphics.i0.c(4293770918L);
                        boolean zG2 = i0Var3.g(function12);
                        Object objU5 = i0Var3.U();
                        if (zG2) {
                            w0Var = w0Var2;
                        } else {
                            w0Var = w0Var2;
                            if (objU5 == w0Var) {
                            }
                            in.swiggy.android.composer.feature.shoppingList.ui.a.c(qVarA, "shopping_list_cta_snap", icon, string3, jC2, (Function0) objU5, i0Var3, 25008);
                            z2 = false;
                        }
                        objU5 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(24, function12);
                        i0Var3.t0(objU5);
                        in.swiggy.android.composer.feature.shoppingList.ui.a.c(qVarA, "shopping_list_cta_snap", icon, string3, jC2, (Function0) objU5, i0Var3, 25008);
                        z2 = false;
                    } else {
                        w0Var = w0Var2;
                        z2 = false;
                        i0Var3.j0(-636800942);
                    }
                    i0Var3.s(z2);
                    if (bVar.getVoiceEnabled()) {
                        i0Var3.j0(-632085873);
                        q qVarA2 = j2.a(nVar2, 1.0f);
                        Icon icon2 = Icon.GENERIC_MIC_OUTLINED_24DP;
                        String string4 = resources.getString(in.swiggy.android.composer.d.shopping_list_option_mic);
                        string4.getClass();
                        long jC3 = androidx.compose.ui.graphics.i0.c(4291618557L);
                        boolean zG3 = i0Var3.g(function13);
                        Object objU6 = i0Var3.U();
                        if (zG3 || objU6 == w0Var) {
                            objU6 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(25, function13);
                            i0Var3.t0(objU6);
                        }
                        in.swiggy.android.composer.feature.shoppingList.ui.a.c(qVarA2, "shopping_list_cta_mic", icon2, string4, jC3, (Function0) objU6, i0Var3, 25008);
                        z3 = false;
                    } else {
                        z3 = false;
                        i0Var3.j0(-636800942);
                    }
                    i0Var3.s(z3);
                    if (bVar.getWritingEnabled()) {
                        i0Var3.j0(-631531376);
                        q qVarA3 = j2.a(nVar2, 1.0f);
                        Icon icon3 = Icon.OUTLINED_EDIT_24_DP;
                        String string5 = resources.getString(in.swiggy.android.composer.d.shopping_list_option_write);
                        string5.getClass();
                        long jC4 = androidx.compose.ui.graphics.i0.c(4292079014L);
                        boolean zG4 = i0Var3.g(function14);
                        Object objU7 = i0Var3.U();
                        if (zG4 || objU7 == w0Var) {
                            objU7 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(26, function14);
                            i0Var3.t0(objU7);
                        }
                        in.swiggy.android.composer.feature.shoppingList.ui.a.c(qVarA3, "shopping_list_cta_write", icon3, string5, jC4, (Function0) objU7, i0Var3, 25008);
                        z4 = false;
                    } else {
                        z4 = false;
                        i0Var3.j0(-636800942);
                    }
                    i0Var3.s(z4);
                    i0Var3.s(true);
                    i0Var3.s(true);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            default:
                q qVar = (q) obj9;
                in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.l) obj8;
                in.swiggy.android.dls.imageloading.a aVar2 = (in.swiggy.android.dls.imageloading.a) obj7;
                Function1 function21 = (Function1) obj6;
                Function1 function22 = (Function1) obj5;
                q qVar2 = (q) obj2;
                m mVar4 = (m) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((v) obj).getClass();
                qVar2.getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= ((i0) mVar4).g(qVar2) ? 32 : 16;
                }
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    q qVarThen = qVar2.then(qVar);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode6 = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var4.m();
                    q qVarD6 = j.d(i0Var4, qVarThen);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function23 = androidx.compose.ui.node.f.b;
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function23);
                    } else {
                        i0Var4.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var4, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var4, kVarM6, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode6), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var4, qVarD6, androidx.compose.ui.node.f.f7794d);
                    in.swiggy.android.widget.menu.filter.badge.compose.p.f(lVar, aVar2, function21, function22, i0Var4, 0);
                    i0Var4.s(true);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a(y2 y2Var, Function0 function0, Function1 function1, Function1 function2, Function0 function3) {
        this.f37805d = y2Var;
        this.b = function0;
        this.f37804c = function1;
        this.f37807f = function2;
        this.f37806e = function3;
    }

    public /* synthetic */ a(q qVar, in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar, in.swiggy.android.dls.imageloading.a aVar, Function1 function1, Function1 function2) {
        this.f37805d = qVar;
        this.b = lVar;
        this.f37806e = aVar;
        this.f37804c = function1;
        this.f37807f = function2;
    }

    public /* synthetic */ a(in.swiggy.android.composer.feature.remindNudge.data.a aVar, ThemeColorMode themeColorMode, String str, Function0 function0, Function1 function1) {
        this.f37805d = aVar;
        this.f37806e = themeColorMode;
        this.f37807f = str;
        this.b = function0;
        this.f37804c = function1;
    }
}
