package in.swiggy.android.menupage.viewmodel;

import in.swiggy.android.menucommons.datamodel.a0;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuHeaderPopUp;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$checkLaunchForPocketHeroPopUp$1", f = "MenuFragmentViewModel.kt", l = {1624}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuFragmentViewModel$checkLaunchForPocketHeroPopUp$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f56812a;
    public Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Restaurant f56814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f56815e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFragmentViewModel$checkLaunchForPocketHeroPopUp$1(Restaurant restaurant, s sVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f56814d = restaurant;
        this.f56815e = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFragmentViewModel$checkLaunchForPocketHeroPopUp$1(this.f56814d, this.f56815e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFragmentViewModel$checkLaunchForPocketHeroPopUp$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp;
        Restaurant restaurant;
        s sVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56813c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Restaurant restaurant2 = this.f56814d;
            if (restaurant2 != null && (pocketHeroMenuHeaderPopUp = restaurant2.pocketHeroMenuPopup) != null) {
                String entityId = pocketHeroMenuHeaderPopUp.getEntityId();
                if (entityId == null) {
                    entityId = "";
                }
                FrequencyCapping frequencyCapping = pocketHeroMenuHeaderPopUp.getFrequencyCapping();
                Boolean autoShow = pocketHeroMenuHeaderPopUp.getAutoShow();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.e(autoShow, bool)) {
                    s sVar2 = this.f56815e;
                    in.swiggy.android.cappingsdk.b bVar = sVar2.W;
                    if (bVar == null) {
                        Intrinsics.l("frequencyCappingHelper");
                        throw null;
                    }
                    this.f56812a = sVar2;
                    this.b = restaurant2;
                    this.f56813c = 1;
                    Object objC = (bVar.b() && frequencyCapping != null && frequencyCapping.getCappingEnabled()) ? ((in.swiggy.android.cappingsdk.core.b) bVar.b.get()).c(frequencyCapping.getCappingMode(), entityId, ((in.swiggy.android.repositories.saveablecontexts.f) bVar.f30838a).A(), this) : bool;
                    if (objC == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    restaurant = restaurant2;
                    obj = objC;
                    sVar = sVar2;
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        restaurant = this.b;
        sVar = this.f56812a;
        kotlin.l.b(obj);
        if (((Boolean) obj).booleanValue()) {
            in.swiggy.android.menu.impl.a aVarY4 = sVar.Y4();
            restaurant.getClass();
            aVarY4.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a0(restaurant)));
        }
        return Unit.f87273a;
    }
}
