package in.swiggy.android.feature.scratchCards.ui;

import com.swiggy.discountgateway.discountshared.v1.RewardCampaignType;
import in.swiggy.android.tejas.feature.scratchcards.model.y;
import in.swiggy.android.tejas.feature.scratchcards.model.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.scratchCards.ui.ScratchCardsViewModel$assignAndGetCoupon$lambda$0$$inlined$uiScope$1", f = "ScratchCardsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ScratchCardsViewModel$assignAndGetCoupon$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f50094a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f50095c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScratchCardsViewModel$assignAndGetCoupon$lambda$0$$inlined$uiScope$1(p pVar, in.swiggy.android.tejas.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
        this.f50095c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ScratchCardsViewModel$assignAndGetCoupon$lambda$0$$inlined$uiScope$1 scratchCardsViewModel$assignAndGetCoupon$lambda$0$$inlined$uiScope$1 = new ScratchCardsViewModel$assignAndGetCoupon$lambda$0$$inlined$uiScope$1(this.b, this.f50095c, dVar);
        scratchCardsViewModel$assignAndGetCoupon$lambda$0$$inlined$uiScope$1.f50094a = obj;
        return scratchCardsViewModel$assignAndGetCoupon$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScratchCardsViewModel$assignAndGetCoupon$lambda$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.tejas.f fVar = this.f50095c;
        fVar.getClass();
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
            y yVarA = ((z) hVar.c()).a();
            if (yVarA != null && yVarA.n()) {
                p pVar = this.b;
                in.swiggy.android.commonsui.utils.dls.j jVar = pVar.f50123d;
                in.swiggy.android.commonsui.utils.dls.i iVar = pVar.f50124e;
                in.swiggy.android.mvvm.services.k kVar = pVar.f50125f;
                jVar.getClass();
                iVar.getClass();
                kVar.getClass();
                in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 31);
                int iN = kVar.n(in.swiggy.dls.componentkit.e.dls_ck_brand_logo_size);
                int iN2 = kVar.n(in.swiggy.dls.componentkit.e.dls_ck_scratch_card_width);
                int iN3 = kVar.n(in.swiggy.dls.componentkit.e.dls_ck_scratch_card_height);
                in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 505);
                in.swiggy.android.commonsui.utils.dls.a aVarB2 = in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, Integer.valueOf(iN2), Integer.valueOf(iN3), false, false, 505);
                boolean zE = Intrinsics.e(yVarA.j(), RewardCampaignType.REWARD_CAMPAIGN_TYPE_THIRD_PARTY.INSTANCE);
                boolean zE2 = Intrinsics.e(yVarA.j(), RewardCampaignType.REWARD_CAMPAIGN_TYPE_NONE.INSTANCE);
                in.swiggy.dls.componentkit.coupons.datamodels.a aVar = new in.swiggy.dls.componentkit.coupons.datamodels.a(yVarA.k(), yVarA.m(), yVarA.l().getF26884a(), zE2, zE, yVarA.b(), yVarA.c(), yVarA.d(), new in.swiggy.android.dls.imageloading.e(yVarA.e().getLink(), aVarB, gVarC), yVarA.f(), new in.swiggy.android.dls.imageloading.e(yVarA.h().getLink(), aVarB2, gVarC), new in.swiggy.android.dls.imageloading.e(yVarA.a().getLink(), aVarB2, gVarC), yVarA.g(), yVarA.i());
                String strB = ((z) hVar.c()).b();
                if (com.facebook.appevents.j.C(Boolean.valueOf(pVar.E.b))) {
                    pVar.U.f(aVar);
                    pVar.w.f(Float.valueOf(zE2 ? 0.05f : 0.15f));
                    pVar.Q.f(new n(pVar));
                    pVar.Y = strB;
                }
            }
        } else if (!(fVar instanceof in.swiggy.android.tejas.g)) {
            androidx.work.impl.model.p.j();
            return null;
        }
        return Unit.f87273a;
    }
}
