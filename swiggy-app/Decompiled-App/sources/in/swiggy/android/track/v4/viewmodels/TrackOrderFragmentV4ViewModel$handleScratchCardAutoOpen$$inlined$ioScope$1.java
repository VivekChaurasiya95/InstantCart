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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$handleScratchCardAutoOpen$$inlined$ioScope$1", f = "TrackOrderFragmentV4ViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class TrackOrderFragmentV4ViewModel$handleScratchCardAutoOpen$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67395a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f67396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f67397d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$handleScratchCardAutoOpen$$inlined$ioScope$1(kotlin.coroutines.d dVar, p pVar, String str, String str2) {
        super(2, dVar);
        this.b = pVar;
        this.f67396c = str;
        this.f67397d = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackOrderFragmentV4ViewModel$handleScratchCardAutoOpen$$inlined$ioScope$1 trackOrderFragmentV4ViewModel$handleScratchCardAutoOpen$$inlined$ioScope$1 = new TrackOrderFragmentV4ViewModel$handleScratchCardAutoOpen$$inlined$ioScope$1(dVar, this.b, this.f67396c, this.f67397d);
        trackOrderFragmentV4ViewModel$handleScratchCardAutoOpen$$inlined$ioScope$1.f67395a = obj;
        return trackOrderFragmentV4ViewModel$handleScratchCardAutoOpen$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$handleScratchCardAutoOpen$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        p pVar = this.b;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new TrackOrderFragmentV4ViewModel$handleScratchCardAutoOpen$lambda$0$$inlined$uiScope$1(pVar, this.f67397d, null), 2);
        String str = this.f67396c;
        str.getClass();
        Object obj2 = pVar.d4().get();
        obj2.getClass();
        SharedPreferences.Editor editorEdit = ((SharedPreferences) obj2).edit();
        editorEdit.putString("scratch_card_auto_open_prev_sid", str);
        editorEdit.apply();
        return Unit.f87273a;
    }
}
