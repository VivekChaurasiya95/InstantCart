package in.swiggy.android.feature.logout;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.text.i1;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.f0;
import androidx.compose.ui.text.font.h;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.p;
import androidx.compose.ui.unit.d;
import androidx.core.content.res.j;
import androidx.core.view.k2;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.work.impl.model.k;
import androidx.work.impl.model.s;
import com.google.android.exoplayer2.x;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.google.android.material.internal.m;
import com.moengage.core.internal.model.analytics.c;
import com.moengage.core.internal.utils.e;
import com.moengage.core.internal.utils.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.o;
import in.swiggy.android.dls.compose.addbutton.u;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.collections.y0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.v;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f49544a;
    public static Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static in.swiggy.android.analytics.newrelic.models.b f49545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static SharedPreferences f49546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static in.swiggy.android.repositories.interfaces.a f49547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile String f49548f;

    public static ArrayList A(Parcel parcel, int i2, Parcelable.Creator creator) {
        int iE0 = e0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iE0);
        return arrayListCreateTypedArrayList;
    }

    public static void B(int i2, Parcel parcel) {
        if (parcel.dataPosition() != i2) {
            throw new SafeParcelReader$ParseException(l.u(new StringBuilder(String.valueOf(i2).length() + 26), "Overread allowed size end=", i2), parcel);
        }
    }

    public static final boolean C(long j2, long j3) {
        return j2 == j3;
    }

    public static final f D(Pair... pairArr) {
        return new f(p0.g((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
    }

    public static final k E(s sVar) {
        sVar.getClass();
        return new k(sVar.f12654a, sVar.t);
    }

    public static SharedPreferences F(Context context) {
        return context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
    }

    public static final String G(long j2) {
        Date date = new Date();
        date.setTime(j2);
        TimeZone timeZone = e.f24607a;
        GregorianCalendar gregorianCalendar = new GregorianCalendar(e.f24607a, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb = new StringBuilder(24);
        e.b(sb, gregorianCalendar.get(1), 4);
        sb.append('-');
        e.b(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        e.b(sb, gregorianCalendar.get(5), 2);
        sb.append('T');
        e.b(sb, gregorianCalendar.get(11), 2);
        sb.append(':');
        e.b(sb, gregorianCalendar.get(12), 2);
        sb.append(':');
        e.b(sb, gregorianCalendar.get(13), 2);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        e.b(sb, gregorianCalendar.get(14), 3);
        sb.append('Z');
        return sb.toString();
    }

    public static final void H(View view, boolean z) {
        view.getClass();
        x xVar = new x(z, 2);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(view, xVar);
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new m(4));
        }
    }

    public static final boolean I() {
        boolean z;
        String str = Build.TAGS;
        Process processExec = null;
        if (!Intrinsics.e(str != null ? Boolean.valueOf(StringsKt.K(str, "test-keys", false)) : null, Boolean.TRUE) && !new File(new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"}[0]).exists()) {
            try {
                processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", "su"});
                z = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null;
                processExec.destroy();
            } catch (Throwable unused) {
                if (processExec != null) {
                    processExec.destroy();
                }
                z = false;
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public static final boolean J(c cVar) {
        if (cVar == null) {
            return true;
        }
        String str = cVar.f24202a;
        if (str != null && str.length() != 0) {
            return false;
        }
        String str2 = cVar.b;
        if (str2 != null && str2.length() != 0) {
            return false;
        }
        String str3 = cVar.f24203c;
        if (str3 != null && str3.length() != 0) {
            return false;
        }
        String str4 = cVar.f24204d;
        if (str4 != null && str4.length() != 0) {
            return false;
        }
        String str5 = cVar.f24206f;
        if (str5 != null && str5.length() != 0) {
            return false;
        }
        String str6 = cVar.f24207g;
        return (str6 == null || str6.length() == 0) && cVar.f24208h.isEmpty();
    }

    public static final boolean K(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[2] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[3] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[4] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[5] == 1.0f && fArr[6] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[7] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[8] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[9] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[10] == 1.0f && fArr[11] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[12] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[13] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[14] == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fArr[15] == 1.0f;
    }

    public static final boolean L(androidx.compose.foundation.text.selection.p0 p0Var, boolean z) {
        c0 c0VarC;
        i1 i1Var = p0Var.f5195d;
        if (i1Var == null || (c0VarC = i1Var.c()) == null) {
            return false;
        }
        androidx.compose.ui.geometry.c cVarN0 = com.google.android.play.core.appupdate.b.N0(c0VarC);
        long jM = p0Var.m(z);
        float f2 = cVarN0.f6993a;
        float f3 = cVarN0.f6994c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM >> 32));
        if (f2 > fIntBitsToFloat || fIntBitsToFloat > f3) {
            return false;
        }
        float f4 = cVarN0.b;
        float f5 = cVarN0.f6995d;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM & 4294967295L));
        return f4 <= fIntBitsToFloat2 && fIntBitsToFloat2 <= f5;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x003f A[SYNTHETIC] */
    public static boolean M(in.swiggy.android.analytics.newrelic.models.c cVar, String str) {
        Iterator it;
        Object next;
        in.swiggy.android.analytics.newrelic.models.a aVar;
        int iB;
        Integer num;
        int iIntValue;
        ArrayList arrayListC;
        if (cVar != null && (arrayListC = cVar.getUserIds()) != null) {
            String str2 = f49544a;
            if (str2 == null) {
                str2 = "";
            }
            if (!arrayListC.contains(str2)) {
                if (cVar != null) {
                    it = cVar.getEventParameters().iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!StringsKt.K(str, ((in.swiggy.android.analytics.newrelic.models.a) next).getEventParameter(), false));
                    aVar = (in.swiggy.android.analytics.newrelic.models.a) next;
                    if (aVar != null) {
                        iB = aVar.getSampling();
                        num = b;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (iB > iIntValue) {
                            return true;
                        }
                    }
                }
            }
        } else if (cVar != null && cVar.getEnabled()) {
            it = cVar.getEventParameters().iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.K(str, ((in.swiggy.android.analytics.newrelic.models.a) next).getEventParameter(), false));
            aVar = (in.swiggy.android.analytics.newrelic.models.a) next;
            if (aVar != null) {
                iB = aVar.getSampling();
                num = b;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iB > iIntValue) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final int N(Resources.Theme theme, int i2) {
        theme.getClass();
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static final void R(f fVar, String str, Number number) {
        str.getClass();
        fVar.f(str, kotlinx.serialization.json.m.b(number));
    }

    public static final void S(f fVar, String str, String str2) {
        str.getClass();
        fVar.f(str, kotlinx.serialization.json.m.c(str2));
    }

    public static boolean T(int i2, Parcel parcel) {
        n0(parcel, i2, 4);
        return parcel.readInt() != 0;
    }

    public static byte U(int i2, Parcel parcel) {
        n0(parcel, i2, 4);
        return (byte) parcel.readInt();
    }

    public static double V(int i2, Parcel parcel) {
        n0(parcel, i2, 8);
        return parcel.readDouble();
    }

    public static Double W(int i2, Parcel parcel) {
        int iE0 = e0(i2, parcel);
        if (iE0 == 0) {
            return null;
        }
        o0(parcel, iE0, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static float X(int i2, Parcel parcel) {
        n0(parcel, i2, 4);
        return parcel.readFloat();
    }

    public static Float Y(int i2, Parcel parcel) {
        int iE0 = e0(i2, parcel);
        if (iE0 == 0) {
            return null;
        }
        o0(parcel, iE0, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static IBinder Z(int i2, Parcel parcel) {
        int iE0 = e0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iE0);
        return strongBinder;
    }

    public static androidx.compose.ui.text.a a(String str, b1 b1Var, long j2, d dVar, h hVar, EmptyList emptyList, int i2, int i3) {
        if ((i3 & 32) != 0) {
            emptyList = EmptyList.f87280a;
        }
        return new androidx.compose.ui.text.a(new androidx.compose.ui.text.platform.d(str, b1Var, emptyList, EmptyList.f87280a, hVar, dVar), i2, 1, j2);
    }

    public static int a0(int i2, Parcel parcel) {
        n0(parcel, i2, 4);
        return parcel.readInt();
    }

    public static final boolean b(b1 b1Var) {
        f0 f0Var;
        h0 h0Var = b1Var.f8380c;
        p pVar = (h0Var == null || (f0Var = h0Var.b) == null) ? null : new p(f0Var.b);
        boolean z = false;
        if (pVar != null && pVar.f8565a == 1) {
            z = true;
        }
        return !z;
    }

    public static Integer b0(int i2, Parcel parcel) {
        int iE0 = e0(i2, parcel);
        if (iE0 == 0) {
            return null;
        }
        o0(parcel, iE0, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static final void c(View view) {
        view.getClass();
        o oVar = new o(view, 0);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(view, oVar);
        if (!view.isAttachedToWindow()) {
            view.addOnAttachStateChangeListener(new m(2));
            return;
        }
        if (Build.VERSION.SDK_INT > 27) {
            view.requestApplyInsets();
            return;
        }
        k2 k2VarA = androidx.core.view.p0.a(view);
        if (k2VarA != null) {
            x0.d(view, k2VarA);
        } else {
            view.requestApplyInsets();
        }
    }

    public static long c0(int i2, Parcel parcel) {
        n0(parcel, i2, 8);
        return parcel.readLong();
    }

    public static final q d(q qVar, String str) {
        qVar.getClass();
        q qVarG = n.b;
        if (str != null && !StringsKt.T(str)) {
            qVarG = h2.g(r.b(qVarG, false, new u(12)), str);
        }
        return qVar.then(qVarG);
    }

    public static Long d0(int i2, Parcel parcel) {
        int iE0 = e0(i2, parcel);
        if (iE0 == 0) {
            return null;
        }
        o0(parcel, iE0, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static void e(androidx.sqlite.db.e eVar, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i2 = 0;
        while (i2 < length) {
            Object obj = objArr[i2];
            i2++;
            if (obj == null) {
                eVar.i(i2);
            } else if (obj instanceof byte[]) {
                eVar.G0(i2, (byte[]) obj);
            } else if (obj instanceof Float) {
                eVar.p(i2, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                eVar.p(i2, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                eVar.b(i2, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                eVar.b(i2, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                eVar.b(i2, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                eVar.b(i2, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                eVar.n0(i2, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i2 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                eVar.b(i2, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    public static int e0(int i2, Parcel parcel) {
        return (i2 & (-65536)) != -65536 ? (char) (i2 >> 16) : parcel.readInt();
    }

    public static final Boolean f(boolean z) {
        return Boolean.valueOf(z);
    }

    public static void f0() {
        try {
            in.swiggy.android.repositories.interfaces.a aVar = f49547e;
            f49544a = aVar != null ? ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t() : null;
            SharedPreferences sharedPreferences = f49546d;
            f49545c = (in.swiggy.android.analytics.newrelic.models.b) kotlin.jvm.internal.m.t().a(sharedPreferences != null ? sharedPreferences.getString("android_new_relic_sampling", "") : null, in.swiggy.android.analytics.newrelic.models.b.class);
            SharedPreferences sharedPreferences2 = f49546d;
            b = sharedPreferences2 != null ? Integer.valueOf(sharedPreferences2.getInt("newrelic_random_number", 0)) : null;
        } catch (Throwable th) {
            w.l("NewRelicHelper", th);
        }
    }

    public static final Integer g(int i2) {
        return new Integer(i2);
    }

    public static final int g0(Context context, int i2) {
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static void h0(HashMap map) {
        String[] strArr;
        List listI;
        ConcurrentHashMap concurrentHashMap = com.facebook.appevents.o.f16206e;
        com.facebook.appevents.o oVar = com.facebook.appevents.o.f16203a;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.o.class)) {
            return;
        }
        try {
            if (!com.facebook.appevents.o.f16204c.get()) {
                oVar.b();
            }
            Iterator it = map.entrySet().iterator();
            while (true) {
                int i2 = 0;
                if (!it.hasNext()) {
                    String strQ0 = com.facebook.internal.x.q0(concurrentHashMap);
                    if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(oVar)) {
                        return;
                    }
                    try {
                        com.facebook.k.c().execute(new com.facebook.appevents.n(strQ0, i2));
                        return;
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, oVar);
                        return;
                    }
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                int length = str2.length() - 1;
                int i3 = 0;
                boolean z = false;
                while (i3 <= length) {
                    boolean z2 = Intrinsics.f(str2.charAt(!z ? i3 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i3++;
                    } else {
                        z = true;
                    }
                }
                String strF0 = com.facebook.internal.x.F0(oVar.c(str, str2.subSequence(i3, length + 1).toString()));
                if (concurrentHashMap.containsKey(str)) {
                    String str3 = (String) concurrentHashMap.get(str);
                    if (str3 == null || (listI = new Regex(",").i(str3)) == null || (strArr = (String[]) listI.toArray(new String[0])) == null) {
                        strArr = new String[0];
                    }
                    Set setD = y0.d(Arrays.copyOf(strArr, strArr.length));
                    if (setD.contains(strF0)) {
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    if (strArr.length == 0) {
                        sb.append(strF0);
                    } else if (strArr.length < 5) {
                        sb.append(str3);
                        sb.append(",");
                        sb.append(strF0);
                    } else {
                        for (int i4 = 1; i4 < 5; i4++) {
                            sb.append(strArr[i4]);
                            sb.append(",");
                        }
                        sb.append(strF0);
                        setD.remove(strArr[0]);
                    }
                    concurrentHashMap.put(str, sb.toString());
                } else {
                    concurrentHashMap.put(str, strF0);
                }
            }
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.o.class);
        }
    }

    public static void i(boolean z) {
        if (z) {
            return;
        }
        kotlinx.io.a.w();
    }

    public static void i0(int i2, Parcel parcel) {
        parcel.setDataPosition(parcel.dataPosition() + e0(i2, parcel));
    }

    public static void j(boolean z, String str) {
        if (z) {
            return;
        }
        com.google.gson.internal.c.t(str);
    }

    public static int j0(int i2) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i2) * (-862048943)), 15)) * 461845907);
    }

    public static void k(int i2, int i3, int i4, String str) {
        if (i2 < i3) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i3 + ", " + i4 + "] (too low)");
        }
        if (i2 <= i4) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i3 + ", " + i4 + "] (too high)");
    }

    public static final Object k0(kotlinx.coroutines.internal.q qVar, boolean z, kotlinx.coroutines.internal.q qVar2, Function2 function2) throws Throwable {
        Object vVar;
        Object objX;
        try {
            if (function2 instanceof BaseContinuationImpl) {
                kotlin.jvm.internal.u.m(2, function2);
                vVar = function2.invoke(qVar2, qVar);
            } else {
                vVar = kotlin.coroutines.intrinsics.a.d(function2, qVar2, qVar);
            }
        } catch (DispatchException e2) {
            Throwable th = e2.f87695a;
            qVar.W(new v(th, false));
            throw th;
        } catch (Throwable th2) {
            vVar = new v(th2, false);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (vVar == coroutineSingletons || (objX = qVar.X(vVar)) == kotlinx.coroutines.n.f88166e) {
            return coroutineSingletons;
        }
        qVar.k0();
        if (!(objX instanceof v)) {
            return kotlinx.coroutines.n.C(objX);
        }
        if (!z) {
            Throwable th3 = ((v) objX).f88286a;
            if ((th3 instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th3).f87704a == qVar) {
                if (vVar instanceof v) {
                    throw ((v) vVar).f88286a;
                }
                return vVar;
            }
        }
        throw ((v) objX).f88286a;
    }

    public static void l(int i2) {
        if (i2 >= 0) {
            return;
        }
        kotlinx.io.a.w();
    }

    public static String l0(long j2) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) == Float.intBitsToFloat(i3)) {
            return "CornerRadius.circular(" + in.swiggy.android.notificationkit.processors.b.N(Float.intBitsToFloat(i2)) + ')';
        }
        return "CornerRadius.elliptical(" + in.swiggy.android.notificationkit.processors.b.N(Float.intBitsToFloat(i2)) + ", " + in.swiggy.android.notificationkit.processors.b.N(Float.intBitsToFloat(i3)) + ')';
    }

    public static void m(int i2, String str) {
        if (i2 >= 0) {
            return;
        }
        com.google.gson.internal.c.t(str);
    }

    public static int m0(Parcel parcel) {
        int i2 = parcel.readInt();
        int iE0 = e0(i2, parcel);
        char c2 = (char) i2;
        int iDataPosition = parcel.dataPosition();
        if (c2 != 20293) {
            throw new SafeParcelReader$ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i2))), parcel);
        }
        int i3 = iE0 + iDataPosition;
        if (i3 >= iDataPosition && i3 <= parcel.dataSize()) {
            return i3;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i3).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i3);
        throw new SafeParcelReader$ParseException(sb.toString(), parcel);
    }

    public static void n(Object obj, String str) {
        if (obj != null) {
            return;
        }
        com.google.gson.internal.c.s(str);
    }

    public static void n0(Parcel parcel, int i2, int i3) {
        int iE0 = e0(i2, parcel);
        if (iE0 == i3) {
            return;
        }
        String hexString = Integer.toHexString(iE0);
        int length = String.valueOf(i3).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iE0).length() + 4 + 1);
        androidx.compose.ui.unit.a.r(i3, iE0, "Expected size ", " got ", sb);
        throw new SafeParcelReader$ParseException(defpackage.w.p(sb, " (0x", hexString, ")"), parcel);
    }

    public static void o(boolean z, String str) {
        if (z) {
            return;
        }
        defpackage.e.f(str);
    }

    public static void o0(Parcel parcel, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        String hexString = Integer.toHexString(i2);
        int length = String.valueOf(i3).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i2).length() + 4 + 1);
        androidx.compose.ui.unit.a.r(i3, i2, "Expected size ", " got ", sb);
        throw new SafeParcelReader$ParseException(defpackage.w.p(sb, " (0x", hexString, ")"), parcel);
    }

    public static int p(int i2) {
        int iMax = Math.max(i2, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (1.2d * ((double) iHighestOneBit)))) {
            return iHighestOneBit;
        }
        int i3 = iHighestOneBit << 1;
        if (i3 > 0) {
            return i3;
        }
        return 1073741824;
    }

    public static BigDecimal q(int i2, Parcel parcel) {
        int iE0 = e0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i3 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iE0);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i3);
    }

    public static Bundle r(int i2, Parcel parcel) {
        int iE0 = e0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iE0);
        return bundle;
    }

    public static byte[] s(int i2, Parcel parcel) {
        int iE0 = e0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iE0);
        return bArrCreateByteArray;
    }

    public static byte[][] t(int i2, Parcel parcel) {
        int iE0 = e0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        int i3 = parcel.readInt();
        byte[][] bArr = new byte[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[i4] = parcel.createByteArray();
        }
        parcel.setDataPosition(iDataPosition + iE0);
        return bArr;
    }

    public static int[] u(int i2, Parcel parcel) {
        int iE0 = e0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iE0);
        return iArrCreateIntArray;
    }

    public static Parcelable v(Parcel parcel, int i2, Parcelable.Creator creator) {
        int iE0 = e0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iE0);
        return parcelable;
    }

    public static String w(int i2, Parcel parcel) {
        int iE0 = e0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iE0);
        return string;
    }

    public static String[] x(int i2, Parcel parcel) {
        int iE0 = e0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iE0);
        return strArrCreateStringArray;
    }

    public static ArrayList y(int i2, Parcel parcel) {
        int iE0 = e0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iE0);
        return arrayListCreateStringArrayList;
    }

    public static Object[] z(Parcel parcel, int i2, Parcelable.Creator creator) {
        int iE0 = e0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iE0);
        return objArrCreateTypedArray;
    }

    public abstract void O(int i2);

    public abstract void P(Typeface typeface);

    public abstract void Q(int i2, Object obj, Object obj2, Object obj3);

    public void h(int i2) {
        new Handler(Looper.getMainLooper()).post(new j(this, i2, 0));
    }
}
