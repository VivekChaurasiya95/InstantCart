package in.swiggy.android.tejas.feature.inappupi.repository;

import defpackage.e;
import in.swiggy.android.tejas.ozone.api.IInAppUPIApi;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.tejas.feature.inappupi.repository.InAppUPIApiRepositoryImpl$saveGstResponse$1", f = "InAppUPIApiRepositoryImpl.kt", l = {25, 25}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/b;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class InAppUPIApiRepositoryImpl$saveGstResponse$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {
    final /* synthetic */ String $inAppUPIAccountsHash;
    final /* synthetic */ RequestBody $requestBody;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppUPIApiRepositoryImpl$saveGstResponse$1(b bVar, String str, RequestBody requestBody, d dVar) {
        super(2, dVar);
        this.this$0 = bVar;
        this.$inAppUPIAccountsHash = str;
        this.$requestBody = requestBody;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        InAppUPIApiRepositoryImpl$saveGstResponse$1 inAppUPIApiRepositoryImpl$saveGstResponse$1 = new InAppUPIApiRepositoryImpl$saveGstResponse$1(this.this$0, this.$inAppUPIAccountsHash, this.$requestBody, dVar);
        inAppUPIApiRepositoryImpl$saveGstResponse$1.L$0 = obj;
        return inAppUPIApiRepositoryImpl$saveGstResponse$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InAppUPIApiRepositoryImpl$saveGstResponse$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if (r0.emit(r8, r7) == r1) goto L15;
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
        IInAppUPIApi iInAppUPIApi = this.this$0.inAppUPIApi;
        String str = this.$inAppUPIAccountsHash;
        RequestBody requestBody = this.$requestBody;
        this.L$0 = null;
        this.L$1 = hVar;
        this.label = 1;
        obj = iInAppUPIApi.saveGstResponse(str, requestBody, this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
    }
}
