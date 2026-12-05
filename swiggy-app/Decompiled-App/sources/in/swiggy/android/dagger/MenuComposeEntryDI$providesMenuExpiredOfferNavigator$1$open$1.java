package in.swiggy.android.dagger;

import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.MutableLiveData;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.compose.screen.host.lc;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dagger.MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1", f = "MenuComposeEntryDI.kt", l = {529}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39280a;
    public final /* synthetic */ in.swiggy.android.feature.menuv2.viewmodel.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ lc f39281c;

    /* JADX INFO: renamed from: in.swiggy.android.dagger.MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dagger.MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$2", f = "MenuComposeEntryDI.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/feature/menuv2/viewmodel/h;", LoggingConstants.THREE_DS_EVENT, "", "<anonymous>", "(Lin/swiggy/android/feature/menuv2/viewmodel/h;)Z"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<in.swiggy.android.feature.menuv2.viewmodel.h, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f39282a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, dVar);
            anonymousClass2.f39282a = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((in.swiggy.android.feature.menuv2.viewmodel.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.feature.menuv2.viewmodel.h hVar = (in.swiggy.android.feature.menuv2.viewmodel.h) this.f39282a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return Boolean.valueOf(Intrinsics.e(hVar.f49596a.getType(), CTAData.TYPE_REFRESH_MENU_AND_RESET_OFFER_EXPIRY));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1(in.swiggy.android.feature.menuv2.viewmodel.i iVar, lc lcVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f39281c = lcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1(this.b, this.f39281c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f39280a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            MutableLiveData mutableLiveData = this.b.f49597a;
            mutableLiveData.getClass();
            coil.compose.h hVar = new coil.compose.h(FlowLiveDataConversions.asFlow(mutableLiveData), 6);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
            this.f39280a = 1;
            if (kotlinx.coroutines.flow.i.l(hVar, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        this.f39281c.invoke();
        return Unit.f87273a;
    }
}
