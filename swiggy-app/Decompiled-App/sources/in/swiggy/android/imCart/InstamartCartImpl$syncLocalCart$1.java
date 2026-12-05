package in.swiggy.android.imCart;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.InstamartCartImpl$syncLocalCart$1", f = "InstamartCartImpl.kt", l = {892, 897}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartImpl$syncLocalCart$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51969a;
    public final /* synthetic */ b0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartImpl$syncLocalCart$1(b0 b0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = b0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartImpl$syncLocalCart$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartImpl$syncLocalCart$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bb, code lost:
    
        if (in.swiggy.android.imCart.b0.M(r1, r5, true, null, r20, 12) == r6) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objB;
        List list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51969a;
        b0 b0Var = this.b;
        ?? arrayList = 0;
        arrayList = 0;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.imCart.data.a aVar = b0Var.f52004a;
            this.f51969a = 1;
            objB = aVar.b(this);
            if (objB != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
            objB = obj;
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        in.swiggy.android.imCart.data.i iVar = (in.swiggy.android.imCart.data.i) objB;
        b0Var.q = iVar != null ? iVar.f52262d : null;
        b0Var.r = iVar != null ? iVar.f52261c : null;
        b0Var.s = iVar != null ? iVar.f52271m : null;
        if (iVar != null && (list = iVar.b) != null) {
            List<in.swiggy.android.imCart.data.l> list2 = list;
            arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
            for (in.swiggy.android.imCart.data.l lVar : list2) {
                lVar.getClass();
                arrayList.add(new in.swiggy.android.imCart.operations.f(lVar.f52273a, in.swiggy.android.imCart.data.l.a(lVar, 0, null, null, null, 0, null, null, null, null, null, 65533), lVar.b, null, false, false, null, false, false, null, 2040));
            }
        }
        if (arrayList == 0) {
            arrayList = EmptyList.f87280a;
        }
        this.f51969a = 2;
    }
}
