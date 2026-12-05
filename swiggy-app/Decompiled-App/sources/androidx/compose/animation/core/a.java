package androidx.compose.animation.core;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.location.Location;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.appsflyer.AppsFlyerLib;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.gms.internal.location.zzbp;
import com.google.android.gms.location.LocationRequest;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.PaginationState;
import in.swiggy.android.compose.screen.host.j3;
import in.swiggy.android.compose.screen.host.od;
import in.swiggy.android.compose.screen.host.t7;
import in.swiggy.android.compose.search.result.overlays.e0;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerState;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.searchresults.ListingDecoratorEngineSource;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2458a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2461e;

    public /* synthetic */ a(in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a aVar, Function1 function1, Function1 function2, androidx.compose.foundation.lazy.staggeredgrid.t tVar) {
        this.f2458a = 8;
        this.b = aVar;
        this.f2460d = function1;
        this.f2459c = function2;
        this.f2461e = tVar;
    }

    private final Object a(Object obj) {
        in.swiggy.android.instamart.discovery.landing.c cVar = (in.swiggy.android.instamart.discovery.landing.c) this.b;
        in.swiggy.android.instamart.discovery.landing.compose.screen.y0 y0Var = (in.swiggy.android.instamart.discovery.landing.compose.screen.y0) this.f2459c;
        in.swiggy.android.instamart.discovery.landing.d dVar = (in.swiggy.android.instamart.discovery.landing.d) this.f2460d;
        ArrayList arrayList = (ArrayList) this.f2461e;
        if (((Boolean) obj).booleanValue()) {
            boolean z = cVar.f53535c;
            in.swiggy.android.repositories.listing.d dVar2 = cVar.f53534a;
            if (z) {
                cVar.f53536d = true;
                ArrayList arrayList2 = dVar2.f62805f;
                arrayList2.getClass();
                ArrayList arrayList3 = dVar2.f62807h;
                arrayList3.getClass();
                LinkedHashMap linkedHashMapC = in.swiggy.android.instamart.discovery.landing.c.c(dVar, in.swiggy.android.mxn.feature.filters.a.b(arrayList2));
                LinkedHashMap linkedHashMapC2 = in.swiggy.android.instamart.discovery.landing.c.c(dVar, in.swiggy.android.mxn.feature.filters.a.g(arrayList, arrayList2));
                String strF = in.swiggy.android.mxn.feature.filters.a.f(arrayList3);
                if (StringsKt.T(strF)) {
                    strF = null;
                }
                Pair pairE = in.swiggy.android.mxn.feature.filters.a.e(arrayList2);
                in.swiggy.android.instamart.discovery.landing.compose.screen.g2 g2Var = (in.swiggy.android.instamart.discovery.landing.compose.screen.g2) y0Var.b;
                in.swiggy.android.widget.compose.kit.j1 j1Var = new in.swiggy.android.widget.compose.kit.j1(in.swiggy.android.instamart.discovery.landing.compose.screen.g2.j4(linkedHashMapC), in.swiggy.android.instamart.discovery.landing.compose.screen.g2.j4(linkedHashMapC2), strF, ((in.swiggy.android.widget.compose.kit.o1) y0Var.f53921c).f69940d);
                in.swiggy.android.instamart.discovery.landing.compose.screen.g0 g0Var = g2Var.f53725m;
                if (g0Var.a()) {
                    g2Var.R3(g0Var.f(j1Var, pairE, true));
                } else {
                    g2Var.Z3(j1Var);
                }
            }
        }
        return Unit.f87273a;
    }

    private final Object b(Object obj) {
        Context context = (Context) this.b;
        String str = (String) this.f2459c;
        String str2 = (String) this.f2461e;
        Function1 function1 = (Function1) this.f2460d;
        ((String) obj).getClass();
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(context);
        eVar.getClass();
        in.swiggy.android.commonsui.glide.d dVar = (in.swiggy.android.commonsui.glide.d) eVar.l().Y(str);
        dVar.getClass();
        if (!com.google.android.play.core.appupdate.b.v0(str2)) {
            str2 = str;
        }
        in.swiggy.android.commonsui.glide.d dVarF0 = ((in.swiggy.android.commonsui.glide.d) dVar.Y(new in.swiggy.android.commonsui.glide.a(str, str2))).p0(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.AGGRESSIVE)).f0(new in.swiggy.android.commonsui.glide.b());
        dVarF0.Q(new in.swiggy.android.mxn.bindingadapters.q(1, function1), null, dVarF0, com.bumptech.glide.util.f.f15609a);
        return Unit.f87273a;
    }

    private final Object c(Object obj) {
        in.swiggy.android.searchresults.o0 o0Var = (in.swiggy.android.searchresults.o0) this.b;
        in.swiggy.android.searchkit.h hVar = (in.swiggy.android.searchkit.h) this.f2459c;
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = (in.swiggy.android.tejas.feature.listing.navigation.model.d) this.f2460d;
        String str = (String) this.f2461e;
        List list = (List) obj;
        list.getClass();
        in.swiggy.android.feature.search.g0 g0Var = o0Var.u;
        hVar.getClass();
        str.getClass();
        int i2 = 0;
        int i3 = 0;
        for (in.swiggy.android.mvvm.base.a aVar : hVar.f63584a) {
            g0Var.getClass();
            aVar.getClass();
            if (aVar instanceof in.swiggy.android.widget.item.expandable.cta.kit.a) {
                ArrayList arrayListG0 = CollectionsKt.G0(hVar.f63584a);
                kotlin.collections.f0.y(arrayListG0, new in.swiggy.android.searchresults.p(o0Var, i2), true);
                arrayListG0.addAll(i3, list);
                ((in.swiggy.android.searchcommons.g) o0Var.K.b).f(com.swiggy.assure.v1.x0.k(str), new in.swiggy.android.searchcommons.r(arrayListG0, hVar.b, dVar, null, hVar.f63585c, null, null, 216));
                ListingDecoratorEngineSource listingDecoratorEngineSource = ListingDecoratorEngineSource.SEARCH;
                g0Var.getClass();
                in.swiggy.android.searchresults.e.b(arrayListG0, null, listingDecoratorEngineSource, g0Var, 2);
                in.swiggy.android.searchresults.o0.u4(o0Var, arrayListG0, o0Var.f3, o0Var.i3, null, false, 80);
                return Unit.f87273a;
            }
            i3++;
        }
        i3 = -1;
        ArrayList arrayListG1 = CollectionsKt.G0(hVar.f63584a);
        kotlin.collections.f0.y(arrayListG1, new in.swiggy.android.searchresults.p(o0Var, i2), true);
        arrayListG1.addAll(i3, list);
        ((in.swiggy.android.searchcommons.g) o0Var.K.b).f(com.swiggy.assure.v1.x0.k(str), new in.swiggy.android.searchcommons.r(arrayListG1, hVar.b, dVar, null, hVar.f63585c, null, null, 216));
        ListingDecoratorEngineSource listingDecoratorEngineSource2 = ListingDecoratorEngineSource.SEARCH;
        g0Var.getClass();
        in.swiggy.android.searchresults.e.b(arrayListG1, null, listingDecoratorEngineSource2, g0Var, 2);
        in.swiggy.android.searchresults.o0.u4(o0Var, arrayListG1, o0Var.f3, o0Var.i3, null, false, 80);
        return Unit.f87273a;
    }

    private final Object e(Object obj) {
        Integer intOrNull;
        in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i iVar = (in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i) this.b;
        String str = (String) this.f2459c;
        SwiggyLynxWebView swiggyLynxWebView = (SwiggyLynxWebView) this.f2460d;
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f2461e;
        Location location = (Location) obj;
        String string = iVar.f65766m.getString("location_accuracy_for_get_location", "50");
        int i2 = (string == null || (intOrNull = StringsKt.toIntOrNull(string)) == null) ? Integer.parseInt("50") : intOrNull.intValue();
        if (location == null || location.getAccuracy() > i2) {
            in.swiggy.android.repositories.interfaces.a aVar = iVar.f65762i;
            appCompatActivity.getClass();
            aVar.getClass();
            str.getClass();
            in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.h hVar = new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.h(appCompatActivity, iVar, str, swiggyLynxWebView);
            int i3 = com.google.android.gms.location.d.f21146a;
            zzbp zzbpVar = new zzbp((Activity) appCompatActivity);
            LocationRequest locationRequestA = LocationRequest.a();
            com.google.android.gms.location.g.a(100);
            locationRequestA.f21111a = 100;
            locationRequestA.f21112c = 0L;
            locationRequestA.y1(0L);
            locationRequestA.f21115f = 1;
            zzbpVar.requestLocationUpdates(locationRequestA, hVar, Looper.getMainLooper());
        } else {
            in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i.h0(location, str, swiggyLynxWebView);
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:346:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:348:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:350:0x07c2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v53, types: [androidx.lifecycle.Observer, in.swiggy.android.commonapp.search.compose.result.overlays.i] */
    /* JADX WARN: Type inference failed for: r4v24, types: [androidx.lifecycle.Observer, in.swiggy.android.commonapp.search.compose.result.overlays.h] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MenuItem menuItemM;
        Object obj2;
        AutoCloseable autoCloseable;
        boolean zIsTerminated;
        in.swiggy.android.compose.search.result.f0 f0Var;
        AutoCloseable hVar;
        Function0 function0;
        int i2 = this.f2458a;
        int i3 = 7;
        int i4 = 2;
        int i5 = 1;
        z = true;
        z = true;
        z = true;
        z = true;
        boolean z = true;
        int i6 = 0;
        Object obj3 = this.f2461e;
        Object obj4 = this.f2460d;
        Object obj5 = this.f2459c;
        Object obj6 = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) obj6;
                j jVar = (j) obj5;
                Function1 function1 = (Function1) obj4;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj3;
                h hVar2 = (h) obj;
                r.j(hVar2, bVar.f2472c);
                w2 w2Var = (w2) hVar2.f2547e;
                Object objA = b.a(bVar, w2Var.getValue());
                if (!Intrinsics.e(objA, w2Var.getValue())) {
                    ((w2) bVar.f2472c.b).setValue(objA);
                    ((w2) jVar.b).setValue(objA);
                    if (function1 != null) {
                        function1.invoke(bVar);
                    }
                    hVar2.a();
                    ref$BooleanRef.f87424a = true;
                } else if (function1 != null) {
                    function1.invoke(bVar);
                }
                return Unit.f87273a;
            case 1:
                i0 i0Var = (i0) obj5;
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) obj4;
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) obj3;
                long jLongValue = ((Long) obj).longValue();
                y2 y2Var = (y2) ((androidx.compose.runtime.h1) obj6).getValue();
                long jLongValue2 = y2Var != null ? ((Number) y2Var.getValue()).longValue() : jLongValue;
                long j2 = i0Var.f2564c;
                androidx.compose.runtime.collection.c cVar = i0Var.f2563a;
                if (j2 == Long.MIN_VALUE || ref$FloatRef.f87426a != r.i(d0Var.getCoroutineContext())) {
                    i0Var.f2564c = jLongValue;
                    Object[] objArr = cVar.f6310a;
                    int i7 = cVar.f6311c;
                    for (int i8 = 0; i8 < i7; i8++) {
                        ((h0) objArr[i8]).f2557g = true;
                    }
                    ref$FloatRef.f87426a = r.i(d0Var.getCoroutineContext());
                }
                float f2 = ref$FloatRef.f87426a;
                if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    Object[] objArr2 = cVar.f6310a;
                    int i9 = cVar.f6311c;
                    while (i6 < i9) {
                        h0 h0Var = (h0) objArr2[i6];
                        ((w2) h0Var.f2554d).setValue(h0Var.f2555e.f2518c);
                        h0Var.f2557g = true;
                        i6++;
                    }
                } else {
                    long j3 = (long) ((jLongValue2 - i0Var.f2564c) / f2);
                    Object[] objArr3 = cVar.f6310a;
                    int i10 = cVar.f6311c;
                    boolean z2 = true;
                    for (int i11 = 0; i11 < i10; i11++) {
                        h0 h0Var2 = (h0) objArr3[i11];
                        if (!h0Var2.f2556f) {
                            ((w2) h0Var2.f2559i.b).setValue(Boolean.FALSE);
                            if (h0Var2.f2557g) {
                                h0Var2.f2557g = false;
                                h0Var2.f2558h = j3;
                            }
                            long j4 = j3 - h0Var2.f2558h;
                            ((w2) h0Var2.f2554d).setValue(h0Var2.f2555e.f(j4));
                            h0Var2.f2556f = h0Var2.f2555e.c(j4);
                        }
                        if (!h0Var2.f2556f) {
                            z2 = false;
                        }
                    }
                    ((w2) i0Var.f2565d).setValue(Boolean.valueOf(!z2));
                }
                return Unit.f87273a;
            case 2:
                Ref$FloatRef ref$FloatRef2 = (Ref$FloatRef) obj6;
                androidx.compose.foundation.gestures.r0 r0Var = (androidx.compose.foundation.gestures.r0) obj5;
                androidx.compose.foundation.gestures.i1 i1Var = (androidx.compose.foundation.gestures.i1) obj4;
                androidx.activity.compose.c cVar2 = (androidx.activity.compose.c) obj3;
                h hVar3 = (h) obj;
                float fFloatValue = ((Number) ((w2) hVar3.f2547e).getValue()).floatValue() - ref$FloatRef2.f87426a;
                if (!androidx.compose.foundation.gestures.d0.c(fFloatValue)) {
                    if (!androidx.compose.foundation.gestures.d0.c(fFloatValue - r0Var.f(i1Var, fFloatValue))) {
                        hVar3.a();
                        return Unit.f87273a;
                    }
                    ref$FloatRef2.f87426a += fFloatValue;
                }
                if (((Boolean) cVar2.invoke(Float.valueOf(ref$FloatRef2.f87426a))).booleanValue()) {
                    hVar3.a();
                }
                return Unit.f87273a;
            case 3:
                Set set = (Set) obj6;
                set.add(obj5);
                return new androidx.navigation3.runtime.c(set, obj5, (Set) obj4, (androidx.compose.runtime.h1) obj3);
            case 4:
                com.google.android.exoplayer2.r rVar = (com.google.android.exoplayer2.r) obj6;
                ((androidx.compose.runtime.d0) obj).getClass();
                com.swiggy.android.dw.renderer.compose.view.a0 a0Var = new com.swiggy.android.dw.renderer.compose.view.a0((com.swiggy.android.dw.renderer.compose.view.o) obj5, rVar, (kotlinx.coroutines.d0) obj4, (com.swiggy.android.dw.schema.model.v2.g1) obj3);
                rVar.W(a0Var);
                return new androidx.activity.compose.l(8, rVar, a0Var);
            case 5:
                int iIntValue = ((Integer) obj).intValue();
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj6, (Haptic) obj5);
                ((in.swiggy.android.accounts.components.data.pastOrdersServiceLines.a) ((List) obj4).get(iIntValue)).f29424c.invoke();
                ((s2) ((androidx.compose.runtime.g1) obj3)).j(iIntValue);
                return Unit.f87273a;
            case 6:
                in.swiggy.android.commonapp.search.compose.result.o oVar = (in.swiggy.android.commonapp.search.compose.result.o) obj5;
                in.swiggy.android.widget.compose.kit.i iVar = (in.swiggy.android.widget.compose.kit.i) obj;
                iVar.getClass();
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = ((in.swiggy.android.commonapp.search.compose.result.d0) obj6).f31491l;
                in.swiggy.android.commonapp.search.compose.result.v vVar = new in.swiggy.android.commonapp.search.compose.result.v((Ref$BooleanRef) obj3, (in.swiggy.android.accounts.components.ui.header.m) obj4, i6);
                ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) aVar.f73383c;
                if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.p) {
                    in.swiggy.android.widget.dish.compose.kit.r rVar2 = ((in.swiggy.android.widget.dish.compose.kit.p) iVar).f70936a;
                    in.swiggy.android.commonapp.search.compose.result.t tVar = (in.swiggy.android.commonapp.search.compose.result.t) aVar.b;
                    if (((Boolean) vVar.invoke()).booleanValue()) {
                        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar2 = rVar2.f70940a;
                        Function0 function2 = rVar2.f70945g;
                        Function0 function3 = rVar2.f70944f;
                        String str = rVar2.f70941c;
                        MenuItem menuItem = aVar2.getMenuItem().getMenuItem();
                        Restaurant restaurant = aVar2.getMenuItem().getRestaurant();
                        int i12 = in.swiggy.android.commonapp.search.compose.result.m.f31592a[rVar2.b.ordinal()];
                        if (i12 == 1) {
                            String str2 = restaurant.mId;
                            in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str2 != null ? str2 : "").getCart();
                            ArrayList arrayListB = cart.B();
                            if (arrayListB.isEmpty()) {
                                i5 = 0;
                            } else {
                                Iterator it = arrayListB.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        MenuItemInCart menuItemInCart = (MenuItemInCart) it.next();
                                        if (menuItemInCart == null || (menuItemM = menuItemInCart.m()) == null || !menuItemM.B()) {
                                        }
                                    } else {
                                        i5 = 0;
                                    }
                                }
                            }
                            if (!rVar2.f70943e || cart.isEmpty() || i5 == 0 || menuItem.B()) {
                                function3.invoke();
                                List comboItems = aVar2.getComboItems();
                                if (comboItems == null || comboItems.isEmpty()) {
                                    tVar.s(menuItem, restaurant, str, new in.swiggy.android.commonapp.search.compose.result.l(vVar, aVar, restaurant, menuItem, rVar2, cart.c0(menuItem), cart.S(), oVar, aVar2));
                                } else {
                                    MenuComboEntity menuComboEntity = aVar2.getMenuComboEntity();
                                    tVar.d(menuComboEntity != null ? menuComboEntity.getData() : null, restaurant, str);
                                    function2.invoke();
                                }
                            } else {
                                boolean zU = cart.U(restaurant.mId);
                                in.swiggy.android.listingkit.interfaces.x xVarM = tVar.m();
                                if (xVarM != null) {
                                    xVarM.u(menuItem, restaurant, zU);
                                }
                            }
                        } else {
                            if (i12 != 2) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            function3.invoke();
                            List comboItems2 = aVar2.getComboItems();
                            if (comboItems2 == null || comboItems2.isEmpty()) {
                                tVar.e(menuItem, restaurant, str);
                            } else {
                                MenuComboEntity menuComboEntity2 = aVar2.getMenuComboEntity();
                                tVar.g(menuComboEntity2 != null ? menuComboEntity2.getData() : null, restaurant, str);
                            }
                            function2.invoke();
                        }
                    }
                } else if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.n0) {
                    in.swiggy.android.widget.dish.compose.kit.n0 n0Var = (in.swiggy.android.widget.dish.compose.kit.n0) iVar;
                    if (((Boolean) vVar.invoke()).booleanValue()) {
                        MenuItem menuItem2 = n0Var.f70929a;
                        Restaurant restaurant2 = n0Var.b;
                        String str3 = restaurant2.mId;
                        ICartService cartServiceForRestaurant = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str3 != null ? str3 : "");
                        ((in.swiggy.android.commonapp.search.compose.result.t) aVar.b).t(new ListingMenuItem(menuItem2, restaurant2, null, null, null, 28, null), null, n0Var.f70930c, null, restaurant2, null, new in.swiggy.android.commonapp.search.compose.result.k(n0Var.f70932e, cartServiceForRestaurant, menuItem2, vVar, cartServiceForRestaurant.getCart().c0(menuItem2), n0Var, oVar, aVar, 0), false);
                    }
                }
                return Unit.f87273a;
            case 7:
                in.swiggy.android.accounts.components.ui.header.m mVar = (in.swiggy.android.accounts.components.ui.header.m) obj6;
                Function2 function4 = (Function2) obj5;
                in.swiggy.android.compose.search.result.filters.i0 i0Var2 = (in.swiggy.android.compose.search.result.filters.i0) obj4;
                String str4 = (String) obj;
                str4.getClass();
                if (((Ref$BooleanRef) obj3).f87424a && ((Boolean) mVar.invoke()).booleanValue()) {
                    function4.invoke(i0Var2, str4);
                }
                return Unit.f87273a;
            case 8:
                in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a aVar3 = (in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a) obj6;
                androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                lVar.getClass();
                ArrayList arrayList = aVar3.b;
                lVar.n(arrayList.size(), null, new in.swiggy.android.accounts.components.ui.screen.s(2, arrayList), new androidx.compose.runtime.internal.f(new in.swiggy.android.compose.instamart.giftcard.orders.ui.j(arrayList, (Function1) obj4, (Function1) obj5, (androidx.compose.foundation.lazy.staggeredgrid.t) obj3, 0), true, 2039820996));
                if (aVar3.f33465c == PaginationState.LoadingMore) {
                    androidx.compose.foundation.lazy.l.m(lVar, null, in.swiggy.android.compose.instamart.giftcard.orders.ui.a.f33406a, 3);
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.android.compose.search.state.l lVar2 = (in.swiggy.android.compose.search.state.l) obj6;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) obj5;
                ((androidx.compose.runtime.d0) obj).getClass();
                final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar4 = ((in.swiggy.android.compose.search.navigation.c0) obj4).f36351l;
                in.swiggy.android.compose.search.navigation.t tVar2 = new in.swiggy.android.compose.search.navigation.t((in.swiggy.android.compose.search.navigation.a0) obj3, 0);
                lifecycleOwner.getClass();
                final in.swiggy.android.commonapp.search.compose.result.overlays.k kVar = lVar2.f37525m;
                final in.swiggy.android.commonapp.search.compose.result.r rVar3 = new in.swiggy.android.commonapp.search.compose.result.r(24, lVar2, tVar2);
                kVar.getClass();
                if (kVar.f31646i) {
                    defpackage.e.f("Check failed.");
                    return null;
                }
                AutoCloseable autoCloseable2 = kVar.f31650m;
                if (autoCloseable2 != null) {
                    if (autoCloseable2 instanceof AutoCloseable) {
                        autoCloseable2.close();
                    } else if (autoCloseable2 instanceof ExecutorService) {
                        ExecutorService executorService = (ExecutorService) autoCloseable2;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            Object[] objArr4 = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (objArr4 == false) {
                                        executorService.shutdownNow();
                                        objArr4 = true;
                                    }
                                }
                            }
                            if (objArr4 != false) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else if (autoCloseable2 instanceof TypedArray) {
                        ((TypedArray) autoCloseable2).recycle();
                    } else if (autoCloseable2 instanceof MediaMetadataRetriever) {
                        ((MediaMetadataRetriever) autoCloseable2).release();
                    } else {
                        if (!(autoCloseable2 instanceof MediaDrm)) {
                            kotlinx.io.a.w();
                            return null;
                        }
                        ((MediaDrm) autoCloseable2).release();
                    }
                }
                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ?? r4 = new Observer() { // from class: in.swiggy.android.commonapp.search.compose.result.overlays.h
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj7) {
                        in.swiggy.android.contextualtriggerkit.models.e eVar;
                        ContextualTriggerState contextualTriggerState;
                        in.swiggy.android.contextualtriggerkit.models.a aVar5;
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar6 = aVar4;
                        AppCompatActivity appCompatActivity = (AppCompatActivity) aVar6.b;
                        in.swiggy.android.commons.utils.l lVar3 = (in.swiggy.android.commons.utils.l) obj7;
                        lVar3.getClass();
                        k kVar2 = kVar;
                        boolean z3 = kVar2.f31646i;
                        in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a aVar7 = kVar2.b;
                        if (z3) {
                            return;
                        }
                        AutoCloseable autoCloseable3 = kVar2.f31650m;
                        Object obj8 = ref$ObjectRef.f87429a;
                        if (obj8 == null) {
                            Intrinsics.l("handle");
                            throw null;
                        }
                        if (autoCloseable3 != ((AutoCloseable) obj8)) {
                            return;
                        }
                        if ((!(lVar3.f32015a instanceof in.swiggy.android.contextualtriggerkit.models.c) || ((Boolean) rVar3.invoke()).booleanValue()) && (eVar = (in.swiggy.android.contextualtriggerkit.models.e) lVar3.a()) != null) {
                            if (eVar instanceof in.swiggy.android.contextualtriggerkit.models.d) {
                                in.swiggy.android.contextualtriggerkit.models.d dVar = (in.swiggy.android.contextualtriggerkit.models.d) eVar;
                                kVar2.q(dVar.f39076a);
                                boolean z4 = dVar.b;
                                q0 q0Var = kVar2.o;
                                if (kVar2.f31646i) {
                                    return;
                                }
                                in.swiggy.android.contextualtriggerkit.models.a aVar8 = kVar2.f31649l;
                                boolean z5 = aVar8 != null && aVar8.w;
                                boolean z6 = (z5 || z4) ? false : true;
                                if (!((e0) q0Var.getValue()).b || ((e0) q0Var.getValue()).f37027c != z6) {
                                    kVar2.f31648k = z6;
                                }
                                q0Var.l(null, e0.a((e0) q0Var.getValue(), null, true, z6, z5 || z4, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 113));
                                in.swiggy.android.contextualtriggerkit.models.a aVar9 = kVar2.f31649l;
                                if (aVar9 != null) {
                                    String str5 = aVar9.f39072l;
                                    aVar7.c("explore", str5, str5, aVar9.f39073m, aVar9.v);
                                }
                                ContextualTriggerState contextualTriggerState2 = kVar2.f31647j;
                                ContextualTriggerState contextualTriggerState3 = ContextualTriggerState.Shown;
                                if (contextualTriggerState2 != contextualTriggerState3) {
                                    kVar2.f31647j = contextualTriggerState3;
                                    kVar2.f31639a.u.invoke(contextualTriggerState3);
                                    return;
                                }
                                return;
                            }
                            if (eVar instanceof in.swiggy.android.contextualtriggerkit.models.b) {
                                boolean z7 = ((in.swiggy.android.contextualtriggerkit.models.b) eVar).f39074a;
                                if (kVar2.f31646i || (contextualTriggerState = kVar2.f31647j) == ContextualTriggerState.Dismissed) {
                                    return;
                                }
                                if (z7 && contextualTriggerState == ContextualTriggerState.Shown && (aVar5 = kVar2.f31649l) != null) {
                                    aVar7.b("explore", aVar5.f39072l, true);
                                }
                                kVar2.e();
                                return;
                            }
                            if (!(eVar instanceof in.swiggy.android.contextualtriggerkit.models.c)) {
                                androidx.work.impl.model.p.j();
                                return;
                            }
                            String str6 = ((in.swiggy.android.contextualtriggerkit.models.c) eVar).f39075a;
                            if (StringsKt.K(str6, "http", false) || StringsKt.K(str6, "swiggy://", false) || StringsKt.K(str6, "swiggydiners://", false) || StringsKt.K(str6, "swiggyirctc://", false) || StringsKt.K(str6, "toing://", false)) {
                                Intent intent = new Intent(appCompatActivity, (Class<?>) HomeActivity.class);
                                intent.setAction("android.intent.action.VIEW");
                                Uri uri = Uri.parse(str6);
                                uri.getClass();
                                intent.setData(uri);
                                intent.addFlags(603979776);
                                ((in.swiggy.android.deeplink.c) aVar6.f73123c).a(intent, appCompatActivity, true);
                            }
                        }
                    }
                };
                ?? r0 = new Observer() { // from class: in.swiggy.android.commonapp.search.compose.result.overlays.i
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj7) {
                        ((Boolean) obj7).getClass();
                        k kVar2 = kVar;
                        if (kVar2.f31646i) {
                            return;
                        }
                        AutoCloseable autoCloseable3 = kVar2.f31650m;
                        Object obj8 = ref$ObjectRef.f87429a;
                        if (obj8 == null) {
                            Intrinsics.l("handle");
                            throw null;
                        }
                        if (autoCloseable3 == ((AutoCloseable) obj8)) {
                            kVar2.f31639a.f();
                        }
                    }
                };
                in.swiggy.android.commonapp.search.compose.result.overlays.j jVar2 = new in.swiggy.android.commonapp.search.compose.result.overlays.j(kVar, r4, r0);
                ref$ObjectRef.f87429a = jVar2;
                kVar.f31650m = jVar2;
                kVar.n = rVar3;
                kVar.f31639a.f41770k.observe(lifecycleOwner, r4);
                if (kVar.f31646i) {
                    obj2 = ref$ObjectRef.f87429a;
                    if (obj2 != null) {
                        Intrinsics.l("handle");
                        throw null;
                    }
                    autoCloseable = (AutoCloseable) obj2;
                } else {
                    AutoCloseable autoCloseable3 = kVar.f31650m;
                    Object obj7 = ref$ObjectRef.f87429a;
                    if (obj7 == null) {
                        Intrinsics.l("handle");
                        throw null;
                    }
                    if (autoCloseable3 != ((AutoCloseable) obj7)) {
                        obj2 = ref$ObjectRef.f87429a;
                        if (obj2 != null) {
                            Intrinsics.l("handle");
                            throw null;
                        }
                        autoCloseable = (AutoCloseable) obj2;
                    } else {
                        kVar.f31642e.f41757d.observe(lifecycleOwner, r0);
                        Object obj8 = ref$ObjectRef.f87429a;
                        if (obj8 == null) {
                            Intrinsics.l("handle");
                            throw null;
                        }
                        autoCloseable = (AutoCloseable) obj8;
                    }
                }
                return new in.swiggy.android.compose.search.navigation.y(autoCloseable, 0);
            case 10:
                in.swiggy.android.compose.search.navigation.i0 i0Var3 = (in.swiggy.android.compose.search.navigation.i0) obj6;
                in.swiggy.android.compose.search.result.n0 n0Var2 = (in.swiggy.android.compose.search.result.n0) obj5;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj4;
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) obj3;
                in.swiggy.android.compose.search.core.o0 o0Var = (in.swiggy.android.compose.search.core.o0) obj;
                o0Var.getClass();
                boolean z3 = o0Var instanceof in.swiggy.android.compose.search.core.i0;
                if (z3 && i0Var3.a()) {
                    in.swiggy.android.compose.search.result.f0 f0Var2 = (in.swiggy.android.compose.search.result.f0) h1Var.getValue();
                    if ((f0Var2 != null ? f0Var2.f36596g : null) == ((in.swiggy.android.compose.search.core.i0) o0Var).f36113a && (f0Var = (in.swiggy.android.compose.search.result.f0) h1Var.getValue()) != null) {
                        ((in.swiggy.android.compose.search.navigation.j) h1Var2.getValue()).b.invoke(new in.swiggy.android.compose.search.core.f0(((in.swiggy.android.compose.search.navigation.j) h1Var2.getValue()).f36384a.f34590g, f0Var.f36591a));
                    }
                }
                in.swiggy.android.compose.search.result.m mVar2 = n0Var2.w;
                if (!z3 && !(o0Var instanceof in.swiggy.android.compose.search.core.e0) && !(o0Var instanceof in.swiggy.android.compose.search.core.h) && !(o0Var instanceof in.swiggy.android.compose.search.core.k0) && !(o0Var instanceof in.swiggy.android.compose.search.core.l0) && !(o0Var instanceof in.swiggy.android.compose.search.core.b0) && !(o0Var instanceof in.swiggy.android.compose.search.core.j0) && !(o0Var instanceof in.swiggy.android.compose.search.core.g0) && !(o0Var instanceof in.swiggy.android.compose.search.core.c0) && !(o0Var instanceof in.swiggy.android.compose.search.core.d0)) {
                    ((in.swiggy.android.compose.search.navigation.j) h1Var2.getValue()).b.invoke(o0Var);
                } else if (n0Var2.T3()) {
                    if (z3) {
                        in.swiggy.android.compose.search.core.i0 i0Var4 = (in.swiggy.android.compose.search.core.i0) o0Var;
                        mVar2.s(i0Var4.f36113a, i0Var4.b);
                    } else if (o0Var instanceof in.swiggy.android.compose.search.core.e0) {
                        in.swiggy.android.compose.search.core.e0 e0Var = (in.swiggy.android.compose.search.core.e0) o0Var;
                        in.swiggy.android.compose.search.result.b0 b0Var = e0Var.f36090a;
                        mVar2.c(b0Var, e0Var.b, e0Var.f36091c);
                        mVar2.u(b0Var, e0Var.f36093e);
                        mVar2.A(b0Var, e0Var.f36092d, e0Var.f36094f);
                    } else if (o0Var instanceof in.swiggy.android.compose.search.core.h) {
                        mVar2.t(((in.swiggy.android.compose.search.core.h) o0Var).f36110a);
                    } else if (o0Var instanceof in.swiggy.android.compose.search.core.k0) {
                        mVar2.i(((in.swiggy.android.compose.search.core.k0) o0Var).f36117a);
                    } else if (o0Var instanceof in.swiggy.android.compose.search.core.l0) {
                        mVar2.k(((in.swiggy.android.compose.search.core.l0) o0Var).f36119a);
                    } else if (o0Var instanceof in.swiggy.android.compose.search.core.b0) {
                        in.swiggy.android.compose.search.core.b0 b0Var2 = (in.swiggy.android.compose.search.core.b0) o0Var;
                        mVar2.M(b0Var2.f36081a, b0Var2.b);
                    } else if (o0Var instanceof in.swiggy.android.compose.search.core.j0) {
                        in.swiggy.android.widget.compose.kit.h0 h0Var3 = ((in.swiggy.android.compose.search.core.j0) o0Var).f36115a;
                        mVar2.getClass();
                        h0Var3.getClass();
                        kotlinx.coroutines.flow.q0 q0Var = mVar2.c0;
                        if (q0Var.getValue() == h0Var3) {
                            q0Var.k(null);
                        }
                    } else if (o0Var instanceof in.swiggy.android.compose.search.core.g0) {
                        mVar2.Q((in.swiggy.android.compose.search.core.g0) o0Var);
                    } else if (o0Var instanceof in.swiggy.android.compose.search.core.c0) {
                        in.swiggy.android.compose.search.core.c0 c0Var = (in.swiggy.android.compose.search.core.c0) o0Var;
                        mVar2.w(c0Var.f36084a, c0Var.b);
                    } else if (o0Var instanceof in.swiggy.android.compose.search.core.d0) {
                        in.swiggy.android.compose.search.core.d0 d0Var2 = (in.swiggy.android.compose.search.core.d0) o0Var;
                        mVar2.x(d0Var2.f36087a, d0Var2.b);
                    }
                }
                return Unit.f87273a;
            case 11:
                in.swiggy.android.compose.search.result.n0 n0Var3 = (in.swiggy.android.compose.search.result.n0) obj6;
                ((androidx.compose.runtime.d0) obj).getClass();
                in.swiggy.android.commonapp.search.compose.result.overlays.g gVar = ((in.swiggy.android.compose.search.navigation.j0) obj5).f36395k;
                in.swiggy.android.compose.search.navigation.e0 e0Var2 = new in.swiggy.android.compose.search.navigation.e0((in.swiggy.android.compose.search.navigation.i0) obj3, i6);
                in.swiggy.android.compose.search.navigation.a aVar5 = ((in.swiggy.android.compose.search.navigation.i) obj4).f36378d;
                in.swiggy.android.commonapp.search.compose.result.overlays.f fVar = n0Var3.f36930d;
                in.swiggy.android.commonapp.search.compose.result.r rVar4 = new in.swiggy.android.commonapp.search.compose.result.r(14, n0Var3, e0Var2);
                in.swiggy.android.compose.search.result.k0 k0Var = new in.swiggy.android.compose.search.result.k0(n0Var3, i4);
                in.swiggy.android.compose.search.result.l0 l0Var = new in.swiggy.android.compose.search.result.l0(i6, n0Var3, gVar);
                fVar.getClass();
                if (fVar.f31621f) {
                    hVar = new in.swiggy.android.commonapp.search.compose.result.overlays.c();
                } else {
                    fVar.a(true);
                    in.swiggy.android.accounts.fragmentservices.impl.e eVar = new in.swiggy.android.accounts.fragmentservices.impl.e(rVar4, k0Var, aVar5, l0Var, 2);
                    fVar.f31622g = eVar;
                    hVar = new in.swiggy.android.commonapp.search.compose.result.h(i5, fVar, eVar);
                }
                return new in.swiggy.android.compose.search.navigation.y(hVar, 1);
            case 12:
                in.swiggy.android.compose.search.result.overlays.f fVar2 = (in.swiggy.android.compose.search.result.overlays.f) obj6;
                androidx.compose.ui.semantics.b0 b0Var3 = (androidx.compose.ui.semantics.b0) obj;
                b0Var3.getClass();
                androidx.compose.ui.semantics.y.h(b0Var3, fVar2.b);
                androidx.compose.ui.semantics.y.l(b0Var3, 0);
                androidx.compose.ui.semantics.y.e(b0Var3, fVar2.b, new in.swiggy.android.accounts.components.ui.header.m(23, (androidx.compose.runtime.h1) obj5, (androidx.compose.runtime.h1) obj4, (androidx.compose.runtime.h1) obj3));
                return Unit.f87273a;
            case 13:
                in.swiggy.android.compose.search.result.f0 f0Var3 = (in.swiggy.android.compose.search.result.f0) obj6;
                androidx.compose.runtime.h1 h1Var3 = (androidx.compose.runtime.h1) obj5;
                androidx.compose.runtime.h1 h1Var4 = (androidx.compose.runtime.h1) obj4;
                androidx.compose.runtime.h1 h1Var5 = (androidx.compose.runtime.h1) obj3;
                androidx.compose.ui.unit.m mVar3 = (androidx.compose.ui.unit.m) obj;
                if (((int) (mVar3.f8737a & 4294967295L)) > 0 && ((Boolean) h1Var3.getValue()).booleanValue()) {
                    in.swiggy.android.compose.search.result.f0 f0Var4 = (in.swiggy.android.compose.search.result.f0) h1Var4.getValue();
                    if ((f0Var4 != null ? f0Var4.f36592c : null) == f0Var3.f36592c) {
                        ((Function1) h1Var5.getValue()).invoke(new in.swiggy.android.compose.search.core.b0(f0Var3.f36592c, (int) (4294967295L & mVar3.f8737a)));
                    }
                }
                return Unit.f87273a;
            case 14:
                in.swiggy.android.composer.feature.manageAddress.state.g gVar2 = (in.swiggy.android.composer.feature.manageAddress.state.g) obj6;
                in.swiggy.android.composer.feature.manageAddress.state.e eVar2 = (in.swiggy.android.composer.feature.manageAddress.state.e) obj5;
                List list = (List) obj4;
                in.swiggy.android.composer.feature.manageAddress.state.a aVar6 = (in.swiggy.android.composer.feature.manageAddress.state.a) obj3;
                androidx.compose.foundation.lazy.l lVar3 = (androidx.compose.foundation.lazy.l) obj;
                lVar3.getClass();
                if (gVar2 != null) {
                    androidx.compose.foundation.lazy.l.m(lVar3, null, new androidx.compose.runtime.internal.f(new in.swiggy.android.composer.feature.manageAddress.c(gVar2, i6), true, 358016827), 3);
                }
                if (eVar2 != null) {
                    androidx.compose.foundation.lazy.l.m(lVar3, null, new androidx.compose.runtime.internal.f(new androidx.compose.foundation.gestures.v(eVar2, 18), true, -963380237), 3);
                }
                List list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    lVar3.n(list.size(), null, new in.swiggy.address.ui.editaddressV2.j(list, 6), new androidx.compose.runtime.internal.f(new in.swiggy.address.ui.editaddressV2.l(list, i4), true, 802480018));
                }
                if (aVar6 != null) {
                    androidx.compose.foundation.lazy.l.m(lVar3, null, new androidx.compose.runtime.internal.f(new androidx.compose.foundation.gestures.v(aVar6, 19), true, 429727914), 3);
                }
                return Unit.f87273a;
            case 15:
                androidx.compose.ui.focus.r rVar5 = (androidx.compose.ui.focus.r) obj6;
                androidx.compose.runtime.h1 h1Var6 = (androidx.compose.runtime.h1) obj5;
                androidx.compose.runtime.h1 h1Var7 = (androidx.compose.runtime.h1) obj4;
                androidx.compose.runtime.h1 h1Var8 = (androidx.compose.runtime.h1) obj3;
                FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                focusStateImpl.getClass();
                if (!((Boolean) h1Var6.getValue()).booleanValue()) {
                    androidx.compose.ui.focus.r.a(rVar5);
                    h1Var6.setValue(Boolean.TRUE);
                } else if (!focusStateImpl.isFocused()) {
                    Boolean bool = Boolean.FALSE;
                    h1Var7.setValue(bool);
                    h1Var8.setValue(bool);
                    h1Var6.setValue(bool);
                }
                return Unit.f87273a;
            case 16:
                in.swiggy.android.feature.landing.croutonbanner.c cVarA = ((in.swiggy.android.feature.landing.croutonbanner.b) obj6).a((List) obj, new in.swiggy.android.commonsui.ui.arch.c((in.swiggy.android.listingkit.interfaces.k) obj4, 21), in.swiggy.android.widget.list.label.di.a.n((String) obj5, new in.swiggy.android.compose.cartcrouton.f((ICartServiceProvider) obj3, 17)));
                return new in.swiggy.android.compose.mrocart.a(cVarA.f49260a, cVarA.b);
            case 17:
                String str5 = (String) obj5;
                in.swiggy.android.discovery.dynamicbottombar.c cVar3 = (in.swiggy.android.discovery.dynamicbottombar.c) obj4;
                Bundle bundle = (Bundle) obj3;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Integer num = (Integer) ((in.swiggy.android.commonsui.viewpager.b) obj6).f33014m.get(str5);
                ViewPager2 viewPager2 = cVar3.f41803a;
                in.swiggy.android.mvvm.home.services.j jVar3 = cVar3.b;
                int currentItem = viewPager2.getCurrentItem();
                if ((num == null || currentItem != num.intValue()) && num != null) {
                    cVar3.f41803a.i(num.intValue(), false);
                }
                cVar3.b(true);
                if (zBooleanValue) {
                    Fragment fragmentC = jVar3.c();
                    LynxFragment lynxFragment = fragmentC instanceof LynxFragment ? (LynxFragment) fragmentC : null;
                    if (lynxFragment != null && lynxFragment.isVisible()) {
                        Object obj9 = bundle != null ? bundle.get("lynxData") : null;
                        LynxData lynxData = obj9 instanceof LynxData ? (LynxData) obj9 : null;
                        if (lynxData != null) {
                            SwiggyLynxWebView swiggyLynxWebViewV1 = lynxFragment.v1();
                            lynxFragment.I1().c4(lynxData, swiggyLynxWebViewV1 != null ? swiggyLynxWebViewV1.getUrl() : null, str5, AppsFlyerLib.getInstance().getAppsFlyerUID(lynxFragment.requireContext()));
                        }
                    }
                    Fragment fragmentC2 = jVar3.c();
                    in.swiggy.android.discovery.interfaces.j jVar4 = fragmentC2 instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) fragmentC2 : null;
                    if (jVar4 != null) {
                        DiscoveryWrapperFragment discoveryWrapperFragment = (DiscoveryWrapperFragment) jVar4;
                        if (discoveryWrapperFragment.isVisible()) {
                            Fragment fragmentC3 = discoveryWrapperFragment.H1().c();
                            in.swiggy.android.discovery.fragment.a aVar7 = fragmentC3 instanceof in.swiggy.android.discovery.fragment.a ? (in.swiggy.android.discovery.fragment.a) fragmentC3 : null;
                            if (aVar7 != null) {
                                aVar7.H(bundle);
                            }
                        }
                    }
                    Fragment fragmentC4 = jVar3.c();
                    DiscoveryFragment discoveryFragment = fragmentC4 instanceof DiscoveryFragment ? (DiscoveryFragment) fragmentC4 : null;
                    if (discoveryFragment != null && discoveryFragment.isVisible()) {
                        discoveryFragment.H(bundle);
                    }
                }
                return Unit.f87273a;
            case 18:
                in.swiggy.android.discovery.pageviewmodels.k kVar2 = (in.swiggy.android.discovery.pageviewmodels.k) obj6;
                in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar2 = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) obj5;
                String str6 = (String) obj3;
                int iIntValue2 = ((Integer) obj).intValue();
                HashMap mapB4 = kVar2.t4().w4().b4();
                in.swiggy.android.mvvm.base.a aVarC = ((in.swiggy.android.viewmodelfactoryutils.l) kVar2.t4().M4().get()).c(iIntValue2, bVar2, (List) obj4, kVar2.t4().N2, kVar2.f42242d.c(), new in.swiggy.android.discovery.pageviewmodels.d(kVar2, i3), mapB4);
                if (aVarC == null) {
                    Object obj10 = kVar2.t4().N4().get();
                    obj10.getClass();
                    aVarC = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj10, iIntValue2, bVar2, mapB4, null, kVar2.t4().N2, null, 40);
                }
                in.swiggy.android.clusterwidget.k kVar3 = aVarC instanceof in.swiggy.android.clusterwidget.k ? (in.swiggy.android.clusterwidget.k) aVarC : null;
                if (kVar3 == null) {
                    return null;
                }
                Object obj11 = kVar2.t4().N4().get();
                obj11.getClass();
                in.swiggy.android.listingkit.widgets.c cVar4 = (in.swiggy.android.listingkit.widgets.c) obj11;
                Object obj12 = kVar2.t4().M4().get();
                obj12.getClass();
                in.swiggy.android.viewmodelfactoryutils.l lVar4 = (in.swiggy.android.viewmodelfactoryutils.l) obj12;
                HashMap map = kVar2.t4().N2;
                HashMap mapJ4 = kVar2.t4().J4();
                String strF = kVar2.t4().I4().f(StoreType.PRIMARY);
                kVar3.F0(cVar4, lVar4, map, mapJ4, strF == null ? "" : strF, kVar2.x3, mapB4);
                in.swiggy.android.clusterwidget.k kVar4 = kVar3;
                kVar4.init();
                in.swiggy.android.discovery.usecases.t1 t1VarW4 = kVar2.t4().w4();
                t1VarW4.getClass();
                str6.getClass();
                Collection<ArrayList> collectionValues = t1VarW4.w.values();
                collectionValues.getClass();
                for (ArrayList arrayList2 : collectionValues) {
                    arrayList2.getClass();
                    Iterator it2 = arrayList2.iterator();
                    int i13 = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            in.swiggy.android.mvvm.base.a aVar8 = (in.swiggy.android.mvvm.base.a) it2.next();
                            in.swiggy.android.clusterwidget.k kVar5 = aVar8 instanceof in.swiggy.android.clusterwidget.k ? (in.swiggy.android.clusterwidget.k) aVar8 : null;
                            if (!Intrinsics.e(kVar5 != null ? kVar5.x1 : null, str6)) {
                                i13++;
                            }
                        } else {
                            i13 = -1;
                        }
                    }
                    if (i13 != -1) {
                        Object obj13 = arrayList2.get(i13);
                        in.swiggy.android.clusterwidget.k kVar6 = obj13 instanceof in.swiggy.android.clusterwidget.k ? (in.swiggy.android.clusterwidget.k) obj13 : null;
                        if (kVar6 != null) {
                            kVar6.i1();
                        }
                        arrayList2.set(i13, kVar4);
                    }
                }
                return kVar4;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.commonsui.viewpager.b bVar3 = (in.swiggy.android.commonsui.viewpager.b) obj6;
                String str7 = (String) obj5;
                androidx.camera.view.c cVar5 = (androidx.camera.view.c) obj4;
                Bundle bundle2 = (Bundle) obj3;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                Integer num2 = (Integer) bVar3.f33014m.get(str7);
                ViewPager2 viewPager3 = (ViewPager2) cVar5.b;
                int currentItem2 = viewPager3.getCurrentItem();
                if ((num2 == null || currentItem2 != num2.intValue()) && num2 != null) {
                    viewPager3.i(num2.intValue(), false);
                }
                cVar5.f(true);
                if (zBooleanValue2) {
                    Fragment fragmentE = bVar3.E(viewPager3.getCurrentItem());
                    LynxFragment lynxFragment2 = fragmentE instanceof LynxFragment ? (LynxFragment) fragmentE : null;
                    if (lynxFragment2 != null) {
                        Object obj14 = bundle2 != null ? bundle2.get("lynxData") : null;
                        LynxData lynxData2 = obj14 instanceof LynxData ? (LynxData) obj14 : null;
                        if (lynxData2 != null) {
                            SwiggyLynxWebView swiggyLynxWebViewV2 = lynxFragment2.v1();
                            lynxFragment2.I1().c4(lynxData2, swiggyLynxWebViewV2 != null ? swiggyLynxWebViewV2.getUrl() : null, str7, AppsFlyerLib.getInstance().getAppsFlyerUID(lynxFragment2.requireContext()));
                        }
                    }
                }
                return Unit.f87273a;
            case 20:
                Context context = (Context) obj6;
                androidx.compose.ui.semantics.b0 b0Var4 = (androidx.compose.ui.semantics.b0) obj;
                b0Var4.getClass();
                String string = context.getString(in.swiggy.android.dls.p.cart_button_description);
                string.getClass();
                androidx.compose.ui.semantics.y.h(b0Var4, string);
                androidx.compose.ui.semantics.y.e(b0Var4, context.getString(in.swiggy.android.dls.p.cart_button_cta), new in.swiggy.android.composer.feature.referral.ui.t(25, (View) obj5, (Haptic) obj4, (in.swiggy.android.dls.addbutton.g) obj3));
                return Unit.f87273a;
            case 21:
                androidx.compose.ui.semantics.b0 b0Var5 = (androidx.compose.ui.semantics.b0) obj;
                b0Var5.getClass();
                in.swiggy.android.dls.a aVar9 = ((in.swiggy.android.dls.compose.filterchip.active.a) obj6).f44207e;
                androidx.compose.ui.semantics.y.h(b0Var5, aVar9.f43904a);
                androidx.compose.ui.semantics.y.e(b0Var5, aVar9.b, new defpackage.s((View) obj5, (Haptic) obj4, (Function0) obj3, i3));
                return Unit.f87273a;
            case 22:
                in.swiggy.android.dls.compose.superbutton.y yVar = (in.swiggy.android.dls.compose.superbutton.y) obj6;
                View view = (View) obj5;
                Haptic haptic = (Haptic) obj4;
                androidx.compose.runtime.h1 h1Var9 = (androidx.compose.runtime.h1) obj3;
                MotionEvent motionEvent = (MotionEvent) obj;
                motionEvent.getClass();
                int action = motionEvent.getAction();
                if (action == 0) {
                    if (yVar.f44522d instanceof in.swiggy.android.dls.compose.superbutton.e) {
                        in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                    }
                    h1Var9.setValue(Boolean.TRUE);
                } else if (action == 1) {
                    h1Var9.setValue(Boolean.FALSE);
                    if ((yVar.f44522d instanceof in.swiggy.android.dls.compose.superbutton.e) && (function0 = yVar.f44530l) != null) {
                        function0.invoke();
                    }
                } else if (action != 3) {
                    z = false;
                } else {
                    h1Var9.setValue(Boolean.FALSE);
                }
                return Boolean.valueOf(z);
            case 23:
                in.swiggy.android.feature.collection.compose.f fVar3 = (in.swiggy.android.feature.collection.compose.f) obj6;
                t7 t7Var = (t7) obj5;
                in.swiggy.android.compose.screen.host.s sVar = (in.swiggy.android.compose.screen.host.s) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                if (((Boolean) obj).booleanValue()) {
                    boolean z4 = fVar3.f48028c;
                    in.swiggy.android.repositories.listing.d dVar = fVar3.f48027a;
                    if (z4) {
                        fVar3.f48029d = true;
                        ArrayList arrayList4 = dVar.f62805f;
                        arrayList4.getClass();
                        ArrayList arrayList5 = dVar.f62807h;
                        arrayList5.getClass();
                        LinkedHashMap linkedHashMapA = in.swiggy.android.feature.collection.compose.f.a(sVar, in.swiggy.android.mxn.feature.filters.a.b(arrayList4));
                        LinkedHashMap linkedHashMapA2 = in.swiggy.android.feature.collection.compose.f.a(sVar, in.swiggy.android.mxn.feature.filters.a.g(arrayList3, arrayList4));
                        String strF2 = in.swiggy.android.mxn.feature.filters.a.f(arrayList5);
                        String str8 = StringsKt.T(strF2) ? null : strF2;
                        in.swiggy.android.compose.screen.host.j1 j1Var = (in.swiggy.android.compose.screen.host.j1) t7Var.b;
                        boolean z5 = ((j3) t7Var.f35608c).f35100d;
                        j1Var.w.getClass();
                        j1Var.V3(new in.swiggy.android.widget.compose.kit.j1(in.swiggy.android.compose.screen.host.v.c(linkedHashMapA), in.swiggy.android.compose.screen.host.v.c(linkedHashMapA2), str8, z5));
                    }
                }
                return Unit.f87273a;
            case 24:
                String str9 = (String) obj;
                str9.getClass();
                ((in.swiggy.android.feature.rating.sampling.viewmodel.c) obj6).B.put((String) obj5, new in.swiggy.android.feature.rating.sampling.viewmodel.b((String) obj4, (String) obj3, str9));
                return Unit.f87273a;
            case 25:
                return a(obj);
            case 26:
                return b(obj);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return c(obj);
            case 28:
                return e(obj);
            default:
                in.swiggy.android.widget.grid.compose.factory.a aVar10 = (in.swiggy.android.widget.grid.compose.factory.a) obj6;
                od odVar = (od) obj5;
                in.swiggy.android.widget.compose.kit.w1 w1Var = (in.swiggy.android.widget.compose.kit.w1) obj4;
                in.swiggy.android.mxn.feature.menu.model.a aVar11 = (in.swiggy.android.mxn.feature.menu.model.a) obj3;
                in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                if (aVar10.f71585l != odVar || aVar10.f71584k != w1Var) {
                    return Unit.f87273a;
                }
                odVar.getClass();
                aVar10.e(false, aVar11);
                fVar4.getClass();
                if (fVar4 instanceof in.swiggy.android.tejas.h) {
                    in.swiggy.android.tejas.h hVar4 = (in.swiggy.android.tejas.h) fVar4;
                    ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(((in.swiggy.android.tejas.feature.listing.l) hVar4.c()).i());
                    if (listingCardEntity != null) {
                        aVar10.d(listingCardEntity, (in.swiggy.android.tejas.feature.listing.l) hVar4.c(), null, w1Var);
                    }
                } else {
                    od odVar2 = aVar10.f71585l;
                    if (odVar2 != null) {
                        ((in.swiggy.android.widget.list.paging.c0) odVar2.b).d();
                    }
                    aVar10.a();
                }
                aVar10.n = null;
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a(Object obj, Object obj2, Serializable serializable, kotlin.f fVar, int i2) {
        this.f2458a = i2;
        this.b = obj;
        this.f2459c = obj2;
        this.f2461e = serializable;
        this.f2460d = fVar;
    }

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f2458a = i2;
        this.b = obj;
        this.f2459c = obj2;
        this.f2460d = obj3;
        this.f2461e = obj4;
    }

    public /* synthetic */ a(Ref$BooleanRef ref$BooleanRef, in.swiggy.android.accounts.components.ui.header.m mVar, Function2 function2, in.swiggy.android.compose.search.result.filters.i0 i0Var) {
        this.f2458a = 7;
        this.f2461e = ref$BooleanRef;
        this.b = mVar;
        this.f2459c = function2;
        this.f2460d = i0Var;
    }
}
