package in.swiggy.android.tejas.feature.menu.explicitsignals.transformers;

import defpackage.e;
import in.swiggy.android.tejas.commons.api.models.b;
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

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.tejas.feature.menu.explicitsignals.transformers.SwiggyBaseResponseTransformer$execute$1", f = "SwiggyBaseResponseTransformer.kt", l = {16, 18}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/b;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class SwiggyBaseResponseTransformer$execute$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {
    final /* synthetic */ b $parameters;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyBaseResponseTransformer$execute$1(b bVar, d dVar) {
        super(2, dVar);
        this.$parameters = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        SwiggyBaseResponseTransformer$execute$1 swiggyBaseResponseTransformer$execute$1 = new SwiggyBaseResponseTransformer$execute$1(this.$parameters, dVar);
        swiggyBaseResponseTransformer$execute$1.L$0 = obj;
        return swiggyBaseResponseTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SwiggyBaseResponseTransformer$execute$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (r0.emit(r8, r7) == r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
    
        if (r0.emit(r8, r7) == r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            l.b(obj);
            if (this.$parameters.h()) {
                in.swiggy.android.tejas.h hVar2 = new in.swiggy.android.tejas.h(6, (Integer) null, this.$parameters);
                this.L$0 = null;
                this.label = 1;
            } else {
                g gVarA = f.a.a(f.Companion, new in.swiggy.android.tejas.commons.error.g(5, null, null, this.$parameters.getStatusMessage()), null, null, 30);
                this.L$0 = null;
                this.label = 2;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
