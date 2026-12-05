package androidx.compose.animation;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public static final void a(final androidx.compose.animation.core.q1 q1Var, final androidx.compose.ui.q qVar, final Function1 function1, final androidx.compose.ui.c cVar, final Function1 function2, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        Function1 function3;
        SnapshotStateList snapshotStateList;
        l lVar;
        SnapshotStateList snapshotStateList2;
        l lVar2;
        androidx.compose.animation.core.k1 k1VarF;
        androidx.compose.runtime.i0 i0Var2;
        boolean z;
        final androidx.compose.animation.core.q1 q1Var2 = q1Var;
        final Function1 function4 = function1;
        androidx.compose.animation.core.v1 v1Var = q1Var2.f2630a;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(511725103);
        if ((i2 & 6) == 0) {
            i3 = (i0Var3.g(q1Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var3.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var3.i(function4) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var3.g(cVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var3.i(function2) ? 16384 : 8192;
        }
        final androidx.compose.runtime.internal.f fVar2 = fVar;
        if ((196608 & i2) == 0) {
            i3 |= i0Var3.i(fVar2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var3.Z(i3 & 1, (74899 & i3) != 74898)) {
            LayoutDirection layoutDirection = (LayoutDirection) i0Var3.k(androidx.compose.ui.platform.i1.n);
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object objU = i0Var3.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new l(q1Var2, cVar, layoutDirection);
                i0Var3.t0(objU);
            }
            l lVar3 = (l) objU;
            boolean z3 = i4 == 4;
            Object objU2 = i0Var3.U();
            Object obj = objU2;
            if (z3 || objU2 == w0Var) {
                Object[] objArr = {v1Var.h()};
                SnapshotStateList snapshotStateList3 = new SnapshotStateList();
                snapshotStateList3.addAll(kotlin.collections.x.S(objArr));
                i0Var3.t0(snapshotStateList3);
                obj = snapshotStateList3;
            }
            SnapshotStateList snapshotStateList4 = (SnapshotStateList) obj;
            boolean z4 = i4 == 4;
            Object objU3 = i0Var3.U();
            if (z4 || objU3 == w0Var) {
                long[] jArr = androidx.collection.w0.f2204a;
                objU3 = new androidx.collection.p0();
                i0Var3.t0(objU3);
            }
            androidx.collection.p0 p0Var = (androidx.collection.p0) objU3;
            androidx.compose.runtime.h1 h1Var = q1Var2.f2632d;
            if (!snapshotStateList4.contains(v1Var.h())) {
                snapshotStateList4.clear();
                snapshotStateList4.add(v1Var.h());
            }
            w2 w2Var = (w2) h1Var;
            if (Intrinsics.e(v1Var.h(), w2Var.getValue())) {
                if (snapshotStateList4.size() != 1 || !Intrinsics.e(snapshotStateList4.get(0), v1Var.h())) {
                    snapshotStateList4.clear();
                    snapshotStateList4.add(v1Var.h());
                }
                if (p0Var.f2185e != 1 || p0Var.c(v1Var.h())) {
                    p0Var.a();
                }
                lVar3.b = cVar;
                lVar3.f2804c = layoutDirection;
            }
            if (!Intrinsics.e(v1Var.h(), w2Var.getValue()) && !snapshotStateList4.contains(w2Var.getValue())) {
                ListIterator listIterator = snapshotStateList4.listIterator();
                int i5 = 0;
                while (true) {
                    androidx.compose.runtime.snapshots.y yVar = (androidx.compose.runtime.snapshots.y) listIterator;
                    ListIterator listIterator2 = listIterator;
                    if (!yVar.hasNext()) {
                        i5 = -1;
                        break;
                    } else {
                        if (Intrinsics.e(function2.invoke(yVar.next()), function2.invoke(w2Var.getValue()))) {
                            break;
                        }
                        i5++;
                        listIterator = listIterator2;
                    }
                }
                if (i5 == -1) {
                    snapshotStateList4.add(w2Var.getValue());
                } else {
                    snapshotStateList4.set(i5, w2Var.getValue());
                }
            }
            if (p0Var.c(w2Var.getValue()) && p0Var.c(v1Var.h())) {
                i0Var3.j0(1968995539);
                i0Var3.s(false);
                function3 = function4;
                snapshotStateList = snapshotStateList4;
                lVar = lVar3;
            } else {
                i0Var3.j0(1966410449);
                p0Var.a();
                int size = snapshotStateList4.size();
                int i6 = 0;
                while (i6 < size) {
                    int i7 = i6;
                    final Object obj2 = snapshotStateList4.get(i7);
                    int i8 = size;
                    final l lVar4 = lVar3;
                    final SnapshotStateList snapshotStateList5 = snapshotStateList4;
                    p0Var.m(obj2, androidx.compose.runtime.internal.g.d(-23915175, new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                            int iIntValue = ((Number) obj4).intValue();
                            androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var4.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                Object objU4 = i0Var4.U();
                                Function1 function5 = function4;
                                final l lVar5 = lVar4;
                                androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                                if (objU4 == w0Var2) {
                                    objU4 = (v) function5.invoke(lVar5);
                                    i0Var4.t0(objU4);
                                }
                                final v vVar = (v) objU4;
                                androidx.compose.animation.core.q1 q1Var3 = q1Var2;
                                androidx.compose.animation.core.l1 l1VarF = q1Var3.f();
                                androidx.compose.runtime.h1 h1Var2 = q1Var3.f2632d;
                                Object objA = l1VarF.a();
                                final Object obj5 = obj2;
                                boolean zH = i0Var4.h(Intrinsics.e(objA, obj5));
                                Object objU5 = i0Var4.U();
                                if (zH || objU5 == w0Var2) {
                                    objU5 = Intrinsics.e(q1Var3.f().a(), obj5) ? g0.b : ((v) function5.invoke(lVar5)).b;
                                    i0Var4.t0(objU5);
                                }
                                final g0 g0Var = (g0) objU5;
                                Object objU6 = i0Var4.U();
                                if (objU6 == w0Var2) {
                                    objU6 = new i(Intrinsics.e(obj5, ((w2) h1Var2).getValue()));
                                    i0Var4.t0(objU6);
                                }
                                i iVar = (i) objU6;
                                f0 f0Var = vVar.f2841a;
                                boolean zI = i0Var4.i(vVar);
                                Object objU7 = i0Var4.U();
                                if (zI || objU7 == w0Var2) {
                                    objU7 = new kotlin.jvm.functions.c() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1$1$1
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.c
                                        public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                            final androidx.compose.ui.layout.t1 t1VarR = ((androidx.compose.ui.layout.y0) obj7).R(((androidx.compose.ui.unit.b) obj8).f8722a);
                                            int i9 = t1VarR.f7711a;
                                            int i10 = t1VarR.b;
                                            final v vVar2 = vVar;
                                            return ((androidx.compose.ui.layout.b1) obj6).c0(i9, i10, kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1$1$1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj9) {
                                                    ((androidx.compose.ui.layout.s1) obj9).f(t1VarR, 0, 0, vVar2.f2842c.i());
                                                    return Unit.f87273a;
                                                }
                                            });
                                        }
                                    };
                                    i0Var4.t0(objU7);
                                }
                                androidx.compose.ui.q qVarF = androidx.compose.ui.layout.f0.f(androidx.compose.ui.n.b, (kotlin.jvm.functions.c) objU7);
                                ((w2) iVar.b).setValue(Boolean.valueOf(Intrinsics.e(obj5, ((w2) h1Var2).getValue())));
                                androidx.compose.ui.q qVarThen = qVarF.then(iVar);
                                boolean zI2 = i0Var4.i(obj5);
                                Object objU8 = i0Var4.U();
                                if (zI2 || objU8 == w0Var2) {
                                    objU8 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1$3$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj6) {
                                            return Boolean.valueOf(Intrinsics.e(obj6, obj5));
                                        }
                                    };
                                    i0Var4.t0(objU8);
                                }
                                Function1 function6 = (Function1) objU8;
                                boolean zG = i0Var4.g(g0Var);
                                Object objU9 = i0Var4.U();
                                if (zG || objU9 == w0Var2) {
                                    objU9 = new Function2<EnterExitState, EnterExitState, Boolean>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1$4$1
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj6, Object obj7) {
                                            EnterExitState enterExitState = (EnterExitState) obj6;
                                            EnterExitState enterExitState2 = (EnterExitState) obj7;
                                            EnterExitState enterExitState3 = EnterExitState.PostExit;
                                            return Boolean.valueOf(enterExitState == enterExitState3 && enterExitState2 == enterExitState3 && !g0Var.f2712a.f2866e);
                                        }
                                    };
                                    i0Var4.t0(objU9);
                                }
                                final SnapshotStateList snapshotStateList6 = snapshotStateList5;
                                final androidx.compose.runtime.internal.f fVar3 = fVar2;
                                o.a(q1Var3, function6, qVarThen, f0Var, g0Var, (Function2) objU9, androidx.compose.runtime.internal.g.d(-143346359, new kotlin.jvm.functions.c() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1.5
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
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
                                    @Override // kotlin.jvm.functions.c
                                    public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                        p pVar = (p) obj6;
                                        androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj7;
                                        int iIntValue2 = ((Number) obj8).intValue();
                                        if ((iIntValue2 & 6) == 0) {
                                            iIntValue2 |= (iIntValue2 & 8) == 0 ? ((androidx.compose.runtime.i0) mVar3).g(pVar) : ((androidx.compose.runtime.i0) mVar3).i(pVar) ? 4 : 2;
                                        }
                                        androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar3;
                                        if (i0Var5.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                            final SnapshotStateList snapshotStateList7 = snapshotStateList6;
                                            boolean zG2 = i0Var5.g(snapshotStateList7);
                                            final Object obj9 = obj5;
                                            boolean zI3 = zG2 | i0Var5.i(obj9);
                                            final l lVar6 = lVar5;
                                            boolean zI4 = zI3 | i0Var5.i(lVar6);
                                            Object objU10 = i0Var5.U();
                                            androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                            if (zI4 || objU10 == w0Var3) {
                                                objU10 = new Function1<androidx.compose.runtime.d0, androidx.compose.runtime.c0>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1$5$1$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj10) {
                                                        return new e(0, snapshotStateList7, obj9, lVar6);
                                                    }
                                                };
                                                i0Var5.t0(objU10);
                                            }
                                            androidx.compose.runtime.j.e(pVar, (Function1) objU10, i0Var5);
                                            androidx.collection.p0 p0Var2 = lVar6.f2806e;
                                            pVar.getClass();
                                            p0Var2.m(obj9, ((q) pVar).b);
                                            Object objU11 = i0Var5.U();
                                            if (objU11 == w0Var3) {
                                                objU11 = new h(pVar);
                                                i0Var5.t0(objU11);
                                            }
                                            fVar3.invoke((h) objU11, obj9, i0Var5, 0);
                                        } else {
                                            i0Var5.c0();
                                        }
                                        return Unit.f87273a;
                                    }
                                }, i0Var4), i0Var4, 12582912);
                            } else {
                                i0Var4.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var3));
                    i6 = i7 + 1;
                    fVar2 = fVar;
                    function4 = function4;
                    lVar3 = lVar4;
                    size = i8;
                    q1Var2 = q1Var;
                    snapshotStateList4 = snapshotStateList5;
                }
                function3 = function4;
                snapshotStateList = snapshotStateList4;
                lVar = lVar3;
                i0Var3.s(false);
            }
            boolean zG = i0Var3.g(q1Var.f()) | i0Var3.g(lVar);
            Object objU4 = i0Var3.U();
            if (zG || objU4 == w0Var) {
                objU4 = (v) function3.invoke(lVar);
                i0Var3.t0(objU4);
            }
            v vVar = (v) objU4;
            androidx.compose.animation.core.q1 q1Var3 = lVar.f2803a;
            boolean zG2 = i0Var3.g(lVar);
            Object objU5 = i0Var3.U();
            if (zG2 || objU5 == w0Var) {
                objU5 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var3.t0(objU5);
            }
            androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU5;
            androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(vVar.f2843d, i0Var3);
            if (Intrinsics.e(q1Var3.f2630a.h(), ((w2) q1Var3.f2632d).getValue())) {
                h1Var2.setValue(Boolean.FALSE);
            } else if (h1VarW.getValue() != null) {
                h1Var2.setValue(Boolean.TRUE);
            }
            boolean zBooleanValue = ((Boolean) h1Var2.getValue()).booleanValue();
            androidx.compose.ui.q qVarB = androidx.compose.ui.n.b;
            if (zBooleanValue) {
                i0Var3.j0(1353077497);
                l lVar5 = lVar;
                snapshotStateList2 = snapshotStateList;
                lVar2 = lVar5;
                androidx.compose.runtime.i0 i0Var4 = i0Var3;
                k1VarF = androidx.compose.animation.core.u1.f(lVar5.f2803a, androidx.compose.animation.core.c.p, null, i0Var4, 0, 2);
                boolean zG3 = i0Var4.g(k1VarF);
                Object objU6 = i0Var4.U();
                if (zG3 || objU6 == w0Var) {
                    s1 s1Var = (s1) h1VarW.getValue();
                    if (s1Var == null || s1Var.f2835a) {
                        qVarB = androidx.compose.ui.draw.n.b(qVarB);
                    }
                    i0Var4.t0(qVarB);
                    objU6 = qVarB;
                }
                qVarB = (androidx.compose.ui.q) objU6;
                i0Var4.s(false);
                i0Var2 = i0Var4;
            } else {
                snapshotStateList2 = snapshotStateList;
                androidx.compose.runtime.i0 i0Var5 = i0Var3;
                lVar2 = lVar;
                i0Var5.j0(1353343539);
                i0Var5.s(false);
                k1VarF = null;
                lVar2.f2807f = null;
                i0Var2 = i0Var5;
            }
            androidx.compose.ui.q qVarThen = qVar.then(qVarB.then(new j(k1VarF, h1VarW, lVar2)));
            Object objU7 = i0Var2.U();
            if (objU7 == w0Var) {
                objU7 = new g(lVar2);
                i0Var2.t0(objU7);
            }
            g gVar = (g) objU7;
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, gVar, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.n(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var2.j0(-860173498);
            int size2 = snapshotStateList2.size();
            int i9 = 0;
            while (i9 < size2) {
                SnapshotStateList snapshotStateList6 = snapshotStateList2;
                Object obj3 = snapshotStateList6.get(i9);
                i0Var2.g0(-2026002954, function2.invoke(obj3));
                Function2 function5 = (Function2) p0Var.g(obj3);
                if (function5 == null) {
                    i0Var2.j0(1618454323);
                    z = false;
                } else {
                    z = false;
                    i0Var2.j0(-2026001778);
                    function5.invoke(i0Var2, 0);
                }
                i0Var2.s(z);
                i0Var2.s(z);
                i9++;
                snapshotStateList2 = snapshotStateList6;
            }
            i0Var2.s(false);
            i0Var2.s(true);
            i0Var = i0Var2;
        } else {
            androidx.compose.runtime.i0 i0Var6 = i0Var3;
            i0Var6.c0();
            i0Var = i0Var6;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Number) obj5).intValue();
                    f.a(q1Var, qVar, function1, cVar, function2, fVar, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00df  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:90:0x0118  */
    /* JADX WARN: Code duplicated, block: B:93:0x0128  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public static final void b(final Object obj, androidx.compose.ui.q qVar, Function1 function1, androidx.compose.ui.c cVar, String str, Function1 function2, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.q qVar2;
        int i5;
        Function1 function3;
        int i6;
        int i7;
        androidx.compose.ui.c cVar2;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z;
        final Function1 function4;
        final androidx.compose.ui.q qVar3;
        final Function1 function5;
        final androidx.compose.ui.c cVar3;
        final String str2;
        y1 y1VarW;
        androidx.compose.ui.q qVar4;
        androidx.compose.runtime.w0 w0Var;
        Function1 function6;
        androidx.compose.ui.c cVar4;
        String str3;
        Object objU;
        Object objU2;
        int i12;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1501828832);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? i0Var.g(obj) : i0Var.i(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i13 = i3 & 2;
        if (i13 == 0) {
            if ((i2 & 48) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    function3 = function1;
                    if (i0Var.i(function3)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & 3072) == 0) {
                        cVar2 = cVar;
                        if (i0Var.g(cVar2)) {
                            i8 = Barcode.FORMAT_PDF417;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        if ((i2 & 24576) == 0) {
                            if (i0Var.g(str)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i4 |= i10;
                        }
                        i11 = i4 | 196608;
                        if ((1572864 & i2) == 0) {
                            if (i0Var.i(fVar)) {
                                i12 = 1048576;
                            } else {
                                i12 = 524288;
                            }
                            i11 |= i12;
                        }
                        if ((599187 & i11) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i0Var.Z(i11 & 1, z)) {
                            if (i13 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            w0Var = androidx.compose.runtime.l.f6605a;
                            if (i5 != 0) {
                                objU2 = i0Var.U();
                                if (objU2 == w0Var) {
                                    objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                                    i0Var.t0(objU2);
                                }
                                function6 = (Function1) objU2;
                            } else {
                                function6 = function3;
                            }
                            if (i7 != 0) {
                                cVar4 = androidx.compose.ui.b.f6879a;
                            } else {
                                cVar4 = cVar2;
                            }
                            if (i9 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            objU = i0Var.U();
                            if (objU == w0Var) {
                                objU = AnimatedContentKt$AnimatedContent$2$1.b;
                                i0Var.t0(objU);
                            }
                            Function1 function7 = (Function1) objU;
                            androidx.compose.animation.core.q1 q1VarJ = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                            int i14 = i11 & 8176;
                            int i15 = i11 >> 3;
                            a(q1VarJ, qVar4, function6, cVar4, function7, fVar, i0Var, i14 | (57344 & i15) | (i15 & 458752));
                            str2 = str3;
                            qVar3 = qVar4;
                            function5 = function6;
                            cVar3 = cVar4;
                            function4 = function7;
                        } else {
                            i0Var.c0();
                            function4 = function2;
                            qVar3 = qVar2;
                            function5 = function3;
                            cVar3 = cVar2;
                            str2 = str;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    ((Number) obj3).intValue();
                                    f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i4 |= 24576;
                    i11 = i4 | 196608;
                    if ((1572864 & i2) == 0) {
                        if (i0Var.i(fVar)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i11 |= i12;
                    }
                    if ((599187 & i11) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i11 & 1, z)) {
                        if (i13 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (i5 != 0) {
                            objU2 = i0Var.U();
                            if (objU2 == w0Var) {
                                objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                                i0Var.t0(objU2);
                            }
                            function6 = (Function1) objU2;
                        } else {
                            function6 = function3;
                        }
                        if (i7 != 0) {
                            cVar4 = androidx.compose.ui.b.f6879a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = AnimatedContentKt$AnimatedContent$2$1.b;
                            i0Var.t0(objU);
                        }
                        Function1 function8 = (Function1) objU;
                        androidx.compose.animation.core.q1 q1VarJ2 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                        int i16 = i11 & 8176;
                        int i17 = i11 >> 3;
                        a(q1VarJ2, qVar4, function6, cVar4, function8, fVar, i0Var, i16 | (57344 & i17) | (i17 & 458752));
                        str2 = str3;
                        qVar3 = qVar4;
                        function5 = function6;
                        cVar3 = cVar4;
                        function4 = function8;
                    } else {
                        i0Var.c0();
                        function4 = function2;
                        qVar3 = qVar2;
                        function5 = function3;
                        cVar3 = cVar2;
                        str2 = str;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                ((Number) obj3).intValue();
                                f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 3072;
                cVar2 = cVar;
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & 24576) == 0) {
                        if (i0Var.g(str)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i4 | 196608;
                    if ((1572864 & i2) == 0) {
                        if (i0Var.i(fVar)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i11 |= i12;
                    }
                    if ((599187 & i11) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i11 & 1, z)) {
                        if (i13 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (i5 != 0) {
                            objU2 = i0Var.U();
                            if (objU2 == w0Var) {
                                objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                                i0Var.t0(objU2);
                            }
                            function6 = (Function1) objU2;
                        } else {
                            function6 = function3;
                        }
                        if (i7 != 0) {
                            cVar4 = androidx.compose.ui.b.f6879a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = AnimatedContentKt$AnimatedContent$2$1.b;
                            i0Var.t0(objU);
                        }
                        Function1 function9 = (Function1) objU;
                        androidx.compose.animation.core.q1 q1VarJ3 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                        int i18 = i11 & 8176;
                        int i19 = i11 >> 3;
                        a(q1VarJ3, qVar4, function6, cVar4, function9, fVar, i0Var, i18 | (57344 & i19) | (i19 & 458752));
                        str2 = str3;
                        qVar3 = qVar4;
                        function5 = function6;
                        cVar3 = cVar4;
                        function4 = function9;
                    } else {
                        i0Var.c0();
                        function4 = function2;
                        qVar3 = qVar2;
                        function5 = function3;
                        cVar3 = cVar2;
                        str2 = str;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                ((Number) obj3).intValue();
                                f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 24576;
                i11 = i4 | 196608;
                if ((1572864 & i2) == 0) {
                    if (i0Var.i(fVar)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i11 |= i12;
                }
                if ((599187 & i11) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i11 & 1, z)) {
                    if (i13 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i5 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                            i0Var.t0(objU2);
                        }
                        function6 = (Function1) objU2;
                    } else {
                        function6 = function3;
                    }
                    if (i7 != 0) {
                        cVar4 = androidx.compose.ui.b.f6879a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = AnimatedContentKt$AnimatedContent$2$1.b;
                        i0Var.t0(objU);
                    }
                    Function1 function10 = (Function1) objU;
                    androidx.compose.animation.core.q1 q1VarJ4 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                    int i110 = i11 & 8176;
                    int i111 = i11 >> 3;
                    a(q1VarJ4, qVar4, function6, cVar4, function10, fVar, i0Var, i110 | (57344 & i111) | (i111 & 458752));
                    str2 = str3;
                    qVar3 = qVar4;
                    function5 = function6;
                    cVar3 = cVar4;
                    function4 = function10;
                } else {
                    i0Var.c0();
                    function4 = function2;
                    qVar3 = qVar2;
                    function5 = function3;
                    cVar3 = cVar2;
                    str2 = str;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Number) obj3).intValue();
                            f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 384;
            function3 = function1;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    cVar2 = cVar;
                    if (i0Var.g(cVar2)) {
                        i8 = Barcode.FORMAT_PDF417;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & 24576) == 0) {
                        if (i0Var.g(str)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i4 | 196608;
                    if ((1572864 & i2) == 0) {
                        if (i0Var.i(fVar)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i11 |= i12;
                    }
                    if ((599187 & i11) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i11 & 1, z)) {
                        if (i13 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (i5 != 0) {
                            objU2 = i0Var.U();
                            if (objU2 == w0Var) {
                                objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                                i0Var.t0(objU2);
                            }
                            function6 = (Function1) objU2;
                        } else {
                            function6 = function3;
                        }
                        if (i7 != 0) {
                            cVar4 = androidx.compose.ui.b.f6879a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = AnimatedContentKt$AnimatedContent$2$1.b;
                            i0Var.t0(objU);
                        }
                        Function1 function11 = (Function1) objU;
                        androidx.compose.animation.core.q1 q1VarJ5 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                        int i112 = i11 & 8176;
                        int i113 = i11 >> 3;
                        a(q1VarJ5, qVar4, function6, cVar4, function11, fVar, i0Var, i112 | (57344 & i113) | (i113 & 458752));
                        str2 = str3;
                        qVar3 = qVar4;
                        function5 = function6;
                        cVar3 = cVar4;
                        function4 = function11;
                    } else {
                        i0Var.c0();
                        function4 = function2;
                        qVar3 = qVar2;
                        function5 = function3;
                        cVar3 = cVar2;
                        str2 = str;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                ((Number) obj3).intValue();
                                f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 24576;
                i11 = i4 | 196608;
                if ((1572864 & i2) == 0) {
                    if (i0Var.i(fVar)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i11 |= i12;
                }
                if ((599187 & i11) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i11 & 1, z)) {
                    if (i13 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i5 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                            i0Var.t0(objU2);
                        }
                        function6 = (Function1) objU2;
                    } else {
                        function6 = function3;
                    }
                    if (i7 != 0) {
                        cVar4 = androidx.compose.ui.b.f6879a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = AnimatedContentKt$AnimatedContent$2$1.b;
                        i0Var.t0(objU);
                    }
                    Function1 function12 = (Function1) objU;
                    androidx.compose.animation.core.q1 q1VarJ6 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                    int i114 = i11 & 8176;
                    int i115 = i11 >> 3;
                    a(q1VarJ6, qVar4, function6, cVar4, function12, fVar, i0Var, i114 | (57344 & i115) | (i115 & 458752));
                    str2 = str3;
                    qVar3 = qVar4;
                    function5 = function6;
                    cVar3 = cVar4;
                    function4 = function12;
                } else {
                    i0Var.c0();
                    function4 = function2;
                    qVar3 = qVar2;
                    function5 = function3;
                    cVar3 = cVar2;
                    str2 = str;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Number) obj3).intValue();
                            f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 3072;
            cVar2 = cVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & 24576) == 0) {
                    if (i0Var.g(str)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i4 | 196608;
                if ((1572864 & i2) == 0) {
                    if (i0Var.i(fVar)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i11 |= i12;
                }
                if ((599187 & i11) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i11 & 1, z)) {
                    if (i13 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i5 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                            i0Var.t0(objU2);
                        }
                        function6 = (Function1) objU2;
                    } else {
                        function6 = function3;
                    }
                    if (i7 != 0) {
                        cVar4 = androidx.compose.ui.b.f6879a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = AnimatedContentKt$AnimatedContent$2$1.b;
                        i0Var.t0(objU);
                    }
                    Function1 function13 = (Function1) objU;
                    androidx.compose.animation.core.q1 q1VarJ7 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                    int i116 = i11 & 8176;
                    int i117 = i11 >> 3;
                    a(q1VarJ7, qVar4, function6, cVar4, function13, fVar, i0Var, i116 | (57344 & i117) | (i117 & 458752));
                    str2 = str3;
                    qVar3 = qVar4;
                    function5 = function6;
                    cVar3 = cVar4;
                    function4 = function13;
                } else {
                    i0Var.c0();
                    function4 = function2;
                    qVar3 = qVar2;
                    function5 = function3;
                    cVar3 = cVar2;
                    str2 = str;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Number) obj3).intValue();
                            f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 24576;
            i11 = i4 | 196608;
            if ((1572864 & i2) == 0) {
                if (i0Var.i(fVar)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i11 |= i12;
            }
            if ((599187 & i11) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i11 & 1, z)) {
                if (i13 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i5 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                        i0Var.t0(objU2);
                    }
                    function6 = (Function1) objU2;
                } else {
                    function6 = function3;
                }
                if (i7 != 0) {
                    cVar4 = androidx.compose.ui.b.f6879a;
                } else {
                    cVar4 = cVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = AnimatedContentKt$AnimatedContent$2$1.b;
                    i0Var.t0(objU);
                }
                Function1 function14 = (Function1) objU;
                androidx.compose.animation.core.q1 q1VarJ8 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                int i118 = i11 & 8176;
                int i119 = i11 >> 3;
                a(q1VarJ8, qVar4, function6, cVar4, function14, fVar, i0Var, i118 | (57344 & i119) | (i119 & 458752));
                str2 = str3;
                qVar3 = qVar4;
                function5 = function6;
                cVar3 = cVar4;
                function4 = function14;
            } else {
                i0Var.c0();
                function4 = function2;
                qVar3 = qVar2;
                function5 = function3;
                cVar3 = cVar2;
                str2 = str;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Number) obj3).intValue();
                        f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 48;
        qVar2 = qVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                function3 = function1;
                if (i0Var.i(function3)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    cVar2 = cVar;
                    if (i0Var.g(cVar2)) {
                        i8 = Barcode.FORMAT_PDF417;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & 24576) == 0) {
                        if (i0Var.g(str)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i4 | 196608;
                    if ((1572864 & i2) == 0) {
                        if (i0Var.i(fVar)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i11 |= i12;
                    }
                    if ((599187 & i11) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i11 & 1, z)) {
                        if (i13 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (i5 != 0) {
                            objU2 = i0Var.U();
                            if (objU2 == w0Var) {
                                objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                                i0Var.t0(objU2);
                            }
                            function6 = (Function1) objU2;
                        } else {
                            function6 = function3;
                        }
                        if (i7 != 0) {
                            cVar4 = androidx.compose.ui.b.f6879a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i9 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = AnimatedContentKt$AnimatedContent$2$1.b;
                            i0Var.t0(objU);
                        }
                        Function1 function15 = (Function1) objU;
                        androidx.compose.animation.core.q1 q1VarJ9 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                        int i1110 = i11 & 8176;
                        int i1111 = i11 >> 3;
                        a(q1VarJ9, qVar4, function6, cVar4, function15, fVar, i0Var, i1110 | (57344 & i1111) | (i1111 & 458752));
                        str2 = str3;
                        qVar3 = qVar4;
                        function5 = function6;
                        cVar3 = cVar4;
                        function4 = function15;
                    } else {
                        i0Var.c0();
                        function4 = function2;
                        qVar3 = qVar2;
                        function5 = function3;
                        cVar3 = cVar2;
                        str2 = str;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                ((Number) obj3).intValue();
                                f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 24576;
                i11 = i4 | 196608;
                if ((1572864 & i2) == 0) {
                    if (i0Var.i(fVar)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i11 |= i12;
                }
                if ((599187 & i11) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i11 & 1, z)) {
                    if (i13 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i5 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                            i0Var.t0(objU2);
                        }
                        function6 = (Function1) objU2;
                    } else {
                        function6 = function3;
                    }
                    if (i7 != 0) {
                        cVar4 = androidx.compose.ui.b.f6879a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = AnimatedContentKt$AnimatedContent$2$1.b;
                        i0Var.t0(objU);
                    }
                    Function1 function16 = (Function1) objU;
                    androidx.compose.animation.core.q1 q1VarJ10 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                    int i1112 = i11 & 8176;
                    int i1113 = i11 >> 3;
                    a(q1VarJ10, qVar4, function6, cVar4, function16, fVar, i0Var, i1112 | (57344 & i1113) | (i1113 & 458752));
                    str2 = str3;
                    qVar3 = qVar4;
                    function5 = function6;
                    cVar3 = cVar4;
                    function4 = function16;
                } else {
                    i0Var.c0();
                    function4 = function2;
                    qVar3 = qVar2;
                    function5 = function3;
                    cVar3 = cVar2;
                    str2 = str;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Number) obj3).intValue();
                            f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 3072;
            cVar2 = cVar;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & 24576) == 0) {
                    if (i0Var.g(str)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i4 | 196608;
                if ((1572864 & i2) == 0) {
                    if (i0Var.i(fVar)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i11 |= i12;
                }
                if ((599187 & i11) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i11 & 1, z)) {
                    if (i13 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i5 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                            i0Var.t0(objU2);
                        }
                        function6 = (Function1) objU2;
                    } else {
                        function6 = function3;
                    }
                    if (i7 != 0) {
                        cVar4 = androidx.compose.ui.b.f6879a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = AnimatedContentKt$AnimatedContent$2$1.b;
                        i0Var.t0(objU);
                    }
                    Function1 function17 = (Function1) objU;
                    androidx.compose.animation.core.q1 q1VarJ11 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                    int i1114 = i11 & 8176;
                    int i1115 = i11 >> 3;
                    a(q1VarJ11, qVar4, function6, cVar4, function17, fVar, i0Var, i1114 | (57344 & i1115) | (i1115 & 458752));
                    str2 = str3;
                    qVar3 = qVar4;
                    function5 = function6;
                    cVar3 = cVar4;
                    function4 = function17;
                } else {
                    i0Var.c0();
                    function4 = function2;
                    qVar3 = qVar2;
                    function5 = function3;
                    cVar3 = cVar2;
                    str2 = str;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Number) obj3).intValue();
                            f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 24576;
            i11 = i4 | 196608;
            if ((1572864 & i2) == 0) {
                if (i0Var.i(fVar)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i11 |= i12;
            }
            if ((599187 & i11) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i11 & 1, z)) {
                if (i13 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i5 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                        i0Var.t0(objU2);
                    }
                    function6 = (Function1) objU2;
                } else {
                    function6 = function3;
                }
                if (i7 != 0) {
                    cVar4 = androidx.compose.ui.b.f6879a;
                } else {
                    cVar4 = cVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = AnimatedContentKt$AnimatedContent$2$1.b;
                    i0Var.t0(objU);
                }
                Function1 function18 = (Function1) objU;
                androidx.compose.animation.core.q1 q1VarJ12 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                int i1116 = i11 & 8176;
                int i1117 = i11 >> 3;
                a(q1VarJ12, qVar4, function6, cVar4, function18, fVar, i0Var, i1116 | (57344 & i1117) | (i1117 & 458752));
                str2 = str3;
                qVar3 = qVar4;
                function5 = function6;
                cVar3 = cVar4;
                function4 = function18;
            } else {
                i0Var.c0();
                function4 = function2;
                qVar3 = qVar2;
                function5 = function3;
                cVar3 = cVar2;
                str2 = str;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Number) obj3).intValue();
                        f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 384;
        function3 = function1;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & 3072) == 0) {
                cVar2 = cVar;
                if (i0Var.g(cVar2)) {
                    i8 = Barcode.FORMAT_PDF417;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & 24576) == 0) {
                    if (i0Var.g(str)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i4 | 196608;
                if ((1572864 & i2) == 0) {
                    if (i0Var.i(fVar)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i11 |= i12;
                }
                if ((599187 & i11) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i11 & 1, z)) {
                    if (i13 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i5 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                            i0Var.t0(objU2);
                        }
                        function6 = (Function1) objU2;
                    } else {
                        function6 = function3;
                    }
                    if (i7 != 0) {
                        cVar4 = androidx.compose.ui.b.f6879a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i9 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = AnimatedContentKt$AnimatedContent$2$1.b;
                        i0Var.t0(objU);
                    }
                    Function1 function19 = (Function1) objU;
                    androidx.compose.animation.core.q1 q1VarJ13 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                    int i1118 = i11 & 8176;
                    int i1119 = i11 >> 3;
                    a(q1VarJ13, qVar4, function6, cVar4, function19, fVar, i0Var, i1118 | (57344 & i1119) | (i1119 & 458752));
                    str2 = str3;
                    qVar3 = qVar4;
                    function5 = function6;
                    cVar3 = cVar4;
                    function4 = function19;
                } else {
                    i0Var.c0();
                    function4 = function2;
                    qVar3 = qVar2;
                    function5 = function3;
                    cVar3 = cVar2;
                    str2 = str;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Number) obj3).intValue();
                            f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 24576;
            i11 = i4 | 196608;
            if ((1572864 & i2) == 0) {
                if (i0Var.i(fVar)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i11 |= i12;
            }
            if ((599187 & i11) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i11 & 1, z)) {
                if (i13 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i5 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                        i0Var.t0(objU2);
                    }
                    function6 = (Function1) objU2;
                } else {
                    function6 = function3;
                }
                if (i7 != 0) {
                    cVar4 = androidx.compose.ui.b.f6879a;
                } else {
                    cVar4 = cVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = AnimatedContentKt$AnimatedContent$2$1.b;
                    i0Var.t0(objU);
                }
                Function1 function110 = (Function1) objU;
                androidx.compose.animation.core.q1 q1VarJ14 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                int i11110 = i11 & 8176;
                int i11111 = i11 >> 3;
                a(q1VarJ14, qVar4, function6, cVar4, function110, fVar, i0Var, i11110 | (57344 & i11111) | (i11111 & 458752));
                str2 = str3;
                qVar3 = qVar4;
                function5 = function6;
                cVar3 = cVar4;
                function4 = function110;
            } else {
                i0Var.c0();
                function4 = function2;
                qVar3 = qVar2;
                function5 = function3;
                cVar3 = cVar2;
                str2 = str;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Number) obj3).intValue();
                        f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 3072;
        cVar2 = cVar;
        i9 = i3 & 16;
        if (i9 != 0) {
            if ((i2 & 24576) == 0) {
                if (i0Var.g(str)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
            i11 = i4 | 196608;
            if ((1572864 & i2) == 0) {
                if (i0Var.i(fVar)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i11 |= i12;
            }
            if ((599187 & i11) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i11 & 1, z)) {
                if (i13 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i5 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                        i0Var.t0(objU2);
                    }
                    function6 = (Function1) objU2;
                } else {
                    function6 = function3;
                }
                if (i7 != 0) {
                    cVar4 = androidx.compose.ui.b.f6879a;
                } else {
                    cVar4 = cVar2;
                }
                if (i9 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = AnimatedContentKt$AnimatedContent$2$1.b;
                    i0Var.t0(objU);
                }
                Function1 function111 = (Function1) objU;
                androidx.compose.animation.core.q1 q1VarJ15 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
                int i11112 = i11 & 8176;
                int i11113 = i11 >> 3;
                a(q1VarJ15, qVar4, function6, cVar4, function111, fVar, i0Var, i11112 | (57344 & i11113) | (i11113 & 458752));
                str2 = str3;
                qVar3 = qVar4;
                function5 = function6;
                cVar3 = cVar4;
                function4 = function111;
            } else {
                i0Var.c0();
                function4 = function2;
                qVar3 = qVar2;
                function5 = function3;
                cVar3 = cVar2;
                str2 = str;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Number) obj3).intValue();
                        f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 24576;
        i11 = i4 | 196608;
        if ((1572864 & i2) == 0) {
            if (i0Var.i(fVar)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i11 |= i12;
        }
        if ((599187 & i11) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i11 & 1, z)) {
            if (i13 != 0) {
                qVar4 = androidx.compose.ui.n.b;
            } else {
                qVar4 = qVar2;
            }
            w0Var = androidx.compose.runtime.l.f6605a;
            if (i5 != 0) {
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = AnimatedContentKt$AnimatedContent$1$1.b;
                    i0Var.t0(objU2);
                }
                function6 = (Function1) objU2;
            } else {
                function6 = function3;
            }
            if (i7 != 0) {
                cVar4 = androidx.compose.ui.b.f6879a;
            } else {
                cVar4 = cVar2;
            }
            if (i9 != 0) {
                str3 = "AnimatedContent";
            } else {
                str3 = str;
            }
            objU = i0Var.U();
            if (objU == w0Var) {
                objU = AnimatedContentKt$AnimatedContent$2$1.b;
                i0Var.t0(objU);
            }
            Function1 function112 = (Function1) objU;
            androidx.compose.animation.core.q1 q1VarJ16 = androidx.compose.animation.core.u1.j(obj, str3, i0Var, (i11 & 14) | ((i11 >> 9) & 112), 0);
            int i11114 = i11 & 8176;
            int i11115 = i11 >> 3;
            a(q1VarJ16, qVar4, function6, cVar4, function112, fVar, i0Var, i11114 | (57344 & i11115) | (i11115 & 458752));
            str2 = str3;
            qVar3 = qVar4;
            function5 = function6;
            cVar3 = cVar4;
            function4 = function112;
        } else {
            i0Var.c0();
            function4 = function2;
            qVar3 = qVar2;
            function5 = function3;
            cVar3 = cVar2;
            str2 = str;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    f.b(obj, qVar3, function5, cVar3, str2, function4, fVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static s1 c(int i2, boolean z) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        return new s1(z);
    }

    public static final androidx.compose.ui.geometry.c d(x0 x0Var, u0 u0Var) {
        if (u0Var != null) {
            List listB = x0Var.b();
            int size = listB.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (Intrinsics.e(((y0) listB.get(i2)).f2883l, u0Var)) {
                    if (!u0Var.n) {
                        break;
                    }
                    if (!u0Var.p) {
                        return u0Var.o;
                    }
                    androidx.compose.ui.layout.c0 c0Var = u0Var.q.e().b.f2717f;
                    if (c0Var != null) {
                        return kotlin.jvm.internal.u.a(c0Var.c(androidx.compose.ui.node.k.i(u0Var), 0L, (6 & 4) != 0), com.facebook.appevents.cloudbridge.c.g0(androidx.compose.ui.node.k.i(u0Var).f7712c));
                    }
                    com.google.gson.internal.c.t("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
                    return null;
                }
            }
        }
        return null;
    }

    public static final void e(androidx.appcompat.view.f fVar, long j2, long j3, long j4, boolean z) {
        androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) fVar.f369c;
        androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) fVar.f371e;
        androidx.compose.runtime.h1 h1Var3 = (androidx.compose.runtime.h1) fVar.b;
        androidx.compose.runtime.h1 h1Var4 = (androidx.compose.runtime.h1) fVar.f370d;
        if (!androidx.compose.ui.geometry.b.b(((androidx.compose.ui.geometry.b) ((w2) h1Var4).getValue()).f6991a, j4) || !androidx.compose.ui.geometry.e.a(((androidx.compose.ui.geometry.e) ((w2) h1Var3).getValue()).f7003a, j2) || z) {
            ((w2) h1Var3).setValue(new androidx.compose.ui.geometry.e(j2));
            ((w2) h1Var4).setValue(new androidx.compose.ui.geometry.b(j4));
            if (z) {
                ((w2) h1Var).setValue(new androidx.compose.ui.geometry.b(androidx.compose.ui.geometry.b.f(androidx.compose.ui.geometry.b.f(j3, j4), androidx.compose.ui.geometry.b.f(((androidx.compose.ui.geometry.b) ((w2) h1Var2).getValue()).f6991a, ((androidx.compose.ui.geometry.b) ((w2) h1Var).getValue()).f6991a))));
            }
        }
        ((w2) h1Var2).setValue(new androidx.compose.ui.geometry.b(androidx.compose.ui.geometry.b.f(j3, j4)));
    }

    public static final androidx.compose.animation.core.h0 f(androidx.compose.animation.core.i0 i0Var, long j2, long j3, androidx.compose.animation.core.f0 f0Var, androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var2.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            int i2 = androidx.compose.ui.graphics.a0.f7016l;
            Function1 function1 = u.f2840a;
            objU = (androidx.compose.animation.core.x1) ColorVectorConverterKt$ColorToVector$1.b.invoke(androidx.compose.ui.graphics.a0.g(j3));
            i0Var2.t0(objU);
        }
        return androidx.compose.animation.core.u1.c(i0Var, new androidx.compose.ui.graphics.a0(j2), new androidx.compose.ui.graphics.a0(j3), (androidx.compose.animation.core.x1) objU, f0Var, "ColorAnimation", i0Var2, 32776, 0);
    }

    public static final androidx.compose.ui.geometry.c g(androidx.appcompat.view.f fVar) {
        return kotlin.jvm.internal.u.a(androidx.compose.ui.geometry.b.g(((androidx.compose.ui.geometry.b) ((w2) ((androidx.compose.runtime.h1) fVar.f369c)).getValue()).f6991a, ((androidx.compose.ui.geometry.b) ((w2) ((androidx.compose.runtime.h1) fVar.f370d)).getValue()).f6991a), ((androidx.compose.ui.geometry.e) ((w2) ((androidx.compose.runtime.h1) fVar.b)).getValue()).f7003a);
    }
}
