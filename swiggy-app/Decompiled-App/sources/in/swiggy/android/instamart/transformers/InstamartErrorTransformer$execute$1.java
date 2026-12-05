package in.swiggy.android.instamart.transformers;

import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import defpackage.e;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.instamart.transformers.InstamartErrorTransformer$execute$1", f = "InstamartErrorTransformer.kt", l = {45}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/error/s;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartErrorTransformer$execute$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54147a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f54148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EvaluatePageResponse f54149d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartErrorTransformer$execute$1(a aVar, EvaluatePageResponse evaluatePageResponse, d dVar) {
        super(2, dVar);
        this.f54148c = aVar;
        this.f54149d = evaluatePageResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        InstamartErrorTransformer$execute$1 instamartErrorTransformer$execute$1 = new InstamartErrorTransformer$execute$1(this.f54148c, this.f54149d, dVar);
        instamartErrorTransformer$execute$1.b = obj;
        return instamartErrorTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartErrorTransformer$execute$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f54147a;
        if (i2 == 0) {
            l.b(obj);
            g gVarA = f.a.a(f.Companion, this.f54148c.transform(this.f54149d), null, null, 30);
            this.b = null;
            this.f54147a = 1;
            if (hVar.emit(gVarA, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
