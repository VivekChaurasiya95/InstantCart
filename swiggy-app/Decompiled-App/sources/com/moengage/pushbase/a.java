package com.moengage.pushbase;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.u2;
import androidx.compose.foundation.text.v0;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.node.c1;
import androidx.databinding.d0;
import androidx.databinding.e;
import androidx.databinding.z;
import androidx.fragment.app.i2;
import androidx.profileinstaller.c;
import androidx.work.impl.model.j;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.b0;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.model.y;
import com.bumptech.glide.load.resource.bitmap.m;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.GraphRequest$ParcelableResourceWithMimeType;
import com.facebook.HttpMethod;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.AppEventsLogger$FlushBehavior;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.appevents.g;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.k;
import com.facebook.o;
import com.facebook.p;
import com.facebook.r;
import com.facebook.w;
import com.google.android.gms.dynamite.d;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.core.internal.data.userattributes.f;
import com.moengage.core.internal.data.userattributes.l;
import com.moengage.core.internal.h;
import com.moengage.core.internal.model.initialisation.OperationBlocker;
import com.moengage.core.internal.model.t;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.util.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.ReferenceQueue;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.zip.GZIPOutputStream;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.json.s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e, i2, c, androidx.sqlite.db.c, com.bumptech.glide.load.e, com.bumptech.glide.util.pool.a, m, i, com.bumptech.glide.manager.m, com.bumptech.glide.util.pool.c, com.google.android.datatransport.runtime.time.a, com.google.android.gms.dynamite.c, d, com.google.android.play.integrity.internal.i {
    public static a b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24655a;

    public /* synthetic */ a(int i2) {
        this.f24655a = i2;
    }

    public static m0 A(Pair[] pairArr, float f2, float f3, int i2) {
        if ((i2 & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 4) != 0) {
            f3 = Float.POSITIVE_INFINITY;
        }
        return F((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
    }

    public static void B() {
        synchronized (g.c()) {
            if (g.b() != null) {
                return;
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
                try {
                    g.f16032d = scheduledThreadPoolExecutor;
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, g.class);
                }
            }
            androidx.compose.ui.platform.m mVar = new androidx.compose.ui.platform.m(6);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = g.b();
            if (scheduledThreadPoolExecutorB != null) {
                scheduledThreadPoolExecutorB.scheduleAtFixedRate(mVar, 0L, 86400L, TimeUnit.SECONDS);
            } else {
                defpackage.e.f("Required value was null.");
            }
        }
    }

    public static boolean D(Object obj) {
        return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof GraphRequest$ParcelableResourceWithMimeType);
    }

    public static boolean E(Object obj) {
        return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
    }

    public static m0 F(Pair[] pairArr, long j2, long j3) {
        ArrayList arrayList = new ArrayList(pairArr.length);
        for (Pair pair : pairArr) {
            arrayList.add(new a0(((a0) pair.b).f7017a));
        }
        ArrayList arrayList2 = new ArrayList(pairArr.length);
        for (Pair pair2 : pairArr) {
            arrayList2.add(Float.valueOf(((Number) pair2.f87263a).floatValue()));
        }
        return new m0(0, j2, j3, arrayList2, arrayList);
    }

    public static /* synthetic */ m0 G(Pair[] pairArr, long j2, long j3, int i2) {
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        if ((i2 & 4) != 0) {
            j3 = 9187343241974906880L;
        }
        return F(pairArr, j2, j3);
    }

    public static void I(LoggingBehavior loggingBehavior, String str, String str2) {
        loggingBehavior.getClass();
        str.getClass();
        K(loggingBehavior, str, str2);
    }

    public static void J(LoggingBehavior loggingBehavior, String str, String str2, Object... objArr) {
        loggingBehavior.getClass();
        str.getClass();
        synchronized (k.b) {
        }
    }

    public static void K(LoggingBehavior loggingBehavior, String str, String str2) {
        loggingBehavior.getClass();
        str.getClass();
        synchronized (k.b) {
        }
    }

    public static p L(AccessToken accessToken, String str, com.facebook.m mVar) {
        return new p(accessToken, str, null, null, mVar);
    }

    public static p M(AccessToken accessToken, String str, JSONObject jSONObject, com.facebook.m mVar) {
        p pVar = new p(accessToken, str, null, HttpMethod.POST, mVar);
        pVar.f16379c = jSONObject;
        return pVar;
    }

    public static void N(Context context, t tVar) {
        tVar.getClass();
        context.getClass();
        com.bumptech.glide.e.w(tVar).a(context, OperationBlocker.ACCOUNT_SUSPENDED);
        Lazy lazy = com.moengage.core.internal.cards.a.f24000a;
        int i2 = 5;
        try {
            if (tVar.b().b.f24448e) {
                com.moengage.core.internal.cards.a.a();
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.campaignscore.a(i2), 4);
        }
        j jVar = h.c(tVar).b;
        jVar.getClass();
        l lVar = (l) ((Lazy) jVar.f12630c).getF87262a();
        t tVar2 = lVar.f24070a;
        int i3 = 4;
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new f(lVar, i3), 7);
            if (tVar2.b().f24495c.o.isEmpty()) {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new f(lVar, i2), 7);
                return;
            }
            if (!tVar2.b().f24495c.o.contains("uid")) {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new f(lVar, 6), 7);
                return;
            }
            c1 c1Var = h.f(context, tVar2).b;
            String strT = c1Var.T();
            if (strT != null && strT.length() != 0) {
                Map mapU = c1Var.U();
                if (mapU == null) {
                    mapU = p0.c();
                }
                if (mapU.containsKey("uid")) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new f(lVar, 8), 7);
                    return;
                }
                MapBuilder mapBuilder = new MapBuilder();
                mapBuilder.putAll(mapU);
                mapBuilder.put("uid", strT);
                c1Var.g0(mapBuilder.b());
                return;
            }
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new f(lVar, 7), 7);
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th2, null, new f(lVar, i3), 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public static void O(JSONObject jSONObject, String str, o oVar) {
        String strGroup;
        boolean z;
        Matcher matcher = p.f16376k.matcher(str);
        if (matcher.matches()) {
            strGroup = matcher.group(1);
            strGroup.getClass();
        } else {
            strGroup = str;
        }
        if (x.x(strGroup, "me/", false) || x.x(strGroup, "/me/", false)) {
            int iR = StringsKt.R(str, ":", 0, false, 6);
            int iR2 = StringsKt.R(str, "?", 0, false, 6);
            if (iR <= 3 || (iR2 != -1 && iR >= iR2)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            boolean z2 = z && x.q(next, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, true);
            next.getClass();
            objOpt.getClass();
            P(next, objOpt, oVar, z2);
        }
    }

    public static void P(String str, Object obj, o oVar, boolean z) {
        Class<?> cls = obj.getClass();
        if (!JSONObject.class.isAssignableFrom(cls)) {
            if (JSONArray.class.isAssignableFrom(cls)) {
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    String str2 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2)}, 2));
                    Object objOpt = jSONArray.opt(i2);
                    objOpt.getClass();
                    P(str2, objOpt, oVar, z);
                }
                return;
            }
            if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                oVar.a(str, obj.toString());
                return;
            }
            if (!Date.class.isAssignableFrom(cls)) {
                String str3 = p.f16375j;
                k kVar = k.f16347a;
                return;
            } else {
                String str4 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                str4.getClass();
                oVar.a(str, str4);
                return;
            }
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (z) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String str5 = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                Object objOpt2 = jSONObject.opt(next);
                objOpt2.getClass();
                P(str5, objOpt2, oVar, z);
            }
            return;
        }
        if (jSONObject.has("id")) {
            String strOptString = jSONObject.optString("id");
            strOptString.getClass();
            P(str, strOptString, oVar, z);
        } else if (jSONObject.has(PaymentConstants.URL)) {
            String strOptString2 = jSONObject.optString(PaymentConstants.URL);
            strOptString2.getClass();
            P(str, strOptString2, oVar, z);
        } else if (jSONObject.has("fbsdk:create_object")) {
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            P(str, string, oVar, z);
        }
    }

    public static void Q(r rVar, com.facebook.internal.r rVar2, int i2, URL url, FilterOutputStream filterOutputStream, boolean z) throws JSONException {
        String strB;
        u2 u2Var = new u2();
        u2Var.f832c = filterOutputStream;
        u2Var.f833d = rVar2;
        u2Var.f831a = true;
        u2Var.b = z;
        if (i2 == 1) {
            p pVar = (p) rVar.f16392c.get(0);
            HashMap map = new HashMap();
            for (String str : pVar.f16380d.keySet()) {
                Object obj = pVar.f16380d.get(str);
                if (D(obj)) {
                    str.getClass();
                    map.put(str, new com.facebook.l(pVar, obj));
                }
            }
            rVar2.a();
            Bundle bundle = pVar.f16380d;
            for (String str2 : bundle.keySet()) {
                Object obj2 = bundle.get(str2);
                if (E(obj2)) {
                    str2.getClass();
                    u2Var.g(str2, obj2, pVar);
                }
            }
            rVar2.a();
            T(map, u2Var);
            JSONObject jSONObject = pVar.f16379c;
            if (jSONObject != null) {
                String path = url.getPath();
                path.getClass();
                O(jSONObject, path, u2Var);
                return;
            }
            return;
        }
        rVar.getClass();
        Iterator<E> it = rVar.iterator();
        while (true) {
            if (it.hasNext()) {
                AccessToken accessToken = ((p) it.next()).f16378a;
                if (accessToken != null) {
                    strB = accessToken.f15887h;
                    break;
                }
            } else {
                String str3 = p.f16375j;
                strB = k.b();
                break;
            }
        }
        if (strB.length() == 0) {
            throw new FacebookException("App ID was not specified at the request or Settings.");
        }
        u2Var.a("batch_app_id", strB);
        HashMap map2 = new HashMap();
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = rVar.iterator();
        while (it2.hasNext()) {
            p pVar2 = (p) it2.next();
            pVar2.getClass();
            String str4 = p.f16375j;
            JSONObject jSONObject2 = new JSONObject();
            String strH = pVar2.h(String.format("https://graph.%s", Arrays.copyOf(new Object[]{k.d()}, 1)));
            pVar2.a();
            Uri uri = Uri.parse(pVar2.b(strH, true));
            String str5 = String.format("%s?%s", Arrays.copyOf(new Object[]{uri.getPath(), uri.getQuery()}, 2));
            jSONObject2.put("relative_url", str5);
            jSONObject2.put(FirebaseAnalytics.Param.METHOD, pVar2.f16384h);
            AccessToken accessToken2 = pVar2.f16378a;
            if (accessToken2 != null) {
                com.facebook.internal.r.f16328d.R(accessToken2.f15884e);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it3 = pVar2.f16380d.keySet().iterator();
            while (it3.hasNext()) {
                Object obj3 = pVar2.f16380d.get(it3.next());
                if (D(obj3)) {
                    String str6 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(map2.size())}, 2));
                    arrayList.add(str6);
                    map2.put(str6, new com.facebook.l(pVar2, obj3));
                }
            }
            if (!arrayList.isEmpty()) {
                jSONObject2.put("attached_files", TextUtils.join(",", arrayList));
            }
            JSONObject jSONObject3 = pVar2.f16379c;
            if (jSONObject3 != null) {
                ArrayList arrayList2 = new ArrayList();
                O(jSONObject3, str5, new com.airbnb.lottie.model.animatable.c(arrayList2));
                jSONObject2.put(Constants.SessionReplay.OFFLINE_KEY_BODY, TextUtils.join("&", arrayList2));
            }
            jSONArray.put(jSONObject2);
        }
        String string = JSONArrayInstrumentation.toString(jSONArray);
        string.getClass();
        u2Var.a("batch", string);
        rVar2.a();
        T(map2, u2Var);
    }

    public static void S(r rVar, ArrayList arrayList) {
        rVar.getClass();
        ArrayList arrayList2 = rVar.f16392c;
        int size = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < size; i2++) {
            p pVar = (p) arrayList2.get(i2);
            if (pVar.f16383g != null) {
                arrayList3.add(new android.util.Pair(pVar.f16383g, arrayList.get(i2)));
            }
        }
        if (arrayList3.size() > 0) {
            androidx.activity.d dVar = new androidx.activity.d(8, arrayList3, rVar);
            Handler handler = rVar.f16391a;
            if (handler != null) {
                handler.post(dVar);
            } else {
                dVar.run();
            }
        }
    }

    public static void T(HashMap map, u2 u2Var) {
        for (Map.Entry entry : map.entrySet()) {
            String str = p.f16375j;
            if (D(((com.facebook.l) entry.getValue()).b())) {
                u2Var.g((String) entry.getKey(), ((com.facebook.l) entry.getValue()).b(), ((com.facebook.l) entry.getValue()).a());
            }
        }
    }

    public static void U(r rVar, HttpURLConnection httpURLConnection) throws Throwable {
        boolean z;
        Throwable th;
        rVar.getClass();
        com.facebook.internal.r rVar2 = new com.facebook.internal.r(LoggingBehavior.REQUESTS);
        ArrayList arrayList = rVar.f16392c;
        int size = arrayList.size();
        Iterator<E> it = rVar.iterator();
        loop0: while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            p pVar = (p) it.next();
            Iterator<String> it2 = pVar.f16380d.keySet().iterator();
            while (it2.hasNext()) {
                if (D(pVar.f16380d.get(it2.next()))) {
                    z = false;
                    break loop0;
                }
            }
        }
        FilterOutputStream gZIPOutputStream = null;
        HttpMethod httpMethod = size == z ? ((p) arrayList.get(0)).f16384h : null;
        if (httpMethod == null) {
            httpMethod = HttpMethod.POST;
        }
        httpURLConnection.setRequestMethod(httpMethod.name());
        if (z) {
            httpURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        } else {
            httpURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{p.f16375j}, (int) z)));
        }
        URL url = httpURLConnection.getURL();
        rVar2.a();
        rVar.b.getClass();
        rVar2.a();
        url.getClass();
        rVar2.a();
        httpURLConnection.getRequestMethod().getClass();
        rVar2.a();
        httpURLConnection.getRequestProperty(Constants.Network.USER_AGENT_HEADER).getClass();
        rVar2.a();
        httpURLConnection.getRequestProperty(Constants.Network.CONTENT_TYPE_HEADER).getClass();
        rVar2.a();
        httpURLConnection.setConnectTimeout(0);
        httpURLConnection.setReadTimeout(0);
        HttpMethod httpMethod2 = HttpMethod.POST;
        String str = rVar2.b;
        LoggingBehavior loggingBehavior = rVar2.f16330a;
        if (httpMethod != httpMethod2) {
            K(loggingBehavior, str, rVar2.f16331c.toString());
            rVar2.f16331c = new StringBuilder();
            return;
        }
        httpURLConnection.setDoOutput(true);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            if (z) {
                try {
                    gZIPOutputStream = new GZIPOutputStream(bufferedOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    gZIPOutputStream = bufferedOutputStream;
                    if (gZIPOutputStream == null) {
                        throw th;
                    }
                    gZIPOutputStream.close();
                    throw th;
                }
            } else {
                gZIPOutputStream = bufferedOutputStream;
            }
            for (com.facebook.e eVar : rVar.f16393d) {
            }
            Iterator<E> it3 = rVar.iterator();
            while (it3.hasNext()) {
                com.facebook.m mVar = ((p) it3.next()).f16383g;
            }
            Q(rVar, rVar2, size, url, gZIPOutputStream, z);
            gZIPOutputStream.close();
            K(loggingBehavior, str, rVar2.f16331c.toString());
            rVar2.f16331c = new StringBuilder();
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static HttpURLConnection V(r rVar) throws Throwable {
        rVar.getClass();
        ArrayList arrayList = rVar.f16392c;
        Iterator<E> it = rVar.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            if (HttpMethod.GET == pVar.f16384h && com.facebook.internal.x.n0(pVar.f16380d.getString("fields"))) {
                a aVar = com.facebook.internal.r.f16328d;
                LoggingBehavior loggingBehavior = LoggingBehavior.DEVELOPER_ERRORS;
                StringBuilder sb = new StringBuilder("GET requests for /");
                String str = pVar.b;
                if (str == null) {
                    str = "";
                }
                sb.append(str);
                sb.append(" should contain an explicit \"fields\" parameter.");
                K(loggingBehavior, "Request", sb.toString());
            }
        }
        try {
            URL url = arrayList.size() == 1 ? new URL(((p) arrayList.get(0)).g()) : new URL(String.format("https://graph.%s", Arrays.copyOf(new Object[]{k.d()}, 1)));
            HttpURLConnection httpURLConnectionT = null;
            try {
                httpURLConnectionT = t(url);
                U(rVar, httpURLConnectionT);
                return httpURLConnectionT;
            } catch (IOException e2) {
                com.facebook.internal.x.M(httpURLConnectionT);
                throw new FacebookException("could not construct request body", e2);
            } catch (JSONException e3) {
                com.facebook.internal.x.M(httpURLConnectionT);
                throw new FacebookException("could not construct request body", e3);
            }
        } catch (MalformedURLException e4) {
            throw new FacebookException("could not construct URL for request", e4);
        }
    }

    public static m0 W(List list, float f2, float f3, int i2) {
        return new m0(0, (((long) Float.floatToRawIntBits(b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits((i2 & 2) != 0 ? 0.0f : f2)) & 4294967295L), (((long) Float.floatToRawIntBits(b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits((i2 & 4) != 0 ? Float.POSITIVE_INFINITY : f3)) & 4294967295L), null, list);
    }

    public static m0 X(Pair[] pairArr) {
        return F((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (((long) Float.floatToRawIntBits(b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L));
    }

    public static final int Y(AssetManager assetManager, File file) {
        int iIntValue = ((Integer) com.google.android.play.core.splitinstall.internal.o.i(assetManager, "addAssetPath", Integer.class, String.class, file.getPath())).intValue();
        LogInstrumentation.d("SplitCompat", "addAssetPath completed with " + iIntValue);
        return iIntValue;
    }

    public static final void p(AppEvent appEvent, AccessTokenAppIdPair accessTokenAppIdPair) {
        String str = g.f16031c;
        y yVar = com.facebook.appevents.e.f16022a;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.e.class)) {
            try {
                accessTokenAppIdPair.getClass();
                com.facebook.appevents.e.b.execute(new androidx.activity.d(9, accessTokenAppIdPair, appEvent));
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.e.class);
            }
        }
        if (com.facebook.internal.l.b(FeatureManager$Feature.OnDevicePostInstallEventProcessing) && com.facebook.appevents.ondeviceprocessing.b.a()) {
            com.facebook.appevents.ondeviceprocessing.b.b(accessTokenAppIdPair.f15927a, appEvent);
        }
        if (com.facebook.internal.l.b(FeatureManager$Feature.GPSARATriggers)) {
            com.facebook.appevents.gps.ara.c.f16042a.e(accessTokenAppIdPair.f15927a, appEvent);
        }
        if (com.facebook.internal.l.b(FeatureManager$Feature.GPSPACAProcessing)) {
            com.facebook.appevents.gps.pa.a.f16046a.c(accessTokenAppIdPair.f15927a, appEvent);
        }
        if (appEvent.f15931c) {
            return;
        }
        boolean z = false;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
            try {
                z = g.f16036h;
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, g.class);
            }
        }
        if (z) {
            return;
        }
        if (!Intrinsics.e(appEvent.f15933e, "fb_mobile_activate_app")) {
            a aVar = com.facebook.internal.r.f16328d;
            I(LoggingBehavior.APP_EVENTS, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
        } else {
            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
                return;
            }
            try {
                g.f16036h = true;
            } catch (Throwable th3) {
                com.facebook.internal.instrument.crashshield.a.a(th3, g.class);
            }
        }
    }

    public static final float q(float f2, float[] fArr, float[] fArr2) {
        float f3;
        float f4;
        float f5;
        float fAbs = Math.abs(f2);
        float fSignum = Math.signum(f2);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i2 = -(iBinarySearch + 1);
        int i3 = i2 - 1;
        int length = fArr.length - 1;
        float f6 = b.DEFAULT_ASPECT_RATIO;
        if (i3 >= length) {
            float f7 = fArr[fArr.length - 1];
            return f7 == b.DEFAULT_ASPECT_RATIO ? b.DEFAULT_ASPECT_RATIO : (fArr2[fArr.length - 1] / f7) * f2;
        }
        if (i3 == -1) {
            f3 = fArr[0];
            f4 = fArr2[0];
            f5 = 0.0f;
        } else {
            float f8 = fArr[i3];
            f3 = fArr[i2];
            f6 = fArr2[i3];
            f4 = fArr2[i2];
            f5 = f8;
        }
        return in.swiggy.android.widget.grid.rxcards.view.di.b.B(f6, f4, f5, f3, fAbs) * fSignum;
    }

    public static final String r(Object obj) {
        String str = p.f16375j;
        if (obj instanceof String) {
            return (String) obj;
        }
        if ((obj instanceof Boolean) || (obj instanceof Number)) {
            return obj.toString();
        }
        if (!(obj instanceof Date)) {
            com.google.gson.internal.c.t("Unsupported parameter type.");
            return null;
        }
        String str2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
        str2.getClass();
        return str2;
    }

    public static Pair s(Bundle bundle, com.facebook.appevents.l lVar, boolean z) {
        String str = com.facebook.appevents.internal.i.c() ? "1" : "0";
        Map map = com.facebook.appevents.l.b;
        OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
        Pair pairI = com.google.android.gms.dynamite.f.I(operationalDataEnum, "is_implicit_purchase_logging_enabled", str, bundle, lVar);
        Object objJ0 = com.google.android.gms.dynamite.f.j0(operationalDataEnum, "fb_iap_product_id", bundle, lVar);
        String str2 = objJ0 instanceof String ? (String) objJ0 : null;
        if (!z) {
            if ((bundle != null ? bundle.getString("fb_content_id") : null) == null && str2 != null) {
                Pair pairI2 = com.google.android.gms.dynamite.f.I(operationalDataEnum, "fb_content_id", str2, bundle, lVar);
                pairI = com.google.android.gms.dynamite.f.I(operationalDataEnum, "android_dynamic_ads_content_id", "client_manual", (Bundle) pairI2.f87263a, (com.facebook.appevents.l) pairI2.b);
            }
        }
        Pair pairI3 = com.google.android.gms.dynamite.f.I(operationalDataEnum, "is_autolog_app_events_enabled", w.c() ? "1" : "0", (Bundle) pairI.f87263a, (com.facebook.appevents.l) pairI.b);
        return new Pair((Bundle) pairI3.f87263a, (com.facebook.appevents.l) pairI3.b);
    }

    public static HttpURLConnection t(URL url) {
        URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(url.openConnection());
        uRLConnectionOpenConnection.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        if (p.f16377l == null) {
            p.f16377l = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "18.1.3"}, 2));
        }
        httpURLConnection.setRequestProperty(Constants.Network.USER_AGENT_HEADER, p.f16377l);
        httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
        httpURLConnection.setChunkedStreamingMode(0);
        return httpURLConnection;
    }

    public static ArrayList u(r rVar) {
        Exception exc;
        HttpURLConnection httpURLConnectionV;
        ArrayList arrayListV;
        rVar.getClass();
        com.facebook.appevents.cloudbridge.c.O(rVar);
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnectionV = V(rVar);
            exc = null;
        } catch (Exception e2) {
            exc = e2;
            httpURLConnectionV = null;
        } catch (Throwable th) {
            th = th;
            com.facebook.internal.x.M(httpURLConnection);
            throw th;
        }
        try {
            if (httpURLConnectionV != null) {
                arrayListV = v(rVar, httpURLConnectionV);
            } else {
                ArrayList arrayListP = com.facebook.appevents.j.p(rVar.f16392c, null, new FacebookException(exc));
                S(rVar, arrayListP);
                arrayListV = arrayListP;
            }
            com.facebook.internal.x.M(httpURLConnectionV);
            return arrayListV;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = httpURLConnectionV;
            com.facebook.internal.x.M(httpURLConnection);
            throw th;
        }
    }

    public static ArrayList v(r rVar, HttpURLConnection httpURLConnection) {
        ArrayList arrayListP;
        rVar.getClass();
        InputStream errorStream = null;
        try {
            try {
                if (!k.f()) {
                    LogInstrumentation.e("com.facebook.s", "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                    throw new FacebookException("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                }
                errorStream = httpURLConnection.getResponseCode() >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                arrayListP = com.facebook.appevents.j.s(errorStream, httpURLConnection, rVar);
                com.facebook.internal.x.C(errorStream);
                httpURLConnection.disconnect();
                int size = rVar.f16392c.size();
                if (size != arrayListP.size()) {
                    throw new FacebookException(String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(arrayListP.size()), Integer.valueOf(size)}, 2)));
                }
                S(rVar, arrayListP);
                com.facebook.g gVarQ = com.facebook.g.f16254f.q();
                AccessToken accessToken = gVarQ.f16257c;
                if (accessToken != null) {
                    long time = new Date().getTime();
                    if (accessToken.f15885f.getCanExtendToken() && time - gVarQ.f16259e.getTime() > 3600000 && time - accessToken.f15886g.getTime() > 86400000) {
                        if (Intrinsics.e(Looper.getMainLooper(), Looper.myLooper())) {
                            gVarQ.a();
                        } else {
                            new Handler(Looper.getMainLooper()).post(new com.appsflyer.internal.i(gVarQ, 1));
                        }
                    }
                }
                return arrayListP;
            } catch (FacebookException e2) {
                a aVar = com.facebook.internal.r.f16328d;
                J(LoggingBehavior.REQUESTS, "Response", "Response <Error>: %s", e2);
                arrayListP = com.facebook.appevents.j.p(rVar, httpURLConnection, e2);
            } catch (Exception e3) {
                a aVar2 = com.facebook.internal.r.f16328d;
                J(LoggingBehavior.REQUESTS, "Response", "Response <Error>: %s", e3);
                arrayListP = com.facebook.appevents.j.p(rVar, httpURLConnection, new FacebookException(e3));
            }
        } catch (Throwable th) {
            com.facebook.internal.x.C(null);
            throw th;
        }
    }

    public static AppEventsLogger$FlushBehavior w() {
        AppEventsLogger$FlushBehavior appEventsLogger$FlushBehavior;
        synchronized (g.c()) {
            appEventsLogger$FlushBehavior = null;
            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
                try {
                    appEventsLogger$FlushBehavior = g.f16033e;
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, g.class);
                }
            }
        }
        return appEventsLogger$FlushBehavior;
    }

    public static String x() {
        final com.moengage.firebase.a aVar = new com.moengage.firebase.a(19);
        if (!k.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false)) {
            final InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(k.a()).build();
            try {
                installReferrerClientBuild.startConnection(new InstallReferrerStateListener(aVar) { // from class: com.facebook.internal.InstallReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1
                    @Override // com.android.installreferrer.api.InstallReferrerStateListener
                    public final void onInstallReferrerServiceDisconnected() {
                    }

                    @Override // com.android.installreferrer.api.InstallReferrerStateListener
                    public final void onInstallReferrerSetupFinished(int i2) {
                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                            return;
                        }
                        InstallReferrerClient installReferrerClient = this.f16263a;
                        try {
                            if (i2 == 0) {
                                try {
                                    ReferrerDetails installReferrer = installReferrerClient.getInstallReferrer();
                                    installReferrer.getClass();
                                    String installReferrer2 = installReferrer.getInstallReferrer();
                                    if (installReferrer2 != null && (StringsKt.K(installReferrer2, "fb", false) || StringsKt.K(installReferrer2, "facebook", false))) {
                                        String str = com.facebook.appevents.g.f16031c;
                                        com.facebook.k.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("install_referrer", installReferrer2).apply();
                                    }
                                    com.facebook.k.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
                                } catch (RemoteException | Exception unused) {
                                    return;
                                }
                            } else if (i2 == 2) {
                                com.facebook.k.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
                            }
                            installReferrerClient.endConnection();
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, this);
                        }
                    }
                });
            } catch (Exception unused) {
            }
        }
        return k.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("install_referrer", null);
    }

    public static com.moengage.campaigns.core.internal.ulink.g y(t tVar) {
        tVar.getClass();
        return (com.moengage.campaigns.core.internal.ulink.g) com.moengage.campaigns.core.internal.ulink.g.f23915c.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.a(tVar, 1));
    }

    public static m0 z(List list, float f2, float f3, int i2) {
        return new m0(0, (((long) Float.floatToRawIntBits((i2 & 2) != 0 ? 0.0f : f2)) << 32) | (((long) Float.floatToRawIntBits(b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits((i2 & 4) != 0 ? Float.POSITIVE_INFINITY : f3)) << 32) | (((long) Float.floatToRawIntBits(b.DEFAULT_ASPECT_RATIO)) & 4294967295L), null, list);
    }

    public boolean C(Bundle bundle) {
        bundle.getClass();
        try {
            return bundle.containsKey("push_from") && "moengage".equals(bundle.getString("push_from"));
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.pushamp.internal.d(this, 6), 4);
            return false;
        }
    }

    public com.moengage.core.internal.remoteconfig.c H(Context context, t tVar) {
        String string;
        context.getClass();
        tVar.getClass();
        com.moengage.core.internal.remoteconfig.c cVarA = com.moengage.core.internal.remoteconfig.d.a();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.notifier.action.b(this, 16), 7);
            com.moengage.core.internal.model.database.a aVar = (com.moengage.core.internal.model.database.a) h.f(context, tVar).b.f7781e;
            com.moengage.core.internal.model.database.entity.g gVarD = aVar.f24297c.d();
            if (gVarD == null || (string = gVarD.f24333c) == null) {
                string = aVar.f24296a.getString("remote_configuration", null);
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.navigation.internal.i(string, 8, this), 7);
            if (string != null && string.length() != 0) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.l(9, this, new JSONObject(string)), 7);
                return com.bumptech.glide.d.k0((com.moengage.core.internal.model.network.config.k) s.a(new v0(24)).b(string, com.moengage.core.internal.model.network.config.k.Companion.serializer()));
            }
            return com.moengage.core.internal.remoteconfig.d.a();
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.notifier.action.b(this, 17), 4);
            return cVarA;
        }
    }

    public synchronized void R(String str) {
        str.getClass();
        k.g(LoggingBehavior.INCLUDE_ACCESS_TOKENS);
        synchronized (this) {
            com.facebook.internal.r.f16329e.put(str, "ACCESS_TOKEN_REMOVED");
        }
    }

    @Override // com.google.android.play.integrity.internal.k
    public Object a() {
        switch (this.f24655a) {
            case 24:
                return new com.google.android.play.integrity.internal.t("IntegrityService");
            default:
                return new com.moengage.firebase.a(25);
        }
    }

    @Override // com.bumptech.glide.util.pool.a
    public Object b() {
        return new b0();
    }

    @Override // com.google.android.gms.dynamite.c
    public int c(Context context, String str, boolean z) {
        return com.google.android.gms.dynamite.e.d(context, str, z);
    }

    @Override // com.google.android.datatransport.runtime.time.a
    public long e() {
        return SystemClock.elapsedRealtime();
    }

    @Override // androidx.profileinstaller.c
    public void f() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // androidx.profileinstaller.c
    public void g(int i2, Object obj) {
        String str;
        switch (i2) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i2 == 6 || i2 == 7 || i2 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b A[DONT_INVERT, PHI: r3
  0x001b: PHI (r3v2 int) = (r3v1 int), (r3v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // com.google.android.gms.dynamite.d
    public com.bumptech.glide.load.engine.cache.h i(Context context, String str, com.google.android.gms.dynamite.c cVar) {
        com.bumptech.glide.load.engine.cache.h hVar = new com.bumptech.glide.load.engine.cache.h();
        hVar.f15194a = cVar.k(context, str);
        int i2 = 1;
        int iC = cVar.c(context, str, true);
        hVar.b = iC;
        int i3 = hVar.f15194a;
        if (i3 == 0) {
            i3 = 0;
            if (iC == 0) {
                i2 = 0;
            } else if (i3 >= iC) {
                i2 = -1;
            }
        } else if (i3 >= iC) {
            i2 = -1;
        }
        hVar.f15195c = i2;
        return hVar;
    }

    @Override // androidx.sqlite.db.c
    public androidx.sqlite.db.d j(androidx.sqlite.db.b bVar) {
        return new androidx.sqlite.db.framework.f(bVar.f11991a, bVar.b, bVar.f11992c, bVar.f11993d, bVar.f11994e);
    }

    @Override // com.google.android.gms.dynamite.c
    public int k(Context context, String str) {
        return com.google.android.gms.dynamite.e.a(context, str);
    }

    @Override // androidx.databinding.e
    public d0 m(z zVar, int i2, ReferenceQueue referenceQueue) {
        return new androidx.databinding.w(zVar, i2, referenceQueue).d();
    }

    @Override // com.bumptech.glide.load.a
    public boolean n(Object obj, File file, com.bumptech.glide.load.g gVar) {
        try {
            com.bumptech.glide.util.b.e(((com.bumptech.glide.load.resource.gif.e) ((com.bumptech.glide.load.resource.gif.b) ((c0) obj).get()).f15461a.b).a(), file);
            return true;
        } catch (IOException e2) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            LogInstrumentation.w("GifEncoder", "Failed to encode GIF drawable data", e2);
            return false;
        }
    }

    @Override // com.bumptech.glide.load.i
    public EncodeStrategy o(com.bumptech.glide.load.g gVar) {
        return EncodeStrategy.SOURCE;
    }

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f24655a = i2;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.m
    public void a(Bitmap bitmap, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
    }

    @Override // com.bumptech.glide.load.resource.bitmap.m
    public void l() {
    }

    @Override // com.bumptech.glide.util.pool.c
    public void h(Object obj) {
    }

    @Override // com.bumptech.glide.load.e
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }
}
