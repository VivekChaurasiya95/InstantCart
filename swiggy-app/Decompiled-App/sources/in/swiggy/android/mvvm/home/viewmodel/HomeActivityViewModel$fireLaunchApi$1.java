package in.swiggy.android.mvvm.home.viewmodel;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.mvvm.home.a1;
import in.swiggy.android.mvvm.home.h0;
import in.swiggy.android.mvvm.home.u0;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$fireLaunchApi$1", f = "HomeActivityViewModel.kt", l = {2919}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$fireLaunchApi$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57711a;
    public final /* synthetic */ w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.oldapi.network.requests.e f57712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f57713d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$fireLaunchApi$1(w wVar, in.swiggy.android.tejas.oldapi.network.requests.e eVar, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = wVar;
        this.f57712c = eVar;
        this.f57713d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$fireLaunchApi$1(this.b, this.f57712c, this.f57713d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$fireLaunchApi$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [in.swiggy.android.mvvm.home.viewmodel.a] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57711a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            final w wVar = this.b;
            o oVar = wVar.A5;
            v vVar = wVar.B5;
            ?? r8 = new e0() { // from class: in.swiggy.android.mvvm.home.viewmodel.a
                @Override // in.swiggy.android.commons.utils.e0
                public final void run() {
                    String name;
                    w wVar2 = wVar;
                    if (Boolean.parseBoolean(wVar2.Z4().getString("cache_experiment_enabled", "true"))) {
                        wVar2.R4().a(in.swiggy.android.mvvm.home.r.f57604a);
                    } else {
                        wVar2.Z4().edit().putString("cached_current_allotment", "").apply();
                        in.swiggy.android.commonsui.glide.b.x = wVar2.Z4().getString("cached_current_allotment", "");
                    }
                    wVar2.R4().a(new in.swiggy.android.mvvm.home.c0(((in.swiggy.android.commons.utils.contextservice.b) wVar2.D4()).D(), false));
                    dagger.a aVar = wVar2.y1;
                    if (aVar == null) {
                        Intrinsics.l("fingerprintHeaderHelper");
                        throw null;
                    }
                    in.swiggy.android.feature.fingerprint.b bVar = (in.swiggy.android.feature.fingerprint.b) aVar.get();
                    bVar.getClass();
                    String string = UUID.randomUUID().toString();
                    string.getClass();
                    bVar.b = string;
                    wVar2.R4().a(h0.f57579a);
                    wVar2.R4().a(new u0(ViewModelKt.getViewModelScope(wVar2)));
                    wVar2.R4().a(in.swiggy.android.mvvm.home.v.f57690a);
                    wVar2.R4().a(new a1(ViewModelKt.getViewModelScope(wVar2)));
                    in.swiggy.android.feature.logout.a.f0();
                    dagger.a aVar2 = wVar2.J4;
                    if (aVar2 == null) {
                        Intrinsics.l("ofoUtil");
                        throw null;
                    }
                    ((in.swiggy.android.utils.w) aVar2.get()).f();
                    dagger.a aVar3 = wVar2.Q2;
                    if (aVar3 == null) {
                        Intrinsics.l("dormantAddressHalfCardManager");
                        throw null;
                    }
                    in.swiggy.android.feature.address.dormantNudges.a aVar4 = (in.swiggy.android.feature.address.dormantNudges.a) aVar3.get();
                    aVar4.getClass();
                    try {
                        String value = aVar4.b.getValue("dormant_nudge_config");
                        if (value != null) {
                        }
                    } catch (Exception e2) {
                        if (in.swiggy.android.feature.address.dormantNudges.a.class.isAnonymousClass()) {
                            name = in.swiggy.android.feature.address.dormantNudges.a.class.getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        } else {
                            name = in.swiggy.android.feature.address.dormantNudges.a.class.getSimpleName();
                            if (name.length() > 23) {
                                name = name.substring(0, 23);
                            }
                        }
                        in.swiggy.android.commons.utils.w.l(name, e2);
                    }
                    wVar2.x5();
                    wVar2.R4().a(in.swiggy.android.mvvm.home.f.f57569a);
                    kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(wVar2);
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new HomeActivityViewModel$clearStaleTrackDataFromSharedPreference$1(wVar2, null), 2);
                }
            };
            dagger.a aVar = wVar.S2;
            if (aVar == null) {
                Intrinsics.l("nudgesManager");
                throw null;
            }
            Object obj2 = aVar.get();
            obj2.getClass();
            this.f57711a = 1;
            if (in.swiggy.android.feature.home.a.b(wVar, oVar, vVar, this.f57712c, this.f57713d, r8, (in.swiggy.android.nudgeFramework.d) obj2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
