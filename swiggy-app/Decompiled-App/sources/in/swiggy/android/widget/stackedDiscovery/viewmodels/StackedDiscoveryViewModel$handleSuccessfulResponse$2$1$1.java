package in.swiggy.android.widget.stackedDiscovery.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryItemEntity;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryWidgetEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.stackedDiscovery.viewmodels.StackedDiscoveryViewModel$handleSuccessfulResponse$2$1$1", f = "StackedDiscoveryViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/widget/stackedDiscovery/viewmodels/j;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/widget/stackedDiscovery/viewmodels/j;"}, k = 3, mv = {2, 2, 0})
final class StackedDiscoveryViewModel$handleSuccessfulResponse$2$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super j>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StackedDiscoveryWidgetEntity f78611a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.instamart.grid.models.a f78612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f78613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ StackedDiscoveryItemEntity f78614e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedDiscoveryViewModel$handleSuccessfulResponse$2$1$1(StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity, l lVar, in.swiggy.android.tejas.commons.instamart.grid.models.a aVar, int i2, StackedDiscoveryItemEntity stackedDiscoveryItemEntity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f78611a = stackedDiscoveryWidgetEntity;
        this.b = lVar;
        this.f78612c = aVar;
        this.f78613d = i2;
        this.f78614e = stackedDiscoveryItemEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new StackedDiscoveryViewModel$handleSuccessfulResponse$2$1$1(this.f78611a, this.b, this.f78612c, this.f78613d, this.f78614e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StackedDiscoveryViewModel$handleSuccessfulResponse$2$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        l lVar = this.b;
        ObservableArrayList observableArrayList = lVar.Y;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        GridLayout gridLayoutE = this.f78611a.getData().e();
        if (gridLayoutE == null) {
            gridLayoutE = lVar.f78656a.getData().e();
        }
        lVar.m1(gridLayoutE);
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = this.f78612c;
        int i2 = this.f78613d;
        List listQ0 = lVar.Q0(aVar, i2, gridLayoutE);
        CTA cta = this.f78614e.getCta();
        j jVar = new j(listQ0, cta, gridLayoutE);
        observableArrayList.clear();
        observableArrayList.addAll(listQ0);
        ObservableBoolean observableBoolean = lVar.c0;
        observableBoolean.f(true);
        observableBoolean.b();
        lVar.i1(cta);
        lVar.F.put(new Integer(i2), jVar);
        return jVar;
    }
}
