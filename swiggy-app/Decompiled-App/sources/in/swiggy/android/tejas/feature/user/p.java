package in.swiggy.android.tejas.feature.user;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements kotlinx.coroutines.flow.h {
    final /* synthetic */ kotlinx.coroutines.flow.h $this_unsafeFlow;

    public p(kotlinx.coroutines.flow.h hVar) {
        this.$this_unsafeFlow = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        UserDeleteCheckUseCase$execute$$inlined$map$1$2$1 userDeleteCheckUseCase$execute$$inlined$map$1$2$1;
        if (dVar instanceof UserDeleteCheckUseCase$execute$$inlined$map$1$2$1) {
            userDeleteCheckUseCase$execute$$inlined$map$1$2$1 = (UserDeleteCheckUseCase$execute$$inlined$map$1$2$1) dVar;
            int i2 = userDeleteCheckUseCase$execute$$inlined$map$1$2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                userDeleteCheckUseCase$execute$$inlined$map$1$2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                userDeleteCheckUseCase$execute$$inlined$map$1$2$1 = new UserDeleteCheckUseCase$execute$$inlined$map$1$2$1(this, dVar);
            }
        } else {
            userDeleteCheckUseCase$execute$$inlined$map$1$2$1 = new UserDeleteCheckUseCase$execute$$inlined$map$1$2$1(this, dVar);
        }
        Object obj2 = userDeleteCheckUseCase$execute$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = userDeleteCheckUseCase$execute$$inlined$map$1$2$1.label;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            kotlinx.coroutines.flow.h hVar = this.$this_unsafeFlow;
            in.swiggy.android.tejas.r.INSTANCE.getClass();
            in.swiggy.android.tejas.f fVarG = in.swiggy.android.tejas.r.g((Response) obj);
            userDeleteCheckUseCase$execute$$inlined$map$1$2$1.L$0 = null;
            userDeleteCheckUseCase$execute$$inlined$map$1$2$1.L$1 = null;
            userDeleteCheckUseCase$execute$$inlined$map$1$2$1.L$2 = null;
            userDeleteCheckUseCase$execute$$inlined$map$1$2$1.L$3 = null;
            userDeleteCheckUseCase$execute$$inlined$map$1$2$1.I$0 = 0;
            userDeleteCheckUseCase$execute$$inlined$map$1$2$1.label = 1;
            if (hVar.emit(fVarG, userDeleteCheckUseCase$execute$$inlined$map$1$2$1) == coroutineSingletons) {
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
