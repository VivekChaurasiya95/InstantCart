package com.google.android.exoplayer2.text.pgs;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.d0;
import androidx.compose.foundation.gestures.k0;
import androidx.constraintlayout.widget.q;
import androidx.core.view.accessibility.p;
import androidx.core.view.x0;
import androidx.databinding.ObservableField;
import androidx.databinding.i;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.ThirdPartyAuthorizationHelper;
import com.amazon.identity.auth.device.authorization.api.AuthorizationListener;
import com.google.android.exoplayer2.text.f;
import com.google.android.exoplayer2.upstream.c0;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.d;
import com.google.android.gms.measurement.internal.w;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.play.core.splitcompat.e;
import com.google.android.play.core.splitinstall.SplitInstallException;
import com.google.android.play.core.splitinstall.internal.n;
import com.google.android.play.core.splitinstall.internal.zzbx;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.pushbase.internal.l;
import com.moengage.pushbase.push.PushMessageListener;
import com.moengage.richnotification.internal.RichNotificationHandlerImpl;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.APIConstants;
import com.wibmo.threeds2.sdk.pojo.CReq;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import com.wibmo.threeds2.sdk.ui.t;
import in.swiggy.android.commonapp.databinding.g4;
import in.swiggy.android.commonapp.databinding.m6;
import in.swiggy.android.commonapp.databinding.n0;
import in.swiggy.android.commonsui.ui.fragment.g;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.commonsui.view.confetti.ConfettiView;
import in.swiggy.android.dash.alternativeselection.AlternativeSelectionFragment;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mvvm.viewmodels.f0;
import in.swiggy.android.searchpagecommons.o;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rx.j;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements f, d, p, com.google.android.material.resources.a, e, com.google.android.play.core.splitinstall.testing.f, n, com.google.android.gms.maps.a, rx.e, rx.b, AuthorizationListener, i, g, in.swiggy.android.customisationsheets.sheets.ui.c, in.swiggy.android.overlays.i, in.swiggy.android.customisationsheets.sheets.ui.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f19118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f19119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f19120e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19121a;
    public Object b;

    public c() {
        this.f19121a = 1;
        this.b = new CopyOnWriteArrayList();
    }

    public static c n(ViewGroup viewGroup, int i2, int i3) {
        c cVar = new c(23);
        if (f19118c == 0) {
            Resources resources = viewGroup.getResources();
            f19118c = resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.default_confetti_size);
            resources.getDimensionPixelOffset(in.swiggy.android.commonsui.ui.g.default_velocity_slow);
            resources.getDimensionPixelOffset(in.swiggy.android.commonsui.ui.g.default_velocity_normal);
            f19119d = resources.getDimensionPixelOffset(in.swiggy.android.commonsui.ui.g.default_velocity_fast);
            f19120e = resources.getDimensionPixelOffset(in.swiggy.android.commonsui.ui.g.default_explosion_radius);
        }
        Context context = viewGroup.getContext();
        Context context2 = viewGroup.getContext();
        in.swiggy.android.commonsui.utils.g gVar = in.swiggy.android.commonsui.view.confetti.c.f32781a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(in.swiggy.android.commonsui.view.confetti.c.a(context2, h.ic_confetti_1));
        arrayList.add(in.swiggy.android.commonsui.view.confetti.c.a(context2, h.ic_confetti_2));
        arrayList.add(in.swiggy.android.commonsui.view.confetti.c.a(context2, h.ic_confetti_3));
        arrayList.add(in.swiggy.android.commonsui.view.confetti.c.a(context2, h.ic_confetti_4));
        in.swiggy.android.commonsui.view.confetti.b bVar = new in.swiggy.android.commonsui.view.confetti.b(context, new k0(arrayList, arrayList.size(), 12), new c0(i2, i3), viewGroup);
        bVar.x = 1000L;
        int i4 = f19120e;
        bVar.n = new Rect(i2 - i4, i3 - i4, i2 + i4, i3 + i4);
        float f2 = f19119d;
        bVar.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float f3 = f2 / 1000.0f;
        bVar.p = f3;
        bVar.q = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        bVar.r = f3;
        if (in.swiggy.android.commonsui.view.confetti.c.f32781a == null) {
            in.swiggy.android.commonsui.view.confetti.c.f32781a = new in.swiggy.android.commonsui.utils.g(1);
        }
        bVar.f32780m = in.swiggy.android.commonsui.view.confetti.c.f32781a;
        bVar.s = 720;
        bVar.t = 3.6E-4f;
        bVar.u = 1.8E-4f;
        bVar.f32777j = 1500;
        bVar.f32778k = 1.5f;
        bVar.f32779l = 0.6666667f;
        bVar.v = Float.valueOf(0.4f);
        bVar.w = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        cVar.b = bVar;
        return cVar;
    }

    @Override // in.swiggy.android.overlays.i
    public int a(int i2) {
        k kVar = ((in.swiggy.android.discovery.gifting.f) this.b).f41980i;
        if (kVar != null) {
            return kVar.a(i2);
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // androidx.databinding.i
    public void b() {
        ObservableField observableField;
        ObservableField observableField2;
        MutableLiveData mutableLiveData;
        switch (this.f19121a) {
            case 20:
                n0 n0Var = (n0) this.b;
                String strS = com.bumptech.glide.d.S(n0Var.y);
                in.swiggy.android.mvvm.viewmodels.address.g gVar = n0Var.D;
                if (gVar != null && (observableField = gVar.f58045i) != null) {
                    observableField.f(strS);
                    break;
                }
                break;
            case 21:
                g4 g4Var = (g4) this.b;
                String strS2 = com.bumptech.glide.d.S(g4Var.x);
                o oVar = g4Var.I;
                if (oVar != null && (observableField2 = oVar.V) != null) {
                    observableField2.f(strS2);
                    break;
                }
                break;
            case 22:
                m6 m6Var = (m6) this.b;
                String strS3 = com.bumptech.glide.d.S(m6Var.J);
                f0 f0Var = m6Var.H;
                if (f0Var != null && (mutableLiveData = f0Var.v) != null) {
                    mutableLiveData.setValue(strS3);
                    break;
                }
                break;
            default:
                ((in.swiggy.android.customisationsheets.sheets.viewmodels.c) this.b).r.f(0);
                break;
        }
    }

    @Override // com.google.android.gms.common.internal.d
    public void c(ConnectionResult connectionResult) {
        boolean z = connectionResult.b == 0;
        com.google.android.gms.common.internal.f fVar = (com.google.android.gms.common.internal.f) this.b;
        if (z) {
            fVar.getRemoteService(null, fVar.getScopes());
        } else if (fVar.zzl() != null) {
            fVar.zzl().onConnectionFailed(connectionResult);
        }
    }

    @Override // in.swiggy.android.customisationsheets.sheets.ui.d
    public void e(boolean z) {
        in.swiggy.android.dish.dishviewmodels.c0 c0Var = (in.swiggy.android.dish.dishviewmodels.c0) this.b;
        boolean z2 = false;
        c0Var.W2.f(c0Var.e4().length() > 0 && !z);
        ObservableField observableField = c0Var.W1;
        String strE4 = c0Var.e4();
        if (c0Var.e4().length() > 0 && !z) {
            z2 = true;
        }
        observableField.f(new in.swiggy.android.dish.dishviewmodels.g(strE4, z2, c0Var.m4()));
    }

    @Override // rx.b
    public void f(j jVar) {
        try {
            CReq cReqI = com.wibmo.threeds2.sdk.ui.a.w.i();
            cReqI.setResendChallenge(APIConstants.CHALLENGE_SUCCESS_VALUE);
            if (!((ChallengeNativeActivity) this.b).A1.a()) {
                jVar.d();
            } else {
                com.wibmo.threeds2.sdk.ui.a.w.b(cReqI, com.wibmo.threeds2.sdk.ui.a.x);
                jVar.onNext(new Boolean(true));
            }
        } catch (Throwable th) {
            try {
                LogInstrumentation.e("wibmo.3dssdk.CllNative", "Error: " + th, th);
                jVar.onError(th);
            } finally {
                jVar.d();
            }
        }
    }

    @Override // com.google.android.exoplayer2.text.f
    public int g(long j2) {
        return -1;
    }

    @Override // in.swiggy.android.overlays.i
    public String getString(int i2) {
        k kVar = ((in.swiggy.android.discovery.gifting.f) this.b).f41980i;
        if (kVar != null) {
            return kVar.getString(i2);
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // com.google.android.gms.maps.a
    public void h() {
        m mVar = (m) this.b;
        kotlin.k kVar = Result.b;
        mVar.resumeWith(Unit.f87273a);
    }

    @Override // com.google.android.material.resources.a
    public void i(Typeface typeface) {
        ((CollapsingTextHelper) this.b).setExpandedTypeface(typeface);
    }

    @Override // com.google.android.play.core.splitinstall.testing.f
    public com.google.android.play.core.splitinstall.b j(com.google.android.play.core.splitinstall.b bVar) {
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) this.b;
        if (bVar != null) {
            try {
                int i2 = bVar.b;
                if (i2 != 0 && i2 != 5 && i2 != 6 && i2 != 7) {
                    throw new SplitInstallException(-1);
                }
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception e3) {
                throw new zzbx("TunnelExceptions should always be unwrapped to deal with the checked exception underneath, this message should never be seen if TunnelException is used properly.", e3);
            }
        }
        return com.google.android.play.core.splitinstall.b.a(bVar != null ? 1 + bVar.f22762a : 1, 1, 0, 0L, 0L, (ArrayList) jVar.b, new ArrayList());
    }

    @Override // com.google.android.exoplayer2.text.f
    public List k(long j2) {
        return (List) this.b;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.g
    public void l() {
        ((Function0) this.b).invoke();
    }

    public void m() {
        FragmentManager supportFragmentManager;
        AlternativeSelectionFragment alternativeSelectionFragment = (AlternativeSelectionFragment) this.b;
        Fragment targetFragment = alternativeSelectionFragment.getTargetFragment();
        if (targetFragment != null) {
            targetFragment.onActivityResult(alternativeSelectionFragment.getTargetRequestCode(), -1, new Intent());
        }
        FragmentActivity activity = alternativeSelectionFragment.getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        supportFragmentManager.popBackStack();
    }

    @Override // com.google.android.exoplayer2.text.f
    public long o(int i2) {
        return 0L;
    }

    @Override // com.google.android.gms.maps.a
    public void onCancel() {
        m mVar = (m) this.b;
        kotlin.k kVar = Result.b;
        mVar.resumeWith(new Result.Failure(new CancellationException("Animation cancelled")));
    }

    @Override // rx.e
    public void onError(Throwable th) {
        Activity activity = ((com.wibmo.threeds2.sdk.impl.a) this.b).f27217a;
        String message = th.getMessage();
        if (message == null || activity == null) {
            return;
        }
        t.f27274a.post(new androidx.camera.core.impl.utils.futures.j(26, activity, message));
    }

    @Override // rx.e
    public void onNext(Object obj) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.wibmo.threeds2.sdk.impl.a aVar = (com.wibmo.threeds2.sdk.impl.a) this.b;
        long j2 = (jCurrentTimeMillis - aVar.f27219d) / 1000;
        if (!aVar.f27220e && j2 >= aVar.f27218c) {
            aVar.f27220e = true;
        }
        if (j2 >= aVar.b) {
            aVar.f27222g.b();
            aVar.f27221f.run();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.identity.auth.device.authorization.api.AuthorizationListener, com.amazon.identity.auth.device.shared.APIListener, com.amazon.identity.auth.device.api.Listener
    public void onSuccess(Bundle bundle) {
        int i2 = ThirdPartyAuthorizationHelper.f14750c;
        AuthorizationListener authorizationListener = (AuthorizationListener) this.b;
        if (authorizationListener != null) {
            authorizationListener.onSuccess(bundle);
        }
    }

    @Override // androidx.core.view.accessibility.p
    public boolean p(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.b;
        if (!swipeDismissBehavior.s(view)) {
            return false;
        }
        WeakHashMap weakHashMap = x0.f10008a;
        boolean z = view.getLayoutDirection() == 1;
        int i2 = swipeDismissBehavior.f21924d;
        view.offsetLeftAndRight((!(i2 == 0 && z) && (i2 != 1 || z)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.gms.dynamic.d dVar = swipeDismissBehavior.b;
        if (dVar != null) {
            dVar.o(view);
        }
        return true;
    }

    public void q(Bundle bundle) {
        bundle.getClass();
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.p(this, 27), 7);
        PushMessageListener pushMessageListener = l.a(tVar).f24717a;
        pushMessageListener.getClass();
        com.moengage.core.internal.logger.g.a(pushMessageListener.f24769a.a(), 0, null, null, new com.moengage.pushbase.push.a(pushMessageListener, 4), 7);
    }

    public int r() {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context context = ((AlternativeSelectionFragment) this.b).getContext();
        return (int) (((double) ((context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 0 : displayMetrics.heightPixels)) * 0.5d);
    }

    public int s() {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context context = ((AlternativeSelectionFragment) this.b).getContext();
        return (int) (((double) ((context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 0 : displayMetrics.widthPixels)) * 0.7d);
    }

    public int t() {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context context = ((AlternativeSelectionFragment) this.b).getContext();
        return (int) (((double) ((context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 0 : displayMetrics.widthPixels)) * 0.15d);
    }

    public void u(int i2) {
        AlternativeSelectionFragment alternativeSelectionFragment = (AlternativeSelectionFragment) this.b;
        Transition transitionInflateTransition = TransitionInflater.from(alternativeSelectionFragment.getContext()).inflateTransition(in.swiggy.android.dash.n.delayed_fade_in);
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new ChangeBounds()).addTransition(new Fade(2)).addTransition(transitionInflateTransition);
        transitionSet.setDuration(300L);
        q qVar = new q();
        qVar.f(alternativeSelectionFragment.getContext(), i2);
        TransitionManager.beginDelayedTransition(((in.swiggy.android.dash.databinding.f) alternativeSelectionFragment.t1()).J, transitionSet);
        qVar.b(((in.swiggy.android.dash.databinding.f) alternativeSelectionFragment.t1()).J);
    }

    @Override // com.google.android.play.core.splitcompat.e
    public void v(com.google.android.play.core.splitcompat.f fVar, File file, boolean z) {
        androidx.appcompat.view.f fVar2 = (androidx.appcompat.view.f) this.b;
        ((HashSet) fVar2.f369c).add(file);
        if (z) {
            return;
        }
        ((AtomicBoolean) fVar2.f370d).set(false);
    }

    @Override // com.google.android.exoplayer2.text.f
    public int w() {
        return 1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void x(Bundle bundle, FragmentActivity fragmentActivity) throws JSONException {
        bundle.getClass();
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.p(this, 23), 7);
        if (!bundle.containsKey("moe_action")) {
            bundle.putBoolean("moe_isDefaultAction", true);
            l.b(tVar).k(bundle, fragmentActivity);
            return;
        }
        JSONArray jSONArrayO = d0.o(bundle);
        com.google.android.gms.dynamic.d dVar = new com.google.android.gms.dynamic.d(tVar, 10);
        w wVar = new w(22);
        int length = jSONArrayO.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject = jSONArrayO.getJSONObject(i2);
            jSONObject.getClass();
            com.moengage.pushbase.model.action.a aVarG = wVar.g(jSONObject);
            if (aVarG != null) {
                String str = aVarG.f24738a;
                com.moengage.core.internal.model.t tVar2 = (com.moengage.core.internal.model.t) dVar.b;
                try {
                    if (!StringsKt.T(str)) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.action.a(dVar, aVarG, 0), 7);
                        switch (str.hashCode()) {
                            case -1349088399:
                                if (str.equals(ComposeSessionReplayConstants.Modes.CUSTOM)) {
                                    Context applicationContext = fragmentActivity.getApplicationContext();
                                    applicationContext.getClass();
                                    dVar.g(applicationContext, aVarG);
                                } else {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.p(dVar, 15), 7);
                                }
                                break;
                            case -897610266:
                                if (str.equals("snooze")) {
                                    dVar.v(fragmentActivity, aVarG);
                                } else {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.p(dVar, 15), 7);
                                }
                                break;
                            case -717304697:
                                if (str.equals("remindLater")) {
                                    dVar.r(fragmentActivity, aVarG);
                                } else {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.p(dVar, 15), 7);
                                }
                                break;
                            case 3045982:
                                if (str.equals("call")) {
                                    dVar.a(fragmentActivity, aVarG);
                                } else {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.p(dVar, 15), 7);
                                }
                                break;
                            case 3059573:
                                if (str.equals("copy")) {
                                    Context applicationContext2 = fragmentActivity.getApplicationContext();
                                    applicationContext2.getClass();
                                    dVar.d(applicationContext2, aVarG);
                                } else {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.p(dVar, 15), 7);
                                }
                                break;
                            case 109400031:
                                if (str.equals(FirebaseAnalytics.Event.SHARE)) {
                                    dVar.t(fragmentActivity, aVarG);
                                } else {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.p(dVar, 15), 7);
                                }
                                break;
                            case 110621003:
                                if (str.equals("track")) {
                                    Context applicationContext3 = fragmentActivity.getApplicationContext();
                                    applicationContext3.getClass();
                                    dVar.z(applicationContext3, aVarG);
                                } else {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.p(dVar, 15), 7);
                                }
                                break;
                            case 1671672458:
                                if (str.equals("dismiss")) {
                                    Context applicationContext4 = fragmentActivity.getApplicationContext();
                                    applicationContext4.getClass();
                                    dVar.k(applicationContext4, aVarG);
                                } else {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.p(dVar, 15), 7);
                                }
                                break;
                            case 2102494577:
                                if (str.equals("navigate")) {
                                    dVar.l(fragmentActivity, aVarG);
                                } else {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.p(dVar, 15), 7);
                                }
                                break;
                            default:
                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.p(dVar, 15), 7);
                                break;
                        }
                    }
                } catch (Exception e2) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 1, e2, null, new com.moengage.pushbase.internal.p(dVar, 18), 4);
                }
            }
        }
    }

    public void y() {
        in.swiggy.android.commonsui.view.confetti.b bVar = (in.swiggy.android.commonsui.view.confetti.b) this.b;
        bVar.f32777j = 100;
        ValueAnimator valueAnimator = bVar.f32775h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        bVar.f32776i = 0L;
        Iterator it = bVar.f32774g.iterator();
        while (it.hasNext()) {
            bVar.f32773f.add((in.swiggy.android.commonsui.view.confetti.a) it.next());
            it.remove();
        }
        ConfettiView confettiView = bVar.f32772e;
        ViewParent parent = confettiView.getParent();
        ViewGroup viewGroup = bVar.f32771d;
        if (parent == null) {
            viewGroup.addView(confettiView);
        } else if (parent != viewGroup) {
            ((ViewGroup) parent).removeView(confettiView);
            viewGroup.addView(confettiView);
        }
        confettiView.b = false;
        bVar.a(bVar.f32777j, 0L);
        ValueAnimator duration = ValueAnimator.ofInt(0).setDuration(Long.MAX_VALUE);
        bVar.f32775h = duration;
        duration.addUpdateListener(new androidx.recyclerview.widget.w(bVar, 9));
        bVar.f32775h.start();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cc A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #1 {all -> 0x00a4, blocks: (B:8:0x001f, B:10:0x0042, B:13:0x004c, B:16:0x008b, B:18:0x0091, B:21:0x00a7, B:23:0x00ad, B:25:0x00b1, B:28:0x00b9, B:29:0x00cc, B:12:0x0048), top: B:50:0x001f }] */
    public void z(FragmentActivity fragmentActivity) {
        Bundle extras;
        Intent intent = fragmentActivity.getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        Context applicationContext = fragmentActivity.getApplicationContext();
        applicationContext.getClass();
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        int i2 = 1;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.p(this, 24), 7);
            com.moengage.pushbase.model.d dVarI = new com.moengage.pushbase.internal.d(tVar, 1).i(extras);
            String str = (String) dVarI.f24753a;
            String strU = dVarI.f24762j.f24733l;
            if (strU == null || StringsKt.T(strU)) {
                strU = d0.u(str);
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.a(this, dVarI, 8), 7);
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.b(this, dVarI, strU), 7);
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.b(i2, this, dVarI), 7);
            if (!StringsKt.T(strU)) {
                if (!dVarI.f24762j.f24727f) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.p(this, 25), 7);
                } else if (d0.A(dVarI, tVar)) {
                    RichNotificationHandlerImpl richNotificationHandlerImpl = com.moengage.pushbase.internal.richnotification.a.f24722a;
                    if (richNotificationHandlerImpl != null ? richNotificationHandlerImpl.isTemplateSupported(applicationContext, dVarI, tVar) : false) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.p(this, 26), 7);
                    } else {
                        d0.H(applicationContext, strU);
                        com.moengage.pushbase.internal.richnotification.a.a(applicationContext, extras, tVar);
                    }
                } else {
                    d0.H(applicationContext, strU);
                    com.moengage.pushbase.internal.richnotification.a.a(applicationContext, extras, tVar);
                }
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushbase.internal.p(this, 24), 4);
        }
        com.moengage.pushbase.internal.o oVar = com.moengage.pushbase.internal.o.f24705a;
        if (oVar == null) {
            synchronized (com.moengage.pushbase.internal.o.class) {
                try {
                    oVar = com.moengage.pushbase.internal.o.f24705a;
                    if (oVar == null) {
                        oVar = new com.moengage.pushbase.internal.o();
                    }
                    com.moengage.pushbase.internal.o.f24705a = oVar;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        Context applicationContext2 = fragmentActivity.getApplicationContext();
        applicationContext2.getClass();
        com.moengage.core.internal.model.t tVar2 = (com.moengage.core.internal.model.t) this.b;
        Intent intent2 = fragmentActivity.getIntent();
        intent2.getClass();
        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.i(oVar, 28), 7);
        tVar2.c().e(new com.moengage.core.internal.executor.e("PUSH_BASE_LOG_NOTIFICATION_CLICK_TASK", false, new com.moengage.pushbase.activities.d(3, tVar2, applicationContext2, intent2)));
        Context applicationContext3 = fragmentActivity.getApplicationContext();
        applicationContext3.getClass();
        d0.m(applicationContext3, (com.moengage.core.internal.model.t) this.b, extras, true);
    }

    @Override // com.google.android.play.core.splitinstall.internal.n
    /* JADX INFO: renamed from: zza */
    public Object mo238zza() {
        return ((com.amazon.android.apay.commonlibrary.browsinglib.browsing.c) this.b).f14618a;
    }

    public /* synthetic */ c(Object obj, int i2) {
        this.f19121a = i2;
        this.b = obj;
    }

    public c(com.google.android.gms.common.internal.f fVar) {
        this.f19121a = 3;
        Objects.requireNonNull(fVar);
        this.b = fVar;
    }

    public c(com.google.android.gms.dynamic.a aVar) {
        this.f19121a = 4;
        com.google.android.gms.common.internal.c0.i(aVar);
        this.b = aVar;
    }

    public c(SharedPreferences sharedPreferences) {
        this.f19121a = 19;
        sharedPreferences.getClass();
        this.b = sharedPreferences;
    }

    public c(AlternativeSelectionFragment alternativeSelectionFragment) {
        this.f19121a = 26;
        alternativeSelectionFragment.getClass();
        this.b = alternativeSelectionFragment;
    }

    public /* synthetic */ c(int i2) {
        this.f19121a = i2;
    }

    @Override // com.amazon.identity.auth.device.authorization.api.AuthorizationListener, com.amazon.identity.auth.device.api.CancellableListener
    public void onCancel(Bundle bundle) {
        int i2 = ThirdPartyAuthorizationHelper.f14750c;
        AuthorizationListener authorizationListener = (AuthorizationListener) this.b;
        if (authorizationListener != null) {
            authorizationListener.onCancel(bundle);
        }
    }

    @Override // rx.e
    public void d() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.identity.auth.device.authorization.api.AuthorizationListener, com.amazon.identity.auth.device.shared.APIListener, com.amazon.identity.auth.device.api.Listener
    public void onError(AuthError authError) {
        int i2 = ThirdPartyAuthorizationHelper.f14750c;
        authError.getMessage();
        AuthorizationListener authorizationListener = (AuthorizationListener) this.b;
        if (authorizationListener != null) {
            authorizationListener.onError(authError);
        }
    }
}
