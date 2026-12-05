package in.swiggy.android.imCart.halfcard.flashSale;

import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.reflect.k;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheetViewModel$proceedClick$1", f = "ItemQuantityHalfCardBottomSheetViewModel.kt", l = {142}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ItemQuantityHalfCardBottomSheetViewModel$proceedClick$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52343a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f52344c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemQuantityHalfCardBottomSheetViewModel$proceedClick$1(d dVar, String str, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f52344c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ItemQuantityHalfCardBottomSheetViewModel$proceedClick$1(this.b, this.f52344c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ItemQuantityHalfCardBottomSheetViewModel$proceedClick$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52343a;
        if (i2 == 0) {
            l.b(obj);
            k[] kVarArr = d.v;
            d dVar = this.b;
            dVar.getClass();
            n.w(ViewModelKt.getViewModelScope(dVar), null, null, new ItemQuantityHalfCardBottomSheetViewModel$sendDismissEvent$1(dVar, null), 3);
            kotlinx.coroutines.channels.b bVar = dVar.t;
            Bundle bundleR3 = dVar.R3();
            if (bundleR3 == null || (string = bundleR3.getString("flash_sale_spin_id_key")) == null) {
                string = "";
            }
            Pair pair = new Pair(this.f52344c, string);
            this.f52343a = 1;
            if (bVar.n(pair, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
