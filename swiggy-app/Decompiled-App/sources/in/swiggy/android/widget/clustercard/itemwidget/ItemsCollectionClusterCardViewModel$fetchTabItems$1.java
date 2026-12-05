package in.swiggy.android.widget.clustercard.itemwidget;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.ItemsCollectionClusterCardViewModel$fetchTabItems$1", f = "ItemsCollectionClusterCardViewModel.kt", l = {645}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ItemsCollectionClusterCardViewModel$fetchTabItems$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69340a;
    public final /* synthetic */ z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CTA f69341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f69342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f69343e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemsCollectionClusterCardViewModel$fetchTabItems$1(z zVar, CTA cta, int i2, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = zVar;
        this.f69341c = cta;
        this.f69342d = i2;
        this.f69343e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ItemsCollectionClusterCardViewModel$fetchTabItems$1(this.b, this.f69341c, this.f69342d, this.f69343e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ItemsCollectionClusterCardViewModel$fetchTabItems$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        z zVar = this.b;
        LinkedHashMap linkedHashMap = zVar.c0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f69340a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            dagger.a aVar = zVar.T1;
            if (aVar == null) {
                Intrinsics.l("fetchItemsCollectionTabUseCase");
                throw null;
            }
            in.swiggy.android.widget.clustercard.itemwidget.usecase.a aVar2 = (in.swiggy.android.widget.clustercard.itemwidget.usecase.a) aVar.get();
            String str = zVar.b;
            this.f69340a = 1;
            obj = aVar2.e(this.f69341c, str, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        in.swiggy.android.widget.clustercard.itemwidget.usecase.e eVar = (in.swiggy.android.widget.clustercard.itemwidget.usecase.e) obj;
        boolean z = eVar instanceof in.swiggy.android.widget.clustercard.itemwidget.usecase.d;
        String str2 = this.f69343e;
        int i3 = this.f69342d;
        if (z) {
            in.swiggy.android.widget.clustercard.itemwidget.usecase.d dVar = (in.swiggy.android.widget.clustercard.itemwidget.usecase.d) eVar;
            List list = dVar.f69421a;
            CTA cta = dVar.b;
            if (list.isEmpty()) {
                linkedHashMap.put(str2, new in.swiggy.android.widget.clustercard.itemwidget.tab.f(cta));
                if (zVar.p0 == i3) {
                    zVar.a1();
                    zVar.i1();
                }
            } else {
                linkedHashMap.put(str2, new in.swiggy.android.widget.clustercard.itemwidget.tab.g(list, cta));
                if (zVar.p0 == i3) {
                    zVar.a1();
                    zVar.q1();
                }
            }
        } else {
            if (!(eVar instanceof in.swiggy.android.widget.clustercard.itemwidget.usecase.c)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            in.swiggy.android.widget.clustercard.itemwidget.usecase.c cVar = (in.swiggy.android.widget.clustercard.itemwidget.usecase.c) eVar;
            linkedHashMap.put(str2, new in.swiggy.android.widget.clustercard.itemwidget.tab.e(cVar));
            if (zVar.p0 == i3) {
                zVar.l1(i3, str2, cVar);
            }
        }
        return Unit.f87273a;
    }
}
