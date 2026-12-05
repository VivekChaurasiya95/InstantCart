package com.facebook.appevents;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.c0;
import androidx.compose.ui.graphics.b1;
import androidx.compose.ui.text.a1;
import androidx.navigation.t0;
import androidx.work.impl.p;
import androidx.work.r;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.LoggingBehavior;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.tejas.feature.listing.v;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.s;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.collections.u;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.f1;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ThreadPoolExecutor f16168a;
    public static volatile com.google.gson.internal.c b;

    public static int A(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 32) {
            return 5;
        }
        if (i2 == 64) {
            return 6;
        }
        if (i2 == 128) {
            return 7;
        }
        if (i2 == 256) {
            return 8;
        }
        if (i2 == 512) {
            return 9;
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }

    public static final int B(int i2, int i3) {
        return (i2 >> i3) & 31;
    }

    public static final boolean C(Boolean bool) {
        return bool == null || bool.equals(Boolean.FALSE);
    }

    public static final boolean D(int i2, Integer num) {
        return num != null && num.intValue() > i2;
    }

    public static boolean E(SharedPreferences sharedPreferences, AppType appType) {
        sharedPreferences.getClass();
        appType.getClass();
        if (com.bumptech.glide.d.c0(appType)) {
            String string = sharedPreferences.getString("im_shell_ofo_share_address_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            return O(string != null ? string : "", false);
        }
        if (com.bumptech.glide.d.h0(appType)) {
            String string2 = sharedPreferences.getString("toing_ofo_share_address_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            return O(string2 != null ? string2 : "", O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        }
        String string3 = sharedPreferences.getString("ofo_share_address_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        return O(string3 != null ? string3 : "", O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
    }

    public static final void F(Context context) {
        context.getClass();
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        databasePath.getClass();
        if (databasePath.exists()) {
            r.e().a(p.f12697a, "Migrating WorkDatabase to the no-backup directory");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            databasePath2.getClass();
            File file = new File(com.google.android.play.core.splitinstall.l.r(context), "androidx.work.workdb");
            String[] strArr = p.b;
            int iA = o0.a(strArr.length);
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (String str : strArr) {
                linkedHashMap.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
            }
            for (Map.Entry entry : p0.l(linkedHashMap, new Pair(databasePath2, file)).entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        r.e().h(p.f12697a, "Over-writing contents of " + file3);
                    }
                    r.e().a(p.f12697a, file2.renameTo(file3) ? "Migrated " + file2 + "to " + file3 : "Renaming " + file2 + " to " + file3 + " failed");
                }
            }
        }
    }

    public static void G(Throwable th) {
        com.google.gson.internal.c cVar = b;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!(th instanceof OnErrorNotImplementedException) && !(th instanceof MissingBackpressureException) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof CompositeException)) {
            th = new UndeliverableException(th);
        }
        if (cVar != null) {
            try {
                cVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            }
        }
        th.printStackTrace();
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final void H(String str, Map map) {
        try {
            NewRelic.recordCustomEvent("swiggy_generic_event", str, map);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            LogInstrumentation.e("GlideRequestListener", message);
        }
    }

    public static final int I(int i2) {
        return ((i2 & 255) << 24) | (((-16777216) & i2) >>> 24) | ((16711680 & i2) >>> 8) | ((65280 & i2) << 8);
    }

    public static final long J(long j2) {
        return ((j2 & 255) << 56) | (((-72057594037927936L) & j2) >>> 56) | ((71776119061217280L & j2) >>> 40) | ((280375465082880L & j2) >>> 24) | ((1095216660480L & j2) >>> 8) | ((4278190080L & j2) << 8) | ((16711680 & j2) << 24) | ((65280 & j2) << 40);
    }

    public static final Object K(int i2, List list) {
        list.getClass();
        if (i2 < 0 || i2 >= list.size()) {
            return null;
        }
        return list.get(i2);
    }

    public static final Object L(int i2, List list) {
        list.getClass();
        if (i2 < 0 || i2 >= list.size()) {
            return null;
        }
        return list.get(i2);
    }

    public static final Object M(Object obj, Object obj2, Object obj3, kotlin.jvm.functions.c cVar) {
        if (obj == null || obj2 == null || obj3 == null) {
            return null;
        }
        return cVar.invoke(obj, obj2, obj3);
    }

    public static final Object N(Object obj, Object obj2, Function2 function2) {
        if (obj == null || obj2 == null) {
            return null;
        }
        return function2.invoke(obj, obj2);
    }

    public static final boolean O(String str, boolean z) {
        if (str != null) {
            try {
                if (!StringsKt.T(str)) {
                    return Boolean.parseBoolean(str);
                }
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    public static final double Q(String str, double d2) {
        if (str != null) {
            try {
                return Double.parseDouble(str);
            } catch (Throwable unused) {
            }
        }
        return d2;
    }

    public static final float R(float f2, String str) {
        try {
            kotlin.k kVar = Result.b;
            return str != null ? Float.parseFloat(str) : f2;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
            return f2;
        }
    }

    public static final int S(int i2, String str) {
        if (str == null) {
            return i2;
        }
        try {
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return i2;
        }
    }

    public static final String T(String str, String str2) {
        str2.getClass();
        if (str != null && !StringsKt.T(str)) {
            try {
                kotlinx.serialization.json.b.f88604d.e(str);
                return str;
            } catch (Throwable unused) {
            }
        }
        return str2;
    }

    public static final long U(long j2, String str) {
        if (str == null) {
            return j2;
        }
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return j2;
        }
    }

    public static final void V(t tVar) {
        tVar.getClass();
        z1 z1Var = z1.f88597a;
    }

    public static final String W(byte b2) {
        char[] cArr = okio.internal.b.f88842a;
        return new String(new char[]{cArr[(b2 >> 4) & 15], cArr[b2 & 15]});
    }

    public static final String X(int i2) {
        if (i2 == 0) {
            return "0";
        }
        char[] cArr = okio.internal.b.f88842a;
        int i3 = 0;
        char[] cArr2 = {cArr[(i2 >> 28) & 15], cArr[(i2 >> 24) & 15], cArr[(i2 >> 20) & 15], cArr[(i2 >> 16) & 15], cArr[(i2 >> 12) & 15], cArr[(i2 >> 8) & 15], cArr[(i2 >> 4) & 15], cArr[i2 & 15]};
        while (i3 < 8 && cArr2[i3] == '0') {
            i3++;
        }
        return x.k(cArr2, i3, 8);
    }

    public static final Integer Y(Float f2, float f3) {
        if (f2 != null) {
            if (f2.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 = null;
            }
            if (f2 != null) {
                return Integer.valueOf(kotlin.math.c.b(f2.floatValue() * f3));
            }
        }
        return null;
    }

    public static final List Z(List list) {
        return list.size() > 2 ? list.subList(0, 2) : list;
    }

    public static final c0 a(long j2, float f2) {
        return new c0(f2, new b1(j2));
    }

    public static ThreadPoolExecutor a0() {
        if (f16168a == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.bumptech.glide.load.engine.b(1));
            f16168a = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }
        return f16168a;
    }

    public static final long b(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final kotlinx.serialization.internal.e c(KSerializer kSerializer) {
        kSerializer.getClass();
        return new kotlinx.serialization.internal.e(kSerializer, 0);
    }

    public static final r0 d(KSerializer kSerializer, KSerializer kSerializer2) {
        kSerializer.getClass();
        kSerializer2.getClass();
        return new r0(kSerializer, kSerializer2);
    }

    public static final long e(int i2, int i3) {
        if (i2 < 0 || i3 < 0) {
            androidx.compose.ui.text.internal.a.a("start and end cannot be negative. [start: " + i2 + ", end: " + i3 + ']');
        }
        long j2 = (((long) i3) & 4294967295L) | (((long) i2) << 32);
        int i4 = a1.f8308c;
        return j2;
    }

    public static final Object[] f(Object obj, Object obj2, Object[] objArr, int i2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        u.i(objArr, 0, objArr2, i2, 6);
        u.g(objArr, i2 + 2, objArr2, i2, objArr.length);
        objArr2[i2] = obj;
        objArr2[i2 + 1] = obj2;
        return objArr2;
    }

    public static final Object[] g(int i2, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        u.i(objArr, 0, objArr2, i2, 6);
        u.g(objArr, i2, objArr2, i2 + 2, objArr.length);
        return objArr2;
    }

    public static final Object[] h(int i2, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        u.i(objArr, 0, objArr2, i2, 6);
        u.g(objArr, i2, objArr2, i2 + 1, objArr.length);
        return objArr2;
    }

    public static final void i(StringBuilder sb, Object obj, String str) {
        str.getClass();
        if (obj != null) {
            sb.append("&" + str + "=" + obj);
        }
    }

    public static float j(float[] fArr) {
        if (fArr.length < 6) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = (((((f4 * f7) + ((f3 * f6) + (f2 * f5))) - (f5 * f6)) - (f3 * f4)) - (f2 * f7)) * 0.5f;
        return f8 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? -f8 : f8;
    }

    public static final boolean k(byte[] bArr, int i2, int i3, int i4, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        for (int i5 = 0; i5 < i4; i5++) {
            if (bArr[i5 + i2] != bArr2[i5 + i3]) {
                return false;
            }
        }
        return true;
    }

    public static final void l(View view, boolean z, in.swiggy.android.mxn.grid.nativemxn.u uVar, int i2) {
        int i3;
        ArrayList arrayList;
        view.getClass();
        Context context = view.getContext();
        context.getClass();
        view.setVisibility((!z || c.E(context)) ? 8 : 0);
        if (uVar == null || (arrayList = uVar.I) == null) {
            i3 = in.swiggy.android.commonsui.ui.g.dimen_92dp;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof in.swiggy.android.feature.home.bookinghud.c) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((in.swiggy.android.feature.home.bookinghud.c) it.next()).F0().b() != null) {
                            i3 = in.swiggy.android.commonsui.ui.g.dimen_92dp;
                        }
                    }
                }
            }
            i3 = in.swiggy.android.commonsui.ui.g.dimen_66dp;
        }
        int dimensionPixelSize = view.getResources().getDimensionPixelSize(i3);
        if (view.getLayoutParams().height != dimensionPixelSize) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = dimensionPixelSize;
            view.setLayoutParams(layoutParams);
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(view.getContext(), i2);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{in.swiggy.android.feature.logout.a.g0(contextThemeWrapper, in.swiggy.android.dls.f.gradientFadeBase), in.swiggy.android.feature.logout.a.g0(contextThemeWrapper, in.swiggy.android.dls.f.gradientFadeMid), in.swiggy.android.feature.logout.a.g0(contextThemeWrapper, in.swiggy.android.dls.f.gradientFadeEdge)}));
    }

    public static s m(Callable callable) {
        try {
            Object objCall = callable.call();
            io.reactivex.internal.functions.d.b(objCall, "Scheduler Callable result can't be null");
            return (s) objCall;
        } catch (Throwable th) {
            throw io.reactivex.internal.util.b.d(th);
        }
    }

    public static final void n(long j2, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j2 || j2 - j3 < j4) {
            StringBuilder sbS = w.s(j2, "size=", " offset=");
            sbS.append(j3);
            sbS.append(" byteCount=");
            sbS.append(j4);
            throw new ArrayIndexOutOfBoundsException(sbS.toString());
        }
    }

    public static final long o(int i2, long j2) {
        int i3 = a1.f8308c;
        int i4 = (int) (j2 >> 32);
        int i5 = i4 < 0 ? 0 : i4;
        if (i5 > i2) {
            i5 = i2;
        }
        int i6 = (int) (4294967295L & j2);
        int i7 = i6 >= 0 ? i6 : 0;
        if (i7 <= i2) {
            i2 = i7;
        }
        return (i5 == i4 && i2 == i6) ? j2 : e(i5, i2);
    }

    public static ArrayList p(AbstractList abstractList, HttpURLConnection httpURLConnection, FacebookException facebookException) {
        abstractList.getClass();
        ArrayList arrayList = new ArrayList(b0.q(abstractList, 10));
        Iterator it = abstractList.iterator();
        while (it.hasNext()) {
            arrayList.add(new com.facebook.s((com.facebook.p) it.next(), httpURLConnection, new FacebookRequestError(facebookException)));
        }
        return arrayList;
    }

    public static final com.moengage.core.internal.repository.c q(Context context, com.moengage.core.internal.model.t tVar) {
        tVar.getClass();
        context.getClass();
        return com.moengage.core.internal.h.f(context, tVar);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff A[Catch: JSONException -> 0x0118, TryCatch #0 {JSONException -> 0x0118, blocks: (B:5:0x0017, B:7:0x001d, B:9:0x0027, B:11:0x002b, B:14:0x0038, B:16:0x0042, B:19:0x004d, B:22:0x0058, B:25:0x0060, B:27:0x0066, B:30:0x0070, B:33:0x007a, B:46:0x00e3, B:35:0x008d, B:38:0x009a, B:40:0x00a3, B:44:0x00ba, B:52:0x00f7, B:54:0x00ff, B:55:0x0105), top: B:93:0x0017 }] */
    public static com.facebook.s r(com.facebook.p pVar, HttpURLConnection httpURLConnection, Object obj, Object obj2) {
        FacebookRequestError facebookRequestError;
        AccessToken accessToken;
        AccessToken accessToken2;
        int iOptInt;
        String strOptString;
        String strOptString2;
        String str;
        boolean zOptBoolean;
        int iOptInt2;
        String str2;
        Object obj3 = obj;
        if (obj3 instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj3;
            try {
                if (jSONObject.has("code")) {
                    int i2 = jSONObject.getInt("code");
                    Object objB0 = com.facebook.internal.x.b0(Constants.SessionReplay.OFFLINE_KEY_BODY, "FACEBOOK_NON_JSON_RESULT", jSONObject);
                    if (objB0 != null && (objB0 instanceof JSONObject)) {
                        boolean z = false;
                        if (((JSONObject) objB0).has("error")) {
                            JSONObject jSONObject2 = (JSONObject) com.facebook.internal.x.b0("error", null, (JSONObject) objB0);
                            String strOptString3 = jSONObject2 != null ? jSONObject2.optString("type", null) : null;
                            String strOptString4 = jSONObject2 != null ? jSONObject2.optString("message", null) : null;
                            int iOptInt3 = jSONObject2 != null ? jSONObject2.optInt("code", -1) : -1;
                            int iOptInt4 = jSONObject2 != null ? jSONObject2.optInt("error_subcode", -1) : -1;
                            str = strOptString4;
                            strOptString2 = jSONObject2 != null ? jSONObject2.optString("error_user_msg", null) : null;
                            strOptString = jSONObject2 != null ? jSONObject2.optString("error_user_title", null) : null;
                            zOptBoolean = jSONObject2 != null ? jSONObject2.optBoolean("is_transient", false) : false;
                            iOptInt2 = iOptInt4;
                            z = true;
                            str2 = strOptString3;
                            iOptInt = iOptInt3;
                        } else if (((JSONObject) objB0).has("error_code") || ((JSONObject) objB0).has("error_msg") || ((JSONObject) objB0).has("error_reason")) {
                            String strOptString5 = ((JSONObject) objB0).optString("error_reason", null);
                            String strOptString6 = ((JSONObject) objB0).optString("error_msg", null);
                            iOptInt = ((JSONObject) objB0).optInt("error_code", -1);
                            strOptString = null;
                            strOptString2 = null;
                            str = strOptString6;
                            zOptBoolean = false;
                            iOptInt2 = ((JSONObject) objB0).optInt("error_subcode", -1);
                            z = true;
                            str2 = strOptString5;
                        } else {
                            str = null;
                            strOptString = null;
                            strOptString2 = null;
                            zOptBoolean = false;
                            iOptInt2 = -1;
                            iOptInt = -1;
                            str2 = null;
                        }
                        if (z) {
                            facebookRequestError = new FacebookRequestError(i2, iOptInt, iOptInt2, str2, str, strOptString, strOptString2, obj2, null, zOptBoolean);
                        } else {
                            if (i2 <= 299) {
                            }
                            if (jSONObject.has(Constants.SessionReplay.OFFLINE_KEY_BODY)) {
                            }
                            facebookRequestError = new FacebookRequestError(i2, -1, -1, null, null, null, null, obj2, null, false);
                        }
                    } else if (i2 <= 299 || 200 > i2) {
                        if (jSONObject.has(Constants.SessionReplay.OFFLINE_KEY_BODY)) {
                        }
                        facebookRequestError = new FacebookRequestError(i2, -1, -1, null, null, null, null, obj2, null, false);
                    } else {
                        facebookRequestError = null;
                    }
                } else {
                    facebookRequestError = null;
                }
            } catch (JSONException unused) {
            }
            if (facebookRequestError != null) {
                LogInstrumentation.e("com.facebook.s", facebookRequestError.toString());
                if (facebookRequestError.b == 190 && (accessToken = pVar.f16378a) != null) {
                    Date date = AccessToken.f15879l;
                    if (accessToken.equals(f.v())) {
                        int i3 = facebookRequestError.f15911c;
                        com.google.android.material.shape.e eVar = com.facebook.g.f16254f;
                        if (i3 != 493) {
                            eVar.q().c(null, true);
                        } else {
                            AccessToken accessTokenV = f.v();
                            if (accessTokenV != null && !new Date().after(accessTokenV.f15881a) && (accessToken2 = eVar.q().f16257c) != null) {
                                eVar.q().c(new AccessToken(accessToken2.f15884e, accessToken2.f15887h, accessToken2.f15888i, accessToken2.b, accessToken2.f15882c, accessToken2.f15883d, accessToken2.f15885f, new Date(), new Date(), accessToken2.f15889j, "facebook"), true);
                            }
                        }
                    }
                }
                return new com.facebook.s(pVar, httpURLConnection, facebookRequestError);
            }
            Object objB1 = com.facebook.internal.x.b0(Constants.SessionReplay.OFFLINE_KEY_BODY, "FACEBOOK_NON_JSON_RESULT", jSONObject);
            if (objB1 instanceof JSONObject) {
                JSONObject jSONObject3 = (JSONObject) objB1;
                return new com.facebook.s(pVar, httpURLConnection, JSONObjectInstrumentation.toString(jSONObject3), jSONObject3);
            }
            if (objB1 instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) objB1;
                String string = JSONArrayInstrumentation.toString(jSONArray);
                pVar.getClass();
                string.getClass();
                return new com.facebook.s(pVar, httpURLConnection, null, jSONArray, null);
            }
            obj3 = JSONObject.NULL;
            obj3.getClass();
        }
        if (obj3 == JSONObject.NULL) {
            return new com.facebook.s(pVar, httpURLConnection, obj3.toString(), null);
        }
        throw new FacebookException("Got unexpected object type in response, class: ".concat(obj3.getClass().getSimpleName()));
    }

    public static ArrayList s(InputStream inputStream, HttpURLConnection httpURLConnection, com.facebook.r rVar) throws JSONException {
        Object obj;
        rVar.getClass();
        String strX0 = com.facebook.internal.x.x0(inputStream);
        com.moengage.pushbase.a aVar = com.facebook.internal.r.f16328d;
        com.moengage.pushbase.a.J(LoggingBehavior.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(strX0.length()), strX0);
        Object objNextValue = new JSONTokener(strX0).nextValue();
        objNextValue.getClass();
        int size = rVar.f16392c.size();
        ArrayList arrayList = new ArrayList(size);
        if (size == 1) {
            com.facebook.p pVar = (com.facebook.p) rVar.get(0);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Constants.SessionReplay.OFFLINE_KEY_BODY, objNextValue);
                jSONObject.put("code", httpURLConnection.getResponseCode());
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                obj = jSONArray;
            } catch (IOException e2) {
                arrayList.add(new com.facebook.s(pVar, httpURLConnection, new FacebookRequestError(e2)));
                obj = objNextValue;
            } catch (JSONException e3) {
                arrayList.add(new com.facebook.s(pVar, httpURLConnection, new FacebookRequestError(e3)));
                obj = objNextValue;
            }
        } else {
            obj = objNextValue;
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray2 = (JSONArray) obj;
            if (jSONArray2.length() == size) {
                int length = jSONArray2.length();
                for (int i2 = 0; i2 < length; i2++) {
                    com.facebook.p pVar2 = (com.facebook.p) rVar.get(i2);
                    try {
                        Object obj2 = ((JSONArray) obj).get(i2);
                        obj2.getClass();
                        arrayList.add(r(pVar2, httpURLConnection, obj2, objNextValue));
                    } catch (FacebookException e4) {
                        arrayList.add(new com.facebook.s(pVar2, httpURLConnection, new FacebookRequestError(e4)));
                    } catch (JSONException e5) {
                        arrayList.add(new com.facebook.s(pVar2, httpURLConnection, new FacebookRequestError(e5)));
                    }
                }
                com.moengage.pushbase.a aVar2 = com.facebook.internal.r.f16328d;
                com.moengage.pushbase.a.J(LoggingBehavior.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", rVar.b, Integer.valueOf(strX0.length()), arrayList);
                return arrayList;
            }
        }
        throw new FacebookException("Unexpected number of results");
    }

    public static boolean t(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static String u(String str) {
        str.getClass();
        if (str.length() < 2) {
            return "";
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        char[] cArrY = y(upperCase.charAt(0));
        char[] cArrY2 = y(upperCase.charAt(1));
        int length = cArrY.length;
        int length2 = cArrY2.length;
        char[] cArrCopyOf = Arrays.copyOf(cArrY, length + length2);
        System.arraycopy(cArrY2, 0, cArrCopyOf, length, length2);
        return new String(cArrCopyOf);
    }

    public static com.moengage.analytics.internal.h v(Context context, com.moengage.core.internal.model.t tVar) {
        context.getClass();
        tVar.getClass();
        return (com.moengage.analytics.internal.h) com.moengage.analytics.internal.h.f23857e.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.g(context, tVar, 0));
    }

    public static String w(Class cls) {
        LinkedHashMap linkedHashMap = t0.b;
        String strValue = (String) linkedHashMap.get(cls);
        if (strValue == null) {
            androidx.navigation.r0 r0Var = (androidx.navigation.r0) cls.getAnnotation(androidx.navigation.r0.class);
            strValue = r0Var != null ? r0Var.value() : null;
            if (strValue == null || strValue.length() <= 0) {
                kotlinx.io.a.q("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()));
                return null;
            }
            linkedHashMap.put(cls, strValue);
        }
        strValue.getClass();
        return strValue;
    }

    public static final KSerializer x(KSerializer kSerializer) {
        kSerializer.getClass();
        return kSerializer.getDescriptor().b() ? kSerializer : new f1(kSerializer);
    }

    public static char[] y(char c2) {
        if (Intrinsics.f(c2, 65) < 0 || Intrinsics.f(c2, 90) > 0) {
            return new char[]{'X'};
        }
        char[] chars = Character.toChars(c2 + 61861);
        chars.getClass();
        return chars;
    }

    public static final void z(Object obj, boolean z, Function1 function1, Function0 function0) {
        if (obj == null || !z) {
            function0.invoke();
        } else {
            function1.invoke(obj);
        }
    }
}
