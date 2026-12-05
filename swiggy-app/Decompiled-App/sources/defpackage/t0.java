package defpackage;

import com.google.android.gms.internal.location.zzce;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.e;
import com.google.android.gms.tasks.Task;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes4.dex */
@c(c = "com.bureau.devicefingerprint.datacollectors.TestLocationInfoProvider$isLocationEnabledViaPlayServices$2$result$1", f = "TestLocationInfoProvider.kt", l = {178}, m = "invokeSuspend")
public final class t0 extends SuspendLambda implements Function2<d0, d<? super e>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f91094a;
    public final /* synthetic */ zzce b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.bumptech.glide.load.resource.transcode.c f91095c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(zzce zzceVar, com.bumptech.glide.load.resource.transcode.c cVar, d dVar) {
        super(2, dVar);
        this.b = zzceVar;
        this.f91095c = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new t0(this.b, this.f91095c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((t0) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f91094a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        Task taskCheckLocationSettings = this.b.checkLocationSettings(new LocationSettingsRequest(this.f91095c.f15489a, false, false));
        taskCheckLocationSettings.getClass();
        this.f91094a = 1;
        Object objB = s.b(taskCheckLocationSettings, this);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }
}
