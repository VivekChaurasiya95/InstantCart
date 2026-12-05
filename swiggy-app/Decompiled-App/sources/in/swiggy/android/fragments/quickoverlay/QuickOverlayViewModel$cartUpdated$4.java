package in.swiggy.android.fragments.quickoverlay;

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
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.quickoverlay.QuickOverlayViewModel$cartUpdated$4", f = "QuickOverlayViewModel.kt", l = {2508}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class QuickOverlayViewModel$cartUpdated$4 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51443a;
    public final /* synthetic */ v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.operations.i f51444c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickOverlayViewModel$cartUpdated$4(v vVar, in.swiggy.android.imCart.operations.i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = vVar;
        this.f51444c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new QuickOverlayViewModel$cartUpdated$4(this.b, this.f51444c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickOverlayViewModel$cartUpdated$4) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51443a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            v vVar = this.b;
            dagger.a aVar = vVar.H;
            if (aVar == null) {
                Intrinsics.l("crossSellItemHandler");
                throw null;
            }
            Object obj2 = aVar.get();
            obj2.getClass();
            ObservableArrayList observableArrayList = vVar.R2;
            HashMap map = vVar.C0;
            ArrayList arrayList = vVar.c1;
            IMProductWithAnalytics iMProductWithAnalytics = vVar.e1;
            this.f51443a = 1;
            if (((in.swiggy.android.mxn.instamart.crossitems.c) obj2).b(this.f51444c, observableArrayList, map, arrayList, iMProductWithAnalytics, null, this) == coroutineSingletons) {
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
