package in.swiggy.android.searchlanding;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.searchutils.SearchEntryPoint;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$fetchLandingItemViewModel$2", f = "SearchLandingDataProvider.kt", l = {169, 171}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLandingDataProvider$fetchLandingItemViewModel$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63620a;
    public final /* synthetic */ SearchEntryPoint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f63621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63622d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$fetchLandingItemViewModel$2(u uVar, SearchEntryPoint searchEntryPoint, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = searchEntryPoint;
        this.f63621c = uVar;
        this.f63622d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchLandingDataProvider$fetchLandingItemViewModel$2(this.f63621c, this.b, this.f63622d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingDataProvider$fetchLandingItemViewModel$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x011d, code lost:
    
        if (r0 == r1) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0155, code lost:
    
        if (r0 == r1) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0157, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        String value;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63620a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            SearchEntryPoint searchEntryPoint = SearchEntryPoint.INSTAMART;
            SearchEntryPoint searchEntryPoint2 = this.b;
            u uVar = this.f63621c;
            if (searchEntryPoint2 == searchEntryPoint) {
                in.swiggy.android.instamart.repository.k kVar = uVar.s;
                if (kVar == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                StoreType storeType = StoreType.PRIMARY;
                String strF = kVar.f(storeType);
                if (strF == null) {
                    strF = uVar.e(storeType);
                }
                if (strF == null || StringsKt.T(strF)) {
                    return Unit.f87273a;
                }
                long jR = in.swiggy.android.restaurantlistingpage.repeatitems.e.r(uVar.f());
                double d2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) uVar.g()).f85010f.getValue()).f84864a.f85061a;
                double d3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) uVar.g()).f85010f.getValue()).f84864a.b;
                in.swiggy.android.instamart.repository.k kVar2 = uVar.s;
                if (kVar2 == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                String strF2 = kVar2.f(storeType);
                if (strF2 == null) {
                    strF2 = uVar.e(storeType);
                }
                String str = strF2;
                in.swiggy.android.instamart.repository.k kVar3 = uVar.s;
                if (kVar3 == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                StoreType storeType2 = StoreType.SECONDARY;
                String strF3 = kVar3.f(storeType2);
                if (strF3 == null) {
                    strF3 = uVar.e(storeType2);
                }
                String str2 = strF3;
                in.swiggy.android.instamart.repository.k kVar4 = uVar.s;
                if (kVar4 == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                String strC = kVar4.c();
                IFeatureFlags iFeatureFlagsF = uVar.f();
                String value2 = iFeatureFlagsF.getValue("instamart_ai_search_enabled");
                int i3 = ((value2 == null || !com.facebook.appevents.j.O(value2, false)) && ((value = iFeatureFlagsF.getValue("android_instamart_ai_search_enabled_wp")) == null || !com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)))) ? 0 : 1;
                dagger.a aVar = uVar.u;
                if (aVar == null) {
                    Intrinsics.l("searchParameterProvider");
                    throw null;
                }
                String strA = ((in.swiggy.android.tejas.feature.search.d) aVar.get()).a().a();
                in.swiggy.android.imCart.y yVar = uVar.w;
                if (yVar == null) {
                    Intrinsics.l("cart");
                    throw null;
                }
                e0 cart = yVar.getCart();
                c0 c0Var = cart instanceof c0 ? (c0) cart : null;
                List list = c0Var != null ? c0Var.f52017a.b : null;
                in.swiggy.android.instamart.models.i iVar = new in.swiggy.android.instamart.models.i(d2, d3, str, str2, strC, strA, Integer.valueOf(i3), Boolean.valueOf(!(list == null || list.isEmpty())), jR, this.f63622d);
                this.f63620a = 1;
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                Object objD = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new SearchLandingDataProvider$fetchFromLandingApiWithParams$2(uVar, searchEntryPoint2, iVar, null), this);
                if (objD != obj2) {
                    objD = Unit.f87273a;
                }
            } else {
                this.f63620a = 2;
                kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                Object objD2 = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new SearchLandingDataProvider$fetchFromLandingApi$2(uVar, searchEntryPoint2, this.f63622d, null), this);
                if (objD2 != obj2) {
                    objD2 = Unit.f87273a;
                }
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
