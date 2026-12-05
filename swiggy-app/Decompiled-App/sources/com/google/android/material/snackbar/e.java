package com.google.android.material.snackbar;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.lazy.b0;
import androidx.core.view.k2;
import androidx.core.view.x;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.work.impl.model.p;
import com.google.android.play.core.integrity.t;
import com.google.common.collect.ImmutableSet;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.n0;
import com.swiggy.android.dw.schema.model.v2.t0;
import com.swiggy.android.dw.schema.model.v2.w0;
import com.swiggy.android.dw.schema.properties.l5;
import com.swiggy.android.dw.schema.properties.o5;
import com.swiggy.android.dw.schema.properties.q2;
import com.swiggy.android.dw.schema.properties.r5;
import com.swiggy.android.dw.schema.properties.s5;
import com.swiggy.android.dw.schema.properties.t2;
import com.swiggy.android.dw.schema.properties.x2;
import com.wibmo.threeds2.sdk.pojo.CReq;
import com.wibmo.threeds2.sdk.pojo.CRes;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import in.swiggy.android.accounts.servicelines.r;
import in.swiggy.android.accounts.servicelines.s;
import in.swiggy.android.accounts.viewmodel.f0;
import in.swiggy.android.commonapp.databinding.y2;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.ce;
import in.swiggy.android.databinding.n1;
import in.swiggy.android.discovery.reorder.u;
import in.swiggy.android.imshoppinglist.databinding.q;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.mxn_common.helpers.ThirdPartyAdsTrackerEventType;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.dls.componentkit.ratingbar.SwiggyRatingBar;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements x, com.google.android.play.integrity.internal.i, com.google.android.play.core.splitinstall.testing.g, com.google.android.play.core.splitinstall.internal.n, rx.b, r, in.swiggy.android.apputils.services.interfaces.b, androidx.databinding.i, in.swiggy.android.menucommons.intefaces.d, in.swiggy.android.view.appbar.b, in.swiggy.android.bottombar.k, in.swiggy.android.dls.imageloading.b, in.swiggy.android.dls.imageloading.f, androidx.core.widget.h, in.swiggy.android.commonsui.analytics.b, in.swiggy.android.filtergroup.d, in.swiggy.dls.im.componentkit.stackedWidget.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22405a;
    public final Object b;

    public /* synthetic */ e(com.amazon.android.apay.commonlibrary.browsinglib.browsing.c cVar) {
        this.f22405a = 4;
        int i2 = 10;
        com.google.android.exoplayer2.text.pgs.c cVar2 = new com.google.android.exoplayer2.text.pgs.c(cVar, i2);
        com.google.android.play.core.splitinstall.internal.n nVarB = com.google.android.play.core.splitinstall.internal.m.b(new com.google.android.play.core.splitinstall.g(cVar2, 0));
        com.google.android.play.core.splitinstall.internal.n nVarB2 = com.google.android.play.core.splitinstall.internal.m.b(new com.google.android.exoplayer2.text.cea.i(cVar, i2));
        com.google.android.play.core.splitinstall.internal.n nVarB3 = com.google.android.play.core.splitinstall.internal.m.b(new com.google.android.play.core.splitinstall.g(cVar2, 1));
        int i3 = 5;
        com.google.android.play.core.splitinstall.internal.n nVarB4 = com.google.android.play.core.splitinstall.internal.m.b(new androidx.appcompat.view.f(nVarB, nVarB2, nVarB3, com.google.android.play.core.splitinstall.internal.m.b(new com.google.android.material.internal.l(cVar2, i3)), 21));
        com.google.android.play.core.splitinstall.internal.n nVarB5 = com.google.android.play.core.splitinstall.internal.m.b(new e(cVar2, 3));
        this.b = com.google.android.play.core.splitinstall.internal.m.b(new com.google.android.gms.dynamic.d(com.google.android.play.core.splitinstall.internal.m.b(new org.jose4j.jwa.e(14, nVarB4, com.google.android.play.core.splitinstall.internal.m.b(new androidx.appcompat.view.f(cVar2, nVarB5, nVarB3, new com.google.android.material.internal.l(nVarB5, 4), 20)), nVarB5)), i3));
    }

    public static boolean c(com.swiggy.android.dw.schema.model.v2.i iVar) {
        Iterator it = iVar.f26045e.iterator();
        while (it.hasNext()) {
            m1 m1Var = ((com.swiggy.android.dw.schema.model.v2.c) it.next()).b;
            if (m1Var instanceof a1) {
                String strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(((a1) m1Var).f25993d);
                if (strM != null && !StringsKt.T(strM)) {
                    return true;
                }
            } else if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.r) {
                if (e((com.swiggy.android.dw.schema.model.v2.r) m1Var)) {
                    return true;
                }
            } else if (m1Var instanceof w0) {
                if (i((w0) m1Var)) {
                    return true;
                }
            } else if (m1Var instanceof t0) {
                if (g((t0) m1Var)) {
                    return true;
                }
            } else if ((m1Var instanceof com.swiggy.android.dw.schema.model.v2.i) && c((com.swiggy.android.dw.schema.model.v2.i) m1Var)) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(com.swiggy.android.dw.schema.model.v2.r rVar) {
        x2 x2Var = rVar.f26094d;
        if (x2Var instanceof q2) {
            return ((q2) x2Var).b.length() > 0;
        }
        return (x2Var instanceof t2) && ((t2) x2Var).b.length() > 0;
    }

    public static boolean g(t0 t0Var) {
        Iterator it = t0Var.f26114e.iterator();
        while (it.hasNext()) {
            m1 m1Var = ((n0) it.next()).b;
            if (m1Var instanceof a1) {
                String strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(((a1) m1Var).f25993d);
                if (strM != null && !StringsKt.T(strM)) {
                    return true;
                }
            } else if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.r) {
                if (e((com.swiggy.android.dw.schema.model.v2.r) m1Var)) {
                    return true;
                }
            } else if (m1Var instanceof w0) {
                if (i((w0) m1Var)) {
                    return true;
                }
            } else if (m1Var instanceof t0) {
                if (g((t0) m1Var)) {
                    return true;
                }
            } else if ((m1Var instanceof com.swiggy.android.dw.schema.model.v2.i) && c((com.swiggy.android.dw.schema.model.v2.i) m1Var)) {
                return true;
            }
        }
        return false;
    }

    public static boolean i(w0 w0Var) {
        s5 s5Var = w0Var.f26122d;
        if (s5Var instanceof l5) {
            return ((l5) s5Var).b.length() > 0;
        }
        if (s5Var instanceof r5) {
            return ((r5) s5Var).b.length() > 0;
        }
        return (s5Var instanceof o5) && ((o5) s5Var).b.length() > 0;
    }

    public static View n(com.swiggy.android.dw.renderer.view.h hVar) {
        View view = new View(hVar.f25691a);
        view.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        view.setVisibility(8);
        return view;
    }

    @Override // in.swiggy.android.commonsui.analytics.b
    public void A(int i2) {
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) com.facebook.appevents.j.K(i2, ((in.swiggy.android.listingkit.f) this.b).f55430d);
        if (aVar == null || !(aVar instanceof in.swiggy.android.commonsui.analytics.a)) {
            return;
        }
        ((in.swiggy.android.commonsui.analytics.a) aVar).X1();
    }

    @Override // in.swiggy.android.commonsui.analytics.b
    public void D0(float f2, int i2) {
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) com.facebook.appevents.j.K(i2, ((in.swiggy.android.listingkit.f) this.b).f55430d);
        if (aVar == null || !(aVar instanceof in.swiggy.android.commonsui.analytics.a)) {
            return;
        }
        ((in.swiggy.android.commonsui.analytics.a) aVar).W2(f2);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        ((AppCompatImageView) this.b).setVisibility(8);
    }

    @Override // in.swiggy.dls.im.componentkit.stackedWidget.b
    public void a(boolean z) {
        if (z) {
            in.swiggy.android.mxn.feature.stackedwidget.tabs.h hVar = (in.swiggy.android.mxn.feature.stackedwidget.tabs.h) this.b;
            hVar.f59251g.invoke(hVar.f59246a.getId());
        }
    }

    @Override // androidx.databinding.i
    public void b() {
        ObservableFloat observableFloat;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        int i2 = this.f22405a;
        Object obj = this.b;
        switch (i2) {
            case 13:
                y2 y2Var = (y2) obj;
                float rating = y2Var.x.getRating();
                w wVar = y2Var.D;
                if (wVar != null && (observableFloat = wVar.G3) != null) {
                    observableFloat.f(rating);
                    break;
                }
                break;
            case 15:
                in.swiggy.android.clusterwidget.databinding.i iVar = (in.swiggy.android.clusterwidget.databinding.i) obj;
                float rating2 = ((SwiggyRatingBar) iVar.z).getRating();
                in.swiggy.android.dash.feedback.viewmodels.b bVar = (in.swiggy.android.dash.feedback.viewmodels.b) iVar.A;
                if (bVar != null && (observableInt = bVar.f40807e) != null) {
                    observableInt.f((int) rating2);
                    break;
                }
                break;
            case 16:
                n1 n1Var = (n1) obj;
                String strS = com.bumptech.glide.d.S(n1Var.w);
                u uVar = n1Var.A;
                if (uVar != null && (observableField = uVar.F) != null) {
                    observableField.f(strS);
                    break;
                }
                break;
            case 18:
                in.swiggy.android.docamerapaybill.databinding.e eVar = (in.swiggy.android.docamerapaybill.databinding.e) obj;
                String strS2 = com.bumptech.glide.d.S(eVar.T);
                in.swiggy.android.docamerapaybill.viewmodels.e eVar2 = eVar.W;
                if (eVar2 != null && (observableField2 = eVar2.Z) != null) {
                    observableField2.f(strS2);
                    break;
                }
                break;
            case 23:
                q qVar = (q) obj;
                String strS3 = com.bumptech.glide.d.S(qVar.w);
                in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g gVar = qVar.C;
                if (gVar != null && (observableField3 = gVar.f53309i) != null) {
                    observableField3.f(strS3);
                    break;
                }
                break;
            default:
                in.swiggy.android.mxn.databinding.f fVar = (in.swiggy.android.mxn.databinding.f) obj;
                boolean zIsChecked = fVar.Q.isChecked();
                in.swiggy.android.mxn.feature.home.video.f fVar2 = fVar.T;
                if (fVar2 != null) {
                    fVar2.H.f(zIsChecked);
                }
                break;
        }
    }

    @Override // in.swiggy.android.bottombar.k
    public void d(int i2, b0 b0Var) {
        CTA cta;
        String link;
        Lazy lazy = in.swiggy.android.bottombar.l.f30816a;
        in.swiggy.android.feature.bottombar.l1bottombar.e eVar = (in.swiggy.android.feature.bottombar.l1bottombar.e) this.b;
        in.swiggy.android.feature.bottombar.l1bottombar.b bVar = eVar.f47795f;
        Object obj = eVar.f47800k.get();
        obj.getClass();
        if (!com.facebook.appevents.j.O(((IFeatureFlags) obj).getValue("disable_cross_pollination_exit_interventions"), false)) {
            String str = bVar.f47787g;
            Integer numValueOf = str != null ? Integer.valueOf(bVar.d(str)) : null;
            if (numValueOf != null && i2 != numValueOf.intValue()) {
                BottomBarInfo bottomBarInfo = (BottomBarInfo) CollectionsKt.W(i2, bVar.f47788h);
                if (bottomBarInfo == null || (cta = bottomBarInfo.getCta()) == null || (link = cta.getLink()) == null) {
                    return;
                }
                LifecycleOwner lifecycleOwnerC = eVar.f47792c.c();
                if (lifecycleOwnerC instanceof in.swiggy.android.bottombar.interfaces.b) {
                    ((in.swiggy.android.bottombar.interfaces.b) lifecycleOwnerC).D0(link, bottomBarInfo.getTitle(), new in.swiggy.android.feature.bottombar.d(1, b0Var));
                    return;
                } else {
                    b0Var.invoke(Boolean.TRUE);
                    return;
                }
            }
        }
        b0Var.invoke(Boolean.TRUE);
    }

    @Override // rx.b
    public void f(rx.j jVar) {
        int i2 = this.f22405a;
        Object obj = this.b;
        switch (i2) {
            case 9:
                try {
                    ((com.wibmo.threeds2.sdk.impl.e) ((com.wibmo.threeds2.sdk.impl.b) obj).f27226e).e();
                    break;
                } catch (Throwable th) {
                    try {
                        LogInstrumentation.e("wibmo.3dssdk.Txn", "Error: " + th, th);
                        jVar.onError(th);
                    } finally {
                        jVar.d();
                    }
                    break;
                }
                return;
            default:
                ChallengeNativeActivity challengeNativeActivity = (ChallengeNativeActivity) obj;
                try {
                    CReq cReqI = com.wibmo.threeds2.sdk.ui.a.w.i();
                    cReqI.setOobContinue(Boolean.TRUE);
                    CRes cRes = challengeNativeActivity.f27239i;
                    if (cRes != null && cRes.getWhitelistingInfoText() != null && !challengeNativeActivity.f27239i.getWhitelistingInfoText().isEmpty()) {
                        if (challengeNativeActivity.A0) {
                            cReqI.setWhitelistingDataEntry(APIConstants.CHALLENGE_SUCCESS_VALUE);
                        } else {
                            cReqI.setWhitelistingDataEntry("N");
                        }
                    }
                    if (!challengeNativeActivity.A1.a()) {
                        jVar.d();
                        return;
                    } else {
                        com.wibmo.threeds2.sdk.ui.a.w.b(cReqI, com.wibmo.threeds2.sdk.ui.a.x);
                        jVar.onNext(new Boolean(true));
                    }
                    break;
                } catch (Throwable th2) {
                    try {
                        LogInstrumentation.e("wibmo.3dssdk.CllNative", "Error: " + th2, th2);
                        jVar.onError(th2);
                    } finally {
                        jVar.d();
                    }
                    break;
                }
                return;
        }
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        l lVar = (l) this.b;
        lVar.f22424j = k2Var.a();
        lVar.f22425k = k2Var.b();
        lVar.f22426l = k2Var.c();
        lVar.j();
        return k2Var;
    }

    @Override // androidx.core.widget.h
    public void k(NestedScrollView nestedScrollView, int i2, int i3, int i4, int i5) {
        nestedScrollView.getClass();
        in.swiggy.android.imPdp.viewmodels.u uVar = (in.swiggy.android.imPdp.viewmodels.u) this.b;
        uVar.c4 = i4;
        uVar.b4 = i5;
        uVar.H3.f((i4 > i5 || uVar.M3 || uVar.f52943l) ? false : true);
    }

    @Override // in.swiggy.android.accounts.servicelines.r
    public void l(s sVar) {
        s sVar2;
        ArrayList arrayList;
        Object next;
        f0 f0VarG;
        in.swiggy.android.accounts.viewmodel.m mVar = (in.swiggy.android.accounts.viewmodel.m) this.b;
        in.swiggy.android.commons.utils.a aVar = mVar.J;
        sVar.getClass();
        if (sVar.e() >= 0) {
            if (!sVar.f29676l.isEmpty() || !com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
                in.swiggy.android.accounts.viewmodel.m.p4(mVar, sVar);
            }
            if (com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = mVar.o3;
                Iterator it = arrayList3.iterator();
                it.getClass();
                while (it.hasNext()) {
                    Object next2 = it.next();
                    next2.getClass();
                    arrayList2.addAll(((s) next2).f29675k);
                }
                List list = mVar.p0.x;
                ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((f0) it2.next()).h4());
                }
                s sVar3 = mVar.q3;
                s sVar4 = sVar3 == null ? null : sVar3;
                if (sVar3 == null || !sVar3.f29676l.isEmpty() || sVar3.f29677m) {
                    sVar2 = sVar4;
                    arrayList = arrayList4;
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj : arrayList4) {
                        String str = ((f0) obj).v;
                        s sVar5 = mVar.q3;
                        if (!Intrinsics.e(str, (sVar5 == null || (f0VarG = sVar5.g()) == null) ? null : f0VarG.v)) {
                            arrayList5.add(obj);
                        }
                    }
                    if (arrayList5.isEmpty()) {
                        mVar.q3 = null;
                    } else {
                        Iterator it3 = arrayList3.iterator();
                        loop3: while (true) {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                            s sVar6 = (s) next;
                            if (!arrayList5.isEmpty()) {
                                Iterator it4 = arrayList5.iterator();
                                while (it4.hasNext()) {
                                    if (Intrinsics.e(((f0) it4.next()).v, sVar6.g().v)) {
                                        break loop3;
                                    }
                                }
                            }
                        }
                        sVar4 = (s) next;
                        mVar.q3 = sVar4;
                        int i2 = 0;
                        for (Object obj2 : arrayList5) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                a0.p();
                                throw null;
                            }
                            ((f0) obj2).w = i2 == 0;
                            i2 = i3;
                        }
                    }
                    s sVar7 = sVar4;
                    arrayList = arrayList5;
                    sVar2 = sVar7;
                }
                List arrayList6 = sVar2 != null ? new ArrayList(sVar2.f29676l) : EmptyList.f87280a;
                in.swiggy.android.accounts.viewmodel.o oVar = mVar.p0;
                mVar.p0 = new in.swiggy.android.accounts.viewmodel.o(oVar.v, arrayList2, arrayList, arrayList6, oVar.z, oVar.A, mVar.C2);
                if (mVar.p3 >= arrayList3.size()) {
                    mVar.p0.A = 3;
                    mVar.s4();
                    mVar.P4();
                    mVar.p5();
                }
            } else {
                in.swiggy.android.accounts.viewmodel.m.r4(mVar, sVar);
            }
        }
        in.swiggy.android.accounts.viewmodel.m.q4(mVar);
    }

    @Override // in.swiggy.android.accounts.servicelines.r
    public void m(s sVar) {
        sVar.getClass();
        sVar.f29677m = true;
        in.swiggy.android.accounts.viewmodel.m mVar = (in.swiggy.android.accounts.viewmodel.m) this.b;
        sVar.n = true ^ ((in.swiggy.android.commons.utils.contextservice.b) mVar.V3()).J();
        in.swiggy.android.accounts.viewmodel.m.p4(mVar, sVar);
        if (sVar.equals(mVar.q3)) {
            mVar.p0.A = 2;
        }
        in.swiggy.android.accounts.viewmodel.m.q4(mVar);
    }

    public FutureTask o(Context context, String str, com.google.android.exoplayer2.text.pgs.c cVar) {
        FutureTask futureTask = new FutureTask(new com.google.android.gms.measurement.internal.n1(context, str, cVar));
        ((ExecutorService) this.b).execute(futureTask);
        return futureTask;
    }

    public void p(String str, String str2, String str3, ThirdPartyAdsTrackerEventType thirdPartyAdsTrackerEventType, boolean z, Integer num) {
        thirdPartyAdsTrackerEventType.getClass();
        if (str3 == null || StringsKt.T(str3)) {
            return;
        }
        String eventName = thirdPartyAdsTrackerEventType.getEventName();
        dagger.a aVar = (dagger.a) this.b;
        Pair pair = new Pair("banner_id", str == null ? "" : str);
        Pair pair2 = new Pair("tracker_url", str2);
        Pair pair3 = new Pair("is_success", z ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        String strValueOf = num != null ? String.valueOf(num.intValue()) : null;
        if (strValueOf == null) {
            strValueOf = "";
        }
        in.swiggy.android.analytics.gtm.c cVarS = ((in.swiggy.android.analytics.interfaces.a) aVar.get()).s(str3, eventName, str == null ? "" : str, 0, "", p0.g(pair, pair2, pair3, new Pair("status_code", strValueOf)));
        cVarS.f30019e = eventName;
        int i2 = in.swiggy.android.mxn_common.helpers.c.f60167a[thirdPartyAdsTrackerEventType.ordinal()];
        if (i2 == 1) {
            ((in.swiggy.android.analytics.interfaces.a) aVar.get()).d(cVarS);
        } else if (i2 == 2) {
            ((in.swiggy.android.analytics.interfaces.a) aVar.get()).a(cVarS);
        } else {
            p.j();
        }
    }

    @Override // in.swiggy.android.menucommons.intefaces.d
    public void q(int i2, String str) {
        str.getClass();
        ((ce) this.b).invoke(str, Integer.valueOf(i2));
    }

    public void r(Context context, in.swiggy.android.apputils.services.model.a aVar) {
        context.getClass();
        aVar.getClass();
        for (in.swiggy.android.apputils.services.interfaces.a aVar2 : (Set) this.b) {
            aVar2.getClass();
            in.swiggy.android.menu.header.s sVar = aVar.f30390a;
            if (aVar2.b(sVar)) {
                aVar2.a(context, aVar2.c(sVar));
            }
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        in.swiggy.android.feature.scratchCards.ui.p pVar = (in.swiggy.android.feature.scratchCards.ui.p) this.b;
        pVar.L.f(drawable);
        pVar.N = true;
        pVar.V3();
    }

    public void t(in.swiggy.android.menupage.lpg.d dVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = ((long) dVar.f56312c) * 86400000;
        SharedPreferences sharedPreferences = (SharedPreferences) this.b;
        long j3 = sharedPreferences.getLong("lpg_last_session_start_date", 0L);
        if (j3 == 0) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putLong("lpg_last_session_start_date", jCurrentTimeMillis);
            editorEdit.apply();
        } else if (jCurrentTimeMillis - j3 > j2) {
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            editorEdit2.putLong("lpg_last_session_start_date", jCurrentTimeMillis);
            editorEdit2.putBoolean("lpg_session_shown_flag", false);
            editorEdit2.apply();
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        in.swiggy.android.feature.scratchCards.ui.p pVar = (in.swiggy.android.feature.scratchCards.ui.p) this.b;
        pVar.L.f(null);
        pVar.N = true;
        pVar.V3();
    }

    @Override // in.swiggy.android.commonsui.analytics.b
    public void y(int i2) {
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) com.facebook.appevents.j.K(i2, ((in.swiggy.android.listingkit.f) this.b).f55430d);
        if (aVar == null || !(aVar instanceof in.swiggy.android.commonsui.analytics.a)) {
            return;
        }
        ((in.swiggy.android.commonsui.analytics.a) aVar).n();
    }

    @Override // com.google.android.play.core.splitinstall.testing.g
    /* JADX INFO: renamed from: zza */
    public void mo236zza() {
        com.google.android.play.core.splitinstall.testing.b bVar = (com.google.android.play.core.splitinstall.testing.b) this.b;
        int i2 = 0;
        while (true) {
            XmlPullParser xmlPullParser = bVar.f22850a;
            if (i2 >= xmlPullParser.getAttributeCount()) {
                bVar.a("split-install-error", new com.google.android.material.internal.l(bVar, 3));
                return;
            }
            if ("defaultErrorCode".equals(xmlPullParser.getAttributeName(i2))) {
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = bVar.b;
                String attributeValue = xmlPullParser.getAttributeValue(i2);
                Integer num = (Integer) com.google.android.play.core.splitinstall.model.a.f22825c.get(attributeValue);
                if (num == null) {
                    com.google.gson.internal.c.t(String.valueOf(attributeValue).concat(" is unknown error."));
                    return;
                }
                aVar.f73254a = num;
            }
            i2++;
        }
    }

    @Override // com.google.android.play.integrity.internal.k
    public /* bridge */ /* synthetic */ Object a() {
        return new com.google.android.play.core.integrity.x((t) ((com.google.android.play.integrity.internal.h) this.b).a());
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
    }

    @Override // com.google.android.play.core.splitinstall.internal.n
    /* JADX INFO: renamed from: zza */
    public Object mo238zza() {
        String string;
        Context context = ((com.amazon.android.apay.commonlibrary.browsinglib.browsing.c) ((com.google.android.exoplayer2.text.pgs.c) this.b).b).f14618a;
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null && (string = bundle.getString("local_testing_dir")) != null) {
                return new File(context.getExternalFilesDir(null), string);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    public /* synthetic */ e(Object obj, int i2) {
        this.f22405a = i2;
        this.b = obj;
    }

    public e(SharedPreferences sharedPreferences) {
        this.f22405a = 25;
        sharedPreferences.getClass();
        this.b = sharedPreferences;
    }

    public e(ImmutableSet immutableSet) {
        this.f22405a = 12;
        immutableSet.getClass();
        this.b = immutableSet;
    }

    public e(dagger.a aVar) {
        this.f22405a = 29;
        aVar.getClass();
        this.b = aVar;
    }

    public e() {
        this.f22405a = 7;
        this.b = Executors.newSingleThreadExecutor();
    }
}
