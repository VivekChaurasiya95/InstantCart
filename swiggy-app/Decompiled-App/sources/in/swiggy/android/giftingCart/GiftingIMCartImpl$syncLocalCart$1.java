package in.swiggy.android.giftingCart;

import in.swiggy.android.imCart.data.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.giftingCart.GiftingIMCartImpl$syncLocalCart$1", f = "GiftingIMCartImpl.kt", l = {371, 374}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftingIMCartImpl$syncLocalCart$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51625a;
    public final /* synthetic */ g b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingIMCartImpl$syncLocalCart$1(g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftingIMCartImpl$syncLocalCart$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftingIMCartImpl$syncLocalCart$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a9, code lost:
    
        if (in.swiggy.android.giftingCart.g.g(r4, r6, true, r21) == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objB;
        List list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51625a;
        g gVar = this.b;
        ?? arrayList = 0;
        arrayList = 0;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.imCart.data.persistance.a aVar = gVar.f51659a;
            this.f51625a = 1;
            objB = aVar.f52324a.b();
            if (objB != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
            objB = obj;
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        i iVar = (i) objB;
        gVar.D = iVar != null ? iVar.f52261c : null;
        if (iVar != null && (list = iVar.b) != null) {
            List<in.swiggy.android.imCart.data.l> list2 = list;
            arrayList = new ArrayList(b0.q(list2, 10));
            for (in.swiggy.android.imCart.data.l lVar : list2) {
                lVar.getClass();
                arrayList.add(new in.swiggy.android.imCart.operations.f(lVar.f52273a, in.swiggy.android.imCart.data.l.a(lVar, 0, null, null, null, 0, null, null, null, null, null, 65533), lVar.b, null, false, false, null, false, false, null, 2040));
            }
        }
        if (arrayList == 0) {
            arrayList = EmptyList.f87280a;
        }
        this.f51625a = 2;
    }
}
