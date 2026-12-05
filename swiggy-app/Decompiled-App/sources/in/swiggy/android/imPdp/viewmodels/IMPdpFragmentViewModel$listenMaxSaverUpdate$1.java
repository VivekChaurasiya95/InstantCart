package in.swiggy.android.imPdp.viewmodels;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.Variation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.viewmodels.IMPdpFragmentViewModel$listenMaxSaverUpdate$1", f = "IMPdpFragmentViewModel.kt", l = {990}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMPdpFragmentViewModel$listenMaxSaverUpdate$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52780a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: in.swiggy.android.imPdp.viewmodels.IMPdpFragmentViewModel$listenMaxSaverUpdate$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.viewmodels.IMPdpFragmentViewModel$listenMaxSaverUpdate$1$1", f = "IMPdpFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "unlocked", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f52781a;
        public final /* synthetic */ h b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h hVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f52781a = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList;
            ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList2;
            Price price;
            boolean z = this.f52781a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            for (in.swiggy.android.mvvm.base.a aVar : this.b.f52867e) {
                u uVar = aVar instanceof u ? (u) aVar : null;
                if (uVar != null) {
                    Variation variationP4 = uVar.p4();
                    if (((variationP4 == null || (price = variationP4.getPrice()) == null) ? null : price.getFlashSalePrice()) == null) {
                        uVar.g3.f(z);
                    }
                    uVar.b5();
                    Variation variation = uVar.h2;
                    if (variation != null) {
                        uVar.W4(variation);
                        uVar.c5(variation);
                    }
                    uVar.a5(z);
                    uVar.d5();
                    in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVar = (in.swiggy.android.instamart_widgets.multivariant.viewmodel.f) uVar.n.b;
                    if (fVar != null && (observableArrayList = fVar.y) != null) {
                        for (in.swiggy.android.mvvm.base.a aVar2 : observableArrayList) {
                            try {
                                in.swiggy.android.instamart_widgets.quantityvariant.b bVar = aVar2 instanceof in.swiggy.android.instamart_widgets.quantityvariant.b ? (in.swiggy.android.instamart_widgets.quantityvariant.b) aVar2 : null;
                                if (bVar != null && (observableArrayList2 = bVar.f54868m) != null) {
                                    for (in.swiggy.android.mvvm.base.a aVar3 : observableArrayList2) {
                                        in.swiggy.android.imCart.listeners.n nVar = aVar3 instanceof in.swiggy.android.imCart.listeners.n ? (in.swiggy.android.imCart.listeners.n) aVar3 : null;
                                        if (nVar != null) {
                                            nVar.f(z);
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpFragmentViewModel$listenMaxSaverUpdate$1(h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMPdpFragmentViewModel$listenMaxSaverUpdate$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpFragmentViewModel$listenMaxSaverUpdate$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52780a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            h hVar = this.b;
            q0 q0VarH = hVar.a4().h();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(hVar, null);
            this.f52780a = 1;
            if (kotlinx.coroutines.flow.i.h(q0VarH, anonymousClass1, this) == coroutineSingletons) {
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
