package in.swiggy.android.track.v4.viewmodels;

import in.swiggy.android.track.v4.data.popups.TrackPopupState;
import in.swiggy.android.track.v4.navigation.n0;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$handleMilestonePopUp$1", f = "TrackOrderFragmentV4ViewModel.kt", l = {2459}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackOrderFragmentV4ViewModel$handleMilestonePopUp$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f67386a;
    public utils.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.model.pageconfig.f f67387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f67388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f67389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ utils.b f67390f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$handleMilestonePopUp$1(p pVar, utils.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67389e = pVar;
        this.f67390f = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackOrderFragmentV4ViewModel$handleMilestonePopUp$1(this.f67389e, this.f67390f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$handleMilestonePopUp$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        p pVar;
        in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar;
        utils.b bVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67388d;
        if (i2 == 0) {
            kotlin.l.b(obj);
            p pVar2 = this.f67389e;
            in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar2 = pVar2.u;
            if (fVar2 != null) {
                dagger.a aVar = pVar2.K;
                if (aVar == null) {
                    Intrinsics.l("dynamicWidgetDataManger");
                    throw null;
                }
                in.swiggy.android.fragments.p004dynamicwidget.k kVar = (in.swiggy.android.fragments.p004dynamicwidget.k) aVar.get();
                this.f67386a = pVar2;
                utils.b bVar2 = this.f67390f;
                this.b = bVar2;
                this.f67387c = fVar2;
                this.f67388d = 1;
                Object objA = kVar.a(fVar2, this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objA;
                pVar = pVar2;
                fVar = fVar2;
                bVar = bVar2;
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fVar = this.f67387c;
        bVar = this.b;
        pVar = this.f67386a;
        kotlin.l.b(obj);
        if (((Boolean) obj).booleanValue()) {
            c0 c0VarM4 = pVar.m4();
            ArrayList arrayListG0 = CollectionsKt.G0((Collection) ((q0) pVar.m4()).getValue());
            arrayListG0.add(TrackPopupState.FULL_VISIBLE);
            ((q0) c0VarM4).l(null, arrayListG0);
            pVar.b2.setValue(new in.swiggy.android.commons.utils.l(new n0(fVar, bVar)));
        }
        return Unit.f87273a;
    }
}
