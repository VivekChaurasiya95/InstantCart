package in.swiggy.android.widget.dynamic.widget.compose.factory;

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

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.factory.DWThirdPartyAdsTracker$fireAndTrack$1", f = "DWThirdPartyAdsTracker.kt", l = {61}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lretrofit2/Response;", "Ljava/lang/Void;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DWThirdPartyAdsTracker$fireAndTrack$1 extends SuspendLambda implements Function2<Response<Void>, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f71124a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f71125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f71126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f71127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f71128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f71129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f71130h;

    /* JADX INFO: renamed from: in.swiggy.android.widget.dynamic.widget.compose.factory.DWThirdPartyAdsTracker$fireAndTrack$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.factory.DWThirdPartyAdsTracker$fireAndTrack$1$1", f = "DWThirdPartyAdsTracker.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f71131a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f71132c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f71133d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f71134e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Response f71135f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f71136g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b bVar, String str, String str2, String str3, String str4, Response response, boolean z, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f71131a = bVar;
            this.b = str;
            this.f71132c = str2;
            this.f71133d = str3;
            this.f71134e = str4;
            this.f71135f = response;
            this.f71136g = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f71131a, this.b, this.f71132c, this.f71133d, this.f71134e, this.f71135f, this.f71136g, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            Response response = this.f71135f;
            b.a(this.f71131a, this.b, this.f71132c, this.f71133d, this.f71134e, response.isSuccessful(), new Integer(response.code()), this.f71136g);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DWThirdPartyAdsTracker$fireAndTrack$1(b bVar, String str, String str2, String str3, String str4, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f71125c = bVar;
        this.f71126d = str;
        this.f71127e = str2;
        this.f71128f = str3;
        this.f71129g = str4;
        this.f71130h = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DWThirdPartyAdsTracker$fireAndTrack$1 dWThirdPartyAdsTracker$fireAndTrack$1 = new DWThirdPartyAdsTracker$fireAndTrack$1(this.f71125c, this.f71126d, this.f71127e, this.f71128f, this.f71129g, this.f71130h, dVar);
        dWThirdPartyAdsTracker$fireAndTrack$1.b = obj;
        return dWThirdPartyAdsTracker$fireAndTrack$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DWThirdPartyAdsTracker$fireAndTrack$1) create((Response) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Response response = (Response) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f71124a;
        if (i2 == 0) {
            l.b(obj);
            z zVarW2 = in.swiggy.android.commons.utils.f.b().w2();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f71125c, this.f71126d, this.f71127e, this.f71128f, this.f71129g, response, this.f71130h, null);
            this.b = null;
            this.f71124a = 1;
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
