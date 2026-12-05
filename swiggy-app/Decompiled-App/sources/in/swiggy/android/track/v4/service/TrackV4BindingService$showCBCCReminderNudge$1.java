package in.swiggy.android.track.v4.service;

import android.view.View;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.RemindNudgeCta;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.SubHeaderInfo;
import in.swiggy.android.track.remindNudge.HalfCardInfoData;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackV4BindingService$showCBCCReminderNudge$1", f = "TrackV4BindingService.kt", l = {1016, 1032}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackV4BindingService$showCBCCReminderNudge$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HalfCardInfoData f67120a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f67121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.cappingsdk.a f67122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.tracking.remindNudge.model.b f67123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f67124f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackV4BindingService$showCBCCReminderNudge$1(d0 d0Var, in.swiggy.android.cappingsdk.a aVar, in.swiggy.android.tejas.feature.tracking.remindNudge.model.b bVar, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67121c = d0Var;
        this.f67122d = aVar;
        this.f67123e = bVar;
        this.f67124f = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackV4BindingService$showCBCCReminderNudge$1(this.f67121c, this.f67122d, this.f67123e, this.f67124f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackV4BindingService$showCBCCReminderNudge$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        HalfCardInfoData halfCardInfoData;
        CtaMetaInfo meta;
        View view;
        d0 d0Var = this.f67121c;
        TrackOrderFragmentV4 trackOrderFragmentV4 = d0Var.f67151c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        in.swiggy.android.cappingsdk.a aVar = this.f67122d;
        Long loaderTimer = null;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.cappingsdk.b bVar = d0Var.t;
            if (bVar == null) {
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            }
            this.b = 1;
            objA = bVar.a(aVar, this);
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
            objA = obj;
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            halfCardInfoData = this.f67120a;
            kotlin.l.b(obj);
        }
        view = trackOrderFragmentV4.getView();
        if (view != null && view.hasWindowFocus()) {
            this.f67124f.invoke(halfCardInfoData);
        }
        return Unit.f87273a;
        if (((Boolean) objA).booleanValue()) {
            in.swiggy.android.cappingsdk.b bVar2 = d0Var.t;
            if (bVar2 == null) {
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            }
            bVar2.c(CappingMode.VIEW, aVar);
            in.swiggy.android.tejas.feature.tracking.remindNudge.model.b bVar3 = this.f67123e;
            HalfCardSectionInfo halfCardSectionInfoE = bVar3.e();
            SubHeaderInfo subHeaderInfoF = bVar3.f();
            FrequencyCappingInfo frequencyCappingInfoD = bVar3.d();
            String entityId = frequencyCappingInfoD != null ? frequencyCappingInfoD.getEntityId() : null;
            RemindNudgeCta remindNudgeCtaB = bVar3.b();
            String text = remindNudgeCtaB != null ? remindNudgeCtaB.getText() : null;
            RemindNudgeCta remindNudgeCtaB2 = bVar3.b();
            String link = remindNudgeCtaB2 != null ? remindNudgeCtaB2.getLink() : null;
            RemindNudgeCta remindNudgeCtaB3 = bVar3.b();
            if (remindNudgeCtaB3 != null && (meta = remindNudgeCtaB3.getMeta()) != null) {
                loaderTimer = meta.getLoaderTimer();
            }
            HalfCardInfoData halfCardInfoData2 = new HalfCardInfoData(halfCardSectionInfoE, subHeaderInfoF, entityId, text, link, loaderTimer);
            ((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).E4();
            Long lC = bVar3.c();
            long jLongValue = lC != null ? lC.longValue() : 0L;
            this.f67120a = halfCardInfoData2;
            this.b = 2;
            if (kotlinx.coroutines.n.l(jLongValue, this) != coroutineSingletons) {
                halfCardInfoData = halfCardInfoData2;
                view = trackOrderFragmentV4.getView();
                if (view != null) {
                    this.f67124f.invoke(halfCardInfoData);
                }
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
    }
}
