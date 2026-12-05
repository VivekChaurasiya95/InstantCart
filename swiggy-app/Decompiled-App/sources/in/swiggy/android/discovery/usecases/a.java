package in.swiggy.android.discovery.usecases;

import android.graphics.drawable.Drawable;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.dls.imageloading.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f42764a;
    public final Object b;

    public a(in.swiggy.android.tejas.im.activatePass.h hVar, in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        this.f42764a = hVar;
        this.b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(String str, List list, String str2, ContinuationImpl continuationImpl) {
        ActivatePassUseCase$invoke$1 activatePassUseCase$invoke$1;
        if (continuationImpl instanceof ActivatePassUseCase$invoke$1) {
            activatePassUseCase$invoke$1 = (ActivatePassUseCase$invoke$1) continuationImpl;
            int i2 = activatePassUseCase$invoke$1.f42626c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                activatePassUseCase$invoke$1.f42626c = i2 - Integer.MIN_VALUE;
            } else {
                activatePassUseCase$invoke$1 = new ActivatePassUseCase$invoke$1(this, continuationImpl);
            }
        } else {
            activatePassUseCase$invoke$1 = new ActivatePassUseCase$invoke$1(this, continuationImpl);
        }
        Object objK = activatePassUseCase$invoke$1.f42625a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = activatePassUseCase$invoke$1.f42626c;
        try {
            if (i3 == 0) {
                kotlin.l.b(objK);
                in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) this.b)).f85010f.getValue()).f84864a;
                in.swiggy.android.tejas.im.activatePass.a aVar = in.swiggy.android.tejas.im.activatePass.a.INSTANCE;
                double d2 = eVar.f85061a;
                double d3 = eVar.b;
                aVar.getClass();
                kotlinx.coroutines.flow.n nVarB = ((in.swiggy.android.tejas.im.activatePass.h) this.f42764a).b(in.swiggy.android.tejas.im.activatePass.a.a(str, list, d2, d3), str2);
                activatePassUseCase$invoke$1.f42626c = 1;
                objK = kotlinx.coroutines.flow.i.k(nVarB, activatePassUseCase$invoke$1);
                if (objK == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objK);
            }
            return (in.swiggy.android.tejas.f) objK;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            return new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.r(e3.getMessage(), e3), null, e3.getMessage(), 14);
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        y.R3((y) this.f42764a, (in.swiggy.android.tejas.feature.home.model.o) this.b, drawable);
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        y.R3((y) this.f42764a, (in.swiggy.android.tejas.feature.home.model.o) this.b, null);
    }

    public a(y yVar, in.swiggy.android.tejas.feature.home.model.o oVar) {
        this.f42764a = yVar;
        this.b = oVar;
    }
}
