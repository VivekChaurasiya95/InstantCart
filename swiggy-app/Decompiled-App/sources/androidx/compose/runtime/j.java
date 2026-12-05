package androidx.compose.runtime;

import com.google.mlkit.common.MlKitException;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f6593a = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.text.h2(1), false, 954879418);
    public static final androidx.compose.runtime.internal.f b = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.text.h2(2), false, 1918065384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f6594c = new d0();

    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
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
    public static final void a(w1 w1Var, Function2 function2, m mVar, int i2) {
        c3 c3Var;
        boolean z;
        y1 y1VarW;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-149765515);
        p0 p0Var = i0Var.x;
        androidx.compose.runtime.internal.k kVarM = i0Var.m();
        i0Var.f0(MlKitException.CODE_SCANNER_CANCELLED, o.b);
        Object objU = i0Var.U();
        if (Intrinsics.e(objU, l.f6605a)) {
            c3Var = null;
        } else {
            objU.getClass();
            c3Var = (c3) objU;
        }
        v1 v1Var = w1Var.f6825a;
        c3 c3VarD = v1Var.d(w1Var, c3Var);
        boolean zEquals = c3VarD.equals(c3Var);
        if (!zEquals) {
            i0Var.t0(c3VarD);
        }
        if (!i0Var.S) {
            androidx.compose.runtime.composer.gapbuffer.g gVar = i0Var.G;
            Object objB = gVar.b(gVar.f6390g, gVar.b);
            objB.getClass();
            androidx.compose.runtime.internal.k kVar = (androidx.compose.runtime.internal.k) objB;
            if (!(i0Var.I() && zEquals) && (w1Var.f6829f || !kVarM.containsKey(v1Var))) {
                kVarM = kVarM.j(v1Var, c3VarD);
            } else if ((zEquals && !i0Var.w) || !i0Var.w) {
                kVarM = kVar;
            }
            if (i0Var.y || kVar != kVarM) {
                z = true;
            }
            if (z && !i0Var.S) {
                i0Var.S(kVarM);
            }
            p0Var.c(i0Var.w ? 1 : 0);
            i0Var.w = z;
            i0Var.K = kVarM;
            i0Var.d0(o.f6621c, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, 0, kVarM);
            function2.invoke(i0Var, Integer.valueOf((i2 >> 3) & 14));
            i0Var.s(false);
            i0Var.s(false);
            i0Var.w = p0Var.b() != 0;
            i0Var.K = null;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new androidx.compose.animation.core.i1(w1Var, function2, i2, 9);
            }
        }
        if (w1Var.f6829f || !kVarM.containsKey(v1Var)) {
            kVarM = kVarM.j(v1Var, c3VarD);
        }
        i0Var.J = true;
        z = false;
        if (z) {
            i0Var.S(kVarM);
        }
        p0Var.c(i0Var.w ? 1 : 0);
        i0Var.w = z;
        i0Var.K = kVarM;
        i0Var.d0(o.f6621c, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, 0, kVarM);
        function2.invoke(i0Var, Integer.valueOf((i2 >> 3) & 14));
        i0Var.s(false);
        i0Var.s(false);
        i0Var.w = p0Var.b() != 0;
        i0Var.K = null;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(w1Var, function2, i2, 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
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
    public static final void b(w1[] w1VarArr, Function2 function2, m mVar, int i2) {
        androidx.compose.runtime.internal.k kVarE;
        boolean z;
        y1 y1VarW;
        i0 i0Var = (i0) mVar;
        i0Var.l0(415205898);
        p0 p0Var = i0Var.x;
        androidx.compose.runtime.internal.k kVarM = i0Var.m();
        i0Var.f0(MlKitException.CODE_SCANNER_CANCELLED, o.b);
        boolean z2 = i0Var.S;
        l1 l1Var = o.f6622d;
        int i3 = 0;
        if (z2) {
            androidx.compose.runtime.internal.k kVarZ = t.z(w1VarArr, kVarM, androidx.compose.runtime.internal.k.f6578g);
            kVarM.getClass();
            androidx.compose.runtime.internal.j jVar = new androidx.compose.runtime.internal.j(kVarM);
            jVar.f6577g = kVarM;
            jVar.putAll(kVarZ);
            kVarE = jVar.e();
            i0Var.f0(MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, l1Var);
            i0Var.M();
            i0Var.u0(kVarE);
            i0Var.M();
            i0Var.u0(kVarZ);
            i0Var.s(false);
            i0Var.J = true;
        } else {
            androidx.compose.runtime.composer.gapbuffer.g gVar = i0Var.G;
            Object objH = gVar.h(gVar.f6390g, 0);
            objH.getClass();
            androidx.compose.runtime.internal.k kVar = (androidx.compose.runtime.internal.k) objH;
            androidx.compose.runtime.composer.gapbuffer.g gVar2 = i0Var.G;
            Object objH2 = gVar2.h(gVar2.f6390g, 1);
            objH2.getClass();
            androidx.compose.runtime.internal.k kVar2 = (androidx.compose.runtime.internal.k) objH2;
            androidx.compose.runtime.internal.k kVarZ2 = t.z(w1VarArr, kVarM, kVar2);
            if (!i0Var.I() || i0Var.y || !kVar2.equals(kVarZ2)) {
                kVarM.getClass();
                androidx.compose.runtime.internal.j jVar2 = new androidx.compose.runtime.internal.j(kVarM);
                jVar2.f6577g = kVarM;
                jVar2.putAll(kVarZ2);
                kVarE = jVar2.e();
                i0Var.f0(MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, l1Var);
                i0Var.M();
                i0Var.u0(kVarE);
                i0Var.M();
                i0Var.u0(kVarZ2);
                i0Var.s(false);
                if (i0Var.y || !Intrinsics.e(kVarE, kVar)) {
                    z = true;
                }
                if (z && !i0Var.S) {
                    i0Var.S(kVarE);
                }
                p0Var.c(i0Var.w ? 1 : 0);
                i0Var.w = z;
                i0Var.K = kVarE;
                i0Var.d0(o.f6621c, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, 0, kVarE);
                function2.invoke(i0Var, Integer.valueOf((i2 >> 3) & 14));
                i0Var.s(false);
                i0Var.s(false);
                i0Var.w = p0Var.b() != 0;
                i0Var.K = null;
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new u(w1VarArr, function2, i2, i3);
                }
            }
            i0Var.f6549l = i0Var.G.s() + i0Var.f6549l;
            kVarE = kVar;
        }
        z = false;
        if (z) {
            i0Var.S(kVarE);
        }
        p0Var.c(i0Var.w ? 1 : 0);
        i0Var.w = z;
        i0Var.K = kVarE;
        i0Var.d0(o.f6621c, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, 0, kVarE);
        function2.invoke(i0Var, Integer.valueOf((i2 >> 3) & 14));
        i0Var.s(false);
        i0Var.s(false);
        i0Var.w = p0Var.b() != 0;
        i0Var.K = null;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u(w1VarArr, function2, i2, i3);
        }
    }

    public static final void c(Object obj, Object obj2, Object obj3, Function1 function1, m mVar) {
        i0 i0Var = (i0) mVar;
        boolean zG = i0Var.g(obj) | i0Var.g(obj2) | i0Var.g(obj3);
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            objU = new b0(function1);
            i0Var.t0(objU);
        }
    }

    public static final void d(Object obj, Object obj2, Function1 function1, m mVar) {
        i0 i0Var = (i0) mVar;
        boolean zG = i0Var.g(obj) | i0Var.g(obj2);
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            objU = new b0(function1);
            i0Var.t0(objU);
        }
    }

    public static final void e(Object obj, Function1 function1, m mVar) {
        i0 i0Var = (i0) mVar;
        boolean zG = i0Var.g(obj);
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            objU = new b0(function1);
            i0Var.t0(objU);
        }
    }

    public static final void f(Object[] objArr, Function1 function1, m mVar) {
        boolean zG = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zG |= ((i0) mVar).g(obj);
        }
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            i0Var.t0(new b0(function1));
        }
    }

    public static final void g(m mVar, Object obj, Function2 function2) {
        CoroutineContext coroutineContext = ((i0) mVar).R;
        i0 i0Var = (i0) mVar;
        boolean zG = i0Var.g(obj);
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            objU = new u0(coroutineContext, function2);
            i0Var.t0(objU);
        }
    }

    public static final void h(Object obj, Object obj2, Object obj3, Function2 function2, m mVar) {
        CoroutineContext coroutineContext = ((i0) mVar).R;
        i0 i0Var = (i0) mVar;
        boolean zG = i0Var.g(obj) | i0Var.g(obj2) | i0Var.g(obj3);
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            objU = new u0(coroutineContext, function2);
            i0Var.t0(objU);
        }
    }

    public static final void i(Object obj, Object obj2, Function2 function2, m mVar) {
        CoroutineContext coroutineContext = ((i0) mVar).R;
        i0 i0Var = (i0) mVar;
        boolean zG = i0Var.g(obj) | i0Var.g(obj2);
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            objU = new u0(coroutineContext, function2);
            i0Var.t0(objU);
        }
    }

    public static final void j(Object[] objArr, Function2 function2, m mVar) {
        CoroutineContext coroutineContext = ((i0) mVar).R;
        boolean zG = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zG |= ((i0) mVar).g(obj);
        }
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            i0Var.t0(new u0(coroutineContext, function2));
        }
    }

    public static final void k(Function0 function0, m mVar) {
        androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var = ((i0) mVar).M.b.b;
        n0Var.T(androidx.compose.runtime.composer.gapbuffer.changelist.c0.f6332c);
        com.facebook.appevents.internal.e.R(n0Var, 0, function0);
    }

    public static final kotlinx.coroutines.d0 l(EmptyCoroutineContext emptyCoroutineContext, m mVar) {
        emptyCoroutineContext.getClass();
        return new h2(((i0) mVar).R, emptyCoroutineContext);
    }

    public static final x0 m(CoroutineContext coroutineContext) {
        x0 x0Var = (x0) coroutineContext.get(w0.b);
        if (x0Var != null) {
            return x0Var;
        }
        defpackage.e.f("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        return null;
    }

    public static final void n(m mVar, Integer num, Function2 function2) {
        if (((i0) mVar).S) {
            ((i0) mVar).b(num, function2);
        }
    }

    public static final q2 o(float f2) {
        return new ParcelableSnapshotMutableFloatState(f2);
    }

    public static final g1 p(int i2) {
        return new ParcelableSnapshotMutableIntState(i2);
    }

    public static final void q(m mVar, Function1 function1) {
        ((i0) mVar).b(Unit.f87273a, new androidx.compose.foundation.layout.b3(function1, 6));
    }

    public static final void r(m mVar, Object obj, Function2 function2) {
        if (((i0) mVar).S || !Intrinsics.e(((i0) mVar).U(), obj)) {
            i0 i0Var = (i0) mVar;
            i0Var.t0(obj);
            i0Var.b(obj, function2);
        }
    }

    public static final void s(m mVar, Object obj, Function2 function2) {
        boolean z = ((i0) mVar).S;
        if (z || !Intrinsics.e(((i0) mVar).U(), obj)) {
            i0 i0Var = (i0) mVar;
            i0Var.t0(obj);
            if (z) {
                return;
            }
            i0Var.b(obj, function2);
        }
    }

    public static final int t(int i2) {
        int i3 = 306783378 & i2;
        int i4 = 613566756 & i2;
        return (i2 & (-920350135)) | (i4 >> 1) | i3 | ((i3 << 1) & i4);
    }

    public static final Object u(Function1 function1, SuspendLambda suspendLambda) {
        return m(suspendLambda.getContext()).v(new y0(0, function1), suspendLambda);
    }
}
