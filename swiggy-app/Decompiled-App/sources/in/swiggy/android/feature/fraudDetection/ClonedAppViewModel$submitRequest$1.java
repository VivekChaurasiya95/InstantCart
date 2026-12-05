package in.swiggy.android.feature.fraudDetection;

import androidx.lifecycle.MutableLiveData;
import com.swiggy.tns.duplix.v1.WhitelistClonedUserResponse;
import in.swiggy.android.composer.feature.appBlocking.data.ClonedAppScreenState;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.fraudDetection.ClonedAppViewModel$submitRequest$1", f = "ClonedAppViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lcom/swiggy/tns/duplix/v1/WhitelistClonedUserResponse;", "Lin/swiggy/android/tejas/feature/appBlocking/WhitelistResponse;", "response", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class ClonedAppViewModel$submitRequest$1 extends SuspendLambda implements Function2<f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48838a;
    public final /* synthetic */ e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClonedAppViewModel$submitRequest$1(e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ClonedAppViewModel$submitRequest$1 clonedAppViewModel$submitRequest$1 = new ClonedAppViewModel$submitRequest$1(this.b, dVar);
        clonedAppViewModel$submitRequest$1.f48838a = obj;
        return clonedAppViewModel$submitRequest$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClonedAppViewModel$submitRequest$1) create((f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ClonedAppScreenState clonedAppScreenState;
        WhitelistClonedUserResponse whitelistClonedUserResponse;
        f fVar = (f) this.f48838a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        e eVar = this.b;
        MutableLiveData mutableLiveData = eVar.f48847d;
        h hVar = fVar instanceof h ? (h) fVar : null;
        if (hVar == null || (whitelistClonedUserResponse = (WhitelistClonedUserResponse) hVar.c()) == null || whitelistClonedUserResponse.getStatus_code() != 0) {
            clonedAppScreenState = ClonedAppScreenState.SCREEN_RESPONSE_FAILED;
        } else {
            ((in.swiggy.android.repositories.saveablecontexts.f) eVar.b).c0();
            clonedAppScreenState = ClonedAppScreenState.SCREEN_RESPONSE_SUBMITTED;
        }
        mutableLiveData.setValue(clonedAppScreenState);
        return Unit.f87273a;
    }
}
