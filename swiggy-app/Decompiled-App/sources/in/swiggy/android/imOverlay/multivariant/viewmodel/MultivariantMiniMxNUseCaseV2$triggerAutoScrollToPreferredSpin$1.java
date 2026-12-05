package in.swiggy.android.imOverlay.multivariant.viewmodel;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.instamart_base.product.Variation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.multivariant.viewmodel.MultivariantMiniMxNUseCaseV2$triggerAutoScrollToPreferredSpin$1", f = "MultivariantMiniMxNUseCaseV2.kt", l = {348}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MultivariantMiniMxNUseCaseV2$triggerAutoScrollToPreferredSpin$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52579a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f52580c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultivariantMiniMxNUseCaseV2$triggerAutoScrollToPreferredSpin$1(o oVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = oVar;
        this.f52580c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MultivariantMiniMxNUseCaseV2$triggerAutoScrollToPreferredSpin$1(this.b, this.f52580c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultivariantMiniMxNUseCaseV2$triggerAutoScrollToPreferredSpin$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52579a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            o oVar = this.b;
            ObservableArrayList observableArrayList = oVar.f52636l;
            ArrayList<in.swiggy.android.mxn.grid.nativemxn.u> arrayList = new ArrayList();
            for (Object obj2 : observableArrayList) {
                if (obj2 instanceof in.swiggy.android.mxn.grid.nativemxn.u) {
                    arrayList.add(obj2);
                }
            }
            for (in.swiggy.android.mxn.grid.nativemxn.u uVar : arrayList) {
                Iterator it = uVar.I.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                    if (aVar instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a) {
                        List<Variation> variations = ((in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar).getEntity().getItem().getVariations();
                        if (!(variations instanceof Collection) || !variations.isEmpty()) {
                            Iterator<T> it2 = variations.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.e(((Variation) it2.next()).getSpinId(), this.f52580c)) {
                                    break;
                                }
                            }
                        }
                    }
                    i3++;
                }
                if (i3 >= 0) {
                    oVar.g0 = true;
                    this.f52579a = 1;
                    if (uVar.y1(i3, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        return Unit.f87273a;
    }
}
