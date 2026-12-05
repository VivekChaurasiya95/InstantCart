package in.swiggy.android.dineout.cart;

import com.google.gson.JsonObject;
import defpackage.e;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dineout.cart.VoucherCartNetworkAdapter$postCart$response$1", f = "VoucherCartNetworkAdapter.kt", l = {69}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lretrofit2/Response;", "Lcom/google/gson/JsonObject;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lretrofit2/Response;"}, k = 3, mv = {2, 2, 0})
final class VoucherCartNetworkAdapter$postCart$response$1 extends SuspendLambda implements Function2<d0, d<? super Response<JsonObject>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41508a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DinersCartPayLoad f41509c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartNetworkAdapter$postCart$response$1(a aVar, DinersCartPayLoad dinersCartPayLoad, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f41509c = dinersCartPayLoad;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new VoucherCartNetworkAdapter$postCart$response$1(this.b, this.f41509c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherCartNetworkAdapter$postCart$response$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41508a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        in.swiggy.android.dineout.api.c cVar = this.b.f41526a;
        this.f41508a = 1;
        Object objA = cVar.a(this.f41509c, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
