package in.swiggy.android.discovery.usecases;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.e f42767a;
    public final in.swiggy.koordinates.compass.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f42768c;

    public a2(in.swiggy.android.instamart.repository.e eVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.instamart.repository.k kVar) {
        eVar.getClass();
        bVar.getClass();
        kVar.getClass();
        this.f42767a = eVar;
        this.b = bVar;
        this.f42768c = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(a2 a2Var, String str, ContinuationImpl continuationImpl) {
        UpdateClusterWidgetUseCase$fetchUpdateState$1 updateClusterWidgetUseCase$fetchUpdateState$1;
        if (continuationImpl instanceof UpdateClusterWidgetUseCase$fetchUpdateState$1) {
            updateClusterWidgetUseCase$fetchUpdateState$1 = (UpdateClusterWidgetUseCase$fetchUpdateState$1) continuationImpl;
            int i2 = updateClusterWidgetUseCase$fetchUpdateState$1.f42758d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                updateClusterWidgetUseCase$fetchUpdateState$1.f42758d = i2 - Integer.MIN_VALUE;
            } else {
                updateClusterWidgetUseCase$fetchUpdateState$1 = new UpdateClusterWidgetUseCase$fetchUpdateState$1(a2Var, continuationImpl);
            }
        } else {
            updateClusterWidgetUseCase$fetchUpdateState$1 = new UpdateClusterWidgetUseCase$fetchUpdateState$1(a2Var, continuationImpl);
        }
        Object objK = updateClusterWidgetUseCase$fetchUpdateState$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = updateClusterWidgetUseCase$fetchUpdateState$1.f42758d;
        in.swiggy.android.viewmodelfactoryutils.model.a aVar = in.swiggy.android.viewmodelfactoryutils.model.a.f68442a;
        try {
            if (i3 == 0) {
                kotlin.l.b(objK);
                kotlinx.coroutines.flow.n nVarE = a2Var.f42767a.e(str, null, null, a2Var.f42768c.c());
                updateClusterWidgetUseCase$fetchUpdateState$1.f42756a = str;
                updateClusterWidgetUseCase$fetchUpdateState$1.f42758d = 1;
                objK = kotlinx.coroutines.flow.i.k(nVarE, updateClusterWidgetUseCase$fetchUpdateState$1);
                if (objK == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = updateClusterWidgetUseCase$fetchUpdateState$1.f42756a;
                kotlin.l.b(objK);
            }
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objK;
            if (fVar instanceof in.swiggy.android.tejas.h) {
                List listI = ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c()).i();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listI) {
                    if (obj instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) {
                        arrayList.add(obj);
                    }
                }
                in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) CollectionsKt.firstOrNull(arrayList);
                if (bVar != null) {
                    return new in.swiggy.android.viewmodelfactoryutils.model.b(bVar);
                }
            }
            return aVar;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            in.swiggy.android.commons.utils.w.h(defpackage.w.k("Failed to fetch cluster widget for endpoint: ", str), e3.toString());
            return aVar;
        }
    }

    public final void b(kotlinx.coroutines.d0 d0Var, String str, Function1 function1) {
        d0Var.getClass();
        kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
        kotlinx.coroutines.n.w(d0Var, kotlinx.coroutines.scheduling.d.f88225a, null, new UpdateClusterWidgetUseCase$getUpdatedClusterWidget$2(this, str, function1, null), 2);
    }
}
