package com.google.net.cronet.okhttptransport;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.o1;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.w1;
import androidx.compose.runtime.h1;
import androidx.emoji2.text.w;
import androidx.emoji2.text.x;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.google.android.exoplayer2.upstream.j0;
import com.google.android.gms.ads.internal.client.r;
import com.google.android.gms.common.api.internal.z;
import com.google.android.gms.internal.base.zao;
import com.moengage.core.internal.model.t;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.payuanalytics.analytics.factory.AnalyticsFactory;
import com.payu.payuanalytics.analytics.model.AnalyticsConfig;
import com.payu.payuanalytics.analytics.model.AnalyticsType;
import com.payu.payuanalytics.analytics.model.PayUAnalytics;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.swiggy.android.dw.schema.model.v2.e0;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.a4;
import com.swiggy.android.dw.schema.properties.i4;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.p4;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.x2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.common_component_kit.nudgecallout.ui.NudgeCallOutView;
import io.ktor.client.engine.okhttp.StreamAdapterIOException;
import io.ktor.client.network.sockets.ConnectTimeoutException;
import io.ktor.client.plugins.f0;
import io.ktor.client.plugins.g0;
import io.ktor.http.Url;
import java.io.File;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.s;
import org.bouncycastle.math.ec.v;
import org.chromium.net.CronetEngine;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.SerializationException;

/* JADX INFO: loaded from: classes4.dex */
public class b implements androidx.emoji2.text.o, com.google.android.exoplayer2.source.hls.playlist.p, com.swiggy.android.dw.schema.mutator.a, in.swiggy.android.dls.imageloading.b, in.swiggy.android.dls.imageloading.f, Callback, v, org.jsoup.select.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f23455a;
    public Object b;

    public b(Activity activity) {
        this.b = null;
        this.f23455a = activity;
        AnalyticsConfig analyticsConfig = new AnalyticsConfig();
        analyticsConfig.setInitiatorIdentifier("com.wibmo");
        this.b = (PayUAnalytics) new AnalyticsFactory(activity.getBaseContext(), analyticsConfig).getAnalyticsClass(AnalyticsType.PAYU_ANALYTICS);
    }

    public static String d(long j2) {
        return String.valueOf((System.currentTimeMillis() - j2) / 1000.0d);
    }

    public static void e(Activity activity, String str, String str2, String str3, String str4, String str5) {
        try {
            new b(activity).h(str2, str3, str4, str5, null, str);
        } catch (JSONException e2) {
            e2.toString();
        }
    }

    public static void f(Activity activity, String str, String str2, String str3, String str4, String str5, String str6) {
        try {
            new b(activity).h(str2, str3, str4, str5, str6, str);
        } catch (JSONException e2) {
            e2.toString();
        }
    }

    public Bitmap A(String str, String str2) {
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) this.b;
        str2.getClass();
        try {
            String strM = com.moengage.core.internal.utils.d.m(str2);
            if (!aVar.G(str, strM)) {
                return null;
            }
            String absolutePath = new File(((String) aVar.f73383c) + IOUtils.DIR_SEPARATOR_UNIX + str + IOUtils.DIR_SEPARATOR_UNIX + strM).getAbsolutePath();
            absolutePath.getClass();
            return BitmapFactoryInstrumentation.decodeFile(absolutePath);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(((t) this.f23455a).a(), 1, th, null, new com.moengage.richnotification.internal.builder.i(this, 15), 4);
            return null;
        }
    }

    public in.swiggy.android.crosspollination.a B() {
        String str;
        Long l2;
        in.swiggy.android.feature.crosspollination.a aVar = (in.swiggy.android.feature.crosspollination.a) this.f23455a;
        aVar.a();
        PriorityQueue priorityQueue = aVar.f48278c;
        Pair pair = (priorityQueue.isEmpty() || (str = (String) priorityQueue.peek()) == null || (l2 = (Long) aVar.b.get(str)) == null) ? null : new Pair(str, l2);
        if (pair == null) {
            return null;
        }
        return new in.swiggy.android.crosspollination.a((String) pair.f87263a, ((Number) pair.b).longValue());
    }

    public boolean C(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
        if (linkedHashMap.containsKey(str)) {
            return ((u1) linkedHashMap.get(str)).f1543e;
        }
        return false;
    }

    public void D(MutableLiveData mutableLiveData) {
        mutableLiveData.getClass();
        mutableLiveData.observe((LifecycleOwner) this.b, new in.swiggy.android.commons.utils.m(new in.swiggy.android.nux.login.b(this, 27)));
    }

    public int E(CaptureRequest captureRequest, androidx.camera.core.impl.utils.executor.k kVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f23455a).setRepeatingRequest(captureRequest, new androidx.camera.camera2.internal.o(kVar, captureCallback), ((androidx.camera.camera2.internal.compat.j) this.b).f972a);
    }

    public void F(String str, o1 o1Var, w1 w1Var, androidx.camera.core.impl.g gVar, List list) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
        if (linkedHashMap.containsKey(str)) {
            u1 u1Var = new u1(o1Var, w1Var, gVar, list);
            u1 u1Var2 = (u1) linkedHashMap.get(str);
            u1Var.f1543e = u1Var2.f1543e;
            u1Var.f1544f = u1Var2.f1544f;
            linkedHashMap.put(str, u1Var);
        }
    }

    public void G() {
        z zVar = (z) ((androidx.camera.core.impl.utils.futures.j) this.b).f1592c;
        zVar.f20678c.set(null);
        zao zaoVar = zVar.f20682g.n;
        zaoVar.sendMessage(zaoVar.obtainMessage(3));
        Dialog dialog = (Dialog) this.f23455a;
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        String str;
        NudgeCallOutView nudgeCallOutView = (NudgeCallOutView) this.f23455a;
        in.swiggy.dls.common_component_kit.model.k kVar = nudgeCallOutView.model;
        if (kVar == null || (str = kVar.f79669l) == null) {
            return;
        }
        ((ImageView) this.b).setBackgroundColor(NudgeCallOutView.u(nudgeCallOutView, str));
    }

    @Override // org.jsoup.select.n
    public void a(org.jsoup.nodes.n nVar, int i2) {
        if (nVar.p().equals("#text")) {
            return;
        }
        try {
            nVar.s((Appendable) this.f23455a, i2, (org.jsoup.nodes.f) this.b);
        } catch (IOException e2) {
            throw new SerializationException(e2);
        }
    }

    @Override // androidx.emoji2.text.o
    public boolean b(CharSequence charSequence, int i2, int i3, w wVar) {
        if ((wVar.f10603c & 4) > 0) {
            return true;
        }
        if (((androidx.emoji2.text.z) this.f23455a) == null) {
            this.f23455a = new androidx.emoji2.text.z(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((com.moengage.core.internal.utils.a) this.b).getClass();
        ((androidx.emoji2.text.z) this.f23455a).setSpan(new x(wVar), i2, i3, 33);
        return true;
    }

    @Override // org.jsoup.select.n
    public void c(org.jsoup.nodes.n nVar, int i2) {
        try {
            nVar.r((Appendable) this.f23455a, i2, (org.jsoup.nodes.f) this.b);
        } catch (IOException e2) {
            throw new SerializationException(e2);
        }
    }

    public void g(com.google.android.gms.measurement.internal.v vVar) {
        this.b = vVar;
    }

    @Override // androidx.emoji2.text.o
    public Object getResult() {
        return (androidx.emoji2.text.z) this.f23455a;
    }

    public void h(String str, String str2, String str3, String str4, String str5, String str6) throws JSONException {
        String str7;
        Activity activity = (Activity) this.f23455a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ts", new SimpleDateFormat(PayU3DS2Constants.DD_MM_YY_HH_MM_SS_DATE_FORMAT).format(new Date()));
        StackTraceElement stackTraceElement = null;
        for (StackTraceElement stackTraceElement2 : Thread.currentThread().getStackTrace()) {
            if (stackTraceElement2.getClassName().startsWith("com.wibmo")) {
                stackTraceElement = stackTraceElement2;
            }
        }
        jSONObject.put(PayU3DS2Constants.SDK_INTEGRATION, stackTraceElement.getClassName());
        jSONObject.put("application_package", activity.getPackageName());
        try {
            str7 = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.getMessage();
            str7 = "";
        }
        jSONObject.put("application_version", str7);
        jSONObject.put("logging_sdk", "com.wibmo.threeds2.sdk ");
        jSONObject.put("sdk_version", "1.1.0");
        jSONObject.put("sdk_name", LoggingConstants.THREE_DS_SDK);
        if (str6 != null) {
            jSONObject.put("txnid", str6);
        }
        jSONObject.put("platform", LoggingConstants.THREE_DS_ANDROID);
        String str8 = Build.MANUFACTURER + "_" + Build.MODEL;
        int i2 = Build.VERSION.SDK_INT;
        ActivityManager activityManager = (ActivityManager) activity.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        long j2 = memoryInfo.totalMem / FileUtils.ONE_MB;
        ActivityManager activityManager2 = (ActivityManager) activity.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
        activityManager2.getMemoryInfo(memoryInfo2);
        long j3 = memoryInfo2.availMem / FileUtils.ONE_MB;
        long j4 = 0;
        if (j3 != 0 && j2 != 0) {
            j4 = (j3 * 100) / j2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str8);
        sb.append("_");
        sb.append(i2);
        sb.append("_");
        jSONObject.put(PayU3DS2Constants.THREEDS_DEVICE_DETAILS, defpackage.w.i(j4, "%", sb));
        jSONObject.put("event_key", str);
        jSONObject.put("event_value", str2);
        if (TextUtils.isEmpty(str3)) {
            jSONObject.put("event_type", str3.toUpperCase());
        }
        if (TextUtils.isEmpty(str4)) {
            jSONObject.put("event_severity", str4.toUpperCase());
        }
        jSONObject.put("event_time", str5);
        com.wibmo.threeds2.sdk.ui.t.i("analyticsJson = " + JSONObjectInstrumentation.toString(jSONObject));
        ((PayUAnalytics) this.b).log(JSONObjectInstrumentation.toString(jSONObject));
    }

    @Override // org.bouncycastle.math.ec.v
    public org.bouncycastle.math.ec.w i(org.bouncycastle.math.ec.w wVar) {
        b0 b0Var;
        org.bouncycastle.math.ec.h hVar = (org.bouncycastle.math.ec.h) this.f23455a;
        s sVar = wVar instanceof s ? (s) wVar : null;
        int iO = in.swiggy.android.instamart_widgets.di.a.o(hVar);
        int i2 = iO > 250 ? 6 : 5;
        int i3 = 1 << i2;
        if (sVar != null && (b0Var = sVar.b) != null && b0Var.e() >= i3) {
            return sVar;
        }
        int i4 = ((iO + i2) - 1) / i2;
        int i5 = i2 + 1;
        org.bouncycastle.math.ec.q[] qVarArr = new org.bouncycastle.math.ec.q[i5];
        qVarArr[0] = (org.bouncycastle.math.ec.q) this.b;
        for (int i6 = 1; i6 < i2; i6++) {
            qVarArr[i6] = qVarArr[i6 - 1].v(i4);
        }
        qVarArr[i2] = qVarArr[0].t(qVarArr[1]);
        hVar.o(qVarArr, 0, i5, null);
        org.bouncycastle.math.ec.q[] qVarArr2 = new org.bouncycastle.math.ec.q[i3];
        qVarArr2[0] = qVarArr[0];
        for (int i7 = i2 - 1; i7 >= 0; i7--) {
            org.bouncycastle.math.ec.q qVar = qVarArr[i7];
            int i8 = 1 << i7;
            for (int i9 = i8; i9 < i3; i9 += i8 << 1) {
                qVarArr2[i9] = qVarArr2[i9 - i8].a(qVar);
            }
        }
        hVar.o(qVarArr2, 0, i3, null);
        s sVar2 = new s();
        sVar2.f89774a = null;
        sVar2.b = null;
        sVar2.f89775c = -1;
        sVar2.b = hVar.b(qVarArr2, i3);
        sVar2.f89774a = qVarArr[i2];
        sVar2.f89775c = i2;
        return sVar2;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        ((ImageView) this.b).setBackground(null);
    }

    public void k(String str) {
        this.f23455a = str;
    }

    public in.swiggy.android.crosspollination.a l() {
        String str;
        in.swiggy.android.feature.dbbpopup.datamanager.c cVar;
        in.swiggy.android.feature.dbbpopup.datamanager.d dVar = (in.swiggy.android.feature.dbbpopup.datamanager.d) this.b;
        dVar.a();
        PriorityQueue priorityQueue = dVar.f48286c;
        Pair pair = (priorityQueue.isEmpty() || (str = (String) priorityQueue.peek()) == null || (cVar = (in.swiggy.android.feature.dbbpopup.datamanager.c) dVar.b.get(str)) == null) ? null : new Pair(str, Long.valueOf(cVar.f48284a));
        if (pair == null) {
            return null;
        }
        return new in.swiggy.android.crosspollination.a((String) pair.f87263a, ((Number) pair.b).longValue());
    }

    public String m(in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.k kVar, String str) {
        String context;
        String str2;
        AnalyticsData analyticsData = kVar.f73294d;
        Restaurant restaurant = kVar.b;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        String strB = in.swiggy.android.searchutils.c.b(context, "adFlag", String.valueOf(restaurant.isPromoted));
        String str3 = kVar.f73292a.getMenuItem().mImagePath;
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.e(in.swiggy.android.searchutils.c.f(in.swiggy.android.searchutils.c.a(strB, !(str3 == null || str3.length() == 0)), str), String.valueOf(kVar.f73297g)), "source_item_id", kVar.f73301k), "source_item_section", kVar.f73300j), "section", "cross sell");
        ArrayList arrayListB = ((com.airbnb.lottie.network.f) this.f23455a).p(restaurant).getCart().B();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(arrayListB, 10));
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemInCart) it.next()).m().mId);
        }
        String strD2 = in.swiggy.android.searchutils.c.d(strD, "soft_cart_items", arrayList.toString());
        String str4 = restaurant.mId;
        str4.getClass();
        String strD3 = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(strD2, "restaurantid", str4), "rig_title", ""), "smart_facet_enabled", String.valueOf(((in.swiggy.android.smart_filters.f) this.b).f64443d));
        Map map = kVar.f73298h;
        if (map != null && (str2 = (String) map.get("tab_name")) != null) {
            strD3 = in.swiggy.android.searchutils.c.d(strD3, "tab_name", str2);
        }
        String str5 = kVar.f73302l;
        if (str5 != null) {
            strD3 = in.swiggy.android.searchutils.c.d(strD3, "widget_name", str5);
        }
        if (!kVar.o) {
            return strD3;
        }
        String str6 = restaurant.adTrackingID;
        str6.getClass();
        return in.swiggy.android.searchutils.c.d(strD3, "adTrackingId", str6);
    }

    public d n() {
        if (((com.google.android.gms.measurement.internal.v) this.b) == null) {
            this.b = i.f23473a;
        }
        CronetEngine cronetEngine = (CronetEngine) this.f23455a;
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(4);
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        return new d(new o(cronetEngine, executorServiceNewFixedThreadPool, new in.swiggy.android.mndutils.m(11, new com.google.android.gms.measurement.internal.w(21), new com.google.android.exoplayer2.text.pgs.c(executorServiceNewCachedThreadPool, 12)), new p(), (com.google.android.gms.measurement.internal.v) this.b));
    }

    public com.google.android.play.core.integrity.l o() {
        String str = (String) this.f23455a;
        if (str != null && ((com.google.android.gms.measurement.internal.v) this.b) != null) {
            return new com.google.android.play.core.integrity.l(str);
        }
        StringBuilder sb = new StringBuilder();
        if (((String) this.f23455a) == null) {
            sb.append(" token");
        }
        if (((com.google.android.gms.measurement.internal.v) this.b) == null) {
            sb.append(" integrityDialogWrapper");
        }
        defpackage.e.f("Missing required properties:".concat(sb.toString()));
        return null;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        Object obj;
        call.getClass();
        iOException.getClass();
        kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) this.b;
        if (kotlinx.coroutines.m.f88157g.get(mVar) instanceof kotlinx.coroutines.o) {
            return;
        }
        kotlin.k kVar = Result.b;
        r rVar = (r) this.f23455a;
        if (iOException instanceof StreamAdapterIOException) {
            Throwable cause = iOException.getCause();
            if (cause != null) {
                iOException = cause;
            }
        } else if (iOException instanceof SocketTimeoutException) {
            String message = iOException.getMessage();
            if (message == null || !StringsKt.K(message, "connect", true)) {
                iOException = g0.a(rVar, iOException);
            } else {
                int i2 = g0.f86012a;
                rVar.getClass();
                StringBuilder sb = new StringBuilder("Connect timeout has expired [url=");
                sb.append((Url) rVar.b);
                sb.append(", connect_timeout=");
                f0 f0Var = (f0) rVar.a();
                if (f0Var == null || (obj = f0Var.b) == null) {
                    obj = "unknown";
                }
                iOException = new ConnectTimeoutException(androidx.activity.a.o(sb, obj, " ms]"), iOException);
            }
        }
        mVar.resumeWith(new Result.Failure(iOException));
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        call.getClass();
        response.getClass();
        if (call.getCanceled()) {
            return;
        }
        kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) this.b;
        kotlin.k kVar = Result.b;
        mVar.resumeWith(response);
    }

    public int p(ArrayList arrayList, androidx.camera.core.impl.utils.executor.k kVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f23455a).captureBurst(arrayList, new androidx.camera.camera2.internal.o(kVar, captureCallback), ((androidx.camera.camera2.internal.compat.j) this.b).f972a);
    }

    public n1 q() {
        n1 n1Var = new n1();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.b).entrySet()) {
            u1 u1Var = (u1) entry.getValue();
            if (u1Var.f1543e) {
                n1Var.a(u1Var.f1540a);
                arrayList.add((String) entry.getKey());
            }
        }
        in.swiggy.android.instamart_widgets.di.b.s("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + ((String) this.f23455a));
        return n1Var;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.p
    public j0 r() {
        return new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(((com.google.android.exoplayer2.source.hls.playlist.p) this.f23455a).r(), (List) this.b, false, 7);
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        if (((Ref$BooleanRef) this.f23455a).f87424a) {
            return;
        }
        h1 h1Var = (h1) this.b;
        Bitmap bitmapS = com.facebook.appevents.iap.t.S(drawable, 0, 0, 7);
        h1Var.setValue(bitmapS != null ? new androidx.compose.ui.graphics.i(bitmapS) : null);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.p
    public j0 t(com.google.android.exoplayer2.source.hls.playlist.m mVar, com.google.android.exoplayer2.source.hls.playlist.j jVar) {
        return new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(((com.google.android.exoplayer2.source.hls.playlist.p) this.f23455a).t(mVar, jVar), (List) this.b, false, 7);
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        if (((Ref$BooleanRef) this.f23455a).f87424a) {
            return;
        }
        ((h1) this.b).setValue(null);
    }

    @Override // com.swiggy.android.dw.schema.mutator.a
    public m1 v() {
        s4 p4Var;
        e0 e0Var = (e0) this.f23455a;
        e0 e0Var2 = (e0) this.b;
        if (e0Var2 == null) {
            return e0Var;
        }
        e0 e0Var3 = new e0(e0Var2.b, null, null, null, null, 510);
        k1 k1VarU = in.swiggy.android.widget.multisizemxn.item.n.u(e0Var.f26015c, e0Var2.f26015c, e0Var3.f26015c);
        String str = (String) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(e0Var.f26016d, e0Var2.f26016d, e0Var3.f26016d);
        int i2 = ((m2) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(new m2(e0Var.f26017e), new m2(e0Var2.f26017e), new m2(2))).f26221a;
        a4 a4Var = (a4) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(e0Var.f26022j, e0Var2.f26022j, e0Var3.f26022j);
        i4 i4Var = (i4) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(e0Var.f26019g, e0Var2.f26019g, e0Var3.f26019g);
        float fFloatValue = ((Number) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Float.valueOf(e0Var.f26020h), Float.valueOf(e0Var2.f26020h), Float.valueOf(1.0f))).floatValue();
        s4 s4Var = e0Var.f26021i;
        s4 s4Var2 = e0Var2.f26021i;
        s4 p4Var2 = null;
        if ((s4Var instanceof p4) && (s4Var2 instanceof p4)) {
            x2 x2VarA = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.A(((p4) s4Var).b, ((p4) s4Var2).b, null);
            p4Var = x2VarA != null ? new p4(x2VarA) : null;
        } else {
            p4Var = (s4) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(s4Var, s4Var2, null);
        }
        s4 s4Var3 = e0Var.f26018f;
        s4 s4Var4 = e0Var2.f26018f;
        if ((s4Var3 instanceof p4) && (s4Var4 instanceof p4)) {
            x2 x2VarA2 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.A(((p4) s4Var3).b, ((p4) s4Var4).b, null);
            if (x2VarA2 != null) {
                p4Var2 = new p4(x2VarA2);
            }
        } else {
            p4Var2 = (s4) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(s4Var3, s4Var4, null);
        }
        return e0.c(e0Var, null, k1VarU, str, i2, p4Var2, i4Var, fFloatValue, p4Var, a4Var, 1);
    }

    public Collection w() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.b).entrySet()) {
            if (((u1) entry.getValue()).f1543e) {
                arrayList.add(((u1) entry.getValue()).f1540a);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public Collection x() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.b).entrySet()) {
            if (((u1) entry.getValue()).f1543e) {
                arrayList.add(((u1) entry.getValue()).b);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public String y() {
        return (String) this.f23455a;
    }

    public String z() {
        return (String) this.b;
    }

    public /* synthetic */ b(Object obj, Object obj2) {
        this.f23455a = obj;
        this.b = obj2;
    }

    public b(int i2) {
        switch (i2) {
            case 18:
                this.f23455a = new LinkedHashMap();
                this.b = new LinkedHashMap();
                break;
        }
    }

    public b(in.swiggy.android.feature.crosspollination.a aVar, in.swiggy.android.feature.dbbpopup.datamanager.d dVar) {
        aVar.getClass();
        dVar.getClass();
        this.f23455a = aVar;
        this.b = dVar;
    }

    public b(com.airbnb.lottie.network.f fVar, in.swiggy.android.smart_filters.f fVar2) {
        fVar2.getClass();
        this.f23455a = fVar;
        this.b = fVar2;
    }

    public b(in.swiggy.android.imshoppinglist.databinding.f fVar, LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        this.f23455a = fVar;
        this.b = lifecycleOwner;
    }

    public b(Context context, t tVar) {
        context.getClass();
        tVar.getClass();
        this.f23455a = tVar;
        this.b = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(context, tVar);
    }

    public b(CameraCaptureSession cameraCaptureSession, androidx.camera.camera2.internal.compat.j jVar) {
        cameraCaptureSession.getClass();
        this.f23455a = cameraCaptureSession;
        this.b = jVar;
    }
}
