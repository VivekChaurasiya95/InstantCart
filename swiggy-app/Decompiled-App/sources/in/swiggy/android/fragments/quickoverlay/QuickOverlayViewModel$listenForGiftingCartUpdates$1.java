package in.swiggy.android.fragments.quickoverlay;

import androidx.databinding.ObservableInt;
import in.swiggy.android.giftingCartKit.models.GiftingItemType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.quickoverlay.QuickOverlayViewModel$listenForGiftingCartUpdates$1", f = "QuickOverlayViewModel.kt", l = {3629}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class QuickOverlayViewModel$listenForGiftingCartUpdates$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51457a;
    public final /* synthetic */ v b;

    /* JADX INFO: renamed from: in.swiggy.android.fragments.quickoverlay.QuickOverlayViewModel$listenForGiftingCartUpdates$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.quickoverlay.QuickOverlayViewModel$listenForGiftingCartUpdates$1$1", f = "QuickOverlayViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/giftingCartKit/operations/f;", "it", "", "<anonymous>", "(Lin/swiggy/android/giftingCartKit/operations/f;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.giftingCartKit.operations.f, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f51458a;
        public final /* synthetic */ v b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(v vVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = vVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f51458a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.giftingCartKit.operations.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.giftingCartKit.operations.f fVar = (in.swiggy.android.giftingCartKit.operations.f) this.f51458a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            v vVar = this.b;
            ObservableInt observableInt = vVar.K2;
            ProductCardWidgetDataModel productCardWidgetDataModel = vVar.p1;
            if (productCardWidgetDataModel != null) {
                if (fVar instanceof in.swiggy.android.giftingCartKit.operations.d) {
                    if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.MartItem) {
                        String productId = ((ProductCardWidgetDataModel.MartItem) productCardWidgetDataModel).getProduct().getItem().getProductId();
                        String str = ((in.swiggy.android.giftingCartKit.operations.d) fVar).f51695a;
                        if (Intrinsics.e(productId, str)) {
                            observableInt.f(vVar.x4().c(str, GiftingItemType.INSTAMART));
                        }
                    }
                } else if (fVar instanceof in.swiggy.android.giftingCartKit.operations.a) {
                    if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.FoodItem) {
                        String str2 = ((ProductCardWidgetDataModel.FoodItem) productCardWidgetDataModel).getDishItem().getData().getMenuItem().mId;
                        MenuItem menuItem = ((in.swiggy.android.giftingCartKit.operations.a) fVar).f51685a;
                        if (Intrinsics.e(str2, menuItem.mId)) {
                            in.swiggy.android.giftingCart.d dVarX4 = vVar.x4();
                            String str3 = menuItem.mId;
                            str3.getClass();
                            observableInt.f(dVarX4.c(str3, GiftingItemType.FOOD));
                        }
                    }
                } else if (fVar instanceof in.swiggy.android.giftingCartKit.operations.b) {
                    if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.MartItem) {
                        String productId2 = ((ProductCardWidgetDataModel.MartItem) productCardWidgetDataModel).getProduct().getItem().getProductId();
                        String str4 = ((in.swiggy.android.giftingCartKit.operations.b) fVar).f51687a;
                        if (Intrinsics.e(productId2, str4)) {
                            observableInt.f(vVar.x4().c(str4, GiftingItemType.INSTAMART));
                        }
                    }
                } else if (!(fVar instanceof in.swiggy.android.giftingCartKit.operations.c)) {
                    if (!Intrinsics.e(fVar, in.swiggy.android.giftingCartKit.operations.e.f51701a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.FoodItem) {
                        in.swiggy.android.giftingCart.d dVarX5 = vVar.x4();
                        String str5 = ((ProductCardWidgetDataModel.FoodItem) productCardWidgetDataModel).getDishItem().getData().getMenuItem().mId;
                        str5.getClass();
                        observableInt.f(dVarX5.c(str5, GiftingItemType.FOOD));
                    } else {
                        if (!(productCardWidgetDataModel instanceof ProductCardWidgetDataModel.MartItem)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        observableInt.f(vVar.x4().c(((ProductCardWidgetDataModel.MartItem) productCardWidgetDataModel).getProduct().getItem().getProductId(), GiftingItemType.INSTAMART));
                    }
                } else if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.FoodItem) {
                    String str6 = ((ProductCardWidgetDataModel.FoodItem) productCardWidgetDataModel).getDishItem().getData().getMenuItem().mId;
                    MenuItem menuItem2 = ((in.swiggy.android.giftingCartKit.operations.c) fVar).f51691a;
                    if (Intrinsics.e(str6, menuItem2.mId)) {
                        in.swiggy.android.giftingCart.d dVarX6 = vVar.x4();
                        String str7 = menuItem2.mId;
                        str7.getClass();
                        observableInt.f(dVarX6.c(str7, GiftingItemType.FOOD));
                    }
                }
            }
            for (in.swiggy.android.mvvm.base.a aVar : vVar.R2) {
                if (aVar instanceof in.swiggy.android.giftingCartKit.interfaces.a) {
                    ((in.swiggy.android.giftingCartKit.interfaces.a) aVar).O1(fVar);
                }
            }
            for (in.swiggy.android.mvvm.base.a aVar2 : vVar.U2) {
                if (aVar2 instanceof in.swiggy.android.giftingCartKit.interfaces.a) {
                    ((in.swiggy.android.giftingCartKit.interfaces.a) aVar2).O1(fVar);
                }
            }
            for (in.swiggy.android.mvvm.base.a aVar3 : vVar.V2) {
                if (aVar3 instanceof in.swiggy.android.giftingCartKit.interfaces.a) {
                    ((in.swiggy.android.giftingCartKit.interfaces.a) aVar3).O1(fVar);
                }
            }
            boolean z = vVar.x4().e() > 0;
            vVar.a2 = z;
            vVar.v3.f(z);
            vVar.X5();
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickOverlayViewModel$listenForGiftingCartUpdates$1(v vVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = vVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new QuickOverlayViewModel$listenForGiftingCartUpdates$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickOverlayViewModel$listenForGiftingCartUpdates$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51457a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            v vVar = this.b;
            kotlinx.coroutines.flow.d0 d0VarA = vVar.x4().a();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(vVar, null);
            this.f51457a = 1;
            if (kotlinx.coroutines.flow.i.h(d0VarA, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        defpackage.e.f("SharedFlow never completes, this call should never return.");
        return null;
    }
}
