package kotlinx.coroutines.internal;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f88101a = new com.google.android.play.core.appupdate.internal.l("CLOSED", 2);

    public static final Object a(r rVar, long j2, Function2 function2) {
        while (true) {
            if (rVar.f88133c >= j2 && !rVar.d()) {
                return rVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f88102a;
            Object obj = atomicReferenceFieldUpdater.get(rVar);
            com.google.android.play.core.appupdate.internal.l lVar = f88101a;
            if (obj == lVar) {
                return lVar;
            }
            r rVar2 = (r) ((c) obj);
            if (rVar2 == null) {
                rVar2 = (r) function2.invoke(Long.valueOf(rVar.f88133c + 1), rVar);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(rVar, null, rVar2)) {
                        if (rVar.d()) {
                            rVar.e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(rVar) == null);
            }
            rVar = rVar2;
        }
    }

    public static final Object b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final long c(long j2, long j3, long j4, String str) {
        String property;
        int i2 = t.f88135a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j2;
        }
        Long lS0 = StringsKt.s0(10, property);
        if (lS0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lS0.longValue();
        if (j3 <= jLongValue && jLongValue <= j4) {
            return jLongValue;
        }
        StringBuilder sbO = androidx.compose.ui.unit.a.o(j3, "System property '", str, "' should be in range ");
        androidx.camera.camera2.internal.l.C(j4, "..", ", but is '", sbO);
        sbO.append(jLongValue);
        sbO.append('\'');
        throw new IllegalStateException(sbO.toString().toString());
    }

    public static int d(int i2, int i3, String str) {
        return (int) c(i2, 1L, (i3 & 8) != 0 ? Integer.MAX_VALUE : 2097150, str);
    }
}
