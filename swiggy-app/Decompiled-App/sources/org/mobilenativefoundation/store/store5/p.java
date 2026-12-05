package org.mobilenativefoundation.store.store5;

import com.google.android.gms.common.api.internal.e0;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.x;
import kotlin.jvm.internal.q;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.r1;

/* JADX INFO: loaded from: classes8.dex */
public abstract class p {
    public static final Class a(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            rawType.getClass();
            return a(rawType);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            upperBounds.getClass();
            Object objX = x.x(upperBounds);
            objX.getClass();
            return a((Type) objX);
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            genericComponentType.getClass();
            return a(genericComponentType);
        }
        StringBuilder sb = new StringBuilder("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument ");
        sb.append(type);
        retrofit2.b.d(sb, " has type ", q.a(type.getClass()));
        return null;
    }

    public static final KSerializer b(e0 e0Var, Class cls, List list) throws IllegalAccessException, InvocationTargetException {
        KSerializer[] kSerializerArr = (KSerializer[]) list.toArray(new KSerializer[0]);
        KSerializer kSerializerB = m1.b(cls, (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length));
        if (kSerializerB != null) {
            return kSerializerB;
        }
        kotlin.jvm.internal.f fVarA = q.a(cls);
        KSerializer kSerializer = (KSerializer) r1.f88569a.get(fVarA);
        if (kSerializer != null) {
            return kSerializer;
        }
        KSerializer kSerializerB2 = e0Var.b(fVarA, list);
        if (kSerializerB2 != null) {
            return kSerializerB2;
        }
        if (cls.isInterface()) {
            return new kotlinx.serialization.d(q.a(cls));
        }
        return null;
    }

    public static final KSerializer c(e0 e0Var, Type type) {
        e0Var.getClass();
        type.getClass();
        KSerializer kSerializerD = d(e0Var, type, true);
        if (kSerializerD != null) {
            return kSerializerD;
        }
        Class clsA = a(type);
        clsA.getClass();
        throw new SerializationException(j1.f(q.a(clsA)));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v22 kotlinx.serialization.KSerializer, still in use, count: 2, list:
          (r7v22 kotlinx.serialization.KSerializer) from 0x002c: IF  (r7v22 kotlinx.serialization.KSerializer) == (null kotlinx.serialization.KSerializer)  -> B:50:0x00e5 A[HIDDEN] (LINE:45)
          (r7v22 kotlinx.serialization.KSerializer) from 0x0030: PHI (r7 I:??) = (r7v22 kotlinx.serialization.KSerializer) binds: [B:11:0x002c] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:133)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public static final kotlinx.serialization.KSerializer d(com.google.android.gms.common.api.internal.e0 r7, java.lang.reflect.Type r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mobilenativefoundation.store.store5.p.d(com.google.android.gms.common.api.internal.e0, java.lang.reflect.Type, boolean):kotlinx.serialization.KSerializer");
    }

    public static final KSerializer e(e0 e0Var, Type type) {
        e0Var.getClass();
        type.getClass();
        return d(e0Var, type, false);
    }
}
