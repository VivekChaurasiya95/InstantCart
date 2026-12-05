package in.swiggy.android.tejas.feature.menu.swiggydirect.error;

import in.swiggy.android.tejas.commons.error.e;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.feature.menu.swiggydirect.error.BrandErrorTransformer$execute$1", f = "BrandErrorTransformer.kt", l = {22}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/error/s;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class BrandErrorTransformer$execute$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {
    final /* synthetic */ in.swiggy.android.tejas.commons.api.models.b $parameters;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrandErrorTransformer$execute$1(b bVar, in.swiggy.android.tejas.commons.api.models.b bVar2, d dVar) {
        super(2, dVar);
        this.this$0 = bVar;
        this.$parameters = bVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        BrandErrorTransformer$execute$1 brandErrorTransformer$execute$1 = new BrandErrorTransformer$execute$1(this.this$0, this.$parameters, dVar);
        brandErrorTransformer$execute$1.L$0 = obj;
        return brandErrorTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BrandErrorTransformer$execute$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        s qVar;
        h hVar = (h) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            l.b(obj);
            f.a aVar = f.Companion;
            b bVar = this.this$0;
            in.swiggy.android.tejas.commons.api.models.b bVar2 = this.$parameters;
            b.a aVar2 = b.Companion;
            bVar.getClass();
            Integer statusCode = bVar2.getStatusCode();
            if (statusCode != null && statusCode.intValue() == 2) {
                qVar = new e(bVar2.getTid(), bVar2.getSid());
            } else {
                qVar = (statusCode != null && statusCode.intValue() == 1) ? new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, bVar2.getStatusCode(), bVar2.getTid(), bVar2.getSid(), null, 16) : new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, bVar2.getStatusCode(), bVar2.getTid(), bVar2.getSid(), null, 16);
            }
            g gVarA = f.a.a(aVar, qVar, null, null, 30);
            this.L$0 = null;
            this.label = 1;
            if (hVar.emit(gVarA, this) == coroutineSingletons) {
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
