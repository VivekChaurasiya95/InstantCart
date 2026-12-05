package com.facebook.appevents;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.u;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.text.a1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.work.BackoffPolicy;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.a0;
import androidx.work.impl.model.p;
import androidx.work.impl.q;
import androidx.work.z;
import com.bumptech.glide.load.model.y;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.compose.inputfield.model.x;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.feature.dynamicAppIcon.AppIconSchedulerWorker;
import in.swiggy.android.nux.login.LoginActivityV2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.g1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f16029a = true;
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile in.swiggy.android.swiggylynx.liveupdate.a f16030c;

    public static final in.swiggy.android.nux.loginsignup.g A(Fragment fragment) {
        if (!(fragment.requireActivity() instanceof LoginActivityV2)) {
            return null;
        }
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        fragmentActivityRequireActivity.getClass();
        return ((LoginActivityV2) fragmentActivityRequireActivity).A;
    }

    public static final float B(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(-1632607678);
        i0Var.j0(1076531830);
        g0 g0Var = (g0) i0Var.k(l0.f44793a);
        i0Var.s(false);
        float fC = androidx.compose.ui.unit.o.c(g0Var.s.b.f8385c);
        i0Var.j0(1043118094);
        z2 z2Var = e0.f44707a;
        d0 d0Var = (d0) i0Var.k(z2Var);
        i0Var.s(false);
        d0Var.getClass();
        i0Var.j0(1043118094);
        d0 d0Var2 = (d0) i0Var.k(z2Var);
        i0Var.s(false);
        d0Var2.getClass();
        float f2 = ((fC + 2.0f) + 2.0f) / 2.0f;
        i0Var.s(false);
        return f2;
    }

    public static final String C(String str, String str2) {
        if (str2 == null) {
            return str != null ? "MoEngage-".concat(str) : "MoEngage";
        }
        if (str == null) {
            return "MoEngage-Instance-".concat(str2);
        }
        return "MoEngage-Instance-" + str2 + '-' + str;
    }

    public static final in.swiggy.android.dls.compose.inputfield.model.m D(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(-413479772);
        TextStyle textStyle = TextStyle.BODY1_MEDIUM;
        TextStyle textStyle2 = TextStyle.BODY2_MEDIUM;
        TextStyle textStyle3 = TextStyle.BODY3_MEDIUM;
        TextColor textColor = TextColor.SPECIAL_BUTTON_TEXT;
        i0Var.j0(1043118094);
        z2 z2Var = e0.f44707a;
        d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) i0Var.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
        i0Var.s(false);
        d0Var.getClass();
        in.swiggy.android.dls.compose.inputfield.model.m mVar2 = new in.swiggy.android.dls.compose.inputfield.model.m(textStyle, textStyle2, textStyle3, textColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 2.0f, 4.0f, 1);
        i0Var.s(false);
        return mVar2;
    }

    public static final in.swiggy.android.dls.compose.inputfield.model.m E(int i2, androidx.compose.runtime.m mVar, boolean z) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(-349661052);
        TextStyle textStyle = TextStyle.BODY3_MEDIUM;
        TextStyle textStyle2 = TextStyle.BODY2_MEDIUM;
        TextColor textColor = z ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_DISABLED;
        float fB = B(i0Var);
        i0Var.j0(1043118094);
        z2 z2Var = e0.f44707a;
        d0 d0Var = (d0) i0Var.k(z2Var);
        i0Var.s(false);
        d0Var.getClass();
        i0Var.j0(1043118094);
        d0 d0Var2 = (d0) i0Var.k(z2Var);
        i0Var.s(false);
        d0Var2.getClass();
        float f2 = 2.0f + fB + 12.0f;
        i0Var.j0(1043118094);
        d0 d0Var3 = (d0) i0Var.k(z2Var);
        i0Var.s(false);
        d0Var3.getClass();
        in.swiggy.android.dls.compose.inputfield.model.m mVar2 = new in.swiggy.android.dls.compose.inputfield.model.m(textStyle, textStyle2, textStyle2, textColor, f2, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i2);
        i0Var.s(false);
        return mVar2;
    }

    public static Object F(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static final float[] G(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[3];
        float f4 = fArr[6];
        float f5 = fArr[1];
        float f6 = fArr[4];
        float f7 = fArr[7];
        float f8 = fArr[2];
        float f9 = fArr[5];
        float f10 = fArr[8];
        float f11 = (f6 * f10) - (f7 * f9);
        float f12 = (f7 * f8) - (f5 * f10);
        float f13 = (f5 * f9) - (f6 * f8);
        float f14 = (f4 * f13) + (f3 * f12) + (f2 * f11);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f11 / f14;
        fArr2[1] = f12 / f14;
        fArr2[2] = f13 / f14;
        fArr2[3] = ((f4 * f9) - (f3 * f10)) / f14;
        fArr2[4] = ((f10 * f2) - (f4 * f8)) / f14;
        fArr2[5] = ((f8 * f3) - (f9 * f2)) / f14;
        fArr2[6] = ((f3 * f7) - (f4 * f6)) / f14;
        fArr2[7] = ((f4 * f5) - (f7 * f2)) / f14;
        fArr2[8] = ((f2 * f6) - (f3 * f5)) / f14;
        return fArr2;
    }

    public static boolean H() {
        AccessToken accessToken = com.facebook.g.f16254f.q().f16257c;
        return (accessToken == null || new Date().after(accessToken.f15881a)) ? false : true;
    }

    public static final float[] I(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f2 = fArr[0] * fArr2[0];
        float f3 = fArr[3];
        float f4 = fArr2[1];
        float f5 = fArr[6];
        float f6 = fArr2[2];
        fArr3[0] = (f5 * f6) + (f3 * f4) + f2;
        float f7 = fArr[1];
        float f8 = fArr2[0];
        float f9 = fArr[4];
        float f10 = fArr[7];
        float f11 = f10 * f6;
        fArr3[1] = f11 + (f4 * f9) + (f7 * f8);
        float f12 = fArr[2] * f8;
        float f13 = fArr[5];
        float f14 = (fArr2[1] * f13) + f12;
        float f15 = fArr[8];
        fArr3[2] = (f6 * f15) + f14;
        float f16 = fArr[0];
        float f17 = fArr2[3] * f16;
        float f18 = fArr2[4];
        float f19 = (f3 * f18) + f17;
        float f20 = fArr2[5];
        fArr3[3] = (f5 * f20) + f19;
        float f21 = fArr[1];
        float f22 = fArr2[3];
        float f23 = f9 * f18;
        fArr3[4] = (f10 * f20) + f23 + (f21 * f22);
        float f24 = fArr[2];
        float f25 = f20 * f15;
        fArr3[5] = f25 + (f13 * fArr2[4]) + (f22 * f24);
        float f26 = f16 * fArr2[6];
        float f27 = fArr[3];
        float f28 = fArr2[7];
        float f29 = (f27 * f28) + f26;
        float f30 = fArr2[8];
        fArr3[6] = (f5 * f30) + f29;
        float f31 = fArr2[6];
        float f32 = f10 * f30;
        fArr3[7] = f32 + (fArr[4] * f28) + (f21 * f31);
        float f33 = f15 * f30;
        fArr3[8] = f33 + (fArr[5] * fArr2[7]) + (f24 * f31);
        return fArr3;
    }

    public static final float[] J(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f2 = fArr2[0];
        float f3 = fArr2[1];
        float f4 = fArr2[2];
        fArr2[0] = (fArr[6] * f4) + (fArr[3] * f3) + (fArr[0] * f2);
        fArr2[1] = (fArr[7] * f4) + (fArr[4] * f3) + (fArr[1] * f2);
        fArr2[2] = (fArr[8] * f4) + (fArr[5] * f3) + (fArr[2] * f2);
        return fArr2;
    }

    public static Pair K(String str) {
        Integer intOrNull;
        Integer intOrNull2;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{":"}, false, 0, 6, null);
        String str2 = (String) CollectionsKt.W(0, listSplit$default);
        int iD = r.d((str2 == null || (intOrNull2 = StringsKt.toIntOrNull(str2)) == null) ? 0 : intOrNull2.intValue(), 0, 23);
        String str3 = (String) CollectionsKt.W(1, listSplit$default);
        return new Pair(Integer.valueOf(iD), Integer.valueOf(r.d((str3 == null || (intOrNull = StringsKt.toIntOrNull(str3)) == null) ? 0 : intOrNull.intValue(), 0, 59)));
    }

    public static final synchronized void L(y yVar) {
        m mVar;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(f.class)) {
            return;
        }
        try {
            yVar.getClass();
            PersistedEvents persistedEventsP = c.P();
            for (AccessTokenAppIdPair accessTokenAppIdPair : yVar.d()) {
                synchronized (yVar) {
                    accessTokenAppIdPair.getClass();
                    mVar = (m) yVar.f15382a.get(accessTokenAppIdPair);
                }
                if (mVar == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                persistedEventsP.a(accessTokenAppIdPair, mVar.c());
            }
            c.U(persistedEventsP);
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, f.class);
        }
    }

    public static final synchronized void M(AccessTokenAppIdPair accessTokenAppIdPair, m mVar) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(f.class)) {
            return;
        }
        try {
            PersistedEvents persistedEventsP = c.P();
            persistedEventsP.a(accessTokenAppIdPair, mVar.c());
            c.U(persistedEventsP);
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, f.class);
        }
    }

    public static void N(AtomicLong atomicLong, long j2) {
        long j3;
        long j4;
        do {
            j3 = atomicLong.get();
            if (j3 == Long.MAX_VALUE) {
                return;
            }
            j4 = j3 - j2;
            if (j4 < 0) {
                j.G(new IllegalStateException(androidx.camera.camera2.internal.l.k(j4, "More produced than requested: ")));
                j4 = 0;
            }
        } while (!atomicLong.compareAndSet(j3, j4));
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0185  */
    /* JADX WARN: Code duplicated, block: B:59:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static long O(Context context, in.swiggy.android.feature.dynamicAppIcon.a aVar, SharedPreferences sharedPreferences) {
        in.swiggy.android.feature.dynamicAppIcon.f fVar;
        boolean z;
        boolean z2;
        boolean z3;
        ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy;
        Long lA;
        Long lA2;
        Object next;
        androidx.work.d0 d0Var;
        context.getClass();
        sharedPreferences.getClass();
        String strG = aVar.getScheduledTimeHHmm();
        if (strG == null) {
            strG = "00:00";
        }
        String str = strG;
        Pair pairK = K(str);
        int iIntValue = ((Number) pairK.f87263a).intValue();
        int iIntValue2 = ((Number) pairK.b).intValue();
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, iIntValue);
        calendar.set(12, iIntValue2);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.getTimeInMillis() <= System.currentTimeMillis()) {
            calendar.add(6, 1);
        }
        long timeInMillis = calendar.getTimeInMillis() - System.currentTimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis + timeInMillis;
        try {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            q qVarE = q.e(applicationContext);
            qVarE.getClass();
            List list = (List) androidx.work.impl.utils.n.c(qVarE.f12701c, qVarE.f12702d, "AppIconSchedulerWorker").b.get();
            list.getClass();
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                d0Var = (androidx.work.d0) next;
                if (d0Var.c() == WorkInfo$State.ENQUEUED) {
                    break;
                }
            } while (d0Var.c() != WorkInfo$State.RUNNING);
            androidx.work.d0 d0Var2 = (androidx.work.d0) next;
            if (d0Var2 != null) {
                long jA = d0Var2.a();
                Long lValueOf = Long.valueOf(jA);
                if (jA <= 0 || jA == Long.MAX_VALUE) {
                    lValueOf = null;
                }
                fVar = new in.swiggy.android.feature.dynamicAppIcon.f(lValueOf, d0Var2.b(), d0Var2.c() == WorkInfo$State.RUNNING);
            } else {
                fVar = null;
            }
        } catch (Exception e2) {
            w.l("AppIconSchedulerWorker", e2);
        }
        Pair pairK2 = K(str);
        String str2 = String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((Number) pairK2.f87263a).intValue()), Integer.valueOf(((Number) pairK2.b).intValue())}, 2));
        boolean zE = Intrinsics.e(sharedPreferences.getString("app_icon_worker_scheduled_hhmm", null), str2);
        if (fVar != null && (lA2 = fVar.a()) != null) {
            z = zE;
            long jLongValue = lA2.longValue();
            if (jLongValue > jCurrentTimeMillis) {
                Pair pairK3 = K(str);
                int iIntValue3 = ((Number) pairK3.f87263a).intValue();
                int iIntValue4 = ((Number) pairK3.b).intValue();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(jLongValue);
                int iAbs = Math.abs((calendar2.get(12) + (calendar2.get(11) * 60)) - ((iIntValue3 * 60) + iIntValue4));
                z2 = ((long) Math.min(iAbs, 1440 - iAbs)) > 2;
            }
            if (fVar == null && z && (fVar.c() || fVar.b() > 0 || !z2)) {
                z3 = true;
            } else {
                z3 = false;
            }
            Context applicationContext2 = context.getApplicationContext();
            applicationContext2.getClass();
            Object objY = kotlin.jvm.internal.m.y(applicationContext2, false);
            a0 a0Var = (a0) ((z) ((z) ((z) new z(AppIconSchedulerWorker.class, 1L, TimeUnit.DAYS).f(timeInMillis, TimeUnit.MILLISECONDS)).e(BackoffPolicy.LINEAR, 5L, TimeUnit.MINUTES)).a("AppIconSchedulerWorker")).b();
            if (z3) {
                existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.KEEP;
            } else {
                existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE;
            }
            kotlin.jvm.internal.m.l(objY, "AppIconSchedulerWorker", existingPeriodicWorkPolicy, a0Var);
            if (z3) {
                sharedPreferences.edit().putString("app_icon_worker_scheduled_hhmm", str2).apply();
                return j2;
            }
            fVar.getClass();
            lA = fVar.a();
            if (lA != null) {
                return lA.longValue();
            }
            return j2;
        }
        z = zE;
        if (fVar == null) {
            z3 = false;
        } else {
            z3 = false;
        }
        Context applicationContext3 = context.getApplicationContext();
        applicationContext3.getClass();
        Object objY2 = kotlin.jvm.internal.m.y(applicationContext3, false);
        a0 a0Var2 = (a0) ((z) ((z) ((z) new z(AppIconSchedulerWorker.class, 1L, TimeUnit.DAYS).f(timeInMillis, TimeUnit.MILLISECONDS)).e(BackoffPolicy.LINEAR, 5L, TimeUnit.MINUTES)).a("AppIconSchedulerWorker")).b();
        if (z3) {
            existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.KEEP;
        } else {
            existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE;
        }
        kotlin.jvm.internal.m.l(objY2, "AppIconSchedulerWorker", existingPeriodicWorkPolicy, a0Var2);
        if (z3) {
            sharedPreferences.edit().putString("app_icon_worker_scheduled_hhmm", str2).apply();
            return j2;
        }
        fVar.getClass();
        lA = fVar.a();
        if (lA != null) {
            return lA.longValue();
        }
        return j2;
    }

    public static final kotlinx.serialization.json.l P(kotlinx.serialization.json.b bVar, Object obj, kotlinx.serialization.h hVar) {
        bVar.getClass();
        hVar.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        new kotlinx.serialization.json.internal.o(bVar, new g1(ref$ObjectRef, 2), 1).e(hVar, obj);
        Object obj2 = ref$ObjectRef.f87429a;
        if (obj2 != null) {
            return (kotlinx.serialization.json.l) obj2;
        }
        Intrinsics.l(APIConstants.PAYMENT_API_RESULT);
        throw null;
    }

    public static androidx.compose.animation.core.j a(float f2, float f3, int i2) {
        if ((i2 & 2) != 0) {
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        return new androidx.compose.animation.core.j(androidx.compose.animation.core.c.f2488i, Float.valueOf(f2), new androidx.compose.animation.core.k(f3), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final void b(j jVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.dls.compose.inputfield.model.m mVarY;
        String strD;
        TextStyle textStyle;
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-211200445);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(jVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && i0Var.I()) {
            i0Var.c0();
        } else {
            i0Var.j0(-796704228);
            boolean z = jVar instanceof in.swiggy.android.dls.compose.inputfield.model.o;
            int iMax = 1;
            if (z) {
                i0Var.j0(-626224239);
                in.swiggy.android.dls.compose.inputfield.model.z zVar = ((in.swiggy.android.dls.compose.inputfield.model.o) jVar).f44415c.f44421c;
                if (zVar instanceof in.swiggy.android.dls.compose.inputfield.model.y) {
                    i0Var.j0(-1128576503);
                    mVarY = E(1, i0Var, ((in.swiggy.android.dls.compose.inputfield.model.y) zVar).b);
                    i0Var.s(false);
                } else if (zVar instanceof x) {
                    i0Var.j0(-1128573848);
                    if (((x) zVar).f44437c) {
                        i0Var.j0(-1128573291);
                        mVarY = x(i0Var);
                    } else {
                        i0Var.j0(-1128572298);
                        mVarY = D(i0Var);
                    }
                    i0Var.s(false);
                    i0Var.s(false);
                } else {
                    if (!(zVar instanceof in.swiggy.android.dls.compose.inputfield.model.w)) {
                        throw defpackage.w.y(-1128579197, i0Var, false);
                    }
                    i0Var.j0(-1128570215);
                    in.swiggy.android.dls.compose.inputfield.model.w wVar = (in.swiggy.android.dls.compose.inputfield.model.w) zVar;
                    if (wVar.f44434d) {
                        i0Var.j0(-1128569675);
                        mVarY = x(i0Var);
                    } else {
                        i0Var.j0(-1128568665);
                        mVarY = y(wVar.b, i0Var);
                    }
                    i0Var.s(false);
                    i0Var.s(false);
                }
                i0Var.s(false);
            } else {
                if (!(jVar instanceof in.swiggy.android.dls.compose.inputfield.model.n)) {
                    throw defpackage.w.y(-1128580037, i0Var, false);
                }
                i0Var.j0(-625785372);
                in.swiggy.android.dls.compose.inputfield.model.n nVar = (in.swiggy.android.dls.compose.inputfield.model.n) jVar;
                in.swiggy.android.dls.compose.inputfield.model.h hVarA = nVar.b0().a();
                if (hVarA instanceof in.swiggy.android.dls.compose.inputfield.model.g) {
                    i0Var.j0(-1128562464);
                    boolean zB = ((in.swiggy.android.dls.compose.inputfield.model.g) hVarA).b();
                    in.swiggy.android.discovery.b bVarB = nVar.b0().b();
                    if ((bVarB instanceof in.swiggy.android.dls.compose.inputfield.model.b) || (bVarB instanceof in.swiggy.android.dls.compose.inputfield.model.c)) {
                        iMax = Math.max(2, 3);
                    } else if (!Intrinsics.e(bVarB, in.swiggy.android.dls.compose.inputfield.model.d.b)) {
                        p.j();
                        return;
                    }
                    mVarY = E(iMax, i0Var, zB);
                    i0Var.s(false);
                } else if (hVarA instanceof in.swiggy.android.dls.compose.inputfield.model.f) {
                    i0Var.j0(-1128558072);
                    if (((in.swiggy.android.dls.compose.inputfield.model.f) hVarA).b()) {
                        i0Var.j0(-1128557515);
                        mVarY = x(i0Var);
                    } else {
                        i0Var.j0(-1128556522);
                        mVarY = D(i0Var);
                    }
                    i0Var.s(false);
                    i0Var.s(false);
                } else {
                    if (!(hVarA instanceof in.swiggy.android.dls.compose.inputfield.model.e)) {
                        throw defpackage.w.y(-1128565282, i0Var, false);
                    }
                    i0Var.j0(-1128554407);
                    in.swiggy.android.dls.compose.inputfield.model.e eVar = (in.swiggy.android.dls.compose.inputfield.model.e) hVarA;
                    if (eVar.c()) {
                        i0Var.j0(-1128553867);
                        mVarY = x(i0Var);
                    } else {
                        i0Var.j0(-1128552857);
                        mVarY = y(eVar.b(), i0Var);
                    }
                    i0Var.s(false);
                    i0Var.s(false);
                }
                i0Var.s(false);
            }
            in.swiggy.android.dls.compose.inputfield.model.m mVar2 = mVarY;
            i0Var.s(false);
            y2 y2VarA = androidx.compose.animation.core.e.a(mVar2.f44409e, null, null, i0Var, 0, 14);
            y2 y2VarA2 = androidx.compose.animation.core.e.a(mVar2.f44410f, null, null, i0Var, 0, 14);
            y2 y2VarA3 = androidx.compose.animation.core.e.a(mVar2.f44412h, null, null, i0Var, 0, 14);
            y2 y2VarA4 = androidx.compose.animation.core.e.a(mVar2.f44411g, null, null, i0Var, 0, 14);
            if (z) {
                strD = ((in.swiggy.android.dls.compose.inputfield.model.o) jVar).f44415c.f44420a;
            } else {
                if (!(jVar instanceof in.swiggy.android.dls.compose.inputfield.model.n)) {
                    p.j();
                    return;
                }
                strD = ((in.swiggy.android.dls.compose.inputfield.model.n) jVar).b0().d();
            }
            i0Var.j0(1849434622);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.analytics.newrelic.h(14);
                i0Var.t0(objU);
            }
            i0Var.s(false);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.ui.semantics.r.a(qVar, (Function1) objU), ((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarN2 = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(qVarN, wVar2.Q1(), androidx.compose.ui.graphics.i0.b), ((androidx.compose.ui.unit.g) y2VarA3.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA4.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA3.getValue()).f8729a, ((androidx.compose.ui.unit.g) y2VarA4.getValue()).f8729a);
            int i4 = mVar2.f44413i;
            TextColor textColor = mVar2.f44408d;
            if (((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a < mVar2.f44409e / 3.0f) {
                textStyle = mVar2.f44406a;
            } else {
                float f2 = ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a;
                textStyle = mVar2.f44407c;
            }
            com.facebook.internal.x.f(strD, textStyle, textColor, qVarN2, i4, null, 2, false, null, false, i0Var, 1572864, 928);
            i0Var = i0Var;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u(jVar, qVar, i2, 2);
        }
    }

    public static androidx.compose.ui.graphics.colorspace.b c(androidx.compose.ui.graphics.colorspace.b bVar) {
        if (androidx.compose.ui.graphics.colorspace.i.a(bVar.b, 12884901888L)) {
            androidx.compose.ui.graphics.colorspace.o oVar = (androidx.compose.ui.graphics.colorspace.o) bVar;
            androidx.compose.ui.graphics.colorspace.q qVar = oVar.f7061d;
            androidx.compose.ui.graphics.colorspace.q qVar2 = androidx.compose.ui.graphics.colorspace.i.b;
            if (!g(qVar, qVar2)) {
                return new androidx.compose.ui.graphics.colorspace.o(oVar.f7028a, oVar.f7065h, qVar2, I(f(androidx.compose.ui.graphics.colorspace.a.b.f7027a, qVar.a(), qVar2.a()), oVar.f7066i), oVar.f7068k, oVar.n, oVar.f7062e, oVar.f7063f, oVar.f7064g, -1);
            }
        }
        return bVar;
    }

    public static void d(AtomicLong atomicLong, long j2) {
        long j3;
        do {
            j3 = atomicLong.get();
            if (j3 == Long.MAX_VALUE) {
                return;
            }
        } while (!atomicLong.compareAndSet(j3, e(j3, j2)));
    }

    public static long e(long j2, long j3) {
        long j4 = j2 + j3;
        if (j4 < 0) {
            return Long.MAX_VALUE;
        }
        return j4;
    }

    public static final float[] f(float[] fArr, float[] fArr2, float[] fArr3) {
        J(fArr, fArr2);
        J(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArrG = G(fArr);
        float f2 = fArr4[0];
        float f3 = fArr[0] * f2;
        float f4 = fArr4[1];
        float f5 = fArr[1] * f4;
        float f6 = fArr4[2];
        return I(fArrG, new float[]{f3, f5, fArr[2] * f6, fArr[3] * f2, fArr[4] * f4, fArr[5] * f6, f2 * fArr[6], f4 * fArr[7], f6 * fArr[8]});
    }

    public static final boolean g(androidx.compose.ui.graphics.colorspace.q qVar, androidx.compose.ui.graphics.colorspace.q qVar2) {
        if (qVar == qVar2) {
            return true;
        }
        return Math.abs(qVar.f7077a - qVar2.f7077a) < 0.001f && Math.abs(qVar.b - qVar2.b) < 0.001f;
    }

    public static androidx.compose.animation.core.j h(androidx.compose.animation.core.j jVar, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = ((Number) ((w2) jVar.b).getValue()).floatValue();
        }
        if ((i2 & 2) != 0) {
            f3 = ((androidx.compose.animation.core.k) jVar.f2572c).f2585a;
        }
        return new androidx.compose.animation.core.j(jVar.f2571a, Float.valueOf(f2), new androidx.compose.animation.core.k(f3), jVar.f2573d, jVar.f2574e, jVar.f2575f);
    }

    public static final androidx.compose.ui.graphics.colorspace.f i(androidx.compose.ui.graphics.colorspace.b bVar, androidx.compose.ui.graphics.colorspace.b bVar2) {
        if (bVar == bVar2) {
            return new androidx.compose.ui.graphics.colorspace.d(bVar, bVar, 1);
        }
        return (androidx.compose.ui.graphics.colorspace.i.a(bVar.b, 12884901888L) && androidx.compose.ui.graphics.colorspace.i.a(bVar2.b, 12884901888L)) ? new androidx.compose.ui.graphics.colorspace.e((androidx.compose.ui.graphics.colorspace.o) bVar, (androidx.compose.ui.graphics.colorspace.o) bVar2) : new androidx.compose.ui.graphics.colorspace.f(bVar, bVar2, 0);
    }

    public static AccessToken j(JSONObject jSONObject) throws JSONException {
        if (jSONObject.getInt(LoggingConstants.VERSION_KEY) > 1) {
            throw new FacebookException("Unknown AccessToken serialization format.");
        }
        String string = jSONObject.getString(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN);
        Date date = new Date(jSONObject.getLong("expires_at"));
        JSONArray jSONArray = jSONObject.getJSONArray("permissions");
        JSONArray jSONArray2 = jSONObject.getJSONArray("declined_permissions");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("expired_permissions");
        Date date2 = new Date(jSONObject.getLong("last_refresh"));
        String string2 = jSONObject.getString("source");
        string2.getClass();
        AccessTokenSource accessTokenSourceValueOf = AccessTokenSource.valueOf(string2);
        String string3 = jSONObject.getString("application_id");
        String string4 = jSONObject.getString("user_id");
        Date date3 = new Date(jSONObject.optLong("data_access_expiration_time", 0L));
        String strOptString = jSONObject.optString("graph_domain", null);
        string.getClass();
        string3.getClass();
        string4.getClass();
        jSONArray.getClass();
        ArrayList arrayListO0 = com.facebook.internal.x.o0(jSONArray);
        jSONArray2.getClass();
        return new AccessToken(string, string3, string4, arrayListO0, com.facebook.internal.x.o0(jSONArray2), jSONArrayOptJSONArray == null ? new ArrayList() : com.facebook.internal.x.o0(jSONArrayOptJSONArray), accessTokenSourceValueOf, date, date2, date3, strOptString);
    }

    public static final int k(int i2, List list) {
        int i3;
        byte b2;
        int i4 = ((androidx.compose.ui.text.z) CollectionsKt.c0(list)).f8710c;
        if (i2 > ((androidx.compose.ui.text.z) CollectionsKt.c0(list)).f8710c) {
            androidx.compose.ui.text.internal.a.a("Index " + i2 + " should be less or equal than last line's end " + i4);
        }
        int size = list.size() - 1;
        int i5 = 0;
        while (true) {
            if (i5 > size) {
                i3 = -(i5 + 1);
                break;
            }
            i3 = (i5 + size) >>> 1;
            androidx.compose.ui.text.z zVar = (androidx.compose.ui.text.z) list.get(i3);
            if (zVar.b > i2) {
                b2 = 1;
            } else {
                b2 = zVar.f8710c <= i2 ? (byte) -1 : (byte) 0;
            }
            if (b2 >= 0) {
                if (b2 <= 0) {
                    break;
                }
                size = i3 - 1;
            } else {
                i5 = i3 + 1;
            }
        }
        if (i3 >= 0 && i3 < list.size()) {
            return i3;
        }
        StringBuilder sbR = defpackage.w.r(i3, "Found paragraph index ", " should be in range [0, ");
        sbR.append(list.size());
        sbR.append(").\nDebug info: index=");
        sbR.append(i2);
        sbR.append(", paragraphs=[");
        sbR.append(androidx.compose.ui.util.a.b(list, null, new androidx.compose.foundation.lazy.grid.o(28), 31));
        sbR.append(']');
        androidx.compose.ui.text.internal.a.a(sbR.toString());
        return i3;
    }

    public static final int l(int i2, List list) {
        byte b2;
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            androidx.compose.ui.text.z zVar = (androidx.compose.ui.text.z) list.get(i4);
            if (zVar.f8711d > i2) {
                b2 = 1;
            } else {
                b2 = zVar.f8712e <= i2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i3 = i4 + 1;
            } else {
                if (b2 <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final int m(ArrayList arrayList, float f2) {
        byte b2;
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return 0;
        }
        if (f2 >= ((androidx.compose.ui.text.z) CollectionsKt.c0(arrayList)).f8714g) {
            return arrayList.size() - 1;
        }
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            androidx.compose.ui.text.z zVar = (androidx.compose.ui.text.z) arrayList.get(i3);
            if (zVar.f8713f > f2) {
                b2 = 1;
            } else {
                b2 = zVar.f8714g <= f2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i2 = i3 + 1;
            } else {
                if (b2 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final void n(ArrayList arrayList, long j2, Function1 function1) {
        int size = arrayList.size();
        for (int iK = k(a1.f(j2), arrayList); iK < size; iK++) {
            androidx.compose.ui.text.z zVar = (androidx.compose.ui.text.z) arrayList.get(iK);
            if (zVar.b >= a1.e(j2)) {
                return;
            }
            if (zVar.b != zVar.f8710c) {
                function1.invoke(zVar);
            }
        }
    }

    public static final kotlinx.serialization.b o(kotlinx.serialization.internal.b bVar, kotlinx.serialization.encoding.a aVar, String str) {
        bVar.getClass();
        kotlinx.serialization.b bVarA = bVar.a(aVar, str);
        if (bVarA != null) {
            return bVarA;
        }
        a2.c(str, bVar.c());
        throw null;
    }

    public static final kotlinx.serialization.h p(kotlinx.serialization.internal.b bVar, Encoder encoder, Object obj) {
        bVar.getClass();
        obj.getClass();
        kotlinx.serialization.h hVarB = bVar.b(encoder, obj);
        if (hVarB != null) {
            return hVarB;
        }
        a2.d(kotlin.jvm.internal.q.a(obj.getClass()), bVar.c());
        throw null;
    }

    public static long q(int i2, int i3, int i4, int i5) {
        int i6 = 262142;
        int iMin = Math.min(i4, 262142);
        int iMin2 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
        int i7 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i7 >= 8191) {
            if (i7 < 32767) {
                i6 = 65534;
            } else if (i7 < 65535) {
                i6 = 32766;
            } else {
                if (i7 >= 262143) {
                    androidx.compose.ui.unit.c.k(i7);
                    p.e();
                    return 0L;
                }
                i6 = 8190;
            }
        }
        return androidx.compose.ui.unit.c.a(Math.min(i6, i2), i3 != Integer.MAX_VALUE ? Math.min(i6, i3) : Integer.MAX_VALUE, iMin, iMin2);
    }

    public static long r(int i2, int i3, int i4, int i5) {
        int i6 = 262142;
        int iMin = Math.min(i2, 262142);
        int iMin2 = i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i3, 262142);
        int i7 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i7 >= 8191) {
            if (i7 < 32767) {
                i6 = 65534;
            } else if (i7 < 65535) {
                i6 = 32766;
            } else {
                if (i7 >= 262143) {
                    androidx.compose.ui.unit.c.k(i7);
                    p.e();
                    return 0L;
                }
                i6 = 8190;
            }
        }
        return androidx.compose.ui.unit.c.a(iMin, iMin2, Math.min(i6, i4), i5 != Integer.MAX_VALUE ? Math.min(i6, i5) : Integer.MAX_VALUE);
    }

    public static long s(int i2, int i3) {
        if (!((i3 >= 0) & (i2 >= 0))) {
            androidx.compose.ui.unit.j.a("width and height must be >= 0");
        }
        return androidx.compose.ui.unit.c.h(i2, i2, i3, i3);
    }

    public static ApiException t(Status status) {
        return status.f20592c != null ? new ResolvableApiException(status) : new ApiException(status);
    }

    public static AccessToken v() {
        return com.facebook.g.f16254f.q().f16257c;
    }

    public static String w(androidx.compose.ui.text.font.a aVar, int i2) {
        aVar.getClass();
        if (i2 <= 16777215) {
            return String.valueOf(i2);
        }
        try {
            String resourceName = aVar.f8412a.getResources().getResourceName(i2);
            resourceName.getClass();
            return resourceName;
        } catch (Resources.NotFoundException unused) {
            return String.valueOf(i2);
        }
    }

    public static final in.swiggy.android.dls.compose.inputfield.model.m x(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1905357827);
        TextStyle textStyle = TextStyle.BODY1_MEDIUM;
        TextStyle textStyle2 = TextStyle.BODY2_MEDIUM;
        TextStyle textStyle3 = TextStyle.BODY3_MEDIUM;
        TextColor textColor = TextColor.COLOR_NEGATIVE;
        i0Var.j0(1043118094);
        z2 z2Var = e0.f44707a;
        d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) i0Var.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
        i0Var.s(false);
        d0Var.getClass();
        in.swiggy.android.dls.compose.inputfield.model.m mVar2 = new in.swiggy.android.dls.compose.inputfield.model.m(textStyle, textStyle2, textStyle3, textColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 2.0f, 4.0f, 1);
        i0Var.s(false);
        return mVar2;
    }

    public static final in.swiggy.android.dls.compose.inputfield.model.m y(boolean z, androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(-1956503619);
        TextStyle textStyle = TextStyle.BODY1_MEDIUM;
        TextStyle textStyle2 = TextStyle.BODY2_MEDIUM;
        TextStyle textStyle3 = TextStyle.BODY3_MEDIUM;
        TextColor textColor = z ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
        i0Var.j0(1043118094);
        z2 z2Var = e0.f44707a;
        d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) i0Var.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
        i0Var.s(false);
        d0Var.getClass();
        in.swiggy.android.dls.compose.inputfield.model.m mVar2 = new in.swiggy.android.dls.compose.inputfield.model.m(textStyle, textStyle2, textStyle3, textColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 2.0f, 4.0f, 1);
        i0Var.s(false);
        return mVar2;
    }

    public static androidx.core.os.i z(Configuration configuration) {
        return new androidx.core.os.i(new androidx.core.os.j(configuration.getLocales()));
    }

    public abstract void u(com.google.android.material.shape.y yVar, float f2, float f3);
}
