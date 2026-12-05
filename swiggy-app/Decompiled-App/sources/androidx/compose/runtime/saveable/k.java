package androidx.compose.runtime.saveable;

import androidx.compose.foundation.text.h2;
import androidx.compose.foundation.text.v0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.work.impl.model.e f6685a = new androidx.work.impl.model.e(1, new h2(3), new v0(11));

    public static final String a(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final Object b(Object[] objArr, j jVar, Function0 function0, m mVar, int i2) {
        return c(Arrays.copyOf(objArr, objArr.length), jVar, function0, mVar, 384 | ((i2 << 3) & 7168), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.Serializable] */
    public static final Object c(Object[] objArr, j jVar, Function0 function0, m mVar, int i2, int i3) {
        Object[] objArr2;
        j jVar2;
        Object obj;
        Object objD;
        i0 i0Var = (i0) mVar;
        String string = Long.toString(i0Var.T, CharsKt.checkRadix(36));
        string.getClass();
        jVar.getClass();
        f fVar = (f) i0Var.k(h.f6682a);
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            Object objB = (fVar == null || (objD = fVar.d(string)) == null) ? null : jVar.b(objD);
            if (objB == null) {
                objB = function0.invoke();
            }
            objArr2 = objArr;
            jVar2 = jVar;
            b bVar = new b(jVar2, fVar, string, objB, objArr2);
            i0Var.t0(bVar);
            objU = bVar;
        } else {
            objArr2 = objArr;
            jVar2 = jVar;
        }
        b bVar2 = (b) objU;
        Object objInvoke = Arrays.equals(objArr2, bVar2.f6673e) ? bVar2.f6672d : null;
        if (objInvoke == null) {
            objInvoke = function0.invoke();
        }
        boolean zI = i0Var.i(bVar2) | ((((i2 & 112) ^ 48) > 32 && i0Var.i(jVar2)) || (i2 & 48) == 32) | i0Var.i(fVar) | i0Var.g(string) | i0Var.i(objInvoke) | i0Var.i(objArr2);
        Object objU2 = i0Var.U();
        if (zI || objU2 == w0Var) {
            ?? r8 = objArr2;
            obj = objInvoke;
            a aVar = new a(bVar2, jVar2, fVar, string, obj, r8, 0);
            i0Var.t0(aVar);
            objU2 = aVar;
        } else {
            obj = objInvoke;
        }
        androidx.compose.runtime.j.k((Function0) objU2, i0Var);
        return obj;
    }

    public static final Object d(Object[] objArr, Function0 function0, m mVar, int i2) {
        return c(Arrays.copyOf(objArr, objArr.length), f6685a, function0, mVar, ((i2 << 6) & 7168) | 384, 0);
    }
}
