package com.bumptech.glide;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebSettings;
import android.widget.TextView;
import androidx.appcompat.app.d0;
import androidx.appcompat.app.s;
import androidx.appcompat.app.v;
import androidx.collection.p0;
import androidx.collection.w0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.q0;
import androidx.compose.ui.graphics.w;
import androidx.core.view.k2;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.databinding.u;
import androidx.work.g0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import androidx.work.j0;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.q;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.gson.Gson;
import com.moengage.core.internal.executor.ExecutorServiceType;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.model.PushService;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.perfkit.mediapolicy.MediaPolicyMode;
import in.swiggy.android.y;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f14986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f14987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f14988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Method f14989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static ScheduledExecutorService f14990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Integer f14991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile y f14992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile in.swiggy.android.perfkit.mediapolicy.a f14993j;

    public static void A(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("k");
                String strOptString2 = jSONObjectOptJSONObject.optString("v");
                strOptString.getClass();
                if (strOptString.length() != 0) {
                    CopyOnWriteArraySet copyOnWriteArraySetA = com.facebook.appevents.aam.c.a();
                    next.getClass();
                    List listSplit$default = StringsKt__StringsKt.split$default(strOptString, new String[]{","}, false, 0, 6, null);
                    strOptString2.getClass();
                    copyOnWriteArraySetA.add(new com.facebook.appevents.aam.c(next, listSplit$default, strOptString2));
                }
            }
        }
    }

    public static p0 B() {
        long[] jArr = w0.f2204a;
        return new p0();
    }

    public static final long B0(androidx.compose.ui.geometry.c cVar) {
        float f2 = cVar.f6994c - cVar.f6993a;
        return (((long) Float.floatToRawIntBits(cVar.f6995d - cVar.b)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static String C(String str) {
        if (str == null) {
            return "";
        }
        String[] strArrSplit = str.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            String str2 = strArrSplit[i2];
            if (str2 == null || str2.isEmpty()) {
                sb.append(" ");
            } else if (i2 == strArrSplit.length - 1) {
                sb.append(str2.substring(0, 1).toUpperCase());
                sb.append(str2.substring(1).toLowerCase());
            } else {
                sb.append(str2.substring(0, 1).toUpperCase());
                sb.append(str2.substring(1).toLowerCase());
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    public static boolean C0(String str) {
        if (Intrinsics.e(str, "allowed")) {
            return true;
        }
        if (Intrinsics.e(str, "blocked")) {
            return false;
        }
        defpackage.e.f("Invalid State");
        return false;
    }

    public static String D0(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }

    public static final void E(View view, kotlin.jvm.functions.c cVar) {
        view.getClass();
        j0 j0Var = new j0(7, cVar, new in.swiggy.dls.common_component_kit.util.bindingadapters.a(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom()));
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(view, j0Var);
        s0(view);
    }

    public static String E0(String str) {
        String str2 = str.length() <= 127 ? str : null;
        return str2 == null ? str.substring(0, 127) : str2;
    }

    public static final void F(androidx.compose.ui.graphics.y yVar, i0 i0Var, androidx.compose.ui.graphics.j jVar) {
        if (i0Var instanceof androidx.compose.ui.graphics.p0) {
            androidx.compose.ui.geometry.c cVar = ((androidx.compose.ui.graphics.p0) i0Var).f7200c;
            yVar.getClass();
            yVar.o(cVar.f6993a, cVar.b, cVar.f6994c, cVar.f6995d, jVar);
        } else {
            if (!(i0Var instanceof q0)) {
                if (i0Var instanceof androidx.compose.ui.graphics.o0) {
                    yVar.r(((androidx.compose.ui.graphics.o0) i0Var).f7199c, jVar);
                    return;
                } else {
                    androidx.work.impl.model.p.j();
                    return;
                }
            }
            q0 q0Var = (q0) i0Var;
            androidx.compose.ui.geometry.d dVar = q0Var.f7216c;
            long j2 = dVar.f7002h;
            androidx.compose.ui.graphics.l lVar = q0Var.f7217d;
            if (lVar != null) {
                yVar.r(lVar, jVar);
            } else {
                yVar.s(dVar.f6996a, dVar.b, dVar.f6997c, dVar.f6998d, Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (4294967295L & j2)), jVar);
            }
        }
    }

    public static q F0(List list) {
        if (list == null || list.isEmpty()) {
            return J(null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Task) it.next()) == null) {
                com.google.gson.internal.c.s("null tasks are not accepted");
                return null;
            }
        }
        q qVar = new q();
        com.google.android.gms.tasks.k kVar = new com.google.android.gms.tasks.k(list.size(), qVar);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Task task = (Task) it2.next();
            s sVar = com.google.android.gms.tasks.j.b;
            task.h(sVar, kVar);
            task.e(sVar, kVar);
            task.a(sVar, kVar);
        }
        return qVar;
    }

    public static void G(androidx.compose.ui.graphics.drawscope.d dVar, i0 i0Var, w wVar, float f2, int i2) {
        float f3 = (i2 & 4) != 0 ? 1.0f : f2;
        boolean z = i0Var instanceof androidx.compose.ui.graphics.p0;
        androidx.compose.ui.graphics.drawscope.g gVar = androidx.compose.ui.graphics.drawscope.g.f7088a;
        if (z) {
            androidx.compose.ui.geometry.c cVar = ((androidx.compose.ui.graphics.p0) i0Var).f7200c;
            float f4 = cVar.f6993a;
            dVar.y0(wVar, (((long) Float.floatToRawIntBits(cVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(f4)) << 32), B0(cVar), f3, gVar, 3);
            return;
        }
        if (!(i0Var instanceof q0)) {
            if (i0Var instanceof androidx.compose.ui.graphics.o0) {
                dVar.W(((androidx.compose.ui.graphics.o0) i0Var).f7199c, wVar, f3, gVar, 3);
                return;
            } else {
                androidx.work.impl.model.p.j();
                return;
            }
        }
        q0 q0Var = (q0) i0Var;
        androidx.compose.ui.graphics.l lVar = q0Var.f7217d;
        if (lVar != null) {
            dVar.W(lVar, wVar, f3, gVar, 3);
            return;
        }
        androidx.compose.ui.geometry.d dVar2 = q0Var.f7216c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar2.f7002h >> 32));
        float f5 = dVar2.f6996a;
        dVar.V(wVar, (((long) Float.floatToRawIntBits(dVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(f5)) << 32), (((long) Float.floatToRawIntBits(dVar2.b())) << 32) | (((long) Float.floatToRawIntBits(dVar2.a())) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), f3, gVar);
    }

    public static Task G0(Task... taskArr) {
        if (taskArr.length == 0) {
            return J(Collections.EMPTY_LIST);
        }
        List listAsList = Arrays.asList(taskArr);
        androidx.work.impl.utils.taskexecutor.b bVar = com.google.android.gms.tasks.j.f21803a;
        if (listAsList == null || listAsList.isEmpty()) {
            return J(Collections.EMPTY_LIST);
        }
        List list = listAsList;
        return F0(list).l(bVar, new v(list));
    }

    public static final void H(Context context, in.swiggy.android.notificationkit.pushnotification.o oVar) {
        context.getClass();
        try {
            kotlin.k kVar = Result.b;
            y yVar = f14992i;
            if (yVar != null) {
                yVar.a(context, oVar);
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    public static final androidx.work.impl.model.s H0(List list, androidx.work.impl.model.s sVar) {
        androidx.work.impl.model.s sVarB;
        list.getClass();
        sVar.getClass();
        boolean zC = sVar.f12657e.c("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
        boolean zC2 = sVar.f12657e.c("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
        boolean zC3 = sVar.f12657e.c("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
        if (!zC && zC2 && zC3) {
            String str = sVar.f12655c;
            androidx.work.y yVar = new androidx.work.y();
            androidx.work.g gVar = sVar.f12657e;
            gVar.getClass();
            yVar.c(gVar.f12390a);
            ((LinkedHashMap) yVar.f12910a).put("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", str);
            sVarB = androidx.work.impl.model.s.b(sVar, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", yVar.a(), 0, 0L, 0, 0, 0L, 0, 16777195);
        } else {
            sVarB = sVar;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return sVarB;
        }
        androidx.work.e eVar = sVarB.f12662j;
        String str2 = sVarB.f12655c;
        if (Intrinsics.e(str2, ConstraintTrackingWorker.class.getName())) {
            return sVarB;
        }
        if (!eVar.f12381e && !eVar.f12382f) {
            return sVarB;
        }
        androidx.work.y yVar2 = new androidx.work.y();
        androidx.work.g gVar2 = sVarB.f12657e;
        gVar2.getClass();
        yVar2.c(gVar2.f12390a);
        ((LinkedHashMap) yVar2.f12910a).put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str2);
        return androidx.work.impl.model.s.b(sVarB, null, null, ConstraintTrackingWorker.class.getName(), yVar2.a(), 0, 0L, 0, 0, 0L, 0, 16777195);
    }

    public static q I(Exception exc) {
        q qVar = new q();
        qVar.w(exc);
        return qVar;
    }

    public static Object I0(Task task) throws ExecutionException {
        if (task.r()) {
            return task.n();
        }
        if (task.p()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.m());
    }

    public static q J(Object obj) {
        q qVar = new q();
        qVar.u(obj);
        return qVar;
    }

    public static final View K(int i2, ViewGroup viewGroup) {
        View childAt = viewGroup.getChildAt(i2);
        if (childAt != null) {
            return childAt;
        }
        com.google.gson.internal.c.i(viewGroup.getChildCount(), defpackage.w.r(i2, "Index: ", ", Size: "));
        return null;
    }

    public static int L(Context context, int i2, int i3) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.resourceId != 0 ? i2 : i3;
    }

    public static String M(String str) {
        try {
            if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                return (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
            }
        } catch (Exception unused) {
        }
        return str;
    }

    public static ColorStateList N(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        if (!Y(xmlPullParser, "tint")) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(1, typedValue);
        int i2 = typedValue.type;
        if (i2 == 2) {
            throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
        }
        if (i2 >= 28 && i2 <= 31) {
            return ColorStateList.valueOf(typedValue.data);
        }
        Resources resources = typedArray.getResources();
        int resourceId = typedArray.getResourceId(1, 0);
        ThreadLocal threadLocal = androidx.core.content.res.c.f9719a;
        try {
            return androidx.core.content.res.c.a(resources, resources.getXml(resourceId), theme);
        } catch (Exception e2) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e2);
            return null;
        }
    }

    public static androidx.compose.runtime.snapshots.x O(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i2) {
        androidx.compose.runtime.snapshots.x xVarA;
        if (Y(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i2, typedValue);
            int i3 = typedValue.type;
            if (i3 >= 28 && i3 <= 31) {
                return new androidx.compose.runtime.snapshots.x(null, null, typedValue.data);
            }
            try {
                xVarA = androidx.compose.runtime.snapshots.x.a(typedArray.getResourceId(i2, 0), theme, typedArray.getResources());
            } catch (Exception e2) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e2);
                xVarA = null;
            }
            if (xVarA != null) {
                return xVarA;
            }
        }
        return new androidx.compose.runtime.snapshots.x(null, null, 0);
    }

    public static final int P(Context context) {
        context.getClass();
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static int Q() {
        int i2;
        synchronized ("PlaceHolderUtils") {
            Integer num = f14991h;
            if (num != null) {
                return num.intValue();
            }
            int iNextInt = (new Random().nextInt(4) + 1) % 4;
            if (iNextInt == 0) {
                i2 = in.swiggy.android.commonsui.ui.h.red_placeholder;
            } else if (iNextInt == 1) {
                i2 = in.swiggy.android.commonsui.ui.h.green_placeholder;
            } else if (iNextInt != 2) {
                i2 = iNextInt != 3 ? in.swiggy.android.commonsui.ui.h.brown_placeholder : in.swiggy.android.commonsui.ui.h.brown_placeholder;
            } else {
                i2 = in.swiggy.android.commonsui.ui.h.blue_placeholder;
            }
            return i2;
        }
    }

    public static final int R(int i2, int i3, int i4) {
        if (i4 > 0) {
            if (i2 < i3) {
                int i5 = i3 % i4;
                if (i5 < 0) {
                    i5 += i4;
                }
                int i6 = i2 % i4;
                if (i6 < 0) {
                    i6 += i4;
                }
                int i7 = (i5 - i6) % i4;
                if (i7 < 0) {
                    i7 += i4;
                }
                return i3 - i7;
            }
        } else {
            if (i4 >= 0) {
                com.google.gson.internal.c.t("Step is zero.");
                return 0;
            }
            if (i2 > i3) {
                int i8 = -i4;
                int i9 = i2 % i8;
                if (i9 < 0) {
                    i9 += i8;
                }
                int i10 = i3 % i8;
                if (i10 < 0) {
                    i10 += i8;
                }
                int i11 = (i9 - i10) % i8;
                if (i11 < 0) {
                    i11 += i8;
                }
                return i11 + i3;
            }
        }
        return i3;
    }

    public static String S(TextView textView) {
        return textView.getText().toString();
    }

    public static String T(Context context, SharedPreferences sharedPreferences) {
        Boolean boolValueOf;
        sharedPreferences.getClass();
        context.getClass();
        if (com.facebook.appevents.j.O(sharedPreferences.getString("android_user_agent_migration", "true"), false)) {
            return V(sharedPreferences);
        }
        String string = sharedPreferences.getString("userAgent", "");
        if (string != null) {
            boolValueOf = Boolean.valueOf(string.length() == 0);
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.e(boolValueOf, Boolean.TRUE)) {
            return string == null ? "" : string;
        }
        try {
            String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
            if (defaultUserAgent == null) {
                defaultUserAgent = "";
            }
            sharedPreferences.edit().putString("userAgent", defaultUserAgent).apply();
            return defaultUserAgent;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("UserAgentUtility", e2);
            return "";
        }
    }

    public static String U(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        if (com.facebook.appevents.j.O(sharedPreferences.getString("android_user_agent_migration", "true"), false)) {
            return V(sharedPreferences);
        }
        String string = sharedPreferences.getString("userAgent", "");
        return string == null ? "" : string;
    }

    public static String V(SharedPreferences sharedPreferences) {
        Boolean boolValueOf;
        String string = sharedPreferences.getString("userAgent_v2", "");
        if (string != null) {
            boolValueOf = Boolean.valueOf(string.length() == 0);
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.e(boolValueOf, Boolean.TRUE)) {
            return string == null ? "" : string;
        }
        Gson gson = new Gson();
        Build.MANUFACTURER.getClass();
        Build.MODEL.getClass();
        Build.FINGERPRINT.getClass();
        Build.VERSION.RELEASE.getClass();
        String json = GsonInstrumentation.toJson(gson, new in.swiggy.android.analytics.useragent.a());
        json.getClass();
        sharedPreferences.edit().putString("userAgent_v2", json).apply();
        return json;
    }

    public static void W(String str, Exception exc) throws Throwable {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = ((InvocationTargetException) exc).getCause();
            if (cause instanceof RuntimeException) {
                throw cause;
            }
            kotlinx.io.a.n(cause);
            return;
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static boolean Y(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static final boolean Z(AppType appType) {
        appType.getClass();
        return AppType.DineoutShell == appType;
    }

    public static androidx.compose.ui.unit.e a() {
        return new androidx.compose.ui.unit.e(1.0f, 1.0f);
    }

    public static boolean a0(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static final boolean b0() throws Throwable {
        if (Build.VERSION.SDK_INT >= 29) {
            return androidx.tracing.a.c();
        }
        try {
            if (f14986c == null) {
                b = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f14986c = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            Method method = f14986c;
            if (method == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Object objInvoke = method.invoke(null, Long.valueOf(b));
            objInvoke.getClass();
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e2) {
            W("isTagEnabled", e2);
            return false;
        }
    }

    public static final boolean c0(AppType appType) {
        appType.getClass();
        return AppType.Instamart == appType;
    }

    public static boolean d0(CharSequence charSequence) {
        boolean z;
        int length;
        if (charSequence == null || (length = charSequence.length()) == 0) {
            z = true;
        } else {
            z = false;
            for (int i2 = 0; i2 < length; i2++) {
                if (Character.isWhitespace(charSequence.charAt(i2))) {
                }
            }
            z = true;
        }
        return !z;
    }

    public static boolean e0(CharSequence charSequence) {
        return !a0(charSequence);
    }

    public static final boolean f0(androidx.compose.ui.geometry.d dVar) {
        long j2 = dVar.f6999e;
        return (j2 >>> 32) == (4294967295L & j2) && j2 == dVar.f7000f && j2 == dVar.f7001g && j2 == dVar.f7002h;
    }

    public static final boolean g0(AppType appType) {
        appType.getClass();
        return AppType.Swiggy == appType;
    }

    public static final boolean h0(AppType appType) {
        appType.getClass();
        return AppType.Toing == appType;
    }

    public static String i0(String str, int i2, Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        if (i2 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i2 * 16);
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(str);
            }
            Object obj = objArr[i3];
            if (obj != null) {
                sb.append(obj);
            }
        }
        return sb.toString();
    }

    public static String j0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (it == null) {
            return null;
        }
        if (!it.hasNext()) {
            return "";
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return next == null ? "" : next.toString();
        }
        StringBuilder sb = new StringBuilder(256);
        if (next != null) {
            sb.append(next);
        }
        while (it.hasNext()) {
            sb.append(", ");
            Object next2 = it.next();
            if (next2 != null) {
                sb.append(next2);
            }
        }
        return sb.toString();
    }

    public static com.moengage.core.internal.remoteconfig.c k0(com.moengage.core.internal.model.network.config.k kVar) {
        kVar.getClass();
        HashSet hashSet = new HashSet(com.moengage.core.internal.remoteconfig.d.b);
        Set set = kVar.f24381m;
        String str = kVar.L;
        hashSet.addAll(set);
        boolean zC0 = C0(kVar.f24370a);
        com.moengage.core.internal.model.remoteconfig.f fVar = new com.moengage.core.internal.model.remoteconfig.f(C0(kVar.b), C0(kVar.f24371c), C0(kVar.f24372d), C0(kVar.f24373e), C0(kVar.u), new com.moengage.core.internal.remoteconfig.b(C0(kVar.F)));
        com.moengage.core.internal.model.remoteconfig.c cVar = new com.moengage.core.internal.model.remoteconfig.c(kVar.f24376h, kVar.f24377i, kVar.f24378j, kVar.f24380l, hashSet, kVar.n * 1000, kVar.o, kVar.t, C0(kVar.f24374f), new HashSet(kVar.x), kVar.y, kVar.B, C0(kVar.C), kVar.D, kVar.E, kVar.K, kVar.M * 1000, kVar.N);
        com.moengage.core.internal.model.remoteconfig.b bVar = new com.moengage.core.internal.model.remoteconfig.b(kVar.q * 1000, kVar.r);
        com.google.android.play.core.splitcompat.c cVar2 = new com.google.android.play.core.splitcompat.c(kVar.f24379k * 1000, kVar.w, kVar.I);
        Integer num = (Integer) com.moengage.core.internal.logger.h.f24179a.get(kVar.s);
        boolean zP = false;
        com.moengage.core.internal.model.remoteconfig.e eVar = new com.moengage.core.internal.model.remoteconfig.e(num != null ? num.intValue() : 0, C0(kVar.f24375g));
        com.moengage.core.internal.model.remoteconfig.h hVar = new com.moengage.core.internal.model.remoteconfig.h(kVar.p * 1000);
        com.moengage.core.internal.model.remoteconfig.d dVar = new com.moengage.core.internal.model.remoteconfig.d(C0(kVar.v));
        com.moengage.core.internal.model.remoteconfig.g gVar = new com.moengage.core.internal.model.remoteconfig.g(C0(kVar.z));
        long j2 = kVar.A * 1000;
        com.moengage.core.internal.model.remoteconfig.a aVar = new com.moengage.core.internal.model.remoteconfig.a(kVar.H, C0(kVar.G));
        com.moengage.core.internal.model.f fVar2 = new com.moengage.core.internal.model.f(C0(kVar.J));
        if (str != null && !StringsKt.T(str)) {
            zP = x.p(str, ".moengage.com", false);
        }
        return new com.moengage.core.internal.remoteconfig.c(zC0, fVar, cVar, bVar, cVar2, eVar, hVar, dVar, gVar, j2, aVar, fVar2, new com.moengage.core.internal.remoteconfig.a(zP ? str : null));
    }

    public static ArrayList l0(Object... objArr) {
        objArr.getClass();
        int length = objArr.length;
        com.google.android.play.core.appupdate.b.M(length, "arraySize");
        ArrayList arrayList = new ArrayList(com.google.common.primitives.a.d(((long) length) + 5 + ((long) (length / 10))));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static TypedArray m0(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static in.swiggy.android.perfkit.mediapolicy.e n0(boolean z) {
        in.swiggy.android.perfkit.mediapolicy.a aVar;
        Object failure;
        Object failure2;
        Object failure3;
        in.swiggy.android.perfkit.mediapolicy.b bVar = in.swiggy.android.perfkit.mediapolicy.b.f61917a;
        if (z && (aVar = f14993j) != null) {
            try {
                kotlin.k kVar = Result.b;
                try {
                    in.swiggy.android.perfkit.perfprofiling.a aVar2 = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                    failure3 = in.swiggy.android.discovery.viewmodels.l.r(in.swiggy.android.perfkit.perfprofiling.a.b(1), in.swiggy.android.perfkit.perfprofiling.a.b(2));
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure3 = new Result.Failure(th);
                }
                if (failure3 instanceof Result.Failure) {
                    failure3 = null;
                }
                failure = (Boolean) failure3;
            } catch (Throwable th2) {
                kotlin.k kVar3 = Result.b;
                failure = new Result.Failure(th2);
            }
            Boolean bool = (Boolean) (failure instanceof Result.Failure ? null : failure);
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            try {
                failure2 = new in.swiggy.android.perfkit.mediapolicy.d(((in.swiggy.android.widget.commons.mediapolicy.h) ((in.swiggy.android.perfkit.perfkit.g) aVar.f61916a.b).f61958g.getF87262a()).f69600a ? MediaPolicyMode.ENFORCED : MediaPolicyMode.SHADOW);
            } catch (Throwable th3) {
                kotlin.k kVar4 = Result.b;
                failure2 = new Result.Failure(th3);
            }
            if (Result.a(failure2) == null) {
                return new in.swiggy.android.perfkit.mediapolicy.internal.a((in.swiggy.android.perfkit.mediapolicy.d) failure2, zBooleanValue);
            }
        }
        return bVar;
    }

    public static void o0(Task task, Context context) {
        if (!task.r()) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, task.m(), null, new com.moengage.core.internal.storage.preference.a(19), 4);
            t0(context);
            return;
        }
        String str = (String) task.n();
        if (str == null || StringsKt.T(str)) {
            t0(context);
            return;
        }
        context.getClass();
        Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 17), 7);
        String strL = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.L(str);
        d0.C(strL, PushService.FCM, com.moengage.firebase.internal.a.a());
        Map map = com.moengage.core.internal.q.b;
        map.getClass();
        for (t tVar : map.values()) {
            if (tVar.b.f().f23965c.f23958a) {
                com.moengage.firebase.internal.b bVar = (com.moengage.firebase.internal.b) com.moengage.firebase.internal.d.f24618a.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.a(tVar, 12));
                bVar.f24616a.c().f(new androidx.work.impl.i(bVar, strL, context, "MoE", 4));
            }
        }
    }

    public static void p0(Context context) {
        context.getClass();
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.c(27), 7);
            Map map = com.moengage.core.internal.q.b;
            map.getClass();
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                if (((t) it.next()).b.f().f23965c.f23958a) {
                    FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new androidx.work.impl.o(context));
                    return;
                }
            }
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.c(28), 4);
        }
    }

    public static final androidx.compose.ui.geometry.d q(float f2, float f3, float f4, float f5, float f6, float f7) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L);
        return new androidx.compose.ui.geometry.d(f2, f3, f4, f5, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    public static final boolean q0(p0 p0Var, Object obj, Object obj2) {
        Object objG = p0Var.g(obj);
        if (objG == null) {
            return false;
        }
        if (!(objG instanceof androidx.collection.q0)) {
            if (!objG.equals(obj2)) {
                return false;
            }
            p0Var.k(obj);
            return true;
        }
        androidx.collection.q0 q0Var = (androidx.collection.q0) objG;
        boolean zL = q0Var.l(obj2);
        if (zL && q0Var.g()) {
            p0Var.k(obj);
        }
        return zL;
    }

    public static final androidx.compose.ui.geometry.d r(float f2, float f3, float f4, float f5, long j2) {
        return q(f2, f3, f4, f5, Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public static final void r0(p0 p0Var, Object obj) {
        boolean zG;
        long[] jArr = p0Var.f2182a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        int i5 = (i2 << 3) + i4;
                        Object obj2 = p0Var.b[i5];
                        Object obj3 = p0Var.f2183c[i5];
                        if (obj3 instanceof androidx.collection.q0) {
                            androidx.collection.q0 q0Var = (androidx.collection.q0) obj3;
                            q0Var.l(obj);
                            zG = q0Var.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            p0Var.l(i5);
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public static final void s(p0 p0Var, Object obj, Object obj2) {
        int iF = p0Var.f(obj);
        boolean z = iF < 0;
        Object obj3 = z ? null : p0Var.f2183c[iF];
        if (obj3 != null) {
            if (obj3 instanceof androidx.collection.q0) {
                ((androidx.collection.q0) obj3).a(obj2);
            } else if (obj3 != obj2) {
                androidx.collection.q0 q0Var = new androidx.collection.q0();
                q0Var.a(obj3);
                q0Var.a(obj2);
                obj2 = q0Var;
            }
            obj2 = obj3;
        }
        if (!z) {
            p0Var.f2183c[iF] = obj2;
            return;
        }
        int i2 = ~iF;
        p0Var.b[i2] = obj;
        p0Var.f2183c[i2] = obj2;
    }

    public static final void s0(View view) {
        view.getClass();
        if (!view.isAttachedToWindow()) {
            view.addOnAttachStateChangeListener(new u(1));
            return;
        }
        if (Build.VERSION.SDK_INT > 27) {
            view.requestApplyInsets();
            return;
        }
        WeakHashMap weakHashMap = x0.f10008a;
        k2 k2VarA = androidx.core.view.p0.a(view);
        if (k2VarA != null) {
            x0.d(view, k2VarA);
        } else {
            view.requestApplyInsets();
        }
    }

    public static void t0(Context context) {
        Executor executorNewCachedThreadPool;
        if (com.google.android.play.core.appupdate.b.b) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.preference.a(18), 7);
            ScheduledExecutorService scheduledExecutorService = f14990g;
            int i2 = 2;
            if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
                ExecutorServiceType executorServiceType = ExecutorServiceType.SCHEDULED_POOL;
                com.google.android.gms.common.util.concurrent.a aVar = new com.google.android.gms.common.util.concurrent.a(com.facebook.appevents.f.C("Firebase-Token-Reg", null), 1);
                int i3 = com.moengage.firebase.internal.f.f24620a[executorServiceType.ordinal()];
                if (i3 == 1) {
                    executorNewCachedThreadPool = Executors.newCachedThreadPool(aVar);
                } else if (i3 == 2) {
                    executorNewCachedThreadPool = Executors.newFixedThreadPool(1, aVar);
                } else {
                    if (i3 != 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    executorNewCachedThreadPool = Executors.newScheduledThreadPool(1, aVar);
                }
                if (executorNewCachedThreadPool == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type java.util.concurrent.ScheduledExecutorService");
                    return;
                }
                f14990g = (ScheduledExecutorService) executorNewCachedThreadPool;
            }
            androidx.appcompat.app.n nVar = new androidx.appcompat.app.n(context, i2);
            ScheduledExecutorService scheduledExecutorService2 = f14990g;
            if (scheduledExecutorService2 != null) {
                Map map = com.moengage.core.internal.q.b;
                map.getClass();
                scheduledExecutorService2.schedule(nVar, d0.w(map), TimeUnit.SECONDS);
            }
        }
    }

    public static final void u(ViewGroup viewGroup, boolean z, boolean z2) {
        viewGroup.getClass();
        in.swiggy.dls.common_component_kit.util.bindingadapters.b bVar = new in.swiggy.dls.common_component_kit.util.bindingadapters.b(z, z2, viewGroup, 1);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i2 = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        int i3 = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
        ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        int i4 = marginLayoutParams3 != null ? marginLayoutParams3.rightMargin : 0;
        ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        com.phonepe.intent.sdk.api.c cVar = new com.phonepe.intent.sdk.api.c(16, bVar, new in.swiggy.dls.common_component_kit.util.bindingadapters.a(i2, i3, i4, marginLayoutParams4 != null ? marginLayoutParams4.bottomMargin : 0));
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(viewGroup, cVar);
        s0(viewGroup);
    }

    public static final void u0(int i2, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            androidx.tracing.a.d(i2, E0(str));
            return;
        }
        String strE0 = E0(str);
        try {
            if (f14989f == null) {
                f14989f = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            Method method = f14989f;
            if (method == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            method.invoke(null, Long.valueOf(b), strE0, Integer.valueOf(i2));
        } catch (Exception e2) {
            W("traceCounter", e2);
        }
    }

    public static Object v(Task task) {
        c0.h("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            defpackage.e.f("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        c0.j(task, "Task must not be null");
        if (task.q()) {
            return I0(task);
        }
        v vVar = new v(23);
        Executor executor = com.google.android.gms.tasks.j.b;
        task.h(executor, vVar);
        task.e(executor, vVar);
        task.a(executor, vVar);
        ((CountDownLatch) vVar.b).await();
        return I0(task);
    }

    public static final void v0(View view) {
        view.getClass();
        view.setVisibility(8);
        E(view, new androidx.compose.foundation.text.w(6));
    }

    public static Object w(Task task, long j2, TimeUnit timeUnit) throws TimeoutException {
        c0.h("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            defpackage.e.f("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        c0.j(task, "Task must not be null");
        c0.j(timeUnit, "TimeUnit must not be null");
        if (task.q()) {
            return I0(task);
        }
        v vVar = new v(23);
        Executor executor = com.google.android.gms.tasks.j.b;
        task.h(executor, vVar);
        task.e(executor, vVar);
        task.a(executor, vVar);
        if (((CountDownLatch) vVar.b).await(j2, timeUnit)) {
            return I0(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static final void w0(View view) {
        view.getClass();
        view.setVisibility(8);
        E(view, new in.swiggy.android.mediabucketizer.video.a(6));
    }

    public static final void x0(View view) {
        view.getClass();
        view.setVisibility(8);
        E(view, new in.swiggy.android.mediabucketizer.video.a(5));
    }

    public static q y(Callable callable, Executor executor) {
        c0.j(executor, "Executor must not be null");
        q qVar = new q();
        executor.execute(new androidx.emoji.text.h(qVar, callable, false, 13));
        return qVar;
    }

    public static void y0(TextView textView, CharSequence charSequence) {
        CharSequence text = textView.getText();
        if (charSequence != text) {
            if (charSequence == null && text.length() == 0) {
                return;
            }
            if (!(charSequence instanceof Spanned)) {
                if ((charSequence == null) == (text == null)) {
                    if (charSequence == null) {
                        return;
                    }
                    int length = charSequence.length();
                    if (length == text.length()) {
                        for (int i2 = 0; i2 < length; i2++) {
                            if (charSequence.charAt(i2) == text.charAt(i2)) {
                            }
                        }
                        return;
                    }
                }
            } else if (charSequence.equals(text)) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    public static final void z(WorkDatabase workDatabase, androidx.work.b bVar, androidx.work.impl.n nVar) {
        int i2;
        workDatabase.getClass();
        bVar.getClass();
        ArrayList arrayListL = a0.l(nVar);
        int i3 = 0;
        while (!arrayListL.isEmpty()) {
            androidx.work.impl.n nVar2 = (androidx.work.impl.n) f0.C(arrayListL);
            List list = nVar2.f12690d;
            list.getClass();
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list2.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((g0) it.next()).b.f12662j.b() && (i2 = i2 + 1) < 0) {
                        a0.o();
                        throw null;
                    }
                }
            }
            i3 += i2;
            List list3 = nVar2.f12693g;
            if (list3 != null) {
                arrayListL.addAll(list3);
            }
        }
        if (i3 == 0) {
            return;
        }
        androidx.work.impl.model.x xVarD = workDatabase.D();
        xVarD.getClass();
        androidx.room.x xVarA = androidx.room.x.a(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
        WorkDatabase_Impl workDatabase_Impl = xVarD.f12671a;
        workDatabase_Impl.b();
        Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
        try {
            int i4 = cursorG.moveToFirst() ? cursorG.getInt(0) : 0;
            cursorG.close();
            xVarA.k();
            int i5 = bVar.f12362m;
            if (i4 + i3 <= i5) {
                return;
            }
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.r(defpackage.w.u("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", ";\nalready enqueued count: ", i5, i4, ";\ncurrent enqueue operation count: "), i3, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
        } catch (Throwable th) {
            cursorG.close();
            xVarA.k();
            throw th;
        }
    }

    public static void z0(TextView textView, in.swiggy.android.commonapp.databinding.d dVar, androidx.databinding.i iVar) {
        androidx.databinding.adapters.c cVar = (dVar == null && iVar == null) ? null : new androidx.databinding.adapters.c(dVar, iVar);
        TextWatcher textWatcher = (TextWatcher) androidx.databinding.adapters.b.a(textView, cVar, androidx.databinding.library.baseAdapters.b.textWatcher);
        if (textWatcher != null) {
            textView.removeTextChangedListener(textWatcher);
        }
        if (cVar != null) {
            textView.addTextChangedListener(cVar);
        }
    }

    public abstract void A0(androidx.activity.o0 o0Var, androidx.activity.o0 o0Var2, Window window, View view, boolean z, boolean z2);

    public abstract String D();

    public void X(androidx.sqlite.a aVar, Object[] objArr) {
        aVar.getClass();
        if (objArr == null) {
            return;
        }
        androidx.sqlite.c cVarU1 = aVar.u1(D());
        int i2 = 0;
        while (i2 < objArr.length) {
            try {
                int i3 = i2 + 1;
                try {
                    Object obj = objArr[i2];
                    if (obj != null) {
                        x(cVarU1, obj);
                        cVarU1.s1();
                        cVarU1.reset();
                        androidx.room.util.a.c(aVar);
                    }
                    i2 = i3;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new NoSuchElementException(e2.getMessage());
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.google.android.gms.dynamite.f.S(cVarU1, th);
                    throw th2;
                }
            }
        }
        com.google.android.gms.dynamite.f.S(cVarU1, null);
    }

    public void t(Window window) {
        window.getClass();
    }

    public abstract void x(androidx.sqlite.c cVar, Object obj);
}
