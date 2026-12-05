package androidx.compose.ui.unit;

import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Parcel;
import androidx.compose.runtime.i0;
import androidx.fragment.app.Fragment;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.proto.AtProtobuf;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static void A(StringBuilder sb, String str, String str2, boolean z, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(z);
        sb.append(str3);
    }

    public static void B(StringBuilder sb, boolean z, String str, String str2, String str3) {
        sb.append(z);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static boolean C(String str, String str2) {
        return new Regex(str).f(str2);
    }

    public static void D(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    public static int a(int i2, int i3, int i4, int i5) {
        return (i2 * i3) + i4 + i5;
    }

    public static int b(ByteBuffer byteBuffer, ByteOrder byteOrder) {
        byteBuffer.order(byteOrder);
        return byteBuffer.getInt(byteBuffer.position());
    }

    public static int c(Set set, int i2, int i3) {
        return (set.hashCode() + i2) * i3;
    }

    public static com.google.android.gms.dynamic.a d(Parcel parcel) {
        com.google.android.gms.dynamic.a aVarD = com.google.android.gms.dynamic.b.d(parcel.readStrongBinder());
        parcel.recycle();
        return aVarD;
    }

    public static FieldDescriptor e(int i2, FieldDescriptor.Builder builder) {
        return builder.withProperty(AtProtobuf.builder().tag(i2).build()).build();
    }

    public static Object f(int i2, i0 i0Var, boolean z) {
        i0Var.s(z);
        i0Var.j0(i2);
        return i0Var.U();
    }

    public static String g() {
        String string = UUID.randomUUID().toString();
        string.getClass();
        return string;
    }

    public static String h(int i2, int i3, String str, String str2, StringBuilder sb) {
        sb.append(i2);
        sb.append(str);
        sb.append(i3);
        sb.append(str2);
        return sb.toString();
    }

    public static String i(int i2, String str, String str2) {
        return str + str2 + i2;
    }

    public static String j(int i2, String str, String str2, String str3, String str4) {
        return str + str2 + str3 + i2 + str4;
    }

    public static String k(long j2, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(j2);
        sb.append(str2);
        return sb.toString();
    }

    public static String l(Fragment fragment, String str, String str2) {
        return str + fragment + str2;
    }

    public static String m(Class cls, String str) {
        return str + cls;
    }

    public static StringBuilder n(int i2, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder o(long j2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(j2);
        return sb;
    }

    public static HashMap p(String str, String str2) {
        HashMap map = new HashMap();
        map.put(str, str2);
        return map;
    }

    public static Map q(String str, String str2) {
        return o0.b(new Pair(str, str2));
    }

    public static void r(int i2, int i3, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i3);
    }

    public static void s(SharedPreferences sharedPreferences, String str) {
        sharedPreferences.edit().remove(str).apply();
    }

    public static /* synthetic */ void t(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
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

    public static void u(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    public static void v(String str, String str2, String str3, String str4) {
        LogInstrumentation.w(str4, str + str2 + str3);
    }

    public static void w(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
    }

    public static void x(StringBuilder sb, int i2, String str, String str2, String str3) {
        sb.append(i2);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void y(StringBuilder sb, String str, String str2, int i2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
    }

    public static void z(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }
}
