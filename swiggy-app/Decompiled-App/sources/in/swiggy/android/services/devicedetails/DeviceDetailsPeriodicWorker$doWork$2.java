package in.swiggy.android.services.devicedetails;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.p;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.devicedetails.DeviceDetailsPeriodicWorker$doWork$2", f = "DeviceDetailsPeriodicWorker.kt", l = {30}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroidx/work/p;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroidx/work/p;"}, k = 3, mv = {2, 2, 0})
final class DeviceDetailsPeriodicWorker$doWork$2 extends SuspendLambda implements Function2<d0, d<? super p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64368a;
    public final /* synthetic */ DeviceDetailsPeriodicWorker b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceDetailsPeriodicWorker$doWork$2(DeviceDetailsPeriodicWorker deviceDetailsPeriodicWorker, d dVar) {
        super(2, dVar);
        this.b = deviceDetailsPeriodicWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new DeviceDetailsPeriodicWorker$doWork$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceDetailsPeriodicWorker$doWork$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64368a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        DeviceDetailsPeriodicWorker deviceDetailsPeriodicWorker = this.b;
        in.swiggy.android.tejas.feature.dataplatform.b bVar = deviceDetailsPeriodicWorker.f64365g;
        SharedPreferences sharedPreferences = deviceDetailsPeriodicWorker.f64366h;
        Context applicationContext = deviceDetailsPeriodicWorker.getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.commons.utils.contextservice.c cVar = deviceDetailsPeriodicWorker.f64367i;
        this.f64368a = 1;
        Object objA = a.f64373a.a(bVar, sharedPreferences, applicationContext, cVar, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
