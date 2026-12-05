package in.swiggy.android.accounts.toing;

import android.app.Activity;
import android.content.SharedPreferences;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.mvvm.services.j;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.accounts.toing.ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$1", f = "ToingShellAccountFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f29688a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.h f29689c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, i iVar, in.swiggy.android.tejas.h hVar) {
        super(2, dVar);
        this.b = iVar;
        this.f29689c = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$1 toingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$1 = new ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f29689c);
        toingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$1.f29688a = obj;
        return toingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        i iVar = this.b;
        in.swiggy.android.accounts.fragmentservices.interfaces.a aVar = iVar.D3;
        in.swiggy.android.repositories.interfaces.a aVarD4 = iVar.d4();
        dagger.a aVar2 = iVar.H3;
        in.swiggy.android.tejas.h hVar = this.f29689c;
        in.swiggy.android.tejas.commons.api.models.a aVar3 = (in.swiggy.android.tejas.commons.api.models.a) hVar.c();
        dagger.a aVar4 = iVar.N3;
        if (aVar4 == null) {
            Intrinsics.l("ozoneTokenFetchAndRefreshManager");
            throw null;
        }
        in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar;
        fVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        in.swiggy.android.worker.a aVar5 = fVar.p;
        if (aVar5 == null) {
            Intrinsics.l("fetchUserProfileWorkerHelper");
            throw null;
        }
        Activity activity = fVar.f29601l.getActivity();
        activity.getClass();
        Object obj2 = aVar4.get();
        obj2.getClass();
        in.swiggy.android.worker.a.a(aVar5, activity, aVarD4, aVar3, (in.swiggy.android.commons.ozone.a) obj2, aVar2);
        m0 m0Var = (m0) ((in.swiggy.android.tejas.commons.api.models.a) hVar.c()).getData();
        if (m0Var != null && m0Var.newShellAppUser) {
            iVar.c4().x();
        }
        j jVar = iVar.D3;
        iVar.K5(false);
        in.swiggy.koordinates.compass.core.dataModels.a aVar6 = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) iVar.X3()).f85012h.getValue();
        in.swiggy.android.tejas.feature.home.launchconfig.model.b bVar = new in.swiggy.android.tejas.feature.home.launchconfig.model.b(o.c0(aVar6 != null ? aVar6.f84847a : new in.swiggy.koordinates.core.e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)), o.c0(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) iVar.X3()).f85010f.getValue()).f84864a));
        in.swiggy.android.tejas.feature.home.launchconfig.d dVar = iVar.I3;
        if (dVar == null) {
            Intrinsics.l("launchConfigUseCase");
            throw null;
        }
        SharedPreferences sharedPreferencesA4 = iVar.a4();
        in.swiggy.android.repositories.interfaces.a aVarD5 = iVar.d4();
        in.swiggy.android.feature.fingerprint.bureau.a aVar7 = iVar.J3;
        if (aVar7 == null) {
            Intrinsics.l("bureauSDKInitializer");
            throw null;
        }
        in.swiggy.android.logincommon.feature.fingerprint.a.a(bVar, dVar, sharedPreferencesA4, aVarD5, aVar7, iVar.e4(), iVar.b4(), iVar.N);
        in.swiggy.android.logincommon.service.a aVar8 = (in.swiggy.android.logincommon.service.a) jVar;
        aVar8.K();
        Activity activity2 = ((m) aVar8.f12629a).getActivity();
        if (activity2 != null) {
            activity2.setResult(-1);
            activity2.finish();
        }
        return Unit.f87273a;
    }
}
