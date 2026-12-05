package androidx.activity;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Pair;
import androidx.compose.ui.platform.d3;
import androidx.lifecycle.Lifecycle;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import com.amazonaws.waf.mobilesdk.token.WAFTokenProvider;
import com.amazonaws.waf.mobilesdk.token.WAFTokenResultCallback;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.AppEventsLogger$FlushBehavior;
import com.facebook.appevents.FlushReason;
import com.facebook.appevents.internal.AppEventsLoggerUtility$GraphAPIActivityType;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.moengage.campaigns.core.internal.CampaignsCoreHandlerImpl;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.UxVersion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f158a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f159c;

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.f158a = i2;
        this.b = obj;
        this.f159c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.play.core.integrity.d dVar;
        final int i2 = 2;
        int i3 = 4;
        final int i4 = 1;
        final int i5 = 0;
        switch (this.f158a) {
            case 0:
                ComponentActivity componentActivity = (ComponentActivity) this.b;
                i0 i0Var = (i0) this.f159c;
                int i6 = ComponentActivity.f114h;
                componentActivity.getLifecycle().addObserver(new f(i5, i0Var, componentActivity));
                return;
            case 1:
                d3 d3Var = (d3) this.b;
                Lifecycle lifecycle = (Lifecycle) this.f159c;
                if (d3Var.f8025c) {
                    return;
                }
                d3Var.f8026d = lifecycle;
                lifecycle.addObserver(d3Var);
                return;
            case 2:
                ((in.swiggy.android.feature.logout.a) this.b).P((Typeface) this.f159c);
                return;
            case 3:
                ((androidx.work.impl.model.m) ((androidx.work.impl.model.o) this.b).f12637c).o((androidx.work.impl.k) this.f159c, 3);
                return;
            case 4:
                List list = (List) this.b;
                androidx.work.impl.constraints.trackers.e eVar = (androidx.work.impl.constraints.trackers.e) this.f159c;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((androidx.work.impl.constraints.controllers.a) it.next()).a(eVar.f12561e);
                }
                return;
            case 5:
                RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) this.b;
                com.google.common.util.concurrent.j jVar = (com.google.common.util.concurrent.j) this.f159c;
                String str = RemoteWorkManagerClient.f12849j;
                try {
                    jVar.get();
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    remoteWorkManagerClient.d();
                    return;
                }
            case 6:
                ((WAFTokenProvider) this.b).valueOf((WAFTokenResultCallback) this.f159c);
                return;
            case 7:
                Context context = (Context) this.b;
                String str2 = (String) this.f159c;
                com.facebook.k kVar = com.facebook.k.f16347a;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(kVar)) {
                    return;
                }
                try {
                    com.facebook.internal.c cVarV = com.facebook.appevents.c.v(context);
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                    String strConcat = str2.concat("ping");
                    long j2 = sharedPreferences.getLong(strConcat, 0L);
                    try {
                        JSONObject jSONObjectA = com.facebook.appevents.internal.f.a(AppEventsLoggerUtility$GraphAPIActivityType.MOBILE_INSTALL_EVENT, cVarV, com.google.android.play.core.appupdate.b.W(context), com.facebook.k.e(context), context);
                        String str3 = com.facebook.appevents.g.f16031c;
                        String strX = com.moengage.pushbase.a.x();
                        if (strX != null) {
                            jSONObjectA.put("install_referrer", strX);
                        }
                        String str4 = String.format("%s/activities", Arrays.copyOf(new Object[]{str2}, 1));
                        com.facebook.k.n.getClass();
                        String str5 = com.facebook.p.f16375j;
                        com.facebook.p pVarM = com.moengage.pushbase.a.M(null, str4, jSONObjectA, null);
                        if (j2 == 0 && pVarM.c().f16396c == null) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putLong(strConcat, System.currentTimeMillis());
                            editorEdit.apply();
                            com.moengage.pushbase.a aVar = com.facebook.internal.r.f16328d;
                            com.moengage.pushbase.a.I(LoggingBehavior.APP_EVENTS, "com.facebook.k", "MOBILE_APP_INSTALL has been logged");
                            return;
                        }
                        return;
                    } catch (JSONException e2) {
                        throw new FacebookException("An error occurred while publishing install.", e2);
                    }
                } catch (Exception unused2) {
                    return;
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, kVar);
                    return;
                }
            case 8:
                ArrayList<Pair> arrayList = (ArrayList) this.b;
                com.facebook.r rVar = (com.facebook.r) this.f159c;
                rVar.getClass();
                for (Pair pair : arrayList) {
                    com.facebook.m mVar = (com.facebook.m) pair.first;
                    Object obj = pair.second;
                    obj.getClass();
                    mVar.a((com.facebook.s) obj);
                }
                Iterator it2 = rVar.f16393d.iterator();
                while (it2.hasNext()) {
                    ((com.facebook.e) it2.next()).a(rVar);
                }
                return;
            case 9:
                AccessTokenAppIdPair accessTokenAppIdPair = (AccessTokenAppIdPair) this.b;
                AppEvent appEvent = (AppEvent) this.f159c;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.e.class)) {
                    return;
                }
                try {
                    accessTokenAppIdPair.getClass();
                    com.bumptech.glide.load.model.y yVar = com.facebook.appevents.e.f16022a;
                    synchronized (yVar) {
                        com.facebook.appevents.m mVarC = yVar.c(accessTokenAppIdPair);
                        if (mVarC != null) {
                            mVarC.a(appEvent);
                        }
                        break;
                    }
                    String str6 = com.facebook.appevents.g.f16031c;
                    if (com.moengage.pushbase.a.w() != AppEventsLogger$FlushBehavior.EXPLICIT_ONLY && com.facebook.appevents.e.f16022a.b() > 100) {
                        com.facebook.appevents.e.d(FlushReason.EVENT_THRESHOLD);
                        return;
                    } else {
                        if (com.facebook.appevents.e.f16023c == null) {
                            com.facebook.appevents.e.f16023c = com.facebook.appevents.e.b.schedule(com.facebook.appevents.e.f16024d, 15L, TimeUnit.SECONDS);
                            return;
                        }
                        return;
                    }
                } catch (Throwable th2) {
                    com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.e.class);
                    return;
                }
            case 10:
                AccessTokenAppIdPair accessTokenAppIdPair2 = (AccessTokenAppIdPair) this.b;
                com.facebook.appevents.m mVar2 = (com.facebook.appevents.m) this.f159c;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.e.class)) {
                    return;
                }
                try {
                    com.facebook.appevents.f.M(accessTokenAppIdPair2, mVar2);
                    return;
                } catch (Throwable th3) {
                    com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.appevents.e.class);
                    return;
                }
            case 11:
                Context context2 = (Context) this.b;
                com.facebook.appevents.g gVar = (com.facebook.appevents.g) this.f159c;
                Bundle bundle = new Bundle();
                String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", "com.android.vending.billing.IInAppBillingService"};
                String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
                int i7 = 0;
                for (int i8 = 0; i8 < 11; i8++) {
                    String str7 = strArr[i8];
                    String str8 = strArr2[i8];
                    try {
                        Class.forName(str7);
                        bundle.putInt(str8, 1);
                        i7 |= 1 << i8;
                    } catch (ClassNotFoundException unused3) {
                    }
                }
                SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
                if (sharedPreferences2.getInt("kitsBitmask", 0) != i7) {
                    sharedPreferences2.edit().putInt("kitsBitmask", i7).apply();
                    gVar.g(bundle, "fb_sdk_initialize");
                    return;
                }
                return;
            case 12:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.b;
                JobParameters jobParameters = (JobParameters) this.f159c;
                int i9 = JobInfoSchedulerService.f16784a;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 13:
                ((UserMetadata) this.b).lambda$updateRolloutsState$1((List) this.f159c);
                return;
            case 14:
                final com.moengage.campaigns.core.internal.ulink.g gVar2 = (com.moengage.campaigns.core.internal.ulink.g) this.b;
                Context context3 = (Context) this.f159c;
                com.moengage.core.internal.model.t tVar = gVar2.f23916a;
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.analytics.internal.d(gVar2, 23), 7);
                    com.google.android.play.core.integrity.d dVar2 = com.moengage.campaigns.core.internal.repository.b.f23898d;
                    com.moengage.campaigns.core.internal.repository.b bVarR = com.moengage.firebase.a.r(context3, tVar);
                    androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p pVarA = com.moengage.core.internal.global.a.a(context3);
                    for (ArrayList<com.moengage.campaigns.core.internal.model.ulink.g> arrayListC = bVarR.c(); !arrayListC.isEmpty(); arrayListC = bVarR.c()) {
                        for (final com.moengage.campaigns.core.internal.model.ulink.g gVar3 : arrayListC) {
                            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0(gVar2, gVar3, i5) { // from class: com.moengage.campaigns.core.internal.ulink.a

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final /* synthetic */ int f23908a;
                                public final /* synthetic */ com.moengage.campaigns.core.internal.model.ulink.g b;

                                {
                                    this.f23908a = i5;
                                    this.b = gVar3;
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i10 = this.f23908a;
                                    com.moengage.campaigns.core.internal.model.ulink.g gVar4 = this.b;
                                    switch (i10) {
                                        case 0:
                                            return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler syncUniversalLinkClicksSynchronously(): " + gVar4.b() + " syncing";
                                        case 1:
                                            return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler syncUniversalLinkClicksSynchronously(): " + gVar4.b() + " synced";
                                        default:
                                            return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler syncUniversalLinkClicksSynchronously(): " + gVar4.b() + " syncing failed,  skipping remaining click data";
                                    }
                                }
                            }, 7);
                            com.moengage.core.internal.rest.g gVarD = bVarR.d(gVar3, pVarA);
                            if (gVarD instanceof com.moengage.core.internal.rest.o) {
                                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0(gVar2, gVar3, i4) { // from class: com.moengage.campaigns.core.internal.ulink.a

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final /* synthetic */ int f23908a;
                                    public final /* synthetic */ com.moengage.campaigns.core.internal.model.ulink.g b;

                                    {
                                        this.f23908a = i4;
                                        this.b = gVar3;
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i10 = this.f23908a;
                                        com.moengage.campaigns.core.internal.model.ulink.g gVar4 = this.b;
                                        switch (i10) {
                                            case 0:
                                                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler syncUniversalLinkClicksSynchronously(): " + gVar4.b() + " syncing";
                                            case 1:
                                                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler syncUniversalLinkClicksSynchronously(): " + gVar4.b() + " synced";
                                            default:
                                                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler syncUniversalLinkClicksSynchronously(): " + gVar4.b() + " syncing failed,  skipping remaining click data";
                                        }
                                    }
                                }, 7);
                                bVarR.b(gVar3.e());
                            } else if (gVarD instanceof com.moengage.core.internal.rest.l) {
                                gVar2.c(context3, gVar3, ((com.moengage.core.internal.rest.l) gVarD).b);
                                com.moengage.core.internal.logger.g.a(tVar.a(), 2, null, null, new Function0(gVar2, gVar3, i2) { // from class: com.moengage.campaigns.core.internal.ulink.a

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final /* synthetic */ int f23908a;
                                    public final /* synthetic */ com.moengage.campaigns.core.internal.model.ulink.g b;

                                    {
                                        this.f23908a = i2;
                                        this.b = gVar3;
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i10 = this.f23908a;
                                        com.moengage.campaigns.core.internal.model.ulink.g gVar4 = this.b;
                                        switch (i10) {
                                            case 0:
                                                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler syncUniversalLinkClicksSynchronously(): " + gVar4.b() + " syncing";
                                            case 1:
                                                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler syncUniversalLinkClicksSynchronously(): " + gVar4.b() + " synced";
                                            default:
                                                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler syncUniversalLinkClicksSynchronously(): " + gVar4.b() + " syncing failed,  skipping remaining click data";
                                        }
                                    }
                                }, 6);
                                return;
                            }
                        }
                    }
                    return;
                } catch (Throwable th4) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th4, null, new com.moengage.analytics.internal.d(gVar2, 24), 4);
                    return;
                }
            case 15:
                com.moengage.core.internal.featureusage.c cVar = (com.moengage.core.internal.featureusage.c) this.b;
                Map map = (Map) this.f159c;
                com.moengage.core.internal.model.t tVar2 = cVar.f24107a;
                LinkedHashMap linkedHashMap = cVar.f24108c;
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.l(i3, cVar, map), 7);
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        String str9 = (String) entry.getKey();
                        String str10 = (String) entry.getValue();
                        if (!Intrinsics.e(linkedHashMap.get(str9), str10)) {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 4, null, null, new com.moengage.core.internal.featureusage.b(i5, cVar, str9, str10), 6);
                            linkedHashMap.put(str9, str10);
                            cVar.f24109d = true;
                        }
                    }
                    return;
                } catch (Throwable th5) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th5, null, new com.moengage.core.internal.featureusage.a(cVar, i4), 4);
                    return;
                }
            case 16:
                Intent intent = (Intent) this.b;
                com.moengage.core.internal.lifecycle.a aVar2 = (com.moengage.core.internal.lifecycle.a) this.f159c;
                com.moengage.core.internal.model.t tVar3 = aVar2.f24154a;
                try {
                    com.moengage.core.internal.model.meta.a aVar3 = new com.moengage.core.internal.model.meta.a(intent.getData(), intent.getExtras());
                    Lazy lazy = com.moengage.core.internal.campaignscore.b.f23999a;
                    Context context4 = aVar2.b;
                    context4.getClass();
                    tVar3.getClass();
                    com.moengage.core.internal.logger.g.a(tVar3.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(i2), 7);
                    CampaignsCoreHandlerImpl campaignsCoreHandlerImpl = (CampaignsCoreHandlerImpl) com.moengage.core.internal.campaignscore.b.f23999a.getF87262a();
                    if (campaignsCoreHandlerImpl != null) {
                        campaignsCoreHandlerImpl.handleIntent(context4, tVar3, aVar3);
                        return;
                    }
                    return;
                } catch (Throwable th6) {
                    com.moengage.core.internal.logger.g.a(tVar3.a(), 1, th6, null, new com.moengage.core.internal.initialisation.g(aVar2, 17), 4);
                    return;
                }
            case 17:
                com.moengage.core.internal.utils.b bVar = (com.moengage.core.internal.utils.b) this.b;
                com.moengage.core.internal.system.a aVar4 = (com.moengage.core.internal.system.a) this.f159c;
                try {
                    Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.c(aVar4, bVar), 7);
                    bVar.invoke();
                    return;
                } catch (Throwable th7) {
                    Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, th7, null, new com.moengage.core.internal.storage.c(aVar4, 9), 4);
                    return;
                }
            case 18:
                NewRelic.lambda$setUserId$0((AnalyticsControllerImpl) this.b, (String) this.f159c);
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                HomeActivity homeActivity = (HomeActivity) this.b;
                in.swiggy.android.nux.loginsignup.notificationpermission.nuxPermissionPopup.d dVar3 = (in.swiggy.android.nux.loginsignup.notificationpermission.nuxPermissionPopup.d) this.f159c;
                int i10 = HomeActivity.r2;
                boolean zG0 = com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) homeActivity.f1().get())).a());
                in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT4 = homeActivity.v1().T4();
                i4 = (!c0VarT4.v.b || c0VarT4.T3() == null) ? 0 : 1;
                boolean z = homeActivity.D1().getBoolean("show_notification_permission_popup_on_home", false);
                if (dVar3 == null || !zG0 || !z || (dVar = homeActivity.b2) == null) {
                    return;
                }
                in.swiggy.android.discovery.datamanager.c cVar2 = (in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) dVar.f22678a);
                if (!cVar2.q() && cVar2.j().f().length() > 0) {
                    UxVersion uxVersion = UxVersion.UX_VERSION_INVALID;
                    if (Boolean.valueOf(homeActivity.v1().s.b).equals(Boolean.TRUE) && homeActivity.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED) && i4 != 0) {
                        SharedPreferences.Editor editorEdit2 = homeActivity.D1().edit();
                        editorEdit2.remove("show_notification_permission_popup_on_home");
                        editorEdit2.apply();
                        dVar3.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                ((kotlinx.coroutines.m) this.b).E((kotlinx.coroutines.android.d) this.f159c, Unit.f87273a);
                return;
        }
    }
}
