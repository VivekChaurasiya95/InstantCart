package in.swiggy.android.services.devicedetails;

import android.content.Context;
import android.os.Build;
import androidx.work.impl.model.z;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.swiggylytics.core.utils.IOUtils;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.devicedetails.DeviceDetailsCreator$createDeviceDetailsEvent$1", f = "DeviceDetailsCreator.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DeviceDetailsCreator$createDeviceDetailsEvent$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f64364a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceDetailsCreator$createDeviceDetailsEvent$1(b bVar, Context context, d dVar) {
        super(2, dVar);
        this.f64364a = bVar;
        this.b = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new DeviceDetailsCreator$createDeviceDetailsEvent$1(this.f64364a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceDetailsCreator$createDeviceDetailsEvent$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        b bVar = this.f64364a;
        long jA = in.swiggy.android.analytics.gtm.c.a(bVar.f64374a);
        in.swiggy.android.tejas.feature.dataplatform.model.c cVar = new in.swiggy.android.tejas.feature.dataplatform.model.c(jA, androidx.compose.ui.unit.a.g(), "swiggy_consumer", System.currentTimeMillis(), "1.0.0", "DpDeviceInfoEvent");
        in.swiggy.koordinates.compass.core.b bVar2 = bVar.f64375c;
        in.swiggy.android.commons.utils.contextservice.c cVar2 = bVar.f64376d;
        f fVar = (f) bVar.b;
        String strT = fVar.t();
        if (strT.length() == 0) {
            strT = "0";
        }
        String str = strT;
        String strValueOf = String.valueOf(((in.swiggy.android.dependencyconfig.d) bVar.f64377e).b());
        String strJ = fVar.J();
        in.swiggy.android.commons.utils.contextservice.b bVar3 = (in.swiggy.android.commons.utils.contextservice.b) cVar2;
        bVar3.u();
        String upperCase = Build.MANUFACTURER.toUpperCase();
        bVar3.u();
        String strS = z.s();
        bVar3.u();
        String strValueOf2 = String.valueOf(in.swiggy.android.feature.logout.a.I());
        in.swiggy.koordinates.compass.impl.c cVar3 = (in.swiggy.koordinates.compass.impl.c) bVar2;
        Double dValueOf = Double.valueOf(((j) cVar3.f85010f.getValue()).f84864a.f85061a);
        Double dValueOf2 = Double.valueOf(((j) cVar3.f85010f.getValue()).f84864a.b);
        String strD = bVar3.D();
        String str2 = Build.VERSION.RELEASE;
        str2.getClass();
        in.swiggy.android.tejas.feature.dataplatform.model.a aVar = new in.swiggy.android.tejas.feature.dataplatform.model.a(cVar, new c(strValueOf, strJ, upperCase, strS, strValueOf2, dValueOf, dValueOf2, strD, StringsKt.u0(str2).toString(), bVar.f64378f, bVar3.F(), jA, fVar.G(), str));
        ArrayList arrayList = (ArrayList) m.t().b(IOUtils.a(this.b, "device_detail_event", null), new DeviceDetailCommonTaskExecutor$readExistingDeviceDetailsEvent$type$1().getType());
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(aVar);
            ((in.swiggy.android.commons.utils.contextservice.b) cVar2).p("device_detail_event", m.t().c(arrayList2));
        } else {
            arrayList.add(aVar);
            ((in.swiggy.android.commons.utils.contextservice.b) cVar2).p("device_detail_event", m.t().c(arrayList));
        }
        return Unit.f87273a;
    }
}
