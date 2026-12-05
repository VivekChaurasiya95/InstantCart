package in.swiggy.android.orderdetails.viewmodel.account;

import androidx.databinding.ObservableArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.orderdetails.viewmodel.account.OrderDetailsPagerViewModel$initDecxChatEntry$2", f = "OrderDetailsPagerViewModel.kt", l = {222}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OrderDetailsPagerViewModel$initDecxChatEntry$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61203a;
    public final /* synthetic */ l b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailsPagerViewModel$initDecxChatEntry$2(l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OrderDetailsPagerViewModel$initDecxChatEntry$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OrderDetailsPagerViewModel$initDecxChatEntry$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61203a;
        l lVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            dagger.a aVar = lVar.R;
            if (aVar == null) {
                Intrinsics.l("decxConversationRepository");
                throw null;
            }
            in.swiggy.android.orderdetails.decx.d dVar = (in.swiggy.android.orderdetails.decx.d) aVar.get();
            String str = lVar.F.mOrderId;
            str.getClass();
            this.f61203a = 1;
            obj = dVar.a(str, this);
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
        in.swiggy.android.orderdetails.decx.b bVar = (in.swiggy.android.orderdetails.decx.b) obj;
        if (bVar == null) {
            return Unit.f87273a;
        }
        c cVar = lVar.U;
        if (cVar != null) {
            cVar.invoke(bVar);
        }
        if (!bVar.equals(lVar.T)) {
            lVar.T = bVar;
            ObservableArrayList observableArrayList = lVar.H;
            Iterator<T> it = observableArrayList.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.orderdetails.viewmodel.d) {
                    break;
                }
                i3++;
            }
            if (i3 >= 0) {
                observableArrayList.set(i3, new in.swiggy.android.orderdetails.viewmodel.d(bVar, new OrderDetailsPagerViewModel$showDecxChatEntry$1(1, lVar, l.class, "onDecxChatEntryClick", "onDecxChatEntryClick(Lin/swiggy/android/orderdetails/decx/DecxChatEntry;)V", 0)));
            } else {
                lVar.q4(bVar);
            }
        }
        return Unit.f87273a;
    }
}
