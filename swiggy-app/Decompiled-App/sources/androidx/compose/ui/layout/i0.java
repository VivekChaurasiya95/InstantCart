package androidx.compose.ui.layout;

import androidx.compose.runtime.b3;
import androidx.compose.runtime.l2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i0 {
    public static final void a(final androidx.compose.ui.q qVar, final androidx.compose.runtime.internal.f fVar, final z0 z0Var, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1663319424);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.g(z0Var) ? 256 : 128);
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int iHashCode = Integer.hashCode(androidx.compose.runtime.t.j(i0Var));
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.node.b0 b0Var = androidx.compose.ui.node.f0.S;
            Function0 function0C = androidx.compose.ui.node.c0.c();
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0C);
            } else {
                i0Var.w0();
            }
            androidx.compose.ui.node.g.N0.getClass();
            androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            if (i0Var.S) {
                i0Var.b(Unit.f87273a, new b3(i4, LayoutKt$MultiMeasureLayout$1$1.b));
            }
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            defpackage.w.B(6, fVar, i0Var, true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(fVar, z0Var, i2) { // from class: androidx.compose.ui.layout.LayoutKt$MultiMeasureLayout$2

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f7599c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ z0 f7600d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(49);
                    i0.a(this.b, this.f7599c, this.f7600d, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final androidx.compose.runtime.internal.f b(final List list) {
        return new androidx.compose.runtime.internal.f(new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.layout.LayoutKt$combineAsVirtualLayouts$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Number) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    List list2 = list;
                    int size = list2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Function2 function2 = (Function2) list2.get(i2);
                        int iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.f7793c;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        function2.invoke(i0Var, 0);
                        i0Var.s(true);
                    }
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            }
        }, true, 1271844412);
    }

    public static final androidx.compose.ui.node.o0 c(androidx.compose.ui.node.o0 o0Var) {
        androidx.compose.ui.node.f0 f0VarV = o0Var.p.p;
        while (true) {
            androidx.compose.ui.node.f0 f0VarV2 = f0VarV.v();
            if ((f0VarV2 != null ? f0VarV2.f7809i : null) == null) {
                androidx.compose.ui.node.o0 o0VarF1 = ((androidx.compose.ui.node.g1) f0VarV.G.f7781e).f1();
                o0VarF1.getClass();
                return o0VarF1;
            }
            androidx.compose.ui.node.f0 f0VarV3 = f0VarV.v();
            androidx.compose.ui.node.f0 f0Var = f0VarV3 != null ? f0VarV3.f7809i : null;
            f0Var.getClass();
            if (f0Var.f7808h) {
                f0VarV = f0VarV.v();
                f0VarV.getClass();
            } else {
                androidx.compose.ui.node.f0 f0VarV4 = f0VarV.v();
                f0VarV4.getClass();
                f0VarV = f0VarV4.f7809i;
                f0VarV.getClass();
            }
        }
    }

    public static final androidx.compose.runtime.internal.f d(final androidx.compose.ui.q qVar) {
        return new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.c() { // from class: androidx.compose.ui.layout.LayoutKt$materializerOfWithCompositionLocalInjection$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                androidx.compose.runtime.m mVar = ((l2) obj).f6608a;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                ((Number) obj3).intValue();
                int iHashCode = Integer.hashCode(androidx.compose.runtime.t.j(mVar2));
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarD = qVar;
                if (qVarD != nVar) {
                    qVarD = androidx.compose.ui.j.d(mVar2, new androidx.compose.ui.k(((androidx.compose.runtime.i0) mVar2).m()).then(qVarD));
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                i0Var.k0(509942095);
                androidx.compose.ui.node.g.N0.getClass();
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                i0Var.s(false);
                return Unit.f87273a;
            }
        }, true, -2123382363);
    }

    public static final androidx.compose.runtime.internal.f e(final androidx.compose.ui.q qVar) {
        return new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.c() { // from class: androidx.compose.ui.layout.LayoutKt$materializerOf$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                androidx.compose.runtime.m mVar = ((l2) obj).f6608a;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                ((Number) obj3).intValue();
                int iHashCode = Long.hashCode(((androidx.compose.runtime.i0) mVar2).T);
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(mVar2, qVar);
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                i0Var.k0(509942095);
                androidx.compose.ui.node.g.N0.getClass();
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                i0Var.s(false);
                return Unit.f87273a;
            }
        }, true, -511438721);
    }

    public static androidx.compose.ui.q f(androidx.compose.ui.q qVar, Function0 function0) {
        return qVar.then(new g1(function0));
    }

    public static final androidx.compose.ui.q g(androidx.compose.ui.q qVar, long j2, float f2, a0 a0Var, Function1 function1) {
        return qVar.then(new n1(j2, f2, a0Var, function1));
    }

    public static /* synthetic */ androidx.compose.ui.q h(androidx.compose.ui.q qVar, long j2, float f2, Function1 function1, int i2) {
        if ((i2 & 1) != 0) {
            j2 = 0;
        }
        long j3 = j2;
        if ((i2 & 2) != 0) {
            f2 = 1.0f;
        }
        return g(qVar, j3, f2, null, function1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final androidx.compose.ui.spatial.d i(androidx.compose.ui.p pVar, Function1 function1) {
        androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(pVar);
        int i2 = f0VarJ.b;
        androidx.compose.ui.spatial.b rectManager = androidx.compose.ui.node.i0.a(f0VarJ).getRectManager();
        androidx.compose.ui.spatial.e eVar = rectManager.f8273c;
        eVar.getClass();
        androidx.collection.b0 b0Var = eVar.f8295a;
        androidx.compose.ui.spatial.d dVar = new androidx.compose.ui.spatial.d(eVar, i2, pVar, function1);
        Object objB = b0Var.b(i2);
        if (objB == null) {
            b0Var.i(i2, dVar);
            objB = dVar;
        }
        androidx.compose.ui.spatial.d dVar2 = (androidx.compose.ui.spatial.d) objB;
        if (dVar2 != dVar) {
            while (true) {
                androidx.compose.ui.spatial.d dVar3 = dVar2.f8290d;
                if (dVar3 == null) {
                    break;
                }
                dVar2 = dVar3;
            }
            dVar2.f8290d = dVar;
        }
        if (androidx.compose.ui.node.k.j(pVar.f7911a).f7807g) {
            rectManager.b.i(i2, true);
        }
        rectManager.f8275e = true;
        rectManager.i();
        return dVar;
    }
}
