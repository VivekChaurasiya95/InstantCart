package in.swiggy.android.imOverlay;

import androidx.databinding.ObservableArrayList;
import androidx.work.impl.model.p;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.tejas.r;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.o0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.MiniMxNUseCase$refreshPage$1", f = "MiniMxNUseCase.kt", l = {95, 96}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MiniMxNUseCase$refreshPage$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52514a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: in.swiggy.android.imOverlay.MiniMxNUseCase$refreshPage$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.MiniMxNUseCase$refreshPage$1$1", f = "MiniMxNUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f52515a;
        public final /* synthetic */ in.swiggy.android.tejas.f b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(d dVar, in.swiggy.android.tejas.f fVar, kotlin.coroutines.d dVar2) {
            super(2, dVar2);
            this.f52515a = dVar;
            this.b = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f52515a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HomeConfig homeConfig;
            Object next;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            d dVar = this.f52515a;
            Function0 function0 = dVar.f52529c;
            int i2 = 0;
            dVar.f52530d.f(false);
            in.swiggy.android.tejas.f fVar = this.b;
            if (fVar instanceof h) {
                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((h) fVar).c();
                ObservableArrayList observableArrayList = dVar.f52534h;
                lVar.getClass();
                List listF = lVar.f();
                if (listF != null) {
                    Iterator it = listF.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a));
                    homeConfig = (HomeConfig) next;
                } else {
                    homeConfig = null;
                }
                in.swiggy.android.tejas.feature.listing.splitcard.model.a aVar = homeConfig instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a ? (in.swiggy.android.tejas.feature.listing.splitcard.model.a) homeConfig : null;
                if (aVar != null) {
                    dVar.f52532f.f(aVar.getTitle());
                    dVar.f52533g.f(aVar.c());
                }
                if (lVar.i().isEmpty()) {
                    function0.invoke();
                } else {
                    observableArrayList.clear();
                    List<ListingCardEntity> listI = lVar.i();
                    listI.getClass();
                    ArrayList arrayList = new ArrayList();
                    HashMap map = new HashMap();
                    for (ListingCardEntity listingCardEntity : listI) {
                        int i3 = i2 + 1;
                        dagger.a aVar2 = dVar.f52539m;
                        if (aVar2 == null) {
                            Intrinsics.l("viewModelFactory");
                            throw null;
                        }
                        in.swiggy.android.mvvm.base.a aVarC = ((in.swiggy.android.viewmodelfactoryutils.l) aVar2.get()).c(i3, listingCardEntity, arrayList, map, BusinessLine.Instamart, null, null);
                        if (aVarC != null) {
                            arrayList.add(aVarC);
                        }
                        i2 = i3;
                    }
                    observableArrayList.addAll(arrayList);
                }
            } else {
                if (!(fVar instanceof g)) {
                    p.j();
                    return null;
                }
                function0.invoke();
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniMxNUseCase$refreshPage$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MiniMxNUseCase$refreshPage$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MiniMxNUseCase$refreshPage$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x01f3, code lost:
    
        if (kotlinx.coroutines.n.D(r4, r5, r39) == r1) goto L45;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objK;
        InstamartProduct item;
        InstamartProduct item2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52514a;
        d dVar = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                objK = obj;
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        this.f52514a = 1;
        in.swiggy.android.imOverlay.multivariant.util.a aVar = dVar.f52528a;
        dagger.a aVar2 = dVar.f52536j;
        if (aVar2 == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        in.swiggy.koordinates.core.e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar2.get())).f85010f.getValue()).f84864a;
        dagger.a aVar3 = dVar.f52535i;
        if (aVar3 == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        Object obj2 = aVar3.get();
        obj2.getClass();
        String strF = ((k) obj2).f(StoreType.PRIMARY);
        dagger.a aVar4 = dVar.f52535i;
        if (aVar4 == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        String strF2 = ((k) aVar4.get()).f(StoreType.SECONDARY);
        dagger.a aVar5 = dVar.f52535i;
        if (aVar5 == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        String strC = ((k) aVar5.get()).c();
        IMProductWithAnalytics iMProductWithAnalyticsA = aVar.a();
        String strC2 = aVar.c();
        String strE = aVar.e();
        boolean zEquals = aVar.b().equals("steal_deal");
        dagger.a aVar6 = dVar.f52537k;
        if (zEquals) {
            if (aVar6 == null) {
                Intrinsics.l("miniMxNRepository");
                throw null;
            }
            Object obj3 = aVar6.get();
            obj3.getClass();
            in.swiggy.android.instamart.repository.j jVar = (in.swiggy.android.instamart.repository.j) obj3;
            in.swiggy.android.instamart.transformers.b bVar = jVar.b;
            String strB = aVar.b();
            double d2 = eVar.f85061a;
            double d3 = eVar.b;
            String strD = aVar.d();
            kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarB = jVar.f54088a.b(strB, String.valueOf(d2), String.valueOf(d3), strF, strF2, strC, null, null, null, null, null, null, strD);
            bVar.c(strB, strD, in.swiggy.android.widget.clustercard.di.a.k(new Pair[]{new Pair("lat", String.valueOf(d2)), new Pair("lng", String.valueOf(d3)), new Pair("pod_id", strF), new Pair("sec_pod_id", strF2), new Pair("page_name", null), new Pair("variants.parent_product_id", null), new Pair("variants.preferred_spin_id", null), new Pair("variants.product_id", null), new Pair("variants.product_ad_tracking_id", null), new Pair("variants.page_variant", null)}, null));
            objK = i.k(r.d(r.INSTANCE, gVarB, jVar.f54089c, bVar, jVar.f54090d, jVar.f54091e, null, 66), this);
        } else {
            if (aVar6 == null) {
                Intrinsics.l("miniMxNRepository");
                throw null;
            }
            Object obj4 = aVar6.get();
            obj4.getClass();
            objK = i.k(((in.swiggy.android.instamart.repository.j) obj4).a(aVar.b(), eVar.f85061a, eVar.b, new in.swiggy.android.tejas.im.feature.k((iMProductWithAnalyticsA == null || (item2 = iMProductWithAnalyticsA.getItem()) == null) ? null : item2.getProductId(), strC2, strE, null, null, null, new in.swiggy.android.tejas.im.feature.l(strE, (iMProductWithAnalyticsA == null || (item = iMProductWithAnalyticsA.getItem()) == null) ? null : String.valueOf(item.getInStock()), strF != null ? StringsKt.toIntOrNull(strF) : null), 56), aVar.d(), null, strF, strF2, strC), this);
        }
        if (objK != coroutineSingletons) {
        }
        return coroutineSingletons;
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        kotlinx.coroutines.android.d dVar2 = m.f88127a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(dVar, (in.swiggy.android.tejas.f) objK, null);
        this.f52514a = 2;
    }
}
