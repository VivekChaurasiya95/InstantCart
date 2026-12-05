package in.swiggy.android.feature.inAppUpi;

import in.swiggy.android.commons.exceptions.SwiggyInternalErrorException;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlin.reflect.k;
import kotlin.time.DurationUnit;
import kotlin.time.f;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.inAppUpi.InAppUPIManager$saveGstResponseHandling$3", f = "InAppUPIManager.kt", l = {121}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/b;", "", "cause", "", "attempt", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;J)Z"}, k = 3, mv = {2, 2, 0})
final class InAppUPIManager$saveGstResponseHandling$3 extends SuspendLambda implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49191a;
    public /* synthetic */ Throwable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f49192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f49193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.properties.b f49194e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppUPIManager$saveGstResponseHandling$3(e eVar, kotlin.properties.b bVar, kotlin.coroutines.d dVar) {
        super(4, dVar);
        this.f49193d = eVar;
        this.f49194e = bVar;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj3).longValue();
        InAppUPIManager$saveGstResponseHandling$3 inAppUPIManager$saveGstResponseHandling$3 = new InAppUPIManager$saveGstResponseHandling$3(this.f49193d, this.f49194e, (kotlin.coroutines.d) obj4);
        inAppUPIManager$saveGstResponseHandling$3.b = (Throwable) obj2;
        inAppUPIManager$saveGstResponseHandling$3.f49192c = jLongValue;
        return inAppUPIManager$saveGstResponseHandling$3.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = this.b;
        long j2 = this.f49192c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49191a;
        if (i2 == 0) {
            l.b(obj);
            if (th instanceof SwiggyInternalErrorException) {
                String string = this.f49193d.c().getString("android_in_app_upi_api_retry_count", LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
                if (j2 < (string != null ? Integer.parseInt(string) : Integer.parseInt(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT))) {
                    kotlin.time.e eVar = f.b;
                    long jI0 = com.google.android.play.core.appupdate.b.I0(Math.pow(2.0d, (int) (1 + j2)), DurationUnit.SECONDS);
                    k[] kVarArr = e.f49200j;
                    k kVar = kVarArr[0];
                    f fVar = new f(jI0);
                    kotlin.properties.b bVar = this.f49194e;
                    bVar.a(null, kVar, fVar);
                    long j3 = ((f) bVar.getValue(null, kVarArr[0])).f87579a;
                    this.b = null;
                    this.f49192c = j2;
                    this.f49191a = 1;
                    if (n.m(j3, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return Boolean.FALSE;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        return Boolean.TRUE;
    }
}
