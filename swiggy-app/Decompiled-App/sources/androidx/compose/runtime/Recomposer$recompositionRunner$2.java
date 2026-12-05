package androidx.compose.runtime;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", f = "Recomposer.kt", l = {1081}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class Recomposer$recompositionRunner$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.activity.f0 f6229a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f6230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f6231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.c f6232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x0 f6233f;

    /* JADX INFO: renamed from: androidx.compose.runtime.Recomposer$recompositionRunner$2$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$2", f = "Recomposer.kt", l = {1081}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6234a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.functions.c f6235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ x0 f6236d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(kotlin.jvm.functions.c cVar, x0 x0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f6235c = cVar;
            this.f6236d = x0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f6235c, this.f6236d, dVar);
            anonymousClass2.b = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f6234a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
                this.f6234a = 1;
                if (((Recomposer$runRecomposeAndApplyChanges$2) this.f6235c).invoke(d0Var, this.f6236d, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$recompositionRunner$2(d2 d2Var, kotlin.jvm.functions.c cVar, x0 x0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f6231d = d2Var;
        this.f6232e = cVar;
        this.f6233f = x0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        Recomposer$recompositionRunner$2 recomposer$recompositionRunner$2 = new Recomposer$recompositionRunner$2(this.f6231d, this.f6232e, this.f6233f, dVar);
        recomposer$recompositionRunner$2.f6230c = obj;
        return recomposer$recompositionRunner$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Recomposer$recompositionRunner$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0126 A[EDGE_INSN: B:126:0x0126->B:77:0x0126 BREAK  A[LOOP:0: B:73:0x0112->B:128:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0166 A[EDGE_INSN: B:129:0x0166->B:101:0x0166 BREAK  A[LOOP:1: B:96:0x0151->B:131:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fb A[Catch: all -> 0x00fe, TryCatch #6 {all -> 0x00fe, blocks: (B:63:0x00f7, B:65:0x00fb, B:68:0x0100, B:70:0x0106), top: B:124:0x00f7 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0106 A[Catch: all -> 0x00fe, TRY_LEAVE, TryCatch #6 {all -> 0x00fe, blocks: (B:63:0x00f7, B:65:0x00fb, B:68:0x0100, B:70:0x0106), top: B:124:0x00f7 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0120  */
    /* JADX WARN: Code duplicated, block: B:88:0x013a A[Catch: all -> 0x013d, TryCatch #5 {all -> 0x013d, blocks: (B:86:0x0136, B:88:0x013a, B:91:0x013f, B:93:0x0145), top: B:122:0x0136 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0145 A[Catch: all -> 0x013d, TRY_LEAVE, TryCatch #5 {all -> 0x013d, blocks: (B:86:0x0136, B:88:0x013a, B:91:0x013f, B:93:0x0145), top: B:122:0x0136 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x015f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlinx.coroutines.g1 g1VarR;
        kotlinx.coroutines.flow.q0 q0Var;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVarA;
        androidx.activity.f0 f0Var;
        Throwable th;
        List listI;
        z1 z1Var;
        d2 d2Var;
        w0 w0Var;
        kotlinx.coroutines.flow.q0 q0Var2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVarB;
        d2 d2Var2;
        w0 w0Var2;
        kotlinx.coroutines.flow.q0 q0Var3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVarB2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f0Var = this.f6229a;
            g1VarR = (kotlinx.coroutines.g1) this.f6230c;
            try {
                kotlin.l.b(obj);
                f0Var.d();
                d2Var2 = this.f6231d;
                synchronized (d2Var2.f6430c) {
                    try {
                        if (d2Var2.f6431d == g1VarR) {
                            d2Var2.f6431d = null;
                        }
                        if (d2Var2.C() != null) {
                            o.a("called outside of runRecomposeAndApplyChanges");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                kotlinx.coroutines.flow.q0 q0Var4 = d2.z;
                w0Var2 = this.f6231d.y;
                do {
                    q0Var3 = d2.z;
                    bVar3 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b) q0Var3.getValue();
                    bVarB2 = bVar3.b(w0Var2);
                    if (bVar3 != bVarB2) {
                        break;
                    }
                } while (!q0Var3.j(bVar3, bVarB2));
                return Unit.f87273a;
            } catch (Throwable th3) {
                th = th3;
                f0Var.d();
                d2Var = this.f6231d;
                synchronized (d2Var.f6430c) {
                    try {
                        if (d2Var.f6431d == g1VarR) {
                            d2Var.f6431d = null;
                        }
                        if (d2Var.C() != null) {
                            o.a("called outside of runRecomposeAndApplyChanges");
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                kotlinx.coroutines.flow.q0 q0Var5 = d2.z;
                w0Var = this.f6231d.y;
                do {
                    q0Var2 = d2.z;
                    bVar2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b) q0Var2.getValue();
                    bVarB = bVar2.b(w0Var);
                    if (bVar2 != bVarB) {
                        break;
                    }
                } while (!q0Var2.j(bVar2, bVarB));
                throw th;
            }
        }
        kotlin.l.b(obj);
        g1VarR = kotlinx.coroutines.n.r(((kotlinx.coroutines.d0) this.f6230c).getCoroutineContext());
        d2 d2Var3 = this.f6231d;
        synchronized (d2Var3.f6430c) {
            Throwable th5 = d2Var3.f6432e;
            if (th5 != null) {
                throw th5;
            }
            if (((Recomposer$State) d2Var3.u.getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (d2Var3.f6431d != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            d2Var3.f6431d = g1VarR;
            if (d2Var3.C() != null) {
                o.a("called outside of runRecomposeAndApplyChanges");
            }
        }
        androidx.compose.foundation.layout.b3 b3Var = new androidx.compose.foundation.layout.b3(this.f6231d, 4);
        androidx.compose.runtime.snapshots.m.e(androidx.compose.runtime.snapshots.m.f6748a);
        synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
            androidx.compose.runtime.snapshots.m.f6754h = CollectionsKt.k0(b3Var, androidx.compose.runtime.snapshots.m.f6754h);
        }
        androidx.activity.f0 f0Var2 = new androidx.activity.f0(b3Var, i3);
        kotlinx.coroutines.flow.q0 q0Var6 = d2.z;
        w0 w0Var3 = this.f6231d.y;
        do {
            q0Var = d2.z;
            bVar = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b) q0Var.getValue();
            bVarA = bVar.a(w0Var3);
            if (bVar == bVarA) {
                break;
            }
        } while (!q0Var.j(bVar, bVarA));
        try {
            d2 d2Var4 = this.f6231d;
            synchronized (d2Var4.f6430c) {
                listI = d2Var4.I();
            }
            int size = listI.size();
            for (int i4 = 0; i4 < size; i4++) {
                for (Object obj2 : ((s) listI.get(i4)).f6654f.f6398c) {
                    y1 y1Var = obj2 instanceof y1 ? (y1) obj2 : null;
                    if (y1Var != null && (z1Var = y1Var.f6837a) != null) {
                        z1Var.c(y1Var, null);
                    }
                }
            }
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f6232e, this.f6233f, null);
            this.f6230c = g1VarR;
            this.f6229a = f0Var2;
            this.b = 1;
            if (kotlinx.coroutines.n.k(anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            f0Var = f0Var2;
            f0Var.d();
            d2Var2 = this.f6231d;
            synchronized (d2Var2.f6430c) {
                if (d2Var2.f6431d == g1VarR) {
                    d2Var2.f6431d = null;
                }
                if (d2Var2.C() != null) {
                    o.a("called outside of runRecomposeAndApplyChanges");
                }
                kotlinx.coroutines.flow.q0 q0Var7 = d2.z;
                w0Var2 = this.f6231d.y;
                do {
                    q0Var3 = d2.z;
                    bVar3 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b) q0Var3.getValue();
                    bVarB2 = bVar3.b(w0Var2);
                    if (bVar3 != bVarB2) {
                        break;
                        break;
                    }
                } while (!q0Var3.j(bVar3, bVarB2));
                return Unit.f87273a;
            }
        } catch (Throwable th6) {
            f0Var = f0Var2;
            th = th6;
            f0Var.d();
            d2Var = this.f6231d;
            synchronized (d2Var.f6430c) {
                if (d2Var.f6431d == g1VarR) {
                    d2Var.f6431d = null;
                }
                if (d2Var.C() != null) {
                    o.a("called outside of runRecomposeAndApplyChanges");
                }
                kotlinx.coroutines.flow.q0 q0Var8 = d2.z;
                w0Var = this.f6231d.y;
                do {
                    q0Var2 = d2.z;
                    bVar2 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b) q0Var2.getValue();
                    bVarB = bVar2.b(w0Var);
                    if (bVar2 != bVarB) {
                        break;
                        break;
                    }
                } while (!q0Var2.j(bVar2, bVarB));
                throw th;
            }
        }
    }
}
