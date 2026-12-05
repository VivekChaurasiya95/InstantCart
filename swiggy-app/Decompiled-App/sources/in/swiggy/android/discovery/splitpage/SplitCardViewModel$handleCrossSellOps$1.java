package in.swiggy.android.discovery.splitpage;

import androidx.databinding.ObservableArrayList;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.splitpage.SplitCardViewModel$handleCrossSellOps$1", f = "SplitCardViewModel.kt", l = {1376}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SplitCardViewModel$handleCrossSellOps$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42487a;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.q f42488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f42489d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitCardViewModel$handleCrossSellOps$1(s sVar, in.swiggy.android.imCart.q qVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = sVar;
        this.f42488c = qVar;
        this.f42489d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SplitCardViewModel$handleCrossSellOps$1(this.b, this.f42488c, this.f42489d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SplitCardViewModel$handleCrossSellOps$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.feature.listing.splitcard.model.g gVarB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42487a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            s sVar = this.b;
            in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar = (in.swiggy.android.tejas.feature.listing.splitcard.model.f) CollectionsKt.W(sVar.T1.b, sVar.f42590d.a().a());
            Object obj2 = sVar.U3().get();
            obj2.getClass();
            in.swiggy.android.mxn.instamart.crossitems.b bVar = (in.swiggy.android.mxn.instamart.crossitems.b) obj2;
            ObservableArrayList observableArrayList = sVar.y1;
            ArrayList arrayListW3 = sVar.W3();
            HashMap mapX3 = sVar.X3();
            boolean isFbtDisabled = (fVar == null || (gVarB = fVar.b()) == null) ? false : gVarB.getIsFbtDisabled();
            this.f42487a = 1;
            if (bVar.d(this.f42488c, observableArrayList, mapX3, arrayListW3, isFbtDisabled, this.f42489d, this) == coroutineSingletons) {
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
