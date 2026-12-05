package in.swiggy.android.mvvm.viewmodels;

import android.content.SharedPreferences;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$2", f = "DeepLinkActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57979a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f57980c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$2(kotlin.coroutines.d dVar, o oVar, in.swiggy.koordinates.core.e eVar) {
        super(2, dVar);
        this.b = oVar;
        this.f57980c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$2 deepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$2 = new DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$2(dVar, this.b, this.f57980c);
        deepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$2.f57979a = obj;
        return deepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeepLinkActivityViewModel$handleSkeleton$$inlined$ioScope$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        o oVar = this.b;
        in.swiggy.koordinates.compass.core.b bVar = oVar.f58185j;
        if (bVar == null) {
            Intrinsics.l("mLocationContext");
            throw null;
        }
        in.swiggy.koordinates.compass.core.dataModels.a aVar = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) bVar).f85012h.getValue();
        in.swiggy.android.tejas.feature.home.launchconfig.model.b bVar2 = new in.swiggy.android.tejas.feature.home.launchconfig.model.b(in.swiggy.android.widget.rxcards.viewmodels.rig.o.c0(aVar != null ? aVar.f84847a : new in.swiggy.koordinates.core.e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)), in.swiggy.android.widget.rxcards.viewmodels.rig.o.c0(this.f57980c));
        in.swiggy.android.tejas.feature.home.launchconfig.d dVar = oVar.u;
        if (dVar == null) {
            Intrinsics.l("launchConfigUseCase");
            throw null;
        }
        SharedPreferences sharedPreferencesV3 = oVar.V3();
        in.swiggy.android.repositories.interfaces.a aVar2 = oVar.f58186k;
        if (aVar2 == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        in.swiggy.android.feature.fingerprint.bureau.a aVar3 = oVar.v;
        if (aVar3 == null) {
            Intrinsics.l("bureauSDKInitializer");
            throw null;
        }
        Object obj2 = oVar.f58180e.get();
        obj2.getClass();
        in.swiggy.android.analytics.newrelic.b bVar3 = (in.swiggy.android.analytics.newrelic.b) obj2;
        dagger.a aVar4 = oVar.f58184i;
        if (aVar4 == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        Object obj3 = aVar4.get();
        obj3.getClass();
        in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) obj3;
        Object obj4 = oVar.f58181f.get();
        obj4.getClass();
        in.swiggy.android.logincommon.feature.fingerprint.a.a(bVar2, dVar, sharedPreferencesV3, aVar2, aVar3, bVar3, aVar5, (IFeatureFlags) obj4);
        return Unit.f87273a;
    }
}
