package androidx.activity;

import android.content.res.TypedArray;
import android.view.View;
import androidx.camera.core.impl.r1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {
    public static void A(StringBuilder sb, String str, String str2, List list, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(list);
        sb.append(str3);
    }

    public static void B(StringBuilder sb, List list, String str, String str2, String str3) {
        sb.append(list);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static /* synthetic */ void C(List list) {
        if (list == null) {
            return;
        }
        defpackage.e.c();
    }

    public static /* synthetic */ boolean D(AtomicReference atomicReference, Object obj) {
        while (!atomicReference.compareAndSet(obj, null)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }

    public static int a(int i2, int i3, int i4, int i5) {
        return i2 + i3 + i4 + i5;
    }

    public static int b(int i2, int i3, Function1 function1) {
        return (function1.hashCode() + i2) * i3;
    }

    public static int c(ArrayList arrayList, int i2, int i3) {
        return (arrayList.hashCode() + i2) * i3;
    }

    public static int d(Map map, int i2, int i3) {
        return (map.hashCode() + i2) * i3;
    }

    public static int e(Function0 function0, int i2, int i3) {
        return (function0.hashCode() + i2) * i3;
    }

    public static r1 f(ArrayList arrayList, r1 r1Var) {
        arrayList.add(r1Var);
        return new r1();
    }

    public static /* synthetic */ androidx.navigation.o0 g(String str, String str2) {
        if (!str.startsWith("java")) {
            return com.moengage.core.internal.utils.a.r(str, str2);
        }
        try {
            return com.moengage.core.internal.utils.a.r("j$".concat(str.substring(4)), str2);
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof ClassNotFoundException) {
                return com.moengage.core.internal.utils.a.r(str, str2);
            }
            throw e2;
        }
    }

    public static String h(float f2, String str, StringBuilder sb) {
        sb.append(f2);
        sb.append(str);
        return sb.toString();
    }

    public static String i(int i2, String str, String str2, String str3) {
        return str + i2 + str2 + str3;
    }

    public static String j(String str, String str2, String str3, List list, String str4) {
        return str + str2 + str3 + list + str4;
    }

    public static String k(String str, String str2, List list) {
        return str + list + str2;
    }

    public static String l(String str, StringBuilder sb, ArrayList arrayList) {
        sb.append(arrayList);
        sb.append(str);
        return sb.toString();
    }

    public static String m(StringBuilder sb, float f2, String str, float f3, String str2) {
        sb.append(f2);
        sb.append(str);
        sb.append(f3);
        sb.append(str2);
        return sb.toString();
    }

    public static String n(StringBuilder sb, long j2, char c2) {
        sb.append(j2);
        sb.append(c2);
        return sb.toString();
    }

    public static String o(StringBuilder sb, Object obj, String str) {
        sb.append(obj);
        sb.append(str);
        return sb.toString();
    }

    public static String p(StringBuilder sb, List list, char c2) {
        sb.append(list);
        sb.append(c2);
        return sb.toString();
    }

    public static String q(StringBuilder sb, Function1 function1, String str) {
        sb.append(function1);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder r(int i2, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i2);
        sb.append(str4);
        return sb;
    }

    public static ArrayList s(List list) {
        list.getClass();
        return new ArrayList();
    }

    public static void t(int i2, int i3, int i4, int i5, int i6) {
        in.swiggy.android.feature.home.bookinghud.f.b(i2);
        in.swiggy.android.feature.home.bookinghud.f.b(i3);
        in.swiggy.android.feature.home.bookinghud.f.b(i4);
        in.swiggy.android.feature.home.bookinghud.f.b(i5);
        in.swiggy.android.feature.home.bookinghud.f.b(i6);
    }

    public static void u(int i2, androidx.compose.runtime.i0 i0Var, Function2 function2, androidx.compose.runtime.i0 i0Var2, Function1 function1) {
        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(i2), function2);
        androidx.compose.runtime.j.q(i0Var2, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void v(TypedArray typedArray) throws Exception {
        boolean zIsTerminated;
        if (typedArray instanceof AutoCloseable) {
            typedArray.close();
            return;
        }
        if (!(typedArray instanceof ExecutorService)) {
            typedArray.recycle();
            return;
        }
        ExecutorService executorService = (ExecutorService) typedArray;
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

    public static /* synthetic */ void w(View view) {
        if (view == null) {
            return;
        }
        defpackage.e.c();
    }

    public static /* synthetic */ void x(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        defpackage.e.c();
    }

    public static void y(Integer num, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(num);
        sb.append(str3);
    }

    public static /* synthetic */ void z(Object obj) {
        if (obj == null) {
            return;
        }
        defpackage.e.c();
    }
}
