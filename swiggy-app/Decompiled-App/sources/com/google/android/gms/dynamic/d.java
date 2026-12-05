package com.google.android.gms.dynamic;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.core.view.k2;
import androidx.core.view.x;
import androidx.core.view.x0;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.i;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.play.core.splitinstall.internal.n;
import com.google.net.cronet.okhttptransport.m;
import com.google.net.cronet.okhttptransport.q;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.activities.PushClickDialogTracker;
import com.moengage.pushbase.internal.MoEPushReceiver;
import com.moengage.pushbase.internal.fragments.LaterDialogFragment;
import com.moengage.pushbase.internal.l;
import com.moengage.pushbase.internal.p;
import com.moengage.pushbase.model.action.NavigationAction;
import com.moengage.pushbase.model.action.j;
import com.moengage.pushbase.model.action.k;
import com.moengage.pushbase.push.PushMessageListener;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import com.wibmo.threeds2.sdk.event.ACSPageEvents;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.SettingsUpdateActivity;
import in.swiggy.android.commonapp.databinding.f4;
import in.swiggy.android.commonapp.databinding.m6;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.menu.header.p0;
import in.swiggy.android.mvvm.viewmodels.f0;
import in.swiggy.android.searchpagecommons.o;
import in.swiggy.dls.componentkit.ratingbar.CustomRatingBar;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements x, com.google.android.material.resources.a, n, com.google.maps.android.compose.b, com.google.common.util.concurrent.g, in.swiggy.android.commonsui.ui.fragment.f, i, in.swiggy.android.customisationsheets.sheets.ui.c, in.swiggy.android.dls.imageloading.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20921a;
    public Object b;

    public d(byte b, int i2) {
        this.f20921a = i2;
        switch (i2) {
            case 17:
                break;
            case 26:
                this.b = new in.swiggy.dls.componentkit.tabs.b(200L);
                break;
            default:
                this.b = new HashSet();
                break;
        }
    }

    public static void u(ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet, FragmentManager fragmentManager) {
        itemQuantityHalfCardBottomSheet.y1 = itemQuantityHalfCardBottomSheet.y1;
        in.swiggy.android.dodineoutwidgets.di.a.M(itemQuantityHalfCardBottomSheet, fragmentManager, "ItemQuantityHalfCardBottomSheet", false);
    }

    public HashMap A(Collection collection) {
        Set setUnmodifiableSet;
        HashMap map = new HashMap();
        Map map2 = (Map) this.b;
        for (String str : map2.keySet()) {
            if (map2.containsKey(str)) {
                HashSet hashSet = new HashSet();
                for (Map.Entry entry : ((Map) map2.get(str)).entrySet()) {
                    if (collection.contains(entry.getKey())) {
                        hashSet.add((String) entry.getValue());
                    }
                }
                setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            } else {
                setUnmodifiableSet = Collections.EMPTY_SET;
            }
            map.put(str, setUnmodifiableSet);
        }
        return map;
    }

    public synchronized void B(Object obj) {
        Iterator it = ((HashSet) this.b).iterator();
        while (it.hasNext()) {
            ((com.google.android.play.core.listener.a) it.next()).a(obj);
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        switch (this.f20921a) {
            case 22:
                ((ImageCard) this.b).setDrawable(null);
                break;
            default:
                in.swiggy.android.foodcart.partialcart.a aVar = (in.swiggy.android.foodcart.partialcart.a) this.b;
                if (aVar.f51165l) {
                    aVar.f51163j.invoke();
                }
                break;
        }
    }

    public void a(FragmentActivity fragmentActivity, com.moengage.pushbase.model.action.a aVar) {
        boolean z = aVar instanceof com.moengage.pushbase.model.action.b;
        t tVar = (t) this.b;
        if (!z) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new p(this, 21), 6);
            return;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.a(this, aVar, 9), 7);
        String str = ((com.moengage.pushbase.model.action.b) aVar).f24739c;
        if (StringsKt.T(str)) {
            return;
        }
        if (!StringsKt.T(str)) {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                if (PhoneNumberUtils.isDialable(str.charAt(i2))) {
                }
            }
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(Uri.parse("tel:" + Uri.encode(str)));
            fragmentActivity.startActivity(intent);
            return;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new p(this, 22), 6);
    }

    @Override // androidx.databinding.i
    public void b() {
        ObservableField observableField;
        MutableLiveData mutableLiveData;
        switch (this.f20921a) {
            case 14:
                in.swiggy.android.clusterwidget.databinding.i iVar = (in.swiggy.android.clusterwidget.databinding.i) this.b;
                float rating = ((CustomRatingBar) iVar.A).getRating();
                in.swiggy.android.feature.rating.viewmodel.b bVar = (in.swiggy.android.feature.rating.viewmodel.b) iVar.C;
                if (bVar != null) {
                    bVar.f50006l.f(rating);
                }
                break;
            case 15:
                f4 f4Var = (f4) this.b;
                String strS = com.bumptech.glide.d.S(f4Var.y);
                o oVar = f4Var.H;
                if (oVar != null && (observableField = oVar.V) != null) {
                    observableField.f(strS);
                    break;
                }
                break;
            case 16:
                m6 m6Var = (m6) this.b;
                String strS2 = com.bumptech.glide.d.S(m6Var.I);
                f0 f0Var = m6Var.H;
                if (f0Var != null && (mutableLiveData = f0Var.q) != null) {
                    mutableLiveData.setValue(strS2);
                    break;
                }
                break;
            case 21:
                c0 c0Var = (c0) this.b;
                c0Var.b2 = true;
                c0Var.f2.f(0);
                c0Var.W2.f(c0Var.e4().length() > 0);
                c0Var.W1.f(new in.swiggy.android.dish.dishviewmodels.g(c0Var.e4(), c0Var.e4().length() > 0, c0Var.m4()));
                break;
            default:
                p0 p0Var = (p0) this.b;
                ObservableInt observableInt = p0Var.f55974g;
                if (observableInt.b == 1) {
                    observableInt.f(0);
                    p0Var.a().d(p0Var.a().i("menu", "click-rnr-widget-read-more", p0Var.f55969a.mId, "", p0Var.b(), p0Var.b));
                }
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        SettingsUpdateActivity settingsUpdateActivity = (SettingsUpdateActivity) this.b;
        if (settingsUpdateActivity.D) {
            int i2 = HomeActivity.r2;
            Intent intent = new Intent(settingsUpdateActivity, (Class<?>) HomeActivity.class);
            intent.putExtra("restartHome", true);
            intent.addFlags(67108864);
            settingsUpdateActivity.startActivity(intent);
        }
        settingsUpdateActivity.finish();
    }

    public void d(Context context, com.moengage.pushbase.model.action.a aVar) {
        boolean z = aVar instanceof com.moengage.pushbase.model.action.c;
        t tVar = (t) this.b;
        if (!z) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new p(this, 19), 6);
            return;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.a(this, aVar, 7), 7);
        String str = ((com.moengage.pushbase.model.action.c) aVar).f24740c;
        context.getClass();
        str.getClass();
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("coupon code", str));
        if (StringsKt.T("")) {
            return;
        }
        Toast.makeText(context, "", 0).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void g(Context context, com.moengage.pushbase.model.action.a aVar) {
        boolean z = aVar instanceof com.moengage.pushbase.model.action.e;
        t tVar = (t) this.b;
        if (!z) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new p(this, 16), 6);
            return;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.a(this, aVar, 5), 7);
        int i2 = 0;
        Object[] objArr = 0;
        if (com.moengage.pushbase.a.b == null) {
            synchronized (com.moengage.pushbase.a.class) {
                try {
                    com.moengage.pushbase.a aVar2 = com.moengage.pushbase.a.b;
                    if (aVar2 == null) {
                        aVar2 = new com.moengage.pushbase.a(i2);
                    }
                    com.moengage.pushbase.a.b = aVar2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        PushMessageListener pushMessageListener = l.a((t) this.b).f24717a;
        String str = ((com.moengage.pushbase.model.action.e) aVar).f24742c;
        pushMessageListener.getClass();
        context.getClass();
        str.getClass();
        com.moengage.core.internal.logger.g.a(pushMessageListener.f24769a.a(), 0, null, null, new com.moengage.pushbase.internal.action.b(pushMessageListener, str, objArr == true ? 1 : 0, 4), 7);
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) this.b;
        WeakHashMap weakHashMap = x0.f10008a;
        k2 k2Var2 = collapsingToolbarLayout.getFitsSystemWindows() ? k2Var : null;
        if (!Objects.equals(collapsingToolbarLayout.y, k2Var2)) {
            collapsingToolbarLayout.y = k2Var2;
            collapsingToolbarLayout.requestLayout();
        }
        return k2Var.f9964a.c();
    }

    @Override // com.google.android.material.resources.a
    public void i(Typeface typeface) {
        ((CollapsingTextHelper) this.b).setCollapsedTypeface(typeface);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        switch (this.f20921a) {
            case 22:
                break;
            default:
                in.swiggy.android.foodcart.partialcart.a aVar = (in.swiggy.android.foodcart.partialcart.a) this.b;
                if (aVar.f51165l && aVar.f51158e.b) {
                    ImageView imageView = aVar.b;
                    imageView.clearAnimation();
                    imageView.animate().cancel();
                    imageView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    imageView.setVisibility(0);
                    imageView.animate().alpha(1.0f).setDuration(500L).start();
                    break;
                }
                break;
        }
    }

    public void k(Context context, com.moengage.pushbase.model.action.a aVar) {
        boolean z = aVar instanceof com.moengage.pushbase.model.action.f;
        t tVar = (t) this.b;
        if (!z) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new p(this, 20), 6);
            return;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.a(this, aVar, 8), 7);
        Object systemService = context.getSystemService("notification");
        systemService.getClass();
        ((NotificationManager) systemService).cancel(null, 17987);
    }

    public void l(FragmentActivity fragmentActivity, com.moengage.pushbase.model.action.a aVar) {
        boolean z = aVar instanceof com.moengage.pushbase.model.action.g;
        t tVar = (t) this.b;
        if (!z) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new p(this, 12), 6);
            return;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.a(this, aVar, 2), 7);
        Bundle bundle = new Bundle();
        com.moengage.pushbase.model.action.g gVar = (com.moengage.pushbase.model.action.g) aVar;
        bundle.putParcelable("moe_navAction", new NavigationAction(gVar.f24745e, aVar.f24738a, gVar.f24743c, gVar.f24744d));
        bundle.putBoolean("moe_isDefaultAction", false);
        l.b(tVar).k(bundle, fragmentActivity);
    }

    public void m(io.ktor.client.plugins.api.c cVar) {
        com.google.android.gms.maps.l lVar = (com.google.android.gms.maps.l) this.b;
        lVar.f21193a = cVar;
        Iterator it = ((LinkedList) lVar.f21194c).iterator();
        while (it.hasNext()) {
            ((g) it.next()).b();
        }
        ((LinkedList) lVar.f21194c).clear();
        lVar.b = null;
    }

    @Override // com.google.maps.android.compose.b
    public void n(com.google.android.gms.maps.g gVar) {
        if (gVar == null) {
            ((com.google.android.gms.maps.g) this.b).r();
        } else {
            defpackage.e.f("New GoogleMap unexpectedly set while an animation was still running");
        }
    }

    public void o(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        ((com.google.android.material.snackbar.l) this.b).b(0);
    }

    @Override // com.google.common.util.concurrent.g
    public void onFailure(Throwable th) {
        q qVar = ((m) this.b).b;
        qVar.f23492c.set(th);
        Pair pair = (Pair) qVar.f23491a.poll();
        if (pair != null) {
            ((com.google.common.util.concurrent.o) pair.second).s(th);
        }
    }

    public void q() {
        ((ChallengeNativeActivity) this.b).U1 = true;
        com.wibmo.threeds2.sdk.ui.a.w.f27232g.x(ACSPageEvents.OTP_AUTO_READ);
    }

    public void r(FragmentActivity fragmentActivity, com.moengage.pushbase.model.action.a aVar) {
        Bundle extras;
        boolean z = aVar instanceof com.moengage.pushbase.model.action.h;
        t tVar = (t) this.b;
        if (!z) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new p(this, 14), 6);
            return;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.a(this, aVar, 4), 7);
        Intent intent = fragmentActivity.getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        JSONObject jSONObject = aVar.b;
        extras.putString("remindLater", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        LaterDialogFragment laterDialogFragment = new LaterDialogFragment();
        laterDialogFragment.setItemSelected((PushClickDialogTracker) fragmentActivity);
        laterDialogFragment.setArguments(extras);
        laterDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "laterDialog");
    }

    public void s(String str) {
        ChallengeNativeActivity challengeNativeActivity = (ChallengeNativeActivity) this.b;
        if (challengeNativeActivity.a2) {
            challengeNativeActivity.G.setText(str);
        } else {
            challengeNativeActivity.F.setText(str);
        }
    }

    public void t(FragmentActivity fragmentActivity, com.moengage.pushbase.model.action.a aVar) {
        boolean z = aVar instanceof com.moengage.pushbase.model.action.i;
        t tVar = (t) this.b;
        if (!z) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new p(this, 17), 6);
            return;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.a(this, aVar, 6), 7);
        String str = ((com.moengage.pushbase.model.action.i) aVar).f24748c;
        str.getClass();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        fragmentActivity.startActivity(Intent.createChooser(intent, "Share via"));
    }

    public void v(FragmentActivity fragmentActivity, com.moengage.pushbase.model.action.a aVar) {
        Bundle extras;
        t tVar = (t) this.b;
        if (!(aVar instanceof j)) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new p(this, 13), 6);
            return;
        }
        Intent intent = fragmentActivity.getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        extras.putBoolean("moe_re_notify", true);
        extras.putString("moe_n_r_s", "moe_source_r_l_s");
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.a(this, aVar, 3), 7);
        Context applicationContext = fragmentActivity.getApplicationContext();
        int i2 = ((j) aVar).f24749c;
        if (i2 < 0 || i2 > 25) {
            return;
        }
        Intent intent2 = new Intent(applicationContext, (Class<?>) MoEPushReceiver.class);
        Bundle bundleB = com.moengage.core.internal.utils.d.b(extras);
        bundleB.remove("moe_action_id");
        bundleB.remove("moe_action");
        int iN = com.moengage.core.internal.utils.d.n();
        bundleB.putInt("snooze_alarm_id", iN);
        intent2.putExtras(bundleB);
        tVar.c().f(new com.moengage.pushbase.activities.d(6, fragmentActivity, this, bundleB));
        intent2.setAction("MOE_ACTION_SHOW_NOTIFICATION");
        Context applicationContext2 = fragmentActivity.getApplicationContext();
        applicationContext2.getClass();
        PendingIntent pendingIntentH = com.moengage.core.internal.utils.d.h(applicationContext2, iN, intent2);
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.q(this, intent2), 7);
        Calendar calendar = Calendar.getInstance();
        calendar.add(11, i2);
        applicationContext.getClass();
        ((AlarmManager) applicationContext.getSystemService("alarm")).set(0, calendar.getTimeInMillis(), pendingIntentH);
    }

    public Object w(kotlinx.coroutines.flow.g gVar, FragmentManager fragmentManager, kotlin.coroutines.d dVar) {
        Object objCollect = gVar.collect(new in.swiggy.android.imCart.halfcard.flashSale.a(this, fragmentManager, 0), dVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
    }

    public Object x(kotlinx.coroutines.flow.g gVar, FragmentManager fragmentManager, kotlin.coroutines.d dVar) {
        Object objCollect = gVar.collect(new in.swiggy.android.imCart.halfcard.flashSale.a(this, fragmentManager, 1), dVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
    }

    public Object y(kotlinx.coroutines.flow.g gVar, FragmentManager fragmentManager, kotlin.coroutines.d dVar) {
        Object objCollect = gVar.collect(new in.swiggy.android.imCart.halfcard.flashSale.a(this, fragmentManager, 2), dVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
    }

    public void z(Context context, com.moengage.pushbase.model.action.a aVar) {
        boolean z = aVar instanceof k;
        t tVar = (t) this.b;
        com.moengage.core.internal.model.j jVar = tVar.f24462a;
        if (!z) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new p(this, 10), 6);
            return;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.a(this, aVar, 1), 7);
        k kVar = (k) aVar;
        String str = kVar.f24752e;
        String str2 = kVar.f24751d;
        String str3 = kVar.f24750c;
        if (StringsKt.T(str3) || StringsKt.T(str)) {
            return;
        }
        if (!str3.equals(LoggingConstants.THREE_DS_EVENT)) {
            if (!str3.equals("userAttribute")) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new p(this, 11), 7);
                return;
            } else {
                if (str2 == null) {
                    return;
                }
                com.moengage.core.analytics.a.d(context, str, str2, jVar.f24344a, 16);
                return;
            }
        }
        androidx.compose.ui.graphics.layer.a aVar2 = new androidx.compose.ui.graphics.layer.a(2);
        if (str2 != null && !StringsKt.T(str2)) {
            aVar2.a(str2, "valueOf");
        }
        String str4 = jVar.f24344a;
        context.getClass();
        str4.getClass();
        t tVarB = com.moengage.core.internal.q.b(str4);
        if (tVarB == null) {
            return;
        }
        tVarB.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new androidx.work.impl.i(tVarB, context, str, aVar2, 2)));
    }

    @Override // com.google.android.play.core.splitinstall.internal.n
    /* JADX INFO: renamed from: zza */
    public Object mo238zza() {
        com.google.android.play.core.splitinstall.k kVar = (com.google.android.play.core.splitinstall.k) ((n) this.b).mo238zza();
        if (kVar != null) {
            return kVar;
        }
        com.google.gson.internal.c.s("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    private final void p() {
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
    }

    @Override // com.google.maps.android.compose.b
    public void f() {
    }

    @Override // com.google.common.util.concurrent.g
    public void onSuccess() {
    }

    public /* synthetic */ d(Object obj, int i2) {
        this.f20921a = i2;
        this.b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i2) {
        this((byte) 0, 26);
        this.f20921a = 26;
    }

    public d(in.swiggy.android.commonapp.navigator.e eVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar) {
        this.f20921a = 27;
        this.b = aVar;
    }

    public d(in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.tejas.feature.discovery.food.b bVar2) {
        this.f20921a = 20;
        bVar.getClass();
        bVar2.getClass();
        this.b = bVar2;
    }
}
