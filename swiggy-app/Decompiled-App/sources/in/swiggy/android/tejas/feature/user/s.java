package in.swiggy.android.tejas.feature.user;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class s implements kotlinx.coroutines.flow.h {
    final /* synthetic */ kotlinx.coroutines.flow.h $this_unsafeFlow;

    public s(kotlinx.coroutines.flow.h hVar) {
        this.$this_unsafeFlow = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        UserDeleteUseCase$execute$$inlined$map$1$2$1 userDeleteUseCase$execute$$inlined$map$1$2$1;
        if (dVar instanceof UserDeleteUseCase$execute$$inlined$map$1$2$1) {
            userDeleteUseCase$execute$$inlined$map$1$2$1 = (UserDeleteUseCase$execute$$inlined$map$1$2$1) dVar;
            int i2 = userDeleteUseCase$execute$$inlined$map$1$2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                userDeleteUseCase$execute$$inlined$map$1$2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                userDeleteUseCase$execute$$inlined$map$1$2$1 = new UserDeleteUseCase$execute$$inlined$map$1$2$1(this, dVar);
            }
        } else {
            userDeleteUseCase$execute$$inlined$map$1$2$1 = new UserDeleteUseCase$execute$$inlined$map$1$2$1(this, dVar);
        }
        Object obj2 = userDeleteUseCase$execute$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = userDeleteUseCase$execute$$inlined$map$1$2$1.label;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            kotlinx.coroutines.flow.h hVar = this.$this_unsafeFlow;
            in.swiggy.android.tejas.r.INSTANCE.getClass();
            in.swiggy.android.tejas.f fVarG = in.swiggy.android.tejas.r.g((Response) obj);
            userDeleteUseCase$execute$$inlined$map$1$2$1.L$0 = null;
            userDeleteUseCase$execute$$inlined$map$1$2$1.L$1 = null;
            userDeleteUseCase$execute$$inlined$map$1$2$1.L$2 = null;
            userDeleteUseCase$execute$$inlined$map$1$2$1.L$3 = null;
            userDeleteUseCase$execute$$inlined$map$1$2$1.I$0 = 0;
            userDeleteUseCase$execute$$inlined$map$1$2$1.label = 1;
            if (hVar.emit(fVarG, userDeleteUseCase$execute$$inlined$map$1$2$1) == coroutineSingletons) {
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
