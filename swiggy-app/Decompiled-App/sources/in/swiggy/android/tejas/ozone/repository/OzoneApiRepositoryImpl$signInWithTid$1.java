package in.swiggy.android.tejas.ozone.repository;

import com.google.mlkit.genai.common.GenAiException;
import defpackage.e;
import in.swiggy.android.tejas.ozone.api.IOzoneApi;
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
@c(c = "in.swiggy.android.tejas.ozone.repository.OzoneApiRepositoryImpl$signInWithTid$1", f = "OzoneApiRepositoryImpl.kt", l = {GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/ozone/a;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class OzoneApiRepositoryImpl$signInWithTid$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {
    final /* synthetic */ in.swiggy.android.tejas.ozone.c $requestBody;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OzoneApiRepositoryImpl$signInWithTid$1(b bVar, in.swiggy.android.tejas.ozone.c cVar, d dVar) {
        super(2, dVar);
        this.this$0 = bVar;
        this.$requestBody = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        OzoneApiRepositoryImpl$signInWithTid$1 ozoneApiRepositoryImpl$signInWithTid$1 = new OzoneApiRepositoryImpl$signInWithTid$1(this.this$0, this.$requestBody, dVar);
        ozoneApiRepositoryImpl$signInWithTid$1.L$0 = obj;
        return ozoneApiRepositoryImpl$signInWithTid$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OzoneApiRepositoryImpl$signInWithTid$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (r0.emit(r7, r6) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                hVar = (h) this.L$1;
                l.b(obj);
            } else {
                if (i2 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        IOzoneApi iOzoneApi = this.this$0.ozoneApi;
        in.swiggy.android.tejas.ozone.c cVar = this.$requestBody;
        this.L$0 = null;
        this.L$1 = hVar;
        this.label = 1;
        obj = iOzoneApi.signInWithTid(cVar, this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
    }
}
