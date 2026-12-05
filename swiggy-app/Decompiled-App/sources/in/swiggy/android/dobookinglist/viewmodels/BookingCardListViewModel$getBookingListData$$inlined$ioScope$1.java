package in.swiggy.android.dobookinglist.viewmodels;

import androidx.lifecycle.ViewModelKt;
import defpackage.e;
import in.swiggy.android.commons.utils.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dobookinglist.viewmodels.BookingCardListViewModel$getBookingListData$$inlined$ioScope$1", f = "BookingCardListViewModel.kt", l = {158}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class BookingCardListViewModel$getBookingListData$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45356a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f45357c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookingCardListViewModel$getBookingListData$$inlined$ioScope$1(d dVar, a aVar) {
        super(2, dVar);
        this.f45357c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        BookingCardListViewModel$getBookingListData$$inlined$ioScope$1 bookingCardListViewModel$getBookingListData$$inlined$ioScope$1 = new BookingCardListViewModel$getBookingListData$$inlined$ioScope$1(dVar, this.f45357c);
        bookingCardListViewModel$getBookingListData$$inlined$ioScope$1.b = obj;
        return bookingCardListViewModel$getBookingListData$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BookingCardListViewModel$getBookingListData$$inlined$ioScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45356a;
        a aVar = this.f45357c;
        if (i2 == 0) {
            l.b(obj);
            n nVarS3 = aVar.f45361e.S3(aVar.s);
            this.b = null;
            this.f45356a = 1;
            obj = i.k(nVarS3, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(aVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new BookingCardListViewModel$getBookingListData$lambda$0$$inlined$uiScope$1(null, aVar, (in.swiggy.android.tejas.f) obj), 2);
        return Unit.f87273a;
    }
}
