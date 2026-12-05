package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class z extends a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, z> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected f1 unknownFields;

    public z() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = f1.f10410f;
    }

    public static z d(Class cls) {
        z zVar = defaultInstanceMap.get(cls);
        if (zVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e2) {
                kotlinx.io.a.l("Class initialization cannot fail.", e2);
                return null;
            }
        }
        if (zVar != null) {
            return zVar;
        }
        z zVar2 = (z) m1.d(cls);
        zVar2.getClass();
        z zVar3 = (z) zVar2.c(GeneratedMessageLite$MethodToInvoke.GET_DEFAULT_INSTANCE);
        if (zVar3 != null) {
            defaultInstanceMap.put(cls, zVar3);
            return zVar3;
        }
        kotlinx.io.a.z();
        return null;
    }

    public static Object e(Method method, z zVar, Object... objArr) {
        try {
            return method.invoke(zVar, objArr);
        } catch (IllegalAccessException e2) {
            retrofit2.b.c("Couldn't use Java reflection to implement protocol message reflection.", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            retrofit2.b.c("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(z zVar, boolean z) {
        byte bByteValue = ((Byte) zVar.c(GeneratedMessageLite$MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        v0 v0Var = v0.f10478c;
        v0Var.getClass();
        boolean zD = v0Var.a(zVar.getClass()).d(zVar);
        if (z) {
            zVar.c(GeneratedMessageLite$MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zD;
    }

    public static void j(Class cls, z zVar) {
        zVar.h();
        defaultInstanceMap.put(cls, zVar);
    }

    @Override // androidx.datastore.preferences.protobuf.a
    public final int a(y0 y0Var) {
        int iF;
        int iF2;
        if (g()) {
            if (y0Var == null) {
                v0 v0Var = v0.f10478c;
                v0Var.getClass();
                iF2 = v0Var.a(getClass()).f(this);
            } else {
                iF2 = y0Var.f(this);
            }
            if (iF2 >= 0) {
                return iF2;
            }
            defpackage.e.f(androidx.camera.camera2.internal.l.i(iF2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i2 = this.memoizedSerializedSize;
        if ((i2 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i2 & Integer.MAX_VALUE;
        }
        if (y0Var == null) {
            v0 v0Var2 = v0.f10478c;
            v0Var2.getClass();
            iF = v0Var2.a(getClass()).f(this);
        } else {
            iF = y0Var.f(this);
        }
        k(iF);
        return iF;
    }

    @Override // androidx.datastore.preferences.protobuf.a
    public final void b(m mVar) {
        v0 v0Var = v0.f10478c;
        v0Var.getClass();
        y0 y0VarA = v0Var.a(getClass());
        j0 j0Var = mVar.f10442a;
        if (j0Var == null) {
            j0Var = new j0(mVar);
        }
        y0VarA.b(this, j0Var);
    }

    public abstract Object c(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        v0 v0Var = v0.f10478c;
        v0Var.getClass();
        return v0Var.a(getClass()).h(this, (z) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            v0 v0Var = v0.f10478c;
            v0Var.getClass();
            return v0Var.a(getClass()).g(this);
        }
        if (this.memoizedHashCode == 0) {
            v0 v0Var2 = v0.f10478c;
            v0Var2.getClass();
            this.memoizedHashCode = v0Var2.a(getClass()).g(this);
        }
        return this.memoizedHashCode;
    }

    public final z i() {
        return (z) c(GeneratedMessageLite$MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    public final void k(int i2) {
        if (i2 < 0) {
            defpackage.e.f(androidx.camera.camera2.internal.l.i(i2, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i2 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final String toString() {
        return o0.d(this, super.toString());
    }
}
