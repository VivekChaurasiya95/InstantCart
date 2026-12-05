package in.swiggy.android.tejas.feature.crosspollination.usecase;

import defpackage.e;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.l;
import kotlinx.coroutines.flow.h;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements h {
    final /* synthetic */ h $this_unsafeFlow;

    public a(h hVar) {
        this.$this_unsafeFlow = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, d dVar) throws Exception {
        UpdateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1 updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1;
        in.swiggy.android.tejas.commons.api.models.b bVar;
        Integer statusCode;
        if (dVar instanceof UpdateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1) {
            updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1 = (UpdateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1) dVar;
            int i2 = updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1 = new UpdateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1(this, dVar);
            }
        } else {
            updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1 = new UpdateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1(this, dVar);
        }
        Object obj2 = updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1.label;
        if (i3 == 0) {
            l.b(obj2);
            h hVar = this.$this_unsafeFlow;
            Response response = (Response) obj;
            if (!response.isSuccessful() || (bVar = (in.swiggy.android.tejas.commons.api.models.b) response.body()) == null || (statusCode = bVar.getStatusCode()) == null || statusCode.intValue() != 0) {
                in.swiggy.android.tejas.commons.api.models.b bVar2 = (in.swiggy.android.tejas.commons.api.models.b) response.body();
                throw new Exception(bVar2 != null ? bVar2.getStatusMessage() : null);
            }
            Unit unit = Unit.f87273a;
            updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1.L$0 = null;
            updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1.L$1 = null;
            updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1.L$2 = null;
            updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1.L$3 = null;
            updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1.I$0 = 0;
            updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1.label = 1;
            if (hVar.emit(unit, updateEngagementUseCase$execute$lambda$0$$inlined$map$1$2$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj2);
        }
        return Unit.f87273a;
    }
}
