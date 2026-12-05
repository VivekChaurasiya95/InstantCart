package in.swiggy.android.services.devicedetails;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.p;
import defpackage.e;
import in.swiggy.swiggylytics.core.utils.IOUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlinx.coroutines.n;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f64373a = new a();

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(in.swiggy.android.tejas.feature.dataplatform.b bVar, SharedPreferences sharedPreferences, Context context, in.swiggy.android.commons.utils.contextservice.c cVar, ContinuationImpl continuationImpl) {
        DeviceDetailCommonTaskExecutor$executeCommonTasks$1 deviceDetailCommonTaskExecutor$executeCommonTasks$1;
        if (continuationImpl instanceof DeviceDetailCommonTaskExecutor$executeCommonTasks$1) {
            deviceDetailCommonTaskExecutor$executeCommonTasks$1 = (DeviceDetailCommonTaskExecutor$executeCommonTasks$1) continuationImpl;
            int i2 = deviceDetailCommonTaskExecutor$executeCommonTasks$1.f64354c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                deviceDetailCommonTaskExecutor$executeCommonTasks$1.f64354c = i2 - Integer.MIN_VALUE;
            } else {
                deviceDetailCommonTaskExecutor$executeCommonTasks$1 = new DeviceDetailCommonTaskExecutor$executeCommonTasks$1(this, continuationImpl);
            }
        } else {
            deviceDetailCommonTaskExecutor$executeCommonTasks$1 = new DeviceDetailCommonTaskExecutor$executeCommonTasks$1(this, continuationImpl);
        }
        DeviceDetailCommonTaskExecutor$executeCommonTasks$1 deviceDetailCommonTaskExecutor$executeCommonTasks$2 = deviceDetailCommonTaskExecutor$executeCommonTasks$1;
        Object obj = deviceDetailCommonTaskExecutor$executeCommonTasks$2.f64353a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = deviceDetailCommonTaskExecutor$executeCommonTasks$2.f64354c;
        if (i3 == 0) {
            l.b(obj);
            context.getClass();
            ArrayList arrayList = (ArrayList) m.t().b(IOUtils.a(context, "device_detail_event", null), new DeviceDetailCommonTaskExecutor$readExistingDeviceDetailsEvent$type$1().getType());
            if (arrayList != null) {
                deviceDetailCommonTaskExecutor$executeCommonTasks$2.f64354c = 1;
                if (f64373a.b(arrayList, cVar, bVar, sharedPreferences, 0L, 1, deviceDetailCommonTaskExecutor$executeCommonTasks$2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return p.b();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d3, code lost:
    
        if (in.swiggy.android.services.devicedetails.a.f64373a.b(r12, r8, r6, r10, (long) (java.lang.Math.pow(2.0d, r11) * 1000.0d), r11 + 1, r4) == r5) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.tejas.feature.dataplatform.b bVar, SharedPreferences sharedPreferences, long j2, int i2, ContinuationImpl continuationImpl) {
        DeviceDetailCommonTaskExecutor$makeApiCallWithRetry$1 deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1;
        in.swiggy.android.tejas.feature.dataplatform.b bVar2;
        SharedPreferences sharedPreferences2;
        int i3;
        List list2;
        int i4;
        in.swiggy.android.commons.utils.contextservice.c cVar2;
        long j3 = j2;
        if (continuationImpl instanceof DeviceDetailCommonTaskExecutor$makeApiCallWithRetry$1) {
            deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1 = (DeviceDetailCommonTaskExecutor$makeApiCallWithRetry$1) continuationImpl;
            int i5 = deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64363j;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64363j = i5 - Integer.MIN_VALUE;
            } else {
                deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1 = new DeviceDetailCommonTaskExecutor$makeApiCallWithRetry$1(this, continuationImpl);
            }
        } else {
            deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1 = new DeviceDetailCommonTaskExecutor$makeApiCallWithRetry$1(this, continuationImpl);
        }
        Object obj = deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64361h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64363j;
        if (i6 != 0) {
            if (i6 == 1) {
                i4 = deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64360g;
                int i7 = deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64359f;
                long j4 = deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64358e;
                SharedPreferences sharedPreferences3 = deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64357d;
                bVar2 = deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64356c;
                cVar2 = deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.b;
                list2 = deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64355a;
                l.b(obj);
                i3 = i7;
                sharedPreferences2 = sharedPreferences3;
                j3 = j4;
                if (i3 <= 3) {
                    if (((Response) bVar2.a(list2).a()).isSuccessful()) {
                        ((in.swiggy.android.commons.utils.contextservice.b) cVar2).p("device_detail_event", null);
                    } else {
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64355a = null;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.b = null;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64356c = null;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64357d = null;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64358e = j3;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64359f = i3;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64360g = i4;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64363j = 2;
                    }
                }
            } else {
                if (i6 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                List list3 = deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64355a;
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        if ((list instanceof List ? list : null) != null) {
            deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64355a = list;
            deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.b = cVar;
            bVar2 = bVar;
            deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64356c = bVar2;
            sharedPreferences2 = sharedPreferences;
            deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64357d = sharedPreferences2;
            deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64358e = j3;
            i3 = i2;
            deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64359f = i3;
            deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64360g = 0;
            deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64363j = 1;
            if (n.l(j3, deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1) != coroutineSingletons) {
                list2 = list;
                i4 = 0;
                cVar2 = cVar;
                if (i3 <= 3) {
                    if (((Response) bVar2.a(list2).a()).isSuccessful()) {
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64355a = null;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.b = null;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64356c = null;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64357d = null;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64358e = j3;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64359f = i3;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64360g = i4;
                        deviceDetailCommonTaskExecutor$makeApiCallWithRetry$1.f64363j = 2;
                    } else {
                        ((in.swiggy.android.commons.utils.contextservice.b) cVar2).p("device_detail_event", null);
                    }
                }
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
    }
}
