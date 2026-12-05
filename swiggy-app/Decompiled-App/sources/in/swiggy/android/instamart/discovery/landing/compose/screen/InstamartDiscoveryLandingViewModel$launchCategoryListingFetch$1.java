package in.swiggy.android.instamart.discovery.landing.compose.screen;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingViewModel$launchCategoryListingFetch$1", f = "InstamartDiscoveryLandingViewModel.kt", l = {869}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartDiscoveryLandingViewModel$launchCategoryListingFetch$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53609a;
    public final /* synthetic */ g2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f53610c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryLandingViewModel$launchCategoryListingFetch$1(g2 g2Var, a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = g2Var;
        this.f53610c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartDiscoveryLandingViewModel$launchCategoryListingFetch$1(this.b, this.f53610c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartDiscoveryLandingViewModel$launchCategoryListingFetch$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        f0 f0Var;
        Object gVar;
        String strA;
        g2 g2Var = this.b;
        in.swiggy.android.instamart.discovery.landing.a aVar = g2Var.A;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53609a;
        a aVar2 = this.f53610c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.instamart.discovery.landing.compose.screen.api.a aVar3 = g2Var.f53717e;
            String str = aVar2.b;
            String str2 = g2Var.f53716d.f33945h;
            List list = aVar2.f53620c;
            String str3 = aVar2.f53621d;
            this.f53609a = 1;
            obj = aVar3.b(str, str2, list, str3, this);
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
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        g0 g0Var = g2Var.f53725m;
        g0Var.getClass();
        e0 e0Var = g0Var.b;
        fVar.getClass();
        int i3 = aVar2.f53622e;
        int i4 = aVar2.f53619a;
        int i5 = g0Var.f53708i;
        i iVar = i.f53742a;
        if (i3 != i5 || (f0Var = (f0) CollectionsKt.W(i4, g0Var.f53706g)) == null) {
            gVar = iVar;
        } else if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
            if (((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i().isEmpty()) {
                EmptyList emptyList = EmptyList.f87280a;
                emptyList.getClass();
                f0Var.f53679e = emptyList;
                f0Var.f53682h = null;
                f0Var.f53681g = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).h();
                e0Var.c(g0Var.f53711l, f0Var.f53676a, "Blank right pane", g0.c(f0Var), f0Var.f53678d);
                gVar = new f(i4, new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.m(), -2, null, 22));
            } else {
                List listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
                listI.getClass();
                f0Var.f53679e = listI;
                f0Var.f53681g = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).h();
                in.swiggy.android.tejas.feature.home.model.m mVarG = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).g();
                if (mVarG == null || (strA = mVarG.a()) == null || StringsKt.T(strA)) {
                    strA = null;
                }
                f0Var.f53682h = strA;
                if (CollectionsKt.d0(f0Var.f53679e) instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                    e0Var.c(g0Var.f53711l, f0Var.f53676a, "Blank below filters", g0.c(f0Var), f0Var.f53678d);
                }
                e0Var.d(g0Var.f53711l, ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i());
                gVar = new h(g0Var.e(null, false, false), (in.swiggy.android.tejas.feature.listing.l) hVar.c());
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            gVar = new g(i4, (in.swiggy.android.tejas.g) fVar);
        }
        if (!gVar.equals(iVar)) {
            if (gVar instanceof f) {
                f fVar2 = (f) gVar;
                in.swiggy.android.tejas.g gVar2 = fVar2.b;
                ((in.swiggy.android.instamart.discovery.landing.c) aVar).a(gVar2.a());
                g2Var.f4(fVar2.f53675a, gVar2);
            } else if (gVar instanceof h) {
                if (g2Var.p1.isInitialized()) {
                    g2Var.T3().d();
                }
                h hVar2 = (h) gVar;
                g2.d4(g2Var, hVar2.f53726a, false, 12);
                ((in.swiggy.android.instamart.discovery.landing.c) aVar).b(hVar2.b);
            } else {
                if (!(gVar instanceof g)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                g gVar3 = (g) gVar;
                in.swiggy.android.tejas.g gVar4 = gVar3.b;
                ((in.swiggy.android.instamart.discovery.landing.c) aVar).a(gVar4.a());
                g2Var.f4(gVar3.f53700a, gVar4);
            }
        }
        return Unit.f87273a;
    }
}
