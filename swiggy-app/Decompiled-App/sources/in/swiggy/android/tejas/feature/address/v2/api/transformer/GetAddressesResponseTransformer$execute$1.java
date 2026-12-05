package in.swiggy.android.tejas.feature.address.v2.api.transformer;

import com.swiggy.locationplatform.centraladdressservice.v1.EnrichedAddress;
import com.swiggy.locationplatform.centraladdressservice.v1.GetAddressesResponse;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.feature.address.v2.api.transformer.GetAddressesResponseTransformer$execute$1", f = "GetAddressesResponseTransformer.kt", l = {29}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/f;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class GetAddressesResponseTransformer$execute$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {
    final /* synthetic */ GetAddressesResponse $parameters;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetAddressesResponseTransformer$execute$1(GetAddressesResponse getAddressesResponse, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.$parameters = getAddressesResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        GetAddressesResponseTransformer$execute$1 getAddressesResponseTransformer$execute$1 = new GetAddressesResponseTransformer$execute$1(this.$parameters, dVar);
        getAddressesResponseTransformer$execute$1.L$0 = obj;
        return getAddressesResponseTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GetAddressesResponseTransformer$execute$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            l.b(obj);
            GetAddressesResponse getAddressesResponse = this.$parameters;
            in.swiggy.android.tejas.f.a aVar = in.swiggy.android.tejas.f.Companion;
            Integer num = new Integer(0);
            getAddressesResponse.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = getAddressesResponse.getAddresses().iterator();
            while (it.hasNext()) {
                arrayList.add(a.d((EnrichedAddress) it.next()));
            }
            in.swiggy.android.tejas.h hVarB = in.swiggy.android.tejas.f.a.b(aVar, new in.swiggy.android.tejas.commons.api.models.a(num, null, new in.swiggy.android.tejas.feature.address.model.f(arrayList)), null, 6);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.I$0 = 0;
            this.I$1 = 0;
            this.label = 1;
            if (hVar.emit(hVarB, this) == coroutineSingletons) {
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
