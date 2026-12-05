package com.facebook.appevents.internal;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.r;
import androidx.compose.foundation.text.l0;
import androidx.compose.runtime.composer.gapbuffer.changelist.n0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.p0;
import androidx.compose.ui.graphics.q0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.q;
import androidx.compose.ui.text.font.b0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.concurrent.futures.o;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o0;
import androidx.core.view.o2;
import androidx.core.view.x0;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.impl.model.z;
import androidx.work.s;
import androidx.work.t;
import androidx.work.u;
import androidx.work.y;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.compose.theme.c0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.f0;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.compose.theme.n;
import in.swiggy.android.dls.compose.theme.p;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.feature.chatbubble.FloatingBubbleService;
import in.swiggy.android.mvvm.viewmodels.a0;
import in.swiggy.android.overlay.data.OverlayRemovalState;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.services.RegistrationWorker;
import in.swiggy.android.tejas.feature.listing.v;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16156a = 29;

    public static final View A(Activity activity) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class) || activity == null) {
            return null;
        }
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, e.class);
            return null;
        }
    }

    public static final int B(in.swiggy.android.mvvm.services.k kVar, float f2, in.swiggy.android.commons.utils.a aVar) {
        int i2;
        if (f2 < 805.0f) {
            i2 = in.swiggy.android.nux.d.dimen_108dp;
        } else {
            in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar;
            if (com.bumptech.glide.d.c0(dVar.a())) {
                i2 = in.swiggy.android.nux.d.dimen_288dp;
            } else if (com.bumptech.glide.d.Z(dVar.a())) {
                i2 = f2 >= 900.0f ? in.swiggy.android.nux.d.dimen_386dp : in.swiggy.android.nux.d.dimen_288dp;
            } else {
                i2 = in.swiggy.android.commonsui.ui.g.dimen_170dp;
            }
        }
        return kVar.n(i2);
    }

    public static String C(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return "TRuntime.".concat(str);
        }
        String strConcat = "TRuntime.".concat(str);
        return strConcat.length() > 23 ? strConcat.substring(0, 23) : strConcat;
    }

    public static void D() {
        View view = FloatingBubbleService.f47838m;
        if (view != null) {
            if (view == null) {
                Intrinsics.l("bubbleView");
                throw null;
            }
            if (view.getVisibility() == 0) {
                View view2 = FloatingBubbleService.f47838m;
                if (view2 == null) {
                    Intrinsics.l("bubbleView");
                    throw null;
                }
                if (view2.getWindowToken() != null) {
                    WindowManager windowManager = FloatingBubbleService.f47837l;
                    if (windowManager == null) {
                        Intrinsics.l("windowManager");
                        throw null;
                    }
                    View view3 = FloatingBubbleService.f47838m;
                    if (view3 != null) {
                        windowManager.removeView(view3);
                    } else {
                        Intrinsics.l("bubbleView");
                        throw null;
                    }
                }
            }
        }
    }

    public static void E(Context context, View view) {
        if (context == null || view == null || view.getWindowToken() == null) {
            return;
        }
        F(context, view.getWindowToken());
    }

    public static void F(Context context, IBinder iBinder) {
        if (context == null || iBinder == null) {
            return;
        }
        ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(iBinder, 0);
    }

    public static final void G(a0 a0Var) {
        dagger.a aVar = a0Var.f57996j;
        if (aVar == null) {
            Intrinsics.l("overlayUseCase");
            throw null;
        }
        if (!((in.swiggy.android.overlay.handler.b) aVar.get()).e()) {
            if (a0Var.g()) {
                a0Var.d().t(Boolean.FALSE);
                a0Var.c().t(Boolean.TRUE);
                return;
            }
            return;
        }
        dagger.a aVar2 = a0Var.f57996j;
        if (aVar2 == null) {
            Intrinsics.l("overlayUseCase");
            throw null;
        }
        Object obj = aVar2.get();
        obj.getClass();
        ((in.swiggy.android.overlay.handler.b) obj).a(new in.swiggy.android.overlay.data.g(OverlayType.REFUND_OVERLAY, OverlayRemovalState.ALL_SCREENS), false);
    }

    public static final void H(int i2, ObservableField observableField, ObservableField observableField2, ObservableField observableField3, ObservableField observableField4, in.swiggy.android.mvvm.services.k kVar, float f2, in.swiggy.android.commons.utils.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.android.differentialapps.b bVar) {
        observableField2.getClass();
        observableField4.getClass();
        kVar.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        if (observableField != null) {
            observableField.f(Integer.valueOf(i2));
        }
        observableField2.f(Integer.valueOf(f2 < 805.0f ? (i2 / 4) - 50 : (i2 / 2) - 100));
        if (observableField3 != null) {
            observableField3.f(Integer.valueOf(f2 < 805.0f ? ((in.swiggy.android.differentialapps.c) bVar).a().f41489c : ((in.swiggy.android.differentialapps.c) bVar).a().b));
        }
        observableField4.f(Integer.valueOf(B(kVar, f2, aVar)));
    }

    public static final boolean I() {
        String str = Build.FINGERPRINT;
        str.getClass();
        if (x.x(str, "generic", false) || x.x(str, "unknown", false)) {
            return true;
        }
        String str2 = Build.MODEL;
        str2.getClass();
        if (StringsKt.K(str2, "google_sdk", false) || StringsKt.K(str2, "Emulator", false) || StringsKt.K(str2, "Android SDK built for x86", false)) {
            return true;
        }
        String str3 = Build.MANUFACTURER;
        str3.getClass();
        if (StringsKt.K(str3, "Genymotion", false)) {
            return true;
        }
        String str4 = Build.BRAND;
        str4.getClass();
        if (x.x(str4, "generic", false)) {
            String str5 = Build.DEVICE;
            str5.getClass();
            if (x.x(str5, "generic", false)) {
                return true;
            }
        }
        return "google_sdk".equals(Build.PRODUCT);
    }

    public static final boolean J(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.a aVar) {
        cVar.getClass();
        kVar.getClass();
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        float fC = bVar.b.c() / bVar.t();
        return ((fC - (((float) B(kVar, fC, aVar)) / bVar.t())) - (((float) (kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp) + kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp))) / bVar.t())) - (((float) kVar.n(in.swiggy.android.commonsui.ui.g.dimen_66dp)) / bVar.t()) < 275.0f;
    }

    public static boolean K(Uri uri) {
        return uri != null && FirebaseAnalytics.Param.CONTENT.equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static final boolean L(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        return com.facebook.appevents.j.O(iFeatureFlags.getValue("xp_notification_reachability"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
    }

    public static void M(Context context, IFeatureFlags iFeatureFlags) {
        context.getClass();
        iFeatureFlags.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        Object objY = m.y(applicationContext, m.o0(iFeatureFlags));
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.CONNECTED;
        androidx.work.e eVar = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        t tVar = new t(RegistrationWorker.class);
        tVar.f12388c.f12662j = eVar;
        m.m(objY, "RegIntentService", ExistingWorkPolicy.REPLACE, (u) tVar.b());
    }

    public static final y N(s sVar, String str, r rVar, Function0 function0) {
        sVar.getClass();
        rVar.getClass();
        MutableLiveData mutableLiveData = new MutableLiveData(y.f12909c);
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = androidx.camera.camera2.internal.l.class;
        try {
            rVar.execute(new androidx.compose.foundation.text.r(sVar, str, function0, mutableLiveData, jVar));
            Unit unit = Unit.f87273a;
            if (unit != null) {
                jVar.f8880a = unit;
            }
        } catch (Exception e2) {
            mVar.a(e2);
        }
        return new y(mutableLiveData, mVar);
    }

    public static final void O(SharedPreferences sharedPreferences, String str, Object obj) {
        sharedPreferences.getClass();
        if (obj instanceof String) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.getClass();
            editorEdit.putString(str, (String) obj);
            editorEdit.commit();
            return;
        }
        if (obj instanceof Integer) {
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            editorEdit2.getClass();
            editorEdit2.putInt(str, ((Number) obj).intValue());
            editorEdit2.commit();
            return;
        }
        if (obj instanceof Boolean) {
            SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
            editorEdit3.getClass();
            editorEdit3.putBoolean(str, ((Boolean) obj).booleanValue());
            editorEdit3.commit();
            return;
        }
        if (obj instanceof Float) {
            SharedPreferences.Editor editorEdit4 = sharedPreferences.edit();
            editorEdit4.getClass();
            editorEdit4.putFloat(str, ((Number) obj).floatValue());
            editorEdit4.commit();
            return;
        }
        if (!(obj instanceof Long)) {
            kotlinx.io.a.y("not yet implemented");
            return;
        }
        SharedPreferences.Editor editorEdit5 = sharedPreferences.edit();
        editorEdit5.getClass();
        editorEdit5.putLong(str, ((Number) obj).longValue());
        editorEdit5.commit();
    }

    public static final void P(SharedPreferences sharedPreferences, String str, Object obj) {
        sharedPreferences.getClass();
        str.getClass();
        if (obj instanceof String) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.getClass();
            editorEdit.putString(str, (String) obj);
            editorEdit.apply();
            return;
        }
        if (obj instanceof Integer) {
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            editorEdit2.getClass();
            editorEdit2.putInt(str, ((Number) obj).intValue());
            editorEdit2.apply();
            return;
        }
        if (obj instanceof Boolean) {
            SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
            editorEdit3.getClass();
            editorEdit3.putBoolean(str, ((Boolean) obj).booleanValue());
            editorEdit3.apply();
            return;
        }
        if (obj instanceof Float) {
            SharedPreferences.Editor editorEdit4 = sharedPreferences.edit();
            editorEdit4.getClass();
            editorEdit4.putFloat(str, ((Number) obj).floatValue());
            editorEdit4.apply();
            return;
        }
        if (!(obj instanceof Long)) {
            kotlinx.io.a.y("not yet implemented");
            return;
        }
        SharedPreferences.Editor editorEdit5 = sharedPreferences.edit();
        editorEdit5.getClass();
        editorEdit5.putLong(str, ((Number) obj).longValue());
        editorEdit5.apply();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    public static final int Q(String str, int i2) {
        Object failure;
        Integer num;
        int color;
        Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{2}){0,1}(?:[0-9a-fA-F]{3}){1,2}$");
        try {
            kotlin.k kVar = Result.b;
            if (str != null) {
                if (patternCompile.matcher(str).matches()) {
                    color = Color.parseColor(str);
                } else if (patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str)).matches()) {
                    color = Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str));
                }
                failure = Integer.valueOf(color);
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                num = (Integer) failure;
                if (num != null) {
                    return num.intValue();
                }
                return i2;
            }
            color = i2;
            failure = Integer.valueOf(color);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        num = (Integer) failure;
        if (num != null) {
            return num.intValue();
        }
        return i2;
    }

    public static final void R(n0 n0Var, int i2, Object obj) {
        n0Var.f6359h[(n0Var.f6360i - n0Var.f6355d[n0Var.f6356e - 1].b) + i2] = obj;
    }

    public static final void S(n0 n0Var, int i2, Object obj, int i3, Object obj2) {
        int i4 = n0Var.f6360i - n0Var.f6355d[n0Var.f6356e - 1].b;
        Object[] objArr = n0Var.f6359h;
        objArr[i2 + i4] = obj;
        objArr[i4 + i3] = obj2;
    }

    public static final void T(n0 n0Var, Object obj, Object obj2, Object obj3) {
        int i2 = n0Var.f6360i - n0Var.f6355d[n0Var.f6356e - 1].b;
        Object[] objArr = n0Var.f6359h;
        objArr[i2] = obj;
        objArr[i2 + 1] = obj2;
        objArr[i2 + 2] = obj3;
    }

    public static void U(View view, com.google.android.material.shape.i iVar) {
        com.google.android.material.elevation.a aVar = iVar.f22313a.b;
        if (aVar == null || !aVar.f22118a) {
            return;
        }
        float fE = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = x0.f10008a;
            fE += o0.e((View) parent);
        }
        com.google.android.material.shape.h hVar = iVar.f22313a;
        if (hVar.f22311l != fE) {
            hVar.f22311l = fE;
            iVar.t();
        }
    }

    public static final void V(Window window, int i2) {
        com.facebook.appevents.cloudbridge.c m2Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 30) {
            if (window != null) {
                window.setStatusBarColor(i2);
            }
            if (window != null) {
                window.clearFlags(67108864);
            }
            if (window != null) {
                window.addFlags(Integer.MIN_VALUE);
            }
        } else if (i3 >= 30 && window != null) {
            window.setStatusBarColor(i2);
        }
        if (window != null) {
            androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(window.getDecorView());
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i4 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i4 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.Z(true);
            com.facebook.appevents.c.b0(window, true);
        }
    }

    public static final boolean W(in.swiggy.android.repositories.interfaces.b bVar) {
        return ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("remove_optional_email_id", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
    }

    public static final double X(long j2) {
        return ((j2 >>> 11) * 2048.0d) + (j2 & 2047);
    }

    public static final String Y(int i2, long j2) {
        if (j2 >= 0) {
            String string = Long.toString(j2, CharsKt.checkRadix(i2));
            string.getClass();
            return string;
        }
        long j3 = i2;
        long j4 = ((j2 >>> 1) / j3) << 1;
        long j5 = j2 - (j4 * j3);
        if (j5 >= j3) {
            j5 -= j3;
            j4++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j4, CharsKt.checkRadix(i2));
        string2.getClass();
        sb.append(string2);
        String string3 = Long.toString(j5, CharsKt.checkRadix(i2));
        string3.getClass();
        sb.append(string3);
        return sb.toString();
    }

    public static final androidx.compose.ui.graphics.c a(androidx.compose.ui.graphics.i iVar) {
        Canvas canvas = androidx.compose.ui.graphics.d.f7078a;
        androidx.compose.ui.graphics.c cVar = new androidx.compose.ui.graphics.c();
        cVar.f7024a = new Canvas(androidx.compose.ui.autofill.s.a(iVar));
        return cVar;
    }

    public static b0 b(int i2, androidx.compose.ui.text.font.t tVar, int i3) {
        if ((i3 & 2) != 0) {
            tVar = androidx.compose.ui.text.font.t.f8453g;
        }
        return new b0(i2, tVar, 0, new androidx.compose.ui.text.font.s(new androidx.compose.ui.text.font.r[0]));
    }

    public static final void c(q qVar, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        final q qVar2;
        final androidx.compose.runtime.internal.f fVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(790527681);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(fVar) ? 32 : 16;
        }
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.o(null, w0.f6820c);
                i0Var.t0(objU);
            }
            final h1 h1Var = (h1) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new l0(i4, h1Var);
                i0Var.t0(objU2);
            }
            final Function0 function0 = (Function0) objU2;
            androidx.compose.ui.window.v vVar = androidx.compose.foundation.text.contextmenu.internal.o.f4632a;
            final androidx.compose.foundation.text.contextmenu.provider.c cVarO = com.facebook.internal.x.o(androidx.compose.foundation.text.contextmenu.internal.k.b, i0Var, 6);
            qVar2 = qVar;
            fVar2 = fVar;
            androidx.compose.runtime.j.b(new w1[]{androidx.compose.foundation.text.contextmenu.provider.g.b.a(com.facebook.appevents.cloudbridge.c.Q(function0, i0Var, 2)), androidx.compose.foundation.text.contextmenu.provider.g.f4681a.a(cVarO)}, androidx.compose.runtime.internal.g.d(1070596993, new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object objU3 = i0Var2.U();
                        if (objU3 == androidx.compose.runtime.l.f6605a) {
                            objU3 = new t(0, h1Var);
                            i0Var2.t0(objU3);
                        }
                        androidx.compose.ui.q qVarB = j1.b(qVar2, (Function1) objU3);
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarB);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function1 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                        fVar2.invoke(i0Var2, 0);
                        cVarO.b(function0, i0Var2, 6);
                        i0Var2.s(true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 56);
        } else {
            qVar2 = qVar;
            fVar2 = fVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.internal.r(qVar2, fVar2, i2, i4);
        }
    }

    public static final void d(q qVar, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(155925518);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(fVar) ? 32 : 16;
        }
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z = i0Var.k(androidx.compose.foundation.text.contextmenu.provider.g.f4681a) != null;
            boolean z2 = i0Var.k(androidx.compose.foundation.text.contextmenu.provider.g.b) != null;
            if (z && z2) {
                i0Var.j0(-1977187922);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                fVar.invoke(i0Var, Integer.valueOf((i3 >> 3) & 14));
                i0Var.s(true);
                i0Var.s(false);
            } else if (z) {
                i0Var.j0(-1976997706);
                com.facebook.appevents.cloudbridge.c.c(qVar, fVar, i0Var, i3 & 126);
                i0Var.s(false);
            } else if (z2) {
                i0Var.j0(-1976846922);
                androidx.compose.foundation.text.contextmenu.internal.o.d(qVar, fVar, i0Var, i3 & 126);
                i0Var.s(false);
            } else {
                i0Var.j0(-1976716505);
                c(qVar, fVar, i0Var, i3 & 126);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.internal.r(qVar, fVar, i2, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x010b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0123  */
    /* JADX WARN: Code duplicated, block: B:65:0x0125  */
    public static final void e(ThemeColorMode themeColorMode, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Object obj;
        j0 j0Var;
        j0 j0VarA;
        int i4;
        in.swiggy.android.dls.compose.theme.b0 b0Var;
        boolean z;
        themeColorMode.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-952769078);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.e(themeColorMode.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(fVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && i0Var.I()) {
            i0Var.c0();
        } else {
            int[] iArr = f0.f44720a;
            switch (iArr[themeColorMode.ordinal()]) {
                case 1:
                    z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.s.f44858a;
                    break;
                case 2:
                    z2 z2Var2 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = p.f44822a;
                    break;
                case 3:
                    z2 z2Var3 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.t.b;
                    break;
                case 4:
                    z2 z2Var4 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = n.b;
                    break;
                case 5:
                    z2 z2Var5 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.m.b;
                    break;
                case 6:
                    z2 z2Var6 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.u.b;
                    break;
                case 7:
                    z2 z2Var7 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.q.b;
                    break;
                case 8:
                    z2 z2Var8 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.e.b;
                    break;
                case 9:
                    z2 z2Var9 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.f.b;
                    break;
                case 10:
                    z2 z2Var10 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.g.b;
                    break;
                case 11:
                    z2 z2Var11 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.d.b;
                    break;
                case 12:
                    z2 z2Var12 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.r.f44846a;
                    break;
                case 13:
                    z2 z2Var13 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.h.b;
                    break;
                case 14:
                    z2 z2Var14 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.c.b;
                    break;
                case 15:
                    z2 z2Var15 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.o.b;
                    break;
                case 16:
                    z2 z2Var16 = in.swiggy.android.dls.compose.theme.i0.b;
                    obj = in.swiggy.android.dls.compose.theme.l.b;
                    break;
                default:
                    androidx.work.impl.model.p.j();
                    return;
            }
            int i5 = iArr[themeColorMode.ordinal()];
            if (i5 != 6) {
                if (i5 != 16) {
                    j0VarA = k0.a();
                } else {
                    j0 j0VarA2 = k0.a();
                    j0Var = new j0(j0VarA2.f44772a, j0VarA2.b, j0VarA2.f44773c, j0VarA2.f44774d, j0VarA2.f44775e, j0VarA2.f44776f, j0VarA2.f44777g, in.swiggy.android.dls.h.corner_radius_gen_ai_rounded);
                }
                i4 = iArr[themeColorMode.ordinal()];
                if (i4 != 2 || i4 == 5 || i4 == 14 || i4 == 11 || i4 == 12) {
                    z2 z2Var17 = c0.f44682a;
                    b0Var = new in.swiggy.android.dls.compose.theme.b0(in.swiggy.android.dls.i.imagecard_placeholder_dark);
                } else {
                    z2 z2Var18 = c0.f44682a;
                    b0Var = new in.swiggy.android.dls.compose.theme.b0(in.swiggy.android.dls.i.imagecard_placeholder_light);
                }
                g0 g0VarA = in.swiggy.android.dls.compose.theme.l0.a();
                z2 z2Var19 = e0.f44707a;
                d0 d0Var = new d0();
                if (themeColorMode == ThemeColorMode.POP) {
                    z = true;
                } else {
                    z = false;
                }
                androidx.compose.runtime.j.b(new w1[]{in.swiggy.android.dls.compose.theme.i0.b.a(obj), in.swiggy.android.dls.compose.theme.l0.f44793a.a(g0VarA), e0.f44707a.a(d0Var), k0.f44780a.a(j0VarA), c0.f44682a.a(b0Var), in.swiggy.android.dls.compose.theme.v.b.a(Boolean.valueOf(z))}, fVar, i0Var, (i3 & 112) | 8);
            } else {
                z2 z2Var20 = k0.f44780a;
                int i6 = in.swiggy.android.dls.h.corner_radius_xxx_small;
                int i7 = in.swiggy.android.dls.h.corner_radius_xx_large;
                j0Var = new j0(i6, i7, i7, i7, i7, i7, in.swiggy.android.dls.h.corner_radius_fifty_percent, i7);
            }
            j0VarA = j0Var;
            i4 = iArr[themeColorMode.ordinal()];
            if (i4 != 2) {
                z2 z2Var110 = c0.f44682a;
                b0Var = new in.swiggy.android.dls.compose.theme.b0(in.swiggy.android.dls.i.imagecard_placeholder_dark);
            } else {
                z2 z2Var111 = c0.f44682a;
                b0Var = new in.swiggy.android.dls.compose.theme.b0(in.swiggy.android.dls.i.imagecard_placeholder_dark);
            }
            g0 g0VarA2 = in.swiggy.android.dls.compose.theme.l0.a();
            z2 z2Var112 = e0.f44707a;
            d0 d0Var2 = new d0();
            if (themeColorMode == ThemeColorMode.POP) {
                z = true;
            } else {
                z = false;
            }
            androidx.compose.runtime.j.b(new w1[]{in.swiggy.android.dls.compose.theme.i0.b.a(obj), in.swiggy.android.dls.compose.theme.l0.f44793a.a(g0VarA2), e0.f44707a.a(d0Var2), k0.f44780a.a(j0VarA), c0.f44682a.a(b0Var), in.swiggy.android.dls.compose.theme.v.b.a(Boolean.valueOf(z))}, fVar, i0Var, (i3 & 112) | 8);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.u(themeColorMode, fVar, i2, 3);
        }
    }

    public static androidx.navigation.o0 f(TypedValue typedValue, androidx.navigation.o0 o0Var, androidx.navigation.o0 o0Var2, String str, String str2) throws XmlPullParserException {
        if (o0Var == null || o0Var == o0Var2) {
            return o0Var == null ? o0Var2 : o0Var;
        }
        StringBuilder sbW = w.w("Type is ", str, " but found ", str2, ComposeSessionReplayConstants.Formats.COLON_SPACE);
        sbW.append(typedValue.data);
        throw new XmlPullParserException(sbW.toString());
    }

    public static void g(dagger.android.b bVar, String str, Class cls) {
        if (bVar == null) {
            if (!str.contains("%s")) {
                com.google.gson.internal.c.t("errorMessageTemplate has no format specifiers");
            } else if (str.indexOf("%s") == str.lastIndexOf("%s")) {
                com.google.gson.internal.c.s(str.replace("%s", String.valueOf(cls.getCanonicalName())));
            } else {
                com.google.gson.internal.c.t("errorMessageTemplate has more than one format specifier");
            }
        }
    }

    public static void h(Object obj, String str) {
        if (obj != null) {
            return;
        }
        com.google.gson.internal.c.s(str);
    }

    public static void i(Object obj) {
        if (obj != null) {
            return;
        }
        com.google.gson.internal.c.s("Cannot return null from a non-@Nullable @Provides method");
    }

    public static final int j(androidx.sqlite.c cVar, String str) {
        cVar.getClass();
        int columnCount = cVar.getColumnCount();
        int i2 = 0;
        while (true) {
            if (i2 >= columnCount) {
                i2 = -1;
                break;
            }
            if (str.equals(cVar.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        String strE = w.e('`', "`", str);
        int columnCount2 = cVar.getColumnCount();
        int i3 = 0;
        while (true) {
            if (i3 >= columnCount2) {
                i3 = -1;
                break;
            }
            if (strE.equals(cVar.getColumnName(i3))) {
                break;
            }
            i3++;
        }
        if (i3 >= 0) {
            return i3;
        }
        if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
            int columnCount3 = cVar.getColumnCount();
            String strConcat = CLConstants.DOT_SALT_DELIMETER.concat(str);
            String strE2 = w.e('`', CLConstants.DOT_SALT_DELIMETER, str);
            for (int i4 = 0; i4 < columnCount3; i4++) {
                String columnName = cVar.getColumnName(i4);
                if (columnName.length() >= str.length() + 2 && (x.p(columnName, strConcat, false) || (columnName.charAt(0) == '`' && x.p(columnName, strE2, false)))) {
                    return i4;
                }
            }
        }
        return -1;
    }

    public static Handler k(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return in.swiggy.android.utils.c0.b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e2) {
            e = e2;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e3) {
            e = e3;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e4) {
            e = e4;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e5) {
            Throwable cause = e5.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            kotlinx.io.a.n(cause);
            return null;
        }
    }

    public static com.facebook.appevents.f l(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new com.google.android.material.shape.l() : new com.google.android.material.shape.d();
        }
        return new com.google.android.material.shape.l();
    }

    public static void m(Object obj, String str, String str2) {
        String strC = C(str);
        if (Log.isLoggable(strC, 3)) {
            LogInstrumentation.d(strC, String.format(str2, obj));
        }
    }

    public static final void n() {
        Build.MANUFACTURER.getClass();
    }

    public static final void o(androidx.compose.ui.graphics.drawscope.d dVar, androidx.compose.ui.graphics.layer.b bVar) {
        boolean z;
        float f2;
        androidx.compose.ui.graphics.y yVarK = dVar.x0().k();
        androidx.compose.ui.graphics.layer.b bVar2 = (androidx.compose.ui.graphics.layer.b) dVar.x0().f12685c;
        androidx.compose.ui.graphics.layer.d dVar2 = bVar.f7132a;
        if (bVar.s) {
            return;
        }
        bVar.a();
        if (!dVar2.k()) {
            try {
                bVar.f7132a.d(bVar.b, bVar.f7133c, bVar, bVar.f7135e);
            } catch (Throwable unused) {
            }
        }
        boolean z2 = dVar2.M() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z2) {
            yVarK.h();
        }
        Canvas canvasA = androidx.compose.ui.graphics.d.a(yVarK);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            long j2 = bVar.t;
            float f3 = (int) (j2 >> 32);
            float f4 = (int) (j2 & 4294967295L);
            long j3 = bVar.u;
            float f5 = ((int) (j3 >> 32)) + f3;
            float f6 = ((int) (j3 & 4294967295L)) + f4;
            float fA = dVar2.a();
            androidx.compose.ui.graphics.b0 b0VarH = dVar2.h();
            int iX = dVar2.x();
            if (fA < 1.0f || iX != 3 || b0VarH != null || dVar2.g() == 1) {
                androidx.compose.ui.graphics.j jVarB = bVar.p;
                if (jVarB == null) {
                    jVarB = com.facebook.appevents.c.b();
                    bVar.p = jVarB;
                }
                jVarB.c(fA);
                jVarB.d(iX);
                jVarB.f(b0VarH);
                canvasA = canvasA;
                f2 = f3;
                canvasA.saveLayer(f2, f4, f5, f6, jVarB.f7118a);
            } else {
                canvasA.save();
                canvasA = canvasA;
                f2 = f3;
            }
            canvasA.translate(f2, f4);
            canvasA.concat(dVar2.t());
        }
        boolean z3 = !zIsHardwareAccelerated && bVar.w;
        if (z3) {
            yVarK.save();
            androidx.compose.ui.graphics.i0 i0VarD = bVar.d();
            if (i0VarD instanceof p0) {
                androidx.compose.ui.graphics.y.e(yVarK, ((p0) i0VarD).f7200c);
            } else if (i0VarD instanceof q0) {
                androidx.compose.ui.graphics.l lVarA = bVar.f7143m;
                if (lVarA != null) {
                    lVarA.f7125a.rewind();
                } else {
                    lVarA = androidx.compose.ui.graphics.p.a();
                    bVar.f7143m = lVarA;
                }
                androidx.compose.ui.graphics.l.d(lVarA, ((q0) i0VarD).f7216c);
                yVarK.b(lVarA);
            } else {
                if (!(i0VarD instanceof androidx.compose.ui.graphics.o0)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                yVarK.b(((androidx.compose.ui.graphics.o0) i0VarD).f7199c);
            }
        }
        if (bVar2 != null) {
            androidx.compose.ui.graphics.layer.a aVar = bVar2.r;
            if (!aVar.f7128a) {
                androidx.compose.ui.graphics.l0.a("Only add dependencies during a tracking");
            }
            androidx.collection.q0 q0Var = (androidx.collection.q0) aVar.f7130d;
            if (q0Var != null) {
                q0Var.a(bVar);
            } else if (((androidx.compose.ui.graphics.layer.b) aVar.b) != null) {
                androidx.collection.q0 q0Var2 = androidx.collection.x0.f2207a;
                androidx.collection.q0 q0Var3 = new androidx.collection.q0();
                androidx.compose.ui.graphics.layer.b bVar3 = (androidx.compose.ui.graphics.layer.b) aVar.b;
                bVar3.getClass();
                q0Var3.a(bVar3);
                q0Var3.a(bVar);
                aVar.f7130d = q0Var3;
                aVar.b = null;
            } else {
                aVar.b = bVar;
            }
            androidx.collection.q0 q0Var4 = (androidx.collection.q0) aVar.f7131e;
            if (q0Var4 != null) {
                z = !q0Var4.l(bVar);
            } else if (((androidx.compose.ui.graphics.layer.b) aVar.f7129c) != bVar) {
                z = true;
            } else {
                aVar.f7129c = null;
                z = false;
            }
            if (z) {
                bVar.q++;
            }
        }
        if (((androidx.compose.ui.graphics.c) yVarK).f7024a.isHardwareAccelerated()) {
            dVar2.O(yVarK);
        } else {
            androidx.compose.ui.graphics.drawscope.b bVar4 = bVar.o;
            if (bVar4 == null) {
                bVar4 = new androidx.compose.ui.graphics.drawscope.b();
                bVar.o = bVar4;
            }
            z zVar = bVar4.b;
            androidx.compose.ui.unit.d dVar3 = bVar.b;
            LayoutDirection layoutDirection = bVar.f7133c;
            long jG0 = com.facebook.appevents.cloudbridge.c.g0(bVar.u);
            androidx.compose.ui.unit.d dVarQ = zVar.q();
            LayoutDirection layoutDirectionW = zVar.w();
            androidx.compose.ui.graphics.y yVarK2 = zVar.k();
            long jY = zVar.y();
            androidx.compose.ui.graphics.layer.b bVar5 = (androidx.compose.ui.graphics.layer.b) zVar.f12685c;
            zVar.P(dVar3);
            zVar.R(layoutDirection);
            zVar.O(yVarK);
            zVar.T(jG0);
            zVar.f12685c = bVar;
            yVarK.save();
            try {
                bVar.c(bVar4);
                yVarK.a();
                zVar.P(dVarQ);
                zVar.R(layoutDirectionW);
                zVar.O(yVarK2);
                zVar.T(jY);
                zVar.f12685c = bVar5;
            } catch (Throwable th) {
                yVarK.a();
                zVar.P(dVarQ);
                zVar.R(layoutDirectionW);
                zVar.O(yVarK2);
                zVar.T(jY);
                zVar.f12685c = bVar5;
                throw th;
            }
        }
        if (z3) {
            yVarK.a();
        }
        if (z2) {
            yVarK.j();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasA.restore();
    }

    public static void p(String str, String str2, Exception exc) {
        String strC = C(str);
        if (Log.isLoggable(strC, 6)) {
            LogInstrumentation.e(strC, str2, exc);
        }
    }

    public static final Activity q(Context context) {
        context.getClass();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        baseContext.getClass();
        return q(baseContext);
    }

    public static androidx.compose.ui.autofill.t r(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new androidx.compose.ui.autofill.t(androidx.compose.ui.platform.coreshims.b.a(view));
        }
        return null;
    }

    public static final int s(androidx.sqlite.c cVar, String str) {
        cVar.getClass();
        int iJ = j(cVar, str);
        if (iJ >= 0) {
            return iJ;
        }
        int columnCount = cVar.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i2 = 0; i2 < columnCount; i2++) {
            arrayList.add(cVar.getColumnName(i2));
        }
        androidx.compose.ui.graphics.a.f(93, "Column '", str, "' does not exist. Available columns: [", CollectionsKt.b0(arrayList, null, null, null, null, 63));
        return 0;
    }

    public static com.moengage.core.internal.debugger.crashtracker.c t(Context context, com.moengage.core.internal.model.t tVar) {
        context.getClass();
        tVar.getClass();
        return (com.moengage.core.internal.debugger.crashtracker.c) com.moengage.core.internal.debugger.crashtracker.c.f24075c.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.g(context, tVar, 3));
    }

    public static final Class u(kotlin.reflect.c cVar) {
        cVar.getClass();
        Class clsD = ((kotlin.jvm.internal.d) cVar).d();
        clsD.getClass();
        return clsD;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class v(kotlin.reflect.c cVar) {
        cVar.getClass();
        Class clsD = ((kotlin.jvm.internal.d) cVar).d();
        if (clsD.isPrimitive()) {
            String name = clsD.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsD;
    }

    public static final kotlin.jvm.internal.f w(Class cls) {
        cls.getClass();
        return kotlin.jvm.internal.q.a(cls);
    }

    public static Intent x(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strZ = z(context, componentName);
        if (strZ == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strZ);
        return z(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static Intent y(AppCompatActivity appCompatActivity) {
        Intent parentActivityIntent = appCompatActivity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strZ = z(appCompatActivity, appCompatActivity.getComponentName());
            if (strZ == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(appCompatActivity, strZ);
            try {
                return z(appCompatActivity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strZ + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            com.google.gson.internal.c.q(e2);
            return null;
        }
    }

    public static String z(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public int hashCode() {
        switch (this.f16156a) {
            case 29:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.f16156a) {
            case 29:
                String strF = kotlin.jvm.internal.q.a(getClass()).f();
                strF.getClass();
                return strF;
            default:
                return super.toString();
        }
    }
}
