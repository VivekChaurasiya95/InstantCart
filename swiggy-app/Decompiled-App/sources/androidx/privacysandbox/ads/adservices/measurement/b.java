package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.core.os.k;
import androidx.core.view.d2;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends in.swiggy.android.widget.list.unserviceable.restaurant.di.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MeasurementManager f11308c;

    public b(Context context) {
        context.getClass();
        Object systemService = context.getSystemService((Class<Object>) d2.c());
        systemService.getClass();
        MeasurementManager measurementManagerA = d2.a(systemService);
        measurementManagerA.getClass();
        this.f11308c = measurementManagerA;
    }

    public Object V(@NotNull a aVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        new m(1, kotlin.coroutines.intrinsics.a.c(dVar)).t();
        new DeletionRequest.Builder();
        throw null;
    }

    public Object W(@NotNull kotlin.coroutines.d<? super Integer> dVar) {
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        this.f11308c.getMeasurementApiStatus(new androidx.arch.core.executor.a(1), k.a(mVar));
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }

    public Object X(@NotNull Uri uri, InputEvent inputEvent, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        this.f11308c.registerSource(uri, inputEvent, new androidx.arch.core.executor.a(1), k.a(mVar));
        Object objS = mVar.s();
        return objS == CoroutineSingletons.COROUTINE_SUSPENDED ? objS : Unit.f87273a;
    }

    public Object Y(@NotNull Uri uri, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        this.f11308c.registerTrigger(uri, new androidx.arch.core.executor.a(1), k.a(mVar));
        Object objS = mVar.s();
        return objS == CoroutineSingletons.COROUTINE_SUSPENDED ? objS : Unit.f87273a;
    }

    public Object Z(@NotNull c cVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        new m(1, kotlin.coroutines.intrinsics.a.c(dVar)).t();
        throw null;
    }

    public Object a0(@NotNull d dVar, @NotNull kotlin.coroutines.d<? super Unit> dVar2) {
        new m(1, kotlin.coroutines.intrinsics.a.c(dVar2)).t();
        throw null;
    }
}
