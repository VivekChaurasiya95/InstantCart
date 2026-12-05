package in.swiggy.android.tejas.im.feature;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements kotlinx.coroutines.flow.h {
    final /* synthetic */ kotlinx.coroutines.flow.h $this_unsafeFlow;

    public c(kotlinx.coroutines.flow.h hVar) {
        this.$this_unsafeFlow = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        InstamartManager$clearInstamartCart$$inlined$map$1$2$1 instamartManager$clearInstamartCart$$inlined$map$1$2$1;
        Object iVar;
        if (dVar instanceof InstamartManager$clearInstamartCart$$inlined$map$1$2$1) {
            instamartManager$clearInstamartCart$$inlined$map$1$2$1 = (InstamartManager$clearInstamartCart$$inlined$map$1$2$1) dVar;
            int i2 = instamartManager$clearInstamartCart$$inlined$map$1$2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartManager$clearInstamartCart$$inlined$map$1$2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                instamartManager$clearInstamartCart$$inlined$map$1$2$1 = new InstamartManager$clearInstamartCart$$inlined$map$1$2$1(this, dVar);
            }
        } else {
            instamartManager$clearInstamartCart$$inlined$map$1$2$1 = new InstamartManager$clearInstamartCart$$inlined$map$1$2$1(this, dVar);
        }
        Object obj2 = instamartManager$clearInstamartCart$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartManager$clearInstamartCart$$inlined$map$1$2$1.label;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            kotlinx.coroutines.flow.h hVar = this.$this_unsafeFlow;
            in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((Response) obj).body();
            if (aVar != null) {
                Integer statusCode = aVar.getStatusCode();
                if (statusCode != null && statusCode.intValue() == 0) {
                    h.Companion.getClass();
                    iVar = new j(aVar);
                } else {
                    h.a aVar2 = h.Companion;
                    in.swiggy.android.tejas.commons.error.g gVar = new in.swiggy.android.tejas.commons.error.g(7, null, null, null);
                    aVar2.getClass();
                    iVar = new i(gVar);
                }
            } else {
                h.a aVar3 = h.Companion;
                in.swiggy.android.tejas.commons.error.g gVar2 = new in.swiggy.android.tejas.commons.error.g(7, null, null, null);
                aVar3.getClass();
                iVar = new i(gVar2);
            }
            instamartManager$clearInstamartCart$$inlined$map$1$2$1.L$0 = null;
            instamartManager$clearInstamartCart$$inlined$map$1$2$1.L$1 = null;
            instamartManager$clearInstamartCart$$inlined$map$1$2$1.L$2 = null;
            instamartManager$clearInstamartCart$$inlined$map$1$2$1.L$3 = null;
            instamartManager$clearInstamartCart$$inlined$map$1$2$1.I$0 = 0;
            instamartManager$clearInstamartCart$$inlined$map$1$2$1.label = 1;
            if (hVar.emit(iVar, instamartManager$clearInstamartCart$$inlined$map$1$2$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj2);
        }
        return Unit.f87273a;
    }
}
