package in.swiggy.android.foodcart_kit.utils;

import defpackage.e;
import in.swiggy.android.imCart.data.i;
import in.swiggy.android.imCart.data.persistance.b;
import in.swiggy.android.imCart.y;
import in.swiggy.koordinates.compass.core.dataModels.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.foodcart_kit.utils.GiftingCartUtil$updateIMCart$1$1", f = "GiftingCartUtil.kt", l = {159}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftingCartUtil$updateIMCart$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51278a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f51279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f51280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.compass.core.b f51281e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingCartUtil$updateIMCart$1$1(b bVar, i iVar, y yVar, in.swiggy.koordinates.compass.core.b bVar2, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f51279c = iVar;
        this.f51280d = yVar;
        this.f51281e = bVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new GiftingCartUtil$updateIMCart$1$1(this.b, this.f51279c, this.f51280d, this.f51281e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftingCartUtil$updateIMCart$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51278a;
        if (i2 == 0) {
            l.b(obj);
            this.f51278a = 1;
            if (this.b.d(this.f51279c) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        this.f51280d.C((j) ((in.swiggy.koordinates.compass.impl.c) this.f51281e).f85010f.getValue());
        return Unit.f87273a;
    }
}
