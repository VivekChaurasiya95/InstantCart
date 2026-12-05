package in.swiggy.android.ondevicellm.food;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.ondevicellm.food.TasteProfileGenerator$enrichWithLlm$enriched$1", f = "TasteProfileGenerator.kt", l = {76}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
final class TasteProfileGenerator$enrichWithLlm$enriched$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61116a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.ondevicellm.core.c f61117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61118d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TasteProfileGenerator$enrichWithLlm$enriched$1(in.swiggy.android.ondevicellm.core.c cVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f61117c = cVar;
        this.f61118d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TasteProfileGenerator$enrichWithLlm$enriched$1 tasteProfileGenerator$enrichWithLlm$enriched$1 = new TasteProfileGenerator$enrichWithLlm$enriched$1(this.f61117c, this.f61118d, dVar);
        tasteProfileGenerator$enrichWithLlm$enriched$1.b = obj;
        return tasteProfileGenerator$enrichWithLlm$enriched$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TasteProfileGenerator$enrichWithLlm$enriched$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61116a;
        try {
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.ondevicellm.core.c cVar = this.f61117c;
                String str = this.f61118d;
                k kVar = Result.b;
                this.b = null;
                this.f61116a = 1;
                obj = cVar.b(str, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            failure = (String) obj;
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            return null;
        }
        return failure;
    }
}
