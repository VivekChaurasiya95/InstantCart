package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Paint;
import android.hardware.display.DisplayManager;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.DisplayMetrics;
import android.view.ActionMode;
import android.view.Display;
import android.view.FrameMetrics;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.foundation.text.contextmenu.internal.z;
import androidx.compose.material.q5;
import androidx.compose.material.s2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.h0;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.model.a0;
import com.facebook.FacebookException;
import com.facebook.appevents.AppEvent;
import com.facebook.internal.x;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextGradient;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.nux.utils.NuxExtensions$getListOfStringsFromString$type$1;
import in.swiggy.android.overlay.data.OverlayRemovalState;
import in.swiggy.android.overlay.data.OverlayType;
import io.reactivex.internal.operators.flowable.m0;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.q1;
import kotlinx.serialization.internal.r1;
import okio.n0;
import okio.s0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f16337a = 0;
    public static long b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f16338c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f16339d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f16340e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f16341f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f16342g = "NoCarrier";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f16343h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Locale f16344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f16345j = 0;

    public static final void A(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            com.google.gson.internal.c.i(i4, defpackage.w.u("fromIndex: ", ", toIndex: ", i2, i3, ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            com.google.gson.internal.c.t(defpackage.w.g(i2, i3, "fromIndex: ", " > toIndex: "));
        }
    }

    public static final void A0(Context context, JSONObject jSONObject) {
        Locale locale;
        int i2;
        int i3;
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("a2");
        if (b == -1 || System.currentTimeMillis() - b >= 1800000) {
            b = System.currentTimeMillis();
            try {
                TimeZone timeZone = TimeZone.getDefault();
                String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
                displayName.getClass();
                f16340e = displayName;
                String id = timeZone.getID();
                id.getClass();
                f16341f = id;
            } catch (AssertionError | Exception unused) {
            }
            if (Intrinsics.e(f16342g, "NoCarrier")) {
                try {
                    Object systemService = context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
                    systemService.getClass();
                    String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
                    networkOperatorName.getClass();
                    f16342g = networkOperatorName;
                } catch (Exception unused2) {
                }
            }
            try {
                if ("mounted".equals(Environment.getExternalStorageState())) {
                    StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                    f16338c = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
                }
                f16338c = Math.round(f16338c / 1.073741824E9d);
            } catch (Exception unused3) {
            }
            try {
                if ("mounted".equals(Environment.getExternalStorageState())) {
                    StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
                    f16339d = ((long) statFs2.getAvailableBlocks()) * ((long) statFs2.getBlockSize());
                }
                f16339d = Math.round(f16339d / 1.073741824E9d);
            } catch (Exception unused4) {
            }
        }
        String packageName = context.getPackageName();
        int i4 = -1;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            if (packageInfo == null) {
                return;
            }
            i4 = packageInfo.versionCode;
            f16343h = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused5) {
        }
        jSONArray.put(packageName);
        jSONArray.put(i4);
        jSONArray.put(f16343h);
        jSONArray.put(Build.VERSION.RELEASE);
        jSONArray.put(Build.MODEL);
        try {
            locale = context.getResources().getConfiguration().locale;
        } catch (Exception unused6) {
            locale = Locale.getDefault();
        }
        f16344i = locale;
        StringBuilder sb = new StringBuilder();
        Locale locale2 = f16344i;
        String language = locale2 != null ? locale2.getLanguage() : null;
        if (language == null) {
            language = "";
        }
        sb.append(language);
        sb.append('_');
        Locale locale3 = f16344i;
        String country = locale3 != null ? locale3.getCountry() : null;
        sb.append(country != null ? country : "");
        jSONArray.put(sb.toString());
        jSONArray.put(f16340e);
        jSONArray.put(f16342g);
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        try {
            Object systemService2 = context.getSystemService("display");
            DisplayManager displayManager = systemService2 instanceof DisplayManager ? (DisplayManager) systemService2 : null;
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                display.getMetrics(displayMetrics);
                i2 = displayMetrics.widthPixels;
                try {
                    i3 = displayMetrics.heightPixels;
                    try {
                        d2 = displayMetrics.density;
                    } catch (Exception unused7) {
                    }
                } catch (Exception unused8) {
                    i3 = 0;
                }
            } else {
                i2 = 0;
                i3 = 0;
            }
        } catch (Exception unused9) {
        }
        jSONArray.put(i2);
        jSONArray.put(i3);
        jSONArray.put(new DecimalFormat("#.##").format(d2));
        int i5 = f16337a;
        if (i5 <= 0) {
            try {
                File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new w(0));
                if (fileArrListFiles != null) {
                    f16337a = fileArrListFiles.length;
                }
            } catch (Exception unused10) {
            }
            if (f16337a <= 0) {
                f16337a = Math.max(Runtime.getRuntime().availableProcessors(), 1);
            }
            i5 = f16337a;
        }
        jSONArray.put(i5);
        jSONArray.put(f16338c);
        jSONArray.put(f16339d);
        jSONArray.put(f16341f);
        jSONObject.put("extinfo", JSONArrayInstrumentation.toString(jSONArray));
    }

    public static void B(Context context, String str) {
        CookieSyncManager.createInstance(context).sync();
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            return;
        }
        for (String str2 : (String[]) StringsKt__StringsKt.split$default(cookie, new String[]{";"}, false, 0, 6, null).toArray(new String[0])) {
            String[] strArr = (String[]) StringsKt__StringsKt.split$default(str2, new String[]{"="}, false, 0, 6, null).toArray(new String[0]);
            if (strArr.length > 0) {
                StringBuilder sb = new StringBuilder();
                String str3 = strArr[0];
                int length = str3.length() - 1;
                int i2 = 0;
                boolean z = false;
                while (i2 <= length) {
                    boolean z2 = Intrinsics.f(str3.charAt(!z ? i2 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i2++;
                    } else {
                        z = true;
                    }
                }
                sb.append(str3.subSequence(i2, length + 1).toString());
                sb.append("=;expires=Sat, 1 Jan 2000 00:00:01 UTC;");
                cookieManager.setCookie(str, sb.toString());
            }
        }
        cookieManager.removeExpiredCookie();
    }

    public static void B0(TextView textView, int i2) {
        in.swiggy.android.feature.logout.a.l(i2);
        if (Build.VERSION.SDK_INT >= 28) {
            androidx.compose.ui.graphics.layer.m.j(textView, i2);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), i2 + i3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static final void C(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void C0(TextView textView, int i2) {
        in.swiggy.android.feature.logout.a.l(i2);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2 - i3);
        }
    }

    public static final String D(String str) {
        return n0(str) ? "" : str;
    }

    public static void D0(TextView textView, int i2) {
        in.swiggy.android.feature.logout.a.l(i2);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i2 != fontMetricsInt) {
            textView.setLineSpacing(i2 - fontMetricsInt, 1.0f);
        }
    }

    public static in.swiggy.android.commons.rxjava.b E(Callable callable, io.reactivex.s sVar) {
        int i2 = io.reactivex.d.f86431a;
        m0 m0VarP = new io.reactivex.internal.operators.flowable.t(callable).p(sVar);
        in.swiggy.android.commons.rxjava.b bVar = new in.swiggy.android.commons.rxjava.b();
        m0VarP.a(bVar);
        return bVar;
    }

    public static final byte[] E0(Set set) throws IOException {
        set.getClass();
        if (set.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    androidx.work.d dVar = (androidx.work.d) it.next();
                    objectOutputStream.writeUTF(dVar.a().toString());
                    objectOutputStream.writeBoolean(dVar.b());
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                com.facebook.appevents.c.j(byteArrayOutputStream, th3);
                throw th4;
            }
        }
    }

    public static void F(Callable callable) {
        E(callable, io.reactivex.schedulers.f.f86928d);
    }

    public static final String F0(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.getClass();
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            bArrDigest.getClass();
            for (byte b2 : bArrDigest) {
                sb.append(Integer.toHexString((b2 >> 4) & 15));
                sb.append(Integer.toHexString(b2 & 15));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static final HashSet G(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            String string = jSONArray.getString(i2);
            string.getClass();
            hashSet.add(string);
        }
        return hashSet;
    }

    public static final okio.x G0(InputStream inputStream) {
        inputStream.getClass();
        return new okio.x(inputStream, new s0());
    }

    public static final ArrayList H(JSONArray jSONArray) {
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                String string = jSONArray.getString(i2);
                string.getClass();
                arrayList.add(string);
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static final int H0(WorkInfo$State workInfo$State) {
        workInfo$State.getClass();
        switch (a0.f12616a[workInfo$State.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                androidx.work.impl.model.p.j();
                return 0;
        }
    }

    public static final HashMap I(JSONObject jSONObject) {
        jSONObject.getClass();
        HashMap map = new HashMap();
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames != null) {
            int length = jSONArrayNames.length();
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    String string = jSONArrayNames.getString(i2);
                    string.getClass();
                    Object objI = jSONObject.get(string);
                    if (objI instanceof JSONObject) {
                        objI = I((JSONObject) objI);
                    }
                    objI.getClass();
                    map.put(string, objI);
                } catch (JSONException unused) {
                }
            }
        }
        return map;
    }

    public static final Pair I0(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    public static final HashMap J(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (strOptString != null) {
                next.getClass();
                map.put(next, strOptString);
            }
        }
        return map;
    }

    public static final androidx.work.impl.utils.k J0(byte[] bArr) throws IOException {
        bArr.getClass();
        if (Build.VERSION.SDK_INT < 28 || bArr.length == 0) {
            return new androidx.work.impl.utils.k(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int i2 = objectInputStream.readInt();
                int[] iArr = new int[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    iArr[i3] = objectInputStream.readInt();
                }
                int i4 = objectInputStream.readInt();
                int[] iArr2 = new int[i4];
                for (int i5 = 0; i5 < i4; i5++) {
                    iArr2[i5] = objectInputStream.readInt();
                }
                androidx.work.impl.utils.k kVarP = z.p(iArr2, iArr);
                objectInputStream.close();
                byteArrayInputStream.close();
                return kVarP;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(objectInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                com.facebook.appevents.c.j(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    public static final int K(InputStream inputStream, FilterOutputStream filterOutputStream) throws Throwable {
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            try {
                byte[] bArr = new byte[8192];
                int i2 = 0;
                while (true) {
                    int i3 = bufferedInputStream2.read(bArr);
                    if (i3 == -1) {
                        break;
                    }
                    filterOutputStream.write(bArr, 0, i3);
                    i2 += i3;
                }
                bufferedInputStream2.close();
                if (inputStream != null) {
                    inputStream.close();
                }
                return i2;
            } catch (Throwable th) {
                th = th;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static ActionMode.Callback K0(ActionMode.Callback callback) {
        return (!(callback instanceof androidx.core.widget.j) || Build.VERSION.SDK_INT < 26) ? callback : ((androidx.core.widget.j) callback).a();
    }

    public static in.swiggy.android.commons.rxjava.c L(Callable callable, long j2, TimeUnit timeUnit, io.reactivex.s sVar) {
        int i2 = io.reactivex.d.f86431a;
        io.reactivex.internal.operators.flowable.h hVar = new io.reactivex.internal.operators.flowable.h(new io.reactivex.internal.operators.flowable.t(callable), io.reactivex.d.q(j2, timeUnit, sVar));
        in.swiggy.android.commons.rxjava.c cVar = new in.swiggy.android.commons.rxjava.c();
        hVar.a(cVar);
        return cVar;
    }

    public static void L0(String str) {
        boolean zContains;
        str.getClass();
        if (str.length() == 0 || str.length() > 40) {
            throw new FacebookException(String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{str, 40}, 2)));
        }
        HashSet hashSet = AppEvent.f15929f;
        synchronized (hashSet) {
            zContains = hashSet.contains(str);
        }
        if (zContains) {
            return;
        }
        if (!androidx.compose.ui.unit.a.C("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$", str)) {
            throw new FacebookException(String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{str}, 1)));
        }
        synchronized (hashSet) {
            hashSet.add(str);
        }
    }

    public static final void M(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public static final String M0(String str, TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        int i2 = in.swiggy.android.dls.textview.w.b[textStyleV2.ordinal()];
        boolean z = true;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            z = false;
        }
        if (!z) {
            return str;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return upperCase;
    }

    public static final void N(Window window, final Function0 function0) {
        window.getClass();
        final Handler handler = new Handler(Looper.getMainLooper());
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener = new Window.OnFrameMetricsAvailableListener() { // from class: in.swiggy.android.utils.h0
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window2, FrameMetrics frameMetrics, int i2) {
                Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                if (ref$BooleanRef2.f87424a) {
                    return;
                }
                ref$BooleanRef2.f87424a = true;
                Object obj = ref$ObjectRef.f87429a;
                if (obj == null) {
                    Intrinsics.l("listener");
                    throw null;
                }
                window2.removeOnFrameMetricsAvailableListener((Window.OnFrameMetricsAvailableListener) obj);
                handler.post(new androidx.compose.ui.platform.l(4, function0));
            }
        };
        ref$ObjectRef.f87429a = onFrameMetricsAvailableListener;
        window.addOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener, handler);
    }

    public static ActionMode.Callback N0(ActionMode.Callback callback, TextView textView) {
        int i2 = Build.VERSION.SDK_INT;
        return (i2 < 26 || i2 > 27 || (callback instanceof androidx.core.widget.j) || callback == null) ? callback : new androidx.core.widget.j(callback, textView);
    }

    public static final c0 O(c0 c0Var) {
        c0 c0Var2;
        c0 c0VarY = c0Var.Y();
        while (true) {
            c0 c0Var3 = c0VarY;
            c0Var2 = c0Var;
            c0Var = c0Var3;
            if (c0Var == null) {
                break;
            }
            c0VarY = c0Var.Y();
        }
        g1 g1Var = c0Var2 instanceof g1 ? (g1) c0Var2 : null;
        if (g1Var == null) {
            return c0Var2;
        }
        g1 g1Var2 = g1Var.t;
        while (true) {
            g1 g1Var3 = g1Var2;
            g1 g1Var4 = g1Var;
            g1Var = g1Var3;
            if (g1Var == null) {
                return g1Var4;
            }
            g1Var2 = g1Var.t;
        }
    }

    public static void O0(Parcel parcel, int i2, Bundle bundle, boolean z) {
        if (bundle == null) {
            if (z) {
                d1(parcel, i2, 0);
            }
        } else {
            int iE1 = e1(i2, parcel);
            parcel.writeBundle(bundle);
            f1(iE1, parcel);
        }
    }

    public static final b1 P(b1 b1Var, boolean z, boolean z2, androidx.compose.runtime.m mVar, int i2) {
        b1Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(1540882029);
        if (z2 || !z) {
            i0Var.s(false);
            return b1Var;
        }
        b1 b1VarB = androidx.compose.ui.text.android.k.b(b1Var, i0Var);
        i0Var.s(false);
        return b1VarB;
    }

    public static void P0(Parcel parcel, int i2, byte[] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                d1(parcel, i2, 0);
            }
        } else {
            int iE1 = e1(i2, parcel);
            parcel.writeByteArray(bArr);
            f1(iE1, parcel);
        }
    }

    public static final byte[] Q(androidx.work.impl.utils.k kVar) throws IOException {
        kVar.getClass();
        if (Build.VERSION.SDK_INT < 28) {
            return new byte[0];
        }
        NetworkRequest networkRequest = (NetworkRequest) kVar.f12762a;
        if (networkRequest == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] iArrF = androidx.work.impl.utils.n.f(networkRequest);
                int[] iArrE = androidx.work.impl.utils.n.e(networkRequest);
                objectOutputStream.writeInt(iArrF.length);
                for (int i2 : iArrF) {
                    objectOutputStream.writeInt(i2);
                }
                objectOutputStream.writeInt(iArrE.length);
                for (int i3 : iArrE) {
                    objectOutputStream.writeInt(i3);
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                com.facebook.appevents.c.j(byteArrayOutputStream, th3);
                throw th4;
            }
        }
    }

    public static void Q0(Parcel parcel, int i2, byte[][] bArr) {
        if (bArr == null) {
            return;
        }
        int iE1 = e1(i2, parcel);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        f1(iE1, parcel);
    }

    public static final String R(Context context) {
        if (context == null) {
            return "null";
        }
        return context == context.getApplicationContext() ? "unknown" : context.getClass().getSimpleName();
    }

    public static void R0(Parcel parcel, int i2, Double d2) {
        if (d2 == null) {
            return;
        }
        d1(parcel, i2, 8);
        parcel.writeDouble(d2.doubleValue());
    }

    public static final String S(Context context) {
        try {
            com.facebook.k kVar = com.facebook.k.f16347a;
            com.facebook.appevents.cloudbridge.c.W();
            String str = com.facebook.k.f16350e;
            if (str != null) {
                return str;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i2 = applicationInfo.labelRes;
            if (i2 == 0) {
                return applicationInfo.nonLocalizedLabel.toString();
            }
            String string = context.getString(i2);
            string.getClass();
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    public static void S0(Parcel parcel, int i2, Float f2) {
        if (f2 == null) {
            return;
        }
        d1(parcel, i2, 4);
        parcel.writeFloat(f2.floatValue());
    }

    public static final JSONObject T() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(x.class)) {
            return null;
        }
        try {
            String string = com.facebook.k.a().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
            if (string != null) {
                try {
                    return new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, x.class);
            return null;
        }
    }

    public static void T0(Parcel parcel, int i2, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iE1 = e1(i2, parcel);
        parcel.writeStrongBinder(iBinder);
        f1(iE1, parcel);
    }

    public static com.moengage.pushbase.internal.o U() {
        com.moengage.pushbase.internal.o oVar;
        com.moengage.pushbase.internal.o oVar2 = com.moengage.pushbase.internal.o.f24705a;
        if (oVar2 != null) {
            return oVar2;
        }
        synchronized (com.moengage.pushbase.internal.o.class) {
            try {
                oVar = com.moengage.pushbase.internal.o.f24705a;
                if (oVar == null) {
                    oVar = new com.moengage.pushbase.internal.o();
                }
                com.moengage.pushbase.internal.o.f24705a = oVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVar;
    }

    public static void U0(Parcel parcel, int i2, int[] iArr, boolean z) {
        if (iArr == null) {
            if (z) {
                d1(parcel, i2, 0);
            }
        } else {
            int iE1 = e1(i2, parcel);
            parcel.writeIntArray(iArr);
            f1(iE1, parcel);
        }
    }

    public static com.moengage.core.internal.authorization.a V(com.moengage.core.internal.model.t tVar) {
        tVar.getClass();
        return (com.moengage.core.internal.authorization.a) com.moengage.core.internal.authorization.a.f23991d.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.a(tVar, 5));
    }

    public static void V0(Parcel parcel, int i2, Integer num) {
        if (num == null) {
            return;
        }
        d1(parcel, i2, 4);
        parcel.writeInt(num.intValue());
    }

    public static final String W(JSONObject jSONObject) {
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return kotlin.text.x.t(string, "\\/", RemoteSettings.FORWARD_SLASH_STRING, false);
    }

    public static void W0(Parcel parcel, int i2, Long l2) {
        if (l2 == null) {
            return;
        }
        d1(parcel, i2, 8);
        parcel.writeLong(l2.longValue());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0075  */
    /* JADX WARN: Code duplicated, block: B:8:0x003a  */
    public static in.swiggy.koordinates.compass.core.dataModels.j X(SharedPreferences sharedPreferences) {
        in.swiggy.koordinates.core.e eVar;
        in.swiggy.koordinates.core.e eVar2;
        sharedPreferences.getClass();
        in.swiggy.koordinates.core.e eVar3 = null;
        String string = sharedPreferences.getString("last_selected_address_location", null);
        if (string != null) {
            List listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null);
            if (listSplit$default.size() == 2) {
                try {
                    eVar = new in.swiggy.koordinates.core.e(Double.parseDouble((String) listSplit$default.get(0)), Double.parseDouble((String) listSplit$default.get(1)));
                } catch (Exception unused) {
                    eVar = null;
                }
            } else {
                eVar = null;
            }
        } else {
            eVar = null;
        }
        in.swiggy.koordinates.compass.core.dataModels.o oVar = in.swiggy.koordinates.compass.core.dataModels.o.f84871a;
        if (eVar != null) {
            return new in.swiggy.koordinates.compass.core.dataModels.j(eVar, oVar);
        }
        String string2 = sharedPreferences.getString("last_selected_custom_location", null);
        if (string2 != null) {
            List listSplit$default2 = StringsKt__StringsKt.split$default(string2, new String[]{","}, false, 0, 6, null);
            if (listSplit$default2.size() == 2) {
                try {
                    eVar2 = new in.swiggy.koordinates.core.e(Double.parseDouble((String) listSplit$default2.get(0)), Double.parseDouble((String) listSplit$default2.get(1)));
                } catch (Exception unused2) {
                    eVar2 = null;
                }
            } else {
                eVar2 = null;
            }
        } else {
            eVar2 = null;
        }
        if (eVar2 != null) {
            return new in.swiggy.koordinates.compass.core.dataModels.j(eVar2, oVar);
        }
        String string3 = sharedPreferences.getString("last_known_gps_location", null);
        if (string3 != null) {
            List listSplit$default3 = StringsKt__StringsKt.split$default(string3, new String[]{","}, false, 0, 6, null);
            if (listSplit$default3.size() == 2) {
                try {
                    eVar3 = new in.swiggy.koordinates.core.e(Double.parseDouble((String) listSplit$default3.get(0)), Double.parseDouble((String) listSplit$default3.get(1)));
                } catch (Exception unused3) {
                }
            }
        }
        return eVar3 != null ? new in.swiggy.koordinates.compass.core.dataModels.j(eVar3, oVar) : new in.swiggy.koordinates.compass.core.dataModels.j(new in.swiggy.koordinates.core.e(12.928393d, 77.693136d), in.swiggy.koordinates.compass.core.dataModels.p.f84872a);
    }

    public static void X0(Parcel parcel, int i2, Parcelable parcelable, int i3, boolean z) {
        if (parcelable == null) {
            if (z) {
                d1(parcel, i2, 0);
            }
        } else {
            int iE1 = e1(i2, parcel);
            parcelable.writeToParcel(parcel, i3);
            f1(iE1, parcel);
        }
    }

    public static final ArrayList Y(String str) {
        try {
            Object objB = kotlin.jvm.internal.m.t().b(str, new NuxExtensions$getListOfStringsFromString$type$1().getType());
            objB.getClass();
            return (ArrayList) objB;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("NuxExtensions", e2);
            return new ArrayList();
        }
    }

    public static void Y0(Parcel parcel, int i2, String str, boolean z) {
        if (str == null) {
            if (z) {
                d1(parcel, i2, 0);
            }
        } else {
            int iE1 = e1(i2, parcel);
            parcel.writeString(str);
            f1(iE1, parcel);
        }
    }

    public static final Method Z(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static void Z0(Parcel parcel, int i2, String[] strArr, boolean z) {
        if (strArr == null) {
            if (z) {
                d1(parcel, i2, 0);
            }
        } else {
            int iE1 = e1(i2, parcel);
            parcel.writeStringArray(strArr);
            f1(iE1, parcel);
        }
    }

    public static final void a(final String str, final TextStyleV2 textStyleV2, TextColor textColor, TextColor textColor2, final float f2, androidx.compose.ui.q qVar, final int i2, int i3, boolean z, Function1 function1, boolean z2, androidx.compose.runtime.m mVar, final int i4) {
        final TextColor textColor3;
        TextColor textColor4;
        final androidx.compose.ui.q qVar2;
        final int i5;
        final boolean z3;
        final boolean z4;
        final Function1 function2;
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        textColor2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1339227809);
        if (((i4 | (i0Var.g(str) ? 4 : 2) | (i0Var.d(f2) ? 16384 : 8192) | 918749184) & 306783379) == 306783378 && i0Var.I()) {
            i0Var.c0();
            textColor3 = textColor;
            textColor4 = textColor2;
            qVar2 = qVar;
            i5 = i3;
            z3 = z;
            function2 = function1;
            z4 = z2;
        } else {
            i0Var.j0(1849434622);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.dls.compose.addbutton.u(6);
                i0Var.t0(objU);
            }
            Function1 function3 = (Function1) objU;
            i0Var.s(false);
            boolean z5 = ((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity;
            textColor3 = textColor;
            textColor4 = textColor2;
            e(z5, androidx.compose.runtime.internal.g.d(597920187, new in.swiggy.android.dls.compose.addbutton.i(z5, str, textStyleV2, b1.b(androidx.compose.ui.text.android.k.f(textStyleV2, i0Var), androidx.compose.ui.graphics.i0.k(f2, androidx.compose.ui.text.android.k.e(textColor3, i0Var), androidx.compose.ui.text.android.k.e(textColor4, i0Var)), 0L, null, null, 0L, 0, 0L, new h0(!z5), null, 16252926), i2, function3), i0Var), i0Var, 48, 0);
            qVar2 = androidx.compose.ui.n.b;
            i5 = 1;
            z3 = true;
            z4 = true;
            function2 = function3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final TextColor textColor5 = textColor4;
            y1VarW.f6839d = new Function2(str, textStyleV2, textColor3, textColor5, f2, qVar2, i2, i5, z3, function2, z4, i4) { // from class: in.swiggy.android.dls.compose.textview.e

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f44565a;
                public final /* synthetic */ TextStyleV2 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ TextColor f44566c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ TextColor f44567d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f44568e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f44569f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ int f44570g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ int f44571h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ boolean f44572i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ Function1 f44573j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ boolean f44574k;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1576369);
                    x.a(this.f44565a, this.b, this.f44566c, this.f44567d, this.f44568e, this.f44569f, this.f44570g, this.f44571h, this.f44572i, this.f44573j, this.f44574k, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final Method a0(String str, String str2, Class... clsArr) {
        try {
            return Z(Class.forName(str), str2, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static void a1(Parcel parcel, int i2, List list) {
        if (list == null) {
            return;
        }
        int iE1 = e1(i2, parcel);
        parcel.writeStringList(list);
        f1(iE1, parcel);
    }

    public static final void b(final String str, final String str2, final TextStyle textStyle, final TextColor textColor, final androidx.compose.ui.q qVar, final int i2, int i3, boolean z, Function1 function1, boolean z2, androidx.compose.runtime.m mVar, final int i4) {
        String upperCase;
        i0 i0Var;
        final boolean z3;
        final boolean z4;
        final int i5;
        final Function1 function2;
        str.getClass();
        str2.getClass();
        textStyle.getClass();
        textColor.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-223553183);
        int i6 = i4 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.g(str2) ? 32 : 16) | (i0Var2.e(textStyle.ordinal()) ? 256 : 128) | (i0Var2.e(textColor.ordinal()) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(qVar) ? 16384 : 8192) | 920125440;
        if ((306783379 & i6) == 306783378 && i0Var2.I()) {
            i0Var2.c0();
            i5 = i3;
            z3 = z;
            function2 = function1;
            z4 = z2;
            i0Var = i0Var2;
        } else {
            i0Var2.j0(1849434622);
            Object objU = i0Var2.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.dls.compose.addbutton.u(7);
                i0Var2.t0(objU);
            }
            Function1 function3 = (Function1) objU;
            i0Var2.s(false);
            b1 b1VarB = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), 0L, 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252927);
            switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                case 23:
                case 24:
                case 25:
                case 26:
                case 30:
                case 33:
                case 34:
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                    upperCase = str2.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                case 28:
                case 29:
                case 31:
                case 32:
                default:
                    upperCase = str2;
                    break;
            }
            b1 b1VarP = P(b1VarB, true, false, i0Var2, 432);
            org.jose4j.jwa.e eVar = new org.jose4j.jwa.e(21);
            eVar.I(str);
            eVar.G();
            eVar.k(androidx.compose.ui.graphics.a0.c(0.6f, androidx.compose.ui.text.android.k.e(textColor, i0Var2), 14));
            eVar.H(b1VarP);
            eVar.I(" ");
            eVar.I(upperCase);
            eVar.k(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.ui.text.android.k.e(textColor, i0Var2), 15));
            i0Var = i0Var2;
            q5.c(eVar.j(), qVar, 0L, 0L, null, 0L, null, 0L, 1, false, i2, 0, null, function3, null, i0Var, ((i6 >> 9) & 112) | 805306368, 1575984, 185852);
            z3 = true;
            z4 = true;
            i5 = 1;
            function2 = function3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(str, str2, textStyle, textColor, qVar, i2, i5, z3, function2, z4, i4) { // from class: in.swiggy.android.dls.compose.textview.c

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f44544a;
                public final /* synthetic */ String b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ TextStyle f44545c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ TextColor f44546d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f44547e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f44548f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ int f44549g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ boolean f44550h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function1 f44551i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ boolean f44552j;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(196609);
                    x.b(this.f44544a, this.b, this.f44545c, this.f44546d, this.f44547e, this.f44548f, this.f44549g, this.f44550h, this.f44551i, this.f44552j, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final Object b0(String str, String str2, JSONObject jSONObject) {
        jSONObject.getClass();
        Object objOpt = jSONObject.opt(str);
        if (objOpt != null && (objOpt instanceof String)) {
            objOpt = new JSONTokener((String) objOpt).nextValue();
        }
        if (objOpt == null || (objOpt instanceof JSONObject) || (objOpt instanceof JSONArray)) {
            return objOpt;
        }
        if (str2 == null) {
            throw new FacebookException("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt(str2, objOpt);
        return jSONObject2;
    }

    public static void b1(Parcel parcel, int i2, Parcelable[] parcelableArr, int i3) {
        if (parcelableArr == null) {
            return;
        }
        int iE1 = e1(i2, parcel);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i3);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        f1(iE1, parcel);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0140  */
    /* JADX WARN: Code duplicated, block: B:103:0x014b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0150  */
    /* JADX WARN: Code duplicated, block: B:109:0x0178  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:114:0x021f  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00da  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0128  */
    /* JADX WARN: Code duplicated, block: B:95:0x012b  */
    /* JADX WARN: Code duplicated, block: B:99:0x013d A[DONT_INVERT] */
    public static final void c(androidx.compose.ui.q qVar, androidx.compose.ui.text.h hVar, TextStyle textStyle, TextColor textColor, int i2, androidx.compose.ui.text.style.j jVar, int i3, boolean z, Function1 function1, Map map, boolean z2, androidx.compose.runtime.m mVar, int i4, int i5) {
        androidx.compose.ui.q qVar2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        androidx.compose.ui.text.style.j jVar2;
        int i11;
        int i12;
        int i13;
        androidx.compose.ui.q qVar3;
        b1 b1VarB;
        TextStyle textStyle2;
        TextColor textColor2;
        int i14;
        androidx.compose.ui.text.style.j jVar3;
        Object objU;
        Function1 function2;
        Map mapC;
        b1 b1VarG;
        TextStyle textStyle3;
        boolean z3;
        TextColor textColor3;
        androidx.compose.ui.q qVar4;
        int i15;
        int i16;
        Map map2;
        Function1 function3;
        TextStyle textStyle4;
        TextColor textColor4;
        boolean z4;
        boolean z5;
        androidx.compose.ui.graphics.a0 a0Var;
        long j2;
        y1 y1VarW;
        i0 i0Var = (i0) mVar;
        i0Var.l0(447826699);
        int i17 = i5 & 1;
        if (i17 != 0) {
            i6 = i4 | 6;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i6 = i4 | (i0Var.g(qVar2) ? 4 : 2);
        }
        int i18 = i6 | (i0Var.g(hVar) ? 32 : 16);
        int i19 = i5 & 4;
        if (i19 != 0) {
            i7 = i18 | 384;
        } else {
            i7 = i18 | (i0Var.e(textStyle == null ? -1 : textStyle.ordinal()) ? 256 : 128);
        }
        int i20 = i5 & 8;
        if (i20 != 0) {
            i8 = i7 | 3072;
        } else {
            i8 = i7 | (i0Var.e(textColor != null ? textColor.ordinal() : -1) ? Barcode.FORMAT_PDF417 : 1024);
        }
        int i21 = i5 & 16;
        if (i21 != 0) {
            i10 = i8 | 24576;
            i9 = i2;
        } else {
            i9 = i2;
            i10 = i8 | (i0Var.e(i9) ? 16384 : 8192);
        }
        int i22 = i5 & 32;
        if (i22 != 0) {
            i11 = i10 | 196608;
            jVar2 = jVar;
        } else {
            jVar2 = jVar;
            i11 = i10 | (i0Var.g(jVar2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        }
        int i23 = i5 & 64;
        if (i23 == 0) {
            if ((i4 & 1572864) == 0) {
                i12 = i3;
                i11 |= i0Var.e(i12) ? 1048576 : 524288;
            }
            i13 = i11 | 918552576;
            if ((306783379 & i13) == 306783378 || !i0Var.I()) {
                if (i17 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                b1VarB = null;
                if (i19 != 0) {
                    textStyle2 = null;
                } else {
                    textStyle2 = textStyle;
                }
                if (i20 != 0) {
                    textColor2 = null;
                } else {
                    textColor2 = textColor;
                }
                if (i21 != 0) {
                    i14 = Integer.MAX_VALUE;
                } else {
                    i14 = i9;
                }
                if (i22 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i23 != 0) {
                    i12 = 1;
                }
                i0Var.j0(1849434622);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.dls.compose.addbutton.u(8);
                    i0Var.t0(objU);
                }
                function2 = (Function1) objU;
                i0Var.s(false);
                mapC = p0.c();
                i0Var.j0(864745019);
                if (textStyle2 == null) {
                    b1VarG = null;
                } else {
                    b1VarG = androidx.compose.ui.text.android.k.g(textStyle2, i0Var);
                }
                i0Var.s(false);
                i0Var.j0(864745734);
                if (b1VarG != null) {
                    a0Var = textColor2 != null ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var)) : null;
                    if (a0Var != null) {
                        j2 = a0Var.f7017a;
                    } else {
                        j2 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    b1VarB = b1.b(b1VarG, j2, 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                }
                i0Var.s(false);
                if (b1VarB != null) {
                    i0Var.j0(1037495640);
                    b1 b1VarP = P(b1VarB, true, false, i0Var, 432);
                    int i24 = i13 >> 3;
                    textColor3 = textColor2;
                    z3 = true;
                    textStyle3 = textStyle2;
                    q5.c(hVar, qVar3, 0L, 0L, null, 0L, jVar3, 0L, i12, false, i14, 0, mapC, function2, b1VarP, i0Var, (i24 & 14) | ((i13 << 3) & 112) | (1879048192 & (i13 << 12)), (i24 & 7168) | ((i13 >> 15) & 112) | 1769472, 22012);
                    i0Var = i0Var;
                    i0Var.s(false);
                } else {
                    textStyle3 = textStyle2;
                    z3 = true;
                    textColor3 = textColor2;
                    i0Var.j0(1037815002);
                    int i25 = i13 >> 3;
                    q5.c(hVar, qVar3, 0L, 0L, null, 0L, jVar3, 0L, i12, false, i14, 0, mapC, function2, null, i0Var, (i25 & 14) | ((i13 << 3) & 112) | ((i13 << 12) & 1879048192), ((i13 >> 15) & 112) | (i25 & 7168) | 1769472, 153084);
                    i0Var = i0Var;
                    i0Var.s(false);
                }
                qVar4 = qVar3;
                jVar2 = jVar3;
                i15 = i12;
                i16 = i14;
                map2 = mapC;
                function3 = function2;
                textStyle4 = textStyle3;
                textColor4 = textColor3;
                z4 = z3;
                z5 = z4;
            } else {
                i0Var.c0();
                textStyle4 = textStyle;
                function3 = function1;
                map2 = map;
                z5 = z2;
                qVar4 = qVar2;
                i16 = i9;
                i15 = i12;
                textColor4 = textColor;
                z4 = z;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar4, hVar, textStyle4, textColor4, i16, jVar2, i15, z4, function3, map2, z5, i4, i5, 0);
            }
        }
        i11 |= 1572864;
        i12 = i3;
        i13 = i11 | 918552576;
        if ((306783379 & i13) == 306783378) {
            if (i17 != 0) {
                qVar3 = androidx.compose.ui.n.b;
            } else {
                qVar3 = qVar2;
            }
            b1VarB = null;
            if (i19 != 0) {
                textStyle2 = null;
            } else {
                textStyle2 = textStyle;
            }
            if (i20 != 0) {
                textColor2 = null;
            } else {
                textColor2 = textColor;
            }
            if (i21 != 0) {
                i14 = Integer.MAX_VALUE;
            } else {
                i14 = i9;
            }
            if (i22 != 0) {
                jVar3 = null;
            } else {
                jVar3 = jVar2;
            }
            if (i23 != 0) {
                i12 = 1;
            }
            i0Var.j0(1849434622);
            objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.dls.compose.addbutton.u(8);
                i0Var.t0(objU);
            }
            function2 = (Function1) objU;
            i0Var.s(false);
            mapC = p0.c();
            i0Var.j0(864745019);
            if (textStyle2 == null) {
                b1VarG = null;
            } else {
                b1VarG = androidx.compose.ui.text.android.k.g(textStyle2, i0Var);
            }
            i0Var.s(false);
            i0Var.j0(864745734);
            if (b1VarG != null) {
                if (textColor2 != null) {
                }
                if (a0Var != null) {
                    j2 = a0Var.f7017a;
                } else {
                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                }
                b1VarB = b1.b(b1VarG, j2, 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
            }
            i0Var.s(false);
            if (b1VarB != null) {
                i0Var.j0(1037495640);
                b1 b1VarP2 = P(b1VarB, true, false, i0Var, 432);
                int i26 = i13 >> 3;
                textColor3 = textColor2;
                z3 = true;
                textStyle3 = textStyle2;
                q5.c(hVar, qVar3, 0L, 0L, null, 0L, jVar3, 0L, i12, false, i14, 0, mapC, function2, b1VarP2, i0Var, (i26 & 14) | ((i13 << 3) & 112) | (1879048192 & (i13 << 12)), (i26 & 7168) | ((i13 >> 15) & 112) | 1769472, 22012);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                textStyle3 = textStyle2;
                z3 = true;
                textColor3 = textColor2;
                i0Var.j0(1037815002);
                int i27 = i13 >> 3;
                q5.c(hVar, qVar3, 0L, 0L, null, 0L, jVar3, 0L, i12, false, i14, 0, mapC, function2, null, i0Var, (i27 & 14) | ((i13 << 3) & 112) | ((i13 << 12) & 1879048192), ((i13 >> 15) & 112) | (i27 & 7168) | 1769472, 153084);
                i0Var = i0Var;
                i0Var.s(false);
            }
            qVar4 = qVar3;
            jVar2 = jVar3;
            i15 = i12;
            i16 = i14;
            map2 = mapC;
            function3 = function2;
            textStyle4 = textStyle3;
            textColor4 = textColor3;
            z4 = z3;
            z5 = z4;
        } else {
            if (i17 != 0) {
                qVar3 = androidx.compose.ui.n.b;
            } else {
                qVar3 = qVar2;
            }
            b1VarB = null;
            if (i19 != 0) {
                textStyle2 = null;
            } else {
                textStyle2 = textStyle;
            }
            if (i20 != 0) {
                textColor2 = null;
            } else {
                textColor2 = textColor;
            }
            if (i21 != 0) {
                i14 = Integer.MAX_VALUE;
            } else {
                i14 = i9;
            }
            if (i22 != 0) {
                jVar3 = null;
            } else {
                jVar3 = jVar2;
            }
            if (i23 != 0) {
                i12 = 1;
            }
            i0Var.j0(1849434622);
            objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.dls.compose.addbutton.u(8);
                i0Var.t0(objU);
            }
            function2 = (Function1) objU;
            i0Var.s(false);
            mapC = p0.c();
            i0Var.j0(864745019);
            if (textStyle2 == null) {
                b1VarG = null;
            } else {
                b1VarG = androidx.compose.ui.text.android.k.g(textStyle2, i0Var);
            }
            i0Var.s(false);
            i0Var.j0(864745734);
            if (b1VarG != null) {
                if (textColor2 != null) {
                }
                if (a0Var != null) {
                    j2 = a0Var.f7017a;
                } else {
                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                }
                b1VarB = b1.b(b1VarG, j2, 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
            }
            i0Var.s(false);
            if (b1VarB != null) {
                i0Var.j0(1037495640);
                b1 b1VarP3 = P(b1VarB, true, false, i0Var, 432);
                int i28 = i13 >> 3;
                textColor3 = textColor2;
                z3 = true;
                textStyle3 = textStyle2;
                q5.c(hVar, qVar3, 0L, 0L, null, 0L, jVar3, 0L, i12, false, i14, 0, mapC, function2, b1VarP3, i0Var, (i28 & 14) | ((i13 << 3) & 112) | (1879048192 & (i13 << 12)), (i28 & 7168) | ((i13 >> 15) & 112) | 1769472, 22012);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                textStyle3 = textStyle2;
                z3 = true;
                textColor3 = textColor2;
                i0Var.j0(1037815002);
                int i29 = i13 >> 3;
                q5.c(hVar, qVar3, 0L, 0L, null, 0L, jVar3, 0L, i12, false, i14, 0, mapC, function2, null, i0Var, (i29 & 14) | ((i13 << 3) & 112) | ((i13 << 12) & 1879048192), ((i13 >> 15) & 112) | (i29 & 7168) | 1769472, 153084);
                i0Var = i0Var;
                i0Var.s(false);
            }
            qVar4 = qVar3;
            jVar2 = jVar3;
            i15 = i12;
            i16 = i14;
            map2 = mapC;
            function3 = function2;
            textStyle4 = textStyle3;
            textColor4 = textColor3;
            z4 = z3;
            z5 = z4;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar4, hVar, textStyle4, textColor4, i16, jVar2, i15, z4, function3, map2, z5, i4, i5, 0);
        }
    }

    public static androidx.core.text.c c0(AppCompatTextView appCompatTextView) {
        TextDirectionHeuristic textDirectionHeuristic;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return new androidx.core.text.c(androidx.compose.ui.graphics.layer.m.g(appCompatTextView));
        }
        androidx.activity.result.i iVar = new androidx.activity.result.i(new TextPaint(appCompatTextView.getPaint()));
        iVar.w(com.payu.otpparser.d.H(appCompatTextView));
        iVar.z(com.payu.otpparser.d.J(appCompatTextView));
        if (appCompatTextView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i2 < 28 || (appCompatTextView.getInputType() & 15) != 3) {
            boolean z = appCompatTextView.getLayoutDirection() == 1;
            switch (appCompatTextView.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    textDirectionHeuristic = !z ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(androidx.compose.ui.graphics.layer.m.f(in.swiggy.android.orderdetails.utils.b.z(appCompatTextView.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        iVar.A(textDirectionHeuristic);
        return iVar.e();
    }

    public static void c1(Parcel parcel, int i2, List list, boolean z) {
        if (list == null) {
            if (z) {
                d1(parcel, i2, 0);
                return;
            }
            return;
        }
        int iE1 = e1(i2, parcel);
        int size = list.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            Parcelable parcelable = (Parcelable) list.get(i3);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        f1(iE1, parcel);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0120  */
    /* JADX WARN: Code duplicated, block: B:105:0x012a  */
    /* JADX WARN: Code duplicated, block: B:106:0x012d  */
    /* JADX WARN: Code duplicated, block: B:110:0x013b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0156  */
    /* JADX WARN: Code duplicated, block: B:116:0x015a  */
    /* JADX WARN: Code duplicated, block: B:118:0x015d  */
    /* JADX WARN: Code duplicated, block: B:119:0x015f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0163  */
    /* JADX WARN: Code duplicated, block: B:122:0x0167  */
    /* JADX WARN: Code duplicated, block: B:124:0x016a  */
    /* JADX WARN: Code duplicated, block: B:125:0x016c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0171  */
    /* JADX WARN: Code duplicated, block: B:129:0x0174  */
    /* JADX WARN: Code duplicated, block: B:131:0x0177  */
    /* JADX WARN: Code duplicated, block: B:132:0x017a  */
    /* JADX WARN: Code duplicated, block: B:135:0x017f  */
    /* JADX WARN: Code duplicated, block: B:137:0x018d  */
    /* JADX WARN: Code duplicated, block: B:139:0x019e  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:154:0x01de  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:167:0x021e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:170:0x0225  */
    /* JADX WARN: Code duplicated, block: B:174:0x024f  */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x0108  */
    /* JADX WARN: Code duplicated, block: B:95:0x010b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0115  */
    public static final void d(androidx.compose.ui.q qVar, androidx.compose.ui.text.h hVar, TextStyleV2 textStyleV2, TextColor textColor, int i2, androidx.compose.ui.text.style.j jVar, int i3, boolean z, Function1 function1, Map map, boolean z2, androidx.compose.runtime.m mVar, int i4, int i5) {
        androidx.compose.ui.q qVar2;
        int i6;
        int i7;
        int i8;
        androidx.compose.ui.text.style.j jVar2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        androidx.compose.ui.q qVar3;
        TextColor textColor2;
        int i20;
        androidx.compose.ui.text.style.j jVar3;
        int i21;
        boolean z3;
        Function1 function2;
        Map mapC;
        boolean z4;
        boolean z5;
        b1 b1VarF;
        androidx.compose.ui.graphics.a0 a0Var;
        long j2;
        b1 b1VarB;
        boolean z6;
        androidx.compose.ui.text.style.j jVar4;
        int i22;
        TextColor textColor3;
        boolean z7;
        int i23;
        Function1 function3;
        boolean z8;
        Object objU;
        y1 y1VarW;
        hVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1389291056);
        int i24 = i5 & 1;
        if (i24 != 0) {
            i6 = i4 | 6;
            qVar2 = qVar;
        } else if ((i4 & 6) == 0) {
            qVar2 = qVar;
            i6 = (i0Var.g(qVar2) ? 4 : 2) | i4;
        } else {
            qVar2 = qVar;
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var.g(hVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var.e(textStyleV2 == null ? -1 : textStyleV2.ordinal()) ? 256 : 128;
        }
        int i25 = i5 & 8;
        if (i25 != 0) {
            i6 |= 3072;
        } else if ((i4 & 3072) == 0) {
            i6 |= i0Var.e(textColor != null ? textColor.ordinal() : -1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i26 = i5 & 16;
        if (i26 == 0) {
            if ((i4 & 24576) == 0) {
                i7 = i2;
                i6 |= i0Var.e(i7) ? 16384 : 8192;
            }
            i8 = i5 & 32;
            if (i8 != 0) {
                if ((196608 & i4) == 0) {
                    jVar2 = jVar;
                    if (i0Var.g(jVar2)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i6 |= i9;
                }
                i10 = i5 & 64;
                if (i10 != 0) {
                    if ((1572864 & i4) == 0) {
                        i11 = i3;
                        if (i0Var.e(i11)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 128;
                    if (i13 != 0) {
                        i6 |= 12582912;
                        i14 = i24;
                    } else {
                        i14 = i24;
                        if ((i4 & 12582912) == 0) {
                            if (i0Var.h(z)) {
                                i15 = 8388608;
                            } else {
                                i15 = 4194304;
                            }
                            i6 |= i15;
                        }
                    }
                    i16 = i5 & 256;
                    if (i16 != 0) {
                        if ((i4 & 100663296) == 0) {
                            if (i0Var.i(function1)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i6 |= i17;
                        }
                        i18 = i5 & 512;
                        if (i18 != 0) {
                            if ((i4 & 805306368) == 0) {
                                if (i0Var.i(map)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = 268435456;
                                }
                                i6 |= i19;
                            }
                            if ((i6 & 306783379) == 306783378 || !i0Var.I()) {
                                if (i14 != 0) {
                                    qVar3 = androidx.compose.ui.n.b;
                                } else {
                                    qVar3 = qVar2;
                                }
                                if (i25 != 0) {
                                    textColor2 = null;
                                } else {
                                    textColor2 = textColor;
                                }
                                if (i26 != 0) {
                                    i20 = Integer.MAX_VALUE;
                                } else {
                                    i20 = i7;
                                }
                                if (i8 != 0) {
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar2;
                                }
                                if (i10 != 0) {
                                    i21 = 1;
                                } else {
                                    i21 = i11;
                                }
                                if (i13 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z;
                                }
                                if (i16 != 0) {
                                    i0Var.j0(1849434622);
                                    objU = i0Var.U();
                                    if (objU == androidx.compose.runtime.l.f6605a) {
                                        objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                        i0Var.t0(objU);
                                    }
                                    i0Var.s(false);
                                    function2 = (Function1) objU;
                                } else {
                                    function2 = function1;
                                }
                                if (i18 != 0) {
                                    mapC = p0.c();
                                } else {
                                    mapC = map;
                                }
                                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = !z4;
                                i0Var.j0(-626102752);
                                if (textStyleV2 == null) {
                                    b1VarF = null;
                                } else {
                                    b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                                }
                                i0Var.s(false);
                                i0Var.j0(-626102028);
                                if (b1VarF == null) {
                                    b1VarB = null;
                                } else {
                                    if (textColor2 == null) {
                                        a0Var = null;
                                    } else {
                                        a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                                    }
                                    if (a0Var != null) {
                                        j2 = a0Var.f7017a;
                                    } else {
                                        j2 = androidx.compose.ui.graphics.a0.f7015k;
                                    }
                                    b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                                }
                                i0Var.s(false);
                                if (z3 || !z4) {
                                    z6 = false;
                                } else {
                                    z6 = true;
                                }
                                TextColor textColor4 = textColor2;
                                androidx.compose.ui.q qVar4 = qVar3;
                                e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar4, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                                qVar2 = qVar4;
                                jVar4 = jVar3;
                                i22 = i21;
                                textColor3 = textColor4;
                                z7 = z3;
                                i23 = i20;
                                function3 = function2;
                                z8 = true;
                            } else {
                                i0Var.c0();
                                textColor3 = textColor;
                                z7 = z;
                                mapC = map;
                                i23 = i7;
                                jVar4 = jVar2;
                                i22 = i11;
                                function3 = function1;
                                z8 = z2;
                            }
                            y1VarW = i0Var.w();
                            if (y1VarW != null) {
                                y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                            }
                        }
                        i6 |= 805306368;
                        if ((i6 & 306783379) == 306783378) {
                            if (i14 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar2;
                            }
                            if (i25 != 0) {
                                textColor2 = null;
                            } else {
                                textColor2 = textColor;
                            }
                            if (i26 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i7;
                            }
                            if (i8 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar2;
                            }
                            if (i10 != 0) {
                                i21 = 1;
                            } else {
                                i21 = i11;
                            }
                            if (i13 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i16 != 0) {
                                i0Var.j0(1849434622);
                                objU = i0Var.U();
                                if (objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                    i0Var.t0(objU);
                                }
                                i0Var.s(false);
                                function2 = (Function1) objU;
                            } else {
                                function2 = function1;
                            }
                            if (i18 != 0) {
                                mapC = p0.c();
                            } else {
                                mapC = map;
                            }
                            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = !z4;
                            i0Var.j0(-626102752);
                            if (textStyleV2 == null) {
                                b1VarF = null;
                            } else {
                                b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            }
                            i0Var.s(false);
                            i0Var.j0(-626102028);
                            if (b1VarF == null) {
                                b1VarB = null;
                            } else {
                                if (textColor2 == null) {
                                    a0Var = null;
                                } else {
                                    a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                                }
                                if (a0Var != null) {
                                    j2 = a0Var.f7017a;
                                } else {
                                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                                }
                                b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                            }
                            i0Var.s(false);
                            if (z3) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            TextColor textColor5 = textColor2;
                            androidx.compose.ui.q qVar5 = qVar3;
                            e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar5, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                            qVar2 = qVar5;
                            jVar4 = jVar3;
                            i22 = i21;
                            textColor3 = textColor5;
                            z7 = z3;
                            i23 = i20;
                            function3 = function2;
                            z8 = true;
                        } else {
                            if (i14 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar2;
                            }
                            if (i25 != 0) {
                                textColor2 = null;
                            } else {
                                textColor2 = textColor;
                            }
                            if (i26 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i7;
                            }
                            if (i8 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar2;
                            }
                            if (i10 != 0) {
                                i21 = 1;
                            } else {
                                i21 = i11;
                            }
                            if (i13 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i16 != 0) {
                                i0Var.j0(1849434622);
                                objU = i0Var.U();
                                if (objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                    i0Var.t0(objU);
                                }
                                i0Var.s(false);
                                function2 = (Function1) objU;
                            } else {
                                function2 = function1;
                            }
                            if (i18 != 0) {
                                mapC = p0.c();
                            } else {
                                mapC = map;
                            }
                            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = !z4;
                            i0Var.j0(-626102752);
                            if (textStyleV2 == null) {
                                b1VarF = null;
                            } else {
                                b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            }
                            i0Var.s(false);
                            i0Var.j0(-626102028);
                            if (b1VarF == null) {
                                b1VarB = null;
                            } else {
                                if (textColor2 == null) {
                                    a0Var = null;
                                } else {
                                    a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                                }
                                if (a0Var != null) {
                                    j2 = a0Var.f7017a;
                                } else {
                                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                                }
                                b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                            }
                            i0Var.s(false);
                            if (z3) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            TextColor textColor6 = textColor2;
                            androidx.compose.ui.q qVar6 = qVar3;
                            e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar6, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                            qVar2 = qVar6;
                            jVar4 = jVar3;
                            i22 = i21;
                            textColor3 = textColor6;
                            z7 = z3;
                            i23 = i20;
                            function3 = function2;
                            z8 = true;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                        }
                    }
                    i6 |= 100663296;
                    i18 = i5 & 512;
                    if (i18 != 0) {
                        if ((i4 & 805306368) == 0) {
                            if (i0Var.i(map)) {
                                i19 = 536870912;
                            } else {
                                i19 = 268435456;
                            }
                            i6 |= i19;
                        }
                        if ((i6 & 306783379) == 306783378) {
                            if (i14 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar2;
                            }
                            if (i25 != 0) {
                                textColor2 = null;
                            } else {
                                textColor2 = textColor;
                            }
                            if (i26 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i7;
                            }
                            if (i8 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar2;
                            }
                            if (i10 != 0) {
                                i21 = 1;
                            } else {
                                i21 = i11;
                            }
                            if (i13 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i16 != 0) {
                                i0Var.j0(1849434622);
                                objU = i0Var.U();
                                if (objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                    i0Var.t0(objU);
                                }
                                i0Var.s(false);
                                function2 = (Function1) objU;
                            } else {
                                function2 = function1;
                            }
                            if (i18 != 0) {
                                mapC = p0.c();
                            } else {
                                mapC = map;
                            }
                            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = !z4;
                            i0Var.j0(-626102752);
                            if (textStyleV2 == null) {
                                b1VarF = null;
                            } else {
                                b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            }
                            i0Var.s(false);
                            i0Var.j0(-626102028);
                            if (b1VarF == null) {
                                b1VarB = null;
                            } else {
                                if (textColor2 == null) {
                                    a0Var = null;
                                } else {
                                    a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                                }
                                if (a0Var != null) {
                                    j2 = a0Var.f7017a;
                                } else {
                                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                                }
                                b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                            }
                            i0Var.s(false);
                            if (z3) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            TextColor textColor7 = textColor2;
                            androidx.compose.ui.q qVar7 = qVar3;
                            e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar7, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                            qVar2 = qVar7;
                            jVar4 = jVar3;
                            i22 = i21;
                            textColor3 = textColor7;
                            z7 = z3;
                            i23 = i20;
                            function3 = function2;
                            z8 = true;
                        } else {
                            if (i14 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar2;
                            }
                            if (i25 != 0) {
                                textColor2 = null;
                            } else {
                                textColor2 = textColor;
                            }
                            if (i26 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i7;
                            }
                            if (i8 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar2;
                            }
                            if (i10 != 0) {
                                i21 = 1;
                            } else {
                                i21 = i11;
                            }
                            if (i13 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i16 != 0) {
                                i0Var.j0(1849434622);
                                objU = i0Var.U();
                                if (objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                    i0Var.t0(objU);
                                }
                                i0Var.s(false);
                                function2 = (Function1) objU;
                            } else {
                                function2 = function1;
                            }
                            if (i18 != 0) {
                                mapC = p0.c();
                            } else {
                                mapC = map;
                            }
                            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = !z4;
                            i0Var.j0(-626102752);
                            if (textStyleV2 == null) {
                                b1VarF = null;
                            } else {
                                b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            }
                            i0Var.s(false);
                            i0Var.j0(-626102028);
                            if (b1VarF == null) {
                                b1VarB = null;
                            } else {
                                if (textColor2 == null) {
                                    a0Var = null;
                                } else {
                                    a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                                }
                                if (a0Var != null) {
                                    j2 = a0Var.f7017a;
                                } else {
                                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                                }
                                b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                            }
                            i0Var.s(false);
                            if (z3) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            TextColor textColor8 = textColor2;
                            androidx.compose.ui.q qVar8 = qVar3;
                            e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar8, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                            qVar2 = qVar8;
                            jVar4 = jVar3;
                            i22 = i21;
                            textColor3 = textColor8;
                            z7 = z3;
                            i23 = i20;
                            function3 = function2;
                            z8 = true;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                        }
                    }
                    i6 |= 805306368;
                    if ((i6 & 306783379) == 306783378) {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor9 = textColor2;
                        androidx.compose.ui.q qVar9 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar9, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar9;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor9;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    } else {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor10 = textColor2;
                        androidx.compose.ui.q qVar10 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar10, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar10;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor10;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                    }
                }
                i6 |= 1572864;
                i11 = i3;
                i13 = i5 & 128;
                if (i13 != 0) {
                    i6 |= 12582912;
                    i14 = i24;
                } else {
                    i14 = i24;
                    if ((i4 & 12582912) == 0) {
                        if (i0Var.h(z)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i6 |= i15;
                    }
                }
                i16 = i5 & 256;
                if (i16 != 0) {
                    if ((i4 & 100663296) == 0) {
                        if (i0Var.i(function1)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 512;
                    if (i18 != 0) {
                        if ((i4 & 805306368) == 0) {
                            if (i0Var.i(map)) {
                                i19 = 536870912;
                            } else {
                                i19 = 268435456;
                            }
                            i6 |= i19;
                        }
                        if ((i6 & 306783379) == 306783378) {
                            if (i14 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar2;
                            }
                            if (i25 != 0) {
                                textColor2 = null;
                            } else {
                                textColor2 = textColor;
                            }
                            if (i26 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i7;
                            }
                            if (i8 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar2;
                            }
                            if (i10 != 0) {
                                i21 = 1;
                            } else {
                                i21 = i11;
                            }
                            if (i13 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i16 != 0) {
                                i0Var.j0(1849434622);
                                objU = i0Var.U();
                                if (objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                    i0Var.t0(objU);
                                }
                                i0Var.s(false);
                                function2 = (Function1) objU;
                            } else {
                                function2 = function1;
                            }
                            if (i18 != 0) {
                                mapC = p0.c();
                            } else {
                                mapC = map;
                            }
                            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = !z4;
                            i0Var.j0(-626102752);
                            if (textStyleV2 == null) {
                                b1VarF = null;
                            } else {
                                b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            }
                            i0Var.s(false);
                            i0Var.j0(-626102028);
                            if (b1VarF == null) {
                                b1VarB = null;
                            } else {
                                if (textColor2 == null) {
                                    a0Var = null;
                                } else {
                                    a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                                }
                                if (a0Var != null) {
                                    j2 = a0Var.f7017a;
                                } else {
                                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                                }
                                b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                            }
                            i0Var.s(false);
                            if (z3) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            TextColor textColor11 = textColor2;
                            androidx.compose.ui.q qVar11 = qVar3;
                            e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar11, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                            qVar2 = qVar11;
                            jVar4 = jVar3;
                            i22 = i21;
                            textColor3 = textColor11;
                            z7 = z3;
                            i23 = i20;
                            function3 = function2;
                            z8 = true;
                        } else {
                            if (i14 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar2;
                            }
                            if (i25 != 0) {
                                textColor2 = null;
                            } else {
                                textColor2 = textColor;
                            }
                            if (i26 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i7;
                            }
                            if (i8 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar2;
                            }
                            if (i10 != 0) {
                                i21 = 1;
                            } else {
                                i21 = i11;
                            }
                            if (i13 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i16 != 0) {
                                i0Var.j0(1849434622);
                                objU = i0Var.U();
                                if (objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                    i0Var.t0(objU);
                                }
                                i0Var.s(false);
                                function2 = (Function1) objU;
                            } else {
                                function2 = function1;
                            }
                            if (i18 != 0) {
                                mapC = p0.c();
                            } else {
                                mapC = map;
                            }
                            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = !z4;
                            i0Var.j0(-626102752);
                            if (textStyleV2 == null) {
                                b1VarF = null;
                            } else {
                                b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            }
                            i0Var.s(false);
                            i0Var.j0(-626102028);
                            if (b1VarF == null) {
                                b1VarB = null;
                            } else {
                                if (textColor2 == null) {
                                    a0Var = null;
                                } else {
                                    a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                                }
                                if (a0Var != null) {
                                    j2 = a0Var.f7017a;
                                } else {
                                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                                }
                                b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                            }
                            i0Var.s(false);
                            if (z3) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            TextColor textColor12 = textColor2;
                            androidx.compose.ui.q qVar12 = qVar3;
                            e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar12, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                            qVar2 = qVar12;
                            jVar4 = jVar3;
                            i22 = i21;
                            textColor3 = textColor12;
                            z7 = z3;
                            i23 = i20;
                            function3 = function2;
                            z8 = true;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                        }
                    }
                    i6 |= 805306368;
                    if ((i6 & 306783379) == 306783378) {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor13 = textColor2;
                        androidx.compose.ui.q qVar13 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar13, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar13;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor13;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    } else {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor14 = textColor2;
                        androidx.compose.ui.q qVar14 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar14, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar14;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor14;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                    }
                }
                i6 |= 100663296;
                i18 = i5 & 512;
                if (i18 != 0) {
                    if ((i4 & 805306368) == 0) {
                        if (i0Var.i(map)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i6 |= i19;
                    }
                    if ((i6 & 306783379) == 306783378) {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor15 = textColor2;
                        androidx.compose.ui.q qVar15 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar15, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar15;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor15;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    } else {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor16 = textColor2;
                        androidx.compose.ui.q qVar16 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar16, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar16;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor16;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                    }
                }
                i6 |= 805306368;
                if ((i6 & 306783379) == 306783378) {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor17 = textColor2;
                    androidx.compose.ui.q qVar17 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar17, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar17;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor17;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                } else {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor18 = textColor2;
                    androidx.compose.ui.q qVar18 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar18, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar18;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor18;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                }
            }
            i6 |= 196608;
            jVar2 = jVar;
            i10 = i5 & 64;
            if (i10 != 0) {
                if ((1572864 & i4) == 0) {
                    i11 = i3;
                    if (i0Var.e(i11)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 128;
                if (i13 != 0) {
                    i6 |= 12582912;
                    i14 = i24;
                } else {
                    i14 = i24;
                    if ((i4 & 12582912) == 0) {
                        if (i0Var.h(z)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i6 |= i15;
                    }
                }
                i16 = i5 & 256;
                if (i16 != 0) {
                    if ((i4 & 100663296) == 0) {
                        if (i0Var.i(function1)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 512;
                    if (i18 != 0) {
                        if ((i4 & 805306368) == 0) {
                            if (i0Var.i(map)) {
                                i19 = 536870912;
                            } else {
                                i19 = 268435456;
                            }
                            i6 |= i19;
                        }
                        if ((i6 & 306783379) == 306783378) {
                            if (i14 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar2;
                            }
                            if (i25 != 0) {
                                textColor2 = null;
                            } else {
                                textColor2 = textColor;
                            }
                            if (i26 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i7;
                            }
                            if (i8 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar2;
                            }
                            if (i10 != 0) {
                                i21 = 1;
                            } else {
                                i21 = i11;
                            }
                            if (i13 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i16 != 0) {
                                i0Var.j0(1849434622);
                                objU = i0Var.U();
                                if (objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                    i0Var.t0(objU);
                                }
                                i0Var.s(false);
                                function2 = (Function1) objU;
                            } else {
                                function2 = function1;
                            }
                            if (i18 != 0) {
                                mapC = p0.c();
                            } else {
                                mapC = map;
                            }
                            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = !z4;
                            i0Var.j0(-626102752);
                            if (textStyleV2 == null) {
                                b1VarF = null;
                            } else {
                                b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            }
                            i0Var.s(false);
                            i0Var.j0(-626102028);
                            if (b1VarF == null) {
                                b1VarB = null;
                            } else {
                                if (textColor2 == null) {
                                    a0Var = null;
                                } else {
                                    a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                                }
                                if (a0Var != null) {
                                    j2 = a0Var.f7017a;
                                } else {
                                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                                }
                                b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                            }
                            i0Var.s(false);
                            if (z3) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            TextColor textColor19 = textColor2;
                            androidx.compose.ui.q qVar19 = qVar3;
                            e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar19, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                            qVar2 = qVar19;
                            jVar4 = jVar3;
                            i22 = i21;
                            textColor3 = textColor19;
                            z7 = z3;
                            i23 = i20;
                            function3 = function2;
                            z8 = true;
                        } else {
                            if (i14 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar2;
                            }
                            if (i25 != 0) {
                                textColor2 = null;
                            } else {
                                textColor2 = textColor;
                            }
                            if (i26 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i7;
                            }
                            if (i8 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar2;
                            }
                            if (i10 != 0) {
                                i21 = 1;
                            } else {
                                i21 = i11;
                            }
                            if (i13 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i16 != 0) {
                                i0Var.j0(1849434622);
                                objU = i0Var.U();
                                if (objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                    i0Var.t0(objU);
                                }
                                i0Var.s(false);
                                function2 = (Function1) objU;
                            } else {
                                function2 = function1;
                            }
                            if (i18 != 0) {
                                mapC = p0.c();
                            } else {
                                mapC = map;
                            }
                            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = !z4;
                            i0Var.j0(-626102752);
                            if (textStyleV2 == null) {
                                b1VarF = null;
                            } else {
                                b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            }
                            i0Var.s(false);
                            i0Var.j0(-626102028);
                            if (b1VarF == null) {
                                b1VarB = null;
                            } else {
                                if (textColor2 == null) {
                                    a0Var = null;
                                } else {
                                    a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                                }
                                if (a0Var != null) {
                                    j2 = a0Var.f7017a;
                                } else {
                                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                                }
                                b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                            }
                            i0Var.s(false);
                            if (z3) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            TextColor textColor110 = textColor2;
                            androidx.compose.ui.q qVar110 = qVar3;
                            e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar110, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                            qVar2 = qVar110;
                            jVar4 = jVar3;
                            i22 = i21;
                            textColor3 = textColor110;
                            z7 = z3;
                            i23 = i20;
                            function3 = function2;
                            z8 = true;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                        }
                    }
                    i6 |= 805306368;
                    if ((i6 & 306783379) == 306783378) {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor111 = textColor2;
                        androidx.compose.ui.q qVar111 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar111, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar111;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor111;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    } else {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor112 = textColor2;
                        androidx.compose.ui.q qVar112 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar112, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar112;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor112;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                    }
                }
                i6 |= 100663296;
                i18 = i5 & 512;
                if (i18 != 0) {
                    if ((i4 & 805306368) == 0) {
                        if (i0Var.i(map)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i6 |= i19;
                    }
                    if ((i6 & 306783379) == 306783378) {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor113 = textColor2;
                        androidx.compose.ui.q qVar113 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar113, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar113;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor113;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    } else {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor114 = textColor2;
                        androidx.compose.ui.q qVar114 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar114, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar114;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor114;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                    }
                }
                i6 |= 805306368;
                if ((i6 & 306783379) == 306783378) {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor115 = textColor2;
                    androidx.compose.ui.q qVar115 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar115, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar115;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor115;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                } else {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor116 = textColor2;
                    androidx.compose.ui.q qVar116 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar116, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar116;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor116;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                }
            }
            i6 |= 1572864;
            i11 = i3;
            i13 = i5 & 128;
            if (i13 != 0) {
                i6 |= 12582912;
                i14 = i24;
            } else {
                i14 = i24;
                if ((i4 & 12582912) == 0) {
                    if (i0Var.h(z)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i6 |= i15;
                }
            }
            i16 = i5 & 256;
            if (i16 != 0) {
                if ((i4 & 100663296) == 0) {
                    if (i0Var.i(function1)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 512;
                if (i18 != 0) {
                    if ((i4 & 805306368) == 0) {
                        if (i0Var.i(map)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i6 |= i19;
                    }
                    if ((i6 & 306783379) == 306783378) {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor117 = textColor2;
                        androidx.compose.ui.q qVar117 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar117, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar117;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor117;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    } else {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor118 = textColor2;
                        androidx.compose.ui.q qVar118 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar118, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar118;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor118;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                    }
                }
                i6 |= 805306368;
                if ((i6 & 306783379) == 306783378) {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor119 = textColor2;
                    androidx.compose.ui.q qVar119 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar119, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar119;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor119;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                } else {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor1110 = textColor2;
                    androidx.compose.ui.q qVar1110 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1110, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar1110;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor1110;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                }
            }
            i6 |= 100663296;
            i18 = i5 & 512;
            if (i18 != 0) {
                if ((i4 & 805306368) == 0) {
                    if (i0Var.i(map)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i6 |= i19;
                }
                if ((i6 & 306783379) == 306783378) {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor1111 = textColor2;
                    androidx.compose.ui.q qVar1111 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1111, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar1111;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor1111;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                } else {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor1112 = textColor2;
                    androidx.compose.ui.q qVar1112 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1112, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar1112;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor1112;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                }
            }
            i6 |= 805306368;
            if ((i6 & 306783379) == 306783378) {
                if (i14 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i25 != 0) {
                    textColor2 = null;
                } else {
                    textColor2 = textColor;
                }
                if (i26 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i7;
                }
                if (i8 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i10 != 0) {
                    i21 = 1;
                } else {
                    i21 = i11;
                }
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i16 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function2 = (Function1) objU;
                } else {
                    function2 = function1;
                }
                if (i18 != 0) {
                    mapC = p0.c();
                } else {
                    mapC = map;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = !z4;
                i0Var.j0(-626102752);
                if (textStyleV2 == null) {
                    b1VarF = null;
                } else {
                    b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                }
                i0Var.s(false);
                i0Var.j0(-626102028);
                if (b1VarF == null) {
                    b1VarB = null;
                } else {
                    if (textColor2 == null) {
                        a0Var = null;
                    } else {
                        a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                    }
                    if (a0Var != null) {
                        j2 = a0Var.f7017a;
                    } else {
                        j2 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                }
                i0Var.s(false);
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                TextColor textColor1113 = textColor2;
                androidx.compose.ui.q qVar1113 = qVar3;
                e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1113, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                qVar2 = qVar1113;
                jVar4 = jVar3;
                i22 = i21;
                textColor3 = textColor1113;
                z7 = z3;
                i23 = i20;
                function3 = function2;
                z8 = true;
            } else {
                if (i14 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i25 != 0) {
                    textColor2 = null;
                } else {
                    textColor2 = textColor;
                }
                if (i26 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i7;
                }
                if (i8 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i10 != 0) {
                    i21 = 1;
                } else {
                    i21 = i11;
                }
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i16 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function2 = (Function1) objU;
                } else {
                    function2 = function1;
                }
                if (i18 != 0) {
                    mapC = p0.c();
                } else {
                    mapC = map;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = !z4;
                i0Var.j0(-626102752);
                if (textStyleV2 == null) {
                    b1VarF = null;
                } else {
                    b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                }
                i0Var.s(false);
                i0Var.j0(-626102028);
                if (b1VarF == null) {
                    b1VarB = null;
                } else {
                    if (textColor2 == null) {
                        a0Var = null;
                    } else {
                        a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                    }
                    if (a0Var != null) {
                        j2 = a0Var.f7017a;
                    } else {
                        j2 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                }
                i0Var.s(false);
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                TextColor textColor1114 = textColor2;
                androidx.compose.ui.q qVar1114 = qVar3;
                e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1114, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                qVar2 = qVar1114;
                jVar4 = jVar3;
                i22 = i21;
                textColor3 = textColor1114;
                z7 = z3;
                i23 = i20;
                function3 = function2;
                z8 = true;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
            }
        }
        i6 |= 24576;
        i7 = i2;
        i8 = i5 & 32;
        if (i8 != 0) {
            if ((196608 & i4) == 0) {
                jVar2 = jVar;
                if (i0Var.g(jVar2)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i6 |= i9;
            }
            i10 = i5 & 64;
            if (i10 != 0) {
                if ((1572864 & i4) == 0) {
                    i11 = i3;
                    if (i0Var.e(i11)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 128;
                if (i13 != 0) {
                    i6 |= 12582912;
                    i14 = i24;
                } else {
                    i14 = i24;
                    if ((i4 & 12582912) == 0) {
                        if (i0Var.h(z)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i6 |= i15;
                    }
                }
                i16 = i5 & 256;
                if (i16 != 0) {
                    if ((i4 & 100663296) == 0) {
                        if (i0Var.i(function1)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 512;
                    if (i18 != 0) {
                        if ((i4 & 805306368) == 0) {
                            if (i0Var.i(map)) {
                                i19 = 536870912;
                            } else {
                                i19 = 268435456;
                            }
                            i6 |= i19;
                        }
                        if ((i6 & 306783379) == 306783378) {
                            if (i14 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar2;
                            }
                            if (i25 != 0) {
                                textColor2 = null;
                            } else {
                                textColor2 = textColor;
                            }
                            if (i26 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i7;
                            }
                            if (i8 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar2;
                            }
                            if (i10 != 0) {
                                i21 = 1;
                            } else {
                                i21 = i11;
                            }
                            if (i13 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i16 != 0) {
                                i0Var.j0(1849434622);
                                objU = i0Var.U();
                                if (objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                    i0Var.t0(objU);
                                }
                                i0Var.s(false);
                                function2 = (Function1) objU;
                            } else {
                                function2 = function1;
                            }
                            if (i18 != 0) {
                                mapC = p0.c();
                            } else {
                                mapC = map;
                            }
                            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = !z4;
                            i0Var.j0(-626102752);
                            if (textStyleV2 == null) {
                                b1VarF = null;
                            } else {
                                b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            }
                            i0Var.s(false);
                            i0Var.j0(-626102028);
                            if (b1VarF == null) {
                                b1VarB = null;
                            } else {
                                if (textColor2 == null) {
                                    a0Var = null;
                                } else {
                                    a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                                }
                                if (a0Var != null) {
                                    j2 = a0Var.f7017a;
                                } else {
                                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                                }
                                b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                            }
                            i0Var.s(false);
                            if (z3) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            TextColor textColor1115 = textColor2;
                            androidx.compose.ui.q qVar1115 = qVar3;
                            e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1115, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                            qVar2 = qVar1115;
                            jVar4 = jVar3;
                            i22 = i21;
                            textColor3 = textColor1115;
                            z7 = z3;
                            i23 = i20;
                            function3 = function2;
                            z8 = true;
                        } else {
                            if (i14 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar2;
                            }
                            if (i25 != 0) {
                                textColor2 = null;
                            } else {
                                textColor2 = textColor;
                            }
                            if (i26 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i7;
                            }
                            if (i8 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar2;
                            }
                            if (i10 != 0) {
                                i21 = 1;
                            } else {
                                i21 = i11;
                            }
                            if (i13 != 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (i16 != 0) {
                                i0Var.j0(1849434622);
                                objU = i0Var.U();
                                if (objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                    i0Var.t0(objU);
                                }
                                i0Var.s(false);
                                function2 = (Function1) objU;
                            } else {
                                function2 = function1;
                            }
                            if (i18 != 0) {
                                mapC = p0.c();
                            } else {
                                mapC = map;
                            }
                            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = !z4;
                            i0Var.j0(-626102752);
                            if (textStyleV2 == null) {
                                b1VarF = null;
                            } else {
                                b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            }
                            i0Var.s(false);
                            i0Var.j0(-626102028);
                            if (b1VarF == null) {
                                b1VarB = null;
                            } else {
                                if (textColor2 == null) {
                                    a0Var = null;
                                } else {
                                    a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                                }
                                if (a0Var != null) {
                                    j2 = a0Var.f7017a;
                                } else {
                                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                                }
                                b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                            }
                            i0Var.s(false);
                            if (z3) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            TextColor textColor1116 = textColor2;
                            androidx.compose.ui.q qVar1116 = qVar3;
                            e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1116, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                            qVar2 = qVar1116;
                            jVar4 = jVar3;
                            i22 = i21;
                            textColor3 = textColor1116;
                            z7 = z3;
                            i23 = i20;
                            function3 = function2;
                            z8 = true;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                        }
                    }
                    i6 |= 805306368;
                    if ((i6 & 306783379) == 306783378) {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor1117 = textColor2;
                        androidx.compose.ui.q qVar1117 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1117, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar1117;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor1117;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    } else {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor1118 = textColor2;
                        androidx.compose.ui.q qVar1118 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1118, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar1118;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor1118;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                    }
                }
                i6 |= 100663296;
                i18 = i5 & 512;
                if (i18 != 0) {
                    if ((i4 & 805306368) == 0) {
                        if (i0Var.i(map)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i6 |= i19;
                    }
                    if ((i6 & 306783379) == 306783378) {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor1119 = textColor2;
                        androidx.compose.ui.q qVar1119 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1119, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar1119;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor1119;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    } else {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor11110 = textColor2;
                        androidx.compose.ui.q qVar11110 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar11110, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar11110;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor11110;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                    }
                }
                i6 |= 805306368;
                if ((i6 & 306783379) == 306783378) {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor11111 = textColor2;
                    androidx.compose.ui.q qVar11111 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar11111, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar11111;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor11111;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                } else {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor11112 = textColor2;
                    androidx.compose.ui.q qVar11112 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar11112, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar11112;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor11112;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                }
            }
            i6 |= 1572864;
            i11 = i3;
            i13 = i5 & 128;
            if (i13 != 0) {
                i6 |= 12582912;
                i14 = i24;
            } else {
                i14 = i24;
                if ((i4 & 12582912) == 0) {
                    if (i0Var.h(z)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i6 |= i15;
                }
            }
            i16 = i5 & 256;
            if (i16 != 0) {
                if ((i4 & 100663296) == 0) {
                    if (i0Var.i(function1)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 512;
                if (i18 != 0) {
                    if ((i4 & 805306368) == 0) {
                        if (i0Var.i(map)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i6 |= i19;
                    }
                    if ((i6 & 306783379) == 306783378) {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor11113 = textColor2;
                        androidx.compose.ui.q qVar11113 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar11113, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar11113;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor11113;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    } else {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor11114 = textColor2;
                        androidx.compose.ui.q qVar11114 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar11114, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar11114;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor11114;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                    }
                }
                i6 |= 805306368;
                if ((i6 & 306783379) == 306783378) {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor11115 = textColor2;
                    androidx.compose.ui.q qVar11115 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar11115, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar11115;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor11115;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                } else {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor11116 = textColor2;
                    androidx.compose.ui.q qVar11116 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar11116, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar11116;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor11116;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                }
            }
            i6 |= 100663296;
            i18 = i5 & 512;
            if (i18 != 0) {
                if ((i4 & 805306368) == 0) {
                    if (i0Var.i(map)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i6 |= i19;
                }
                if ((i6 & 306783379) == 306783378) {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor11117 = textColor2;
                    androidx.compose.ui.q qVar11117 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar11117, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar11117;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor11117;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                } else {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor11118 = textColor2;
                    androidx.compose.ui.q qVar11118 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar11118, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar11118;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor11118;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                }
            }
            i6 |= 805306368;
            if ((i6 & 306783379) == 306783378) {
                if (i14 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i25 != 0) {
                    textColor2 = null;
                } else {
                    textColor2 = textColor;
                }
                if (i26 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i7;
                }
                if (i8 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i10 != 0) {
                    i21 = 1;
                } else {
                    i21 = i11;
                }
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i16 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function2 = (Function1) objU;
                } else {
                    function2 = function1;
                }
                if (i18 != 0) {
                    mapC = p0.c();
                } else {
                    mapC = map;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = !z4;
                i0Var.j0(-626102752);
                if (textStyleV2 == null) {
                    b1VarF = null;
                } else {
                    b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                }
                i0Var.s(false);
                i0Var.j0(-626102028);
                if (b1VarF == null) {
                    b1VarB = null;
                } else {
                    if (textColor2 == null) {
                        a0Var = null;
                    } else {
                        a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                    }
                    if (a0Var != null) {
                        j2 = a0Var.f7017a;
                    } else {
                        j2 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                }
                i0Var.s(false);
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                TextColor textColor11119 = textColor2;
                androidx.compose.ui.q qVar11119 = qVar3;
                e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar11119, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                qVar2 = qVar11119;
                jVar4 = jVar3;
                i22 = i21;
                textColor3 = textColor11119;
                z7 = z3;
                i23 = i20;
                function3 = function2;
                z8 = true;
            } else {
                if (i14 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i25 != 0) {
                    textColor2 = null;
                } else {
                    textColor2 = textColor;
                }
                if (i26 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i7;
                }
                if (i8 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i10 != 0) {
                    i21 = 1;
                } else {
                    i21 = i11;
                }
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i16 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function2 = (Function1) objU;
                } else {
                    function2 = function1;
                }
                if (i18 != 0) {
                    mapC = p0.c();
                } else {
                    mapC = map;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = !z4;
                i0Var.j0(-626102752);
                if (textStyleV2 == null) {
                    b1VarF = null;
                } else {
                    b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                }
                i0Var.s(false);
                i0Var.j0(-626102028);
                if (b1VarF == null) {
                    b1VarB = null;
                } else {
                    if (textColor2 == null) {
                        a0Var = null;
                    } else {
                        a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                    }
                    if (a0Var != null) {
                        j2 = a0Var.f7017a;
                    } else {
                        j2 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                }
                i0Var.s(false);
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                TextColor textColor111110 = textColor2;
                androidx.compose.ui.q qVar111110 = qVar3;
                e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar111110, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                qVar2 = qVar111110;
                jVar4 = jVar3;
                i22 = i21;
                textColor3 = textColor111110;
                z7 = z3;
                i23 = i20;
                function3 = function2;
                z8 = true;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
            }
        }
        i6 |= 196608;
        jVar2 = jVar;
        i10 = i5 & 64;
        if (i10 != 0) {
            if ((1572864 & i4) == 0) {
                i11 = i3;
                if (i0Var.e(i11)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i6 |= i12;
            }
            i13 = i5 & 128;
            if (i13 != 0) {
                i6 |= 12582912;
                i14 = i24;
            } else {
                i14 = i24;
                if ((i4 & 12582912) == 0) {
                    if (i0Var.h(z)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i6 |= i15;
                }
            }
            i16 = i5 & 256;
            if (i16 != 0) {
                if ((i4 & 100663296) == 0) {
                    if (i0Var.i(function1)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 512;
                if (i18 != 0) {
                    if ((i4 & 805306368) == 0) {
                        if (i0Var.i(map)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i6 |= i19;
                    }
                    if ((i6 & 306783379) == 306783378) {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor111111 = textColor2;
                        androidx.compose.ui.q qVar111111 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar111111, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar111111;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor111111;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    } else {
                        if (i14 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i25 != 0) {
                            textColor2 = null;
                        } else {
                            textColor2 = textColor;
                        }
                        if (i26 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i7;
                        }
                        if (i8 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i10 != 0) {
                            i21 = 1;
                        } else {
                            i21 = i11;
                        }
                        if (i13 != 0) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        if (i16 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function2 = (Function1) objU;
                        } else {
                            function2 = function1;
                        }
                        if (i18 != 0) {
                            mapC = p0.c();
                        } else {
                            mapC = map;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = !z4;
                        i0Var.j0(-626102752);
                        if (textStyleV2 == null) {
                            b1VarF = null;
                        } else {
                            b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        }
                        i0Var.s(false);
                        i0Var.j0(-626102028);
                        if (b1VarF == null) {
                            b1VarB = null;
                        } else {
                            if (textColor2 == null) {
                                a0Var = null;
                            } else {
                                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                            }
                            if (a0Var != null) {
                                j2 = a0Var.f7017a;
                            } else {
                                j2 = androidx.compose.ui.graphics.a0.f7015k;
                            }
                            b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                        }
                        i0Var.s(false);
                        if (z3) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        TextColor textColor111112 = textColor2;
                        androidx.compose.ui.q qVar111112 = qVar3;
                        e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar111112, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                        qVar2 = qVar111112;
                        jVar4 = jVar3;
                        i22 = i21;
                        textColor3 = textColor111112;
                        z7 = z3;
                        i23 = i20;
                        function3 = function2;
                        z8 = true;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                    }
                }
                i6 |= 805306368;
                if ((i6 & 306783379) == 306783378) {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor111113 = textColor2;
                    androidx.compose.ui.q qVar111113 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar111113, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar111113;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor111113;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                } else {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor111114 = textColor2;
                    androidx.compose.ui.q qVar111114 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar111114, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar111114;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor111114;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                }
            }
            i6 |= 100663296;
            i18 = i5 & 512;
            if (i18 != 0) {
                if ((i4 & 805306368) == 0) {
                    if (i0Var.i(map)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i6 |= i19;
                }
                if ((i6 & 306783379) == 306783378) {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor111115 = textColor2;
                    androidx.compose.ui.q qVar111115 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar111115, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar111115;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor111115;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                } else {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor111116 = textColor2;
                    androidx.compose.ui.q qVar111116 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar111116, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar111116;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor111116;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                }
            }
            i6 |= 805306368;
            if ((i6 & 306783379) == 306783378) {
                if (i14 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i25 != 0) {
                    textColor2 = null;
                } else {
                    textColor2 = textColor;
                }
                if (i26 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i7;
                }
                if (i8 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i10 != 0) {
                    i21 = 1;
                } else {
                    i21 = i11;
                }
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i16 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function2 = (Function1) objU;
                } else {
                    function2 = function1;
                }
                if (i18 != 0) {
                    mapC = p0.c();
                } else {
                    mapC = map;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = !z4;
                i0Var.j0(-626102752);
                if (textStyleV2 == null) {
                    b1VarF = null;
                } else {
                    b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                }
                i0Var.s(false);
                i0Var.j0(-626102028);
                if (b1VarF == null) {
                    b1VarB = null;
                } else {
                    if (textColor2 == null) {
                        a0Var = null;
                    } else {
                        a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                    }
                    if (a0Var != null) {
                        j2 = a0Var.f7017a;
                    } else {
                        j2 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                }
                i0Var.s(false);
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                TextColor textColor111117 = textColor2;
                androidx.compose.ui.q qVar111117 = qVar3;
                e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar111117, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                qVar2 = qVar111117;
                jVar4 = jVar3;
                i22 = i21;
                textColor3 = textColor111117;
                z7 = z3;
                i23 = i20;
                function3 = function2;
                z8 = true;
            } else {
                if (i14 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i25 != 0) {
                    textColor2 = null;
                } else {
                    textColor2 = textColor;
                }
                if (i26 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i7;
                }
                if (i8 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i10 != 0) {
                    i21 = 1;
                } else {
                    i21 = i11;
                }
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i16 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function2 = (Function1) objU;
                } else {
                    function2 = function1;
                }
                if (i18 != 0) {
                    mapC = p0.c();
                } else {
                    mapC = map;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = !z4;
                i0Var.j0(-626102752);
                if (textStyleV2 == null) {
                    b1VarF = null;
                } else {
                    b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                }
                i0Var.s(false);
                i0Var.j0(-626102028);
                if (b1VarF == null) {
                    b1VarB = null;
                } else {
                    if (textColor2 == null) {
                        a0Var = null;
                    } else {
                        a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                    }
                    if (a0Var != null) {
                        j2 = a0Var.f7017a;
                    } else {
                        j2 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                }
                i0Var.s(false);
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                TextColor textColor111118 = textColor2;
                androidx.compose.ui.q qVar111118 = qVar3;
                e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar111118, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                qVar2 = qVar111118;
                jVar4 = jVar3;
                i22 = i21;
                textColor3 = textColor111118;
                z7 = z3;
                i23 = i20;
                function3 = function2;
                z8 = true;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
            }
        }
        i6 |= 1572864;
        i11 = i3;
        i13 = i5 & 128;
        if (i13 != 0) {
            i6 |= 12582912;
            i14 = i24;
        } else {
            i14 = i24;
            if ((i4 & 12582912) == 0) {
                if (i0Var.h(z)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i6 |= i15;
            }
        }
        i16 = i5 & 256;
        if (i16 != 0) {
            if ((i4 & 100663296) == 0) {
                if (i0Var.i(function1)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i6 |= i17;
            }
            i18 = i5 & 512;
            if (i18 != 0) {
                if ((i4 & 805306368) == 0) {
                    if (i0Var.i(map)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i6 |= i19;
                }
                if ((i6 & 306783379) == 306783378) {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor111119 = textColor2;
                    androidx.compose.ui.q qVar111119 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar111119, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar111119;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor111119;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                } else {
                    if (i14 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i25 != 0) {
                        textColor2 = null;
                    } else {
                        textColor2 = textColor;
                    }
                    if (i26 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i7;
                    }
                    if (i8 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i10 != 0) {
                        i21 = 1;
                    } else {
                        i21 = i11;
                    }
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (i16 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function2 = (Function1) objU;
                    } else {
                        function2 = function1;
                    }
                    if (i18 != 0) {
                        mapC = p0.c();
                    } else {
                        mapC = map;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = !z4;
                    i0Var.j0(-626102752);
                    if (textStyleV2 == null) {
                        b1VarF = null;
                    } else {
                        b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.j0(-626102028);
                    if (b1VarF == null) {
                        b1VarB = null;
                    } else {
                        if (textColor2 == null) {
                            a0Var = null;
                        } else {
                            a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                        }
                        if (a0Var != null) {
                            j2 = a0Var.f7017a;
                        } else {
                            j2 = androidx.compose.ui.graphics.a0.f7015k;
                        }
                        b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                    }
                    i0Var.s(false);
                    if (z3) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    TextColor textColor1111110 = textColor2;
                    androidx.compose.ui.q qVar1111110 = qVar3;
                    e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1111110, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                    qVar2 = qVar1111110;
                    jVar4 = jVar3;
                    i22 = i21;
                    textColor3 = textColor1111110;
                    z7 = z3;
                    i23 = i20;
                    function3 = function2;
                    z8 = true;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
                }
            }
            i6 |= 805306368;
            if ((i6 & 306783379) == 306783378) {
                if (i14 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i25 != 0) {
                    textColor2 = null;
                } else {
                    textColor2 = textColor;
                }
                if (i26 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i7;
                }
                if (i8 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i10 != 0) {
                    i21 = 1;
                } else {
                    i21 = i11;
                }
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i16 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function2 = (Function1) objU;
                } else {
                    function2 = function1;
                }
                if (i18 != 0) {
                    mapC = p0.c();
                } else {
                    mapC = map;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = !z4;
                i0Var.j0(-626102752);
                if (textStyleV2 == null) {
                    b1VarF = null;
                } else {
                    b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                }
                i0Var.s(false);
                i0Var.j0(-626102028);
                if (b1VarF == null) {
                    b1VarB = null;
                } else {
                    if (textColor2 == null) {
                        a0Var = null;
                    } else {
                        a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                    }
                    if (a0Var != null) {
                        j2 = a0Var.f7017a;
                    } else {
                        j2 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                }
                i0Var.s(false);
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                TextColor textColor1111111 = textColor2;
                androidx.compose.ui.q qVar1111111 = qVar3;
                e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1111111, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                qVar2 = qVar1111111;
                jVar4 = jVar3;
                i22 = i21;
                textColor3 = textColor1111111;
                z7 = z3;
                i23 = i20;
                function3 = function2;
                z8 = true;
            } else {
                if (i14 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i25 != 0) {
                    textColor2 = null;
                } else {
                    textColor2 = textColor;
                }
                if (i26 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i7;
                }
                if (i8 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i10 != 0) {
                    i21 = 1;
                } else {
                    i21 = i11;
                }
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i16 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function2 = (Function1) objU;
                } else {
                    function2 = function1;
                }
                if (i18 != 0) {
                    mapC = p0.c();
                } else {
                    mapC = map;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = !z4;
                i0Var.j0(-626102752);
                if (textStyleV2 == null) {
                    b1VarF = null;
                } else {
                    b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                }
                i0Var.s(false);
                i0Var.j0(-626102028);
                if (b1VarF == null) {
                    b1VarB = null;
                } else {
                    if (textColor2 == null) {
                        a0Var = null;
                    } else {
                        a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                    }
                    if (a0Var != null) {
                        j2 = a0Var.f7017a;
                    } else {
                        j2 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                }
                i0Var.s(false);
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                TextColor textColor1111112 = textColor2;
                androidx.compose.ui.q qVar1111112 = qVar3;
                e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1111112, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                qVar2 = qVar1111112;
                jVar4 = jVar3;
                i22 = i21;
                textColor3 = textColor1111112;
                z7 = z3;
                i23 = i20;
                function3 = function2;
                z8 = true;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
            }
        }
        i6 |= 100663296;
        i18 = i5 & 512;
        if (i18 != 0) {
            if ((i4 & 805306368) == 0) {
                if (i0Var.i(map)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i6 |= i19;
            }
            if ((i6 & 306783379) == 306783378) {
                if (i14 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i25 != 0) {
                    textColor2 = null;
                } else {
                    textColor2 = textColor;
                }
                if (i26 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i7;
                }
                if (i8 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i10 != 0) {
                    i21 = 1;
                } else {
                    i21 = i11;
                }
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i16 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function2 = (Function1) objU;
                } else {
                    function2 = function1;
                }
                if (i18 != 0) {
                    mapC = p0.c();
                } else {
                    mapC = map;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = !z4;
                i0Var.j0(-626102752);
                if (textStyleV2 == null) {
                    b1VarF = null;
                } else {
                    b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                }
                i0Var.s(false);
                i0Var.j0(-626102028);
                if (b1VarF == null) {
                    b1VarB = null;
                } else {
                    if (textColor2 == null) {
                        a0Var = null;
                    } else {
                        a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                    }
                    if (a0Var != null) {
                        j2 = a0Var.f7017a;
                    } else {
                        j2 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                }
                i0Var.s(false);
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                TextColor textColor1111113 = textColor2;
                androidx.compose.ui.q qVar1111113 = qVar3;
                e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1111113, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                qVar2 = qVar1111113;
                jVar4 = jVar3;
                i22 = i21;
                textColor3 = textColor1111113;
                z7 = z3;
                i23 = i20;
                function3 = function2;
                z8 = true;
            } else {
                if (i14 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i25 != 0) {
                    textColor2 = null;
                } else {
                    textColor2 = textColor;
                }
                if (i26 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i7;
                }
                if (i8 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i10 != 0) {
                    i21 = 1;
                } else {
                    i21 = i11;
                }
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                if (i16 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function2 = (Function1) objU;
                } else {
                    function2 = function1;
                }
                if (i18 != 0) {
                    mapC = p0.c();
                } else {
                    mapC = map;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = !z4;
                i0Var.j0(-626102752);
                if (textStyleV2 == null) {
                    b1VarF = null;
                } else {
                    b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                }
                i0Var.s(false);
                i0Var.j0(-626102028);
                if (b1VarF == null) {
                    b1VarB = null;
                } else {
                    if (textColor2 == null) {
                        a0Var = null;
                    } else {
                        a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                    }
                    if (a0Var != null) {
                        j2 = a0Var.f7017a;
                    } else {
                        j2 = androidx.compose.ui.graphics.a0.f7015k;
                    }
                    b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
                }
                i0Var.s(false);
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                TextColor textColor1111114 = textColor2;
                androidx.compose.ui.q qVar1111114 = qVar3;
                e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1111114, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
                qVar2 = qVar1111114;
                jVar4 = jVar3;
                i22 = i21;
                textColor3 = textColor1111114;
                z7 = z3;
                i23 = i20;
                function3 = function2;
                z8 = true;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
            }
        }
        i6 |= 805306368;
        if ((i6 & 306783379) == 306783378) {
            if (i14 != 0) {
                qVar3 = androidx.compose.ui.n.b;
            } else {
                qVar3 = qVar2;
            }
            if (i25 != 0) {
                textColor2 = null;
            } else {
                textColor2 = textColor;
            }
            if (i26 != 0) {
                i20 = Integer.MAX_VALUE;
            } else {
                i20 = i7;
            }
            if (i8 != 0) {
                jVar3 = null;
            } else {
                jVar3 = jVar2;
            }
            if (i10 != 0) {
                i21 = 1;
            } else {
                i21 = i11;
            }
            if (i13 != 0) {
                z3 = true;
            } else {
                z3 = z;
            }
            if (i16 != 0) {
                i0Var.j0(1849434622);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                function2 = (Function1) objU;
            } else {
                function2 = function1;
            }
            if (i18 != 0) {
                mapC = p0.c();
            } else {
                mapC = map;
            }
            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = !z4;
            i0Var.j0(-626102752);
            if (textStyleV2 == null) {
                b1VarF = null;
            } else {
                b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
            }
            i0Var.s(false);
            i0Var.j0(-626102028);
            if (b1VarF == null) {
                b1VarB = null;
            } else {
                if (textColor2 == null) {
                    a0Var = null;
                } else {
                    a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                }
                if (a0Var != null) {
                    j2 = a0Var.f7017a;
                } else {
                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                }
                b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
            }
            i0Var.s(false);
            if (z3) {
                z6 = false;
            } else {
                z6 = false;
            }
            TextColor textColor1111115 = textColor2;
            androidx.compose.ui.q qVar1111115 = qVar3;
            e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1111115, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
            qVar2 = qVar1111115;
            jVar4 = jVar3;
            i22 = i21;
            textColor3 = textColor1111115;
            z7 = z3;
            i23 = i20;
            function3 = function2;
            z8 = true;
        } else {
            if (i14 != 0) {
                qVar3 = androidx.compose.ui.n.b;
            } else {
                qVar3 = qVar2;
            }
            if (i25 != 0) {
                textColor2 = null;
            } else {
                textColor2 = textColor;
            }
            if (i26 != 0) {
                i20 = Integer.MAX_VALUE;
            } else {
                i20 = i7;
            }
            if (i8 != 0) {
                jVar3 = null;
            } else {
                jVar3 = jVar2;
            }
            if (i10 != 0) {
                i21 = 1;
            } else {
                i21 = i11;
            }
            if (i13 != 0) {
                z3 = true;
            } else {
                z3 = z;
            }
            if (i16 != 0) {
                i0Var.j0(1849434622);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.dls.compose.addbutton.u(9);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                function2 = (Function1) objU;
            } else {
                function2 = function1;
            }
            if (i18 != 0) {
                mapC = p0.c();
            } else {
                mapC = map;
            }
            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = !z4;
            i0Var.j0(-626102752);
            if (textStyleV2 == null) {
                b1VarF = null;
            } else {
                b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
            }
            i0Var.s(false);
            i0Var.j0(-626102028);
            if (b1VarF == null) {
                b1VarB = null;
            } else {
                if (textColor2 == null) {
                    a0Var = null;
                } else {
                    a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(textColor2, i0Var));
                }
                if (a0Var != null) {
                    j2 = a0Var.f7017a;
                } else {
                    j2 = androidx.compose.ui.graphics.a0.f7015k;
                }
                b1VarB = b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z5), null, 16252926);
            }
            i0Var.s(false);
            if (z3) {
                z6 = false;
            } else {
                z6 = false;
            }
            TextColor textColor1111116 = textColor2;
            androidx.compose.ui.q qVar1111116 = qVar3;
            e(z6, androidx.compose.runtime.internal.g.d(664498122, new in.swiggy.android.dls.compose.textview.j(b1VarB, qVar1111116, textStyleV2, z4, z3, hVar, jVar3, i21, i20, mapC, function2), i0Var), i0Var, 48, 0);
            qVar2 = qVar1111116;
            jVar4 = jVar3;
            i22 = i21;
            textColor3 = textColor1111116;
            z7 = z3;
            i23 = i20;
            function3 = function2;
            z8 = true;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.textview.d(qVar2, hVar, textStyleV2, textColor3, i23, jVar4, i22, z7, function3, mapC, z8, i4, i5, 1);
        }
    }

    public static final boolean d0(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static void d1(Parcel parcel, int i2, int i3) {
        parcel.writeInt(i2 | (i3 << 16));
    }

    public static final void e(boolean z, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.runtime.internal.f fVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1432991800);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else {
            i4 = (i0Var.h(z) ? 4 : 2) | i2;
        }
        if ((i4 & 19) == 18 && i0Var.I()) {
            i0Var.c0();
            fVar2 = fVar;
        } else {
            int i6 = 1;
            final boolean z2 = i5 != 0 ? true : z;
            i0Var.j0(1579385820);
            if (!z2) {
                fVar.invoke(i0Var, 6);
                i0Var.s(false);
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i7 = 0;
                    y1VarW.f6839d = new Function2(z2, fVar, i2, i3, i7) { // from class: in.swiggy.android.dls.compose.textview.i

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f44600a;
                        public final /* synthetic */ boolean b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ androidx.compose.runtime.internal.f f44601c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ int f44602d;

                        {
                            this.f44600a = i7;
                            this.f44602d = i3;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i8 = this.f44600a;
                            int i9 = this.f44602d;
                            androidx.compose.runtime.internal.f fVar3 = this.f44601c;
                            boolean z3 = this.b;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i8) {
                                case 0:
                                    x.e(z3, fVar3, mVar2, androidx.compose.runtime.j.t(49), i9);
                                    break;
                                default:
                                    x.e(z3, fVar3, mVar2, androidx.compose.runtime.j.t(49), i9);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            fVar2 = fVar;
            i0Var.s(false);
            z2 z2Var = i1.f8066h;
            androidx.compose.runtime.j.a(z2Var.a(new androidx.compose.ui.unit.e(((androidx.compose.ui.unit.d) i0Var.k(z2Var)).l0(), 1.0f)), androidx.compose.runtime.internal.g.d(-681051000, new in.swiggy.android.dls.compose.addbutton.w(fVar2, i6), i0Var), i0Var, 56);
            z = z2;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i8 = 1;
            final androidx.compose.runtime.internal.f fVar3 = fVar2;
            final boolean z3 = z;
            y1VarW2.f6839d = new Function2(z3, fVar3, i2, i3, i8) { // from class: in.swiggy.android.dls.compose.textview.i

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f44600a;
                public final /* synthetic */ boolean b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f44601c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f44602d;

                {
                    this.f44600a = i8;
                    this.f44602d = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i9 = this.f44600a;
                    int i10 = this.f44602d;
                    androidx.compose.runtime.internal.f fVar4 = this.f44601c;
                    boolean z4 = this.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i9) {
                        case 0:
                            x.e(z4, fVar4, mVar2, androidx.compose.runtime.j.t(49), i10);
                            break;
                        default:
                            x.e(z4, fVar4, mVar2, androidx.compose.runtime.j.t(49), i10);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void e0(k0 k0Var, boolean z, boolean z2) {
        k0Var.getClass();
        if (!((in.swiggy.android.overlay.handler.b) k0Var.D().get()).e() || !k0Var.b) {
            k0Var.J(z, false);
            return;
        }
        if (k0Var.q().isEmpty() || z2) {
            Object obj = k0Var.D().get();
            obj.getClass();
            ((in.swiggy.android.overlay.handler.b) obj).a(new in.swiggy.android.overlay.data.g(OverlayType.CART_OVERLAY, OverlayRemovalState.ALL_SCREENS), false);
        }
        k0Var.J(z, false);
    }

    public static int e1(int i2, Parcel parcel) {
        parcel.writeInt(i2 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:89:0x010d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0156  */
    /* JADX WARN: Code duplicated, block: B:93:0x0158  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public static final void f(final String str, final TextStyle textStyle, final TextColor textColor, androidx.compose.ui.q qVar, int i2, androidx.compose.ui.text.style.j jVar, int i3, boolean z, Function1 function1, boolean z2, androidx.compose.runtime.m mVar, final int i4, final int i5) {
        int i6;
        final androidx.compose.ui.q qVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        androidx.compose.ui.text.style.j jVar2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.q qVar3;
        int i16;
        androidx.compose.ui.text.style.j jVar3;
        int i17;
        Object objU;
        String str2;
        i0 i0Var;
        final boolean z3;
        final boolean z4;
        final androidx.compose.ui.text.style.j jVar4;
        final int i18;
        final int i19;
        final Function1 function2;
        y1 y1VarW;
        str.getClass();
        textStyle.getClass();
        textColor.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1437554396);
        if ((i4 & 6) == 0) {
            i6 = (i0Var2.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var2.e(textStyle.ordinal()) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var2.e(textColor.ordinal()) ? 256 : 128;
        }
        int i20 = i5 & 8;
        if (i20 == 0) {
            if ((i4 & 3072) == 0) {
                qVar2 = qVar;
                i6 |= i0Var2.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i4 & 24576) == 0) {
                    i8 = i2;
                    if (i0Var2.e(i8)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i6 |= i9;
                }
                i10 = i5 & 32;
                if (i10 != 0) {
                    if ((196608 & i4) == 0) {
                        jVar2 = jVar;
                        if (i0Var2.g(jVar2)) {
                            i11 = 131072;
                        } else {
                            i11 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i6 |= i11;
                    }
                    i12 = i5 & 64;
                    if (i12 != 0) {
                        if ((1572864 & i4) == 0) {
                            i13 = i3;
                            if (i0Var2.e(i13)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i6 |= i14;
                        }
                        i15 = i6 | 918552576;
                        if ((306783379 & i15) == 306783378 || !i0Var2.I()) {
                            if (i20 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar2;
                            }
                            if (i7 != 0) {
                                i16 = Integer.MAX_VALUE;
                            } else {
                                i16 = i8;
                            }
                            if (i10 != 0) {
                                jVar3 = null;
                            } else {
                                jVar3 = jVar2;
                            }
                            if (i12 != 0) {
                                i17 = 1;
                            } else {
                                i17 = i13;
                            }
                            i0Var2.j0(1849434622);
                            objU = i0Var2.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.analytics.newrelic.h(17);
                                i0Var2.t0(objU);
                            }
                            Function1 function3 = (Function1) objU;
                            i0Var2.s(false);
                            int i21 = i15 >> 3;
                            int i22 = i15 >> 6;
                            b1 b1VarB = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                            switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                                case 23:
                                case 24:
                                case 25:
                                case 26:
                                case 30:
                                case 33:
                                case 34:
                                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                                case 36:
                                case 37:
                                case 38:
                                case 39:
                                case 40:
                                    String upperCase = str.toUpperCase(Locale.ROOT);
                                    upperCase.getClass();
                                    str2 = upperCase;
                                    break;
                                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                                case 28:
                                case 29:
                                case 31:
                                case 32:
                                default:
                                    str2 = str;
                                    break;
                            }
                            i0Var = i0Var2;
                            q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function3, P(b1VarB, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i22 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i21 & 7168) | ((i15 >> 9) & 458752), 22012);
                            z3 = true;
                            z4 = true;
                            qVar2 = qVar3;
                            jVar4 = jVar3;
                            i18 = i17;
                            i19 = i16;
                            function2 = function3;
                        } else {
                            i0Var2.c0();
                            function2 = function1;
                            i0Var = i0Var2;
                            i19 = i8;
                            jVar4 = jVar2;
                            i18 = i13;
                            z3 = z;
                            z4 = z2;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i6 |= 1572864;
                    i13 = i3;
                    i15 = i6 | 918552576;
                    if ((306783379 & i15) == 306783378) {
                        if (i20 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i7 != 0) {
                            i16 = Integer.MAX_VALUE;
                        } else {
                            i16 = i8;
                        }
                        if (i10 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i12 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i13;
                        }
                        i0Var2.j0(1849434622);
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(17);
                            i0Var2.t0(objU);
                        }
                        Function1 function4 = (Function1) objU;
                        i0Var2.s(false);
                        int i23 = i15 >> 3;
                        int i24 = i15 >> 6;
                        b1 b1VarB2 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                        switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 30:
                            case 33:
                            case 34:
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                                String upperCase2 = str.toUpperCase(Locale.ROOT);
                                upperCase2.getClass();
                                str2 = upperCase2;
                                break;
                            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            case 28:
                            case 29:
                            case 31:
                            case 32:
                            default:
                                str2 = str;
                                break;
                        }
                        i0Var = i0Var2;
                        q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function4, P(b1VarB2, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i24 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i23 & 7168) | ((i15 >> 9) & 458752), 22012);
                        z3 = true;
                        z4 = true;
                        qVar2 = qVar3;
                        jVar4 = jVar3;
                        i18 = i17;
                        i19 = i16;
                        function2 = function4;
                    } else {
                        if (i20 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i7 != 0) {
                            i16 = Integer.MAX_VALUE;
                        } else {
                            i16 = i8;
                        }
                        if (i10 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i12 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i13;
                        }
                        i0Var2.j0(1849434622);
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(17);
                            i0Var2.t0(objU);
                        }
                        Function1 function5 = (Function1) objU;
                        i0Var2.s(false);
                        int i25 = i15 >> 3;
                        int i26 = i15 >> 6;
                        b1 b1VarB3 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                        switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 30:
                            case 33:
                            case 34:
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                                String upperCase3 = str.toUpperCase(Locale.ROOT);
                                upperCase3.getClass();
                                str2 = upperCase3;
                                break;
                            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            case 28:
                            case 29:
                            case 31:
                            case 32:
                            default:
                                str2 = str;
                                break;
                        }
                        i0Var = i0Var2;
                        q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function5, P(b1VarB3, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i26 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i25 & 7168) | ((i15 >> 9) & 458752), 22012);
                        z3 = true;
                        z4 = true;
                        qVar2 = qVar3;
                        jVar4 = jVar3;
                        i18 = i17;
                        i19 = i16;
                        function2 = function5;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                jVar2 = jVar;
                i12 = i5 & 64;
                if (i12 != 0) {
                    if ((1572864 & i4) == 0) {
                        i13 = i3;
                        if (i0Var2.e(i13)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                    i15 = i6 | 918552576;
                    if ((306783379 & i15) == 306783378) {
                        if (i20 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i7 != 0) {
                            i16 = Integer.MAX_VALUE;
                        } else {
                            i16 = i8;
                        }
                        if (i10 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i12 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i13;
                        }
                        i0Var2.j0(1849434622);
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(17);
                            i0Var2.t0(objU);
                        }
                        Function1 function6 = (Function1) objU;
                        i0Var2.s(false);
                        int i27 = i15 >> 3;
                        int i28 = i15 >> 6;
                        b1 b1VarB4 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                        switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 30:
                            case 33:
                            case 34:
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                                String upperCase4 = str.toUpperCase(Locale.ROOT);
                                upperCase4.getClass();
                                str2 = upperCase4;
                                break;
                            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            case 28:
                            case 29:
                            case 31:
                            case 32:
                            default:
                                str2 = str;
                                break;
                        }
                        i0Var = i0Var2;
                        q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function6, P(b1VarB4, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i28 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i27 & 7168) | ((i15 >> 9) & 458752), 22012);
                        z3 = true;
                        z4 = true;
                        qVar2 = qVar3;
                        jVar4 = jVar3;
                        i18 = i17;
                        i19 = i16;
                        function2 = function6;
                    } else {
                        if (i20 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i7 != 0) {
                            i16 = Integer.MAX_VALUE;
                        } else {
                            i16 = i8;
                        }
                        if (i10 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i12 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i13;
                        }
                        i0Var2.j0(1849434622);
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(17);
                            i0Var2.t0(objU);
                        }
                        Function1 function7 = (Function1) objU;
                        i0Var2.s(false);
                        int i29 = i15 >> 3;
                        int i210 = i15 >> 6;
                        b1 b1VarB5 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                        switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 30:
                            case 33:
                            case 34:
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                                String upperCase5 = str.toUpperCase(Locale.ROOT);
                                upperCase5.getClass();
                                str2 = upperCase5;
                                break;
                            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            case 28:
                            case 29:
                            case 31:
                            case 32:
                            default:
                                str2 = str;
                                break;
                        }
                        i0Var = i0Var2;
                        q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function7, P(b1VarB5, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i210 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i29 & 7168) | ((i15 >> 9) & 458752), 22012);
                        z3 = true;
                        z4 = true;
                        qVar2 = qVar3;
                        jVar4 = jVar3;
                        i18 = i17;
                        i19 = i16;
                        function2 = function7;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i6 |= 1572864;
                i13 = i3;
                i15 = i6 | 918552576;
                if ((306783379 & i15) == 306783378) {
                    if (i20 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i8;
                    }
                    if (i10 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i12 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i13;
                    }
                    i0Var2.j0(1849434622);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(17);
                        i0Var2.t0(objU);
                    }
                    Function1 function8 = (Function1) objU;
                    i0Var2.s(false);
                    int i211 = i15 >> 3;
                    int i212 = i15 >> 6;
                    b1 b1VarB6 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                    switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 30:
                        case 33:
                        case 34:
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                            String upperCase6 = str.toUpperCase(Locale.ROOT);
                            upperCase6.getClass();
                            str2 = upperCase6;
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 31:
                        case 32:
                        default:
                            str2 = str;
                            break;
                    }
                    i0Var = i0Var2;
                    q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function8, P(b1VarB6, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i212 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i211 & 7168) | ((i15 >> 9) & 458752), 22012);
                    z3 = true;
                    z4 = true;
                    qVar2 = qVar3;
                    jVar4 = jVar3;
                    i18 = i17;
                    i19 = i16;
                    function2 = function8;
                } else {
                    if (i20 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i8;
                    }
                    if (i10 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i12 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i13;
                    }
                    i0Var2.j0(1849434622);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(17);
                        i0Var2.t0(objU);
                    }
                    Function1 function9 = (Function1) objU;
                    i0Var2.s(false);
                    int i213 = i15 >> 3;
                    int i214 = i15 >> 6;
                    b1 b1VarB7 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                    switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 30:
                        case 33:
                        case 34:
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                            String upperCase7 = str.toUpperCase(Locale.ROOT);
                            upperCase7.getClass();
                            str2 = upperCase7;
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 31:
                        case 32:
                        default:
                            str2 = str;
                            break;
                    }
                    i0Var = i0Var2;
                    q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function9, P(b1VarB7, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i214 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i213 & 7168) | ((i15 >> 9) & 458752), 22012);
                    z3 = true;
                    z4 = true;
                    qVar2 = qVar3;
                    jVar4 = jVar3;
                    i18 = i17;
                    i19 = i16;
                    function2 = function9;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i6 |= 24576;
            i8 = i2;
            i10 = i5 & 32;
            if (i10 != 0) {
                if ((196608 & i4) == 0) {
                    jVar2 = jVar;
                    if (i0Var2.g(jVar2)) {
                        i11 = 131072;
                    } else {
                        i11 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i6 |= i11;
                }
                i12 = i5 & 64;
                if (i12 != 0) {
                    if ((1572864 & i4) == 0) {
                        i13 = i3;
                        if (i0Var2.e(i13)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                    i15 = i6 | 918552576;
                    if ((306783379 & i15) == 306783378) {
                        if (i20 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i7 != 0) {
                            i16 = Integer.MAX_VALUE;
                        } else {
                            i16 = i8;
                        }
                        if (i10 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i12 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i13;
                        }
                        i0Var2.j0(1849434622);
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(17);
                            i0Var2.t0(objU);
                        }
                        Function1 function10 = (Function1) objU;
                        i0Var2.s(false);
                        int i215 = i15 >> 3;
                        int i216 = i15 >> 6;
                        b1 b1VarB8 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                        switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 30:
                            case 33:
                            case 34:
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                                String upperCase8 = str.toUpperCase(Locale.ROOT);
                                upperCase8.getClass();
                                str2 = upperCase8;
                                break;
                            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            case 28:
                            case 29:
                            case 31:
                            case 32:
                            default:
                                str2 = str;
                                break;
                        }
                        i0Var = i0Var2;
                        q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function10, P(b1VarB8, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i216 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i215 & 7168) | ((i15 >> 9) & 458752), 22012);
                        z3 = true;
                        z4 = true;
                        qVar2 = qVar3;
                        jVar4 = jVar3;
                        i18 = i17;
                        i19 = i16;
                        function2 = function10;
                    } else {
                        if (i20 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i7 != 0) {
                            i16 = Integer.MAX_VALUE;
                        } else {
                            i16 = i8;
                        }
                        if (i10 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i12 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i13;
                        }
                        i0Var2.j0(1849434622);
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(17);
                            i0Var2.t0(objU);
                        }
                        Function1 function11 = (Function1) objU;
                        i0Var2.s(false);
                        int i217 = i15 >> 3;
                        int i218 = i15 >> 6;
                        b1 b1VarB9 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                        switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 30:
                            case 33:
                            case 34:
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                                String upperCase9 = str.toUpperCase(Locale.ROOT);
                                upperCase9.getClass();
                                str2 = upperCase9;
                                break;
                            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            case 28:
                            case 29:
                            case 31:
                            case 32:
                            default:
                                str2 = str;
                                break;
                        }
                        i0Var = i0Var2;
                        q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function11, P(b1VarB9, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i218 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i217 & 7168) | ((i15 >> 9) & 458752), 22012);
                        z3 = true;
                        z4 = true;
                        qVar2 = qVar3;
                        jVar4 = jVar3;
                        i18 = i17;
                        i19 = i16;
                        function2 = function11;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i6 |= 1572864;
                i13 = i3;
                i15 = i6 | 918552576;
                if ((306783379 & i15) == 306783378) {
                    if (i20 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i8;
                    }
                    if (i10 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i12 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i13;
                    }
                    i0Var2.j0(1849434622);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(17);
                        i0Var2.t0(objU);
                    }
                    Function1 function12 = (Function1) objU;
                    i0Var2.s(false);
                    int i219 = i15 >> 3;
                    int i2110 = i15 >> 6;
                    b1 b1VarB10 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                    switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 30:
                        case 33:
                        case 34:
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                            String upperCase10 = str.toUpperCase(Locale.ROOT);
                            upperCase10.getClass();
                            str2 = upperCase10;
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 31:
                        case 32:
                        default:
                            str2 = str;
                            break;
                    }
                    i0Var = i0Var2;
                    q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function12, P(b1VarB10, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i2110 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i219 & 7168) | ((i15 >> 9) & 458752), 22012);
                    z3 = true;
                    z4 = true;
                    qVar2 = qVar3;
                    jVar4 = jVar3;
                    i18 = i17;
                    i19 = i16;
                    function2 = function12;
                } else {
                    if (i20 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i8;
                    }
                    if (i10 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i12 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i13;
                    }
                    i0Var2.j0(1849434622);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(17);
                        i0Var2.t0(objU);
                    }
                    Function1 function13 = (Function1) objU;
                    i0Var2.s(false);
                    int i2111 = i15 >> 3;
                    int i2112 = i15 >> 6;
                    b1 b1VarB11 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                    switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 30:
                        case 33:
                        case 34:
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                            String upperCase11 = str.toUpperCase(Locale.ROOT);
                            upperCase11.getClass();
                            str2 = upperCase11;
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 31:
                        case 32:
                        default:
                            str2 = str;
                            break;
                    }
                    i0Var = i0Var2;
                    q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function13, P(b1VarB11, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i2112 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i2111 & 7168) | ((i15 >> 9) & 458752), 22012);
                    z3 = true;
                    z4 = true;
                    qVar2 = qVar3;
                    jVar4 = jVar3;
                    i18 = i17;
                    i19 = i16;
                    function2 = function13;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i6 |= 196608;
            jVar2 = jVar;
            i12 = i5 & 64;
            if (i12 != 0) {
                if ((1572864 & i4) == 0) {
                    i13 = i3;
                    if (i0Var2.e(i13)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i6 | 918552576;
                if ((306783379 & i15) == 306783378) {
                    if (i20 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i8;
                    }
                    if (i10 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i12 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i13;
                    }
                    i0Var2.j0(1849434622);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(17);
                        i0Var2.t0(objU);
                    }
                    Function1 function14 = (Function1) objU;
                    i0Var2.s(false);
                    int i2113 = i15 >> 3;
                    int i2114 = i15 >> 6;
                    b1 b1VarB12 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                    switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 30:
                        case 33:
                        case 34:
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                            String upperCase12 = str.toUpperCase(Locale.ROOT);
                            upperCase12.getClass();
                            str2 = upperCase12;
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 31:
                        case 32:
                        default:
                            str2 = str;
                            break;
                    }
                    i0Var = i0Var2;
                    q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function14, P(b1VarB12, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i2114 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i2113 & 7168) | ((i15 >> 9) & 458752), 22012);
                    z3 = true;
                    z4 = true;
                    qVar2 = qVar3;
                    jVar4 = jVar3;
                    i18 = i17;
                    i19 = i16;
                    function2 = function14;
                } else {
                    if (i20 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i8;
                    }
                    if (i10 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i12 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i13;
                    }
                    i0Var2.j0(1849434622);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(17);
                        i0Var2.t0(objU);
                    }
                    Function1 function15 = (Function1) objU;
                    i0Var2.s(false);
                    int i2115 = i15 >> 3;
                    int i2116 = i15 >> 6;
                    b1 b1VarB13 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                    switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 30:
                        case 33:
                        case 34:
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                            String upperCase13 = str.toUpperCase(Locale.ROOT);
                            upperCase13.getClass();
                            str2 = upperCase13;
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 31:
                        case 32:
                        default:
                            str2 = str;
                            break;
                    }
                    i0Var = i0Var2;
                    q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function15, P(b1VarB13, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i2116 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i2115 & 7168) | ((i15 >> 9) & 458752), 22012);
                    z3 = true;
                    z4 = true;
                    qVar2 = qVar3;
                    jVar4 = jVar3;
                    i18 = i17;
                    i19 = i16;
                    function2 = function15;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i6 |= 1572864;
            i13 = i3;
            i15 = i6 | 918552576;
            if ((306783379 & i15) == 306783378) {
                if (i20 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    i16 = Integer.MAX_VALUE;
                } else {
                    i16 = i8;
                }
                if (i10 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i12 != 0) {
                    i17 = 1;
                } else {
                    i17 = i13;
                }
                i0Var2.j0(1849434622);
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.analytics.newrelic.h(17);
                    i0Var2.t0(objU);
                }
                Function1 function16 = (Function1) objU;
                i0Var2.s(false);
                int i2117 = i15 >> 3;
                int i2118 = i15 >> 6;
                b1 b1VarB14 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 30:
                    case 33:
                    case 34:
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                        String upperCase14 = str.toUpperCase(Locale.ROOT);
                        upperCase14.getClass();
                        str2 = upperCase14;
                        break;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    case 28:
                    case 29:
                    case 31:
                    case 32:
                    default:
                        str2 = str;
                        break;
                }
                i0Var = i0Var2;
                q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function16, P(b1VarB14, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i2118 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i2117 & 7168) | ((i15 >> 9) & 458752), 22012);
                z3 = true;
                z4 = true;
                qVar2 = qVar3;
                jVar4 = jVar3;
                i18 = i17;
                i19 = i16;
                function2 = function16;
            } else {
                if (i20 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    i16 = Integer.MAX_VALUE;
                } else {
                    i16 = i8;
                }
                if (i10 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i12 != 0) {
                    i17 = 1;
                } else {
                    i17 = i13;
                }
                i0Var2.j0(1849434622);
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.analytics.newrelic.h(17);
                    i0Var2.t0(objU);
                }
                Function1 function17 = (Function1) objU;
                i0Var2.s(false);
                int i2119 = i15 >> 3;
                int i21110 = i15 >> 6;
                b1 b1VarB15 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 30:
                    case 33:
                    case 34:
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                        String upperCase15 = str.toUpperCase(Locale.ROOT);
                        upperCase15.getClass();
                        str2 = upperCase15;
                        break;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    case 28:
                    case 29:
                    case 31:
                    case 32:
                    default:
                        str2 = str;
                        break;
                }
                i0Var = i0Var2;
                q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function17, P(b1VarB15, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i21110 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i2119 & 7168) | ((i15 >> 9) & 458752), 22012);
                z3 = true;
                z4 = true;
                qVar2 = qVar3;
                jVar4 = jVar3;
                i18 = i17;
                i19 = i16;
                function2 = function17;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i6 |= 3072;
        qVar2 = qVar;
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i4 & 24576) == 0) {
                i8 = i2;
                if (i0Var2.e(i8)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i6 |= i9;
            }
            i10 = i5 & 32;
            if (i10 != 0) {
                if ((196608 & i4) == 0) {
                    jVar2 = jVar;
                    if (i0Var2.g(jVar2)) {
                        i11 = 131072;
                    } else {
                        i11 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i6 |= i11;
                }
                i12 = i5 & 64;
                if (i12 != 0) {
                    if ((1572864 & i4) == 0) {
                        i13 = i3;
                        if (i0Var2.e(i13)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                    i15 = i6 | 918552576;
                    if ((306783379 & i15) == 306783378) {
                        if (i20 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i7 != 0) {
                            i16 = Integer.MAX_VALUE;
                        } else {
                            i16 = i8;
                        }
                        if (i10 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i12 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i13;
                        }
                        i0Var2.j0(1849434622);
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(17);
                            i0Var2.t0(objU);
                        }
                        Function1 function18 = (Function1) objU;
                        i0Var2.s(false);
                        int i21111 = i15 >> 3;
                        int i21112 = i15 >> 6;
                        b1 b1VarB16 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                        switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 30:
                            case 33:
                            case 34:
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                                String upperCase16 = str.toUpperCase(Locale.ROOT);
                                upperCase16.getClass();
                                str2 = upperCase16;
                                break;
                            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            case 28:
                            case 29:
                            case 31:
                            case 32:
                            default:
                                str2 = str;
                                break;
                        }
                        i0Var = i0Var2;
                        q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function18, P(b1VarB16, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i21112 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i21111 & 7168) | ((i15 >> 9) & 458752), 22012);
                        z3 = true;
                        z4 = true;
                        qVar2 = qVar3;
                        jVar4 = jVar3;
                        i18 = i17;
                        i19 = i16;
                        function2 = function18;
                    } else {
                        if (i20 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i7 != 0) {
                            i16 = Integer.MAX_VALUE;
                        } else {
                            i16 = i8;
                        }
                        if (i10 != 0) {
                            jVar3 = null;
                        } else {
                            jVar3 = jVar2;
                        }
                        if (i12 != 0) {
                            i17 = 1;
                        } else {
                            i17 = i13;
                        }
                        i0Var2.j0(1849434622);
                        objU = i0Var2.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(17);
                            i0Var2.t0(objU);
                        }
                        Function1 function19 = (Function1) objU;
                        i0Var2.s(false);
                        int i21113 = i15 >> 3;
                        int i21114 = i15 >> 6;
                        b1 b1VarB17 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                        switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 30:
                            case 33:
                            case 34:
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                                String upperCase17 = str.toUpperCase(Locale.ROOT);
                                upperCase17.getClass();
                                str2 = upperCase17;
                                break;
                            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            case 28:
                            case 29:
                            case 31:
                            case 32:
                            default:
                                str2 = str;
                                break;
                        }
                        i0Var = i0Var2;
                        q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function19, P(b1VarB17, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i21114 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i21113 & 7168) | ((i15 >> 9) & 458752), 22012);
                        z3 = true;
                        z4 = true;
                        qVar2 = qVar3;
                        jVar4 = jVar3;
                        i18 = i17;
                        i19 = i16;
                        function2 = function19;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i6 |= 1572864;
                i13 = i3;
                i15 = i6 | 918552576;
                if ((306783379 & i15) == 306783378) {
                    if (i20 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i8;
                    }
                    if (i10 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i12 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i13;
                    }
                    i0Var2.j0(1849434622);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(17);
                        i0Var2.t0(objU);
                    }
                    Function1 function110 = (Function1) objU;
                    i0Var2.s(false);
                    int i21115 = i15 >> 3;
                    int i21116 = i15 >> 6;
                    b1 b1VarB18 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                    switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 30:
                        case 33:
                        case 34:
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                            String upperCase18 = str.toUpperCase(Locale.ROOT);
                            upperCase18.getClass();
                            str2 = upperCase18;
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 31:
                        case 32:
                        default:
                            str2 = str;
                            break;
                    }
                    i0Var = i0Var2;
                    q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function110, P(b1VarB18, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i21116 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i21115 & 7168) | ((i15 >> 9) & 458752), 22012);
                    z3 = true;
                    z4 = true;
                    qVar2 = qVar3;
                    jVar4 = jVar3;
                    i18 = i17;
                    i19 = i16;
                    function2 = function110;
                } else {
                    if (i20 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i8;
                    }
                    if (i10 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i12 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i13;
                    }
                    i0Var2.j0(1849434622);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(17);
                        i0Var2.t0(objU);
                    }
                    Function1 function111 = (Function1) objU;
                    i0Var2.s(false);
                    int i21117 = i15 >> 3;
                    int i21118 = i15 >> 6;
                    b1 b1VarB19 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                    switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 30:
                        case 33:
                        case 34:
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                            String upperCase19 = str.toUpperCase(Locale.ROOT);
                            upperCase19.getClass();
                            str2 = upperCase19;
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 31:
                        case 32:
                        default:
                            str2 = str;
                            break;
                    }
                    i0Var = i0Var2;
                    q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function111, P(b1VarB19, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i21118 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i21117 & 7168) | ((i15 >> 9) & 458752), 22012);
                    z3 = true;
                    z4 = true;
                    qVar2 = qVar3;
                    jVar4 = jVar3;
                    i18 = i17;
                    i19 = i16;
                    function2 = function111;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i6 |= 196608;
            jVar2 = jVar;
            i12 = i5 & 64;
            if (i12 != 0) {
                if ((1572864 & i4) == 0) {
                    i13 = i3;
                    if (i0Var2.e(i13)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i6 | 918552576;
                if ((306783379 & i15) == 306783378) {
                    if (i20 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i8;
                    }
                    if (i10 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i12 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i13;
                    }
                    i0Var2.j0(1849434622);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(17);
                        i0Var2.t0(objU);
                    }
                    Function1 function112 = (Function1) objU;
                    i0Var2.s(false);
                    int i21119 = i15 >> 3;
                    int i211110 = i15 >> 6;
                    b1 b1VarB110 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                    switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 30:
                        case 33:
                        case 34:
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                            String upperCase110 = str.toUpperCase(Locale.ROOT);
                            upperCase110.getClass();
                            str2 = upperCase110;
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 31:
                        case 32:
                        default:
                            str2 = str;
                            break;
                    }
                    i0Var = i0Var2;
                    q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function112, P(b1VarB110, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i211110 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i21119 & 7168) | ((i15 >> 9) & 458752), 22012);
                    z3 = true;
                    z4 = true;
                    qVar2 = qVar3;
                    jVar4 = jVar3;
                    i18 = i17;
                    i19 = i16;
                    function2 = function112;
                } else {
                    if (i20 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i8;
                    }
                    if (i10 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i12 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i13;
                    }
                    i0Var2.j0(1849434622);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(17);
                        i0Var2.t0(objU);
                    }
                    Function1 function113 = (Function1) objU;
                    i0Var2.s(false);
                    int i211111 = i15 >> 3;
                    int i211112 = i15 >> 6;
                    b1 b1VarB111 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                    switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 30:
                        case 33:
                        case 34:
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                            String upperCase111 = str.toUpperCase(Locale.ROOT);
                            upperCase111.getClass();
                            str2 = upperCase111;
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 31:
                        case 32:
                        default:
                            str2 = str;
                            break;
                    }
                    i0Var = i0Var2;
                    q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function113, P(b1VarB111, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i211112 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i211111 & 7168) | ((i15 >> 9) & 458752), 22012);
                    z3 = true;
                    z4 = true;
                    qVar2 = qVar3;
                    jVar4 = jVar3;
                    i18 = i17;
                    i19 = i16;
                    function2 = function113;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i6 |= 1572864;
            i13 = i3;
            i15 = i6 | 918552576;
            if ((306783379 & i15) == 306783378) {
                if (i20 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    i16 = Integer.MAX_VALUE;
                } else {
                    i16 = i8;
                }
                if (i10 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i12 != 0) {
                    i17 = 1;
                } else {
                    i17 = i13;
                }
                i0Var2.j0(1849434622);
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.analytics.newrelic.h(17);
                    i0Var2.t0(objU);
                }
                Function1 function114 = (Function1) objU;
                i0Var2.s(false);
                int i211113 = i15 >> 3;
                int i211114 = i15 >> 6;
                b1 b1VarB112 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 30:
                    case 33:
                    case 34:
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                        String upperCase112 = str.toUpperCase(Locale.ROOT);
                        upperCase112.getClass();
                        str2 = upperCase112;
                        break;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    case 28:
                    case 29:
                    case 31:
                    case 32:
                    default:
                        str2 = str;
                        break;
                }
                i0Var = i0Var2;
                q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function114, P(b1VarB112, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i211114 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i211113 & 7168) | ((i15 >> 9) & 458752), 22012);
                z3 = true;
                z4 = true;
                qVar2 = qVar3;
                jVar4 = jVar3;
                i18 = i17;
                i19 = i16;
                function2 = function114;
            } else {
                if (i20 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    i16 = Integer.MAX_VALUE;
                } else {
                    i16 = i8;
                }
                if (i10 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i12 != 0) {
                    i17 = 1;
                } else {
                    i17 = i13;
                }
                i0Var2.j0(1849434622);
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.analytics.newrelic.h(17);
                    i0Var2.t0(objU);
                }
                Function1 function115 = (Function1) objU;
                i0Var2.s(false);
                int i211115 = i15 >> 3;
                int i211116 = i15 >> 6;
                b1 b1VarB113 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 30:
                    case 33:
                    case 34:
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                        String upperCase113 = str.toUpperCase(Locale.ROOT);
                        upperCase113.getClass();
                        str2 = upperCase113;
                        break;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    case 28:
                    case 29:
                    case 31:
                    case 32:
                    default:
                        str2 = str;
                        break;
                }
                i0Var = i0Var2;
                q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function115, P(b1VarB113, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i211116 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i211115 & 7168) | ((i15 >> 9) & 458752), 22012);
                z3 = true;
                z4 = true;
                qVar2 = qVar3;
                jVar4 = jVar3;
                i18 = i17;
                i19 = i16;
                function2 = function115;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i6 |= 24576;
        i8 = i2;
        i10 = i5 & 32;
        if (i10 != 0) {
            if ((196608 & i4) == 0) {
                jVar2 = jVar;
                if (i0Var2.g(jVar2)) {
                    i11 = 131072;
                } else {
                    i11 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i6 |= i11;
            }
            i12 = i5 & 64;
            if (i12 != 0) {
                if ((1572864 & i4) == 0) {
                    i13 = i3;
                    if (i0Var2.e(i13)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i6 | 918552576;
                if ((306783379 & i15) == 306783378) {
                    if (i20 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i8;
                    }
                    if (i10 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i12 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i13;
                    }
                    i0Var2.j0(1849434622);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(17);
                        i0Var2.t0(objU);
                    }
                    Function1 function116 = (Function1) objU;
                    i0Var2.s(false);
                    int i211117 = i15 >> 3;
                    int i211118 = i15 >> 6;
                    b1 b1VarB114 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                    switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 30:
                        case 33:
                        case 34:
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                            String upperCase114 = str.toUpperCase(Locale.ROOT);
                            upperCase114.getClass();
                            str2 = upperCase114;
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 31:
                        case 32:
                        default:
                            str2 = str;
                            break;
                    }
                    i0Var = i0Var2;
                    q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function116, P(b1VarB114, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i211118 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i211117 & 7168) | ((i15 >> 9) & 458752), 22012);
                    z3 = true;
                    z4 = true;
                    qVar2 = qVar3;
                    jVar4 = jVar3;
                    i18 = i17;
                    i19 = i16;
                    function2 = function116;
                } else {
                    if (i20 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i8;
                    }
                    if (i10 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar2;
                    }
                    if (i12 != 0) {
                        i17 = 1;
                    } else {
                        i17 = i13;
                    }
                    i0Var2.j0(1849434622);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(17);
                        i0Var2.t0(objU);
                    }
                    Function1 function117 = (Function1) objU;
                    i0Var2.s(false);
                    int i211119 = i15 >> 3;
                    int i2111110 = i15 >> 6;
                    b1 b1VarB115 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                    switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 30:
                        case 33:
                        case 34:
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                            String upperCase115 = str.toUpperCase(Locale.ROOT);
                            upperCase115.getClass();
                            str2 = upperCase115;
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 31:
                        case 32:
                        default:
                            str2 = str;
                            break;
                    }
                    i0Var = i0Var2;
                    q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function117, P(b1VarB115, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i2111110 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i211119 & 7168) | ((i15 >> 9) & 458752), 22012);
                    z3 = true;
                    z4 = true;
                    qVar2 = qVar3;
                    jVar4 = jVar3;
                    i18 = i17;
                    i19 = i16;
                    function2 = function117;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i6 |= 1572864;
            i13 = i3;
            i15 = i6 | 918552576;
            if ((306783379 & i15) == 306783378) {
                if (i20 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    i16 = Integer.MAX_VALUE;
                } else {
                    i16 = i8;
                }
                if (i10 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i12 != 0) {
                    i17 = 1;
                } else {
                    i17 = i13;
                }
                i0Var2.j0(1849434622);
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.analytics.newrelic.h(17);
                    i0Var2.t0(objU);
                }
                Function1 function118 = (Function1) objU;
                i0Var2.s(false);
                int i2111111 = i15 >> 3;
                int i2111112 = i15 >> 6;
                b1 b1VarB116 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 30:
                    case 33:
                    case 34:
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                        String upperCase116 = str.toUpperCase(Locale.ROOT);
                        upperCase116.getClass();
                        str2 = upperCase116;
                        break;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    case 28:
                    case 29:
                    case 31:
                    case 32:
                    default:
                        str2 = str;
                        break;
                }
                i0Var = i0Var2;
                q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function118, P(b1VarB116, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i2111112 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i2111111 & 7168) | ((i15 >> 9) & 458752), 22012);
                z3 = true;
                z4 = true;
                qVar2 = qVar3;
                jVar4 = jVar3;
                i18 = i17;
                i19 = i16;
                function2 = function118;
            } else {
                if (i20 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    i16 = Integer.MAX_VALUE;
                } else {
                    i16 = i8;
                }
                if (i10 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i12 != 0) {
                    i17 = 1;
                } else {
                    i17 = i13;
                }
                i0Var2.j0(1849434622);
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.analytics.newrelic.h(17);
                    i0Var2.t0(objU);
                }
                Function1 function119 = (Function1) objU;
                i0Var2.s(false);
                int i2111113 = i15 >> 3;
                int i2111114 = i15 >> 6;
                b1 b1VarB117 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 30:
                    case 33:
                    case 34:
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                        String upperCase117 = str.toUpperCase(Locale.ROOT);
                        upperCase117.getClass();
                        str2 = upperCase117;
                        break;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    case 28:
                    case 29:
                    case 31:
                    case 32:
                    default:
                        str2 = str;
                        break;
                }
                i0Var = i0Var2;
                q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function119, P(b1VarB117, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i2111114 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i2111113 & 7168) | ((i15 >> 9) & 458752), 22012);
                z3 = true;
                z4 = true;
                qVar2 = qVar3;
                jVar4 = jVar3;
                i18 = i17;
                i19 = i16;
                function2 = function119;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i6 |= 196608;
        jVar2 = jVar;
        i12 = i5 & 64;
        if (i12 != 0) {
            if ((1572864 & i4) == 0) {
                i13 = i3;
                if (i0Var2.e(i13)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i6 | 918552576;
            if ((306783379 & i15) == 306783378) {
                if (i20 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    i16 = Integer.MAX_VALUE;
                } else {
                    i16 = i8;
                }
                if (i10 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i12 != 0) {
                    i17 = 1;
                } else {
                    i17 = i13;
                }
                i0Var2.j0(1849434622);
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.analytics.newrelic.h(17);
                    i0Var2.t0(objU);
                }
                Function1 function1110 = (Function1) objU;
                i0Var2.s(false);
                int i2111115 = i15 >> 3;
                int i2111116 = i15 >> 6;
                b1 b1VarB118 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 30:
                    case 33:
                    case 34:
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                        String upperCase118 = str.toUpperCase(Locale.ROOT);
                        upperCase118.getClass();
                        str2 = upperCase118;
                        break;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    case 28:
                    case 29:
                    case 31:
                    case 32:
                    default:
                        str2 = str;
                        break;
                }
                i0Var = i0Var2;
                q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function1110, P(b1VarB118, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i2111116 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i2111115 & 7168) | ((i15 >> 9) & 458752), 22012);
                z3 = true;
                z4 = true;
                qVar2 = qVar3;
                jVar4 = jVar3;
                i18 = i17;
                i19 = i16;
                function2 = function1110;
            } else {
                if (i20 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    i16 = Integer.MAX_VALUE;
                } else {
                    i16 = i8;
                }
                if (i10 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar2;
                }
                if (i12 != 0) {
                    i17 = 1;
                } else {
                    i17 = i13;
                }
                i0Var2.j0(1849434622);
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.analytics.newrelic.h(17);
                    i0Var2.t0(objU);
                }
                Function1 function1111 = (Function1) objU;
                i0Var2.s(false);
                int i2111117 = i15 >> 3;
                int i2111118 = i15 >> 6;
                b1 b1VarB119 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
                switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 30:
                    case 33:
                    case 34:
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                        String upperCase119 = str.toUpperCase(Locale.ROOT);
                        upperCase119.getClass();
                        str2 = upperCase119;
                        break;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    case 28:
                    case 29:
                    case 31:
                    case 32:
                    default:
                        str2 = str;
                        break;
                }
                i0Var = i0Var2;
                q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function1111, P(b1VarB119, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i2111118 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i2111117 & 7168) | ((i15 >> 9) & 458752), 22012);
                z3 = true;
                z4 = true;
                qVar2 = qVar3;
                jVar4 = jVar3;
                i18 = i17;
                i19 = i16;
                function2 = function1111;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i6 |= 1572864;
        i13 = i3;
        i15 = i6 | 918552576;
        if ((306783379 & i15) == 306783378) {
            if (i20 != 0) {
                qVar3 = androidx.compose.ui.n.b;
            } else {
                qVar3 = qVar2;
            }
            if (i7 != 0) {
                i16 = Integer.MAX_VALUE;
            } else {
                i16 = i8;
            }
            if (i10 != 0) {
                jVar3 = null;
            } else {
                jVar3 = jVar2;
            }
            if (i12 != 0) {
                i17 = 1;
            } else {
                i17 = i13;
            }
            i0Var2.j0(1849434622);
            objU = i0Var2.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.analytics.newrelic.h(17);
                i0Var2.t0(objU);
            }
            Function1 function1112 = (Function1) objU;
            i0Var2.s(false);
            int i2111119 = i15 >> 3;
            int i21111110 = i15 >> 6;
            b1 b1VarB1110 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
            switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                case 23:
                case 24:
                case 25:
                case 26:
                case 30:
                case 33:
                case 34:
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                    String upperCase1110 = str.toUpperCase(Locale.ROOT);
                    upperCase1110.getClass();
                    str2 = upperCase1110;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                case 28:
                case 29:
                case 31:
                case 32:
                default:
                    str2 = str;
                    break;
            }
            i0Var = i0Var2;
            q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function1112, P(b1VarB1110, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i21111110 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i2111119 & 7168) | ((i15 >> 9) & 458752), 22012);
            z3 = true;
            z4 = true;
            qVar2 = qVar3;
            jVar4 = jVar3;
            i18 = i17;
            i19 = i16;
            function2 = function1112;
        } else {
            if (i20 != 0) {
                qVar3 = androidx.compose.ui.n.b;
            } else {
                qVar3 = qVar2;
            }
            if (i7 != 0) {
                i16 = Integer.MAX_VALUE;
            } else {
                i16 = i8;
            }
            if (i10 != 0) {
                jVar3 = null;
            } else {
                jVar3 = jVar2;
            }
            if (i12 != 0) {
                i17 = 1;
            } else {
                i17 = i13;
            }
            i0Var2.j0(1849434622);
            objU = i0Var2.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.analytics.newrelic.h(17);
                i0Var2.t0(objU);
            }
            Function1 function1113 = (Function1) objU;
            i0Var2.s(false);
            int i21111111 = i15 >> 3;
            int i21111112 = i15 >> 6;
            b1 b1VarB1111 = b1.b(androidx.compose.ui.text.android.k.g(textStyle, i0Var2), androidx.compose.ui.text.android.k.e(textColor, i0Var2), 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252926);
            switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
                case 23:
                case 24:
                case 25:
                case 26:
                case 30:
                case 33:
                case 34:
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                    String upperCase1111 = str.toUpperCase(Locale.ROOT);
                    upperCase1111.getClass();
                    str2 = upperCase1111;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                case 28:
                case 29:
                case 31:
                case 32:
                default:
                    str2 = str;
                    break;
            }
            i0Var = i0Var2;
            q5.b(str2, qVar3, 0L, 0L, null, null, 0L, null, jVar3, 0L, i17, false, i16, 0, function1113, P(b1VarB1111, true, false, i0Var2, ((i15 >> 18) & 112) | 384), i0Var, (i21111112 & 112) | ((i15 << 12) & 1879048192), ((i15 >> 15) & 112) | (i21111111 & 7168) | ((i15 >> 9) & 458752), 22012);
            z3 = true;
            z4 = true;
            qVar2 = qVar3;
            jVar4 = jVar3;
            i18 = i17;
            i19 = i16;
            function2 = function1113;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    x.f(str, textStyle, textColor, qVar2, i19, jVar4, i18, z3, function2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final BackoffPolicy f0(int i2) {
        if (i2 == 0) {
            return BackoffPolicy.EXPONENTIAL;
        }
        if (i2 == 1) {
            return BackoffPolicy.LINEAR;
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.j(i2, "Could not convert ", " to BackoffPolicy"));
        return null;
    }

    public static void f1(int i2, Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i2 - 4);
        parcel.writeInt(iDataPosition - i2);
        parcel.setDataPosition(iDataPosition);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0131  */
    /* JADX WARN: Code duplicated, block: B:102:0x0135  */
    /* JADX WARN: Code duplicated, block: B:104:0x013f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0142  */
    /* JADX WARN: Code duplicated, block: B:107:0x0147  */
    /* JADX WARN: Code duplicated, block: B:110:0x0151  */
    /* JADX WARN: Code duplicated, block: B:112:0x0158  */
    /* JADX WARN: Code duplicated, block: B:114:0x015c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0166  */
    /* JADX WARN: Code duplicated, block: B:117:0x0169  */
    /* JADX WARN: Code duplicated, block: B:119:0x016e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0177  */
    /* JADX WARN: Code duplicated, block: B:124:0x017c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0180  */
    /* JADX WARN: Code duplicated, block: B:128:0x0188  */
    /* JADX WARN: Code duplicated, block: B:129:0x018b  */
    /* JADX WARN: Code duplicated, block: B:133:0x019b  */
    /* JADX WARN: Code duplicated, block: B:139:0x01bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01be  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:151:0x01da  */
    /* JADX WARN: Code duplicated, block: B:152:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:162:0x0209  */
    /* JADX WARN: Code duplicated, block: B:164:0x020d  */
    /* JADX WARN: Code duplicated, block: B:165:0x020f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0213  */
    /* JADX WARN: Code duplicated, block: B:168:0x0216  */
    /* JADX WARN: Code duplicated, block: B:171:0x021b  */
    /* JADX WARN: Code duplicated, block: B:173:0x021f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0224  */
    /* JADX WARN: Code duplicated, block: B:177:0x0234  */
    /* JADX WARN: Code duplicated, block: B:178:0x0237  */
    /* JADX WARN: Code duplicated, block: B:180:0x023b  */
    /* JADX WARN: Code duplicated, block: B:181:0x023e  */
    /* JADX WARN: Code duplicated, block: B:183:0x0242  */
    /* JADX WARN: Code duplicated, block: B:184:0x0249  */
    /* JADX WARN: Code duplicated, block: B:186:0x024d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0293  */
    /* JADX WARN: Code duplicated, block: B:189:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:191:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:194:0x02d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x02db  */
    /* JADX WARN: Code duplicated, block: B:201:0x0312  */
    /* JADX WARN: Code duplicated, block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00df  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:84:0x0100  */
    /* JADX WARN: Code duplicated, block: B:88:0x010a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0111  */
    /* JADX WARN: Code duplicated, block: B:92:0x0115  */
    /* JADX WARN: Code duplicated, block: B:94:0x011f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0122  */
    /* JADX WARN: Code duplicated, block: B:99:0x012a  */
    public static final void g(final String str, final TextStyleV2 textStyleV2, final TextColor textColor, androidx.compose.ui.q qVar, int i2, androidx.compose.ui.text.style.j jVar, int i3, boolean z, Function1 function1, boolean z2, in.swiggy.android.dls.textview.u uVar, androidx.compose.ui.graphics.a0 a0Var, androidx.compose.ui.text.style.k kVar, androidx.compose.runtime.m mVar, final int i4, final int i5, final int i6) {
        int i7;
        androidx.compose.ui.q qVar2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z3;
        int i17;
        int i18;
        Function1 function2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        androidx.compose.ui.q qVar3;
        int i30;
        androidx.compose.ui.text.style.j jVar2;
        int i31;
        boolean z4;
        Function1 function3;
        boolean z5;
        in.swiggy.android.dls.textview.u uVar2;
        androidx.compose.ui.graphics.a0 a0Var2;
        androidx.compose.ui.text.style.k kVar2;
        boolean z6;
        boolean z7;
        String strM0;
        long jE;
        final androidx.compose.ui.graphics.a0 a0Var3;
        final boolean z8;
        final in.swiggy.android.dls.textview.u uVar3;
        final androidx.compose.ui.q qVar4;
        final int i32;
        final boolean z9;
        final androidx.compose.ui.text.style.k kVar3;
        final androidx.compose.ui.text.style.j jVar3;
        final int i33;
        final Function1 function4;
        Object objU;
        y1 y1VarW;
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-414333054);
        if ((i4 & 6) == 0) {
            i7 = (i0Var.g(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= i0Var.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i7 |= i0Var.e(textColor.ordinal()) ? 256 : 128;
        }
        int i34 = i6 & 8;
        if (i34 == 0) {
            if ((i4 & 3072) == 0) {
                qVar2 = qVar;
                i7 |= i0Var.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            i8 = i6 & 16;
            if (i8 != 0) {
                if ((i4 & 24576) == 0) {
                    i9 = i2;
                    if (i0Var.e(i9)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i7 |= i10;
                }
                i11 = i6 & 32;
                if (i11 != 0) {
                    i7 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (i0Var.g(jVar)) {
                        i12 = 131072;
                    } else {
                        i12 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i7 |= i12;
                }
                i13 = i6 & 64;
                if (i13 != 0) {
                    i7 |= 1572864;
                    i14 = i3;
                } else {
                    i14 = i3;
                    if ((i4 & 1572864) == 0) {
                        if (i0Var.e(i14)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i7 |= i15;
                    }
                }
                i16 = i6 & 128;
                if (i16 != 0) {
                    i7 |= 12582912;
                    z3 = z;
                } else {
                    z3 = z;
                    if ((i4 & 12582912) == 0) {
                        if (i0Var.h(z3)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i7 |= i17;
                    }
                }
                i18 = i6 & 256;
                if (i18 != 0) {
                    i7 |= 100663296;
                    function2 = function1;
                } else {
                    function2 = function1;
                    if ((i4 & 100663296) == 0) {
                        if (i0Var.i(function2)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i7 |= i19;
                    }
                }
                i20 = i6 & 512;
                if (i20 != 0) {
                    if ((i4 & 805306368) == 0) {
                        if (i0Var.h(z2)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i7 |= i21;
                    }
                    i22 = i6 & 1024;
                    if (i22 != 0) {
                        i23 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if (i0Var.g(uVar)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i5 | i24;
                    } else {
                        i23 = i5;
                    }
                    i25 = i6 & Barcode.FORMAT_PDF417;
                    if (i25 != 0) {
                        i23 |= 48;
                    } else if ((i5 & 48) != 0) {
                        if (i0Var.g(a0Var)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                    i27 = i23;
                    i28 = i6 & 4096;
                    if (i28 != 0) {
                        if ((i5 & 384) == 0) {
                            if (i0Var.g(kVar)) {
                                i29 = 256;
                            } else {
                                i29 = 128;
                            }
                            i27 |= i29;
                        }
                        if ((i7 & 306783379) != 306783378 && (i27 & 147) == 146 && i0Var.I()) {
                            i0Var.c0();
                            jVar3 = jVar;
                            z8 = z2;
                            a0Var3 = a0Var;
                            z9 = z3;
                            i32 = i9;
                            kVar3 = kVar;
                            function4 = function2;
                            i33 = i14;
                            qVar4 = qVar2;
                            uVar3 = uVar;
                        } else {
                            if (i34 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar2;
                            }
                            if (i8 != 0) {
                                i30 = Integer.MAX_VALUE;
                            } else {
                                i30 = i9;
                            }
                            if (i11 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i13 != 0) {
                                i31 = 1;
                            } else {
                                i31 = i14;
                            }
                            if (i16 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if (i18 != 0) {
                                i0Var.j0(1849434622);
                                objU = i0Var.U();
                                if (objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new in.swiggy.android.analytics.newrelic.h(16);
                                    i0Var.t0(objU);
                                }
                                i0Var.s(false);
                                function3 = (Function1) objU;
                            } else {
                                function3 = function2;
                            }
                            if (i20 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                            if (i22 != 0) {
                                uVar2 = null;
                            } else {
                                uVar2 = uVar;
                            }
                            a0Var2 = i25 == 0 ? a0Var : null;
                            if (i28 != 0) {
                                kVar2 = androidx.compose.ui.text.style.k.b;
                            } else {
                                kVar2 = kVar;
                            }
                            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                z7 = false;
                            } else {
                                z7 = z5;
                            }
                            if (z6) {
                                strM0 = M0(str, textStyleV2);
                            } else {
                                strM0 = str;
                            }
                            if (uVar2 != null) {
                                i0Var.j0(340907927);
                                k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                                i0Var.s(false);
                            } else {
                                boolean z10 = z7;
                                i0Var.j0(341221771);
                                b1 b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                                i0Var.j0(1257935617);
                                if (a0Var2 == null) {
                                    jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                                } else {
                                    jE = a0Var2.f7017a;
                                }
                                long j2 = jE;
                                i0Var.s(false);
                                e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF, j2, 0L, null, null, 0L, 0, 0L, new h0(z10), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                                i0Var.s(false);
                            }
                            a0Var3 = a0Var2;
                            z8 = z5;
                            uVar3 = uVar2;
                            qVar4 = qVar3;
                            i32 = i30;
                            z9 = z4;
                            kVar3 = kVar2;
                            jVar3 = jVar2;
                            i33 = i31;
                            function4 = function3;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(i4 | 1);
                                    int iT2 = androidx.compose.runtime.j.t(i5);
                                    x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i27 |= 384;
                    if ((i7 & 306783379) != 306783378) {
                        if (i34 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i8 != 0) {
                            i30 = Integer.MAX_VALUE;
                        } else {
                            i30 = i9;
                        }
                        if (i11 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i13 != 0) {
                            i31 = 1;
                        } else {
                            i31 = i14;
                        }
                        if (i16 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i18 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.analytics.newrelic.h(16);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i22 != 0) {
                            uVar2 = null;
                        } else {
                            uVar2 = uVar;
                        }
                        if (i25 == 0) {
                        }
                        if (i28 != 0) {
                            kVar2 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar2 = kVar;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = z5;
                        }
                        if (z6) {
                            strM0 = M0(str, textStyleV2);
                        } else {
                            strM0 = str;
                        }
                        if (uVar2 != null) {
                            i0Var.j0(340907927);
                            k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                            i0Var.s(false);
                        } else {
                            boolean z11 = z7;
                            i0Var.j0(341221771);
                            b1 b1VarF2 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            i0Var.j0(1257935617);
                            if (a0Var2 == null) {
                                jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                            } else {
                                jE = a0Var2.f7017a;
                            }
                            long j3 = jE;
                            i0Var.s(false);
                            e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF2, j3, 0L, null, null, 0L, 0, 0L, new h0(z11), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                            i0Var.s(false);
                        }
                        a0Var3 = a0Var2;
                        z8 = z5;
                        uVar3 = uVar2;
                        qVar4 = qVar3;
                        i32 = i30;
                        z9 = z4;
                        kVar3 = kVar2;
                        jVar3 = jVar2;
                        i33 = i31;
                        function4 = function3;
                    } else {
                        if (i34 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i8 != 0) {
                            i30 = Integer.MAX_VALUE;
                        } else {
                            i30 = i9;
                        }
                        if (i11 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i13 != 0) {
                            i31 = 1;
                        } else {
                            i31 = i14;
                        }
                        if (i16 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i18 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.analytics.newrelic.h(16);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i22 != 0) {
                            uVar2 = null;
                        } else {
                            uVar2 = uVar;
                        }
                        if (i25 == 0) {
                        }
                        if (i28 != 0) {
                            kVar2 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar2 = kVar;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = z5;
                        }
                        if (z6) {
                            strM0 = M0(str, textStyleV2);
                        } else {
                            strM0 = str;
                        }
                        if (uVar2 != null) {
                            i0Var.j0(340907927);
                            k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                            i0Var.s(false);
                        } else {
                            boolean z12 = z7;
                            i0Var.j0(341221771);
                            b1 b1VarF3 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            i0Var.j0(1257935617);
                            if (a0Var2 == null) {
                                jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                            } else {
                                jE = a0Var2.f7017a;
                            }
                            long j4 = jE;
                            i0Var.s(false);
                            e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF3, j4, 0L, null, null, 0L, 0, 0L, new h0(z12), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                            i0Var.s(false);
                        }
                        a0Var3 = a0Var2;
                        z8 = z5;
                        uVar3 = uVar2;
                        qVar4 = qVar3;
                        i32 = i30;
                        z9 = z4;
                        kVar3 = kVar2;
                        jVar3 = jVar2;
                        i33 = i31;
                        function4 = function3;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i4 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i5);
                                x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i7 |= 805306368;
                i22 = i6 & 1024;
                if (i22 != 0) {
                    i23 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (i0Var.g(uVar)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i5 | i24;
                } else {
                    i23 = i5;
                }
                i25 = i6 & Barcode.FORMAT_PDF417;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i5 & 48) != 0) {
                    if (i0Var.g(a0Var)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i6 & 4096;
                if (i28 != 0) {
                    if ((i5 & 384) == 0) {
                        if (i0Var.g(kVar)) {
                            i29 = 256;
                        } else {
                            i29 = 128;
                        }
                        i27 |= i29;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        if (i34 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i8 != 0) {
                            i30 = Integer.MAX_VALUE;
                        } else {
                            i30 = i9;
                        }
                        if (i11 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i13 != 0) {
                            i31 = 1;
                        } else {
                            i31 = i14;
                        }
                        if (i16 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i18 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.analytics.newrelic.h(16);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i22 != 0) {
                            uVar2 = null;
                        } else {
                            uVar2 = uVar;
                        }
                        if (i25 == 0) {
                        }
                        if (i28 != 0) {
                            kVar2 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar2 = kVar;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = z5;
                        }
                        if (z6) {
                            strM0 = M0(str, textStyleV2);
                        } else {
                            strM0 = str;
                        }
                        if (uVar2 != null) {
                            i0Var.j0(340907927);
                            k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                            i0Var.s(false);
                        } else {
                            boolean z13 = z7;
                            i0Var.j0(341221771);
                            b1 b1VarF4 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            i0Var.j0(1257935617);
                            if (a0Var2 == null) {
                                jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                            } else {
                                jE = a0Var2.f7017a;
                            }
                            long j5 = jE;
                            i0Var.s(false);
                            e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF4, j5, 0L, null, null, 0L, 0, 0L, new h0(z13), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                            i0Var.s(false);
                        }
                        a0Var3 = a0Var2;
                        z8 = z5;
                        uVar3 = uVar2;
                        qVar4 = qVar3;
                        i32 = i30;
                        z9 = z4;
                        kVar3 = kVar2;
                        jVar3 = jVar2;
                        i33 = i31;
                        function4 = function3;
                    } else {
                        if (i34 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i8 != 0) {
                            i30 = Integer.MAX_VALUE;
                        } else {
                            i30 = i9;
                        }
                        if (i11 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i13 != 0) {
                            i31 = 1;
                        } else {
                            i31 = i14;
                        }
                        if (i16 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i18 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.analytics.newrelic.h(16);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i22 != 0) {
                            uVar2 = null;
                        } else {
                            uVar2 = uVar;
                        }
                        if (i25 == 0) {
                        }
                        if (i28 != 0) {
                            kVar2 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar2 = kVar;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = z5;
                        }
                        if (z6) {
                            strM0 = M0(str, textStyleV2);
                        } else {
                            strM0 = str;
                        }
                        if (uVar2 != null) {
                            i0Var.j0(340907927);
                            k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                            i0Var.s(false);
                        } else {
                            boolean z14 = z7;
                            i0Var.j0(341221771);
                            b1 b1VarF5 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            i0Var.j0(1257935617);
                            if (a0Var2 == null) {
                                jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                            } else {
                                jE = a0Var2.f7017a;
                            }
                            long j6 = jE;
                            i0Var.s(false);
                            e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF5, j6, 0L, null, null, 0L, 0, 0L, new h0(z14), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                            i0Var.s(false);
                        }
                        a0Var3 = a0Var2;
                        z8 = z5;
                        uVar3 = uVar2;
                        qVar4 = qVar3;
                        i32 = i30;
                        z9 = z4;
                        kVar3 = kVar2;
                        jVar3 = jVar2;
                        i33 = i31;
                        function4 = function3;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i4 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i5);
                                x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i27 |= 384;
                if ((i7 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i8 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i9;
                    }
                    if (i11 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i13 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i14;
                    }
                    if (i16 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i18 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(16);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i22 != 0) {
                        uVar2 = null;
                    } else {
                        uVar2 = uVar;
                    }
                    if (i25 == 0) {
                    }
                    if (i28 != 0) {
                        kVar2 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar2 = kVar;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    if (z6) {
                        strM0 = M0(str, textStyleV2);
                    } else {
                        strM0 = str;
                    }
                    if (uVar2 != null) {
                        i0Var.j0(340907927);
                        k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                        i0Var.s(false);
                    } else {
                        boolean z15 = z7;
                        i0Var.j0(341221771);
                        b1 b1VarF6 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        i0Var.j0(1257935617);
                        if (a0Var2 == null) {
                            jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                        } else {
                            jE = a0Var2.f7017a;
                        }
                        long j7 = jE;
                        i0Var.s(false);
                        e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF6, j7, 0L, null, null, 0L, 0, 0L, new h0(z15), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                        i0Var.s(false);
                    }
                    a0Var3 = a0Var2;
                    z8 = z5;
                    uVar3 = uVar2;
                    qVar4 = qVar3;
                    i32 = i30;
                    z9 = z4;
                    kVar3 = kVar2;
                    jVar3 = jVar2;
                    i33 = i31;
                    function4 = function3;
                } else {
                    if (i34 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i8 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i9;
                    }
                    if (i11 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i13 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i14;
                    }
                    if (i16 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i18 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(16);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i22 != 0) {
                        uVar2 = null;
                    } else {
                        uVar2 = uVar;
                    }
                    if (i25 == 0) {
                    }
                    if (i28 != 0) {
                        kVar2 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar2 = kVar;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    if (z6) {
                        strM0 = M0(str, textStyleV2);
                    } else {
                        strM0 = str;
                    }
                    if (uVar2 != null) {
                        i0Var.j0(340907927);
                        k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                        i0Var.s(false);
                    } else {
                        boolean z16 = z7;
                        i0Var.j0(341221771);
                        b1 b1VarF7 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        i0Var.j0(1257935617);
                        if (a0Var2 == null) {
                            jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                        } else {
                            jE = a0Var2.f7017a;
                        }
                        long j8 = jE;
                        i0Var.s(false);
                        e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF7, j8, 0L, null, null, 0L, 0, 0L, new h0(z16), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                        i0Var.s(false);
                    }
                    a0Var3 = a0Var2;
                    z8 = z5;
                    uVar3 = uVar2;
                    qVar4 = qVar3;
                    i32 = i30;
                    z9 = z4;
                    kVar3 = kVar2;
                    jVar3 = jVar2;
                    i33 = i31;
                    function4 = function3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i4 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i5);
                            x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 24576;
            i9 = i2;
            i11 = i6 & 32;
            if (i11 != 0) {
                i7 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (i0Var.g(jVar)) {
                    i12 = 131072;
                } else {
                    i12 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i7 |= i12;
            }
            i13 = i6 & 64;
            if (i13 != 0) {
                i7 |= 1572864;
                i14 = i3;
            } else {
                i14 = i3;
                if ((i4 & 1572864) == 0) {
                    if (i0Var.e(i14)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i7 |= i15;
                }
            }
            i16 = i6 & 128;
            if (i16 != 0) {
                i7 |= 12582912;
                z3 = z;
            } else {
                z3 = z;
                if ((i4 & 12582912) == 0) {
                    if (i0Var.h(z3)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i7 |= i17;
                }
            }
            i18 = i6 & 256;
            if (i18 != 0) {
                i7 |= 100663296;
                function2 = function1;
            } else {
                function2 = function1;
                if ((i4 & 100663296) == 0) {
                    if (i0Var.i(function2)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i7 |= i19;
                }
            }
            i20 = i6 & 512;
            if (i20 != 0) {
                if ((i4 & 805306368) == 0) {
                    if (i0Var.h(z2)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i7 |= i21;
                }
                i22 = i6 & 1024;
                if (i22 != 0) {
                    i23 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (i0Var.g(uVar)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i5 | i24;
                } else {
                    i23 = i5;
                }
                i25 = i6 & Barcode.FORMAT_PDF417;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i5 & 48) != 0) {
                    if (i0Var.g(a0Var)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i6 & 4096;
                if (i28 != 0) {
                    if ((i5 & 384) == 0) {
                        if (i0Var.g(kVar)) {
                            i29 = 256;
                        } else {
                            i29 = 128;
                        }
                        i27 |= i29;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        if (i34 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i8 != 0) {
                            i30 = Integer.MAX_VALUE;
                        } else {
                            i30 = i9;
                        }
                        if (i11 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i13 != 0) {
                            i31 = 1;
                        } else {
                            i31 = i14;
                        }
                        if (i16 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i18 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.analytics.newrelic.h(16);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i22 != 0) {
                            uVar2 = null;
                        } else {
                            uVar2 = uVar;
                        }
                        if (i25 == 0) {
                        }
                        if (i28 != 0) {
                            kVar2 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar2 = kVar;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = z5;
                        }
                        if (z6) {
                            strM0 = M0(str, textStyleV2);
                        } else {
                            strM0 = str;
                        }
                        if (uVar2 != null) {
                            i0Var.j0(340907927);
                            k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                            i0Var.s(false);
                        } else {
                            boolean z17 = z7;
                            i0Var.j0(341221771);
                            b1 b1VarF8 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            i0Var.j0(1257935617);
                            if (a0Var2 == null) {
                                jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                            } else {
                                jE = a0Var2.f7017a;
                            }
                            long j9 = jE;
                            i0Var.s(false);
                            e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF8, j9, 0L, null, null, 0L, 0, 0L, new h0(z17), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                            i0Var.s(false);
                        }
                        a0Var3 = a0Var2;
                        z8 = z5;
                        uVar3 = uVar2;
                        qVar4 = qVar3;
                        i32 = i30;
                        z9 = z4;
                        kVar3 = kVar2;
                        jVar3 = jVar2;
                        i33 = i31;
                        function4 = function3;
                    } else {
                        if (i34 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i8 != 0) {
                            i30 = Integer.MAX_VALUE;
                        } else {
                            i30 = i9;
                        }
                        if (i11 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i13 != 0) {
                            i31 = 1;
                        } else {
                            i31 = i14;
                        }
                        if (i16 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i18 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.analytics.newrelic.h(16);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i22 != 0) {
                            uVar2 = null;
                        } else {
                            uVar2 = uVar;
                        }
                        if (i25 == 0) {
                        }
                        if (i28 != 0) {
                            kVar2 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar2 = kVar;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = z5;
                        }
                        if (z6) {
                            strM0 = M0(str, textStyleV2);
                        } else {
                            strM0 = str;
                        }
                        if (uVar2 != null) {
                            i0Var.j0(340907927);
                            k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                            i0Var.s(false);
                        } else {
                            boolean z18 = z7;
                            i0Var.j0(341221771);
                            b1 b1VarF9 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            i0Var.j0(1257935617);
                            if (a0Var2 == null) {
                                jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                            } else {
                                jE = a0Var2.f7017a;
                            }
                            long j10 = jE;
                            i0Var.s(false);
                            e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF9, j10, 0L, null, null, 0L, 0, 0L, new h0(z18), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                            i0Var.s(false);
                        }
                        a0Var3 = a0Var2;
                        z8 = z5;
                        uVar3 = uVar2;
                        qVar4 = qVar3;
                        i32 = i30;
                        z9 = z4;
                        kVar3 = kVar2;
                        jVar3 = jVar2;
                        i33 = i31;
                        function4 = function3;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i4 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i5);
                                x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i27 |= 384;
                if ((i7 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i8 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i9;
                    }
                    if (i11 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i13 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i14;
                    }
                    if (i16 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i18 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(16);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i22 != 0) {
                        uVar2 = null;
                    } else {
                        uVar2 = uVar;
                    }
                    if (i25 == 0) {
                    }
                    if (i28 != 0) {
                        kVar2 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar2 = kVar;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    if (z6) {
                        strM0 = M0(str, textStyleV2);
                    } else {
                        strM0 = str;
                    }
                    if (uVar2 != null) {
                        i0Var.j0(340907927);
                        k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                        i0Var.s(false);
                    } else {
                        boolean z19 = z7;
                        i0Var.j0(341221771);
                        b1 b1VarF10 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        i0Var.j0(1257935617);
                        if (a0Var2 == null) {
                            jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                        } else {
                            jE = a0Var2.f7017a;
                        }
                        long j11 = jE;
                        i0Var.s(false);
                        e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF10, j11, 0L, null, null, 0L, 0, 0L, new h0(z19), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                        i0Var.s(false);
                    }
                    a0Var3 = a0Var2;
                    z8 = z5;
                    uVar3 = uVar2;
                    qVar4 = qVar3;
                    i32 = i30;
                    z9 = z4;
                    kVar3 = kVar2;
                    jVar3 = jVar2;
                    i33 = i31;
                    function4 = function3;
                } else {
                    if (i34 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i8 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i9;
                    }
                    if (i11 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i13 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i14;
                    }
                    if (i16 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i18 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(16);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i22 != 0) {
                        uVar2 = null;
                    } else {
                        uVar2 = uVar;
                    }
                    if (i25 == 0) {
                    }
                    if (i28 != 0) {
                        kVar2 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar2 = kVar;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    if (z6) {
                        strM0 = M0(str, textStyleV2);
                    } else {
                        strM0 = str;
                    }
                    if (uVar2 != null) {
                        i0Var.j0(340907927);
                        k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                        i0Var.s(false);
                    } else {
                        boolean z110 = z7;
                        i0Var.j0(341221771);
                        b1 b1VarF11 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        i0Var.j0(1257935617);
                        if (a0Var2 == null) {
                            jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                        } else {
                            jE = a0Var2.f7017a;
                        }
                        long j12 = jE;
                        i0Var.s(false);
                        e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF11, j12, 0L, null, null, 0L, 0, 0L, new h0(z110), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                        i0Var.s(false);
                    }
                    a0Var3 = a0Var2;
                    z8 = z5;
                    uVar3 = uVar2;
                    qVar4 = qVar3;
                    i32 = i30;
                    z9 = z4;
                    kVar3 = kVar2;
                    jVar3 = jVar2;
                    i33 = i31;
                    function4 = function3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i4 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i5);
                            x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 805306368;
            i22 = i6 & 1024;
            if (i22 != 0) {
                i23 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (i0Var.g(uVar)) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i5 | i24;
            } else {
                i23 = i5;
            }
            i25 = i6 & Barcode.FORMAT_PDF417;
            if (i25 != 0) {
                i23 |= 48;
            } else if ((i5 & 48) != 0) {
                if (i0Var.g(a0Var)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
            i27 = i23;
            i28 = i6 & 4096;
            if (i28 != 0) {
                if ((i5 & 384) == 0) {
                    if (i0Var.g(kVar)) {
                        i29 = 256;
                    } else {
                        i29 = 128;
                    }
                    i27 |= i29;
                }
                if ((i7 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i8 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i9;
                    }
                    if (i11 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i13 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i14;
                    }
                    if (i16 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i18 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(16);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i22 != 0) {
                        uVar2 = null;
                    } else {
                        uVar2 = uVar;
                    }
                    if (i25 == 0) {
                    }
                    if (i28 != 0) {
                        kVar2 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar2 = kVar;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    if (z6) {
                        strM0 = M0(str, textStyleV2);
                    } else {
                        strM0 = str;
                    }
                    if (uVar2 != null) {
                        i0Var.j0(340907927);
                        k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                        i0Var.s(false);
                    } else {
                        boolean z111 = z7;
                        i0Var.j0(341221771);
                        b1 b1VarF12 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        i0Var.j0(1257935617);
                        if (a0Var2 == null) {
                            jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                        } else {
                            jE = a0Var2.f7017a;
                        }
                        long j13 = jE;
                        i0Var.s(false);
                        e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF12, j13, 0L, null, null, 0L, 0, 0L, new h0(z111), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                        i0Var.s(false);
                    }
                    a0Var3 = a0Var2;
                    z8 = z5;
                    uVar3 = uVar2;
                    qVar4 = qVar3;
                    i32 = i30;
                    z9 = z4;
                    kVar3 = kVar2;
                    jVar3 = jVar2;
                    i33 = i31;
                    function4 = function3;
                } else {
                    if (i34 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i8 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i9;
                    }
                    if (i11 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i13 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i14;
                    }
                    if (i16 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i18 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(16);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i22 != 0) {
                        uVar2 = null;
                    } else {
                        uVar2 = uVar;
                    }
                    if (i25 == 0) {
                    }
                    if (i28 != 0) {
                        kVar2 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar2 = kVar;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    if (z6) {
                        strM0 = M0(str, textStyleV2);
                    } else {
                        strM0 = str;
                    }
                    if (uVar2 != null) {
                        i0Var.j0(340907927);
                        k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                        i0Var.s(false);
                    } else {
                        boolean z112 = z7;
                        i0Var.j0(341221771);
                        b1 b1VarF13 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        i0Var.j0(1257935617);
                        if (a0Var2 == null) {
                            jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                        } else {
                            jE = a0Var2.f7017a;
                        }
                        long j14 = jE;
                        i0Var.s(false);
                        e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF13, j14, 0L, null, null, 0L, 0, 0L, new h0(z112), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                        i0Var.s(false);
                    }
                    a0Var3 = a0Var2;
                    z8 = z5;
                    uVar3 = uVar2;
                    qVar4 = qVar3;
                    i32 = i30;
                    z9 = z4;
                    kVar3 = kVar2;
                    jVar3 = jVar2;
                    i33 = i31;
                    function4 = function3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i4 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i5);
                            x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i27 |= 384;
            if ((i7 & 306783379) != 306783378) {
                if (i34 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i8 != 0) {
                    i30 = Integer.MAX_VALUE;
                } else {
                    i30 = i9;
                }
                if (i11 != 0) {
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                }
                if (i13 != 0) {
                    i31 = 1;
                } else {
                    i31 = i14;
                }
                if (i16 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i18 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(16);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function3 = (Function1) objU;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i22 != 0) {
                    uVar2 = null;
                } else {
                    uVar2 = uVar;
                }
                if (i25 == 0) {
                }
                if (i28 != 0) {
                    kVar2 = androidx.compose.ui.text.style.k.b;
                } else {
                    kVar2 = kVar;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                if (z6) {
                    strM0 = M0(str, textStyleV2);
                } else {
                    strM0 = str;
                }
                if (uVar2 != null) {
                    i0Var.j0(340907927);
                    k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                    i0Var.s(false);
                } else {
                    boolean z113 = z7;
                    i0Var.j0(341221771);
                    b1 b1VarF14 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    i0Var.j0(1257935617);
                    if (a0Var2 == null) {
                        jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                    } else {
                        jE = a0Var2.f7017a;
                    }
                    long j15 = jE;
                    i0Var.s(false);
                    e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF14, j15, 0L, null, null, 0L, 0, 0L, new h0(z113), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                    i0Var.s(false);
                }
                a0Var3 = a0Var2;
                z8 = z5;
                uVar3 = uVar2;
                qVar4 = qVar3;
                i32 = i30;
                z9 = z4;
                kVar3 = kVar2;
                jVar3 = jVar2;
                i33 = i31;
                function4 = function3;
            } else {
                if (i34 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i8 != 0) {
                    i30 = Integer.MAX_VALUE;
                } else {
                    i30 = i9;
                }
                if (i11 != 0) {
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                }
                if (i13 != 0) {
                    i31 = 1;
                } else {
                    i31 = i14;
                }
                if (i16 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i18 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(16);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function3 = (Function1) objU;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i22 != 0) {
                    uVar2 = null;
                } else {
                    uVar2 = uVar;
                }
                if (i25 == 0) {
                }
                if (i28 != 0) {
                    kVar2 = androidx.compose.ui.text.style.k.b;
                } else {
                    kVar2 = kVar;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                if (z6) {
                    strM0 = M0(str, textStyleV2);
                } else {
                    strM0 = str;
                }
                if (uVar2 != null) {
                    i0Var.j0(340907927);
                    k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                    i0Var.s(false);
                } else {
                    boolean z114 = z7;
                    i0Var.j0(341221771);
                    b1 b1VarF15 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    i0Var.j0(1257935617);
                    if (a0Var2 == null) {
                        jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                    } else {
                        jE = a0Var2.f7017a;
                    }
                    long j16 = jE;
                    i0Var.s(false);
                    e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF15, j16, 0L, null, null, 0L, 0, 0L, new h0(z114), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                    i0Var.s(false);
                }
                a0Var3 = a0Var2;
                z8 = z5;
                uVar3 = uVar2;
                qVar4 = qVar3;
                i32 = i30;
                z9 = z4;
                kVar3 = kVar2;
                jVar3 = jVar2;
                i33 = i31;
                function4 = function3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i4 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i5);
                        x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 3072;
        qVar2 = qVar;
        i8 = i6 & 16;
        if (i8 != 0) {
            if ((i4 & 24576) == 0) {
                i9 = i2;
                if (i0Var.e(i9)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i7 |= i10;
            }
            i11 = i6 & 32;
            if (i11 != 0) {
                i7 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (i0Var.g(jVar)) {
                    i12 = 131072;
                } else {
                    i12 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i7 |= i12;
            }
            i13 = i6 & 64;
            if (i13 != 0) {
                i7 |= 1572864;
                i14 = i3;
            } else {
                i14 = i3;
                if ((i4 & 1572864) == 0) {
                    if (i0Var.e(i14)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i7 |= i15;
                }
            }
            i16 = i6 & 128;
            if (i16 != 0) {
                i7 |= 12582912;
                z3 = z;
            } else {
                z3 = z;
                if ((i4 & 12582912) == 0) {
                    if (i0Var.h(z3)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i7 |= i17;
                }
            }
            i18 = i6 & 256;
            if (i18 != 0) {
                i7 |= 100663296;
                function2 = function1;
            } else {
                function2 = function1;
                if ((i4 & 100663296) == 0) {
                    if (i0Var.i(function2)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i7 |= i19;
                }
            }
            i20 = i6 & 512;
            if (i20 != 0) {
                if ((i4 & 805306368) == 0) {
                    if (i0Var.h(z2)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i7 |= i21;
                }
                i22 = i6 & 1024;
                if (i22 != 0) {
                    i23 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (i0Var.g(uVar)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i5 | i24;
                } else {
                    i23 = i5;
                }
                i25 = i6 & Barcode.FORMAT_PDF417;
                if (i25 != 0) {
                    i23 |= 48;
                } else if ((i5 & 48) != 0) {
                    if (i0Var.g(a0Var)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
                i27 = i23;
                i28 = i6 & 4096;
                if (i28 != 0) {
                    if ((i5 & 384) == 0) {
                        if (i0Var.g(kVar)) {
                            i29 = 256;
                        } else {
                            i29 = 128;
                        }
                        i27 |= i29;
                    }
                    if ((i7 & 306783379) != 306783378) {
                        if (i34 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i8 != 0) {
                            i30 = Integer.MAX_VALUE;
                        } else {
                            i30 = i9;
                        }
                        if (i11 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i13 != 0) {
                            i31 = 1;
                        } else {
                            i31 = i14;
                        }
                        if (i16 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i18 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.analytics.newrelic.h(16);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i22 != 0) {
                            uVar2 = null;
                        } else {
                            uVar2 = uVar;
                        }
                        if (i25 == 0) {
                        }
                        if (i28 != 0) {
                            kVar2 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar2 = kVar;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = z5;
                        }
                        if (z6) {
                            strM0 = M0(str, textStyleV2);
                        } else {
                            strM0 = str;
                        }
                        if (uVar2 != null) {
                            i0Var.j0(340907927);
                            k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                            i0Var.s(false);
                        } else {
                            boolean z115 = z7;
                            i0Var.j0(341221771);
                            b1 b1VarF16 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            i0Var.j0(1257935617);
                            if (a0Var2 == null) {
                                jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                            } else {
                                jE = a0Var2.f7017a;
                            }
                            long j17 = jE;
                            i0Var.s(false);
                            e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF16, j17, 0L, null, null, 0L, 0, 0L, new h0(z115), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                            i0Var.s(false);
                        }
                        a0Var3 = a0Var2;
                        z8 = z5;
                        uVar3 = uVar2;
                        qVar4 = qVar3;
                        i32 = i30;
                        z9 = z4;
                        kVar3 = kVar2;
                        jVar3 = jVar2;
                        i33 = i31;
                        function4 = function3;
                    } else {
                        if (i34 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i8 != 0) {
                            i30 = Integer.MAX_VALUE;
                        } else {
                            i30 = i9;
                        }
                        if (i11 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i13 != 0) {
                            i31 = 1;
                        } else {
                            i31 = i14;
                        }
                        if (i16 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i18 != 0) {
                            i0Var.j0(1849434622);
                            objU = i0Var.U();
                            if (objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.analytics.newrelic.h(16);
                                i0Var.t0(objU);
                            }
                            i0Var.s(false);
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i20 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i22 != 0) {
                            uVar2 = null;
                        } else {
                            uVar2 = uVar;
                        }
                        if (i25 == 0) {
                        }
                        if (i28 != 0) {
                            kVar2 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar2 = kVar;
                        }
                        if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = z5;
                        }
                        if (z6) {
                            strM0 = M0(str, textStyleV2);
                        } else {
                            strM0 = str;
                        }
                        if (uVar2 != null) {
                            i0Var.j0(340907927);
                            k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                            i0Var.s(false);
                        } else {
                            boolean z116 = z7;
                            i0Var.j0(341221771);
                            b1 b1VarF17 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                            i0Var.j0(1257935617);
                            if (a0Var2 == null) {
                                jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                            } else {
                                jE = a0Var2.f7017a;
                            }
                            long j18 = jE;
                            i0Var.s(false);
                            e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF17, j18, 0L, null, null, 0L, 0, 0L, new h0(z116), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                            i0Var.s(false);
                        }
                        a0Var3 = a0Var2;
                        z8 = z5;
                        uVar3 = uVar2;
                        qVar4 = qVar3;
                        i32 = i30;
                        z9 = z4;
                        kVar3 = kVar2;
                        jVar3 = jVar2;
                        i33 = i31;
                        function4 = function3;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i4 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i5);
                                x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i27 |= 384;
                if ((i7 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i8 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i9;
                    }
                    if (i11 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i13 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i14;
                    }
                    if (i16 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i18 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(16);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i22 != 0) {
                        uVar2 = null;
                    } else {
                        uVar2 = uVar;
                    }
                    if (i25 == 0) {
                    }
                    if (i28 != 0) {
                        kVar2 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar2 = kVar;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    if (z6) {
                        strM0 = M0(str, textStyleV2);
                    } else {
                        strM0 = str;
                    }
                    if (uVar2 != null) {
                        i0Var.j0(340907927);
                        k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                        i0Var.s(false);
                    } else {
                        boolean z117 = z7;
                        i0Var.j0(341221771);
                        b1 b1VarF18 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        i0Var.j0(1257935617);
                        if (a0Var2 == null) {
                            jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                        } else {
                            jE = a0Var2.f7017a;
                        }
                        long j19 = jE;
                        i0Var.s(false);
                        e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF18, j19, 0L, null, null, 0L, 0, 0L, new h0(z117), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                        i0Var.s(false);
                    }
                    a0Var3 = a0Var2;
                    z8 = z5;
                    uVar3 = uVar2;
                    qVar4 = qVar3;
                    i32 = i30;
                    z9 = z4;
                    kVar3 = kVar2;
                    jVar3 = jVar2;
                    i33 = i31;
                    function4 = function3;
                } else {
                    if (i34 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i8 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i9;
                    }
                    if (i11 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i13 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i14;
                    }
                    if (i16 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i18 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(16);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i22 != 0) {
                        uVar2 = null;
                    } else {
                        uVar2 = uVar;
                    }
                    if (i25 == 0) {
                    }
                    if (i28 != 0) {
                        kVar2 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar2 = kVar;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    if (z6) {
                        strM0 = M0(str, textStyleV2);
                    } else {
                        strM0 = str;
                    }
                    if (uVar2 != null) {
                        i0Var.j0(340907927);
                        k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                        i0Var.s(false);
                    } else {
                        boolean z118 = z7;
                        i0Var.j0(341221771);
                        b1 b1VarF19 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        i0Var.j0(1257935617);
                        if (a0Var2 == null) {
                            jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                        } else {
                            jE = a0Var2.f7017a;
                        }
                        long j110 = jE;
                        i0Var.s(false);
                        e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF19, j110, 0L, null, null, 0L, 0, 0L, new h0(z118), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                        i0Var.s(false);
                    }
                    a0Var3 = a0Var2;
                    z8 = z5;
                    uVar3 = uVar2;
                    qVar4 = qVar3;
                    i32 = i30;
                    z9 = z4;
                    kVar3 = kVar2;
                    jVar3 = jVar2;
                    i33 = i31;
                    function4 = function3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i4 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i5);
                            x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 805306368;
            i22 = i6 & 1024;
            if (i22 != 0) {
                i23 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (i0Var.g(uVar)) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i5 | i24;
            } else {
                i23 = i5;
            }
            i25 = i6 & Barcode.FORMAT_PDF417;
            if (i25 != 0) {
                i23 |= 48;
            } else if ((i5 & 48) != 0) {
                if (i0Var.g(a0Var)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
            i27 = i23;
            i28 = i6 & 4096;
            if (i28 != 0) {
                if ((i5 & 384) == 0) {
                    if (i0Var.g(kVar)) {
                        i29 = 256;
                    } else {
                        i29 = 128;
                    }
                    i27 |= i29;
                }
                if ((i7 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i8 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i9;
                    }
                    if (i11 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i13 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i14;
                    }
                    if (i16 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i18 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(16);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i22 != 0) {
                        uVar2 = null;
                    } else {
                        uVar2 = uVar;
                    }
                    if (i25 == 0) {
                    }
                    if (i28 != 0) {
                        kVar2 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar2 = kVar;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    if (z6) {
                        strM0 = M0(str, textStyleV2);
                    } else {
                        strM0 = str;
                    }
                    if (uVar2 != null) {
                        i0Var.j0(340907927);
                        k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                        i0Var.s(false);
                    } else {
                        boolean z119 = z7;
                        i0Var.j0(341221771);
                        b1 b1VarF110 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        i0Var.j0(1257935617);
                        if (a0Var2 == null) {
                            jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                        } else {
                            jE = a0Var2.f7017a;
                        }
                        long j111 = jE;
                        i0Var.s(false);
                        e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF110, j111, 0L, null, null, 0L, 0, 0L, new h0(z119), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                        i0Var.s(false);
                    }
                    a0Var3 = a0Var2;
                    z8 = z5;
                    uVar3 = uVar2;
                    qVar4 = qVar3;
                    i32 = i30;
                    z9 = z4;
                    kVar3 = kVar2;
                    jVar3 = jVar2;
                    i33 = i31;
                    function4 = function3;
                } else {
                    if (i34 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i8 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i9;
                    }
                    if (i11 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i13 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i14;
                    }
                    if (i16 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i18 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(16);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i22 != 0) {
                        uVar2 = null;
                    } else {
                        uVar2 = uVar;
                    }
                    if (i25 == 0) {
                    }
                    if (i28 != 0) {
                        kVar2 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar2 = kVar;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    if (z6) {
                        strM0 = M0(str, textStyleV2);
                    } else {
                        strM0 = str;
                    }
                    if (uVar2 != null) {
                        i0Var.j0(340907927);
                        k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                        i0Var.s(false);
                    } else {
                        boolean z1110 = z7;
                        i0Var.j0(341221771);
                        b1 b1VarF111 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        i0Var.j0(1257935617);
                        if (a0Var2 == null) {
                            jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                        } else {
                            jE = a0Var2.f7017a;
                        }
                        long j112 = jE;
                        i0Var.s(false);
                        e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF111, j112, 0L, null, null, 0L, 0, 0L, new h0(z1110), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                        i0Var.s(false);
                    }
                    a0Var3 = a0Var2;
                    z8 = z5;
                    uVar3 = uVar2;
                    qVar4 = qVar3;
                    i32 = i30;
                    z9 = z4;
                    kVar3 = kVar2;
                    jVar3 = jVar2;
                    i33 = i31;
                    function4 = function3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i4 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i5);
                            x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i27 |= 384;
            if ((i7 & 306783379) != 306783378) {
                if (i34 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i8 != 0) {
                    i30 = Integer.MAX_VALUE;
                } else {
                    i30 = i9;
                }
                if (i11 != 0) {
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                }
                if (i13 != 0) {
                    i31 = 1;
                } else {
                    i31 = i14;
                }
                if (i16 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i18 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(16);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function3 = (Function1) objU;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i22 != 0) {
                    uVar2 = null;
                } else {
                    uVar2 = uVar;
                }
                if (i25 == 0) {
                }
                if (i28 != 0) {
                    kVar2 = androidx.compose.ui.text.style.k.b;
                } else {
                    kVar2 = kVar;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                if (z6) {
                    strM0 = M0(str, textStyleV2);
                } else {
                    strM0 = str;
                }
                if (uVar2 != null) {
                    i0Var.j0(340907927);
                    k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                    i0Var.s(false);
                } else {
                    boolean z1111 = z7;
                    i0Var.j0(341221771);
                    b1 b1VarF112 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    i0Var.j0(1257935617);
                    if (a0Var2 == null) {
                        jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                    } else {
                        jE = a0Var2.f7017a;
                    }
                    long j113 = jE;
                    i0Var.s(false);
                    e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF112, j113, 0L, null, null, 0L, 0, 0L, new h0(z1111), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                    i0Var.s(false);
                }
                a0Var3 = a0Var2;
                z8 = z5;
                uVar3 = uVar2;
                qVar4 = qVar3;
                i32 = i30;
                z9 = z4;
                kVar3 = kVar2;
                jVar3 = jVar2;
                i33 = i31;
                function4 = function3;
            } else {
                if (i34 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i8 != 0) {
                    i30 = Integer.MAX_VALUE;
                } else {
                    i30 = i9;
                }
                if (i11 != 0) {
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                }
                if (i13 != 0) {
                    i31 = 1;
                } else {
                    i31 = i14;
                }
                if (i16 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i18 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(16);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function3 = (Function1) objU;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i22 != 0) {
                    uVar2 = null;
                } else {
                    uVar2 = uVar;
                }
                if (i25 == 0) {
                }
                if (i28 != 0) {
                    kVar2 = androidx.compose.ui.text.style.k.b;
                } else {
                    kVar2 = kVar;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                if (z6) {
                    strM0 = M0(str, textStyleV2);
                } else {
                    strM0 = str;
                }
                if (uVar2 != null) {
                    i0Var.j0(340907927);
                    k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                    i0Var.s(false);
                } else {
                    boolean z1112 = z7;
                    i0Var.j0(341221771);
                    b1 b1VarF113 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    i0Var.j0(1257935617);
                    if (a0Var2 == null) {
                        jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                    } else {
                        jE = a0Var2.f7017a;
                    }
                    long j114 = jE;
                    i0Var.s(false);
                    e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF113, j114, 0L, null, null, 0L, 0, 0L, new h0(z1112), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                    i0Var.s(false);
                }
                a0Var3 = a0Var2;
                z8 = z5;
                uVar3 = uVar2;
                qVar4 = qVar3;
                i32 = i30;
                z9 = z4;
                kVar3 = kVar2;
                jVar3 = jVar2;
                i33 = i31;
                function4 = function3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i4 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i5);
                        x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 24576;
        i9 = i2;
        i11 = i6 & 32;
        if (i11 != 0) {
            i7 |= 196608;
        } else if ((i4 & 196608) == 0) {
            if (i0Var.g(jVar)) {
                i12 = 131072;
            } else {
                i12 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i7 |= i12;
        }
        i13 = i6 & 64;
        if (i13 != 0) {
            i7 |= 1572864;
            i14 = i3;
        } else {
            i14 = i3;
            if ((i4 & 1572864) == 0) {
                if (i0Var.e(i14)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i7 |= i15;
            }
        }
        i16 = i6 & 128;
        if (i16 != 0) {
            i7 |= 12582912;
            z3 = z;
        } else {
            z3 = z;
            if ((i4 & 12582912) == 0) {
                if (i0Var.h(z3)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i7 |= i17;
            }
        }
        i18 = i6 & 256;
        if (i18 != 0) {
            i7 |= 100663296;
            function2 = function1;
        } else {
            function2 = function1;
            if ((i4 & 100663296) == 0) {
                if (i0Var.i(function2)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i7 |= i19;
            }
        }
        i20 = i6 & 512;
        if (i20 != 0) {
            if ((i4 & 805306368) == 0) {
                if (i0Var.h(z2)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i7 |= i21;
            }
            i22 = i6 & 1024;
            if (i22 != 0) {
                i23 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (i0Var.g(uVar)) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i5 | i24;
            } else {
                i23 = i5;
            }
            i25 = i6 & Barcode.FORMAT_PDF417;
            if (i25 != 0) {
                i23 |= 48;
            } else if ((i5 & 48) != 0) {
                if (i0Var.g(a0Var)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
            i27 = i23;
            i28 = i6 & 4096;
            if (i28 != 0) {
                if ((i5 & 384) == 0) {
                    if (i0Var.g(kVar)) {
                        i29 = 256;
                    } else {
                        i29 = 128;
                    }
                    i27 |= i29;
                }
                if ((i7 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i8 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i9;
                    }
                    if (i11 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i13 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i14;
                    }
                    if (i16 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i18 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(16);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i22 != 0) {
                        uVar2 = null;
                    } else {
                        uVar2 = uVar;
                    }
                    if (i25 == 0) {
                    }
                    if (i28 != 0) {
                        kVar2 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar2 = kVar;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    if (z6) {
                        strM0 = M0(str, textStyleV2);
                    } else {
                        strM0 = str;
                    }
                    if (uVar2 != null) {
                        i0Var.j0(340907927);
                        k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                        i0Var.s(false);
                    } else {
                        boolean z1113 = z7;
                        i0Var.j0(341221771);
                        b1 b1VarF114 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        i0Var.j0(1257935617);
                        if (a0Var2 == null) {
                            jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                        } else {
                            jE = a0Var2.f7017a;
                        }
                        long j115 = jE;
                        i0Var.s(false);
                        e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF114, j115, 0L, null, null, 0L, 0, 0L, new h0(z1113), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                        i0Var.s(false);
                    }
                    a0Var3 = a0Var2;
                    z8 = z5;
                    uVar3 = uVar2;
                    qVar4 = qVar3;
                    i32 = i30;
                    z9 = z4;
                    kVar3 = kVar2;
                    jVar3 = jVar2;
                    i33 = i31;
                    function4 = function3;
                } else {
                    if (i34 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i8 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i9;
                    }
                    if (i11 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i13 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i14;
                    }
                    if (i16 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i18 != 0) {
                        i0Var.j0(1849434622);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.analytics.newrelic.h(16);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i20 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i22 != 0) {
                        uVar2 = null;
                    } else {
                        uVar2 = uVar;
                    }
                    if (i25 == 0) {
                    }
                    if (i28 != 0) {
                        kVar2 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar2 = kVar;
                    }
                    if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    if (z6) {
                        strM0 = M0(str, textStyleV2);
                    } else {
                        strM0 = str;
                    }
                    if (uVar2 != null) {
                        i0Var.j0(340907927);
                        k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                        i0Var.s(false);
                    } else {
                        boolean z1114 = z7;
                        i0Var.j0(341221771);
                        b1 b1VarF115 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                        i0Var.j0(1257935617);
                        if (a0Var2 == null) {
                            jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                        } else {
                            jE = a0Var2.f7017a;
                        }
                        long j116 = jE;
                        i0Var.s(false);
                        e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF115, j116, 0L, null, null, 0L, 0, 0L, new h0(z1114), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                        i0Var.s(false);
                    }
                    a0Var3 = a0Var2;
                    z8 = z5;
                    uVar3 = uVar2;
                    qVar4 = qVar3;
                    i32 = i30;
                    z9 = z4;
                    kVar3 = kVar2;
                    jVar3 = jVar2;
                    i33 = i31;
                    function4 = function3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i4 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i5);
                            x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i27 |= 384;
            if ((i7 & 306783379) != 306783378) {
                if (i34 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i8 != 0) {
                    i30 = Integer.MAX_VALUE;
                } else {
                    i30 = i9;
                }
                if (i11 != 0) {
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                }
                if (i13 != 0) {
                    i31 = 1;
                } else {
                    i31 = i14;
                }
                if (i16 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i18 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(16);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function3 = (Function1) objU;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i22 != 0) {
                    uVar2 = null;
                } else {
                    uVar2 = uVar;
                }
                if (i25 == 0) {
                }
                if (i28 != 0) {
                    kVar2 = androidx.compose.ui.text.style.k.b;
                } else {
                    kVar2 = kVar;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                if (z6) {
                    strM0 = M0(str, textStyleV2);
                } else {
                    strM0 = str;
                }
                if (uVar2 != null) {
                    i0Var.j0(340907927);
                    k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                    i0Var.s(false);
                } else {
                    boolean z1115 = z7;
                    i0Var.j0(341221771);
                    b1 b1VarF116 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    i0Var.j0(1257935617);
                    if (a0Var2 == null) {
                        jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                    } else {
                        jE = a0Var2.f7017a;
                    }
                    long j117 = jE;
                    i0Var.s(false);
                    e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF116, j117, 0L, null, null, 0L, 0, 0L, new h0(z1115), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                    i0Var.s(false);
                }
                a0Var3 = a0Var2;
                z8 = z5;
                uVar3 = uVar2;
                qVar4 = qVar3;
                i32 = i30;
                z9 = z4;
                kVar3 = kVar2;
                jVar3 = jVar2;
                i33 = i31;
                function4 = function3;
            } else {
                if (i34 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i8 != 0) {
                    i30 = Integer.MAX_VALUE;
                } else {
                    i30 = i9;
                }
                if (i11 != 0) {
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                }
                if (i13 != 0) {
                    i31 = 1;
                } else {
                    i31 = i14;
                }
                if (i16 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i18 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(16);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function3 = (Function1) objU;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i22 != 0) {
                    uVar2 = null;
                } else {
                    uVar2 = uVar;
                }
                if (i25 == 0) {
                }
                if (i28 != 0) {
                    kVar2 = androidx.compose.ui.text.style.k.b;
                } else {
                    kVar2 = kVar;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                if (z6) {
                    strM0 = M0(str, textStyleV2);
                } else {
                    strM0 = str;
                }
                if (uVar2 != null) {
                    i0Var.j0(340907927);
                    k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                    i0Var.s(false);
                } else {
                    boolean z1116 = z7;
                    i0Var.j0(341221771);
                    b1 b1VarF117 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    i0Var.j0(1257935617);
                    if (a0Var2 == null) {
                        jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                    } else {
                        jE = a0Var2.f7017a;
                    }
                    long j118 = jE;
                    i0Var.s(false);
                    e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF117, j118, 0L, null, null, 0L, 0, 0L, new h0(z1116), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                    i0Var.s(false);
                }
                a0Var3 = a0Var2;
                z8 = z5;
                uVar3 = uVar2;
                qVar4 = qVar3;
                i32 = i30;
                z9 = z4;
                kVar3 = kVar2;
                jVar3 = jVar2;
                i33 = i31;
                function4 = function3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i4 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i5);
                        x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 805306368;
        i22 = i6 & 1024;
        if (i22 != 0) {
            i23 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            if (i0Var.g(uVar)) {
                i24 = 4;
            } else {
                i24 = 2;
            }
            i23 = i5 | i24;
        } else {
            i23 = i5;
        }
        i25 = i6 & Barcode.FORMAT_PDF417;
        if (i25 != 0) {
            i23 |= 48;
        } else if ((i5 & 48) != 0) {
            if (i0Var.g(a0Var)) {
                i26 = 32;
            } else {
                i26 = 16;
            }
            i23 |= i26;
        }
        i27 = i23;
        i28 = i6 & 4096;
        if (i28 != 0) {
            if ((i5 & 384) == 0) {
                if (i0Var.g(kVar)) {
                    i29 = 256;
                } else {
                    i29 = 128;
                }
                i27 |= i29;
            }
            if ((i7 & 306783379) != 306783378) {
                if (i34 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i8 != 0) {
                    i30 = Integer.MAX_VALUE;
                } else {
                    i30 = i9;
                }
                if (i11 != 0) {
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                }
                if (i13 != 0) {
                    i31 = 1;
                } else {
                    i31 = i14;
                }
                if (i16 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i18 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(16);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function3 = (Function1) objU;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i22 != 0) {
                    uVar2 = null;
                } else {
                    uVar2 = uVar;
                }
                if (i25 == 0) {
                }
                if (i28 != 0) {
                    kVar2 = androidx.compose.ui.text.style.k.b;
                } else {
                    kVar2 = kVar;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                if (z6) {
                    strM0 = M0(str, textStyleV2);
                } else {
                    strM0 = str;
                }
                if (uVar2 != null) {
                    i0Var.j0(340907927);
                    k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                    i0Var.s(false);
                } else {
                    boolean z1117 = z7;
                    i0Var.j0(341221771);
                    b1 b1VarF118 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    i0Var.j0(1257935617);
                    if (a0Var2 == null) {
                        jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                    } else {
                        jE = a0Var2.f7017a;
                    }
                    long j119 = jE;
                    i0Var.s(false);
                    e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF118, j119, 0L, null, null, 0L, 0, 0L, new h0(z1117), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                    i0Var.s(false);
                }
                a0Var3 = a0Var2;
                z8 = z5;
                uVar3 = uVar2;
                qVar4 = qVar3;
                i32 = i30;
                z9 = z4;
                kVar3 = kVar2;
                jVar3 = jVar2;
                i33 = i31;
                function4 = function3;
            } else {
                if (i34 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                if (i8 != 0) {
                    i30 = Integer.MAX_VALUE;
                } else {
                    i30 = i9;
                }
                if (i11 != 0) {
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                }
                if (i13 != 0) {
                    i31 = 1;
                } else {
                    i31 = i14;
                }
                if (i16 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i18 != 0) {
                    i0Var.j0(1849434622);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.analytics.newrelic.h(16);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    function3 = (Function1) objU;
                } else {
                    function3 = function2;
                }
                if (i20 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i22 != 0) {
                    uVar2 = null;
                } else {
                    uVar2 = uVar;
                }
                if (i25 == 0) {
                }
                if (i28 != 0) {
                    kVar2 = androidx.compose.ui.text.style.k.b;
                } else {
                    kVar2 = kVar;
                }
                if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                if (z6) {
                    strM0 = M0(str, textStyleV2);
                } else {
                    strM0 = str;
                }
                if (uVar2 != null) {
                    i0Var.j0(340907927);
                    k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                    i0Var.s(false);
                } else {
                    boolean z1118 = z7;
                    i0Var.j0(341221771);
                    b1 b1VarF119 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                    i0Var.j0(1257935617);
                    if (a0Var2 == null) {
                        jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                    } else {
                        jE = a0Var2.f7017a;
                    }
                    long j1110 = jE;
                    i0Var.s(false);
                    e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF119, j1110, 0L, null, null, 0L, 0, 0L, new h0(z1118), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                    i0Var.s(false);
                }
                a0Var3 = a0Var2;
                z8 = z5;
                uVar3 = uVar2;
                qVar4 = qVar3;
                i32 = i30;
                z9 = z4;
                kVar3 = kVar2;
                jVar3 = jVar2;
                i33 = i31;
                function4 = function3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i4 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i5);
                        x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i27 |= 384;
        if ((i7 & 306783379) != 306783378) {
            if (i34 != 0) {
                qVar3 = androidx.compose.ui.n.b;
            } else {
                qVar3 = qVar2;
            }
            if (i8 != 0) {
                i30 = Integer.MAX_VALUE;
            } else {
                i30 = i9;
            }
            if (i11 != 0) {
                jVar2 = null;
            } else {
                jVar2 = jVar;
            }
            if (i13 != 0) {
                i31 = 1;
            } else {
                i31 = i14;
            }
            if (i16 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i18 != 0) {
                i0Var.j0(1849434622);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.analytics.newrelic.h(16);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                function3 = (Function1) objU;
            } else {
                function3 = function2;
            }
            if (i20 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (i22 != 0) {
                uVar2 = null;
            } else {
                uVar2 = uVar;
            }
            if (i25 == 0) {
            }
            if (i28 != 0) {
                kVar2 = androidx.compose.ui.text.style.k.b;
            } else {
                kVar2 = kVar;
            }
            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                z7 = false;
            } else {
                z7 = z5;
            }
            if (z6) {
                strM0 = M0(str, textStyleV2);
            } else {
                strM0 = str;
            }
            if (uVar2 != null) {
                i0Var.j0(340907927);
                k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                i0Var.s(false);
            } else {
                boolean z1119 = z7;
                i0Var.j0(341221771);
                b1 b1VarF1110 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                i0Var.j0(1257935617);
                if (a0Var2 == null) {
                    jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                } else {
                    jE = a0Var2.f7017a;
                }
                long j1111 = jE;
                i0Var.s(false);
                e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF1110, j1111, 0L, null, null, 0L, 0, 0L, new h0(z1119), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                i0Var.s(false);
            }
            a0Var3 = a0Var2;
            z8 = z5;
            uVar3 = uVar2;
            qVar4 = qVar3;
            i32 = i30;
            z9 = z4;
            kVar3 = kVar2;
            jVar3 = jVar2;
            i33 = i31;
            function4 = function3;
        } else {
            if (i34 != 0) {
                qVar3 = androidx.compose.ui.n.b;
            } else {
                qVar3 = qVar2;
            }
            if (i8 != 0) {
                i30 = Integer.MAX_VALUE;
            } else {
                i30 = i9;
            }
            if (i11 != 0) {
                jVar2 = null;
            } else {
                jVar2 = jVar;
            }
            if (i13 != 0) {
                i31 = 1;
            } else {
                i31 = i14;
            }
            if (i16 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i18 != 0) {
                i0Var.j0(1849434622);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.analytics.newrelic.h(16);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                function3 = (Function1) objU;
            } else {
                function3 = function2;
            }
            if (i20 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (i22 != 0) {
                uVar2 = null;
            } else {
                uVar2 = uVar;
            }
            if (i25 == 0) {
            }
            if (i28 != 0) {
                kVar2 = androidx.compose.ui.text.style.k.b;
            } else {
                kVar2 = kVar;
            }
            if (((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a == DlsTextV2RenderingMode.TextViewParity) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                z7 = false;
            } else {
                z7 = z5;
            }
            if (z6) {
                strM0 = M0(str, textStyleV2);
            } else {
                strM0 = str;
            }
            if (uVar2 != null) {
                i0Var.j0(340907927);
                k(uVar2, textStyleV2, strM0, qVar3, i30, jVar2, i31, function3, z4, z7, kVar2, z6, i0Var, (i27 & 14) | (i7 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | ((i7 >> 3) & 29360128) | ((i7 << 3) & 234881024), (i27 >> 6) & 14);
                i0Var.s(false);
            } else {
                boolean z11110 = z7;
                i0Var.j0(341221771);
                b1 b1VarF1111 = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var);
                i0Var.j0(1257935617);
                if (a0Var2 == null) {
                    jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                } else {
                    jE = a0Var2.f7017a;
                }
                long j1112 = jE;
                i0Var.s(false);
                e(!z4 && z6, androidx.compose.runtime.internal.g.d(-2012005940, new in.swiggy.android.dls.compose.textview.k(qVar3, textStyleV2, z6, b1.b(b1VarF1111, j1112, 0L, null, null, 0L, 0, 0L, new h0(z11110), null, 16252926), z4, strM0, kVar2, jVar2, i31, i30, function3), i0Var), i0Var, 48, 0);
                i0Var.s(false);
            }
            a0Var3 = a0Var2;
            z8 = z5;
            uVar3 = uVar2;
            qVar4 = qVar3;
            i32 = i30;
            z9 = z4;
            kVar3 = kVar2;
            jVar3 = jVar2;
            i33 = i31;
            function4 = function3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i4 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i5);
                    x.g(str, textStyleV2, textColor, qVar4, i32, jVar3, i33, z9, function4, z8, uVar3, a0Var3, kVar3, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final NetworkType g0(int i2) {
        if (i2 == 0) {
            return NetworkType.NOT_REQUIRED;
        }
        if (i2 == 1) {
            return NetworkType.CONNECTED;
        }
        if (i2 == 2) {
            return NetworkType.UNMETERED;
        }
        if (i2 == 3) {
            return NetworkType.NOT_ROAMING;
        }
        if (i2 == 4) {
            return NetworkType.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && i2 == 5) {
            return NetworkType.TEMPORARILY_UNMETERED;
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.j(i2, "Could not convert ", " to NetworkType"));
        return null;
    }

    public static final q1 h(String str, kotlinx.serialization.descriptors.f fVar) {
        if (StringsKt.T(str)) {
            com.google.gson.internal.c.t("Blank serial names are prohibited");
            return null;
        }
        r1.a(str);
        return new q1(str, fVar);
    }

    public static final OutOfQuotaPolicy h0(int i2) {
        if (i2 == 0) {
            return OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i2 == 1) {
            return OutOfQuotaPolicy.DROP_WORK_REQUEST;
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.j(i2, "Could not convert ", " to OutOfQuotaPolicy"));
        return null;
    }

    public static final void i(androidx.compose.ui.q qVar, v1 v1Var, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-714464401);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(v1Var) ? 32 : 16;
        }
        int i4 = i2 & 384;
        androidx.compose.runtime.internal.f fVar2 = androidx.compose.foundation.text.contextmenu.internal.k.f4625a;
        if (i4 == 0) {
            i3 |= i0Var.i(fVar2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(fVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.compose.runtime.t.o(null, w0.f6820c);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.text.contextmenu.provider.c cVarO = o(fVar2, i0Var, (i3 >> 6) & 14);
            androidx.compose.runtime.j.a(v1Var.a(cVarO), androidx.compose.runtime.internal.g.d(274270255, new androidx.compose.foundation.text.contextmenu.provider.d(qVar, (h1) objU, fVar, cVarO, 0), i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(qVar, v1Var, fVar, i2, 7);
        }
    }

    public static final WorkInfo$State i0(int i2) {
        if (i2 == 0) {
            return WorkInfo$State.ENQUEUED;
        }
        if (i2 == 1) {
            return WorkInfo$State.RUNNING;
        }
        if (i2 == 2) {
            return WorkInfo$State.SUCCEEDED;
        }
        if (i2 == 3) {
            return WorkInfo$State.FAILED;
        }
        if (i2 == 4) {
            return WorkInfo$State.BLOCKED;
        }
        if (i2 == 5) {
            return WorkInfo$State.CANCELLED;
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.j(i2, "Could not convert ", " to State"));
        return null;
    }

    public static final kotlinx.serialization.descriptors.k j(String str, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (StringsKt.T(str)) {
            com.google.gson.internal.c.t("Blank serial names are prohibited");
            return null;
        }
        if (!str.equals(serialDescriptor.i())) {
            if (serialDescriptor.d() instanceof kotlinx.serialization.descriptors.f) {
                r1.a(str);
            }
            return new kotlinx.serialization.descriptors.k(str, serialDescriptor);
        }
        StringBuilder sbV = defpackage.w.v("The name of the wrapped descriptor (", str, ") cannot be the same as the name of the original descriptor (");
        sbV.append(serialDescriptor.i());
        sbV.append(')');
        throw new IllegalArgumentException(sbV.toString().toString());
    }

    public static final Object j0(Object obj, Method method, Object... objArr) {
        try {
            return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static final void k(final in.swiggy.android.dls.textview.u uVar, final TextStyleV2 textStyleV2, final String str, final androidx.compose.ui.q qVar, final int i2, final androidx.compose.ui.text.style.j jVar, final int i3, final Function1 function1, final boolean z, final boolean z2, final androidx.compose.ui.text.style.k kVar, final boolean z3, androidx.compose.runtime.m mVar, final int i4, final int i5) {
        androidx.compose.ui.q qVar2;
        int i6;
        androidx.compose.ui.text.style.j jVar2;
        int i7;
        w0 w0Var;
        List list;
        List list2;
        long j2;
        androidx.compose.ui.graphics.m0 m0Var;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-353736167);
        int i8 = (i4 & 6) == 0 ? (i0Var.g(uVar) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i8 |= i0Var.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i8 |= i0Var.g(str) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            qVar2 = qVar;
            i8 |= i0Var.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            qVar2 = qVar;
        }
        if ((i4 & 24576) == 0) {
            i6 = i2;
            i8 |= i0Var.e(i6) ? 16384 : 8192;
        } else {
            i6 = i2;
        }
        if ((196608 & i4) == 0) {
            jVar2 = jVar;
            i8 |= i0Var.g(jVar2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            jVar2 = jVar;
        }
        if ((1572864 & i4) == 0) {
            i7 = i3;
            i8 |= i0Var.e(i7) ? 1048576 : 524288;
        } else {
            i7 = i3;
        }
        if ((i4 & 12582912) == 0) {
            i8 |= i0Var.i(function1) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i8 |= i0Var.h(z) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i8 |= i0Var.h(z2) ? 536870912 : 268435456;
        }
        int i9 = (i5 & 6) == 0 ? i5 | (i0Var.g(kVar) ? 4 : 2) : i5;
        if ((i5 & 48) == 0) {
            i9 |= i0Var.h(z3) ? 32 : 16;
        }
        if ((i8 & 306783379) == 306783378 && (i9 & 19) == 18 && i0Var.I()) {
            i0Var.c0();
        } else {
            i0Var.j0(1849434622);
            Object objU = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var2) {
                objU = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.m(0L));
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            i0Var.s(false);
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            if (in.swiggy.android.dls.compose.textview.m.f44634a[uVar.a().ordinal()] == 1) {
                i0Var.j0(1696245715);
                w0Var = w0Var2;
                long jV0 = wVar.V0();
                long jL = wVar.l();
                i0Var.j0(-1633490746);
                boolean zF = i0Var.f(jV0) | i0Var.f(jL);
                Object objU2 = i0Var.U();
                if (zF || objU2 == w0Var) {
                    objU2 = kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(wVar.V0()), new androidx.compose.ui.graphics.a0(wVar.l()));
                    i0Var.t0(objU2);
                }
                list = (List) objU2;
                Object objF = androidx.compose.ui.unit.a.f(1849434622, i0Var, false);
                if (objF == w0Var) {
                    objF = kotlin.collections.a0.j(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), Float.valueOf(1.0f));
                    i0Var.t0(objF);
                }
                list2 = (List) objF;
                i0Var.s(false);
                i0Var.s(false);
            } else {
                w0Var = w0Var2;
                i0Var.j0(1696443061);
                TextGradient textGradientA = uVar.a();
                i0Var.j0(5004770);
                boolean zE = i0Var.e(textGradientA.ordinal());
                Object objU3 = i0Var.U();
                if (zE || objU3 == w0Var) {
                    TextGradient textGradientA2 = uVar.a();
                    Resources.Theme theme = context.getTheme();
                    theme.getClass();
                    objU3 = in.swiggy.android.utils.toolargetool.d.D(textGradientA2, theme, context);
                    i0Var.t0(objU3);
                }
                in.swiggy.android.dls.textview.h hVar = (in.swiggy.android.dls.textview.h) objU3;
                i0Var.s(false);
                i0Var.j0(5004770);
                boolean zG = i0Var.g(hVar);
                Object objU4 = i0Var.U();
                Object obj = objU4;
                if (zG || objU4 == w0Var) {
                    ArrayList arrayList = new ArrayList(b0.q(hVar.a(), 10));
                    for (Iterator it = r1.iterator(); it.hasNext(); it = it) {
                        arrayList.add(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor((String) it.next()))));
                    }
                    i0Var.t0(arrayList);
                    obj = arrayList;
                }
                list = (List) obj;
                i0Var.s(false);
                List listB = hVar.b();
                i0Var.s(false);
                list2 = listB;
            }
            if (list.size() >= 2) {
                long j3 = ((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a;
                i0Var.j0(-1224400529);
                boolean zF2 = i0Var.f(j3) | i0Var.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) | i0Var.g(list) | i0Var.g(list2);
                Object objU5 = i0Var.U();
                if (zF2 || objU5 == w0Var) {
                    if (((int) (((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a >> 32)) > 0) {
                        j2 = 4294967295L;
                        if (((int) (((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a & 4294967295L)) > 0) {
                            in.swiggy.android.dls.textview.j jVarA = in.swiggy.android.dls.textview.k.a((int) (((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a >> 32), (int) (((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            if (list2 != null) {
                                List list3 = list;
                                ArrayList arrayList2 = new ArrayList(b0.q(list3, 10));
                                int i10 = 0;
                                for (Object obj2 : list3) {
                                    int i11 = i10 + 1;
                                    if (i10 < 0) {
                                        kotlin.collections.a0.p();
                                        throw null;
                                    }
                                    arrayList2.add(new Pair(list2.get(i10), new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) obj2).f7017a)));
                                    i10 = i11;
                                    jVarA = jVarA;
                                }
                                in.swiggy.android.dls.textview.j jVar3 = jVarA;
                                Pair[] pairArr = (Pair[]) arrayList2.toArray(new Pair[0]);
                                m0Var = com.moengage.pushbase.a.G((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (((long) Float.floatToRawIntBits(jVar3.c())) << 32) | (((long) Float.floatToRawIntBits(jVar3.d())) & 4294967295L), (((long) Float.floatToRawIntBits(jVar3.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(jVar3.a())) << 32), 8);
                            } else {
                                m0Var = new androidx.compose.ui.graphics.m0(0, (((long) Float.floatToRawIntBits(jVarA.c())) << 32) | (((long) Float.floatToRawIntBits(jVarA.d())) & 4294967295L), (((long) Float.floatToRawIntBits(jVarA.a())) << 32) | (((long) Float.floatToRawIntBits(jVarA.b())) & 4294967295L), null, list);
                            }
                            objU5 = m0Var;
                        }
                        i0Var.t0(objU5);
                    } else {
                        j2 = 4294967295L;
                    }
                    objU5 = new androidx.compose.ui.graphics.m0(0, 0L, (((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & j2), null, list);
                    i0Var.t0(objU5);
                }
                i0Var.s(false);
                e(z && z3, androidx.compose.runtime.internal.g.d(-823090086, new in.swiggy.android.dls.compose.textview.l(qVar2, textStyleV2, z3, b1.a(androidx.compose.ui.text.android.k.f(textStyleV2, i0Var), (androidx.compose.ui.graphics.w) objU5, 0L, null, 0L, 0L, new h0(z2), 32505854), z, str, kVar, jVar2, i7, i6, function1, h1Var), i0Var), i0Var, 48, 0);
            }
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.textview.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iT = androidx.compose.runtime.j.t(i4 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i5);
                    x.k(uVar, textStyleV2, str, qVar, i2, jVar, i3, function1, z, z2, kVar, z3, (androidx.compose.runtime.m) obj3, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final boolean k0() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(String.format("fb%s://applinks", Arrays.copyOf(new Object[]{com.facebook.k.b()}, 1))));
            Context contextA = com.facebook.k.a();
            PackageManager packageManager = contextA.getPackageManager();
            String packageName = contextA.getPackageName();
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, Streams.DEFAULT_BUFFER_SIZE);
            listQueryIntentActivities.getClass();
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                if (Intrinsics.e(packageName, it.next().activityInfo.packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.google.android.play.integrity.internal.m mVar = (com.google.android.play.integrity.internal.m) it.next();
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", mVar.f22890a);
            bundle.putLong("event_timestamp", mVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    public static final boolean l0() {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(x.class)) {
            try {
                JSONObject jSONObjectT = T();
                if (jSONObjectT != null) {
                    try {
                        JSONArray jSONArray = jSONObjectT.getJSONArray("data_processing_options");
                        int length = jSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            String string = jSONArray.getString(i2);
                            string.getClass();
                            String lowerCase = string.toLowerCase();
                            lowerCase.getClass();
                            if (lowerCase.equals("ldu")) {
                                return true;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, x.class);
                return false;
            }
        }
        return false;
    }

    public static final androidx.compose.ui.q m(androidx.compose.ui.q qVar, TextStyleV2 textStyleV2, boolean z) {
        if (z && textStyleV2 != null) {
            final float firstBaselineToTopHeightDelta = textStyleV2.getFirstBaselineToTopHeightDelta();
            final float lastBaselineToBottomHeightDelta = textStyleV2.getLastBaselineToBottomHeightDelta();
            if (firstBaselineToTopHeightDelta != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || lastBaselineToBottomHeightDelta != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return f0.f(qVar, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.dls.compose.textview.h
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        int iH;
                        androidx.compose.ui.layout.b1 b1Var = (androidx.compose.ui.layout.b1) obj;
                        y0 y0Var = (y0) obj2;
                        b1Var.getClass();
                        y0Var.getClass();
                        int iL0 = (int) (b1Var.l0() * firstBaselineToTopHeightDelta);
                        int iL1 = ((int) (b1Var.l0() * lastBaselineToBottomHeightDelta)) + iL0;
                        long j2 = ((androidx.compose.ui.unit.b) obj3).f8722a;
                        int iJ = androidx.compose.ui.unit.b.j(j2) - iL1;
                        int i2 = iJ < 0 ? 0 : iJ;
                        if (androidx.compose.ui.unit.b.h(j2) == Integer.MAX_VALUE) {
                            iH = androidx.compose.ui.unit.b.h(j2);
                        } else {
                            int iH2 = androidx.compose.ui.unit.b.h(j2) - iL1;
                            iH = iH2 >= 0 ? iH2 : 0;
                        }
                        t1 t1VarR = y0Var.R(androidx.compose.ui.unit.b.b(j2, 0, 0, i2, iH, 3));
                        return b1Var.c0(t1VarR.f7711a, t1VarR.b + iL1, p0.c(), new s2(iL0, 3, t1VarR));
                    }
                });
            }
        }
        return qVar;
    }

    public static boolean m0(Context context) {
        Method methodA0 = a0("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (methodA0 != null) {
            Object objJ0 = j0(null, methodA0, context);
            if ((objJ0 instanceof Integer) && objJ0.equals(0)) {
                return true;
            }
        }
        return false;
    }

    public static final int n(BackoffPolicy backoffPolicy) {
        backoffPolicy.getClass();
        int i2 = a0.b[backoffPolicy.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        androidx.work.impl.model.p.j();
        return 0;
    }

    public static final boolean n0(String str) {
        return str == null || str.length() == 0;
    }

    public static final androidx.compose.foundation.text.contextmenu.provider.c o(androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3 = 4;
        boolean z = (((i2 & 14) ^ 6) > 4 && ((i0) mVar).g(fVar)) || (i2 & 6) == 4;
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (z || objU == w0Var) {
            objU = new androidx.compose.foundation.text.contextmenu.provider.c(fVar);
            i0Var.t0(objU);
        }
        androidx.compose.foundation.text.contextmenu.provider.c cVar = (androidx.compose.foundation.text.contextmenu.provider.c) objU;
        boolean zG = i0Var.g(cVar);
        Object objU2 = i0Var.U();
        if (zG || objU2 == w0Var) {
            objU2 = new androidx.compose.foundation.w(cVar, i3);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.e(cVar, (Function1) objU2, i0Var);
        return cVar;
    }

    public static final ArrayList o0(JSONArray jSONArray) {
        jSONArray.getClass();
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            arrayList.add(jSONArray.getString(i2));
        }
        return arrayList;
    }

    public static final androidx.compose.ui.geometry.c p(c0 c0Var) {
        c0 c0VarY = c0Var.Y();
        return c0VarY != null ? c0VarY.G(c0Var, true) : new androidx.compose.ui.geometry.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (int) (c0Var.g() >> 32), (int) (c0Var.g() & 4294967295L));
    }

    public static final HashMap p0(String str) {
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                next.getClass();
                String string = jSONObject.getString(next);
                string.getClass();
                map.put(next, string);
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public static final androidx.compose.ui.geometry.c q(c0 c0Var, boolean z) {
        c0 c0VarO = O(c0Var);
        float fG = (int) (c0VarO.g() >> 32);
        float fG2 = (int) (c0VarO.g() & 4294967295L);
        androidx.compose.ui.geometry.c cVarG = c0VarO.G(c0Var, z);
        float f2 = cVarG.f6993a;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z) {
            if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 = 0.0f;
            }
            if (f2 > fG) {
                f2 = fG;
            }
        }
        float f4 = cVarG.b;
        if (z) {
            if (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f4 = 0.0f;
            }
            if (f4 > fG2) {
                f4 = fG2;
            }
        }
        float f5 = cVarG.f6994c;
        if (z) {
            if (f5 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f5 = 0.0f;
            }
            if (f5 <= fG) {
                fG = f5;
            }
            f5 = fG;
        }
        float f6 = cVarG.f6995d;
        if (z) {
            if (f6 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f3 = f6;
            }
            if (f3 <= fG2) {
                fG2 = f3;
            }
            f6 = fG2;
        }
        if (f2 == f5 || f4 == f6) {
            return androidx.compose.ui.geometry.c.f6992e;
        }
        long jC = c0VarO.C((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
        long jC2 = c0VarO.C((((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
        long jC3 = c0VarO.C((((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L));
        long jC4 = c0VarO.C((((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jC >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jC2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jC4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jC3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jC & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jC2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jC4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jC3 & 4294967295L));
        return new androidx.compose.ui.geometry.c(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static final String q0(Map map) {
        map.getClass();
        String string = "";
        if (map.isEmpty()) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), (String) entry.getValue());
            }
            string = JSONObjectInstrumentation.toString(jSONObject);
        } catch (JSONException unused) {
        }
        string.getClass();
        return string;
    }

    public static final okio.i0 r(n0 n0Var) {
        n0Var.getClass();
        return new okio.i0(n0Var);
    }

    public static final int r0(NetworkType networkType) {
        networkType.getClass();
        int i2 = a0.f12617c[networkType.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 3) {
            return 2;
        }
        if (i2 == 4) {
            return 3;
        }
        if (i2 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && networkType == NetworkType.TEMPORARILY_UNMETERED) {
            return 5;
        }
        kotlinx.io.a.h(networkType, "Could not convert ", " to int");
        return 0;
    }

    public static final okio.k0 s(okio.p0 p0Var) {
        p0Var.getClass();
        return new okio.k0(p0Var);
    }

    public static final int s0(OutOfQuotaPolicy outOfQuotaPolicy) {
        outOfQuotaPolicy.getClass();
        int i2 = a0.f12618d[outOfQuotaPolicy.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        androidx.work.impl.model.p.j();
        return 0;
    }

    public static final kotlinx.serialization.descriptors.g t(String str, SerialDescriptor[] serialDescriptorArr, Function1 function1) {
        if (StringsKt.T(str)) {
            com.google.gson.internal.c.t("Blank serial names are prohibited");
            return null;
        }
        kotlinx.serialization.descriptors.a aVar = new kotlinx.serialization.descriptors.a(str);
        function1.invoke(aVar);
        return new kotlinx.serialization.descriptors.g(str, kotlinx.serialization.descriptors.j.b, aVar.f88467c.size(), kotlin.collections.x.S(serialDescriptorArr), aVar);
    }

    public static final void t0(String str, int i2, Bundle bundle) {
        str.getClass();
        bundle.putInt(str, i2);
    }

    public static kotlinx.serialization.descriptors.g u(String str, SerialDescriptor[] serialDescriptorArr) {
        if (StringsKt.T(str)) {
            com.google.gson.internal.c.t("Blank serial names are prohibited");
            return null;
        }
        kotlinx.serialization.descriptors.a aVar = new kotlinx.serialization.descriptors.a(str);
        return new kotlinx.serialization.descriptors.g(str, kotlinx.serialization.descriptors.j.b, aVar.f88467c.size(), kotlin.collections.x.S(serialDescriptorArr), aVar);
    }

    public static final void u0(Bundle bundle, String str, List list) {
        str.getClass();
        list.getClass();
        bundle.putParcelableArrayList(str, com.facebook.appevents.ml.g.S(list));
    }

    public static final kotlinx.serialization.descriptors.g v(String str, com.facebook.appevents.internal.e eVar, SerialDescriptor[] serialDescriptorArr, Function1 function1) {
        if (StringsKt.T(str)) {
            com.google.gson.internal.c.t("Blank serial names are prohibited");
            return null;
        }
        if (eVar.equals(kotlinx.serialization.descriptors.j.b)) {
            com.google.gson.internal.c.t("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        kotlinx.serialization.descriptors.a aVar = new kotlinx.serialization.descriptors.a(str);
        function1.invoke(aVar);
        return new kotlinx.serialization.descriptors.g(str, eVar, aVar.f88467c.size(), kotlin.collections.x.S(serialDescriptorArr), aVar);
    }

    public static final void v0(Bundle bundle, String str, Bundle bundle2) {
        str.getClass();
        bundle2.getClass();
        bundle.putBundle(str, bundle2);
    }

    public static kotlinx.serialization.descriptors.g w(String str, com.facebook.appevents.internal.e eVar, SerialDescriptor[] serialDescriptorArr) {
        if (StringsKt.T(str)) {
            com.google.gson.internal.c.t("Blank serial names are prohibited");
            return null;
        }
        if (eVar.equals(kotlinx.serialization.descriptors.j.b)) {
            com.google.gson.internal.c.t("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        kotlinx.serialization.descriptors.a aVar = new kotlinx.serialization.descriptors.a(str);
        return new kotlinx.serialization.descriptors.g(str, eVar, aVar.f88467c.size(), kotlin.collections.x.S(serialDescriptorArr), aVar);
    }

    public static final void w0(Bundle bundle, String str, List list) {
        str.getClass();
        list.getClass();
        bundle.putStringArrayList(str, com.facebook.appevents.ml.g.S(list));
    }

    public static final LinkedHashSet x(byte[] bArr) throws IOException {
        bArr.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i2 = objectInputStream.readInt();
                    for (int i3 = 0; i3 < i2; i3++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z = objectInputStream.readBoolean();
                        uri.getClass();
                        linkedHashSet.add(new androidx.work.d(z, uri));
                    }
                    objectInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(objectInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            byteArrayInputStream.close();
            return linkedHashSet;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                com.facebook.appevents.c.j(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    public static final String x0(InputStream inputStream) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        InputStreamReader inputStreamReader;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                inputStreamReader = new InputStreamReader(bufferedInputStream);
                try {
                    StringBuilder sb = new StringBuilder();
                    char[] cArr = new char[Barcode.FORMAT_PDF417];
                    while (true) {
                        int i2 = inputStreamReader.read(cArr);
                        if (i2 == -1) {
                            String string = sb.toString();
                            C(bufferedInputStream);
                            C(inputStreamReader);
                            return string;
                        }
                        sb.append(cArr, 0, i2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C(bufferedInputStream);
                    C(inputStreamReader);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamReader = null;
            }
        } catch (Throwable th4) {
            bufferedInputStream = null;
            th = th4;
            inputStreamReader = null;
        }
    }

    public static final void y(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            kotlinx.io.a.i(defpackage.w.g(i2, i3, "index: ", ", size: "));
        }
    }

    public static final androidx.compose.ui.unit.l y0(androidx.compose.ui.geometry.c cVar) {
        return new androidx.compose.ui.unit.l(Math.round(cVar.f6993a), Math.round(cVar.b), Math.round(cVar.f6994c), Math.round(cVar.f6995d));
    }

    public static final void z(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            kotlinx.io.a.i(defpackage.w.g(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void z0(JSONObject jSONObject, c cVar, String str, boolean z, Context context) {
        String strQ0;
        context.getClass();
        FeatureManager$Feature featureManager$Feature = FeatureManager$Feature.ServiceUpdateCompliance;
        if (!l.b(featureManager$Feature)) {
            jSONObject.put("anon_id", str);
        }
        jSONObject.put("application_tracking_enabled", !z);
        com.facebook.k kVar = com.facebook.k.f16347a;
        jSONObject.put("advertiser_id_collection_enabled", com.facebook.w.b());
        Object string = null;
        if (cVar != null) {
            if (l.b(featureManager$Feature) && (Build.VERSION.SDK_INT < 31 || !m0(context) || !cVar.f16271e)) {
                jSONObject.put("anon_id", str);
            }
            if (cVar.f16269c != null && (!l.b(featureManager$Feature) || Build.VERSION.SDK_INT < 31 || !m0(context) || !cVar.f16271e)) {
                jSONObject.put("attribution", cVar.f16269c);
            }
            if (cVar.a() != null) {
                jSONObject.put("advertiser_id", cVar.a());
                jSONObject.put("advertiser_tracking_enabled", !cVar.f16271e);
            }
            if (!cVar.f16271e) {
                com.facebook.appevents.o oVar = com.facebook.appevents.o.f16203a;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.o.class)) {
                    strQ0 = null;
                } else {
                    try {
                        if (!com.facebook.appevents.o.f16204c.get()) {
                            oVar.b();
                        }
                        HashMap map = new HashMap();
                        map.putAll(com.facebook.appevents.o.f16205d);
                        map.putAll(oVar.a());
                        strQ0 = q0(map);
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.o.class);
                        strQ0 = null;
                    }
                }
                if (strQ0.length() != 0) {
                    jSONObject.put("ud", strQ0);
                }
            }
            Object obj = cVar.f16270d;
            if (obj != null) {
                jSONObject.put("installer_package", obj);
            }
        }
        com.facebook.appevents.internal.g gVarA = com.facebook.appevents.internal.g.b.a();
        if (gVarA != null && !com.facebook.internal.instrument.crashshield.a.f16296a.contains(gVarA)) {
            try {
                string = gVarA.a().getString("campaign_ids", null);
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, gVarA);
            }
        }
        if (string != null) {
            jSONObject.put("campaign_ids", string);
        }
    }
}
