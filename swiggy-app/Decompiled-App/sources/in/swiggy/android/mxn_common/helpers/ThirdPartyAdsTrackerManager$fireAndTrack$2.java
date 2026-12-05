package in.swiggy.android.mxn_common.helpers;

import defpackage.e;
import in.swiggy.android.commons.exceptions.HttpConnectionErrorException;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.commons.utils.w;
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

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn_common.helpers.ThirdPartyAdsTrackerManager$fireAndTrack$2", f = "ThirdPartyAdsTrackerManager.kt", l = {SkeinParameters.PARAM_TYPE_OUTPUT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lretrofit2/Response;", "Ljava/lang/Void;", "", "throwable", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class ThirdPartyAdsTrackerManager$fireAndTrack$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60147a;
    public /* synthetic */ Throwable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f60148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f60149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f60150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f60151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ThirdPartyAdsTrackerEventType f60152g;

    /* JADX INFO: renamed from: in.swiggy.android.mxn_common.helpers.ThirdPartyAdsTrackerManager$fireAndTrack$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn_common.helpers.ThirdPartyAdsTrackerManager$fireAndTrack$2$1", f = "ThirdPartyAdsTrackerManager.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f60153a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f60154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f60155d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ThirdPartyAdsTrackerEventType f60156e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f60157f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Integer f60158g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(d dVar, String str, String str2, String str3, ThirdPartyAdsTrackerEventType thirdPartyAdsTrackerEventType, boolean z, Integer num, kotlin.coroutines.d dVar2) {
            super(2, dVar2);
            this.f60153a = dVar;
            this.b = str;
            this.f60154c = str2;
            this.f60155d = str3;
            this.f60156e = thirdPartyAdsTrackerEventType;
            this.f60157f = z;
            this.f60158g = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f60153a, this.b, this.f60154c, this.f60155d, this.f60156e, this.f60157f, this.f60158g, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.f60153a.b.p(this.b, this.f60154c, this.f60155d, this.f60156e, this.f60157f, this.f60158g);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdPartyAdsTrackerManager$fireAndTrack$2(d dVar, String str, String str2, String str3, ThirdPartyAdsTrackerEventType thirdPartyAdsTrackerEventType, kotlin.coroutines.d dVar2) {
        super(3, dVar2);
        this.f60148c = dVar;
        this.f60149d = str;
        this.f60150e = str2;
        this.f60151f = str3;
        this.f60152g = thirdPartyAdsTrackerEventType;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = this.f60151f;
        ThirdPartyAdsTrackerEventType thirdPartyAdsTrackerEventType = this.f60152g;
        ThirdPartyAdsTrackerManager$fireAndTrack$2 thirdPartyAdsTrackerManager$fireAndTrack$2 = new ThirdPartyAdsTrackerManager$fireAndTrack$2(this.f60148c, this.f60149d, this.f60150e, str, thirdPartyAdsTrackerEventType, (kotlin.coroutines.d) obj3);
        thirdPartyAdsTrackerManager$fireAndTrack$2.b = (Throwable) obj2;
        return thirdPartyAdsTrackerManager$fireAndTrack$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60147a;
        if (i2 == 0) {
            l.b(obj);
            w.l("ThirdPartyAdsTrackerManager", th);
            HttpConnectionErrorException httpConnectionErrorException = th instanceof HttpConnectionErrorException ? (HttpConnectionErrorException) th : null;
            Integer num = httpConnectionErrorException != null ? new Integer(httpConnectionErrorException.b) : null;
            boolean z = num != null && num.intValue() == 307;
            z zVarW2 = f.b().w2();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f60148c, this.f60149d, this.f60150e, this.f60151f, this.f60152g, z, num, null);
            this.b = null;
            this.f60147a = 1;
            if (n.D(zVarW2, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
