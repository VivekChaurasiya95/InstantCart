package in.swiggy.android.widget.horizontal.menu.item.compose.factory;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.imagecapture.r;
import androidx.camera.core.impl.c0;
import androidx.compose.animation.core.e1;
import androidx.compose.foundation.lazy.v;
import androidx.compose.material.f1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.Listener;
import com.amazon.identity.auth.device.api.authorization.AuthorizeResult;
import com.amazon.identity.auth.device.api.authorization.User;
import com.amazon.identity.auth.device.interactive.InteractiveListener;
import com.android.volley.AuthFailureError;
import com.android.volley.ClientError;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.m;
import com.android.volley.p;
import com.facebook.shimmer.ScreenIdleAndInViewportShimmerFrameLayout;
import com.facebook.shimmer.ScreenIdleAndInViewportShimmerInterface;
import com.google.android.exoplayer2.upstream.j0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.internal.CacheStrategy;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.o;
import com.swiggy.android.dw.schema.properties.Icon;
import com.swiggy.android.dw.schema.properties.f2;
import com.swiggy.android.dw.schema.properties.g2;
import com.wibmo.threeds2.sdk.pojo.CReq;
import com.wibmo.threeds2.sdk.ui.ChallengeHtmlActivity;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.composer.feature.referral.data.h0;
import in.swiggy.android.discovery.fragment.y;
import in.swiggy.android.dls.filterchip.dropdown.l;
import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.android.widget.rxcards.viewmodels.rig.q;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantListBadgesPosition;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.u;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.camera.core.impl.utils.futures.c, androidx.compose.foundation.lazy.layout.g, Listener, j0, OnCompleteListener, com.swiggy.android.dw.schema.mutator.a, rx.b, in.swiggy.android.commonsui.ui.fragment.f, coil.request.j, l, in.swiggy.dls.componentkit.slot.b, in.swiggy.android.dls.imageloading.f, ScreenIdleAndInViewportShimmerInterface, u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73122a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f73123c;

    public a(ArrayList arrayList, ArrayList arrayList2) {
        this.f73122a = 3;
        int size = arrayList.size();
        this.b = new int[size];
        this.f73123c = new float[size];
        for (int i2 = 0; i2 < size; i2++) {
            ((int[]) this.b)[i2] = ((Integer) arrayList.get(i2)).intValue();
            ((float[]) this.f73123c)[i2] = ((Float) arrayList2.get(i2)).floatValue();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public Object A(int i2) {
        return ((v) D().f4270k.get(i2)).f4282k;
    }

    public Bitmap B(String str, CacheStrategy cacheStrategy) {
        com.moengage.pushbase.internal.e eVar = (com.moengage.pushbase.internal.e) this.f73123c;
        t tVar = (t) this.b;
        str.getClass();
        cacheStrategy.getClass();
        if (StringsKt.T(str)) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.d(this, 17), 7);
            return null;
        }
        CacheStrategy cacheStrategy2 = CacheStrategy.MEMORY;
        if (cacheStrategy == cacheStrategy2) {
            eVar.getClass();
            Bitmap bitmap = (Bitmap) com.moengage.pushbase.internal.e.b.get(str);
            com.moengage.core.internal.logger.g.a(eVar.f24682a.a(), 0, null, null, new androidx.compose.foundation.gestures.h(9, eVar, str, bitmap), 7);
            if (bitmap != null) {
                return bitmap;
            }
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 18, this), 7);
        Bitmap bitmapO = in.swiggy.android.swiggylynx.utils.f.o(tVar.b.d().f23938d, str);
        if (bitmapO == null) {
            return null;
        }
        if (cacheStrategy == cacheStrategy2) {
            eVar.getClass();
            com.moengage.pushbase.internal.e.b.put(str, bitmapO);
            com.moengage.core.internal.logger.g.a(eVar.f24682a.a(), 0, null, null, new androidx.activity.compose.g(27, eVar, str), 7);
        }
        return bitmapO;
    }

    public MutableLiveData C() {
        return (MutableLiveData) this.f73123c;
    }

    public androidx.compose.foundation.lazy.u D() {
        androidx.compose.foundation.lazy.u uVar = (androidx.compose.foundation.lazy.u) this.b;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.l("layoutInfo");
        throw null;
    }

    public void E(MenuItem menuItem, Restaurant restaurant, MenuItemInCart menuItemInCart) {
        menuItem.getClass();
        ((MutableLiveData) this.b).setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dishkit.c(menuItem, restaurant, menuItemInCart)));
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01c7 A[LOOP:0: B:3:0x0004->B:103:0x01c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:121:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0200 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x01e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0114  */
    /* JADX WARN: Code duplicated, block: B:67:0x0117  */
    /* JADX WARN: Code duplicated, block: B:70:0x0128 A[LOOP:1: B:68:0x0122->B:70:0x0128, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x0139  */
    /* JADX WARN: Code duplicated, block: B:76:0x0140  */
    /* JADX WARN: Code duplicated, block: B:95:0x0175  */
    /* JADX WARN: Code duplicated, block: B:96:0x0182  */
    /* JADX WARN: Code duplicated, block: B:97:0x018f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0195  */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x01c7, please report this as an issue */
    public com.android.volley.e F(com.android.volley.h hVar) throws Throwable {
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar;
        int i2;
        List<com.android.volley.c> listUnmodifiableList;
        TreeMap treeMap;
        String str;
        int timeoutMs;
        VolleyError volleyError;
        int i3;
        Map map;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            com.android.volley.toolbox.a aVar2 = null;
            try {
                com.android.volley.a cacheEntry = hVar.getCacheEntry();
                if (cacheEntry == null) {
                    try {
                        map = Collections.EMPTY_MAP;
                    } catch (IOException e2) {
                        e = e2;
                        e = e;
                        if (e instanceof SocketTimeoutException) {
                            aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("socket", new TimeoutError());
                        } else {
                            if (e instanceof MalformedURLException) {
                                throw new RuntimeException("Bad URL " + hVar.getUrl(), e);
                            }
                            if (aVar2 != null) {
                                i2 = aVar2.f14922a;
                                p.c("Unexpected response code %d for %s", Integer.valueOf(i2), hVar.getUrl());
                                if (0 != 0) {
                                    listUnmodifiableList = Collections.unmodifiableList(aVar2.b);
                                    SystemClock.elapsedRealtime();
                                    if (listUnmodifiableList != null) {
                                        if (listUnmodifiableList.isEmpty()) {
                                            Map map2 = Collections.EMPTY_MAP;
                                        } else {
                                            treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                                            for (com.android.volley.c cVar : listUnmodifiableList) {
                                                treeMap.put(cVar.f14892a, cVar.b);
                                            }
                                        }
                                    }
                                    if (listUnmodifiableList != null) {
                                        Collections.unmodifiableList(listUnmodifiableList);
                                    }
                                    if (i2 != 401) {
                                        aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("auth", new AuthFailureError());
                                    } else {
                                        aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("auth", new AuthFailureError());
                                    }
                                } else {
                                    aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("network", new NetworkError());
                                }
                            } else {
                                if (!hVar.shouldRetryConnectionErrors()) {
                                    throw new NoConnectionError(e);
                                }
                                aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("connection", new NoConnectionError());
                            }
                        }
                        str = (String) aVar.f73254a;
                        m retryPolicy = hVar.getRetryPolicy();
                        timeoutMs = hVar.getTimeoutMs();
                        try {
                            volleyError = (VolleyError) aVar.b;
                            f1 f1Var = (f1) retryPolicy;
                            i3 = f1Var.f5574c + 1;
                            f1Var.f5574c = i3;
                            int i4 = f1Var.b;
                            f1Var.b = i4 + ((int) (i4 * 1.0f));
                            if (i3 > 1) {
                                throw volleyError;
                            }
                            hVar.addMarker(str + "-retry [timeout=" + timeoutMs + "]");
                        } catch (VolleyError e3) {
                            hVar.addMarker(str + "-timeout-giveup [timeout=" + timeoutMs + "]");
                            throw e3;
                        }
                    }
                } else {
                    HashMap map3 = new HashMap();
                    String str2 = cacheEntry.b;
                    if (str2 != null) {
                        map3.put("If-None-Match", str2);
                    }
                    long j2 = cacheEntry.f14881d;
                    if (j2 > 0) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
                        map3.put("If-Modified-Since", simpleDateFormat.format(new Date(j2)));
                    }
                    map = map3;
                }
                try {
                    com.android.volley.toolbox.a aVarH = ((in.swiggy.android.commonsui.ui.fragment.e) this.b).H(hVar, map);
                    try {
                        int i5 = aVarH.f14922a;
                        List listUnmodifiableList2 = Collections.unmodifiableList(aVarH.b);
                        if (i5 == 304) {
                            SystemClock.elapsedRealtime();
                            return org.slf4j.helpers.g.C(hVar, listUnmodifiableList2);
                        }
                        InputStream inputStream = (InputStream) aVarH.f14924d;
                        if (inputStream == null) {
                            inputStream = null;
                        }
                        byte[] bArrF = inputStream != null ? org.slf4j.helpers.g.F(inputStream, aVarH.f14923c, (com.android.volley.toolbox.a) this.f73123c) : new byte[0];
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (p.f14920a || jElapsedRealtime2 > 3000) {
                            p.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", hVar, Long.valueOf(jElapsedRealtime2), bArrF != null ? Integer.valueOf(bArrF.length) : "null", Integer.valueOf(i5), Integer.valueOf(((f1) hVar.getRetryPolicy()).f5574c));
                        }
                        if (i5 < 200 || i5 > 299) {
                            throw new IOException();
                        }
                        SystemClock.elapsedRealtime();
                        return new com.android.volley.e(bArrF, false, listUnmodifiableList2);
                    } catch (IOException e4) {
                        e = e4;
                        aVar2 = aVarH;
                        if (e instanceof SocketTimeoutException) {
                            aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("socket", new TimeoutError());
                        } else {
                            if (e instanceof MalformedURLException) {
                                throw new RuntimeException("Bad URL " + hVar.getUrl(), e);
                            }
                            if (aVar2 != null) {
                                i2 = aVar2.f14922a;
                                p.c("Unexpected response code %d for %s", Integer.valueOf(i2), hVar.getUrl());
                                if (0 != 0) {
                                    listUnmodifiableList = Collections.unmodifiableList(aVar2.b);
                                    SystemClock.elapsedRealtime();
                                    if (listUnmodifiableList != null) {
                                        if (listUnmodifiableList.isEmpty()) {
                                            Map map4 = Collections.EMPTY_MAP;
                                        } else {
                                            treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                                            while (r5.hasNext()) {
                                                treeMap.put(cVar.f14892a, cVar.b);
                                            }
                                        }
                                    }
                                    if (listUnmodifiableList != null) {
                                        Collections.unmodifiableList(listUnmodifiableList);
                                    }
                                    if (i2 != 401 || i2 == 403) {
                                        aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("auth", new AuthFailureError());
                                    } else {
                                        if (i2 >= 400 && i2 <= 499) {
                                            throw new ClientError();
                                        }
                                        if (i2 < 500 || i2 > 599 || !hVar.shouldRetryServerErrors()) {
                                            throw new ServerError();
                                        }
                                        aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("server", new ServerError());
                                    }
                                } else {
                                    aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("network", new NetworkError());
                                }
                            } else {
                                if (!hVar.shouldRetryConnectionErrors()) {
                                    throw new NoConnectionError(e);
                                }
                                aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("connection", new NoConnectionError());
                            }
                        }
                        str = (String) aVar.f73254a;
                        m retryPolicy2 = hVar.getRetryPolicy();
                        timeoutMs = hVar.getTimeoutMs();
                        volleyError = (VolleyError) aVar.b;
                        f1 f1Var2 = (f1) retryPolicy2;
                        i3 = f1Var2.f5574c + 1;
                        f1Var2.f5574c = i3;
                        int i6 = f1Var2.b;
                        f1Var2.b = i6 + ((int) (i6 * 1.0f));
                        if (i3 > 1) {
                            throw volleyError;
                        }
                        hVar.addMarker(str + "-retry [timeout=" + timeoutMs + "]");
                    }
                } catch (IOException e5) {
                    e = e5;
                    e = e;
                    if (e instanceof SocketTimeoutException) {
                        aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("socket", new TimeoutError());
                    } else {
                        if (e instanceof MalformedURLException) {
                            throw new RuntimeException("Bad URL " + hVar.getUrl(), e);
                        }
                        if (aVar2 != null) {
                            i2 = aVar2.f14922a;
                            p.c("Unexpected response code %d for %s", Integer.valueOf(i2), hVar.getUrl());
                            if (0 != 0) {
                                listUnmodifiableList = Collections.unmodifiableList(aVar2.b);
                                SystemClock.elapsedRealtime();
                                if (listUnmodifiableList != null) {
                                    if (listUnmodifiableList.isEmpty()) {
                                        Map map5 = Collections.EMPTY_MAP;
                                    } else {
                                        treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                                        while (r5.hasNext()) {
                                            treeMap.put(cVar.f14892a, cVar.b);
                                        }
                                    }
                                }
                                if (listUnmodifiableList != null) {
                                    Collections.unmodifiableList(listUnmodifiableList);
                                }
                                if (i2 != 401) {
                                    aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("auth", new AuthFailureError());
                                } else {
                                    aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("auth", new AuthFailureError());
                                }
                            } else {
                                aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("network", new NetworkError());
                            }
                        } else {
                            if (!hVar.shouldRetryConnectionErrors()) {
                                throw new NoConnectionError(e);
                            }
                            aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a("connection", new NoConnectionError());
                        }
                    }
                    str = (String) aVar.f73254a;
                    m retryPolicy3 = hVar.getRetryPolicy();
                    timeoutMs = hVar.getTimeoutMs();
                    volleyError = (VolleyError) aVar.b;
                    f1 f1Var3 = (f1) retryPolicy3;
                    i3 = f1Var3.f5574c + 1;
                    f1Var3.f5574c = i3;
                    int i7 = f1Var3.b;
                    f1Var3.b = i7 + ((int) (i7 * 1.0f));
                    if (i3 > 1) {
                        throw volleyError;
                    }
                    hVar.addMarker(str + "-retry [timeout=" + timeoutMs + "]");
                }
            } catch (IOException e6) {
                e = e6;
            }
            hVar.addMarker(str + "-retry [timeout=" + timeoutMs + "]");
        }
    }

    public void G(String str) {
        str.getClass();
        ((MutableLiveData) this.b).setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dishkit.e(str)));
    }

    public void H(MenuItem menuItem, int i2, HashMap map, Map map2, String str, Restaurant restaurant) {
        menuItem.getClass();
        ((MutableLiveData) this.b).setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dishkit.j(menuItem, i2, map, map2, str, restaurant)));
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        ImageView imageView = (ImageView) this.b;
        if (Intrinsics.e(imageView.getTag(imageView.getId()), (String) this.f73123c)) {
            imageView.setVisibility(8);
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public boolean a() {
        return !D().f4270k.isEmpty();
    }

    @Override // in.swiggy.android.dls.filterchip.dropdown.l
    public void b() {
        ((in.swiggy.android.view.filtergroup.c) this.b).b();
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        FragmentActivity fragmentActivityRequireActivity;
        switch (this.f73122a) {
            case 18:
                ((Function0) this.b).invoke();
                break;
            default:
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts(Constants.PACKAGE_DIR_NAME, ((AppCompatActivity) ((FragmentActivity) this.b)).getPackageName(), null));
                try {
                    Fragment fragment = (Fragment) ((in.swiggy.android.fragmentservices.impl.e) this.f73123c).f51555c.get();
                    if (fragment != null && (fragmentActivityRequireActivity = fragment.requireActivity()) != null) {
                        fragmentActivityRequireActivity.startActivityForResult(intent, 1);
                        break;
                    }
                } catch (Throwable th) {
                    w.l("LocationComponentService", th);
                }
                break;
        }
    }

    public ICartService d(Restaurant restaurant) {
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) this.b;
        String str = restaurant != null ? restaurant.mId : null;
        if (str == null) {
            str = "";
        }
        return CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str);
    }

    @Override // com.facebook.shimmer.ScreenIdleAndInViewportShimmerInterface
    public void doOnShimmerAnimationStarted() {
        Lazy lazy = in.swiggy.dls.im.componentkit.utils.e.f84340a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.b;
        if (in.swiggy.dls.im.componentkit.utils.f.b(sharedPreferences, "HANDPICKED_SESSION_KEY")) {
            return;
        }
        sharedPreferences.edit().putInt("NUMBER_OF_HANDPICKED_ANIMATION_PLAYED_IN_SESSION_KEY", sharedPreferences.getInt("NUMBER_OF_HANDPICKED_ANIMATION_PLAYED_IN_SESSION_KEY", 0) + 1).apply();
        sharedPreferences.edit().putString("HANDPICKED_SESSION_KEY", in.swiggy.dls.im.componentkit.utils.f.b).apply();
    }

    @Override // com.facebook.shimmer.ScreenIdleAndInViewportShimmerInterface
    public void doOnShimmerViewOutsideViewPort() {
        Lazy lazy = in.swiggy.dls.im.componentkit.utils.e.f84340a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.b;
        if (!in.swiggy.dls.im.componentkit.utils.f.b(sharedPreferences, "HANDPICKED_SESSION_KEY") && sharedPreferences.getInt("NUMBER_OF_HANDPICKED_ANIMATION_PLAYED_IN_SESSION_KEY", 0) < 2) {
            return;
        }
        ((ScreenIdleAndInViewportShimmerFrameLayout) this.f73123c).stopListeningShimmerInViewportAnimation();
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        switch (this.f73122a) {
            case 18:
                ((Function0) this.f73123c).invoke();
                break;
            default:
                Object obj = ((in.swiggy.android.fragmentservices.impl.e) this.f73123c).f51555c.get();
                y yVar = obj instanceof y ? (y) obj : null;
                if (yVar != null) {
                    yVar.W();
                }
                break;
        }
    }

    @Override // rx.b
    public void f(rx.j jVar) {
        try {
            CReq cReqI = com.wibmo.threeds2.sdk.ui.a.w.i();
            cReqI.setChallengeHTMLDataEntry((String) this.b);
            if (!((ChallengeHtmlActivity) this.f73123c).y.a()) {
                jVar.d();
            } else {
                com.wibmo.threeds2.sdk.ui.a.w.b(cReqI, com.wibmo.threeds2.sdk.ui.a.x);
                jVar.onNext(new Boolean(true));
            }
        } catch (Throwable th) {
            try {
                LogInstrumentation.e("wibmo.3dssdk.ChHtml", "Error: " + th, th);
                jVar.onError(th);
            } finally {
                jVar.d();
            }
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public List g(int i2, Function2 function2) {
        com.airbnb.lottie.network.d dVar = (com.airbnb.lottie.network.d) this.f73123c;
        if (dVar != null) {
            return z.c(dVar.D(i2, new e1(2, function2)));
        }
        Intrinsics.l("prefetchScope");
        throw null;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public androidx.compose.ui.unit.d getDensity() {
        return D().f4268i;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int h() {
        return ((v) CollectionsKt.U(D().f4270k)).f4273a;
    }

    @Override // in.swiggy.android.dls.filterchip.dropdown.l
    public void i(com.facebook.appevents.codeless.i iVar) {
        iVar.getClass();
        ((in.swiggy.android.view.filtergroup.c) this.b).i(iVar);
    }

    @Override // com.google.android.exoplayer2.upstream.j0
    public Object k(Uri uri, com.google.android.exoplayer2.upstream.k kVar) {
        com.google.android.exoplayer2.offline.a aVar = (com.google.android.exoplayer2.offline.a) ((j0) this.b).k(uri, kVar);
        List list = (List) this.f73123c;
        return (list == null || list.isEmpty()) ? aVar : (com.google.android.exoplayer2.offline.a) aVar.a(list);
    }

    @Override // in.swiggy.dls.componentkit.slot.b
    public void l(BadgeSlotView badgeSlotView, Enum r8) {
        RestaurantListBadgesPosition restaurantListBadgesPosition = (RestaurantListBadgesPosition) r8;
        badgeSlotView.getClass();
        restaurantListBadgesPosition.getClass();
        badgeSlotView.removeAllViews();
        ArrayList arrayList = null;
        BadgePosition badgePosition = q.f78100a[restaurantListBadgesPosition.ordinal()] == 1 ? BadgePosition.BADGE_POSITION_SEARCH_RX_SMALL_CARD_ABOVE_RX_NAME_TOING : null;
        if (badgePosition == null) {
            badgeSlotView.setVisibility(8);
            return;
        }
        List list = (List) this.b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((in.swiggy.android.tejas.commons.oldapi.models.menu.d) obj).b() == badgePosition) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((in.swiggy.android.tejas.commons.oldapi.models.menu.d) it.next()).a());
        }
        List list2 = (List) CollectionsKt.firstOrNull(arrayList3);
        if (list2 != null) {
            List<in.swiggy.android.tejas.commons.oldapi.models.menu.e> list3 = list2;
            arrayList = new ArrayList(b0.q(list3, 10));
            for (in.swiggy.android.tejas.commons.oldapi.models.menu.e eVar : list3) {
                in.swiggy.android.mxn.feature.dynamicwidget.g gVar = (in.swiggy.android.mxn.feature.dynamicwidget.g) this.f73123c;
                Context context = badgeSlotView.getContext();
                context.getClass();
                in.swiggy.android.mxn.feature.dynamicwidget.f fVarA = gVar.a(context, eVar.b());
                fVarA.a();
                arrayList.add(fVarA);
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            badgeSlotView.setVisibility(8);
            return;
        }
        badgeSlotView.setVisibility(0);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            badgeSlotView.addView(((in.swiggy.android.mxn.feature.dynamicwidget.f) it2.next()).b);
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int m(int i2) {
        return ((v) D().f4270k.get(i2)).f4273a;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int n() {
        return D().f4270k.size();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        com.google.android.play.core.splitinstall.internal.c cVar = (com.google.android.play.core.splitinstall.internal.c) this.b;
        com.google.android.gms.tasks.i iVar = (com.google.android.gms.tasks.i) this.f73123c;
        synchronized (cVar.f22790f) {
            cVar.f22789e.remove(iVar);
        }
    }

    @Override // io.reactivex.u
    public void onError(Throwable th) {
        u uVar = (u) this.b;
        try {
            uVar.onSuccess(((com.squareup.wire.a) ((io.reactivex.internal.operators.single.a) this.f73123c).f86760c).apply(th));
        } catch (Throwable th2) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
            uVar.onError(new CompositeException(th, th2));
        }
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onFailure(Throwable th) {
        r rVar = (r) this.f73123c;
        in.swiggy.android.web.intentChooser.b bVar = (in.swiggy.android.web.intentChooser.b) this.b;
        if (((androidx.camera.core.imagecapture.p) bVar.f68557c).f1398g) {
            return;
        }
        int iA = ((c0) ((ArrayList) bVar.b).get(0)).a();
        boolean z = th instanceof ImageCaptureException;
        androidx.camera.core.imagecapture.k kVar = rVar.f1403c;
        if (z) {
            androidx.camera.core.imagecapture.e eVar = new androidx.camera.core.imagecapture.e(iA, (ImageCaptureException) th);
            kVar.getClass();
            in.swiggy.android.nux.fragments.b.v();
            ((androidx.camera.core.imagecapture.a) kVar.b).f1345i.accept(eVar);
        } else {
            androidx.camera.core.imagecapture.e eVar2 = new androidx.camera.core.imagecapture.e(iA, new ImageCaptureException("Failed to submit capture request", th));
            kVar.getClass();
            in.swiggy.android.nux.fragments.b.v();
            ((androidx.camera.core.imagecapture.a) kVar.b).f1345i.accept(eVar2);
        }
        rVar.b.K();
    }

    @Override // io.reactivex.u
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        ((u) this.b).onSubscribe(bVar);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onSuccess(Object obj) {
        switch (this.f73122a) {
            case 1:
                ((r) this.f73123c).b.K();
                break;
            case 4:
                ((InteractiveListener) this.b).onSuccess(new AuthorizeResult((Bundle) this.f73123c, (User) obj));
                break;
            default:
                ((u) this.b).onSuccess(obj);
                break;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int p() {
        return ((v) CollectionsKt.c0(D().f4270k)).f4273a;
    }

    @Override // in.swiggy.android.dls.filterchip.dropdown.l
    public com.facebook.appevents.codeless.i q(com.facebook.appevents.codeless.i iVar) {
        iVar.getClass();
        return ((in.swiggy.android.view.filtergroup.c) this.b).q0(iVar);
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int r() {
        int i2 = ((v) CollectionsKt.U(D().f4270k)).o + (-D().f4271l);
        if (i2 > 0) {
            i2 = 0;
        }
        return Math.abs(i2);
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int s(int i2) {
        return ((v) D().f4270k.get(i2)).p;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int t() {
        return androidx.compose.foundation.gestures.snapping.h.e(D());
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int u() {
        v vVar = (v) CollectionsKt.c0(D().f4270k);
        return Math.abs(((vVar.o + vVar.p) + D().q) - D().f4272m);
    }

    @Override // com.swiggy.android.dw.schema.mutator.a
    public m1 v() {
        o oVar = (o) this.b;
        o oVar2 = (o) this.f73123c;
        if (oVar2 == null) {
            return oVar;
        }
        String str = oVar2.b;
        k1 k1Var = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        f2 f2Var = new f2("#000000");
        new o(str, k1Var, null, f2Var);
        return o.c(oVar, null, n.u(oVar.f26076c, oVar2.f26076c, k1Var), (Icon) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(oVar.f26077d, oVar2.f26077d, null), (g2) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(oVar.f26078e, oVar2.f26078e, f2Var), 1);
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int w() {
        return D().n;
    }

    @Override // in.swiggy.android.dls.filterchip.dropdown.l
    public in.swiggy.android.dls.filterchip.dropdown.f x(com.facebook.appevents.codeless.i iVar) {
        iVar.getClass();
        return ((in.swiggy.android.view.filtergroup.c) this.b).q2((Context) this.f73123c, iVar);
    }

    public void y() {
        ((MutableLiveData) this.b).setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.dishkit.a.f43862a));
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int z() {
        if (D().n == 0) {
            return -1;
        }
        return D().n - 1;
    }

    @Override // com.facebook.shimmer.ScreenIdleAndInViewportShimmerInterface
    public void doOnShimmerViewInsideViewPort() {
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
    }

    @Override // com.amazon.identity.auth.device.api.Listener
    public void onError(Object obj) {
        ((InteractiveListener) this.b).onError((AuthError) obj);
    }

    @Override // coil.request.j
    public void onError() {
        ((h0) this.b).f38234j.invoke();
    }

    @Override // coil.request.j
    public void onSuccess() {
        ((h0) this.f73123c).f38233i.invoke();
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int o(int i2) {
        return i2;
    }

    public /* synthetic */ a(int i2, boolean z) {
        this.f73122a = i2;
    }

    public /* synthetic */ a(Object obj, Object obj2, boolean z, int i2) {
        this.f73122a = i2;
        this.b = obj;
        this.f73123c = obj2;
    }

    public a(o oVar, o oVar2) {
        this.f73122a = 12;
        oVar.getClass();
        this.b = oVar;
        this.f73123c = oVar2;
    }

    public a(Context context) {
        this.f73122a = 13;
        context.getClass();
        this.b = context;
        this.f73123c = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(this, 9));
    }

    public a(List list, in.swiggy.android.mxn.feature.dynamicwidget.g gVar) {
        this.f73122a = 23;
        list.getClass();
        gVar.getClass();
        this.b = list;
        this.f73123c = gVar;
    }

    public a(ICartServiceProvider iCartServiceProvider, x xVar) {
        this.f73122a = 22;
        iCartServiceProvider.getClass();
        xVar.getClass();
        this.b = iCartServiceProvider;
        this.f73123c = xVar;
    }

    public a(AppCompatActivity appCompatActivity, in.swiggy.android.deeplink.c cVar) {
        this.f73122a = 15;
        appCompatActivity.getClass();
        cVar.getClass();
        this.b = appCompatActivity;
        this.f73123c = cVar;
    }

    public a(t tVar) {
        this.f73122a = 11;
        tVar.getClass();
        this.b = tVar;
        this.f73123c = new com.moengage.pushbase.internal.e(tVar);
    }

    public a(int i2) {
        this.f73122a = i2;
        switch (i2) {
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                int i3 = 15;
                this.b = new in.swiggy.dls.componentkit.snackbar.helpers.c(i3);
                this.f73123c = new in.swiggy.dls.componentkit.snackbar.helpers.c(i3);
                break;
            default:
                MutableLiveData mutableLiveData = new MutableLiveData();
                this.b = mutableLiveData;
                this.f73123c = mutableLiveData;
                break;
        }
    }

    public a(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        this.f73122a = 0;
        cVar.getClass();
        kVar.getClass();
        this.b = cVar;
        this.f73123c = kVar;
    }

    public a(in.swiggy.android.commonsui.ui.fragment.e eVar) {
        this.f73122a = 5;
        com.android.volley.toolbox.a aVar = new com.android.volley.toolbox.a();
        this.b = eVar;
        this.f73123c = aVar;
    }

    public a(MediaCodec.CryptoInfo cryptoInfo) {
        this.f73122a = 6;
        this.b = cryptoInfo;
        this.f73123c = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f73122a = i2;
        this.f73123c = obj;
        this.b = obj2;
    }

    public a(int i2, int i3) {
        this.f73122a = 3;
        this.b = new int[]{i2, i3};
        this.f73123c = new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f};
    }

    public a(int i2, int i3, int i4) {
        this.f73122a = 3;
        this.b = new int[]{i2, i3, i4};
        this.f73123c = new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f};
    }
}
