package in.swiggy.android.track.v4.viewmodels;

import android.content.SharedPreferences;
import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$shouldRefreshWhenBackFromAllVouchers$$inlined$ioScope$1", f = "TrackOrderFragmentV4ViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class TrackOrderFragmentV4ViewModel$shouldRefreshWhenBackFromAllVouchers$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67423a;
    public final /* synthetic */ p b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$shouldRefreshWhenBackFromAllVouchers$$inlined$ioScope$1(p pVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackOrderFragmentV4ViewModel$shouldRefreshWhenBackFromAllVouchers$$inlined$ioScope$1 trackOrderFragmentV4ViewModel$shouldRefreshWhenBackFromAllVouchers$$inlined$ioScope$1 = new TrackOrderFragmentV4ViewModel$shouldRefreshWhenBackFromAllVouchers$$inlined$ioScope$1(this.b, dVar);
        trackOrderFragmentV4ViewModel$shouldRefreshWhenBackFromAllVouchers$$inlined$ioScope$1.f67423a = obj;
        return trackOrderFragmentV4ViewModel$shouldRefreshWhenBackFromAllVouchers$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$shouldRefreshWhenBackFromAllVouchers$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        p pVar = this.b;
        if (((SharedPreferences) pVar.d4().get()).getBoolean("scratch_card_coupon_scratched", false)) {
            Object obj2 = pVar.d4().get();
            obj2.getClass();
            SharedPreferences.Editor editorEdit = ((SharedPreferences) obj2).edit();
            editorEdit.putBoolean("scratch_card_coupon_scratched", false);
            editorEdit.commit();
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new TrackOrderFragmentV4ViewModel$shouldRefreshWhenBackFromAllVouchers$lambda$0$$inlined$uiScope$1(pVar, null), 2);
        }
        return Unit.f87273a;
    }
}
