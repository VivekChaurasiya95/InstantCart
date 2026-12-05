package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuHeaderPopUp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$onComposeWidgetHostEvent$1", f = "MenuComposeViewModel.kt", l = {1579}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$onComposeWidgetHostEvent$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34373a;
    public final /* synthetic */ PocketHeroMenuHeaderPopUp b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pb f34374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.i f34375d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$onComposeWidgetHostEvent$1(PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp, pb pbVar, in.swiggy.android.widget.compose.kit.i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pocketHeroMenuHeaderPopUp;
        this.f34374c = pbVar;
        this.f34375d = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeViewModel$onComposeWidgetHostEvent$1(this.b, this.f34374c, this.f34375d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeViewModel$onComposeWidgetHostEvent$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34373a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = this.b;
            String entityId = pocketHeroMenuHeaderPopUp.getEntityId();
            if (entityId == null) {
                entityId = "";
            }
            FrequencyCapping frequencyCapping = pocketHeroMenuHeaderPopUp.getFrequencyCapping();
            in.swiggy.android.cappingsdk.b bVar = this.f34374c.o;
            this.f34373a = 1;
            obj = (bVar.b() && frequencyCapping != null && frequencyCapping.getCappingEnabled()) ? ((in.swiggy.android.cappingsdk.core.b) bVar.b.get()).c(frequencyCapping.getCappingMode(), entityId, ((in.swiggy.android.repositories.saveablecontexts.f) bVar.f30838a).A(), this) : Boolean.TRUE;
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
            ((in.swiggy.android.widget.menu.header.compose.kit.k0) this.f34375d).b.invoke();
        }
        return Unit.f87273a;
    }
}
