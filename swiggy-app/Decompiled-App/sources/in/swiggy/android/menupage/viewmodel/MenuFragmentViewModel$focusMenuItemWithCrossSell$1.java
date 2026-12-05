package in.swiggy.android.menupage.viewmodel;

import androidx.lifecycle.ViewModelKt;
import com.swiggy.presentation.food.v2.DishCollectionType;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.dish.toppicks.MenuHorizontalCarousalViewModel$scrollAndResetObservables$$inlined$uiScope$1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$focusMenuItemWithCrossSell$1", f = "MenuFragmentViewModel.kt", l = {3595}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuFragmentViewModel$focusMenuItemWithCrossSell$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56849a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f56850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f56851d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFragmentViewModel$focusMenuItemWithCrossSell$1(in.swiggy.android.mvvm.base.a aVar, s sVar, Ref$IntRef ref$IntRef, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f56850c = sVar;
        this.f56851d = ref$IntRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFragmentViewModel$focusMenuItemWithCrossSell$1(this.b, this.f56850c, this.f56851d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFragmentViewModel$focusMenuItemWithCrossSell$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        in.swiggy.android.mvvm.base.a aVar;
        Object next2;
        androidx.camera.view.c cVar;
        in.swiggy.android.mvvm.base.a aVar2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56849a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f56849a = 1;
            if (kotlinx.coroutines.n.l(50L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        in.swiggy.android.mvvm.base.a aVar3 = this.b;
        boolean z = aVar3 instanceof in.swiggy.android.mxn.grid.nativemxn.u;
        s sVar = this.f56850c;
        if (z) {
            ArrayList arrayList = ((in.swiggy.android.mxn.grid.nativemxn.u) aVar3).I;
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                aVar2 = (in.swiggy.android.mvvm.base.a) next2;
            } while (!(aVar2 instanceof in.swiggy.android.widgetitem.dishfirst.kit.b ? Intrinsics.e(((in.swiggy.android.widgetitem.dishfirst.o) ((in.swiggy.android.widgetitem.dishfirst.kit.b) aVar2)).f79494a.getMenuItem().getMenuItem().mId, sVar.c5().e().b) : false));
            in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) next2;
            if (sVar.c5().e().f56703e) {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(sVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuFragmentViewModel$focusMenuItemWithCrossSell$1$invokeSuspend$$inlined$uiScope$1(null, aVar3, CollectionsKt.X(arrayList, aVar4)), 2);
            }
            if ((aVar4 instanceof in.swiggy.android.widgetitem.dishfirst.kit.b) && (cVar = ((in.swiggy.android.widgetitem.dishfirst.o) ((in.swiggy.android.widgetitem.dishfirst.kit.b) aVar4)).y) != null) {
                aVar4.getClass();
                in.swiggy.android.listingkit.handlers.c cVar2 = (in.swiggy.android.listingkit.handlers.c) cVar.f1978d;
                if (cVar2 != null) {
                    cVar2.I2(new in.swiggy.android.widgetitem.dishfirst.kit.actions.c((DishCollectionType) cVar.f1979e), aVar4);
                }
            }
        } else if (aVar3 instanceof c0) {
            sVar.c5().p(this.f56851d.f87427a, (c0) aVar3, false);
        } else if (aVar3 instanceof in.swiggy.android.dish.toppicks.a) {
            in.swiggy.android.dish.toppicks.a aVar5 = (in.swiggy.android.dish.toppicks.a) aVar3;
            ArrayList arrayList2 = aVar5.f43838e;
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                aVar = (in.swiggy.android.mvvm.base.a) next;
            } while (!(aVar instanceof in.swiggy.android.dish.reorder.d ? Intrinsics.e(((in.swiggy.android.dish.reorder.d) aVar).f43692j.mId, sVar.c5().e().b) : false));
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(aVar5), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuHorizontalCarousalViewModel$scrollAndResetObservables$$inlined$uiScope$1(null, aVar5, CollectionsKt.X(arrayList2, (in.swiggy.android.mvvm.base.a) next)), 2);
        }
        return Unit.f87273a;
    }
}
