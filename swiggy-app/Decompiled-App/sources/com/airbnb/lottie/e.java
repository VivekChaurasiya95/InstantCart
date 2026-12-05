package com.airbnb.lottie;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import androidx.databinding.ObservableBoolean;
import com.amazon.android.apay.commonlibrary.commonlib.manager.PaymentMetaDataManager;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.android.apay.commonlibrary.commonlib.utils.MshopUtil;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AppsFlyerLib;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.juspay.airborne.ota.ReleaseConfig;
import in.juspay.airborne.ota.UpdateTask;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import in.swiggy.android.tejas.feature.orderdetails.PudoItemDetails;
import in.swiggy.android.web.utility.WebResourceMappingUtility$loadAssetsUrl$1$mappingType$1;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventStorage;
import in.swiggy.swiggylytics.core.impl.EventStorage;
import in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.store.EventTable;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14281a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14282c;

    public /* synthetic */ e(int i2, Object obj, Object obj2) {
        this.f14281a = i2;
        this.b = obj;
        this.f14282c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        Integer num;
        String strC;
        boolean z;
        int i2 = 2;
        boolean z2 = false;
        switch (this.f14281a) {
            case 0:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.b;
                String str = (String) this.f14282c;
                if (!lottieAnimationView.f13958j) {
                    return n.d(lottieAnimationView.getContext(), str, null);
                }
                Context context = lottieAnimationView.getContext();
                HashMap map = n.f14451a;
                return n.d(context, str, "asset_" + str);
            case 1:
                return PaymentMetaDataManager.a((PaymentMetaDataManager) this.b, (Activity) this.f14282c);
            case 2:
                androidx.browser.customtabs.d dVar = (androidx.browser.customtabs.d) this.b;
                com.amazon.android.apay.commonlibrary.commonlib.service.a aVar = (com.amazon.android.apay.commonlibrary.commonlib.service.a) this.f14282c;
                boolean z3 = dVar.b;
                Integer num2 = (Integer) dVar.f896c;
                String str2 = "";
                if (z3 && num2 != null && num2.intValue() >= 26 && (num2.intValue() != 26 || ((num = (Integer) dVar.f897d) != null && num.intValue() >= 22))) {
                    MshopUtil.f14637a.getClass();
                    try {
                        PrefetchAgreementWallet.c cVar = com.amazon.android.apay.commonlibrary.commonlib.service.a.f14631c;
                        String strD = cVar != null ? ((PrefetchAgreementWallet.a) cVar).d() : null;
                        if (strD != null) {
                            str2 = strD;
                        }
                    } catch (Exception e2) {
                        StackTraceElement[] stackTrace = e2.getStackTrace();
                        stackTrace.getClass();
                        InstrumentUtil.addMetricEvent$default("Error", "IncompatibleMShopVersion", "getDeviceDetailsMshopNotInstalled", kotlin.collections.x.S(stackTrace).toString(), (String) null, 16, (Object) null);
                    }
                    break;
                } else {
                    InstrumentUtil.addMetricEvent$default("getDeviceDetailsMshopNotInstalled", "BoundService", null, 4, null);
                }
                aVar.f14634a.getSharedPreferences("AMAZON_DEVICE_DETAILS_FILE", 0).edit().putString("AMAZON_DEVICE_DETAILS", str2).apply();
                return str2;
            case 3:
                AtomicReference atomicReference = (AtomicReference) this.b;
                Function0 function0 = (Function0) this.f14282c;
                function0.getClass();
                com.fingerprintjs.android.fingerprint.tools.threading.safe.a.f16467a.set(Boolean.TRUE);
                atomicReference.set(Thread.currentThread());
                try {
                    return function0.invoke();
                } finally {
                    ThreadLocal threadLocal = com.fingerprintjs.android.fingerprint.tools.threading.safe.a.f16467a;
                    com.fingerprintjs.android.fingerprint.tools.threading.safe.a.f16467a.remove();
                }
            case 4:
                return UpdateTask.runInternal$lambda$2((UpdateTask) this.b, (ReleaseConfig) this.f14282c);
            case 5:
                DashOrderDetails dashOrderDetails = (DashOrderDetails) this.b;
                in.swiggy.android.dash.timeline.k kVar = (in.swiggy.android.dash.timeline.k) this.f14282c;
                HashMap map2 = new HashMap();
                if (Intrinsics.e(dashOrderDetails.getMainOrderType(), "LIQUOR")) {
                    in.swiggy.android.repositories.interfaces.a aVar2 = kVar.b;
                    aVar2.getClass();
                    in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar2;
                    map2.put("sid", fVar.G());
                    map2.put("swuid", fVar.J());
                    map2.put(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE, "Alch_del");
                    map2.put("first_order", Boolean.FALSE);
                    map2.put(AFInAppEventParameterName.REVENUE, Double.valueOf(dashOrderDetails.getAmount()));
                    map2.put(AFInAppEventParameterName.SUCCESS, Boolean.TRUE);
                    map2.put("af_number_of_items", Integer.valueOf(dashOrderDetails.getNoOfItems()));
                    map2.put("order_id", dashOrderDetails.getOrderId());
                    Context context2 = kVar.f40971a.getF30397e();
                    if (context2 != null) {
                        AppsFlyerLib.getInstance().logEvent(context2, "alch_order", map2, new in.swiggy.android.analytics.appsflyer.k(1));
                    }
                } else {
                    int iC0 = dashOrderDetails.getType();
                    if (iC0 == 1 || iC0 == 2) {
                        int iC1 = dashOrderDetails.getType();
                        if (iC1 == 1) {
                            map2.put(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE, "BUY");
                        } else if (iC1 == 2) {
                            map2.put(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE, "CUSTOM");
                        }
                        map2.put("af_number_of_items", Integer.valueOf(dashOrderDetails.getNoOfItems()));
                        if (dashOrderDetails.getAmount() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            map2.put(AFInAppEventParameterName.REVENUE, Double.valueOf(dashOrderDetails.getAmount()));
                        }
                        map2.put(AFInAppEventParameterName.SUCCESS, Boolean.TRUE);
                        map2.put("order_id", dashOrderDetails.getOrderId());
                        Context context3 = kVar.f40971a.getF30397e();
                        if (context3 != null) {
                            AppsFlyerLib.getInstance().logEvent(context3, "store_purchase", map2, new in.swiggy.android.analytics.appsflyer.k(1));
                        }
                    } else if (iC0 == 3) {
                        map2.put(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE, "GO");
                        if (!dashOrderDetails.getPudoItems().isEmpty() && (strC = ((PudoItemDetails) CollectionsKt.U(dashOrderDetails.getPudoItems())).getType()) != null) {
                            map2.put("task_detail", strC);
                        }
                        map2.put(AFInAppEventParameterName.SUCCESS, Boolean.TRUE);
                        map2.put("order_id", dashOrderDetails.getOrderId());
                        Context context4 = kVar.f40971a.getF30397e();
                        if (context4 != null) {
                            AppsFlyerLib.getInstance().logEvent(context4, "go_purchase", map2, new in.swiggy.android.analytics.appsflyer.k(1));
                        }
                    } else if (iC0 == 4) {
                        in.swiggy.android.repositories.interfaces.a aVar3 = kVar.b;
                        aVar3.getClass();
                        in.swiggy.android.repositories.saveablecontexts.f fVar2 = (in.swiggy.android.repositories.saveablecontexts.f) aVar3;
                        map2.put("sid", fVar2.G());
                        map2.put("swuid", fVar2.J());
                        map2.put(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE, "instamart");
                        map2.put("first_order", Boolean.FALSE);
                        map2.put(AFInAppEventParameterName.REVENUE, Double.valueOf(dashOrderDetails.getAmount()));
                        map2.put(AFInAppEventParameterName.SUCCESS, Boolean.TRUE);
                        map2.put("af_number_of_items", Integer.valueOf(dashOrderDetails.getNoOfItems()));
                        map2.put("order_id", dashOrderDetails.getOrderId());
                        map2.put(AFInAppEventParameterName.CONTENT_ID, dashOrderDetails.getItemList());
                        map2.put(AFInAppEventParameterName.CONTENT_TYPE, dashOrderDetails.getItemNames());
                        map2.put(FirebaseAnalytics.Param.PAYMENT_TYPE, dashOrderDetails.getPaymentType());
                        map2.put(AFInAppEventParameterName.CURRENCY, "INR");
                        Context context5 = kVar.f40971a.getF30397e();
                        if (context5 != null) {
                            AppsFlyerLib.getInstance().logEvent(context5, "instamart_purchase", map2, new in.swiggy.android.analytics.appsflyer.k(1));
                        }
                    }
                }
                return Unit.f87273a;
            case 6:
                File file = (File) this.b;
                in.swiggy.android.feature.diagnostics.filestorage.a aVar4 = (in.swiggy.android.feature.diagnostics.filestorage.a) this.f14282c;
                in.swiggy.android.mvvm.e eVar = aVar4.F;
                in.swiggy.android.feature.diagnostics.filestorage.items.b bVar = new in.swiggy.android.feature.diagnostics.filestorage.items.b(0, file, eVar, aVar4.G);
                eVar.j(bVar);
                File fileP4 = aVar4.p4();
                if (fileP4.exists()) {
                    fileP4.delete();
                }
                File fileP5 = aVar4.p4();
                if (!fileP5.exists() || !fileP5.canRead()) {
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileP5));
                    bufferedWriter.write(bVar.G);
                    bufferedWriter.close();
                }
                return bVar;
            case 7:
                in.swiggy.android.feature.filters.viewmodel.h hVar = (in.swiggy.android.feature.filters.viewmodel.h) this.b;
                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) this.f14282c;
                Iterator it = lVar.i().iterator();
                while (true) {
                    if (it.hasNext()) {
                        ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
                        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                            in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
                            z = bVar2.a().c() > 0 || bVar2.a().i() > 0;
                        }
                    } else {
                        z = !lVar.i().isEmpty();
                    }
                }
                hVar.x1.f(false);
                hVar.Q.f(true);
                Boolean boolValueOf = Boolean.valueOf(z);
                Boolean bool = Boolean.TRUE;
                if (boolValueOf.equals(bool)) {
                    in.swiggy.android.activityservices.impl.d dVar2 = hVar.P;
                    if (dVar2 != null) {
                        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) dVar2.f12629a;
                        mVar.getActivity().setResult(-1);
                        mVar.getActivity().finish();
                    }
                    hVar.s4().f62802c.onNext(bool);
                } else {
                    hVar.s4().d(hVar.A0);
                    hVar.s4().e(hVar.c1);
                    hVar.y4(true);
                }
                return Unit.f87273a;
            case 8:
                in.swiggy.android.feature.filters.viewmodel.h hVar2 = (in.swiggy.android.feature.filters.viewmodel.h) this.b;
                in.swiggy.android.activityservices.impl.d dVar3 = hVar2.P;
                in.swiggy.android.repositories.listing.c cVar2 = (in.swiggy.android.repositories.listing.c) this.f14282c;
                hVar2.s4().d(hVar2.A0);
                hVar2.s4().e(hVar2.c1);
                if (((in.swiggy.android.repositories.listing.a) cVar2).f62799a != null) {
                    boolean zJ = ((in.swiggy.android.commons.utils.contextservice.b) hVar2.V3()).J();
                    ObservableBoolean observableBoolean = hVar2.x1;
                    if (zJ) {
                        observableBoolean.f(false);
                        hVar2.Q.f(true);
                        hVar2.y4(true);
                    } else {
                        int i3 = in.swiggy.android.accounts.h.network_not_available_message;
                        observableBoolean.f(false);
                        if (dVar3 != null) {
                            ((in.swiggy.android.mvvm.services.m) dVar3.f12629a).c(hVar2.f4().getString(i3));
                        }
                    }
                } else {
                    if (dVar3 != null) {
                        in.swiggy.android.mvvm.services.m mVar2 = (in.swiggy.android.mvvm.services.m) dVar3.f12629a;
                        mVar2.getActivity().setResult(-1);
                        mVar2.getActivity().finish();
                    }
                    hVar2.s4().f62802c.onNext(Boolean.TRUE);
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.android.feature.home.helpers.c cVar3 = (in.swiggy.android.feature.home.helpers.c) this.b;
                in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) this.f14282c;
                in.swiggy.android.apputils.c0 c0Var = cVar3.f49050i;
                if (c0Var == null) {
                    Intrinsics.l("swiggyDataSourceHandler");
                    throw null;
                }
                eVar2.getClass();
                in.swiggy.koordinates.core.e eVar3 = c0Var.f30306j;
                if (eVar3 != null && eVar3.f85061a == eVar2.f85061a && eVar3.b == eVar2.b) {
                    z2 = true;
                }
                if (!z2) {
                    c0Var.f30306j = eVar2;
                }
                return Boolean.valueOf(!z2);
            case 10:
                ((in.swiggy.android.mvvm.services.m) ((in.swiggy.android.feature.web.service.e) this.b).f12629a).g1(Color.parseColor((String) this.f14282c));
                return null;
            case 11:
                in.swiggy.android.repositories.saveablecontexts.c cVar4 = (in.swiggy.android.repositories.saveablecontexts.c) this.b;
                String str3 = (String) this.f14282c;
                SharedPreferences sharedPreferences = cVar4.f62831d;
                sharedPreferences.getClass();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.getClass();
                editorEdit.remove(str3);
                editorEdit.apply();
                return Unit.f87273a;
            case 12:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = (in.swiggy.android.mxn.feature.dineout.entityTile.ui.g) this.b;
                in.swiggy.android.web.tejas.resources.o oVar = (in.swiggy.android.web.tejas.resources.o) this.f14282c;
                io.reactivex.t<Response<in.swiggy.android.web.tejas.resources.m>> tVarA = ((in.swiggy.android.web.tejas.resources.g) gVar.b).a(oVar.f68634a, oVar.b, oVar.f68635c, null, oVar.f68639g >= 1 ? Long.valueOf(System.currentTimeMillis()) : null);
                in.swiggy.android.tejas.payment.manager.b bVar3 = new in.swiggy.android.tejas.payment.manager.b(new in.swiggy.android.viewmodels.g(gVar), 5);
                tVarA.getClass();
                return new io.reactivex.internal.operators.single.b(tVarA, bVar3, i2);
            case 13:
                in.swiggy.android.web.utility.f fVar3 = (in.swiggy.android.web.utility.f) this.b;
                String str4 = (String) this.f14282c;
                if (Intrinsics.e(fVar3.b.getString("enable_revamped_webview_cache_miss", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true")) {
                    try {
                        String strD2 = fVar3.d();
                        String strConcat = strD2 != null ? strD2.concat("/web_resource_url.json") : null;
                        if (strConcat != null && new File(strConcat).exists()) {
                            Type type = new WebResourceMappingUtility$loadAssetsUrl$1$mappingType$1().getType();
                            JsonReader jsonReader = new JsonReader(new FileReader(strConcat));
                            Gson gson = fVar3.f68667d.f31976a;
                            ArrayList arrayList = (ArrayList) (gson == null ? gson.fromJson(jsonReader, type) : GsonInstrumentation.fromJson(gson, jsonReader, type));
                            if (arrayList != null) {
                                HashMap map3 = fVar3.f68671h;
                                map3.clear();
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    map3.put((String) it2.next(), Boolean.FALSE);
                                }
                                for (Map.Entry entry : map3.entrySet()) {
                                }
                            }
                            jsonReader.close();
                        }
                    } catch (Exception e3) {
                        in.swiggy.android.commons.utils.w.l("Swiggy", e3);
                    }
                    break;
                }
                if (str4.equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                    fVar3.k();
                }
                return Unit.f87273a;
            case 14:
                Batch batch = (Batch) this.b;
                CommonEventStorage commonEventStorage = (CommonEventStorage) this.f14282c;
                MetaStore metaStore = CommonEventStorage.f85402c;
                Iterator it3 = batch.f85615a.iterator();
                while (it3.hasNext()) {
                    commonEventStorage.f85403a.x().c(((Event) it3.next()).j());
                }
                DbEventMetadataTracker.f85577a.getClass();
                DbEventMetadataTracker.Companion.b.a(CommonEventStorage.f85402c, batch.f85615a);
                return Boolean.TRUE;
            default:
                EventTable[] eventTableArr = (EventTable[]) this.b;
                ArrayList arrayList2 = (ArrayList) this.f14282c;
                EventStorage.f85499c.x().s(eventTableArr);
                DbEventMetadataTracker.get().c(EventStorage.f85498a, arrayList2);
                return new Object();
        }
    }
}
