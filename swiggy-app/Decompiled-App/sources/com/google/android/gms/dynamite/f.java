package com.google.android.gms.dynamite;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.Layout;
import android.util.Log;
import android.view.View;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.y;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.unit.o;
import androidx.compose.ui.unit.p;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.appevents.ParameterClassification;
import com.facebook.appevents.k;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.core.internal.model.DataTypes;
import com.moengage.core.internal.model.initialisation.OperationBlocker;
import com.moengage.core.model.data.UserAttributeLevel;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.d0;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.compose.theme.b0;
import in.swiggy.android.dls.compose.theme.c0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.h0;
import in.swiggy.android.dls.compose.theme.v;
import in.swiggy.android.dls.compose.theme.x;
import in.swiggy.android.dls.textview.SizeMultiplier;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.o1;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements Encoder, kotlinx.serialization.encoding.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ClassLoader f20936a;
    public static Thread b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f20937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f20938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f20939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Boolean f20940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile String f20941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile boolean f20942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f20943i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f20944j;

    public static final void A0(in.swiggy.android.overlay.handler.e eVar, String str, in.swiggy.android.overlay.data.h hVar, long j2) {
        String strConcat;
        String str2;
        in.swiggy.android.overlay.data.h hVar2;
        List list;
        eVar.getClass();
        hVar.getClass();
        List listC = z.c(-1);
        if (!(hVar instanceof in.swiggy.android.overlay.data.e)) {
            if (hVar instanceof in.swiggy.android.overlay.data.c) {
                strConcat = str.concat(" Add Overlay");
                listC = ((in.swiggy.android.overlay.data.c) hVar).a().d();
            } else if (hVar instanceof in.swiggy.android.overlay.data.g) {
                strConcat = str.concat(" Remove Overlay");
            } else {
                str = "";
            }
            str2 = strConcat;
            hVar2 = hVar;
            list = listC;
            in.swiggy.android.overlay.data.a aVar = new in.swiggy.android.overlay.data.a(str2, j2, list, hVar2);
            ArrayList arrayList = eVar.f61328c;
            String strC = m.t().c(aVar);
            strC.getClass();
            arrayList.add(strC);
        }
        listC = z.c(Integer.valueOf(((in.swiggy.android.overlay.data.e) hVar).a()));
        str2 = str;
        list = listC;
        hVar2 = null;
        in.swiggy.android.overlay.data.a aVar2 = new in.swiggy.android.overlay.data.a(str2, j2, list, hVar2);
        ArrayList arrayList2 = eVar.f61328c;
        String strC2 = m.t().c(aVar2);
        strC2.getClass();
        arrayList2.add(strC2);
    }

    public static final void B0(in.swiggy.android.overlay.handler.e eVar, String str, HashMap map, long j2) {
        map.getClass();
        in.swiggy.android.overlay.data.a aVar = new in.swiggy.android.overlay.data.a(str, j2, null, map);
        ArrayList arrayList = eVar.f61328c;
        String strC = m.t().c(aVar);
        strC.getClass();
        arrayList.add(strC);
    }

    public static h1 C0(ObservableBoolean observableBoolean, i0 i0Var) {
        observableBoolean.getClass();
        boolean z = observableBoolean.b;
        Object objU = i0Var.U();
        w0 w0Var = l.f6605a;
        if (objU == w0Var) {
            objU = com.airbnb.lottie.compose.a.c(z, i0Var);
        }
        h1 h1Var = (h1) objU;
        boolean zI = i0Var.i(observableBoolean);
        Object objU2 = i0Var.U();
        if (zI || objU2 == w0Var) {
            objU2 = new y(8, observableBoolean, h1Var);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.e(h1Var, (Function1) objU2, i0Var);
        return h1Var;
    }

    public static h1 D0(ObservableField observableField, i0 i0Var) {
        observableField.getClass();
        Object objE = observableField.e();
        Object objU = i0Var.U();
        w0 w0Var = l.f6605a;
        if (objU == w0Var) {
            objU = t.p(objE);
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        boolean zI = i0Var.i(observableField);
        Object objU2 = i0Var.U();
        if (zI || objU2 == w0Var) {
            objU2 = new y(7, observableField, h1Var);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.e(h1Var, (Function1) objU2, i0Var);
        return h1Var;
    }

    public static h1 E0(ObservableInt observableInt, androidx.compose.runtime.m mVar) {
        observableInt.getClass();
        int i2 = observableInt.b;
        i0 i0Var = (i0) mVar;
        boolean zG = i0Var.g(observableInt);
        Object objU = i0Var.U();
        w0 w0Var = l.f6605a;
        if (zG || objU == w0Var) {
            objU = t.p(Integer.valueOf(i2));
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        boolean zG2 = i0Var.g(h1Var) | i0Var.i(observableInt);
        Object objU2 = i0Var.U();
        if (zG2 || objU2 == w0Var) {
            objU2 = new l0(15, observableInt, h1Var);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.e(h1Var, (Function1) objU2, i0Var);
        return h1Var;
    }

    public static final long F0(long j2, float f2) {
        long jFloatToRawIntBits = j2 | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
        p[] pVarArr = o.b;
        return jFloatToRawIntBits;
    }

    public static final void G0(View view, androidx.savedstate.h hVar) {
        view.getClass();
        view.setTag(androidx.savedstate.a.view_tree_saved_state_registry_owner, hVar);
    }

    public static void H(OperationalDataEnum operationalDataEnum, String str, String str2, Bundle bundle, com.facebook.appevents.l lVar) {
        operationalDataEnum.getClass();
        str.getClass();
        str2.getClass();
        int i2 = k.f16169a[k0(operationalDataEnum, str).ordinal()];
        if (i2 == 1) {
            bundle.putCharSequence(str, str2);
            return;
        }
        if (i2 == 2) {
            lVar.a(operationalDataEnum, str, str2);
        } else {
            if (i2 != 3) {
                return;
            }
            lVar.a(operationalDataEnum, str, str2);
            bundle.putCharSequence(str, str2);
        }
    }

    public static long H0(String str) {
        long j2;
        int length = str.length();
        str.getClass();
        long j3 = 0;
        if (length < 0) {
            kotlinx.io.a.q(w.g(length, 0, "endIndex < beginIndex: ", " < "));
            return 0L;
        }
        if (length > str.length()) {
            kotlinx.io.a.c(str.length(), w.r(length, "endIndex > string.length: ", " > "));
            return 0L;
        }
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                j3++;
            } else {
                if (cCharAt < 2048) {
                    j2 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    j2 = 3;
                } else {
                    int i3 = i2 + 1;
                    char cCharAt2 = i3 < length ? str.charAt(i3) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j3++;
                        i2 = i3;
                    } else {
                        j3 += 4;
                        i2 += 2;
                    }
                }
                j3 += j2;
            }
            i2++;
        }
        return j3;
    }

    public static Pair I(OperationalDataEnum operationalDataEnum, String str, String str2, Bundle bundle, com.facebook.appevents.l lVar) {
        operationalDataEnum.getClass();
        str.getClass();
        int i2 = k.f16169a[k0(operationalDataEnum, str).ordinal()];
        if (i2 == 1) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putCharSequence(str, str2);
        } else if (i2 == 2) {
            if (lVar == null) {
                lVar = new com.facebook.appevents.l();
            }
            lVar.a(operationalDataEnum, str, str2);
        } else if (i2 == 3) {
            if (lVar == null) {
                lVar = new com.facebook.appevents.l();
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            lVar.a(operationalDataEnum, str, str2);
            bundle.putCharSequence(str, str2);
        }
        return new Pair(bundle, lVar);
    }

    public static final long I0(long j2, long j3) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32)) * Float.intBitsToFloat((int) (j2 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j3 & 4294967295L)) * Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static String J(int i2, int i3, String str) {
        if (i2 < 0) {
            return in.swiggy.android.discovery.viewmodels.l.B("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return in.swiggy.android.discovery.viewmodels.l.B("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i3, "negative size: "));
        return null;
    }

    public static long[] J0(int i2, int i3) {
        long[] jArr = new long[4];
        jArr[0] = (((long) i3) & 4294967295L) | ((((long) i2) & 4294967295L) << 32);
        for (int i4 = 1; i4 < 4; i4++) {
            long j2 = jArr[i4 - 1];
            jArr[i4] = ((j2 ^ (j2 >> 30)) * 1812433253) + ((long) i4);
        }
        return jArr;
    }

    public static void K(boolean z) {
        if (z) {
            return;
        }
        kotlinx.io.a.w();
    }

    public static final void K0(Context context, com.moengage.core.internal.model.i iVar, com.moengage.core.internal.model.t tVar) {
        context.getClass();
        tVar.getClass();
        if (!com.bumptech.glide.e.w(tVar).b(OperationBlocker.USER_STATE_CONTEXT_INVALID)) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(12), 7);
            return;
        }
        com.moengage.core.internal.h.f(context, tVar).b.q(new com.moengage.core.internal.model.database.entity.d(-1L, iVar.f24342d, iVar.f24341c));
    }

    public static void L(boolean z, String str) {
        if (z) {
            return;
        }
        com.google.gson.internal.c.t(str);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00b7 A[Catch: all -> 0x00b3, PHI: r2
  0x00b7: PHI (r2v1 java.lang.Thread) = (r2v0 java.lang.Thread), (r2v11 java.lang.Thread) binds: [B:7:0x000c, B:47:0x00b0] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:46:0x00ae, B:61:0x00e5, B:12:0x0023, B:52:0x00b6, B:53:0x00b7, B:64:0x00e9, B:65:0x00ea, B:13:0x0024, B:15:0x0031, B:25:0x004b, B:26:0x0052, B:28:0x005d, B:34:0x0072, B:35:0x0079, B:43:0x008a, B:44:0x00ac, B:18:0x0040, B:54:0x00b8, B:60:0x00e4, B:59:0x00c2), top: B:76:0x0003, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized ClassLoader L0() {
        SecurityException e2;
        Thread thread;
        ThreadGroup threadGroup;
        if (f20936a == null) {
            Thread thread2 = b;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = b.getContextClassLoader();
                    } catch (SecurityException e3) {
                        String message = e3.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 41);
                        sb.append("Failed to get thread context classloader ");
                        sb.append(message);
                        LogInstrumentation.w("DynamiteLoaderV2CL", sb.toString());
                    }
                }
                f20936a = contextClassLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i2 = 0;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i3];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i3++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i2 >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i2];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i2++;
                                }
                                if (thread == null) {
                                    try {
                                        com.bumptech.glide.load.engine.executor.a aVar = new com.bumptech.glide.load.engine.executor.a(threadGroup, "GmsDynamite");
                                        try {
                                            aVar.setContextClassLoader(null);
                                            aVar.start();
                                            thread = aVar;
                                        } catch (SecurityException e4) {
                                            e2 = e4;
                                            thread = aVar;
                                            String message2 = e2.getMessage();
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(message2).length() + 39);
                                            sb2.append("Failed to enumerate thread/threadgroup ");
                                            sb2.append(message2);
                                            LogInstrumentation.w("DynamiteLoaderV2CL", sb2.toString());
                                        }
                                    } catch (SecurityException e5) {
                                        e2 = e5;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (SecurityException e6) {
                            e2 = e6;
                            thread = null;
                        }
                    }
                    thread2 = thread;
                }
                b = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        contextClassLoader = b.getContextClassLoader();
                    }
                }
                f20936a = contextClassLoader;
            }
        }
        return f20936a;
    }

    public static final void M(long j2) {
        p[] pVarArr = o.b;
        if ((j2 & 1095216660480L) == 0) {
            androidx.compose.ui.unit.j.a("Cannot perform operation for Unspecified type.");
        }
    }

    public static void N(int i2, int i3) {
        String strB;
        if (i2 < 0 || i2 >= i3) {
            if (i2 < 0) {
                strB = in.swiggy.android.discovery.viewmodels.l.B("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2));
            } else {
                if (i3 < 0) {
                    com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i3, "negative size: "));
                    return;
                }
                strB = in.swiggy.android.discovery.viewmodels.l.B("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strB);
        }
    }

    public static void O(Object obj, String str) {
        if (obj != null) {
            return;
        }
        com.google.gson.internal.c.s(str);
    }

    public static void P(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            kotlinx.io.a.i(J(i2, i3, FirebaseAnalytics.Param.INDEX));
        }
    }

    public static void Q(int i2, int i3, int i4) {
        String strJ;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strJ = J(i2, i4, "start index");
            } else {
                strJ = (i3 < 0 || i3 > i4) ? J(i3, i4, "end index") : in.swiggy.android.discovery.viewmodels.l.B("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strJ);
        }
    }

    public static void R(boolean z, String str) {
        if (z) {
            return;
        }
        defpackage.e.f(str);
    }

    public static final void S(AutoCloseable autoCloseable, Throwable th) {
        boolean zIsTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    androidx.compose.ui.unit.a.t(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    kotlin.e.a(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                }
                if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else if (autoCloseable instanceof MediaDrm) {
                    ((MediaDrm) autoCloseable).release();
                    return;
                } else {
                    kotlinx.io.a.w();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static final boolean T(androidx.compose.ui.geometry.c cVar, float f2, float f3) {
        float f4 = cVar.f6993a;
        if (f2 > cVar.f6994c || f4 > f2) {
            return false;
        }
        return f3 <= cVar.f6995d && cVar.b <= f3;
    }

    public static ColorDrawable U(int i2) {
        return new ColorDrawable(i2);
    }

    public static final androidx.savedstate.h X(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(androidx.savedstate.a.view_tree_saved_state_registry_owner);
            androidx.savedstate.h hVar = tag instanceof androidx.savedstate.h ? (androidx.savedstate.h) tag : null;
            if (hVar != null) {
                return hVar;
            }
            Object objI0 = com.google.android.play.core.appupdate.b.i0(view);
            view = objI0 instanceof View ? (View) objI0 : null;
        }
        return null;
    }

    public static final String Y(AppType appType) {
        appType.getClass();
        int i2 = d0.f31960a[appType.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? "an" : "do-an";
        }
        return "im-an";
    }

    public static final String Z(AppType appType) {
        appType.getClass();
        int i2 = d0.f31960a[appType.ordinal()];
        if (i2 == 1) {
            return "im-shell-app";
        }
        if (i2 == 2) {
            return "legacy-dineout-app";
        }
        if (i2 == 3) {
            return "toing-app";
        }
        if (i2 == 4) {
            return "swiggy-app";
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public static final String a0(AppType appType) {
        appType.getClass();
        if (d0.f31960a[appType.ordinal()] == 3) {
            return "food";
        }
        return null;
    }

    public static in.swiggy.android.dls.compose.theme.w b0(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(468356887);
        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
        i0Var.s(false);
        return wVar;
    }

    public static x c0(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(49132942);
        x xVar = (x) i0Var.k(in.swiggy.android.dls.compose.theme.y.a());
        i0Var.s(false);
        return xVar;
    }

    public static final DataTypes d0(Object obj) {
        obj.getClass();
        if (obj instanceof Integer) {
            return DataTypes.INTEGER;
        }
        if (obj instanceof Double) {
            return DataTypes.DOUBLE;
        }
        if (obj instanceof Long) {
            return DataTypes.LONG;
        }
        if (obj instanceof Boolean) {
            return DataTypes.BOOLEAN;
        }
        if (obj instanceof Float) {
            return DataTypes.FLOAT;
        }
        if (obj instanceof JSONArray) {
            return DataTypes.JSON_ARRAY;
        }
        if (obj instanceof JSONObject) {
            return DataTypes.JSON_OBJECT;
        }
        if (!(obj instanceof String)) {
            return u0(obj) ? DataTypes.ARRAY : DataTypes.STRING;
        }
        String str = (String) obj;
        try {
            if (!StringsKt.T(str)) {
                com.moengage.core.internal.utils.e.d(str);
                return DataTypes.ISO_STRING;
            }
        } catch (Throwable unused) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new androidx.navigation.internal.i(str, 11), 7);
        }
        return DataTypes.STRING;
    }

    public static boolean e0(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1465583781);
        boolean zBooleanValue = ((Boolean) i0Var.k(v.f44894a)).booleanValue();
        i0Var.s(false);
        return zBooleanValue;
    }

    public static final float f0(Layout layout, int i2, Paint paint) {
        float lineLeft = layout.getLineLeft(i2);
        ThreadLocal threadLocal = androidx.compose.ui.text.android.o.f8340a;
        if (layout.getEllipsisCount(i2) <= 0 || layout.getParagraphDirection(i2) != 1 || lineLeft >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment == null ? -1 : androidx.compose.ui.text.android.style.c.f8347a[paragraphAlignment.ordinal()]) == 1) {
            return androidx.camera.camera2.internal.l.a(layout.getWidth(), fMeasureText, 2.0f, Math.abs(lineLeft));
        }
        return (layout.getWidth() - fMeasureText) + Math.abs(lineLeft);
    }

    public static final float g0(Layout layout, int i2, Paint paint) {
        float width;
        float width2;
        ThreadLocal threadLocal = androidx.compose.ui.text.android.o.f8340a;
        if (layout.getEllipsisCount(i2) <= 0) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if (layout.getParagraphDirection(i2) != -1 || layout.getWidth() >= layout.getLineRight(i2)) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i2) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment != null ? androidx.compose.ui.text.android.style.c.f8347a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static final long h0(double d2) {
        return F0(8589934592L, (float) d2);
    }

    public static final String i0(AppType appType) {
        appType.getClass();
        int i2 = d0.f31960a[appType.ordinal()];
        if (i2 == 1) {
            return "IM-Shell";
        }
        if (i2 == 2) {
            return "dineout-app";
        }
        if (i2 != 3) {
            return null;
        }
        return "toing-app";
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    public static Object j0(OperationalDataEnum operationalDataEnum, String str, Bundle bundle, com.facebook.appevents.l lVar) {
        Object obj;
        Map map;
        operationalDataEnum.getClass();
        str.getClass();
        if (lVar != null) {
            LinkedHashMap linkedHashMap = lVar.f16170a;
            if (linkedHashMap.containsKey(operationalDataEnum) && (map = (Map) linkedHashMap.get(operationalDataEnum)) != null) {
                obj = map.get(str);
            } else {
                obj = null;
            }
        } else {
            obj = null;
        }
        return obj == null ? bundle != null ? bundle.getCharSequence(str) : null : obj;
    }

    public static ParameterClassification k0(OperationalDataEnum operationalDataEnum, String str) {
        operationalDataEnum.getClass();
        str.getClass();
        Map map = com.facebook.appevents.l.b;
        Pair pair = (Pair) map.get(operationalDataEnum);
        Set set = pair != null ? (Set) pair.f87263a : null;
        Pair pair2 = (Pair) map.get(operationalDataEnum);
        Set set2 = pair2 != null ? (Set) pair2.b : null;
        if (set == null || !set.contains(str)) {
            return (set2 == null || !set2.contains(str)) ? ParameterClassification.CustomData : ParameterClassification.CustomAndOperationalData;
        }
        return ParameterClassification.OperationalData;
    }

    public static final long l0(Map map) {
        map.getClass();
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        for (com.moengage.core.internal.model.t tVar : map.values()) {
            ref$LongRef.f87428a = Math.max(ref$LongRef.f87428a, Math.max(tVar.b.a().b, tVar.b().f24495c.b));
        }
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new androidx.compose.foundation.relocation.b(ref$LongRef, 25), 7);
        return ref$LongRef.f87428a;
    }

    public static b0 m0(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1866375751);
        b0 b0Var = (b0) i0Var.k(c0.f44682a);
        i0Var.s(false);
        return b0Var;
    }

    public static final long n0(double d2) {
        return F0(4294967296L, (float) d2);
    }

    public static final long o0(int i2) {
        return F0(4294967296L, i2);
    }

    public static in.swiggy.android.dls.compose.theme.d0 p0(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1043118094);
        in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(e0.f44707a);
        i0Var.s(false);
        return d0Var;
    }

    public static g0 q0(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1076531830);
        g0 g0Var = (g0) i0Var.k(in.swiggy.android.dls.compose.theme.l0.f44793a);
        i0Var.s(false);
        return g0Var;
    }

    public static h0 r0(androidx.compose.runtime.m mVar) {
        SizeMultiplier sizeMultiplier;
        i0 i0Var = (i0) mVar;
        i0Var.j0(1181545682);
        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        DlsTextV2RenderingMode dlsTextV2RenderingMode = ((in.swiggy.android.dls.compose.theme.i) i0Var.k(in.swiggy.android.dls.compose.theme.j.f44771a)).f44769a;
        int iP = com.facebook.appevents.cloudbridge.c.p(context);
        SizeMultiplier[] sizeMultiplierArrValues = SizeMultiplier.values();
        int length = sizeMultiplierArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                sizeMultiplier = null;
                break;
            }
            sizeMultiplier = sizeMultiplierArrValues[i2];
            if (sizeMultiplier.getBaseSize() == iP) {
                break;
            }
            i2++;
        }
        if (sizeMultiplier == null) {
            sizeMultiplier = SizeMultiplier.MEDIUM_MOBILE_MULTIPLIER;
        }
        sizeMultiplier.getClass();
        dlsTextV2RenderingMode.getClass();
        TextStyleV2 textStyleV2 = TextStyleV2.HERO_NEUTRAL_BLACK;
        long jN0 = n0(com.google.android.play.core.appupdate.b.c0(textStyleV2, sizeMultiplier));
        long jF0 = com.google.android.play.core.appupdate.b.f0(textStyleV2, dlsTextV2RenderingMode);
        long jH0 = com.google.android.play.core.appupdate.b.h0(textStyleV2, sizeMultiplier, dlsTextV2RenderingMode);
        int iG0 = com.google.android.play.core.appupdate.b.g0(textStyleV2, dlsTextV2RenderingMode);
        androidx.compose.ui.text.font.m mVar2 = in.swiggy.android.dls.compose.theme.k.f44779a;
        androidx.compose.ui.text.font.t tVar = androidx.compose.ui.text.font.t.b;
        androidx.compose.ui.text.font.t tVar2 = androidx.compose.ui.text.font.t.f8458l;
        b1 b1Var = new b1(0L, jN0, tVar2, null, mVar2, jF0, 0L, null, null, 0, jH0, null, null, iG0, 14548825);
        TextStyleV2 textStyleV3 = TextStyleV2.HERO_NEUTRAL_BOLD;
        long jN1 = n0(com.google.android.play.core.appupdate.b.c0(textStyleV3, sizeMultiplier));
        long jF1 = com.google.android.play.core.appupdate.b.f0(textStyleV3, dlsTextV2RenderingMode);
        long jH1 = com.google.android.play.core.appupdate.b.h0(textStyleV3, sizeMultiplier, dlsTextV2RenderingMode);
        int iG1 = com.google.android.play.core.appupdate.b.g0(textStyleV3, dlsTextV2RenderingMode);
        androidx.compose.ui.text.font.t tVar3 = androidx.compose.ui.text.font.t.f8456j;
        b1 b1Var2 = new b1(0L, jN1, tVar3, null, mVar2, jF1, 0L, null, null, 0, jH1, null, null, iG1, 14548825);
        TextStyleV2 textStyleV4 = TextStyleV2.HEADER1_NEUTRAL_BLACK;
        b1 b1Var3 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV4, sizeMultiplier)), tVar2, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV4, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV4, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV4, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV5 = TextStyleV2.HEADER1_NEUTRAL_BOLD;
        b1 b1Var4 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV5, sizeMultiplier)), tVar3, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV5, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV5, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV5, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV6 = TextStyleV2.HEADER2_NEUTRAL_BLACK;
        b1 b1Var5 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV6, sizeMultiplier)), tVar2, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV6, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV6, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV6, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV7 = TextStyleV2.HEADER2_NEUTRAL_BOLD;
        b1 b1Var6 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV7, sizeMultiplier)), tVar3, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV7, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV7, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV7, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV8 = TextStyleV2.SUBHEADING1_NEUTRAL_BLACK;
        b1 b1Var7 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV8, sizeMultiplier)), tVar2, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV8, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV8, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV8, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV9 = TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM;
        long jN2 = n0(com.google.android.play.core.appupdate.b.c0(textStyleV9, sizeMultiplier));
        long jF2 = com.google.android.play.core.appupdate.b.f0(textStyleV9, dlsTextV2RenderingMode);
        long jH2 = com.google.android.play.core.appupdate.b.h0(textStyleV9, sizeMultiplier, dlsTextV2RenderingMode);
        int iG2 = com.google.android.play.core.appupdate.b.g0(textStyleV9, dlsTextV2RenderingMode);
        androidx.compose.ui.text.font.t tVar4 = androidx.compose.ui.text.font.t.f8454h;
        b1 b1Var8 = new b1(0L, jN2, tVar4, null, mVar2, jF2, 0L, null, null, 0, jH2, null, null, iG2, 14548825);
        TextStyleV2 textStyleV10 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
        b1 b1Var9 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV10, sizeMultiplier)), tVar3, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV10, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV10, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV10, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV11 = TextStyleV2.SUBHEADING2_NEUTRAL_BLACK;
        b1 b1Var10 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV11, sizeMultiplier)), tVar2, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV11, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV11, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV11, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV12 = TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM;
        b1 b1Var11 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV12, sizeMultiplier)), tVar4, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV12, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV12, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV12, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV13 = TextStyleV2.SUBHEADING2_NEUTRAL_BOLD;
        b1 b1Var12 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV13, sizeMultiplier)), tVar3, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV13, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV13, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV13, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV14 = TextStyleV2.BODY1_NEUTRAL_BLACK;
        b1 b1Var13 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV14, sizeMultiplier)), tVar2, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV14, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV14, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV14, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV15 = TextStyleV2.BODY1_NEUTRAL_MEDIUM;
        b1 b1Var14 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV15, sizeMultiplier)), tVar4, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV15, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV15, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV15, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV16 = TextStyleV2.BODY1_NEUTRAL_REGULAR;
        long jN3 = n0(com.google.android.play.core.appupdate.b.c0(textStyleV16, sizeMultiplier));
        long jF3 = com.google.android.play.core.appupdate.b.f0(textStyleV16, dlsTextV2RenderingMode);
        long jH3 = com.google.android.play.core.appupdate.b.h0(textStyleV16, sizeMultiplier, dlsTextV2RenderingMode);
        int iG3 = com.google.android.play.core.appupdate.b.g0(textStyleV16, dlsTextV2RenderingMode);
        androidx.compose.ui.text.font.t tVar5 = androidx.compose.ui.text.font.t.f8453g;
        b1 b1Var15 = new b1(0L, jN3, tVar5, null, mVar2, jF3, 0L, null, null, 0, jH3, null, null, iG3, 14548825);
        TextStyleV2 textStyleV17 = TextStyleV2.BODY1_NEUTRAL_BOLD;
        b1 b1Var16 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV17, sizeMultiplier)), tVar3, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV17, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV17, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV17, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV18 = TextStyleV2.BODY2_NEUTRAL_BOLD;
        b1 b1Var17 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV18, sizeMultiplier)), tVar3, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV18, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV18, sizeMultiplier, dlsTextV2RenderingMode), null, null, 0, 16645977);
        TextStyleV2 textStyleV19 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
        b1 b1Var18 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV19, sizeMultiplier)), tVar4, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV19, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV19, sizeMultiplier, dlsTextV2RenderingMode), null, null, 0, 16645977);
        TextStyleV2 textStyleV20 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
        b1 b1Var19 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV20, sizeMultiplier)), tVar5, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV20, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV20, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV20, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV21 = TextStyleV2.BODY2_NEUTRAL_BLACK;
        b1 b1Var20 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV21, sizeMultiplier)), tVar2, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV21, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV21, sizeMultiplier, dlsTextV2RenderingMode), null, null, 0, 16645977);
        TextStyleV2 textStyleV22 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
        b1 b1Var21 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV22, sizeMultiplier)), tVar4, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV22, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV22, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV22, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV23 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
        b1 b1Var22 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV23, sizeMultiplier)), tVar5, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV23, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV23, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV23, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV24 = TextStyleV2.BODY3_NEUTRAL_BOLD;
        b1 b1Var23 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV24, sizeMultiplier)), tVar3, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV24, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV24, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV24, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV25 = TextStyleV2.OVERLINE_NEUTRAL_BLACK;
        b1 b1Var24 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV25, sizeMultiplier)), tVar2, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV25, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV25, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV25, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV26 = TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED;
        b1 b1Var25 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV26, sizeMultiplier)), tVar3, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV26, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV26, sizeMultiplier, dlsTextV2RenderingMode), null, null, 0, 16645977);
        TextStyleV2 textStyleV27 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
        b1 b1Var26 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV27, sizeMultiplier)), tVar4, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV27, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV27, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV27, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV28 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
        b1 b1Var27 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV28, sizeMultiplier)), tVar5, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV28, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV28, sizeMultiplier, dlsTextV2RenderingMode), null, null, 0, 16645977);
        TextStyleV2 textStyleV29 = TextStyleV2.OVERLINE_TIGHT_NEUTRAL_BOLD;
        b1 b1Var28 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV29, sizeMultiplier)), tVar3, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV29, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV29, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV29, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV30 = TextStyleV2.OVERLINE_SMALL_NEUTRAL_BLACK;
        b1 b1Var29 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV30, sizeMultiplier)), tVar2, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV30, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV30, sizeMultiplier, dlsTextV2RenderingMode), null, null, 0, 16645977);
        TextStyleV2 textStyleV31 = TextStyleV2.OVERLINE_SMALL_NEUTRAL_MEDIUM;
        b1 b1Var30 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV31, sizeMultiplier)), tVar4, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV31, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV31, sizeMultiplier, dlsTextV2RenderingMode), null, null, 0, 16645977);
        TextStyleV2 textStyleV32 = TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD_SPACED;
        b1 b1Var31 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV32, sizeMultiplier)), tVar3, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV32, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV32, sizeMultiplier, dlsTextV2RenderingMode), null, null, 0, 16645977);
        TextStyleV2 textStyleV33 = TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD;
        b1 b1Var32 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV33, sizeMultiplier)), tVar3, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV33, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV33, sizeMultiplier, dlsTextV2RenderingMode), null, null, 0, 16645977);
        TextStyleV2 textStyleV34 = TextStyleV2.OVERLINE_SMALL_NEUTRAL_REGULAR;
        b1 b1Var33 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV34, sizeMultiplier)), tVar5, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV34, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV34, sizeMultiplier, dlsTextV2RenderingMode), null, null, 0, 16645977);
        TextStyleV2 textStyleV35 = TextStyleV2.CAPTION_NEUTRAL_BLACK;
        b1 b1Var34 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV35, sizeMultiplier)), tVar2, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV35, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV35, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV35, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV36 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
        b1 b1Var35 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV36, sizeMultiplier)), tVar3, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV36, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV36, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV36, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV37 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
        b1 b1Var36 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV37, sizeMultiplier)), tVar3, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV37, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV37, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV37, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV38 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
        b1 b1Var37 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV38, sizeMultiplier)), tVar4, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV38, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV38, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV38, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV39 = TextStyleV2.HEADER_H2_BIGGER;
        long jN4 = n0(com.google.android.play.core.appupdate.b.c0(textStyleV39, sizeMultiplier));
        long jF4 = com.google.android.play.core.appupdate.b.f0(textStyleV39, dlsTextV2RenderingMode);
        long jH4 = com.google.android.play.core.appupdate.b.h0(textStyleV39, sizeMultiplier, dlsTextV2RenderingMode);
        int iG4 = com.google.android.play.core.appupdate.b.g0(textStyleV39, dlsTextV2RenderingMode);
        androidx.compose.ui.text.font.m mVar3 = in.swiggy.android.dls.compose.theme.k.b;
        b1 b1Var38 = new b1(0L, jN4, tVar2, null, mVar3, jF4, 0L, null, null, 0, jH4, null, null, iG4, 14548825);
        TextStyleV2 textStyleV40 = TextStyleV2.HEADER_H3_BIGGER;
        b1 b1Var39 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV40, sizeMultiplier)), tVar2, null, mVar3, com.google.android.play.core.appupdate.b.f0(textStyleV40, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV40, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV40, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV41 = TextStyleV2.HEADER_H4_BIGGER;
        b1 b1Var40 = new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV41, sizeMultiplier)), tVar2, null, mVar3, com.google.android.play.core.appupdate.b.f0(textStyleV41, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV41, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV41, dlsTextV2RenderingMode), 14548825);
        TextStyleV2 textStyleV42 = TextStyleV2.BODY3_NEUTRAL_REGULAR_LIGHT;
        long jN5 = n0(com.google.android.play.core.appupdate.b.c0(textStyleV42, sizeMultiplier));
        long jF5 = com.google.android.play.core.appupdate.b.f0(textStyleV42, dlsTextV2RenderingMode);
        long jH5 = com.google.android.play.core.appupdate.b.h0(textStyleV42, sizeMultiplier, dlsTextV2RenderingMode);
        int iG5 = com.google.android.play.core.appupdate.b.g0(textStyleV42, dlsTextV2RenderingMode);
        androidx.compose.ui.text.font.t tVar6 = androidx.compose.ui.text.font.t.f8452f;
        b1 b1Var41 = new b1(0L, jN5, tVar6, null, mVar2, jF5, 0L, null, null, 0, jH5, null, null, iG5, 14548825);
        TextStyleV2 textStyleV43 = TextStyleV2.CAPTION_TEXT_LIGHT;
        h0 h0Var = new h0(b1Var, b1Var2, b1Var3, b1Var4, b1Var5, b1Var6, b1Var7, b1Var8, b1Var9, b1Var10, b1Var11, b1Var12, b1Var13, b1Var14, b1Var15, b1Var16, b1Var17, b1Var18, b1Var19, b1Var20, b1Var21, b1Var22, b1Var23, b1Var24, b1Var26, b1Var25, b1Var36, b1Var27, b1Var28, b1Var29, b1Var30, b1Var31, b1Var32, b1Var33, b1Var34, b1Var35, b1Var37, b1Var38, b1Var39, b1Var40, b1Var41, new b1(0L, n0(com.google.android.play.core.appupdate.b.c0(textStyleV43, sizeMultiplier)), tVar6, null, mVar2, com.google.android.play.core.appupdate.b.f0(textStyleV43, dlsTextV2RenderingMode), 0L, null, null, 0, com.google.android.play.core.appupdate.b.h0(textStyleV43, sizeMultiplier, dlsTextV2RenderingMode), null, null, com.google.android.play.core.appupdate.b.g0(textStyleV43, dlsTextV2RenderingMode), 14548825));
        i0Var.s(false);
        return h0Var;
    }

    public static final String s0(AppType appType) {
        appType.getClass();
        int i2 = d0.f31960a[appType.ordinal()];
        if (i2 == 1) {
            return "instamart";
        }
        if (i2 == 2) {
            return "base";
        }
        if (i2 == 3) {
            return "toing";
        }
        if (i2 == 4) {
            return "base";
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void t0(Fragment fragment) {
        dagger.android.d dVar;
        com.facebook.appevents.internal.e.h(fragment, "fragment");
        Fragment parentFragment = fragment;
        while (true) {
            parentFragment = parentFragment.getParentFragment();
            if (parentFragment == 0) {
                FragmentActivity activity = fragment.getActivity();
                if (activity instanceof dagger.android.d) {
                    dVar = (dagger.android.d) activity;
                    break;
                } else if (activity.getApplication() instanceof dagger.android.d) {
                    dVar = (dagger.android.d) activity.getApplication();
                    break;
                } else {
                    com.google.gson.internal.c.t(w.k("No injector was found for ", fragment.getClass().getCanonicalName()));
                    return;
                }
            }
            if (parentFragment instanceof dagger.android.d) {
                dVar = (dagger.android.d) parentFragment;
                break;
            }
        }
        if (Log.isLoggable("dagger.android.support", 3)) {
            LogInstrumentation.d("dagger.android.support", "An injector for " + fragment.getClass().getCanonicalName() + " was found in " + dVar.getClass().getCanonicalName());
        }
        dagger.android.b bVarT = dVar.t();
        com.facebook.appevents.internal.e.g(bVarT, "%s.androidInjector() returned null", dVar.getClass());
        bVarT.inject(fragment);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d4  */
    public static final boolean u0(Object obj) {
        boolean z;
        boolean zIsAssignableFrom;
        boolean zIsAssignableFrom2;
        boolean zIsAssignableFrom3;
        boolean zIsAssignableFrom4;
        boolean zIsAssignableFrom5;
        boolean zIsAssignableFrom6;
        boolean zIsAssignableFrom7;
        obj.getClass();
        if (v0(obj)) {
            return true;
        }
        com.moengage.core.internal.data.f fVar = com.moengage.core.internal.data.f.f24023a;
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            try {
                Class<?> componentType = objArr.getClass().getComponentType();
                componentType.getClass();
                zIsAssignableFrom = String.class.isAssignableFrom(componentType);
            } catch (Throwable th) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, fVar, 4);
                zIsAssignableFrom = false;
            }
            if (!zIsAssignableFrom) {
                try {
                    Class<?> componentType2 = objArr.getClass().getComponentType();
                    componentType2.getClass();
                    zIsAssignableFrom2 = Integer.class.isAssignableFrom(componentType2);
                } catch (Throwable th2) {
                    Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, th2, null, fVar, 4);
                    zIsAssignableFrom2 = false;
                }
                if (!zIsAssignableFrom2) {
                    try {
                        Class<?> componentType3 = objArr.getClass().getComponentType();
                        componentType3.getClass();
                        zIsAssignableFrom3 = Float.class.isAssignableFrom(componentType3);
                    } catch (Throwable th3) {
                        Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
                        com.moengage.firebase.a.q(1, th3, null, fVar, 4);
                        zIsAssignableFrom3 = false;
                    }
                    if (!zIsAssignableFrom3) {
                        try {
                            Class<?> componentType4 = objArr.getClass().getComponentType();
                            componentType4.getClass();
                            zIsAssignableFrom4 = Short.class.isAssignableFrom(componentType4);
                        } catch (Throwable th4) {
                            Lazy lazy4 = com.moengage.core.internal.logger.g.f24176c;
                            com.moengage.firebase.a.q(1, th4, null, fVar, 4);
                            zIsAssignableFrom4 = false;
                        }
                        if (!zIsAssignableFrom4) {
                            try {
                                Class<?> componentType5 = objArr.getClass().getComponentType();
                                componentType5.getClass();
                                zIsAssignableFrom5 = Long.class.isAssignableFrom(componentType5);
                            } catch (Throwable th5) {
                                Lazy lazy5 = com.moengage.core.internal.logger.g.f24176c;
                                com.moengage.firebase.a.q(1, th5, null, fVar, 4);
                                zIsAssignableFrom5 = false;
                            }
                            if (!zIsAssignableFrom5) {
                                try {
                                    Class<?> componentType6 = objArr.getClass().getComponentType();
                                    componentType6.getClass();
                                    zIsAssignableFrom6 = Double.class.isAssignableFrom(componentType6);
                                } catch (Throwable th6) {
                                    Lazy lazy6 = com.moengage.core.internal.logger.g.f24176c;
                                    com.moengage.firebase.a.q(1, th6, null, fVar, 4);
                                    zIsAssignableFrom6 = false;
                                }
                                if (!zIsAssignableFrom6) {
                                    try {
                                        Class<?> componentType7 = objArr.getClass().getComponentType();
                                        componentType7.getClass();
                                        zIsAssignableFrom7 = JSONObject.class.isAssignableFrom(componentType7);
                                    } catch (Throwable th7) {
                                        Lazy lazy7 = com.moengage.core.internal.logger.g.f24176c;
                                        com.moengage.firebase.a.q(1, th7, null, fVar, 4);
                                        zIsAssignableFrom7 = false;
                                    }
                                    if (!zIsAssignableFrom7) {
                                        z = false;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public static final boolean v0(Object obj) {
        obj.getClass();
        return (obj instanceof int[]) || (obj instanceof short[]) || (obj instanceof double[]) || (obj instanceof float[]) || (obj instanceof long[]);
    }

    public static final boolean w0(Context context, com.moengage.core.internal.model.t tVar) {
        context.getClass();
        tVar.getClass();
        return com.bumptech.glide.e.w(tVar).b && !com.moengage.core.internal.h.f(context, tVar).b.N().f24338a;
    }

    public static final boolean x0(com.moengage.core.internal.model.d dVar) {
        dVar.getClass();
        return dVar.f24219d == UserAttributeLevel.PORTFOLIO;
    }

    public static boolean y0(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f20937c == null) {
            f20937c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f20937c.booleanValue();
        if (f20938d == null) {
            f20938d = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (f20938d.booleanValue()) {
            return !m.H() || Build.VERSION.SDK_INT >= 30;
        }
        return false;
    }

    public static final androidx.work.impl.model.e z0(Function2 function2, Function1 function1) {
        b3 b3Var = new b3(function2, 7);
        u.m(1, function1);
        return new androidx.work.impl.model.e(1, b3Var, function1);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void B(int i2) {
        W(Integer.valueOf(i2));
    }

    @Override // kotlinx.serialization.encoding.b
    public void C(SerialDescriptor serialDescriptor, int i2, kotlinx.serialization.h hVar, Object obj) {
        serialDescriptor.getClass();
        hVar.getClass();
        V(serialDescriptor, i2);
        e(hVar, obj);
    }

    @Override // kotlinx.serialization.encoding.b
    public void E(SerialDescriptor serialDescriptor, int i2, double d2) {
        serialDescriptor.getClass();
        V(serialDescriptor, i2);
        f(d2);
    }

    @Override // kotlinx.serialization.encoding.b
    public void F(SerialDescriptor serialDescriptor, int i2, long j2) {
        serialDescriptor.getClass();
        V(serialDescriptor, i2);
        n(j2);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void G(String str) {
        str.getClass();
        W(str);
    }

    public void V(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
    }

    public void W(Object obj) {
        obj.getClass();
        throw new SerializationException("Non-serializable " + q.a(obj.getClass()) + " is not supported by " + q.a(getClass()) + " encoder");
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public kotlinx.serialization.encoding.b b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.b
    public void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void f(double d2) {
        W(Double.valueOf(d2));
    }

    @Override // kotlinx.serialization.encoding.b
    public void g(o1 o1Var, int i2, char c2) {
        o1Var.getClass();
        V(o1Var, i2);
        w(c2);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void h(byte b2) {
        W(Byte.valueOf(b2));
    }

    @Override // kotlinx.serialization.encoding.b
    public void i(SerialDescriptor serialDescriptor, int i2, kotlinx.serialization.h hVar, Object obj) {
        serialDescriptor.getClass();
        hVar.getClass();
        V(serialDescriptor, i2);
        if (hVar.getDescriptor().b()) {
            e(hVar, obj);
        } else if (obj == null) {
            p();
        } else {
            e(hVar, obj);
        }
    }

    @Override // kotlinx.serialization.encoding.b
    public void j(o1 o1Var, int i2, byte b2) {
        o1Var.getClass();
        V(o1Var, i2);
        h(b2);
    }

    @Override // kotlinx.serialization.encoding.b
    public Encoder k(o1 o1Var, int i2) {
        o1Var.getClass();
        V(o1Var, i2);
        return m(o1Var.h(i2));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void l(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        W(Integer.valueOf(i2));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public Encoder m(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void n(long j2) {
        W(Long.valueOf(j2));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void p() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void q(short s) {
        W(Short.valueOf(s));
    }

    @Override // kotlinx.serialization.encoding.b
    public void r(o1 o1Var, int i2, short s) {
        o1Var.getClass();
        V(o1Var, i2);
        q(s);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void s(boolean z) {
        W(Boolean.valueOf(z));
    }

    @Override // kotlinx.serialization.encoding.b
    public void t(SerialDescriptor serialDescriptor, int i2, float f2) {
        serialDescriptor.getClass();
        V(serialDescriptor, i2);
        v(f2);
    }

    @Override // kotlinx.serialization.encoding.b
    public void u(int i2, int i3, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        V(serialDescriptor, i2);
        B(i3);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void v(float f2) {
        W(Float.valueOf(f2));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void w(char c2) {
        W(Character.valueOf(c2));
    }

    @Override // kotlinx.serialization.encoding.b
    public void y(SerialDescriptor serialDescriptor, int i2, boolean z) {
        serialDescriptor.getClass();
        V(serialDescriptor, i2);
        s(z);
    }

    @Override // kotlinx.serialization.encoding.b
    public void z(SerialDescriptor serialDescriptor, int i2, String str) {
        serialDescriptor.getClass();
        str.getClass();
        V(serialDescriptor, i2);
        G(str);
    }
}
