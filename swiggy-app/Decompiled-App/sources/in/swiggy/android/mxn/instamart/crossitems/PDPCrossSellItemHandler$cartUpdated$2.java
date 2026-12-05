package in.swiggy.android.mxn.instamart.crossitems;

import defpackage.e;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.instamart.crossitems.PDPCrossSellItemHandler$cartUpdated$2", f = "PDPCrossSellItemHandler.kt", l = {86}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PDPCrossSellItemHandler$cartUpdated$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59777a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f59778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f59779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f59780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f59781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ IMProductWithAnalytics f59782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ HashMap f59783h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PDPCrossSellItemHandler$cartUpdated$2(c cVar, i iVar, ArrayList arrayList, HashMap map, ArrayList arrayList2, IMProductWithAnalytics iMProductWithAnalytics, HashMap map2, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f59778c = iVar;
        this.f59779d = arrayList;
        this.f59780e = map;
        this.f59781f = arrayList2;
        this.f59782g = iMProductWithAnalytics;
        this.f59783h = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new PDPCrossSellItemHandler$cartUpdated$2(this.b, this.f59778c, this.f59779d, this.f59780e, this.f59781f, this.f59782g, this.f59783h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PDPCrossSellItemHandler$cartUpdated$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f59777a;
        if (i2 == 0) {
            l.b(obj);
            this.f59777a = 1;
            if (c.a(this.b, this.f59778c, this.f59779d, this.f59780e, this.f59781f, this.f59782g, this.f59783h, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
