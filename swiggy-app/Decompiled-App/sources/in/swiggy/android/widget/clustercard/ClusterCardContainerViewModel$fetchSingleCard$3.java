package in.swiggy.android.widget.clustercard;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.widget.instamart.item.grid.viewModel.m2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.ClusterCardContainerViewModel$fetchSingleCard$3", f = "ClusterCardContainerViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ClusterCardContainerViewModel$fetchSingleCard$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f69257a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.im.clustercard.data.h f69258c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClusterCardContainerViewModel$fetchSingleCard$3(i iVar, int i2, in.swiggy.android.tejas.im.clustercard.data.h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f69257a = iVar;
        this.b = i2;
        this.f69258c = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ClusterCardContainerViewModel$fetchSingleCard$3(this.f69257a, this.b, this.f69258c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClusterCardContainerViewModel$fetchSingleCard$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        final in.swiggy.android.tejas.im.clustercard.data.h hVar = this.f69258c;
        final i iVar = this.f69257a;
        final int i2 = this.b;
        i.F0(iVar, i2, new Function0() { // from class: in.swiggy.android.widget.clustercard.g
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.tejas.im.clustercard.data.h hVar2 = hVar;
                i iVar2 = iVar;
                int i3 = i2;
                if (hVar2 == null) {
                    i.u1(iVar2, i3);
                } else {
                    ArrayList arrayList = iVar2.J;
                    ObservableArrayList observableArrayList = iVar2.z;
                    q qVar = iVar2.X;
                    if (qVar != null && i3 >= 0 && i3 < arrayList.size() && i3 >= 0 && i3 < observableArrayList.size()) {
                        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(qVar.c(i3, kotlin.collections.z.c(hVar2)));
                        if (aVar == null) {
                            i.u1(iVar2, i3);
                        } else {
                            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i3, observableArrayList);
                            if (aVar2 instanceof in.swiggy.android.widget.instamart.item.utils.c) {
                                m2 m2Var = (m2) ((in.swiggy.android.widget.instamart.item.utils.c) aVar2);
                                if (m2Var.L) {
                                    m2Var.U.f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
                                }
                            } else if (aVar2 != null) {
                                aVar2.onRelease();
                            }
                            arrayList.set(i3, hVar2);
                            observableArrayList.set(i3, aVar);
                            int iT0 = iVar2.T0(i3);
                            iVar2.Q.f(Boolean.FALSE);
                            iVar2.P.f(iT0);
                            Integer num = (Integer) iVar2.Y.getValue();
                            if (num != null && i3 == num.intValue() && iVar2.N) {
                                iVar2.y1(new IntRange(i3, i3, 1));
                            } else {
                                iVar2.m1(aVar);
                            }
                        }
                    }
                }
                return Unit.f87273a;
            }
        });
        return Unit.f87273a;
    }
}
