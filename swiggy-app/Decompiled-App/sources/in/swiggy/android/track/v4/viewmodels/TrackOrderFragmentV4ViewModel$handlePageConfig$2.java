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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$handlePageConfig$2", f = "TrackOrderFragmentV4ViewModel.kt", l = {1849}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackOrderFragmentV4ViewModel$handlePageConfig$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67392a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c f67393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f67394d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$handlePageConfig$2(p pVar, in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c cVar, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
        this.f67393c = cVar;
        this.f67394d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackOrderFragmentV4ViewModel$handlePageConfig$2(this.b, this.f67393c, this.f67394d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$handlePageConfig$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67392a;
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c cVar = this.f67393c;
        p pVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            dagger.a aVar = pVar.K;
            if (aVar == null) {
                Intrinsics.l("dynamicWidgetDataManger");
                throw null;
            }
            this.f67392a = 1;
            obj = ((in.swiggy.android.fragments.p004dynamicwidget.k) aVar.get()).a((in.swiggy.android.tejas.feature.home.model.pageconfig.f) cVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            c0 c0VarM4 = pVar.m4();
            ArrayList arrayListG0 = CollectionsKt.G0((Collection) ((q0) pVar.m4()).getValue());
            arrayListG0.add(TrackPopupState.FULL_VISIBLE);
            ((q0) c0VarM4).l(null, arrayListG0);
            if (!this.f67394d) {
                pVar.b2.setValue(new in.swiggy.android.commons.utils.l(new n0((in.swiggy.android.tejas.feature.home.model.pageconfig.f) cVar, null)));
            }
        }
        return Unit.f87273a;
    }
}
