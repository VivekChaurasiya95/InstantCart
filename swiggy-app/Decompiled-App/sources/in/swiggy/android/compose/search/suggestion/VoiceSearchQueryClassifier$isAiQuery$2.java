package in.swiggy.android.compose.search.suggestion;

import in.swiggy.android.commonapp.search.compose.suggestion.e0;
import in.swiggy.android.widget.compose.kit.g0;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.suggestion.VoiceSearchQueryClassifier$isAiQuery$2", f = "VoiceSearchQueryClassifier.kt", l = {33}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 2, 0})
final class VoiceSearchQueryClassifier$isAiQuery$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37549a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f37550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f37551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f37552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f37553f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceSearchQueryClassifier$isAiQuery$2(d0 d0Var, String str, String str2, String str3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f37550c = d0Var;
        this.f37551d = str;
        this.f37552e = str2;
        this.f37553f = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        VoiceSearchQueryClassifier$isAiQuery$2 voiceSearchQueryClassifier$isAiQuery$2 = new VoiceSearchQueryClassifier$isAiQuery$2(this.f37550c, this.f37551d, this.f37552e, this.f37553f, dVar);
        voiceSearchQueryClassifier$isAiQuery$2.b = obj;
        return voiceSearchQueryClassifier$isAiQuery$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoiceSearchQueryClassifier$isAiQuery$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37549a;
        String str = this.f37552e;
        String str2 = this.f37551d;
        d0 d0Var = this.f37550c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            try {
                kotlin.k kVar = Result.b;
                failure = d0Var.f37570c.a();
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            in.swiggy.android.compose.search.contract.n nVar = (in.swiggy.android.compose.search.contract.n) failure;
            if (nVar == null) {
                return Boolean.FALSE;
            }
            e0 e0Var = d0Var.f37569a;
            c0 c0Var = new c0(str2, str, nVar, this.f37553f);
            this.b = null;
            this.f37549a = 1;
            obj = e0Var.a(c0Var, this);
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
        y yVar = (y) obj;
        if (yVar instanceof x) {
            a0 a0VarA = d0Var.b.a(((x) yVar).f37616a, new b0(str2, str, new in.swiggy.android.compose.search.result.overlays.x(9)));
            Iterator it = a0VarA.f37555a.iterator();
            while (it.hasNext()) {
                g0 g0Var = ((h0) it.next()).w;
                try {
                    kotlin.k kVar3 = Result.b;
                    g0Var.invoke();
                } catch (Throwable th2) {
                    kotlin.k kVar4 = Result.b;
                    new Result.Failure(th2);
                }
            }
            z = a0VarA.f37559f;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
