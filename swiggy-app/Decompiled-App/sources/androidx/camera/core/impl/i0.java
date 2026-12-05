package androidx.camera.core.impl;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.util.Log;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.camera.view.PreviewView$StreamState;
import androidx.databinding.DataBinderMapperImpl;
import androidx.work.DirectExecutor;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.card.MaterialCardView;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.phonepe.intent.sdk.contracts.DeviceIdListener;
import in.swiggy.android.commonapp.databinding.c2;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.filefilter.PathVisitorFileFilter;
import org.apache.commons.io.function.IOSupplier;
import qwsnv.irjuc;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i0 implements androidx.concurrent.futures.k, androidx.camera.core.q1, com.google.android.datatransport.runtime.synchronization.a, com.google.android.datatransport.runtime.scheduling.persistence.h, com.google.android.exoplayer2.util.h, io.reactivex.functions.b, androidx.asynclayoutinflater.view.e, OnCompleteListener, IOSupplier, DeviceIdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1479a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1481d;

    public /* synthetic */ i0(in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i iVar, Location location, String str, SwiggyLynxWebView swiggyLynxWebView) {
        this.f1479a = 11;
        this.b = location;
        this.f1480c = str;
        this.f1481d = swiggyLynxWebView;
    }

    public in.swiggy.android.widget.menu.cross.sell.compose.kit.s a(ListingMenuItem listingMenuItem) {
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) this.b;
        IFeatureFlags iFeatureFlags = (IFeatureFlags) this.f1480c;
        in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) this.f1481d;
        Restaurant restaurant = listingMenuItem.getRestaurant();
        MenuItem menuItem = listingMenuItem.getMenuItem();
        String str = listingMenuItem.getRestaurant().mId;
        str.getClass();
        in.swiggy.dls.componentkit.srp.d dVarY = in.swiggy.android.dish.dishviewmodels.h0.y(restaurant, menuItem, CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str), iFeatureFlags, aVar, false);
        if (dVarY == null) {
            return null;
        }
        String str2 = dVarY.f82102e;
        boolean z = dVarY.f82105h;
        return new in.swiggy.android.widget.menu.cross.sell.compose.kit.s(str2, z ? dVarY.f82104g : dVarY.f82103f, z, ((in.swiggy.android.repositories.saveablecontexts.f) aVar).Q().booleanValue());
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        in.swiggy.android.dash.timeline.c cVar = (in.swiggy.android.dash.timeline.c) this.b;
        in.swiggy.android.tejas.feature.orderdetails.a aVar = (in.swiggy.android.tejas.feature.orderdetails.a) this.f1480c;
        String str = (String) this.f1481d;
        int i2 = cVar.f40954i;
        if (i2 <= 3) {
            cVar.f40954i = i2 + 1;
            cVar.j(aVar, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0036 A[PHI: r6
  0x0036: PHI (r6v9 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason) = 
  (r6v2 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
  (r6v3 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
  (r6v4 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
  (r6v5 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
  (r6v6 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
  (r6v7 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
 binds: [B:9:0x0034, B:12:0x003e, B:15:0x0047, B:18:0x0050, B:21:0x0059, B:24:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.datatransport.runtime.scheduling.persistence.h
    /* JADX INFO: renamed from: apply */
    public Object mo1apply(Object obj) {
        com.google.android.datatransport.runtime.scheduling.persistence.j jVar = (com.google.android.datatransport.runtime.scheduling.persistence.j) this.b;
        HashMap map = (HashMap) this.f1480c;
        androidx.work.impl.model.j jVar2 = (androidx.work.impl.model.j) this.f1481d;
        ArrayList arrayList = (ArrayList) jVar2.b;
        Cursor cursor = (Cursor) obj;
        jVar.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            int i2 = cursor.getInt(1);
            LogEventDropped$Reason logEventDropped$Reason = LogEventDropped$Reason.REASON_UNKNOWN;
            if (i2 != logEventDropped$Reason.getNumber()) {
                LogEventDropped$Reason logEventDropped$Reason2 = LogEventDropped$Reason.MESSAGE_TOO_OLD;
                if (i2 == logEventDropped$Reason2.getNumber()) {
                    logEventDropped$Reason = logEventDropped$Reason2;
                } else {
                    logEventDropped$Reason2 = LogEventDropped$Reason.CACHE_FULL;
                    if (i2 == logEventDropped$Reason2.getNumber()) {
                        logEventDropped$Reason = logEventDropped$Reason2;
                    } else {
                        logEventDropped$Reason2 = LogEventDropped$Reason.PAYLOAD_TOO_BIG;
                        if (i2 == logEventDropped$Reason2.getNumber()) {
                            logEventDropped$Reason = logEventDropped$Reason2;
                        } else {
                            logEventDropped$Reason2 = LogEventDropped$Reason.MAX_RETRIES_REACHED;
                            if (i2 == logEventDropped$Reason2.getNumber()) {
                                logEventDropped$Reason = logEventDropped$Reason2;
                            } else {
                                logEventDropped$Reason2 = LogEventDropped$Reason.INVALID_PAYLOD;
                                if (i2 == logEventDropped$Reason2.getNumber()) {
                                    logEventDropped$Reason = logEventDropped$Reason2;
                                } else {
                                    logEventDropped$Reason2 = LogEventDropped$Reason.SERVER_ERROR;
                                    if (i2 == logEventDropped$Reason2.getNumber()) {
                                        logEventDropped$Reason = logEventDropped$Reason2;
                                    } else {
                                        com.facebook.appevents.internal.e.m(Integer.valueOf(i2), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                                    }
                                }
                            }
                        }
                    }
                }
            }
            long j2 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(new com.google.android.datatransport.runtime.firebase.transport.c(j2, logEventDropped$Reason));
        }
        for (Map.Entry entry : map.entrySet()) {
            int i3 = com.google.android.datatransport.runtime.firebase.transport.d.f16734c;
            new ArrayList();
            arrayList.add(new com.google.android.datatransport.runtime.firebase.transport.d((String) entry.getKey(), Collections.unmodifiableList((List) entry.getValue())));
        }
        final long jE = jVar.b.e();
        jVar2.f12629a = (com.google.android.datatransport.runtime.firebase.transport.f) jVar.e(new com.google.android.datatransport.runtime.scheduling.persistence.h() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.g
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.h
            /* JADX INFO: renamed from: apply */
            public final Object mo1apply(Object obj2) {
                long j3 = jE;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj2;
                String[] strArr = new String[0];
                Cursor cursorRawQuery = sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", strArr);
                try {
                    cursorRawQuery.moveToNext();
                    return new com.google.android.datatransport.runtime.firebase.transport.f(cursorRawQuery.getLong(0), j3);
                } finally {
                    cursorRawQuery.close();
                }
            }
        });
        jVar2.f12630c = new com.google.android.datatransport.runtime.firebase.transport.b(new com.google.android.datatransport.runtime.firebase.transport.e(jVar.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * jVar.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), com.google.android.datatransport.runtime.scheduling.persistence.a.f16807f.f16808a));
        jVar2.f12631d = (String) jVar.f16828e.get();
        return new com.google.android.datatransport.runtime.firebase.transport.a((com.google.android.datatransport.runtime.firebase.transport.f) jVar2.f12629a, Collections.unmodifiableList(arrayList), (com.google.android.datatransport.runtime.firebase.transport.b) jVar2.f12630c, (String) jVar2.f12631d);
    }

    @Override // androidx.concurrent.futures.k
    public Object attachCompleter(androidx.concurrent.futures.j jVar) {
        int i2 = this.f1479a;
        Object obj = this.f1481d;
        Object obj2 = this.f1480c;
        Object obj3 = this.b;
        int i3 = 0;
        switch (i2) {
            case 0:
                androidx.concurrent.futures.m mVar = (androidx.concurrent.futures.m) obj3;
                androidx.camera.core.impl.utils.executor.k kVar = (androidx.camera.core.impl.utils.executor.k) obj2;
                jVar.a(new androidx.activity.o(mVar, 10), kVar);
                mVar.addListener(new androidx.camera.core.impl.utils.futures.j(i3, mVar, new j0(jVar, 0)), kVar);
                return "surfaceList[" + ((ArrayList) obj) + "]";
            default:
                String str = (String) obj2;
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                jVar.a(new androidx.activity.o(atomicBoolean, 23), DirectExecutor.INSTANCE);
                ((Executor) obj3).execute(new androidx.camera.camera2.internal.compat.g(12, atomicBoolean, jVar, (Function0) obj));
                return str;
        }
    }

    @Override // androidx.asynclayoutinflater.view.e
    public void b(int i2, View view, ViewGroup viewGroup) {
        int i3 = this.f1479a;
        Object obj = this.f1481d;
        Object obj2 = this.f1480c;
        Object obj3 = this.b;
        switch (i3) {
            case 9:
                in.swiggy.android.discovery.services.y yVar = (in.swiggy.android.discovery.services.y) obj3;
                ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) obj2;
                in.swiggy.android.discovery.usecases.h1 h1Var = (in.swiggy.android.discovery.usecases.h1) obj;
                view.getClass();
                DiscoveryWrapperFragment discoveryWrapperFragment = yVar.f42432a;
                if (discoveryWrapperFragment.getView() == null) {
                    return;
                }
                view.setLayoutParams(layoutParams);
                int i4 = in.swiggy.android.commonapp_kit.databinding.b.D;
                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                in.swiggy.android.commonapp_kit.databinding.b bVar = (in.swiggy.android.commonapp_kit.databinding.b) androidx.databinding.z.e(in.swiggy.android.commonapp_kit.d.instamart_native_cart_crouton_layout, view, null);
                bVar.a0(Boolean.FALSE);
                bVar.N(89, h1Var.a());
                bVar.J(discoveryWrapperFragment);
                yVar.f42438h = bVar;
                return;
            default:
                SearchFragment searchFragment = (SearchFragment) obj3;
                ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) obj2;
                in.swiggy.android.discovery.usecases.h1 h1Var2 = (in.swiggy.android.discovery.usecases.h1) obj;
                int i5 = SearchFragment.y2;
                view.getClass();
                if (searchFragment.getView() == null) {
                    return;
                }
                view.setLayoutParams(layoutParams2);
                int i6 = in.swiggy.android.commonapp_kit.databinding.b.D;
                DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                in.swiggy.android.commonapp_kit.databinding.b bVar2 = (in.swiggy.android.commonapp_kit.databinding.b) androidx.databinding.z.e(in.swiggy.android.commonapp_kit.d.instamart_native_cart_crouton_layout, view, null);
                bVar2.a0(Boolean.FALSE);
                View view2 = bVar2.f10142e;
                bVar2.N(89, h1Var2.a());
                bVar2.J(searchFragment);
                searchFragment.r2 = bVar2;
                in.swiggy.android.searchpagecommons.interfaces.a aVar = ((in.swiggy.android.feature.search.v) searchFragment.u1()).D;
                view2.getClass();
                in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) aVar;
                lVar.getClass();
                lVar.w = view2;
                in.swiggy.android.feature.logout.a.c(view2);
                view2.addOnLayoutChangeListener(new in.swiggy.android.discovery.fragment.j(1, searchFragment, bVar2));
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                dagger.a aVar2 = searchFragment.p1;
                if (aVar2 == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                Object obj4 = aVar2.get();
                obj4.getClass();
                SharedPreferences sharedPreferences = (SharedPreferences) obj4;
                IFeatureFlags iFeatureFlags = searchFragment.n2;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                if (in.swiggy.android.instamart_tooltip_kit.u.z(sharedPreferences, iFeatureFlags, null, null) && ((in.swiggy.android.feature.search.v) searchFragment.u1()).s5()) {
                    in.swiggy.android.instamart_tooltip_kit.u.d();
                    MaterialCardView materialCardView = ((c2) searchFragment.t1()).S;
                    materialCardView.getClass();
                    FrameLayout frameLayout = ((c2) searchFragment.t1()).P;
                    frameLayout.getClass();
                    ArrayList arrayListL = kotlin.collections.a0.l(materialCardView, frameLayout);
                    in.swiggy.android.commonapp_kit.databinding.b bVar3 = searchFragment.r2;
                    if (bVar3 != null) {
                        View view3 = bVar3.f10142e;
                        view3.getClass();
                        arrayListL.add(view3);
                    }
                    in.swiggy.android.instamart_tooltip_kit.u.y(arrayListL);
                    return;
                }
                return;
        }
    }

    @Override // androidx.camera.core.q1
    public void c(androidx.camera.core.k kVar) {
        androidx.camera.view.i iVar;
        in.swiggy.android.mvvm.home.e1 e1Var = (in.swiggy.android.mvvm.home.e1) this.b;
        v vVar = (v) this.f1480c;
        androidx.camera.core.r1 r1Var = (androidx.camera.core.r1) this.f1481d;
        androidx.camera.view.h hVar = (androidx.camera.view.h) e1Var.f57568a;
        in.swiggy.android.instamart_widgets.di.b.s("PreviewView", "Preview transformation info updated. " + kVar);
        boolean z = vVar.h().c() == 0;
        androidx.camera.view.e eVar = hVar.f1995d;
        Size size = r1Var.b;
        eVar.getClass();
        in.swiggy.android.instamart_widgets.di.b.s("PreviewTransform", "Transformation info set: " + kVar + " " + size + " " + z);
        eVar.b = kVar.f1701a;
        eVar.f1984c = kVar.b;
        int i2 = kVar.f1702c;
        eVar.f1986e = i2;
        eVar.f1983a = size;
        eVar.f1987f = z;
        eVar.f1988g = kVar.f1703d;
        eVar.f1985d = kVar.f1704e;
        if (i2 == -1 || ((iVar = hVar.b) != null && (iVar instanceof androidx.camera.view.r))) {
            hVar.f1996e = true;
        } else {
            hVar.f1996e = false;
        }
        hVar.a();
    }

    public void d() {
        in.swiggy.android.mvvm.home.e1 e1Var = (in.swiggy.android.mvvm.home.e1) this.b;
        androidx.camera.view.c cVar = (androidx.camera.view.c) this.f1480c;
        v vVar = (v) this.f1481d;
        AtomicReference atomicReference = ((androidx.camera.view.h) e1Var.f57568a).f1998g;
        do {
            if (atomicReference.compareAndSet(cVar, null)) {
                cVar.i(PreviewView$StreamState.IDLE);
                break;
            }
        } while (atomicReference.get() == cVar);
        androidx.camera.core.impl.utils.futures.d dVar = (androidx.camera.core.impl.utils.futures.d) cVar.f1980f;
        if (dVar != null) {
            dVar.cancel(false);
            cVar.f1980f = null;
        }
        vVar.k().e(cVar);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a
    public Object execute() {
        com.google.android.datatransport.runtime.scheduling.a aVar = (com.google.android.datatransport.runtime.scheduling.a) this.b;
        com.google.android.datatransport.runtime.j jVar = (com.google.android.datatransport.runtime.j) this.f1480c;
        com.google.android.datatransport.runtime.i iVar = (com.google.android.datatransport.runtime.i) this.f1481d;
        com.google.android.datatransport.runtime.scheduling.persistence.j jVar2 = aVar.f16777d;
        jVar2.getClass();
        Priority priority = jVar.f16751c;
        String str = iVar.f16741a;
        String str2 = jVar.f16750a;
        String strC = com.facebook.appevents.internal.e.C("SQLiteEventStore");
        if (Log.isLoggable(strC, 3)) {
            LogInstrumentation.d(strC, "Storing event with priority=" + priority + ", name=" + str + " for destination " + str2);
        }
        ((Long) jVar2.e(new com.google.android.datatransport.runtime.scheduling.persistence.f(1, jVar2, iVar, jVar))).getClass();
        aVar.f16775a.L(jVar, 1, false);
        return null;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public Object get() {
        return ((PathVisitorFileFilter) this.b).lambda$accept$0((Path) this.f1480c, (BasicFileAttributes) this.f1481d);
    }

    @Override // com.google.android.exoplayer2.util.h
    public void invoke(Object obj) {
        ((com.google.android.exoplayer2.analytics.c) obj).onTracksChanged((com.google.android.exoplayer2.analytics.a) this.b, (com.google.android.exoplayer2.source.m1) this.f1480c, (com.google.android.exoplayer2.trackselection.s) this.f1481d);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        Location location = (Location) this.b;
        String str = (String) this.f1480c;
        SwiggyLynxWebView swiggyLynxWebView = (SwiggyLynxWebView) this.f1481d;
        task.getClass();
        in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i.h0(location, str, swiggyLynxWebView);
    }

    @Override // com.phonepe.intent.sdk.contracts.DeviceIdListener
    public void onDeviceIdAvailable(String str) {
        ((irjuc) this.b).irjuc((Map) this.f1480c, (irjuc.InterfaceC0148irjuc) this.f1481d, str);
    }

    public /* synthetic */ i0(int i2, Object obj, Object obj2, Object obj3) {
        this.f1479a = i2;
        this.b = obj;
        this.f1480c = obj2;
        this.f1481d = obj3;
    }
}
