package com.google.android.material.internal;

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.compose.runtime.h1;
import androidx.core.app.j1;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.fragment.app.FragmentActivity;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.s1;
import com.google.net.cronet.okhttptransport.p;
import com.mixpanel.android.mpmetrics.t;
import com.mixpanel.android.mpmetrics.x;
import com.moe.pushlibrary.activities.MoEActivity;
import com.moengage.pushbase.model.action.NavigationAction;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.swiggy.assure.v1.x0;
import com.wibmo.threeds2.sdk.pojo.CRes;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import com.wibmo.threeds2.sdk.ui.q;
import com.wibmo.threeds2.sdk.ui.r;
import in.swiggy.android.accounts.servicelines.o;
import in.swiggy.android.commonapp.databinding.g5;
import in.swiggy.android.commonapp.databinding.n1;
import in.swiggy.android.commonapp.databinding.p7;
import in.swiggy.android.commonsui.exoplayerpool.ExoPlayerProvider$Priority;
import in.swiggy.android.compose.screen.host.lc;
import in.swiggy.android.databinding.l1;
import in.swiggy.android.fragments.quickoverlay.v;
import in.swiggy.android.imPdp.viewmodels.u;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.componentkit.transitioningsearchbar.views.TransitioningSearchBar;
import in.swiggy.dls.im.componentkit.items.Priority;
import in.swiggy.dls.im.componentkit.items.d1;
import in.swiggy.dls.im.componentkit.items.q0;
import in.swiggy.dls.im.componentkit.items.r0;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.d0;
import okhttp3.Request;
import okhttp3.Response;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements com.google.android.material.shape.n, com.google.android.play.core.splitinstall.internal.g, com.google.android.play.core.splitinstall.testing.g, com.google.android.play.core.splitinstall.internal.n, rx.b, rx.e, in.swiggy.android.commonsui.ui.fragment.f, androidx.databinding.i, in.swiggy.android.dls.imageloading.b, io.reactivex.functions.b, in.swiggy.android.bottombar.f, in.swiggy.android.dls.imageloading.f, d1, r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22197a;
    public Object b;

    public l(ByteBuffer byteBuffer) {
        this.f22197a = 2;
        this.b = byteBuffer.slice();
    }

    public static void p(l lVar, String str) {
        synchronized (((t) lVar.b).f23561g) {
            x xVar = ((t) lVar.b).f23561g;
            synchronized (xVar) {
                try {
                    if (!xVar.f23583i) {
                        xVar.d();
                    }
                    xVar.f23586l = str;
                    xVar.k();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        t tVar = (t) lVar.b;
        com.mixpanel.android.mpmetrics.i iVar = tVar.b;
        com.mixpanel.android.mpmetrics.f fVar = new com.mixpanel.android.mpmetrics.f(str, tVar.f23559e);
        iVar.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        messageObtain.obj = fVar;
        iVar.b.b(messageObtain);
    }

    public static String r(int i2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d0 d0VarB = kotlinx.serialization.json.m.b(Integer.valueOf(i2));
        d0VarB.getClass();
        return com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
    }

    public void B() {
        ((in.swiggy.android.analytics_sdk.d) this.b).a(new o(19));
    }

    public void C(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        x(new in.swiggy.android.analytics_sdk.event.senders.kmm.b(str2, str3, str, 2));
    }

    public void D(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        x(new in.swiggy.android.analytics_sdk.event.senders.kmm.b(str2, str3, str, 4));
    }

    public void E(String str, String str2) {
        if (((t) this.b).h()) {
            return;
        }
        try {
            F(new JSONObject().put(str, str2));
        } catch (JSONException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.API", "set", e2);
        }
    }

    public void F(JSONObject jSONObject) {
        t tVar = (t) this.b;
        if (tVar.h()) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(tVar.f23562h);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.get(next));
            }
            t.a(tVar, G(jSONObject2, "$set"));
        } catch (JSONException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.API", "Exception setting people properties", e2);
        }
    }

    public JSONObject G(Object obj, String str) throws JSONException {
        String str2;
        boolean z;
        JSONObject jSONObject = new JSONObject();
        x xVar = ((t) this.b).f23561g;
        synchronized (xVar) {
            try {
                if (!xVar.f23583i) {
                    xVar.d();
                }
                str2 = xVar.f23586l;
            } catch (Throwable th) {
                throw th;
            }
        }
        t tVar = (t) this.b;
        String strF = tVar.f();
        jSONObject.put(str, obj);
        jSONObject.put("$token", tVar.f23559e);
        jSONObject.put("$time", System.currentTimeMillis());
        x xVar2 = tVar.f23561g;
        synchronized (xVar2) {
            try {
                if (!xVar2.f23583i) {
                    xVar2.d();
                }
                z = xVar2.n;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        jSONObject.put("$had_persisted_distinct_id", z);
        if (strF != null) {
            jSONObject.put("$device_id", strF);
        }
        if (str2 != null) {
            jSONObject.put("$distinct_id", str2);
            jSONObject.put("$user_id", str2);
        }
        jSONObject.put("$mp_metadata", tVar.f23564j.a(false));
        return jSONObject;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        ((ShimmerFrameLayout) this.b).stopShimmer();
    }

    @Override // com.google.android.material.shape.n
    public com.google.android.material.shape.c a(com.google.android.material.shape.c cVar) {
        RectF rectF = (RectF) this.b;
        return cVar instanceof com.google.android.material.shape.k ? cVar : new com.google.android.material.shape.k(cVar.a(rectF) / rectF.height());
    }

    @Override // io.reactivex.functions.b
    public /* synthetic */ void accept(Object obj) {
        ((Function1) this.b).invoke(obj);
    }

    @Override // androidx.databinding.i
    public void b() {
        ObservableFloat observableFloat;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        switch (this.f22197a) {
            case 15:
                n1 n1Var = (n1) this.b;
                CroutonView croutonView = n1Var.w;
                croutonView.getClass();
                float rating = croutonView.getRatingBar().getRating();
                w wVar = n1Var.x;
                if (wVar != null && (observableFloat = wVar.G3) != null) {
                    observableFloat.f(rating);
                    break;
                }
                break;
            case 16:
                g5 g5Var = (g5) this.b;
                String strS = com.bumptech.glide.d.S(g5Var.F);
                in.swiggy.android.mvvm.viewmodels.address.k kVar = g5Var.H;
                if (kVar != null && (observableField = kVar.x) != null) {
                    observableField.f(strS);
                    break;
                }
                break;
            case 17:
                p7 p7Var = (p7) this.b;
                TransitioningSearchBar transitioningSearchBar = p7Var.w;
                transitioningSearchBar.getClass();
                String text = transitioningSearchBar.getText();
                in.swiggy.android.searchpagecommons.o oVar = p7Var.x;
                if (oVar != null && (observableField2 = oVar.V) != null) {
                    observableField2.f(text);
                    break;
                }
                break;
            case 18:
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
            case 20:
            default:
                in.swiggy.android.docamerapaybill.databinding.b bVar = (in.swiggy.android.docamerapaybill.databinding.b) this.b;
                String strS2 = com.bumptech.glide.d.S(bVar.z);
                in.swiggy.android.docamerapaybill.viewmodels.e eVar = bVar.A;
                if (eVar != null && (observableField4 = eVar.Z) != null) {
                    observableField4.f(strS2);
                    break;
                }
                break;
            case 21:
                in.swiggy.android.dash.databinding.n nVar = (in.swiggy.android.dash.databinding.n) this.b;
                String strS3 = com.bumptech.glide.d.S(nVar.A);
                in.swiggy.android.dash.feedback.b bVar2 = nVar.x;
                if (bVar2 != null && (observableField3 = bVar2.f40798e) != null) {
                    observableField3.f(strS3);
                    break;
                }
                break;
            case 22:
                l1 l1Var = (l1) this.b;
                String strS4 = com.bumptech.glide.d.S(l1Var.x);
                in.swiggy.android.feature.search.searchbar.a aVar = l1Var.y;
                if (aVar != null) {
                    aVar.f50494g.f(strS4);
                }
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        switch (this.f22197a) {
            case 13:
                ((com.moengage.richnotification.internal.b) this.b).invoke();
                break;
            default:
                ((lc) this.b).invoke();
                break;
        }
    }

    @Override // rx.e
    public void d() {
        ((ChallengeNativeActivity) this.b).A1.f17312a = 0L;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        int i2 = this.f22197a;
    }

    @Override // rx.b
    public void f(rx.j jVar) {
        try {
            ((com.wibmo.threeds2.sdk.impl.e) ((com.wibmo.threeds2.sdk.impl.b) this.b).f27226e).f();
        } catch (Throwable th) {
            try {
                LogInstrumentation.e("wibmo.3dssdk.Txn", "Error: " + th, th);
                jVar.onError(th);
            } finally {
                jVar.d();
            }
        }
    }

    @Override // in.swiggy.android.bottombar.f
    public void h(in.swiggy.android.bottombar.j jVar, int i2, in.swiggy.android.bottombar.j jVar2) {
        in.swiggy.android.feature.bottombar.e eVar = new in.swiggy.android.feature.bottombar.e((in.swiggy.android.feature.bottombar.f) this.b, i2, jVar);
        if (jVar == null || jVar2 == null) {
            return;
        }
        eVar.invoke(jVar, jVar2);
    }

    @Override // in.swiggy.android.bottombar.f
    public void i(in.swiggy.android.bottombar.j jVar, int i2, in.swiggy.android.bottombar.j jVar2) {
        List list;
        in.swiggy.android.feature.bottombar.f fVar = (in.swiggy.android.feature.bottombar.f) this.b;
        in.swiggy.android.bottombar.e eVar = (in.swiggy.android.bottombar.e) fVar.b.W3.b;
        if (((eVar == null || (list = eVar.f30799a) == null) ? 0 : list.size()) < 2) {
            return;
        }
        in.swiggy.android.feature.bottombar.e eVar2 = new in.swiggy.android.feature.bottombar.e(jVar, fVar, i2);
        if (jVar == null || jVar2 == null) {
            return;
        }
        eVar2.invoke(jVar, jVar2);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) this.b;
        shimmerFrameLayout.stopShimmer();
        shimmerFrameLayout.setVisibility(8);
    }

    @Override // in.swiggy.dls.im.componentkit.items.d1
    public void k() {
        String itemId;
        String strC;
        v vVar = (v) this.b;
        Variation variationM5 = vVar.m5();
        if (variationM5 == null || (itemId = variationM5.getItemId()) == null) {
            itemId = "";
        }
        try {
            Pair pair = new Pair("itemId", itemId);
            in.swiggy.android.instamart.repository.k kVarS5 = vVar.s5();
            StoreType storeType = StoreType.PRIMARY;
            String strF = kVarS5.f(storeType);
            if (strF == null) {
                strF = vVar.r5(storeType);
            }
            Pair pair2 = new Pair("storeId", strF);
            in.swiggy.android.instamart.repository.k kVarS6 = vVar.s5();
            StoreType storeType2 = StoreType.SECONDARY;
            String strF2 = kVarS6.f(storeType2);
            if (strF2 == null) {
                strF2 = vVar.r5(storeType2);
            }
            strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(pair, pair2, new Pair("secondaryStoreId", strF2)));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.g(e2.getMessage());
            strC = null;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = vVar.c1;
        if (arrayList != null) {
            x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        }
        vVar.E5(map);
        in.swiggy.android.analytics.gtm.c cVarS = vVar.k().s(vVar.j(), "item-play-video", "-", 9999, strC, map);
        if (cVarS != null) {
            vVar.k().a(cVarS);
        }
        Variation variationM6 = vVar.m5();
        if (variationM6 != null) {
            in.swiggy.android.widget.instamart.item.kit.analytics.b bVar = vVar.n;
            if (bVar == null) {
                Intrinsics.l("videoAnalyticsHandler");
                throw null;
            }
            String itemId2 = variationM6.getItemId();
            dagger.a aVar = vVar.y;
            if (aVar == null) {
                Intrinsics.l("searchDataRepository");
                throw null;
            }
            ((in.swiggy.android.instamart.repository.g) aVar.get()).a();
            bVar.c(itemId2, v.R3(vVar));
        }
    }

    @Override // com.google.android.play.core.splitinstall.internal.g
    public void l(MessageDigest[] messageDigestArr, long j2, int i2) {
        ByteBuffer byteBufferSlice;
        synchronized (((ByteBuffer) this.b)) {
            int i3 = (int) j2;
            ((ByteBuffer) this.b).position(i3);
            ((ByteBuffer) this.b).limit(i3 + i2);
            byteBufferSlice = ((ByteBuffer) this.b).slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            byteBufferSlice.position(0);
            messageDigest.update(byteBufferSlice);
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.r0
    public void m(q0 q0Var, Priority priority) {
        priority.getClass();
        u uVar = (u) this.b;
        uVar.f2 = q0Var;
        ExoPlayerProvider$Priority exoPlayerProvider$Priority = ExoPlayerProvider$Priority.Immediate;
        exoPlayerProvider$Priority.getClass();
        uVar.k3().f(uVar, exoPlayerProvider$Priority);
    }

    @Override // in.swiggy.dls.im.componentkit.items.r0
    public void n(q0 q0Var) {
        u uVar = (u) this.b;
        uVar.f2 = null;
        uVar.releasePlayer();
    }

    @Override // in.swiggy.dls.im.componentkit.items.d1
    public void o() {
        v vVar = (v) this.b;
        Variation variationM5 = vVar.m5();
        if (variationM5 != null) {
            in.swiggy.android.widget.instamart.item.kit.analytics.b bVar = vVar.n;
            if (bVar == null) {
                Intrinsics.l("videoAnalyticsHandler");
                throw null;
            }
            String itemId = variationM5.getItemId();
            dagger.a aVar = vVar.y;
            if (aVar == null) {
                Intrinsics.l("searchDataRepository");
                throw null;
            }
            ((in.swiggy.android.instamart.repository.g) aVar.get()).a();
            bVar.b(itemId, v.R3(vVar));
        }
    }

    @Override // rx.e
    public void onError(Throwable th) {
        q qVar;
        ChallengeNativeActivity challengeNativeActivity = (ChallengeNativeActivity) this.b;
        if (!challengeNativeActivity.Y1.booleanValue() || (qVar = challengeNativeActivity.q) == null || !qVar.isShowing() || challengeNativeActivity.isFinishing() || challengeNativeActivity.s) {
            r rVar = challengeNativeActivity.p;
            if (rVar != null && rVar.isShowing() && !challengeNativeActivity.isFinishing() && !challengeNativeActivity.s) {
                com.wibmo.threeds2.sdk.ui.t.g(challengeNativeActivity.p);
            }
        } else {
            com.wibmo.threeds2.sdk.ui.t.f(challengeNativeActivity.q);
        }
        challengeNativeActivity.M.setEnabled(true);
        com.wibmo.threeds2.sdk.ui.m mVar = challengeNativeActivity.u2;
        if (mVar != null) {
            mVar.F = true;
            com.google.android.material.bottomsheet.g gVar = mVar.b;
            if (gVar != null && gVar.isShowing()) {
                mVar.n.setEnabled(true);
            }
        }
        if (challengeNativeActivity.a2) {
            challengeNativeActivity.H.setEnabled(true);
        }
        LogInstrumentation.e("wibmo.3dssdk.CllNative", "We have error: " + th, th);
    }

    @Override // rx.e
    public void onNext(Object obj) {
        q qVar;
        CRes cRes;
        ChallengeNativeActivity challengeNativeActivity = (ChallengeNativeActivity) this.b;
        com.wibmo.threeds2.sdk.impl.e eVar = com.wibmo.threeds2.sdk.ui.a.w;
        challengeNativeActivity.f27239i = eVar.f27234i;
        challengeNativeActivity.f27240j = eVar.f27235j;
        challengeNativeActivity.J0();
        com.wibmo.threeds2.sdk.impl.e eVar2 = com.wibmo.threeds2.sdk.ui.a.w;
        if (eVar2 != null && eVar2.y + 1 == 3 && (cRes = challengeNativeActivity.f27239i) != null && !TextUtils.isEmpty(cRes.getResendInformationLabel())) {
            Toast.makeText(challengeNativeActivity.getApplicationContext(), challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.one_resend_otp_attempt), 1).show();
        }
        if (challengeNativeActivity.a2) {
            com.wibmo.threeds2.sdk.impl.e eVar3 = com.wibmo.threeds2.sdk.ui.a.w;
            if (eVar3 == null || eVar3.y >= 3 || challengeNativeActivity.f27239i.getResendInformationLabel() == null || challengeNativeActivity.f27239i.getResendInformationLabel().isEmpty()) {
                String str = challengeNativeActivity.g2;
                if (str != null && !str.isEmpty()) {
                    challengeNativeActivity.o2.setText(challengeNativeActivity.g2);
                }
                challengeNativeActivity.t2.setVisibility(0);
            } else {
                challengeNativeActivity.o2.setText(challengeNativeActivity.f2);
            }
        }
        if (!challengeNativeActivity.Y1.booleanValue() || (qVar = challengeNativeActivity.q) == null || !qVar.isShowing() || challengeNativeActivity.isFinishing() || challengeNativeActivity.s) {
            r rVar = challengeNativeActivity.p;
            if (rVar != null && rVar.isShowing() && !challengeNativeActivity.isFinishing() && !challengeNativeActivity.s) {
                com.wibmo.threeds2.sdk.ui.t.g(challengeNativeActivity.p);
            }
        } else {
            com.wibmo.threeds2.sdk.ui.t.f(challengeNativeActivity.q);
        }
        challengeNativeActivity.M.setEnabled(true);
        if (challengeNativeActivity.a2) {
            challengeNativeActivity.H.setEnabled(true);
        }
    }

    public Response q() throws IOException {
        com.google.net.cronet.okhttptransport.n nVar = (com.google.net.cronet.okhttptransport.n) this.b;
        p pVar = nVar.f23485c.f23487c;
        Request request = nVar.f23484a;
        com.google.net.cronet.okhttptransport.h hVar = nVar.b;
        com.google.common.util.concurrent.o oVar = hVar.f23468e;
        ImmutableSet immutableSet = p.f23490a;
        try {
            UrlResponseInfo urlResponseInfo = (UrlResponseInfo) com.facebook.appevents.f.F(oVar);
            try {
                Response.Builder builderA = p.a(request, urlResponseInfo, (okio.p0) com.facebook.appevents.f.F(hVar.f23465a));
                List listUnmodifiableList = Collections.unmodifiableList(hVar.f23470g);
                List<String> urlChain = urlResponseInfo.getUrlChain();
                if (!listUnmodifiableList.isEmpty()) {
                    com.google.android.gms.dynamite.f.L(urlChain.size() == listUnmodifiableList.size() + 1, "The number of redirects should be consistent across URLs and headers!");
                    Response responseBuild = null;
                    for (int i2 = 0; i2 < listUnmodifiableList.size(); i2++) {
                        Request.Builder builderUrl = request.newBuilder().url(urlChain.get(i2));
                        responseBuild = p.a(builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl), (UrlResponseInfo) listUnmodifiableList.get(i2), null).priorResponse(responseBuild).build();
                    }
                    Request.Builder builderUrl2 = request.newBuilder().url((String) s1.d(urlChain));
                    builderA.request(builderUrl2 == null ? builderUrl2.build() : OkHttp3Instrumentation.build(builderUrl2)).priorResponse(responseBuild);
                }
                return builderA.build();
            } catch (ExecutionException e2) {
                throw new IOException(e2);
            }
        } catch (ExecutionException e3) {
            throw new IOException(e3);
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        ((h1) this.b).setValue(new androidx.compose.ui.graphics.painter.a(new androidx.compose.ui.graphics.i(com.facebook.appevents.iap.t.S(drawable, 0, 0, 7))));
    }

    public void t(Bundle bundle, FragmentActivity fragmentActivity) {
        Intent intent;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        try {
            Context applicationContext = fragmentActivity.getApplicationContext();
            NavigationAction navigationAction = (NavigationAction) bundle.getParcelable("moe_navAction");
            if (navigationAction != null) {
                String str = navigationAction.b;
                Bundle bundle2 = navigationAction.f24737d;
                String str2 = navigationAction.f24736c;
                if (str != null && !StringsKt.T(str) && str2 != null && !StringsKt.T(str2)) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(21, this, navigationAction), 7);
                    int iHashCode = str.hashCode();
                    if (iHashCode != -417556201) {
                        if (iHashCode != 628280070) {
                            if (iHashCode == 1778710939 && str.equals("richLanding")) {
                                Context applicationContext2 = fragmentActivity.getApplicationContext();
                                applicationContext2.getClass();
                                if (com.moengage.core.internal.utils.d.a(applicationContext2)) {
                                    intent = new Intent(fragmentActivity, (Class<?>) MoEActivity.class);
                                    intent.putExtra("gcm_webUrl", str2).getClass();
                                } else {
                                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(this, 6), 7);
                                    intent = null;
                                }
                            } else {
                                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(this, 7), 7);
                                intent = null;
                            }
                        } else if (str.equals("deepLink")) {
                            Uri.Builder builderBuildUpon = Uri.parse(com.moengage.core.internal.utils.d.e(str2)).buildUpon();
                            if (bundle2 != null) {
                                builderBuildUpon.getClass();
                                androidx.appcompat.app.d0.b(builderBuildUpon, bundle2);
                            }
                            Uri uriBuild = builderBuildUpon.build();
                            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.d(this, uriBuild, 1), 7);
                            intent = new Intent("android.intent.action.VIEW", uriBuild);
                        } else {
                            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(this, 7), 7);
                            intent = null;
                        }
                    } else if (str.equals("screenName")) {
                        intent = new Intent(applicationContext, Class.forName(str2));
                    } else {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(this, 7), 7);
                        intent = null;
                    }
                    if (intent == null) {
                        return;
                    }
                    if (bundle2 != null && !bundle2.isEmpty()) {
                        intent.putExtras(bundle2);
                    }
                    if (!tVar.b.f().b.f23951e) {
                        fragmentActivity.startActivity(intent);
                        return;
                    }
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.p(this, 29), 7);
                    j1 j1Var = new j1(applicationContext);
                    j1Var.a(intent);
                    j1Var.f();
                    return;
                }
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(this, 5), 7);
        } catch (Exception e2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, e2, null, new com.moengage.pushbase.internal.action.c(this, 0), 4);
        }
    }

    public String toString() {
        switch (this.f22197a) {
            case 9:
                return "LogoutData(accountMeta=" + ((com.moengage.core.model.a) this.b) + ')';
            default:
                return super.toString();
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        ((h1) this.b).setValue(null);
    }

    public void v(String str, double d2) {
        t tVar = (t) this.b;
        if (tVar.h()) {
            return;
        }
        HashMap map = new HashMap();
        map.put(str, Double.valueOf(d2));
        if (tVar.h()) {
            return;
        }
        try {
            t.a(tVar, G(new JSONObject(map), "$add"));
        } catch (JSONException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.API", "Exception incrementing properties", e2);
        }
    }

    public void w(Bundle bundle, FragmentActivity fragmentActivity) {
        Uri uriBuild;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        if (bundle.containsKey("moe_webUrl")) {
            uriBuild = Uri.parse(com.moengage.core.internal.utils.d.e(bundle.getString("moe_webUrl")));
            uriBuild.getClass();
        } else {
            Uri.Builder builderBuildUpon = Uri.parse(bundle.getString("gcm_webUrl")).buildUpon();
            builderBuildUpon.getClass();
            androidx.appcompat.app.d0.b(builderBuildUpon, bundle);
            uriBuild = builderBuildUpon.build();
            uriBuild.getClass();
        }
        bundle.remove("gcm_webNotification");
        bundle.remove("gcm_notificationType");
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.d(this, uriBuild, 0), 7);
        Intent intent = new Intent("android.intent.action.VIEW", uriBuild);
        intent.putExtras(bundle);
        new com.google.android.exoplayer2.text.pgs.c(tVar, 15).q(bundle);
        intent.addFlags(805306368);
        fragmentActivity.startActivity(intent);
    }

    public void x(Function1 function1) {
        ((in.swiggy.android.analytics_sdk.d) this.b).a(new in.swiggy.address.formV2.ui.common.d(4, function1));
    }

    public void y(Bundle bundle, FragmentActivity fragmentActivity) {
        bundle.getClass();
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.p(this, 28), 7);
        Intent launchIntentForPackage = fragmentActivity.getPackageManager().getLaunchIntentForPackage(fragmentActivity.getPackageName());
        try {
            if (!bundle.getBoolean("moe_isDefaultAction", true)) {
                t(bundle, fragmentActivity);
                return;
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(this, 1), 7);
            String string = bundle.getString("gcm_notificationType");
            if (string != null && !StringsKt.T(string)) {
                if ("gcm_webNotification".equals(string)) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(this, 2), 7);
                    w(bundle, fragmentActivity);
                    return;
                }
                String string2 = bundle.getString("gcm_activityName", "");
                Intent intent = (string2 == null || StringsKt.T(string2)) ? launchIntentForPackage : new Intent(fragmentActivity, Class.forName(string2));
                if (intent == null) {
                    return;
                }
                bundle.putBoolean("FROM_BACKGROUND", true ^ com.google.android.play.core.appupdate.b.b);
                intent.putExtras(bundle);
                new com.google.android.exoplayer2.text.pgs.c(tVar, 15).q(bundle);
                intent.addFlags(805306368);
                if (!tVar.b.f().b.f23951e) {
                    fragmentActivity.startActivity(intent);
                    return;
                }
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(this, 3), 7);
                j1 j1Var = new j1(fragmentActivity);
                j1Var.a(intent);
                j1Var.f();
                return;
            }
            fragmentActivity.startActivity(launchIntentForPackage);
        } catch (Exception e2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, e2, null, new com.moengage.pushbase.internal.action.c(this, 4), 4);
            if (launchIntentForPackage != null) {
                fragmentActivity.startActivity(launchIntentForPackage);
            }
        }
    }

    @Override // com.google.android.play.core.splitinstall.internal.n
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public Object mo238zza() {
        switch (this.f22197a) {
            case 4:
                File file = (File) ((com.google.android.play.core.splitinstall.internal.n) this.b).mo238zza();
                com.google.android.play.core.splitinstall.testing.c cVar = null;
                if (file == null) {
                    return null;
                }
                com.google.android.play.core.appupdate.internal.l lVar = com.google.android.play.core.splitinstall.testing.b.f22849c;
                File file2 = new File(file, "local_testing_config.xml");
                if (!file2.exists()) {
                    return com.google.android.play.core.splitinstall.testing.c.f22851c;
                }
                try {
                    FileReader fileReader = new FileReader(file2);
                    try {
                        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                        xmlPullParserNewPullParser.setInput(fileReader);
                        com.google.android.play.core.splitinstall.testing.b bVar = new com.google.android.play.core.splitinstall.testing.b(xmlPullParserNewPullParser);
                        bVar.a("local-testing-config", new com.google.android.exoplayer2.text.cea.i(bVar, 9));
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = bVar.b;
                        Map map = (Map) aVar.b;
                        if (map != null) {
                            Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                            if (mapUnmodifiableMap != null) {
                                aVar.b = mapUnmodifiableMap;
                                cVar = new com.google.android.play.core.splitinstall.testing.c((Integer) aVar.f73254a, (Map) aVar.b);
                            } else {
                                com.google.gson.internal.c.s("Null splitInstallErrorCodeByModule");
                            }
                        } else {
                            defpackage.e.f("Property \"splitInstallErrorCodeByModule\" has not been set");
                        }
                        fileReader.close();
                        return cVar;
                    } catch (Throwable th) {
                        try {
                            fileReader.close();
                            break;
                        } catch (Throwable th2) {
                            try {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                break;
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException | RuntimeException | XmlPullParserException e2) {
                    com.google.android.play.core.splitinstall.testing.b.f22849c.e("%s can not be parsed, using default. Error: %s", "local_testing_config.xml", e2.getMessage());
                    return com.google.android.play.core.splitinstall.testing.c.f22851c;
                }
            default:
                return new com.google.android.play.core.splitinstall.h(((com.amazon.android.apay.commonlibrary.browsinglib.browsing.c) ((com.google.android.exoplayer2.text.pgs.c) this.b).b).f14618a);
        }
    }

    public /* synthetic */ l(Object obj, int i2) {
        this.f22197a = i2;
        this.b = obj;
    }

    public /* synthetic */ l() {
        this.f22197a = 18;
    }

    public l(com.moengage.core.model.a aVar) {
        this.f22197a = 9;
        this.f22197a = 9;
        this.b = aVar;
    }

    public l(View view) {
        this.f22197a = 0;
        this.b = view.getOverlay();
    }

    public l(in.swiggy.android.analytics_sdk.d dVar) {
        this.f22197a = 14;
        dVar.getClass();
        this.b = dVar;
    }

    public l(UrlRequest urlRequest, com.google.net.cronet.okhttptransport.n nVar) {
        this.f22197a = 7;
        this.b = nVar;
    }

    private final void A() {
    }

    private final void z() {
    }

    public l(com.moengage.richnotification.internal.b bVar, o oVar) {
        this.f22197a = 13;
        this.b = bVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.g
    public long zza() {
        return ((ByteBuffer) this.b).capacity();
    }

    @Override // com.google.android.play.core.splitinstall.testing.g
    /* JADX INFO: renamed from: zza */
    public void mo236zza() throws XmlPullParserException {
        XmlPullParser xmlPullParser;
        com.google.android.play.core.splitinstall.testing.b bVar = (com.google.android.play.core.splitinstall.testing.b) this.b;
        int i2 = 0;
        String attributeValue = null;
        String attributeValue2 = null;
        while (true) {
            xmlPullParser = bVar.f22850a;
            if (i2 >= xmlPullParser.getAttributeCount()) {
                break;
            }
            if ("module".equals(xmlPullParser.getAttributeName(i2))) {
                attributeValue = xmlPullParser.getAttributeValue(i2);
            }
            if (CLConstants.FIELD_ERROR_CODE.equals(xmlPullParser.getAttributeName(i2))) {
                attributeValue2 = xmlPullParser.getAttributeValue(i2);
            }
            i2++;
        }
        if (attributeValue != null && attributeValue2 != null) {
            in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = bVar.b;
            Integer num = (Integer) com.google.android.play.core.splitinstall.model.a.f22825c.get(attributeValue2);
            if (num != null) {
                Map map = (Map) aVar.b;
                if (map != null) {
                    map.put(attributeValue, num);
                    while (xmlPullParser.next() != 3) {
                    }
                    return;
                } else {
                    defpackage.e.f("Property \"splitInstallErrorCodeByModule\" has not been set");
                    return;
                }
            }
            com.google.gson.internal.c.t(attributeValue2.concat(" is unknown error."));
            return;
        }
        throw new XmlPullParserException("'split-install-error' element does not contain 'module'/'errorCode' attributes.", xmlPullParser, null);
    }
}
