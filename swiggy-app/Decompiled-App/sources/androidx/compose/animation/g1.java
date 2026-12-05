package androidx.compose.animation;

import androidx.compose.runtime.s2;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.w2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 implements androidx.compose.ui.layout.w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.layout.w0 f2713a;
    public final kotlinx.coroutines.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f2714c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.ui.layout.c0 f2717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.compose.ui.layout.c0 f2718g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2715d = androidx.compose.runtime.t.p(Boolean.FALSE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f2716e = new Function0<Unit>() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$observeAnimatingBlock$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Collection collectionValues = this.b.f2720i.d().f6760c.values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (it.hasNext() && !((x0) it.next()).d()) {
                }
            }
            return Unit.f87273a;
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SnapshotStateList f2719h = new SnapshotStateList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.snapshots.s f2720i = new androidx.compose.runtime.snapshots.s();

    public g1(androidx.compose.ui.layout.w0 w0Var, kotlinx.coroutines.d0 d0Var) {
        this.f2713a = w0Var;
        this.b = d0Var;
    }

    public static e1 d(Object obj, androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.j0(800730162);
        i0Var.j0(-148945892);
        boolean zG = i0Var.g(obj);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            objU = new e1(obj);
            i0Var.t0(objU);
        }
        e1 e1Var = (e1) objU;
        ((w2) e1Var.b).setValue(a1.f2374a);
        i0Var.s(false);
        i0Var.s(false);
        return e1Var;
    }

    public static androidx.compose.ui.q e(g1 g1Var) {
        SharedTransitionScope$renderInSharedTransitionScopeOverlay$1 sharedTransitionScope$renderInSharedTransitionScopeOverlay$1 = new SharedTransitionScope$renderInSharedTransitionScopeOverlay$1(g1Var);
        q0 q0Var = new q0();
        q0Var.b = g1Var;
        q0Var.f2824c = sharedTransitionScope$renderInSharedTransitionScopeOverlay$1;
        return q0Var;
    }

    public static androidx.compose.ui.q f(final g1 g1Var, final e1 e1Var, final p pVar, final f0 f0Var, final g0 g0Var, final t0 t0Var, final d1 d1Var) {
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
        androidx.collection.p0 p0Var = i1.b;
        androidx.compose.ui.layout.n nVar = androidx.compose.ui.layout.o.f7681d;
        Object objG = p0Var.g(nVar);
        if (objG == null) {
            objG = new androidx.collection.p0();
            p0Var.m(nVar, objG);
        }
        androidx.collection.p0 p0Var2 = (androidx.collection.p0) objG;
        Object objG2 = p0Var2.g(gVar);
        if (objG2 == null) {
            objG2 = new s0();
            p0Var2.m(gVar, objG2);
        }
        final s0 s0Var = (s0) objG2;
        final h1 h1Var = i1.f2798a;
        g1Var.getClass();
        final androidx.compose.animation.core.q1 q1VarA = pVar.a();
        final SharedTransitionScopeImpl$sharedBounds$1 sharedTransitionScopeImpl$sharedBounds$1 = SharedTransitionScopeImpl$sharedBounds$1.b;
        final boolean z = false;
        return androidx.compose.ui.j.a(androidx.compose.ui.j.a(androidx.compose.ui.n.b, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$sharedBoundsImpl$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX WARN: Failed to calculate best type for var: r7v1 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v1 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v1 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v1 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v2 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v2 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v2 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v2 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v2 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v4 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v4 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v4 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v4 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v4 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v5 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v5 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v5 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v5 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v6 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v6 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Failed to calculate best type for var: r7v6 ??
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v6 ??, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v1 androidx.compose.runtime.i0, new type: androidx.compose.runtime.i0
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
            	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
            	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException
             */
            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                androidx.compose.animation.core.q1 q1VarI;
                androidx.compose.runtime.i0 i0Var;
                androidx.compose.animation.core.k1 k1Var;
                Object obj4;
                x0 x0Var;
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj;
                ((Number) obj3).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var2.j0(-1539505585);
                e1 e1Var2 = e1Var;
                Object obj5 = e1Var2.f2707a;
                i0Var2.g0(-1996110647, obj5);
                Object objU = i0Var2.U();
                g1 g1Var2 = g1Var;
                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    androidx.compose.runtime.snapshots.s sVar = g1Var2.f2720i;
                    x0 x0Var2 = (x0) sVar.get(obj5);
                    if (x0Var2 == null) {
                        x0Var2 = new x0(obj5, g1Var2);
                        sVar.put(obj5, x0Var2);
                    }
                    objU = x0Var2;
                    i0Var2.t0(objU);
                }
                x0 x0Var3 = (x0) objU;
                androidx.compose.animation.core.q1 q1Var = q1VarA;
                i0Var2.g0(-1996106866, q1Var);
                Function1 function1 = sharedTransitionScopeImpl$sharedBounds$1;
                if (q1Var != null) {
                    androidx.compose.animation.core.v1 v1Var = q1Var.f2630a;
                    i0Var2.j0(-1749734647);
                    String string = obj5.toString();
                    boolean zG = i0Var2.g(q1Var);
                    Object objU2 = i0Var2.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = v1Var.h();
                        i0Var2.t0(objU2);
                    }
                    if (q1Var.g()) {
                        objU2 = v1Var.h();
                    }
                    i0Var2.j0(1498260051);
                    Boolean bool = (Boolean) function1.invoke(objU2);
                    bool.getClass();
                    i0Var2.s(false);
                    Object value = ((w2) q1Var.f2632d).getValue();
                    i0Var2.j0(1498260051);
                    Boolean bool2 = (Boolean) function1.invoke(value);
                    bool2.getClass();
                    i0Var2.s(false);
                    q1VarI = androidx.compose.animation.core.u1.e(q1Var, bool, bool2, string, i0Var2, 0);
                    androidx.compose.runtime.i0 i0Var3 = i0Var2;
                    i0Var3.s(false);
                    i0Var = i0Var3;
                } else {
                    i0Var2.j0(-1749482679);
                    boolean z2 = true;
                    kotlin.jvm.internal.u.m(1, function1);
                    Boolean bool3 = (Boolean) function1.invoke(Unit.f87273a);
                    boolean zBooleanValue = bool3.booleanValue();
                    Object objU3 = i0Var2.U();
                    if (objU3 == w0Var) {
                        if (x0Var3.c().isEmpty()) {
                            z2 = zBooleanValue;
                        } else if (zBooleanValue) {
                            z2 = false;
                        }
                        objU3 = new androidx.compose.animation.core.n0(Boolean.valueOf(z2));
                        i0Var2.t0(objU3);
                    }
                    androidx.compose.animation.core.n0 n0Var = (androidx.compose.animation.core.n0) objU3;
                    n0Var.x(bool3);
                    q1VarI = androidx.compose.animation.core.u1.i(n0Var, null, i0Var2, 0, 2);
                    i0Var2.s(false);
                    i0Var = i0Var2;
                }
                androidx.compose.animation.core.q1 q1Var2 = q1VarI;
                i0Var.g0(-1996043323, Boolean.valueOf(g1Var2.c()));
                androidx.compose.animation.core.k1 k1VarF = androidx.compose.animation.core.u1.f(q1Var2, androidx.compose.animation.core.c.q, null, i0Var, 0, 2);
                i0Var.s(false);
                boolean zG2 = i0Var.g(q1Var2);
                Object objU4 = i0Var.U();
                if (zG2 || objU4 == w0Var) {
                    k1Var = k1VarF;
                    obj4 = null;
                    r rVar = new r(g1Var2, q1Var2, k1Var, t0Var, x0Var3.f2861h);
                    i0Var.t0(rVar);
                    objU4 = rVar;
                } else {
                    k1Var = k1VarF;
                    obj4 = null;
                }
                r rVar2 = (r) objU4;
                if (!Intrinsics.e((androidx.compose.animation.core.k1) ((w2) rVar2.f2828d).getValue(), k1Var)) {
                    ((w2) rVar2.f2828d).setValue(k1Var);
                    ((w2) rVar2.f2831g).setValue(obj4);
                    rVar2.f2830f = s.f2834a;
                }
                ((w2) rVar2.f2829e).setValue(t0Var);
                i0Var.s(r12);
                Object objU5 = i0Var.U();
                d1 d1Var2 = d1Var;
                boolean z3 = z;
                h1 h1Var2 = h1Var;
                if (objU5 == w0Var) {
                    x0Var = x0Var3;
                    y0 y0Var = new y0(x0Var, rVar2, d1Var2, z3, h1Var2, e1Var2);
                    i0Var.t0(y0Var);
                    objU5 = y0Var;
                } else {
                    x0Var = x0Var3;
                }
                y0 y0Var2 = (y0) objU5;
                ((w2) e1Var2.f2708c).setValue(y0Var2);
                ((w2) y0Var2.f2875d).setValue(x0Var);
                ((w2) y0Var2.f2878g).setValue(Boolean.valueOf(z3));
                ((w2) y0Var2.f2876e).setValue(rVar2);
                ((w2) y0Var2.f2877f).setValue(d1Var2);
                ((w2) y0Var2.f2879h).setValue(h1Var2);
                y0Var2.b.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ((w2) y0Var2.f2874c).setValue(Boolean.TRUE);
                ((w2) y0Var2.f2880i).setValue(e1Var2);
                i0Var.s(r12);
                androidx.compose.ui.q qVarThen = qVar.then(new v0(y0Var2));
                i0Var.s(false);
                return qVarThen;
            }
        }), androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$sharedBounds$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var.j0(-233734437);
                androidx.compose.animation.core.q1 q1VarA2 = pVar.a();
                final e1 e1Var2 = e1Var;
                boolean zI = i0Var.i(e1Var2);
                Object objU = i0Var.U();
                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (zI || objU == w0Var) {
                    objU = new Function0<Boolean>() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$sharedBounds$2$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            x0 x0VarE;
                            y0 y0Var = (y0) ((w2) e1Var2.f2708c).getValue();
                            return Boolean.valueOf((y0Var == null || (x0VarE = y0Var.e()) == null) ? false : x0VarE.a());
                        }
                    };
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarA = c0.a(q1VarA2, f0Var, g0Var, (Function0) objU, "enter/exit for " + e1Var2.f2707a, i0Var, 0, 4);
                i0Var.j0(-1039792755);
                boolean zI2 = i0Var.i(e1Var2);
                Object objU2 = i0Var.U();
                if (zI2 || objU2 == w0Var) {
                    objU2 = new Function0<Boolean>() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$sharedBounds$2$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            x0 x0VarE;
                            y0 y0Var = (y0) ((w2) e1Var2.f2708c).getValue();
                            return Boolean.valueOf((y0Var == null || (x0VarE = y0Var.e()) == null) ? false : x0VarE.a());
                        }
                    };
                    i0Var.t0(objU2);
                }
                final Function0 function0 = (Function0) objU2;
                androidx.compose.ui.layout.n nVar2 = androidx.compose.ui.layout.o.f7681d;
                androidx.compose.ui.layout.n nVar3 = androidx.compose.ui.layout.o.f7679a;
                androidx.compose.ui.q qVarH = androidx.compose.ui.n.b;
                if (nVar2 == nVar3) {
                    qVarH = androidx.compose.ui.graphics.i0.h(qVarH, new Function1<androidx.compose.ui.graphics.w0, Unit>() { // from class: androidx.compose.animation.SkipToLookaheadSizeNodeKt$createContentScaleModifier$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            ((androidx.compose.ui.graphics.w0) obj4).d(((Boolean) function0.invoke()).booleanValue());
                            return Unit.f87273a;
                        }
                    });
                }
                androidx.compose.ui.q qVarThen = qVarH.then(new t1(s0Var, function0));
                i0Var.s(false);
                androidx.compose.ui.q qVarThen2 = qVarA.then(qVarThen);
                i0Var.s(false);
                return qVarThen2;
            }
        });
    }

    @Override // androidx.compose.ui.layout.w0
    public final long a(androidx.compose.ui.layout.c0 c0Var, androidx.compose.ui.layout.c0 c0Var2) {
        return this.f2713a.a(c0Var, c0Var2);
    }

    @Override // androidx.compose.ui.layout.w0
    public final androidx.compose.ui.layout.c0 b(androidx.compose.ui.layout.c0 c0Var) {
        return this.f2713a.b(c0Var);
    }

    public final boolean c() {
        return ((Boolean) ((w2) this.f2715d).getValue()).booleanValue();
    }

    public final void g() {
        Collection<x0> collectionValues = this.f2720i.d().f6760c.values();
        boolean z = false;
        for (x0 x0Var : collectionValues) {
            z = z || (x0Var.a() && x0Var.d());
            x0Var.e();
        }
        if (z != c()) {
            ((w2) this.f2715d).setValue(Boolean.valueOf(z));
            if (z) {
                return;
            }
            for (x0 x0Var2 : collectionValues) {
                if (x0Var2.c().size() > 1) {
                    List listC = x0Var2.c();
                    int i2 = z0.f2886a;
                    int size = listC.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size) {
                            if (((y0) listC.get(i3)).d().b()) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                n1 n1Var = x0Var2.f2856c;
                n1Var.getClass();
                n1Var.f2819g = StateChangeRequest.NoRequest;
                n1Var.f2814a = ((s2) ((androidx.compose.runtime.g1) n1Var.f2817e)).i();
                ((w2) ((androidx.compose.runtime.h1) n1Var.f2816d)).setValue(n0.f2813a);
            }
        }
    }
}
