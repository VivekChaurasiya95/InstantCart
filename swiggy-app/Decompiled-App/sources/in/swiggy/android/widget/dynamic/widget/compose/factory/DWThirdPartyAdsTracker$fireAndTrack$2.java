package in.swiggy.android.widget.dynamic.widget.compose.factory;

import in.swiggy.android.commons.exceptions.HttpConnectionErrorException;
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

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.factory.DWThirdPartyAdsTracker$fireAndTrack$2", f = "DWThirdPartyAdsTracker.kt", l = {78}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lretrofit2/Response;", "Ljava/lang/Void;", "", "throwable", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
final class DWThirdPartyAdsTracker$fireAndTrack$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f71137a;
    public /* synthetic */ Throwable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f71138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f71139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f71140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f71141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f71142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f71143h;

    /* JADX INFO: renamed from: in.swiggy.android.widget.dynamic.widget.compose.factory.DWThirdPartyAdsTracker$fireAndTrack$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.factory.DWThirdPartyAdsTracker$fireAndTrack$2$1", f = "DWThirdPartyAdsTracker.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f71144a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f71145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f71146d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f71147e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f71148f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Integer f71149g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f71150h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b bVar, String str, String str2, String str3, String str4, boolean z, Integer num, boolean z2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f71144a = bVar;
            this.b = str;
            this.f71145c = str2;
            this.f71146d = str3;
            this.f71147e = str4;
            this.f71148f = z;
            this.f71149g = num;
            this.f71150h = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f71144a, this.b, this.f71145c, this.f71146d, this.f71147e, this.f71148f, this.f71149g, this.f71150h, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            b.a(this.f71144a, this.b, this.f71145c, this.f71146d, this.f71147e, this.f71148f, this.f71149g, this.f71150h);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DWThirdPartyAdsTracker$fireAndTrack$2(b bVar, String str, String str2, String str3, String str4, boolean z, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f71138c = bVar;
        this.f71139d = str;
        this.f71140e = str2;
        this.f71141f = str3;
        this.f71142g = str4;
        this.f71143h = z;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = this.f71142g;
        boolean z = this.f71143h;
        DWThirdPartyAdsTracker$fireAndTrack$2 dWThirdPartyAdsTracker$fireAndTrack$2 = new DWThirdPartyAdsTracker$fireAndTrack$2(this.f71138c, this.f71139d, this.f71140e, this.f71141f, str, z, (kotlin.coroutines.d) obj3);
        dWThirdPartyAdsTracker$fireAndTrack$2.b = (Throwable) obj2;
        return dWThirdPartyAdsTracker$fireAndTrack$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f71137a;
        if (i2 == 0) {
            l.b(obj);
            w.l("DWThirdPartyAdsTracker", th);
            HttpConnectionErrorException httpConnectionErrorException = th instanceof HttpConnectionErrorException ? (HttpConnectionErrorException) th : null;
            Integer num = httpConnectionErrorException != null ? new Integer(httpConnectionErrorException.b) : null;
            boolean z = num != null && num.intValue() == 307;
            z zVarW2 = in.swiggy.android.commons.utils.f.b().w2();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f71138c, this.f71139d, this.f71140e, this.f71141f, this.f71142g, z, num, this.f71143h, null);
            this.b = null;
            this.f71137a = 1;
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
