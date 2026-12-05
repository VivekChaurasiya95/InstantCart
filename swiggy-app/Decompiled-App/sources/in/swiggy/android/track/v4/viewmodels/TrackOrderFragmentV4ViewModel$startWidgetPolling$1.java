package in.swiggy.android.track.v4.viewmodels;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.track.v4.instrumentation.TrackM2Instrumentation$Source;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$startWidgetPolling$1", f = "TrackOrderFragmentV4ViewModel.kt", l = {1044}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackOrderFragmentV4ViewModel$startWidgetPolling$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67438a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f67439c;

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$startWidgetPolling$1$4, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$startWidgetPolling$1$4", f = "TrackOrderFragmentV4ViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/track/v4/repository/i;", "update", "", "<anonymous>", "(Lin/swiggy/android/track/v4/repository/i;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass4 extends SuspendLambda implements Function2<in.swiggy.android.track.v4.repository.i, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f67440a;
        public final /* synthetic */ p b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f67441c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(p pVar, String str, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = pVar;
            this.f67441c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.b, this.f67441c, dVar);
            anonymousClass4.f67440a = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((in.swiggy.android.track.v4.repository.i) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.track.v4.repository.i iVar = (in.swiggy.android.track.v4.repository.i) this.f67440a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            boolean z = iVar instanceof in.swiggy.android.track.v4.repository.h;
            p pVar = this.b;
            if (z) {
                pVar.B4(((in.swiggy.android.track.v4.repository.h) iVar).f66971a);
            } else {
                if (!(iVar instanceof in.swiggy.android.track.v4.repository.g)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                in.swiggy.android.track.v4.repository.g gVar = (in.swiggy.android.track.v4.repository.g) iVar;
                String str = gVar.f66970a;
                TrackM2Instrumentation$Source trackM2Instrumentation$Source = TrackM2Instrumentation$Source.POLLING;
                String str2 = gVar.b;
                String str3 = this.f67441c;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), null, null, new TrackOrderFragmentV4ViewModel$requestFullLayoutRefresh$1(str3, pVar, new in.swiggy.android.track.v4.instrumentation.d(str3, trackM2Instrumentation$Source, str, str2), str, null), 3);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$startWidgetPolling$1(p pVar, kotlin.coroutines.d dVar, boolean z) {
        super(2, dVar);
        this.b = pVar;
        this.f67439c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackOrderFragmentV4ViewModel$startWidgetPolling$1(this.b, dVar, this.f67439c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$startWidgetPolling$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        p pVar = this.b;
        in.swiggy.android.track.v4.repository.e eVar = pVar.f67600e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67438a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            String str = eVar.f66964a;
            kotlinx.coroutines.flow.g gVarN = kotlinx.coroutines.flow.i.n(pVar.f67599d.b(str, this.f67439c, eVar.b, new k(pVar, 20), ((Boolean) pVar.Q2.getF87262a()).booleanValue(), eVar.f66966d, new k(pVar, 21), new k(pVar, 22)), pVar.r.R0());
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(pVar, str, null);
            this.f67438a = 1;
            if (kotlinx.coroutines.flow.i.h(gVarN, anonymousClass4, this) == coroutineSingletons) {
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
