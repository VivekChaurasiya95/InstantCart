package androidx.compose.ui.graphics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import kotlin.Result;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f7018a = 0;
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f7019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f7020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f7021e;

    public static int a(Context context, String str) {
        if (str == null) {
            com.google.gson.internal.c.s("permission must be non-null");
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return new androidx.core.app.a1(context).b.areNotificationsEnabled() ? 0 : -1;
    }

    public static ColorStateList b(Context context, int i2) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        androidx.core.content.res.h hVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        androidx.core.content.res.i iVar = new androidx.core.content.res.i(resources, theme);
        synchronized (androidx.core.content.res.m.f9737c) {
            try {
                SparseArray sparseArray = (SparseArray) androidx.core.content.res.m.b.get(iVar);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (hVar = (androidx.core.content.res.h) sparseArray.get(i2)) == null) {
                    colorStateList = null;
                } else {
                    if (hVar.b.equals(resources.getConfiguration())) {
                        if (theme != null || hVar.f9730c != 0) {
                            if (theme == null || hVar.f9730c != theme.hashCode()) {
                            }
                        }
                        colorStateList = hVar.f9729a;
                    }
                    sparseArray.remove(i2);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = androidx.core.content.res.m.f9736a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i2, typedValue, true);
        int i3 = typedValue.type;
        if (i3 < 28 || i3 > 31) {
            try {
                colorStateListA = androidx.core.content.res.c.a(resources, resources.getXml(i2), theme);
            } catch (Exception e2) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e2);
            }
        }
        if (colorStateListA == null) {
            return androidx.core.content.res.k.b(i2, theme, resources);
        }
        synchronized (androidx.core.content.res.m.f9737c) {
            try {
                WeakHashMap weakHashMap = androidx.core.content.res.m.b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(iVar);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(iVar, sparseArray2);
                }
                sparseArray2.append(i2, new androidx.core.content.res.h(colorStateListA, iVar.f9731a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    public static ContentCaptureSession c(View view) {
        return view.getContentCaptureSession();
    }

    public static Executor d(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? androidx.compose.foundation.text.contextmenu.internal.z.s(context) : in.swiggy.android.accounts.utils.b.h(new Handler(context.getMainLooper()));
    }

    public static String e(Context context) {
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (com.google.android.gms.ads.y.o(context, str) == 0) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            str = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
            if (com.google.android.gms.ads.y.o(context, str) == 0) {
                return str;
            }
        }
        kotlinx.io.a.s(defpackage.w.D("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
        return null;
    }

    public static Insets f(int i2, int i3, int i4, int i5) {
        return Insets.of(i2, i3, i4, i5);
    }

    public static void g() {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            kotlin.k kVar = Result.b;
            if (b) {
                Trace.endSection();
                b = false;
            }
            Trace.beginAsyncSection("SC_AppOnCreateEndToActivityOnCreate", 0);
            f7019c = true;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    public static void h() {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            kotlin.k kVar = Result.b;
            Trace.endAsyncSection("SC_ContentProviderToAppOnCreate", 0);
            Trace.beginSection("SC_AppOnCreate");
            b = true;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    public static void i() {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            kotlin.k kVar = Result.b;
            if (f7019c) {
                Trace.endAsyncSection("SC_AppOnCreateEndToActivityOnCreate", 0);
                f7019c = false;
                Trace.beginAsyncSection("SC_ActivityOnCreateToOnResumeStart", 0);
                f7020d = true;
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    public static void j() {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            kotlin.k kVar = Result.b;
            if (f7020d) {
                Trace.endAsyncSection("SC_ActivityOnCreateToOnResumeStart", 0);
                f7020d = false;
                Trace.beginAsyncSection("SC_ActivityOnResume", 0);
                f7021e = true;
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    public static void k() {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            kotlin.k kVar = Result.b;
            if (f7021e) {
                Trace.endAsyncSection("SC_ActivityOnResume", 0);
                f7021e = false;
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    public static void l() {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            kotlin.k kVar = Result.b;
            Trace.beginAsyncSection("SC_ContentProviderToAppOnCreate", 0);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    public static Intent m(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i2) {
        int i3 = i2 & 2;
        if (i3 == 0 && (i2 & 4) == 0) {
            com.google.gson.internal.c.t("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
            return null;
        }
        if (i3 != 0 && (i2 & 4) != 0) {
            com.google.gson.internal.c.t("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
            return null;
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33) {
            return androidx.appcompat.app.d0.G(context, broadcastReceiver, intentFilter, str, handler, i2);
        }
        if (i4 >= 26) {
            return androidx.appcompat.app.d0.F(context, broadcastReceiver, intentFilter, str, handler, i2);
        }
        return ((i2 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler) : context.registerReceiver(broadcastReceiver, intentFilter, e(context), handler);
    }

    public static void n(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i2) {
        m(context, broadcastReceiver, intentFilter, null, null, i2);
    }

    public static final BlendMode o(int i2) {
        if (i2 == 0) {
            return BlendMode.CLEAR;
        }
        if (i2 == 1) {
            return BlendMode.SRC;
        }
        if (i2 == 2) {
            return BlendMode.DST;
        }
        if (i2 == 3) {
            return BlendMode.SRC_OVER;
        }
        if (i2 == 4) {
            return BlendMode.DST_OVER;
        }
        if (i2 == 5) {
            return BlendMode.SRC_IN;
        }
        if (i2 == 6) {
            return BlendMode.DST_IN;
        }
        if (i2 == 7) {
            return BlendMode.SRC_OUT;
        }
        if (i2 == 8) {
            return BlendMode.DST_OUT;
        }
        if (i2 == 9) {
            return BlendMode.SRC_ATOP;
        }
        if (i2 == 10) {
            return BlendMode.DST_ATOP;
        }
        if (i2 == 11) {
            return BlendMode.XOR;
        }
        if (i2 == 12) {
            return BlendMode.PLUS;
        }
        if (i2 == 13) {
            return BlendMode.MODULATE;
        }
        if (i2 == 14) {
            return BlendMode.SCREEN;
        }
        if (i2 == 15) {
            return BlendMode.OVERLAY;
        }
        if (i2 == 16) {
            return BlendMode.DARKEN;
        }
        if (i2 == 17) {
            return BlendMode.LIGHTEN;
        }
        if (i2 == 18) {
            return BlendMode.COLOR_DODGE;
        }
        if (i2 == 19) {
            return BlendMode.COLOR_BURN;
        }
        if (i2 == 20) {
            return BlendMode.HARD_LIGHT;
        }
        if (i2 == 21) {
            return BlendMode.SOFT_LIGHT;
        }
        if (i2 == 22) {
            return BlendMode.DIFFERENCE;
        }
        if (i2 == 23) {
            return BlendMode.EXCLUSION;
        }
        if (i2 == 24) {
            return BlendMode.MULTIPLY;
        }
        if (i2 == 25) {
            return BlendMode.HUE;
        }
        if (i2 == 26) {
            return BlendMode.SATURATION;
        }
        if (i2 == 27) {
            return BlendMode.COLOR;
        }
        return i2 == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final PorterDuff.Mode p(int i2) {
        if (i2 == 0) {
            return PorterDuff.Mode.CLEAR;
        }
        if (i2 == 1) {
            return PorterDuff.Mode.SRC;
        }
        if (i2 == 2) {
            return PorterDuff.Mode.DST;
        }
        if (i2 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i2 == 4) {
            return PorterDuff.Mode.DST_OVER;
        }
        if (i2 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i2 == 6) {
            return PorterDuff.Mode.DST_IN;
        }
        if (i2 == 7) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if (i2 == 8) {
            return PorterDuff.Mode.DST_OUT;
        }
        if (i2 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if (i2 == 10) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if (i2 == 11) {
            return PorterDuff.Mode.XOR;
        }
        if (i2 == 12) {
            return PorterDuff.Mode.ADD;
        }
        if (i2 == 14) {
            return PorterDuff.Mode.SCREEN;
        }
        if (i2 == 15) {
            return PorterDuff.Mode.OVERLAY;
        }
        if (i2 == 16) {
            return PorterDuff.Mode.DARKEN;
        }
        if (i2 == 17) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return i2 == 13 ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}
