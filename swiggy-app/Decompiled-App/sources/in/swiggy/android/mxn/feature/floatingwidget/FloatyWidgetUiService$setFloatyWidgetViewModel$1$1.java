package in.swiggy.android.mxn.feature.floatingwidget;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.ads.internal.client.r;
import defpackage.e;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreative;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.track.v4.viewmodels.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.floatingwidget.FloatyWidgetUiService$setFloatyWidgetViewModel$1$1", f = "FloatyWidgetUiService.kt", l = {30}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FloatyWidgetUiService$setFloatyWidgetViewModel$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58827a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f58828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b f58829d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatyWidgetUiService$setFloatyWidgetViewModel$1$1(d dVar, p pVar, in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f58828c = pVar;
        this.f58829d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FloatyWidgetUiService$setFloatyWidgetViewModel$1$1(this.b, this.f58828c, this.f58829d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatyWidgetUiService$setFloatyWidgetViewModel$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        p pVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58827a;
        d dVar = this.b;
        Object aVar = null;
        if (i2 == 0) {
            l.b(obj);
            long j2 = dVar.f58836d;
            this.f58827a = 1;
            if (n.l(j2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        ObservableBoolean observableBoolean = dVar.f58837e;
        p pVar2 = this.f58828c;
        pVar2.getClass();
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar = this.f58829d;
        bVar.getClass();
        if (pVar2.a3 == null) {
            d0 viewModelScope = ViewModelKt.getViewModelScope(pVar2);
            dagger.a aVar2 = pVar2.C;
            if (aVar2 == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            Object obj2 = aVar2.get();
            obj2.getClass();
            j jVar = (j) obj2;
            dagger.a aVar3 = pVar2.D;
            if (aVar3 == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            Object obj3 = aVar3.get();
            obj3.getClass();
            i iVar = (i) obj3;
            in.swiggy.android.instamartcommons.fragments.b bVar2 = new in.swiggy.android.instamartcommons.fragments.b(11, pVar2, bVar);
            dagger.a aVar4 = pVar2.J;
            if (aVar4 == null) {
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            }
            Object obj4 = aVar4.get();
            obj4.getClass();
            in.swiggy.android.cappingsdk.b bVar3 = (in.swiggy.android.cappingsdk.b) obj4;
            dagger.a aVar5 = pVar2.I;
            if (aVar5 == null) {
                Intrinsics.l("periodicFrequencyCappingHelper");
                throw null;
            }
            Object obj5 = aVar5.get();
            obj5.getClass();
            in.swiggy.android.mxn.feature.floatingwidget.capping.a aVar6 = new in.swiggy.android.mxn.feature.floatingwidget.capping.a(bVar3, (in.swiggy.android.cappingsdk.periodic.b) obj5);
            in.swiggy.android.analytics.interfaces.a aVarJ4 = pVar2.j4();
            TrackOrderType trackOrderType = pVar2.f67600e.b;
            in.swiggy.android.commons.utils.a aVar7 = pVar2.R;
            if (aVar7 == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            BusinessLine businessLineP = androidx.camera.core.impl.utils.executor.i.P(trackOrderType, ((in.swiggy.android.dependencyconfig.d) aVar7).a());
            if (businessLineP == null) {
                businessLineP = BusinessLine.Food;
            }
            r rVar = new r(pVar2, viewModelScope, jVar, iVar, bVar2, aVar6, new in.swiggy.android.web.intentChooser.a(aVarJ4, businessLineP));
            pVar = pVar2;
            pVar.a3 = rVar;
        } else {
            pVar = pVar2;
        }
        r rVar2 = pVar.a3;
        if (rVar2 != null) {
            String widgetId = bVar.getWidgetId();
            CrossButton crossButtonF = bVar.f();
            in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(bVar.f().getImageId(), j.b((j) rVar2.f20124d, false, null, null, false, false, 511), i.c((i) rVar2.f20125e, 0, false, null, false, 31));
            in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.a aVarC = bVar.c();
            MediaCreativeType creativeType = bVar.d().getCreativeType();
            MediaCreative mediaCreativeD = bVar.d();
            MediaCreativeType creativeType2 = mediaCreativeD.getCreativeType();
            int[] iArr = b.f58830a;
            in.swiggy.android.dls.imageloading.e eVar2 = iArr[creativeType2.ordinal()] == 1 ? new in.swiggy.android.dls.imageloading.e(mediaCreativeD.getAssetId(), j.b((j) rVar2.f20124d, false, null, null, false, false, 511), i.c((i) rVar2.f20125e, 0, false, null, false, 31)) : null;
            MediaCreative mediaCreativeD2 = bVar.d();
            aVar = new in.swiggy.android.mxn.feature.floatingwidget.datamodel.a(widgetId, crossButtonF, eVar, aVarC, creativeType, eVar2, iArr[mediaCreativeD2.getCreativeType().ordinal()] == 2 ? mediaCreativeD2.getAssetId() : null, bVar.h(), bVar.g(), new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(9, rVar2, bVar), new x(rVar2, 9), new c(rVar2, bVar, bVar), observableBoolean);
        }
        aVar.getClass();
        pVar.b3.f(aVar);
        return Unit.f87273a;
    }
}
