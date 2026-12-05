package in.swiggy.android.donetwork.transformers;

import com.swiggy.gandalf.widgets.v2.Response;
import defpackage.e;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.donetwork.transformers.DineoutErrorTransformer$execute$1", f = "DineoutErrorTransformer.kt", l = {30}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/error/s;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutErrorTransformer$execute$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47208a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f47209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Response f47210d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutErrorTransformer$execute$1(a aVar, Response response, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47209c = aVar;
        this.f47210d = response;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutErrorTransformer$execute$1 dineoutErrorTransformer$execute$1 = new DineoutErrorTransformer$execute$1(this.f47209c, this.f47210d, dVar);
        dineoutErrorTransformer$execute$1.b = obj;
        return dineoutErrorTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutErrorTransformer$execute$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47208a;
        if (i2 == 0) {
            l.b(obj);
            g gVarA = f.a.a(f.Companion, this.f47209c.transform(this.f47210d), null, null, 30);
            this.b = null;
            this.f47208a = 1;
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
