package in.swiggy.android.tejas.feature.recommends;

import in.swiggy.koordinates.compass.reverseGeocode.api.data.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.feature.recommends.RecommendsApiManager$kmmReverseGeocodeApi$2", f = "RecommendsApiManager.kt", l = {78}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lretrofit2/Response;", "Lin/swiggy/koordinates/compass/reverseGeocode/api/data/j;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lretrofit2/Response;"}, k = 3, mv = {2, 2, 0})
final class RecommendsApiManager$kmmReverseGeocodeApi$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Response<j>>, Object> {
    final /* synthetic */ String $latlng;
    final /* synthetic */ String $recommendsId;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendsApiManager$kmmReverseGeocodeApi$2(b bVar, String str, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.this$0 = bVar;
        this.$latlng = str;
        this.$recommendsId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RecommendsApiManager$kmmReverseGeocodeApi$2(this.this$0, this.$latlng, this.$recommendsId, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RecommendsApiManager$kmmReverseGeocodeApi$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        IKmmRecommendsApi iKmmRecommendsApi = this.this$0.kmmRecommendsApi;
        String str = this.$latlng;
        String str2 = this.$recommendsId;
        this.label = 1;
        Object recommedsListFromLatlng$default = IKmmRecommendsApi.getRecommedsListFromLatlng$default(iKmmRecommendsApi, str, str2, false, this, 4, null);
        return recommedsListFromLatlng$default == coroutineSingletons ? coroutineSingletons : recommedsListFromLatlng$default;
    }
}
