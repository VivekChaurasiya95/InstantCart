package in.swiggy.android.compose.search.state;

import in.swiggy.android.compose.search.core.SearchSubmitSource;
import in.swiggy.android.compose.search.core.a1;
import in.swiggy.android.compose.search.core.f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.state.SearchComposeViewModel$submitVoiceResult$1", f = "SearchComposeViewModel.kt", l = {1304}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchComposeViewModel$submitVoiceResult$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37491a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f37493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f37494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f37495f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchComposeViewModel$submitVoiceResult$1(l lVar, String str, String str2, long j2, String str3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lVar;
        this.f37492c = str;
        this.f37493d = str2;
        this.f37494e = j2;
        this.f37495f = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchComposeViewModel$submitVoiceResult$1(this.b, this.f37492c, this.f37493d, this.f37494e, this.f37495f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchComposeViewModel$submitVoiceResult$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37491a;
        l lVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.compose.search.suggestion.d0 d0Var = lVar.W;
            String str = lVar.t.f34596m;
            this.f37491a = 1;
            objA = d0Var.a(this.f37492c, this.f37493d, str, this);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            objA = obj;
        }
        boolean zBooleanValue = ((Boolean) objA).booleanValue();
        lVar.U = null;
        q0 q0Var = lVar.Z;
        f1 f1Var = (f1) q0Var.getValue();
        boolean z = f1Var.o;
        boolean z2 = z && f1Var.f36096a.f36161g == this.f37494e;
        if (z) {
            q0Var.l(null, f1.a(f1Var, null, null, false, null, null, null, null, null, null, 0L, null, null, false, 16383));
        }
        if (!z2) {
            return Unit.f87273a;
        }
        lVar.s4(new a1(this.f37495f, this.f37492c, SearchSubmitSource.Voice, this.f37493d, zBooleanValue));
        return Unit.f87273a;
    }
}
