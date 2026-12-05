package in.swiggy.android.tejas.print.usecase;

import defpackage.w;
import in.swiggy.android.tejas.commons.error.n;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.print.data.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.print.usecase.ValidateDocumentUseCase$execute$1", f = "ValidateDocumentUseCase.kt", l = {29, 90, 92}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/print/data/e;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class ValidateDocumentUseCase$execute$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {
    final /* synthetic */ g0 $requestBody;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValidateDocumentUseCase$execute$1(g0 g0Var, e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.$requestBody = g0Var;
        this.this$0 = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ValidateDocumentUseCase$execute$1 validateDocumentUseCase$execute$1 = new ValidateDocumentUseCase$execute$1(this.$requestBody, this.this$0, dVar);
        validateDocumentUseCase$execute$1.L$0 = obj;
        return validateDocumentUseCase$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ValidateDocumentUseCase$execute$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0089, code lost:
    
        if (r5.emit(r14, r13) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a8, code lost:
    
        if (r5.emit(r14, r13) == r0) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        long j2;
        h hVar = (h) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                j2 = this.J$0;
                ref$ObjectRef = (Ref$ObjectRef) this.L$1;
                l.b(obj);
            } else {
                if (i2 != 2 && i2 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        Ref$ObjectRef ref$ObjectRefZ = w.z(obj);
        Long lT0 = StringsKt.t0(this.$requestBody.b());
        long jLongValue = lT0 != null ? lT0.longValue() : 30000L;
        ValidateDocumentUseCase$execute$1$jobWithTimeout$1 validateDocumentUseCase$execute$1$jobWithTimeout$1 = new ValidateDocumentUseCase$execute$1$jobWithTimeout$1(this.this$0, this.$requestBody, ref$ObjectRefZ, hVar, null);
        this.L$0 = hVar;
        this.L$1 = ref$ObjectRefZ;
        this.J$0 = jLongValue;
        this.label = 1;
        obj = f0.h(jLongValue, validateDocumentUseCase$execute$1$jobWithTimeout$1, this);
        if (obj != coroutineSingletons) {
            ref$ObjectRef = ref$ObjectRefZ;
            j2 = jLongValue;
        }
        return coroutineSingletons;
        Unit unit = (Unit) obj;
        if (ref$ObjectRef.f87429a == null) {
            if (unit == null) {
                g gVar = new g(new n("timeout"), null, null, 30);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.J$0 = j2;
                this.label = 3;
            }
            return Unit.f87273a;
        }
        Object obj2 = ref$ObjectRef.f87429a;
        obj2.getClass();
        g gVar2 = new g((s) obj2, null, null, 30);
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.J$0 = j2;
        this.label = 2;
    }
}
