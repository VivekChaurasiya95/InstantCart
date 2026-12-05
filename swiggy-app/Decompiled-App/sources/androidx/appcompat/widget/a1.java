package androidx.appcompat.widget;

import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import androidx.camera.core.impl.SurfaceConfig$ConfigSize;
import androidx.camera.core.impl.SurfaceConfig$ConfigType;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a1 {
    public static void A(StringBuilder sb, Integer num, String str, Integer num2, String str2) {
        sb.append(num);
        sb.append(str);
        sb.append(num2);
        sb.append(str2);
    }

    public static void B(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static /* synthetic */ boolean C(AtomicReference atomicReference, androidx.compose.foundation.s1 s1Var, androidx.compose.foundation.s1 s1Var2) {
        while (!atomicReference.compareAndSet(s1Var, s1Var2)) {
            if (atomicReference.get() != s1Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean D(AtomicReference atomicReference, com.google.android.gms.common.api.internal.x0 x0Var) {
        while (!atomicReference.compareAndSet(null, x0Var)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }

    public static float a(float f2, float f3, float f4, float f5) {
        return ((f2 - f3) * f4) + f5;
    }

    public static int b(double d2, int i2, int i3) {
        return (Double.hashCode(d2) + i2) * i3;
    }

    public static int c(float f2, int i2, int i3) {
        return (Float.hashCode(f2) + i2) * i3;
    }

    public static int d(int i2, int i3, int i4, int i5) {
        return ((i2 * i3) / i4) + i5;
    }

    public static int f(androidx.compose.ui.text.b1 b1Var, int i2, int i3) {
        return (b1Var.hashCode() + i2) * i3;
    }

    public static Bundle g(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        bundle.putString(str3, str4);
        return bundle;
    }

    public static androidx.compose.ui.q h(float f2, androidx.compose.ui.q qVar, boolean z) {
        return qVar.then(new androidx.compose.foundation.layout.r1(f2, z));
    }

    public static String i(int i2, int i3, String str) {
        StringBuilder sb = new StringBuilder(i2);
        sb.append(str);
        sb.append(i3);
        return sb.toString();
    }

    public static String j(String str, float f2, String str2) {
        return str + f2 + str2;
    }

    public static String k(StringBuilder sb, float f2, char c2) {
        sb.append(f2);
        sb.append(c2);
        return sb.toString();
    }

    public static String l(StringBuilder sb, Integer num, String str) {
        sb.append(num);
        sb.append(str);
        return sb.toString();
    }

    public static String m(StringBuilder sb, List list, String str) {
        sb.append(list);
        sb.append(str);
        return sb.toString();
    }

    public static String n(StringBuilder sb, Map map, String str) {
        sb.append(map);
        sb.append(str);
        return sb.toString();
    }

    public static String o(JSONObject jSONObject, JSONObject jSONObject2, String str, String str2) throws JSONException {
        jSONObject.put(str, str2);
        String string = JSONObjectInstrumentation.toString(jSONObject2);
        string.getClass();
        return string;
    }

    public static StringBuilder p(String str, String str2, double d2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(d2);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder q(String str, String str2, String str3, List list, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(list);
        sb.append(str4);
        return sb;
    }

    public static HashMap r(Map map) {
        HashMap map2 = new HashMap();
        map2.putAll(map);
        return map2;
    }

    public static void s(int i2, int i3, String str, String str2) {
        StringBuilder sb = new StringBuilder(i2);
        sb.append(str);
        sb.append(i3);
        LogInstrumentation.w(str2, sb.toString());
    }

    public static void t(int i2, Integer num, String str, String str2, HashMap map) {
        map.put(str, num);
        map.put(str2, Integer.valueOf(i2));
    }

    public static void u(long j2, String str, StringBuilder sb) {
        sb.append((Object) androidx.compose.ui.graphics.a0.j(j2));
        sb.append(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void v(MediaMetadataRetriever mediaMetadataRetriever) throws Exception {
        boolean zIsTerminated;
        if (mediaMetadataRetriever instanceof AutoCloseable) {
            mediaMetadataRetriever.close();
            return;
        }
        if (!(mediaMetadataRetriever instanceof ExecutorService)) {
            mediaMetadataRetriever.release();
            return;
        }
        ExecutorService executorService = (ExecutorService) mediaMetadataRetriever;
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

    public static void w(SurfaceConfig$ConfigType surfaceConfig$ConfigType, SurfaceConfig$ConfigSize surfaceConfig$ConfigSize, long j2, androidx.camera.core.impl.r1 r1Var) {
        r1Var.a(new androidx.camera.core.impl.h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize, j2));
    }

    public static void x(androidx.compose.runtime.i0 i0Var, boolean z, boolean z2, boolean z3) {
        i0Var.s(z);
        i0Var.s(z2);
        i0Var.s(z3);
    }

    public static void y(Integer num, String str, String str2, String str3, StringBuilder sb) {
        sb.append(num);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void z(StringBuilder sb, Boolean bool, String str, Boolean bool2, String str2) {
        sb.append(bool);
        sb.append(str);
        sb.append(bool2);
        sb.append(str2);
    }
}
