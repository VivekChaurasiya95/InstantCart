package in.swiggy.android.mvvm.viewmodels.nux;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.tejas.oldapi.network.responses.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.nux.PreLaunchViewModel$makeApiCall$2", f = "PreLaunchViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/w;", "response", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class PreLaunchViewModel$makeApiCall$2 extends SuspendLambda implements Function2<f, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f58147a;
    public final /* synthetic */ b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreLaunchViewModel$makeApiCall$2(b bVar, d dVar) {
        super(2, dVar);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        PreLaunchViewModel$makeApiCall$2 preLaunchViewModel$makeApiCall$2 = new PreLaunchViewModel$makeApiCall$2(this.b, dVar);
        preLaunchViewModel$makeApiCall$2.f58147a = obj;
        return preLaunchViewModel$makeApiCall$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PreLaunchViewModel$makeApiCall$2) create((f) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        f fVar = (f) this.f58147a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        b bVar = this.b;
        Function0 function0 = bVar.f58158e;
        MutableLiveData mutableLiveData = bVar.y;
        if (fVar instanceof h) {
            in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((h) fVar).c();
            w wVar = (w) aVar.getData();
            if (wVar != null) {
                n.w(ViewModelKt.getViewModelScope(bVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new PreLaunchViewModel$handleSuccess$lambda$0$$inlined$ioScope$1(null, bVar, aVar, wVar), 2);
            }
            mutableLiveData.postValue(in.swiggy.android.tejas.feature.launch.prelaunch.a.c.INSTANCE);
            in.swiggy.android.eventMigration.b bVar2 = bVar.f58166m;
            if (bVar2 == null) {
                Intrinsics.l("eventPauseResumeUseCase");
                throw null;
            }
            bVar2.a(true);
            function0.invoke();
        } else {
            if (!(fVar instanceof g)) {
                p.j();
                return null;
            }
            mutableLiveData.postValue(in.swiggy.android.tejas.feature.launch.prelaunch.a.C0114a.INSTANCE);
            function0.invoke();
        }
        return Unit.f87273a;
    }
}
