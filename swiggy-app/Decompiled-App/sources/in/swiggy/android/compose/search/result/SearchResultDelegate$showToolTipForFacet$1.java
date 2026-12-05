package in.swiggy.android.compose.search.result;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.SearchResultDelegate$showToolTipForFacet$1", f = "SearchResultDelegate.kt", l = {886}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultDelegate$showToolTipForFacet$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36518a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f36519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.result.filters.u f36520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.result.filters.i0 f36521e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultDelegate$showToolTipForFacet$1(m mVar, h hVar, in.swiggy.android.compose.search.result.filters.u uVar, in.swiggy.android.compose.search.result.filters.i0 i0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = mVar;
        this.f36519c = hVar;
        this.f36520d = uVar;
        this.f36521e = i0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultDelegate$showToolTipForFacet$1(this.b, this.f36519c, this.f36520d, this.f36521e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultDelegate$showToolTipForFacet$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36518a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f36518a = 1;
            if (kotlinx.coroutines.n.l(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        m mVar = this.b;
        h hVar = this.f36519c;
        if (!mVar.q(hVar)) {
            return Unit.f87273a;
        }
        in.swiggy.android.compose.search.result.filters.u uVar = this.f36520d;
        in.swiggy.android.accounts.components.ui.header.s sVar = uVar.f36843h;
        androidx.compose.foundation.text.contextmenu.provider.d dVar = new androidx.compose.foundation.text.contextmenu.provider.d(mVar, hVar, this.f36521e, uVar, 9);
        androidx.camera.core.imagecapture.k kVar = (androidx.camera.core.imagecapture.k) sVar.f29475c;
        ArrayList arrayList = (ArrayList) sVar.b;
        if (mVar.q(hVar)) {
            in.swiggy.android.tejas.feature.listing.facets.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.d) CollectionsKt.U(arrayList);
            kVar.getClass();
            dVar.invoke(androidx.camera.core.imagecapture.k.L(dVar2), Boolean.TRUE);
        }
        return Unit.f87273a;
    }
}
