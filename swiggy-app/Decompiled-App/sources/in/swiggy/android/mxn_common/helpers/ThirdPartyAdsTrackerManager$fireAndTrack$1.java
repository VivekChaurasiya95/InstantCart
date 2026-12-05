package in.swiggy.android.mxn_common.helpers;

import com.google.android.material.snackbar.e;
import in.swiggy.android.commons.utils.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn_common.helpers.ThirdPartyAdsTrackerManager$fireAndTrack$1", f = "ThirdPartyAdsTrackerManager.kt", l = {50}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lretrofit2/Response;", "Ljava/lang/Void;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ThirdPartyAdsTrackerManager$fireAndTrack$1 extends SuspendLambda implements Function2<Response<Void>, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60136a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f60137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f60138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f60139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f60140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ThirdPartyAdsTrackerEventType f60141g;

    /* JADX INFO: renamed from: in.swiggy.android.mxn_common.helpers.ThirdPartyAdsTrackerManager$fireAndTrack$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn_common.helpers.ThirdPartyAdsTrackerManager$fireAndTrack$1$1", f = "ThirdPartyAdsTrackerManager.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f60142a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f60143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f60144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ThirdPartyAdsTrackerEventType f60145e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Response f60146f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(d dVar, String str, String str2, String str3, ThirdPartyAdsTrackerEventType thirdPartyAdsTrackerEventType, Response response, kotlin.coroutines.d dVar2) {
            super(2, dVar2);
            this.f60142a = dVar;
            this.b = str;
            this.f60143c = str2;
            this.f60144d = str3;
            this.f60145e = thirdPartyAdsTrackerEventType;
            this.f60146f = response;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f60142a, this.b, this.f60143c, this.f60144d, this.f60145e, this.f60146f, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            e eVar = this.f60142a.b;
            Response response = this.f60146f;
            eVar.p(this.b, this.f60143c, this.f60144d, this.f60145e, response.isSuccessful(), new Integer(response.code()));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdPartyAdsTrackerManager$fireAndTrack$1(d dVar, String str, String str2, String str3, ThirdPartyAdsTrackerEventType thirdPartyAdsTrackerEventType, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f60137c = dVar;
        this.f60138d = str;
        this.f60139e = str2;
        this.f60140f = str3;
        this.f60141g = thirdPartyAdsTrackerEventType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ThirdPartyAdsTrackerManager$fireAndTrack$1 thirdPartyAdsTrackerManager$fireAndTrack$1 = new ThirdPartyAdsTrackerManager$fireAndTrack$1(this.f60137c, this.f60138d, this.f60139e, this.f60140f, this.f60141g, dVar);
        thirdPartyAdsTrackerManager$fireAndTrack$1.b = obj;
        return thirdPartyAdsTrackerManager$fireAndTrack$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ThirdPartyAdsTrackerManager$fireAndTrack$1) create((Response) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Response response = (Response) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60136a;
        if (i2 == 0) {
            l.b(obj);
            z zVarW2 = f.b().w2();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f60137c, this.f60138d, this.f60139e, this.f60140f, this.f60141g, response, null);
            this.b = null;
            this.f60136a = 1;
            if (n.D(zVarW2, anonymousClass1, this) == coroutineSingletons) {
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
