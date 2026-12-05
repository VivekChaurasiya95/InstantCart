package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.collection.MutableOrderedSetWrapper$iterator$1$iterator$1", f = "OrderedScatterSet.kt", l = {1489}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlin/sequences/n;", "", "<anonymous>", "(Lkotlin/sequences/n;)V"}, k = 3, mv = {1, 9, 0})
final class MutableOrderedSetWrapper$iterator$1$iterator$1 extends RestrictedSuspendLambda implements Function2<kotlin.sequences.n, kotlin.coroutines.d<? super Unit>, Object> {
    public n0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o0 f2070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f2071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f2074g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o0 f2075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n0 f2076i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableOrderedSetWrapper$iterator$1$iterator$1(o0 o0Var, n0 n0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f2075h = o0Var;
        this.f2076i = n0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MutableOrderedSetWrapper$iterator$1$iterator$1 mutableOrderedSetWrapper$iterator$1$iterator$1 = new MutableOrderedSetWrapper$iterator$1$iterator$1(this.f2075h, this.f2076i, dVar);
        mutableOrderedSetWrapper$iterator$1$iterator$1.f2074g = obj;
        return mutableOrderedSetWrapper$iterator$1$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MutableOrderedSetWrapper$iterator$1$iterator$1) create((kotlin.sequences.n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        o0 o0Var;
        long[] jArr;
        int i2;
        n0 n0Var;
        kotlin.sequences.n nVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f2073f;
        if (i3 == 0) {
            kotlin.l.b(obj);
            kotlin.sequences.n nVar2 = (kotlin.sequences.n) this.f2074g;
            o0Var = this.f2075h;
            m0 m0Var = o0Var.b;
            jArr = m0Var.f2166c;
            i2 = m0Var.f2168e;
            n0Var = this.f2076i;
            nVar = nVar2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = this.f2072e;
            long[] jArr2 = this.f2071d;
            o0 o0Var2 = this.f2070c;
            n0Var = this.b;
            nVar = (kotlin.sequences.n) this.f2074g;
            kotlin.l.b(obj);
            i2 = i4;
            o0Var = o0Var2;
            jArr = jArr2;
        }
        while (i2 != Integer.MAX_VALUE) {
            int i5 = (int) ((jArr[i2] >> 31) & 2147483647L);
            n0Var.b = i2;
            Object obj2 = o0Var.b.b[i2];
            this.f2074g = nVar;
            this.b = n0Var;
            this.f2070c = o0Var;
            this.f2071d = jArr;
            this.f2072e = i5;
            this.f2073f = 1;
            if (nVar.a(obj2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            i2 = i5;
        }
        return Unit.f87273a;
    }
}
