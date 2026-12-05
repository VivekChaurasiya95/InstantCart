package in.swiggy.android.compose.screen.host;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$loadCrossSellData$1", f = "MenuComposeViewModel.kt", l = {1858}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$loadCrossSellData$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34358a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f34359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f34360d;

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuComposeViewModel$loadCrossSellData$1$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.compose.kit.i, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            in.swiggy.android.widget.compose.kit.i iVar = (in.swiggy.android.widget.compose.kit.i) obj;
            iVar.getClass();
            pb.L3((pb) this.receiver, iVar);
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuComposeViewModel$loadCrossSellData$1$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.compose.kit.i, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            in.swiggy.android.widget.compose.kit.i iVar = (in.swiggy.android.widget.compose.kit.i) obj;
            iVar.getClass();
            pb.M3((pb) this.receiver, iVar);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$loadCrossSellData$1(pb pbVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34359c = str;
        this.f34360d = pbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuComposeViewModel$loadCrossSellData$1 menuComposeViewModel$loadCrossSellData$1 = new MenuComposeViewModel$loadCrossSellData$1(this.f34360d, this.f34359c, dVar);
        menuComposeViewModel$loadCrossSellData$1.b = obj;
        return menuComposeViewModel$loadCrossSellData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeViewModel$loadCrossSellData$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        in.swiggy.android.tejas.feature.listing.l lVar;
        List listI;
        Object objA;
        pb pbVar = this.f34360d;
        in.swiggy.android.widget.menu.cross.sell.compose.factory.d dVar = pbVar.s;
        in.swiggy.android.widget.menu.cross.sell.compose.factory.d dVar2 = pbVar.r;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34358a;
        String str = this.f34359c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                kotlin.k kVar = Result.b;
                oc ocVar = pbVar.z;
                in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar = ocVar.f35337c.f84375d;
                in.swiggy.android.dagger.p8 p8Var = pbVar.J;
                String strG = ocVar.g();
                Double latitude = eVar != null ? eVar.getLatitude() : null;
                Double longitude = eVar != null ? eVar.getLongitude() : null;
                this.b = null;
                this.f34358a = 1;
                objA = p8Var.a(str, strG, latitude, longitude, this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
                objA = obj;
            }
            failure = (in.swiggy.android.tejas.f) objA;
            kotlin.k kVar2 = Result.b;
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) failure;
        if (!str.equals(pbVar.b.f35390c)) {
            return Unit.f87273a;
        }
        in.swiggy.android.tejas.h hVar = fVar instanceof in.swiggy.android.tejas.h ? (in.swiggy.android.tejas.h) fVar : null;
        if (hVar != null && (lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c()) != null && (listI = lVar.i()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listI) {
                if (obj2 instanceof in.swiggy.android.tejas.feature.menu.crossSell.model.a) {
                    arrayList.add(obj2);
                }
            }
            in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar = (in.swiggy.android.tejas.feature.menu.crossSell.model.a) CollectionsKt.firstOrNull(arrayList);
            if (aVar != null) {
                Map mapO = kotlin.collections.p0.o(pbVar.T2);
                dVar2.J(mapO);
                in.swiggy.android.widget.compose.kit.h hVar2 = new in.swiggy.android.widget.compose.kit.h(0, 0, "menu", false, null, null, null, null, null, null, null, null, null, false, false, new AnonymousClass1(1, pbVar, pb.class, "onComposeWidgetHostEvent", "onComposeWidgetHostEvent(Lin/swiggy/android/widget/compose/kit/ComposeWidgetHostEvent;)V", 0), null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33488891);
                dVar2.u = true;
                dVar2.o(aVar, hVar2);
                dVar.J(mapO);
                in.swiggy.android.widget.compose.kit.h hVar3 = new in.swiggy.android.widget.compose.kit.h(0, 0, "menu-search", false, null, null, null, null, null, null, null, null, null, false, false, new AnonymousClass2(1, pbVar, pb.class, "onSearchComposeWidgetHostEvent", "onSearchComposeWidgetHostEvent(Lin/swiggy/android/widget/compose/kit/ComposeWidgetHostEvent;)V", 0), null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33488891);
                dVar.u = true;
                dVar.o(aVar, hVar3);
                return Unit.f87273a;
            }
        }
        return Unit.f87273a;
    }
}
