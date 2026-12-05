package in.swiggy.android.imCart;

import in.swiggy.android.imCart.models.discount.BxGyOfferStatus;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.DefaultBxGyStateHandler$processPendingNavigation$2", f = "BxGyStateHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DefaultBxGyStateHandler$processPendingNavigation$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f51937a;
    public final /* synthetic */ Map b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultBxGyStateHandler$processPendingNavigation$2(u uVar, Map map, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f51937a = uVar;
        this.b = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DefaultBxGyStateHandler$processPendingNavigation$2(this.f51937a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultBxGyStateHandler$processPendingNavigation$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        in.swiggy.android.imCart.models.a aVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        u uVar = this.f51937a;
        Object obj2 = uVar.f52460d;
        Map map = this.b;
        synchronized (obj2) {
            i0 i0Var = uVar.f52461e;
            if (i0Var == null) {
                return Unit.f87273a;
            }
            in.swiggy.android.imCart.models.a aVar2 = i0Var.f52370a;
            String str = aVar2.b;
            in.swiggy.android.imCart.models.discount.a aVar3 = map != null ? (in.swiggy.android.imCart.models.discount.a) map.get(aVar2.f52392a) : null;
            BxGyOfferStatus bxGyOfferStatus = aVar3 != null ? aVar3.f52396a : null;
            int i2 = bxGyOfferStatus == null ? -1 : t.f52454a[bxGyOfferStatus.ordinal()];
            if (i2 == -1) {
                return Unit.f87273a;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    return Unit.f87273a;
                }
                i0 i0Var2 = uVar.f52461e;
                if (Intrinsics.e((i0Var2 == null || (aVar = i0Var2.f52370a) == null) ? null : aVar.f52392a, i0Var.f52370a.f52392a)) {
                    uVar.f52461e = null;
                }
                return Unit.f87273a;
            }
            if (!Intrinsics.e((aVar3 == null || (list = aVar3.b) == null) ? null : Boolean.valueOf(list.contains(str)), Boolean.TRUE)) {
                return Unit.f87273a;
            }
            in.swiggy.android.imCart.models.a aVar4 = i0Var.f52370a;
            String str2 = aVar4.f52392a;
            String str3 = aVar4.b;
            str3.getClass();
            if (uVar.b.getBoolean("bxgy_navigated_" + str2 + ":" + str3, false)) {
                uVar.f52461e = null;
                return Unit.f87273a;
            }
            uVar.f52461e = null;
            in.swiggy.android.imCart.models.a aVar5 = i0Var.f52370a;
            this.f51937a.b.edit().putBoolean(defpackage.w.n("bxgy_navigated_", aVar5.f52392a, ":", aVar5.b), true).apply();
            aVar5.f52394d.invoke();
            return Unit.f87273a;
        }
    }
}
