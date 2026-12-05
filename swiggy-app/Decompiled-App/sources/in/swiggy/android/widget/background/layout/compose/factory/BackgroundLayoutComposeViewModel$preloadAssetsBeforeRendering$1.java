package in.swiggy.android.widget.background.layout.compose.factory;

import in.swiggy.android.widget.background.layout.compose.kit.BackgroundLayoutLoadingState;
import in.swiggy.android.widget.background.layout.compose.kit.m;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.background.layout.compose.factory.BackgroundLayoutComposeViewModel$preloadAssetsBeforeRendering$1", f = "BackgroundLayoutComposeViewModel.kt", l = {235}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BackgroundLayoutComposeViewModel$preloadAssetsBeforeRendering$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68981a;
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundLayoutComposeViewModel$preloadAssetsBeforeRendering$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BackgroundLayoutComposeViewModel$preloadAssetsBeforeRendering$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BackgroundLayoutComposeViewModel$preloadAssetsBeforeRendering$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d dVar = this.b;
        q0 q0Var = dVar.z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f68981a;
        if (i2 == 0) {
            l.b(obj);
            c cVar = dVar.f68990f;
            a aVar = dVar.f68989e;
            this.f68981a = 1;
            obj = cVar.b(aVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        h hVar = (h) obj;
        boolean z = hVar.f69008a;
        List list = hVar.b;
        if (z) {
            Object value = q0Var.getValue();
            value.getClass();
            m mVarN = m.n((m) value, null, null, BackgroundLayoutLoadingState.Ready, 4079);
            q0Var.getClass();
            q0Var.l(null, mVarN);
            in.swiggy.android.searchresults.guidedsearch.d dVar2 = dVar.s;
            ((AtomicBoolean) dVar2.b).set(true);
            if (((AtomicBoolean) dVar2.f64030c).compareAndSet(true, false)) {
                ((BackgroundLayoutComposeViewModel$impressionGate$1) ((Function0) dVar2.f64029a)).invoke();
            }
        } else {
            Object value2 = q0Var.getValue();
            value2.getClass();
            m mVarN2 = m.n((m) value2, null, null, BackgroundLayoutLoadingState.Loading, 4079);
            q0Var.getClass();
            q0Var.l(null, mVarN2);
            dVar.f68995k.a("compose_background_layout_asset_preload_failed", p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, dVar.f68986a.a().t()), new Pair("failed_asset_count", new Integer(list.size())), new Pair("failed_assets", CollectionsKt.b0(list, ",", null, null, null, 62))));
        }
        return Unit.f87273a;
    }
}
