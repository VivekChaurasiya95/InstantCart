package androidx.compose.animation.core;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.View;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import androidx.fragment.app.FragmentActivity;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.dash.additionaldetail.AdditionalDetailFragment;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.header_widget.analytics.PmmHeaderAnalyticsEvent$Interaction;
import in.swiggy.android.header_widget.data.PmmVisualState;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListFragment;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2576a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2579e;

    public /* synthetic */ j0(Ref$BooleanRef ref$BooleanRef, in.swiggy.android.commonapp.search.compose.result.h0 h0Var, in.swiggy.android.widget.compose.kit.h0 h0Var2, in.swiggy.android.lottieloader.l lVar, in.swiggy.android.commonapp.search.compose.result.g0 g0Var) {
        this.f2576a = 8;
        this.b = ref$BooleanRef;
        this.f2577c = h0Var2;
        this.f2578d = lVar;
        this.f2579e = g0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AnalyticsData analyticsData;
        SearchLabel data;
        boolean z = false;
        switch (this.f2576a) {
            case 0:
                Object obj = this.b;
                h0 h0Var = (h0) this.f2578d;
                Object obj2 = this.f2577c;
                f0 f0Var = (f0) this.f2579e;
                if (!obj.equals(h0Var.f2552a) || !obj2.equals(h0Var.b)) {
                    h0Var.f2552a = obj;
                    h0Var.b = obj2;
                    h0Var.f2555e = new f1(f0Var, h0Var.f2553c, obj, obj2, null);
                    ((w2) h0Var.f2559i.b).setValue(Boolean.TRUE);
                    h0Var.f2556f = false;
                    h0Var.f2557g = true;
                }
                return Unit.f87273a;
            case 1:
                return new androidx.compose.material.g2((ModalBottomSheetValue) this.b, (androidx.compose.ui.unit.d) this.f2577c, (Function1) this.f2578d, (i) this.f2579e);
            case 2:
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) this.b;
                androidx.compose.runtime.composer.gapbuffer.changelist.a aVar = (androidx.compose.runtime.composer.gapbuffer.changelist.a) this.f2577c;
                androidx.compose.runtime.composer.gapbuffer.g gVar = (androidx.compose.runtime.composer.gapbuffer.g) this.f2578d;
                androidx.compose.runtime.b1 b1Var = (androidx.compose.runtime.b1) this.f2579e;
                androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = i0Var.M;
                androidx.compose.runtime.composer.gapbuffer.changelist.a aVar2 = bVar.b;
                try {
                    bVar.b = aVar;
                    androidx.compose.runtime.composer.gapbuffer.g gVar2 = i0Var.G;
                    int[] iArr = i0Var.o;
                    androidx.collection.b0 b0Var = i0Var.v;
                    i0Var.o = null;
                    i0Var.v = null;
                    try {
                        i0Var.G = gVar;
                        boolean z2 = bVar.f6321e;
                        try {
                            bVar.f6321e = false;
                            i0Var.K(b1Var.f6280a, b1Var.f6285g, b1Var.b, true);
                            bVar.f6321e = z2;
                            i0Var.G = gVar2;
                            i0Var.o = iArr;
                            i0Var.v = b0Var;
                            bVar.b = aVar2;
                            return Unit.f87273a;
                        } catch (Throwable th) {
                            bVar.f6321e = z2;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        i0Var.G = gVar2;
                        i0Var.o = iArr;
                        i0Var.v = b0Var;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    bVar.b = aVar2;
                    throw th3;
                }
            case 3:
                androidx.navigationevent.compose.f fVar = (androidx.navigationevent.compose.f) this.b;
                androidx.navigation3.scene.c cVar = (androidx.navigation3.scene.c) this.f2577c;
                List list = (List) this.f2578d;
                List list2 = (List) this.f2579e;
                ((w2) fVar.f11246c).setValue(cVar);
                ((w2) fVar.b).setValue(list);
                ((w2) fVar.f11247d).setValue(list2);
                return Unit.f87273a;
            case 4:
                androidx.work.impl.utils.s sVar = (androidx.work.impl.utils.s) this.b;
                UUID uuid = (UUID) this.f2577c;
                androidx.work.j jVar = (androidx.work.j) this.f2578d;
                Context context = (Context) this.f2579e;
                String string = uuid.toString();
                androidx.work.impl.model.s sVarJ = sVar.f12772c.j(string);
                if (sVarJ == null || sVarJ.b.isFinished()) {
                    defpackage.e.f("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                } else {
                    androidx.work.impl.e eVar = sVar.b;
                    synchronized (eVar.f12587k) {
                        try {
                            androidx.work.r.e().f(androidx.work.impl.e.f12577l, "Moving WorkSpec (" + string + ") to the foreground");
                            androidx.work.impl.c0 c0Var = (androidx.work.impl.c0) eVar.f12583g.remove(string);
                            if (c0Var != null) {
                                if (eVar.f12578a == null) {
                                    PowerManager.WakeLock wakeLockA = androidx.work.impl.utils.p.a(eVar.b, "ProcessorForegroundLck");
                                    eVar.f12578a = wakeLockA;
                                    wakeLockA.acquire();
                                }
                                eVar.f12582f.put(string, c0Var);
                                Intent intentA = androidx.work.impl.foreground.a.a(eVar.b, in.swiggy.android.feature.logout.a.E(c0Var.f12503a), jVar);
                                Context context2 = eVar.b;
                                if (Build.VERSION.SDK_INT >= 26) {
                                    androidx.appcompat.app.d0.P(context2, intentA);
                                } else {
                                    context2.startService(intentA);
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                        break;
                    }
                    androidx.work.impl.model.k kVarE = in.swiggy.android.feature.logout.a.E(sVarJ);
                    String str = androidx.work.impl.foreground.a.f12593j;
                    Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                    intent.setAction("ACTION_NOTIFY");
                    intent.putExtra("KEY_NOTIFICATION_ID", jVar.f12825a);
                    intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", jVar.b);
                    intent.putExtra("KEY_NOTIFICATION", jVar.f12826c);
                    intent.putExtra("KEY_WORKSPEC_ID", kVarE.f12632a);
                    intent.putExtra("KEY_GENERATION", kVarE.b);
                    context.startService(intent);
                }
                return null;
            case 5:
                in.swiggy.android.accounts.viewmodel.m mVar = (in.swiggy.android.accounts.viewmodel.m) this.b;
                in.swiggy.android.feature.account.partnerRewards.c cVar2 = (in.swiggy.android.feature.account.partnerRewards.c) this.f2577c;
                String str2 = (String) this.f2578d;
                String str3 = (String) this.f2579e;
                ((in.swiggy.android.accounts.fragmentservices.impl.f) mVar.D).Y(cVar2.f47619d);
                mVar.w5(cVar2, str2, str3, true);
                return Unit.f87273a;
            case 6:
                in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) this.b;
                in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar3 = (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) this.f2577c;
                in.swiggy.koordinates.core.e eVar3 = (in.swiggy.koordinates.core.e) this.f2578d;
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) this.f2579e;
                double d2 = eVar2.f85061a;
                Double dValueOf = Double.valueOf(d2);
                double d3 = eVar2.b;
                ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVar3).f64822d = new in.swiggy.koordinates.compass.analytics.c((String) null, dValueOf, Double.valueOf(d3), (Double) null, (Integer) null, 57);
                if (eVar3.f85061a != d2 && eVar3.b != d3) {
                    kotlinx.serialization.json.r rVar = in.swiggy.android.apputils.n.f30370a;
                    aVar4.d(aVar4.q("ux4-home-page", "address-changed", rVar.d(okio.b0.b(rVar.b, kotlin.jvm.internal.q.a(in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a.class)), aVar3), "-", "half-card"));
                }
                return Unit.f87273a;
            case 7:
                AnalyticsData analyticsData2 = (AnalyticsData) this.b;
                in.swiggy.android.commonapp.search.compose.result.d0 d0Var = (in.swiggy.android.commonapp.search.compose.result.d0) this.f2577c;
                String str4 = (String) this.f2578d;
                List list3 = (List) this.f2579e;
                String clickObjectName = analyticsData2.getClickObjectName();
                if (clickObjectName != null) {
                    in.swiggy.android.analytics.interfaces.a aVar5 = d0Var.o;
                    String screenName = analyticsData2.getScreenName();
                    String value = analyticsData2.getValue();
                    Integer position = analyticsData2.getPosition();
                    aVar5.d(aVar5.s(screenName, clickObjectName, value, position != null ? position.intValue() : 9999, analyticsData2.getContext(), analyticsData2.getExtraData()));
                }
                d0Var.f31486g.f69854a.a(new in.swiggy.android.widget.compose.kit.l1(str4, CollectionsKt.E0(list3)));
                return Unit.f87273a;
            case 8:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.b;
                in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) this.f2577c;
                in.swiggy.android.lottieloader.l lVar = (in.swiggy.android.lottieloader.l) this.f2578d;
                in.swiggy.android.commonapp.search.compose.result.g0 g0Var = (in.swiggy.android.commonapp.search.compose.result.g0) this.f2579e;
                ref$BooleanRef.f87424a = true;
                try {
                    kotlin.k kVar = Result.b;
                    lVar.q.y3(g0Var);
                } catch (Throwable th5) {
                    kotlin.k kVar2 = Result.b;
                    new Result.Failure(th5);
                }
                try {
                    h0Var2.v.invoke();
                    return Unit.f87273a;
                } finally {
                    in.swiggy.android.commonapp.search.compose.result.h0.c(lVar);
                }
            case 9:
                in.swiggy.android.commonapp.search.compose.result.actions.c cVar3 = (in.swiggy.android.commonapp.search.compose.result.actions.c) this.b;
                in.swiggy.android.compose.search.navigation.t tVar = (in.swiggy.android.compose.search.navigation.t) this.f2577c;
                LocationChangeFragment locationChangeFragment = (LocationChangeFragment) this.f2578d;
                in.swiggy.android.commonapp.search.compose.result.r rVar2 = (in.swiggy.android.commonapp.search.compose.result.r) this.f2579e;
                if (cVar3.a(tVar) && cVar3.f31459i == locationChangeFragment) {
                    rVar2.invoke();
                }
                return Unit.f87273a;
            case 10:
                in.swiggy.android.commonapp.search.compose.result.actions.c cVar4 = (in.swiggy.android.commonapp.search.compose.result.actions.c) this.b;
                in.swiggy.android.compose.search.navigation.t tVar2 = (in.swiggy.android.compose.search.navigation.t) this.f2577c;
                LocationChangeFragment locationChangeFragment2 = (LocationChangeFragment) this.f2578d;
                Function0 function0 = (Function0) this.f2579e;
                if (cVar4.a(tVar2) && cVar4.f31459i == locationChangeFragment2) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 11:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
                in.swiggy.android.commonapp.search.compose.suggestion.j jVar2 = (in.swiggy.android.commonapp.search.compose.suggestion.j) this.f2577c;
                in.swiggy.android.tejas.feature.listing.aisuggestions.model.c cVar5 = (in.swiggy.android.tejas.feature.listing.aisuggestions.model.c) this.f2578d;
                int iIntValue = ((in.swiggy.android.commonapp.search.compose.suggestion.q) this.f2579e).f31799e;
                if (atomicBoolean.compareAndSet(false, true) && (analyticsData = cVar5.getAnalyticsData()) != null) {
                    List listB = cVar5.a().b();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = listB.iterator();
                    while (it.hasNext()) {
                        LabelEntity labelEntityB = ((in.swiggy.android.tejas.feature.listing.aisuggestions.model.a) it.next()).b();
                        String text = (labelEntityB == null || (data = labelEntityB.getData()) == null) ? null : data.getText();
                        if (text != null) {
                            arrayList.add(text);
                        }
                    }
                    String strB0 = CollectionsKt.b0(arrayList, "~", null, null, null, 62);
                    String screenName2 = analyticsData.getScreenName();
                    if (StringsKt.T(screenName2)) {
                        screenName2 = jVar2.b.f31750c;
                    }
                    String str5 = screenName2;
                    Integer position2 = analyticsData.getPosition();
                    Integer numValueOf = Integer.valueOf(position2 != null ? position2.intValue() : iIntValue);
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar6 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    RequestContextMetadata contextMetadata = cVar5.getContextMetadata();
                    String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                    String widgetId = cVar5.getWidgetId();
                    aVar6.getClass();
                    HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    Map<String, String> extraData = analyticsData.getExtraData();
                    if (extraData == null) {
                        extraData = kotlin.collections.p0.c();
                    }
                    mapC.putAll(extraData);
                    AnalyticsData analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, str5, strB0, null, "impression-ai-auto-suggest", null, numValueOf, null, mapC, 84, null);
                    in.swiggy.android.analytics.interfaces.a aVar7 = jVar2.f31781c;
                    String screenName3 = analyticsDataCopy$default.getScreenName();
                    Integer position3 = analyticsDataCopy$default.getPosition();
                    if (position3 != null) {
                        iIntValue = position3.intValue();
                    }
                    int i2 = iIntValue;
                    String context3 = analyticsDataCopy$default.getContext();
                    if (context3 == null) {
                        context3 = "";
                    }
                    String str6 = context3;
                    Map<String, String> extraData2 = analyticsDataCopy$default.getExtraData();
                    if (extraData2 == null) {
                        extraData2 = kotlin.collections.p0.c();
                    }
                    jVar2.f31781c.a(aVar7.s(screenName3, "impression-ai-auto-suggest", strB0, i2, str6, extraData2));
                }
                return Unit.f87273a;
            case 12:
                androidx.compose.foundation.lazy.staggeredgrid.t tVar3 = (androidx.compose.foundation.lazy.staggeredgrid.t) this.b;
                in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar6 = (in.swiggy.android.compose.instamart.giftcard.orders.data.c) this.f2577c;
                String str7 = ((in.swiggy.android.compose.instamart.giftcard.orders.data.h) this.f2578d).f33397c;
                Function1 function1 = (Function1) this.f2579e;
                if (tVar3 != null) {
                    cVar6.getClass();
                    if (!StringsKt.T(str7)) {
                        in.swiggy.android.analytics.interfaces.a aVar8 = (in.swiggy.android.analytics.interfaces.a) tVar3.b;
                        aVar8.d(aVar8.s(androidx.compose.foundation.lazy.staggeredgrid.t.m(cVar6), "view-more-click", tVar3.n(cVar6), 9999, tVar3.d(cVar6), tVar3.e(cVar6)));
                    }
                }
                function1.invoke(str7);
                return Unit.f87273a;
            case 13:
                in.swiggy.android.compose.instamart.print.viewmodel.y yVar = (in.swiggy.android.compose.instamart.print.viewmodel.y) this.b;
                in.swiggy.android.compose.instamart.print.viewmodel.v vVar = (in.swiggy.android.compose.instamart.print.viewmodel.v) this.f2577c;
                String str8 = (String) this.f2578d;
                String str9 = (String) this.f2579e;
                yVar.getClass();
                str8.getClass();
                str9.getClass();
                String strF = com.google.common.util.concurrent.c.f(vVar);
                if (strF != null) {
                    yVar.g4(EventType.CLICK, "click-error-cta", kotlin.collections.p0.l(yVar.X3(strF, str8), new Pair("action", str9)));
                    yVar.U3();
                    kotlinx.coroutines.flow.q0 q0Var = yVar.r;
                    in.swiggy.android.compose.instamart.print.viewmodel.m mVar2 = in.swiggy.android.compose.instamart.print.viewmodel.m.f33705a;
                    q0Var.getClass();
                    q0Var.l(null, mVar2);
                }
                return Unit.f87273a;
            case 14:
                y2 y2Var = (y2) this.b;
                in.swiggy.android.compose.search.result.f0 f0Var2 = (in.swiggy.android.compose.search.result.f0) this.f2577c;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) this.f2578d;
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) this.f2579e;
                if (((Boolean) y2Var.getValue()).booleanValue() && ((Boolean) h1Var.getValue()).booleanValue()) {
                    in.swiggy.android.compose.search.result.f0 f0Var3 = (in.swiggy.android.compose.search.result.f0) h1Var2.getValue();
                    if ((f0Var3 != null ? f0Var3.f36592c : null) == f0Var2.f36592c) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 15:
                y2 y2Var2 = (y2) this.b;
                in.swiggy.android.compose.search.result.filters.q0 q0Var2 = (in.swiggy.android.compose.search.result.filters.q0) this.f2577c;
                androidx.compose.runtime.h1 h1Var3 = (androidx.compose.runtime.h1) this.f2578d;
                androidx.compose.runtime.h1 h1Var4 = (androidx.compose.runtime.h1) this.f2579e;
                if (((Boolean) y2Var2.getValue()).booleanValue() && ((in.swiggy.android.compose.search.result.filters.q0) h1Var3.getValue()) == q0Var2 && ((Boolean) h1Var4.getValue()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 16:
                y2 y2Var3 = (y2) this.b;
                in.swiggy.android.compose.search.result.filters.i0 i0Var2 = (in.swiggy.android.compose.search.result.filters.i0) this.f2577c;
                androidx.compose.runtime.h1 h1Var5 = (androidx.compose.runtime.h1) this.f2578d;
                androidx.compose.runtime.h1 h1Var6 = (androidx.compose.runtime.h1) this.f2579e;
                if (((Boolean) y2Var3.getValue()).booleanValue() && ((Boolean) h1Var5.getValue()).booleanValue()) {
                    in.swiggy.android.compose.search.result.f0 f0Var4 = (in.swiggy.android.compose.search.result.f0) h1Var6.getValue();
                    if ((f0Var4 != null ? f0Var4.f36602m : null) == i0Var2) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 17:
                y2 y2Var4 = (y2) this.b;
                in.swiggy.android.compose.search.result.b0 b0Var2 = (in.swiggy.android.compose.search.result.b0) this.f2577c;
                androidx.compose.runtime.h1 h1Var7 = (androidx.compose.runtime.h1) this.f2578d;
                androidx.compose.runtime.h1 h1Var8 = (androidx.compose.runtime.h1) this.f2579e;
                if (((Boolean) y2Var4.getValue()).booleanValue() && ((Boolean) h1Var7.getValue()).booleanValue()) {
                    in.swiggy.android.compose.search.result.f0 f0Var5 = (in.swiggy.android.compose.search.result.f0) h1Var8.getValue();
                    if ((f0Var5 != null ? f0Var5.f36592c : null) == b0Var2) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 18:
                Function1 function2 = (Function1) this.b;
                String str10 = (String) this.f2577c;
                androidx.compose.runtime.h1 h1Var9 = (androidx.compose.runtime.h1) this.f2578d;
                androidx.compose.runtime.h1 h1Var10 = (androidx.compose.runtime.h1) this.f2579e;
                function2.invoke((String) h1Var9.getValue());
                h1Var10.setValue(str10);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.compose.runtime.h1 h1Var11 = (androidx.compose.runtime.h1) this.b;
                androidx.compose.ui.focus.r rVar3 = (androidx.compose.ui.focus.r) this.f2577c;
                Function1 function3 = (Function1) this.f2578d;
                List list4 = (List) this.f2579e;
                String str11 = (String) h1Var11.getValue();
                androidx.compose.ui.focus.r.a(rVar3);
                function3.invoke(in.swiggy.android.composer.feature.shoppingList.ui.b.c(str11, list4));
                h1Var11.setValue("");
                return Unit.f87273a;
            case 20:
                androidx.compose.ui.focus.j jVar3 = (androidx.compose.ui.focus.j) this.b;
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.f2577c;
                in.swiggy.android.composer.feature.shoppingList.data.c cVar7 = (in.swiggy.android.composer.feature.shoppingList.data.c) this.f2578d;
                in.swiggy.android.composer.feature.shoppingList.data.a aVar9 = (in.swiggy.android.composer.feature.shoppingList.data.a) this.f2579e;
                ((androidx.compose.ui.focus.m) jVar3).c(false);
                ArrayList arrayList2 = new ArrayList();
                ListIterator listIterator = snapshotStateList.listIterator();
                while (true) {
                    androidx.compose.runtime.snapshots.y yVar2 = (androidx.compose.runtime.snapshots.y) listIterator;
                    if (!yVar2.hasNext()) {
                        ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(arrayList2, 10));
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add((String) ((Pair) it2.next()).f87263a);
                        }
                        String[] strArr = (String[]) arrayList3.toArray(new String[0]);
                        ArrayList arrayListE = kotlin.collections.a0.e(Arrays.copyOf(strArr, strArr.length));
                        cVar7.f38905e.invoke(arrayListE);
                        in.swiggy.android.imshoppinglist.viewmodels.c cVar8 = (in.swiggy.android.imshoppinglist.viewmodels.c) ((ShoppingListFragment) aVar9).u1();
                        cVar8.getClass();
                        cVar8.f53365d.d(cVar8.R3(9999, "click-submit", "-", kotlin.collections.p0.e(new Pair("finalList", CollectionsKt.b0(arrayListE, ",", null, null, null, 62)))));
                        return Unit.f87273a;
                    }
                    Object next = yVar2.next();
                    if (((Boolean) ((Pair) next).b).booleanValue()) {
                        arrayList2.add(next);
                    }
                }
                break;
            case 21:
                Address address = (Address) this.b;
                in.swiggy.android.dash.postorder.a aVar10 = (in.swiggy.android.dash.postorder.a) this.f2577c;
                String str12 = (String) this.f2578d;
                String str13 = (String) this.f2579e;
                Location locationY = address != null ? address.Y() : null;
                String id = address != null ? address.getId() : null;
                if (Intrinsics.e(locationY != null ? Boolean.valueOf(in.swiggy.android.discovery.services.b0.P(locationY)) : null, Boolean.TRUE) && id != null && id.length() != 0) {
                    in.swiggy.koordinates.compass.analytics.c cVarE = in.swiggy.android.widget.instamart.grid.di.a.e(aVar10.f40937d);
                    in.swiggy.koordinates.compass.analytics.f fVar2 = new in.swiggy.koordinates.compass.analytics.f(str12, str13, address.getId(), new in.swiggy.koordinates.compass.analytics.c(id, locationY != null ? Double.valueOf(locationY.getLatitude()) : null, locationY != null ? Double.valueOf(locationY.getLongitude()) : null, cVarE.f84823d, cVarE.f84824e, 32));
                    SharedPreferences.Editor editorEdit = aVar10.b.edit();
                    editorEdit.putString("gps_off_location_attributes", kotlin.jvm.internal.m.t().c(fVar2));
                    String id2 = address.getId();
                    if (id2 != null) {
                        editorEdit.putString("last_delivered_address_id", id2);
                    }
                    editorEdit.apply();
                }
                return Unit.f87273a;
            case 22:
                Address address2 = (Address) this.b;
                in.swiggy.android.accounts.fragmentservices.impl.e eVar4 = (in.swiggy.android.accounts.fragmentservices.impl.e) this.f2577c;
                String str14 = (String) this.f2578d;
                String str15 = (String) this.f2579e;
                Location locationY2 = address2 != null ? address2.Y() : null;
                String id3 = address2 != null ? address2.getId() : null;
                if (Intrinsics.e(locationY2 != null ? Boolean.valueOf(in.swiggy.android.discovery.services.b0.P(locationY2)) : null, Boolean.TRUE) && id3 != null && id3.length() != 0) {
                    in.swiggy.koordinates.compass.analytics.c cVarE2 = in.swiggy.android.widget.instamart.grid.di.a.e((in.swiggy.android.compass.defaulting.d) eVar4.f29600e);
                    in.swiggy.koordinates.compass.analytics.f fVar3 = new in.swiggy.koordinates.compass.analytics.f(str14, str15, address2.getId(), new in.swiggy.koordinates.compass.analytics.c(id3, locationY2 != null ? Double.valueOf(locationY2.getLatitude()) : null, locationY2 != null ? Double.valueOf(locationY2.getLongitude()) : null, cVarE2.f84823d, cVarE2.f84824e, 32));
                    SharedPreferences.Editor editorEdit2 = ((SharedPreferences) eVar4.f29598c).edit();
                    editorEdit2.putString("gps_off_location_attributes", kotlin.jvm.internal.m.t().c(fVar3));
                    String id4 = address2.getId();
                    if (id4 != null) {
                        editorEdit2.putString("last_delivered_address_id", id4);
                    }
                    editorEdit2.apply();
                }
                return Unit.f87273a;
            case 23:
                Address address3 = (Address) this.b;
                in.swiggy.android.dash.postorder.b bVar2 = (in.swiggy.android.dash.postorder.b) this.f2577c;
                String str16 = (String) this.f2578d;
                String str17 = (String) this.f2579e;
                Location locationY3 = address3 != null ? address3.Y() : null;
                String id5 = address3 != null ? address3.getId() : null;
                if (Intrinsics.e(locationY3 != null ? Boolean.valueOf(in.swiggy.android.discovery.services.b0.P(locationY3)) : null, Boolean.TRUE) && id5 != null && id5.length() != 0) {
                    in.swiggy.koordinates.compass.analytics.c cVarE3 = in.swiggy.android.widget.instamart.grid.di.a.e(bVar2.f40940d);
                    in.swiggy.koordinates.compass.analytics.f fVar4 = new in.swiggy.koordinates.compass.analytics.f(str16, str17, address3.getId(), new in.swiggy.koordinates.compass.analytics.c(id5, locationY3 != null ? Double.valueOf(locationY3.getLatitude()) : null, locationY3 != null ? Double.valueOf(locationY3.getLongitude()) : null, cVarE3.f84823d, cVarE3.f84824e, 32));
                    SharedPreferences.Editor editorEdit3 = bVar2.b.edit();
                    editorEdit3.putString("gps_off_location_attributes", kotlin.jvm.internal.m.t().c(fVar4));
                    String id6 = address3.getId();
                    if (id6 != null) {
                        editorEdit3.putString("last_delivered_address_id", id6);
                    }
                    editorEdit3.apply();
                }
                return Unit.f87273a;
            case 24:
                Address address4 = (Address) this.b;
                in.swiggy.android.dash.postorder.c cVar9 = (in.swiggy.android.dash.postorder.c) this.f2577c;
                String str18 = (String) this.f2578d;
                String str19 = (String) this.f2579e;
                Location locationY4 = address4 != null ? address4.Y() : null;
                String id7 = address4 != null ? address4.getId() : null;
                if (Intrinsics.e(locationY4 != null ? Boolean.valueOf(in.swiggy.android.discovery.services.b0.P(locationY4)) : null, Boolean.TRUE) && id7 != null && id7.length() != 0) {
                    in.swiggy.koordinates.compass.analytics.c cVarE4 = in.swiggy.android.widget.instamart.grid.di.a.e(cVar9.f40943d);
                    in.swiggy.koordinates.compass.analytics.f fVar5 = new in.swiggy.koordinates.compass.analytics.f(str18, str19, address4.getId(), new in.swiggy.koordinates.compass.analytics.c(id7, locationY4 != null ? Double.valueOf(locationY4.getLatitude()) : null, locationY4 != null ? Double.valueOf(locationY4.getLongitude()) : null, cVarE4.f84823d, cVarE4.f84824e, 32));
                    SharedPreferences.Editor editorEdit4 = cVar9.b.edit();
                    editorEdit4.putString("gps_off_location_attributes", kotlin.jvm.internal.m.t().c(fVar5));
                    String id8 = address4.getId();
                    if (id8 != null) {
                        editorEdit4.putString("last_delivered_address_id", id8);
                    }
                    editorEdit4.apply();
                }
                return Unit.f87273a;
            case 25:
                in.swiggy.android.dash.timeline.list.viewModel.u uVar = (in.swiggy.android.dash.timeline.list.viewModel.u) this.b;
                String str20 = (String) this.f2577c;
                String str21 = (String) this.f2578d;
                String str22 = (String) this.f2579e;
                in.swiggy.android.dash.timeline.k kVar3 = uVar.H;
                if (kVar3 == null) {
                    Intrinsics.l("timelineService");
                    throw null;
                }
                FragmentActivity activity = kVar3.f40971a.getActivity();
                if (activity != null) {
                    androidx.fragment.app.q1 q1VarBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
                    q1VarBeginTransaction.getClass();
                    if (activity.getSupportFragmentManager().findFragmentByTag("AdditionalDetailFragment") == null) {
                        AdditionalDetailFragment additionalDetailFragment = new AdditionalDetailFragment();
                        Bundle bundleB = com.airbnb.lottie.compose.a.b("arg_package_price", str20);
                        if (str21 != null) {
                            bundleB.putString("arg_additional_text", str21);
                        }
                        if (str22 != null) {
                            bundleB.putString("arg_image_ID", str22);
                        }
                        additionalDetailFragment.setArguments(bundleB);
                        q1VarBeginTransaction.g(in.swiggy.android.commonsui.ui.j.container, additionalDetailFragment, "AdditionalDetailFragment", 1);
                        q1VarBeginTransaction.d("AdditionalDetailFragment");
                    } else {
                        activity.getSupportFragmentManager().popBackStack("AdditionalDetailFragment", 0);
                    }
                    ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                }
                return Unit.f87273a;
            case 26:
                View view = (View) this.b;
                Haptic haptic = (Haptic) this.f2577c;
                in.swiggy.android.dls.addbutton.g gVar3 = (in.swiggy.android.dls.addbutton.g) this.f2578d;
                androidx.compose.runtime.h1 h1Var12 = (androidx.compose.runtime.h1) this.f2579e;
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                h1Var12.setValue(Boolean.TRUE);
                gVar3.b.invoke();
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.feature.landing.croutonbanner.b bVar3 = (in.swiggy.android.feature.landing.croutonbanner.b) this.b;
                in.swiggy.android.cappingsdk.a aVar11 = (in.swiggy.android.cappingsdk.a) this.f2577c;
                Function1 function4 = (Function1) this.f2578d;
                String str23 = (String) this.f2579e;
                bVar3.f49254c.c(CappingMode.CLICK, aVar11);
                function4.invoke(str23);
                return Unit.f87273a;
            case 28:
                Address address5 = (Address) this.b;
                String str24 = (String) this.f2577c;
                String str25 = (String) this.f2578d;
                in.swiggy.android.feature.payment.services.a aVar12 = (in.swiggy.android.feature.payment.services.a) this.f2579e;
                Location locationY5 = address5 != null ? address5.Y() : null;
                String id9 = address5 != null ? address5.getId() : null;
                if (Intrinsics.e(locationY5 != null ? Boolean.valueOf(in.swiggy.android.discovery.services.b0.P(locationY5)) : null, Boolean.TRUE) && id9 != null && id9.length() != 0) {
                    String id10 = address5.getId();
                    Double dValueOf2 = locationY5 != null ? Double.valueOf(locationY5.getLatitude()) : null;
                    Double dValueOf3 = locationY5 != null ? Double.valueOf(locationY5.getLongitude()) : null;
                    in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar13 = aVar12.f49703m;
                    in.swiggy.koordinates.compass.analytics.c cVar10 = ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVar13).f64821c;
                    Double d4 = cVar10 != null ? cVar10.f84823d : null;
                    in.swiggy.koordinates.compass.analytics.c cVar11 = ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVar13).f64821c;
                    com.facebook.appevents.internal.e.P(aVar12.f49699i, "gps_off_location_attributes", kotlin.jvm.internal.m.t().c(new in.swiggy.koordinates.compass.analytics.f(str24, str25, id10, new in.swiggy.koordinates.compass.analytics.c(id9, dValueOf2, dValueOf3, d4, cVar11 != null ? cVar11.f84824e : null, 32))));
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.commonapp_kit.feature.header.g gVar4 = (in.swiggy.android.commonapp_kit.feature.header.g) this.b;
                Function0 function5 = (Function0) this.f2577c;
                androidx.compose.runtime.h1 h1Var13 = (androidx.compose.runtime.h1) this.f2578d;
                in.swiggy.android.header_widget.analytics.b bVar4 = (in.swiggy.android.header_widget.analytics.b) this.f2579e;
                com.google.android.gms.ads.y yVarE = in.swiggy.android.header_widget.f.e(gVar4, (PmmVisualState) h1Var13.getValue(), PmmHeaderAnalyticsEvent$Interaction.CLICK);
                if (yVarE != null) {
                    bVar4.g(yVarE);
                }
                function5.invoke();
                return Unit.f87273a;
        }
    }

    public /* synthetic */ j0(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f2576a = i2;
        this.b = obj;
        this.f2577c = obj2;
        this.f2578d = obj3;
        this.f2579e = obj4;
    }

    public /* synthetic */ j0(Object obj, h0 h0Var, Object obj2, f0 f0Var) {
        this.f2576a = 0;
        this.b = obj;
        this.f2578d = h0Var;
        this.f2577c = obj2;
        this.f2579e = f0Var;
    }
}
