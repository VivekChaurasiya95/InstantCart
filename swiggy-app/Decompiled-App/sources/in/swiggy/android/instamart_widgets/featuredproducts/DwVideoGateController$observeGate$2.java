package in.swiggy.android.instamart_widgets.featuredproducts;

import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart_widgets.featuredproducts.DwVideoGateController$observeGate$2", f = "DwVideoGateController.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DwVideoGateController$observeGate$2 extends SuspendLambda implements Function2<Integer, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ int f54530a;
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DwVideoGateController$observeGate$2(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DwVideoGateController$observeGate$2 dwVideoGateController$observeGate$2 = new DwVideoGateController$observeGate$2(this.b, dVar);
        dwVideoGateController$observeGate$2.f54530a = ((Number) obj).intValue();
        return dwVideoGateController$observeGate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DwVideoGateController$observeGate$2) create(Integer.valueOf(((Number) obj).intValue()), (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.mxn.feature.dynamicwidget.e eVarZ;
        int i2 = this.f54530a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        d dVar = this.b;
        dVar.getClass();
        try {
            if (dVar.o) {
                if (i2 == 0 && dVar.f54547l == 100 && (eVarZ = dVar.f54540e.b.z()) != null) {
                    try {
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = eVarZ.C0;
                        if (hVar == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        long jQ0 = hVar.f58803a.q0();
                        if (jQ0 > 0) {
                            hVar.f58805d.f25837a = jQ0;
                        }
                    } catch (Throwable th) {
                        w.i("FPDwVideo", "DW capture resume position failed", th);
                    }
                }
                dVar.f54547l = i2 > 0 ? 100 : 0;
                dVar.a(null);
            } else {
                dVar.f54547l = i2 > 0 ? 100 : 0;
            }
        } catch (Throwable th2) {
            w.i("FPDwVideo", "DW gate play-signal change failed", th2);
        }
        return Unit.f87273a;
    }
}
