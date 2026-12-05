package in.swiggy.android.imPdp.viewmodels;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.viewmodels.IMPdpItemViewModel$cartUpdated$2", f = "IMPdpItemViewModel.kt", l = {2451}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMPdpItemViewModel$cartUpdated$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52805a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.operations.i f52806c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpItemViewModel$cartUpdated$2(u uVar, in.swiggy.android.imCart.operations.i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = uVar;
        this.f52806c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMPdpItemViewModel$cartUpdated$2(this.b, this.f52806c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpItemViewModel$cartUpdated$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52805a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            u uVar = this.b;
            dagger.a aVar = uVar.L;
            if (aVar == null) {
                Intrinsics.l("crossSellItemHandler");
                throw null;
            }
            in.swiggy.android.mxn.instamart.crossitems.c cVar = (in.swiggy.android.mxn.instamart.crossitems.c) aVar.get();
            ObservableArrayList observableArrayListI5 = uVar.i5();
            HashMap map = uVar.X1;
            ArrayList arrayList = uVar.Y1;
            IMProductWithAnalytics iMProductWithAnalytics = uVar.Z1;
            HashMap mapX3 = uVar.X3();
            this.f52805a = 1;
            if (cVar.b(this.f52806c, observableArrayListI5, map, arrayList, iMProductWithAnalytics, mapX3, this) == coroutineSingletons) {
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
