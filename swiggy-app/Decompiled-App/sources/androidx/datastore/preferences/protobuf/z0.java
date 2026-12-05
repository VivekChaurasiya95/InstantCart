package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f10487a;
    public static final e1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g1 f10488c;

    static {
        Class<?> cls;
        Class<?> cls2;
        v0 v0Var = v0.f10478c;
        e1 e1Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f10487a = cls;
        try {
            v0 v0Var2 = v0.f10478c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                e1Var = (e1) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = e1Var;
        f10488c = new g1();
    }

    public static void A(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof g0) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                long jLongValue = ((Long) list.get(i3)).longValue();
                mVar.E(i2, (jLongValue >> 63) ^ (jLongValue << 1));
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int iJ = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long jLongValue2 = ((Long) list.get(i4)).longValue();
            iJ += m.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        mVar.D(iJ);
        while (i3 < list.size()) {
            long jLongValue3 = ((Long) list.get(i3)).longValue();
            mVar.F((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i3++;
        }
    }

    public static void B(int i2, List list, j0 j0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        int i3 = 0;
        if (!(list instanceof d0)) {
            while (i3 < list.size()) {
                mVar.z(i2, (String) list.get(i3));
                i3++;
            }
            return;
        }
        d0 d0Var = (d0) list;
        while (i3 < list.size()) {
            Object objL0 = d0Var.l0();
            if (objL0 instanceof String) {
                mVar.z(i2, (String) objL0);
            } else {
                mVar.p(i2, (ByteString) objL0);
            }
            i3++;
        }
    }

    public static void C(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof a0) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                mVar.C(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            i4 += m.i(((Integer) list.get(i5)).intValue());
        }
        mVar.D(i4);
        while (i3 < list.size()) {
            mVar.D(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    public static void D(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof g0) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                mVar.E(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int iJ = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iJ += m.j(((Long) list.get(i4)).longValue());
        }
        mVar.D(iJ);
        while (i3 < list.size()) {
            mVar.F(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof a0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iJ = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iJ += m.j(((Integer) list.get(i2)).intValue());
        }
        return iJ;
    }

    public static int b(int i2, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (m.h(i2) + 4) * size;
    }

    public static int c(int i2, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (m.h(i2) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof a0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iJ = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iJ += m.j(((Integer) list.get(i2)).intValue());
        }
        return iJ;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof g0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iJ = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iJ += m.j(((Long) list.get(i2)).longValue());
        }
        return iJ;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof a0)) {
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    int iIntValue = ((Integer) list.get(i3)).intValue();
                    i2 += m.i((iIntValue >> 31) ^ (iIntValue << 1));
                }
                return i2;
            }
            androidx.activity.a.z(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof g0)) {
                int iJ = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    iJ += m.j((jLongValue >> 63) ^ (jLongValue << 1));
                }
                return iJ;
            }
            androidx.activity.a.z(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof a0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += m.i(((Integer) list.get(i3)).intValue());
        }
        return i2;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof g0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iJ = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iJ += m.j(((Long) list.get(i2)).longValue());
        }
        return iJ;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void k(e1 e1Var, Object obj, Object obj2) {
        ((g1) e1Var).getClass();
        z zVar = (z) obj;
        f1 f1Var = zVar.unknownFields;
        f1 f1Var2 = ((z) obj2).unknownFields;
        f1 f1Var3 = f1.f10410f;
        if (!f1Var3.equals(f1Var2)) {
            if (f1Var3.equals(f1Var)) {
                int i2 = f1Var.f10411a + f1Var2.f10411a;
                int[] iArrCopyOf = Arrays.copyOf(f1Var.b, i2);
                System.arraycopy(f1Var2.b, 0, iArrCopyOf, f1Var.f10411a, f1Var2.f10411a);
                Object[] objArrCopyOf = Arrays.copyOf(f1Var.f10412c, i2);
                System.arraycopy(f1Var2.f10412c, 0, objArrCopyOf, f1Var.f10411a, f1Var2.f10411a);
                f1Var = new f1(i2, iArrCopyOf, objArrCopyOf, true);
            } else {
                f1Var.getClass();
                if (!f1Var2.equals(f1Var3)) {
                    if (!f1Var.f10414e) {
                        androidx.work.impl.model.p.k();
                        return;
                    }
                    int i3 = f1Var.f10411a + f1Var2.f10411a;
                    f1Var.a(i3);
                    System.arraycopy(f1Var2.b, 0, f1Var.b, f1Var.f10411a, f1Var2.f10411a);
                    System.arraycopy(f1Var2.f10412c, 0, f1Var.f10412c, f1Var.f10411a, f1Var2.f10411a);
                    f1Var.f10411a = i3;
                }
            }
        }
        zVar.unknownFields = f1Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof d) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                mVar.o(i2, ((Boolean) list.get(i3)).booleanValue());
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Boolean) list.get(i5)).getClass();
            Logger logger = m.f10440f;
            i4++;
        }
        mVar.D(i4);
        while (i3 < list.size()) {
            mVar.m(((Boolean) list.get(i3)).booleanValue() ? (byte) 1 : (byte) 0);
            i3++;
        }
    }

    public static void n(int i2, List list, j0 j0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j0Var.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((m) j0Var.f10433a).p(i2, (ByteString) list.get(i3));
        }
    }

    public static void o(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof n) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                double dDoubleValue = ((Double) list.get(i3)).doubleValue();
                mVar.getClass();
                mVar.t(i2, Double.doubleToRawLongBits(dDoubleValue));
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Double) list.get(i5)).getClass();
            Logger logger = m.f10440f;
            i4 += 8;
        }
        mVar.D(i4);
        while (i3 < list.size()) {
            mVar.u(Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
            i3++;
        }
    }

    public static void p(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof a0) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                mVar.v(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int iJ = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iJ += m.j(((Integer) list.get(i4)).intValue());
        }
        mVar.D(iJ);
        while (i3 < list.size()) {
            mVar.w(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    public static void q(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof a0) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                mVar.r(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Integer) list.get(i5)).getClass();
            Logger logger = m.f10440f;
            i4 += 4;
        }
        mVar.D(i4);
        while (i3 < list.size()) {
            mVar.s(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    public static void r(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof g0) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                mVar.t(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Long) list.get(i5)).getClass();
            Logger logger = m.f10440f;
            i4 += 8;
        }
        mVar.D(i4);
        while (i3 < list.size()) {
            mVar.u(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    public static void s(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof v) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                float fFloatValue = ((Float) list.get(i3)).floatValue();
                mVar.getClass();
                mVar.r(i2, Float.floatToRawIntBits(fFloatValue));
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Float) list.get(i5)).getClass();
            Logger logger = m.f10440f;
            i4 += 4;
        }
        mVar.D(i4);
        while (i3 < list.size()) {
            mVar.s(Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
            i3++;
        }
    }

    public static void t(int i2, List list, j0 j0Var, y0 y0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j0Var.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            j0Var.b(i2, list.get(i3), y0Var);
        }
    }

    public static void u(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof a0) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                mVar.v(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int iJ = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iJ += m.j(((Integer) list.get(i4)).intValue());
        }
        mVar.D(iJ);
        while (i3 < list.size()) {
            mVar.w(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    public static void v(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof g0) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                mVar.E(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int iJ = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iJ += m.j(((Long) list.get(i4)).longValue());
        }
        mVar.D(iJ);
        while (i3 < list.size()) {
            mVar.F(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    public static void w(int i2, List list, j0 j0Var, y0 y0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        j0Var.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((m) j0Var.f10433a).y(i2, (a) list.get(i3), y0Var);
        }
    }

    public static void x(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof a0) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                mVar.r(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Integer) list.get(i5)).getClass();
            Logger logger = m.f10440f;
            i4 += 4;
        }
        mVar.D(i4);
        while (i3 < list.size()) {
            mVar.s(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    public static void y(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof g0) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                mVar.t(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Long) list.get(i5)).getClass();
            Logger logger = m.f10440f;
            i4 += 8;
        }
        mVar.D(i4);
        while (i3 < list.size()) {
            mVar.u(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    public static void z(int i2, List list, j0 j0Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m mVar = (m) j0Var.f10433a;
        if (list instanceof a0) {
            androidx.activity.a.C(list);
            if (!z) {
                throw null;
            }
            mVar.B(i2, 2);
            throw null;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                int iIntValue = ((Integer) list.get(i3)).intValue();
                mVar.C(i2, (iIntValue >> 31) ^ (iIntValue << 1));
                i3++;
            }
            return;
        }
        mVar.B(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            int iIntValue2 = ((Integer) list.get(i5)).intValue();
            i4 += m.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        mVar.D(i4);
        while (i3 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i3)).intValue();
            mVar.D((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i3++;
        }
    }

    public static Object j(Object obj, int i2, b bVar, Object obj2, e1 e1Var) {
        return obj2;
    }
}
