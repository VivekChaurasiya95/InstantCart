package in.swiggy.android.feature.search;

import androidx.compose.foundation.lazy.layout.r1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$searchTabViewModel$2$1 extends FunctionReferenceImpl implements Function2<Tab, Tab, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws JSONException {
        MarketPlace marketplace;
        BusinessLine businessLine;
        Tab tab = (Tab) obj;
        Tab tab2 = (Tab) obj2;
        tab.getClass();
        tab2.getClass();
        e0 e0Var = (e0) this.receiver;
        in.swiggy.android.searchresults.flashanimation.b bVar = e0Var.T2;
        r1 r1Var = e0Var.q2;
        in.swiggy.android.searchcommons.s sVarP = r1Var.p();
        if (sVarP instanceof in.swiggy.android.searchsuggestion.g0) {
            in.swiggy.android.searchsuggestion.g0 g0VarU = in.swiggy.android.widget.list.label.di.a.u(r1Var);
            if (g0VarU != null) {
                String strK = x0.k(tab2.getId());
                String id = tab.getId();
                Locale locale = Locale.getDefault();
                locale.getClass();
                String upperCase = id.toUpperCase(locale);
                upperCase.getClass();
                g0VarU.w4(strK, upperCase);
            }
        } else if (sVarP instanceof o0) {
            dagger.a aVar = e0Var.V1;
            if (aVar == null) {
                Intrinsics.l("flashAnimationManager");
                throw null;
            }
            in.swiggy.android.searchresults.flashanimation.a aVar2 = (in.swiggy.android.searchresults.flashanimation.a) aVar.get();
            String strK2 = x0.k(tab.getId());
            String id2 = tab2.getId();
            Locale locale2 = Locale.getDefault();
            locale2.getClass();
            String upperCase2 = id2.toUpperCase(locale2);
            upperCase2.getClass();
            if (aVar2.a(strK2, upperCase2)) {
                com.bumptech.glide.manager.a aVar3 = e0Var.X2;
                aVar3.b = true;
                ((SearchItemsActionManager$cartAnimationManager$1) ((Function2) aVar3.f15497c)).invoke(Boolean.FALSE, Boolean.TRUE);
                String id3 = tab2.getId();
                Locale locale3 = Locale.getDefault();
                locale3.getClass();
                String upperCase3 = id3.toUpperCase(locale3);
                upperCase3.getClass();
                bVar.c(upperCase3);
            } else {
                bVar.b.f("");
                bVar.b(false);
            }
            in.swiggy.android.tejas.feature.listing.navigation.model.a aVar4 = e0Var.t2.f63981m;
            if (aVar4 == null || (marketplace = aVar4.d()) == null) {
                marketplace = MarketPlaces.FOOD.getMarketplace();
            }
            boolean zG = in.swiggy.android.feature.search.instamart.f.g(e0Var.v(), new y(e0Var, 26), 1);
            in.swiggy.android.searchresults.n nVar = e0Var.A;
            String id4 = tab2.getId();
            Locale locale4 = Locale.getDefault();
            locale4.getClass();
            String upperCase4 = id4.toUpperCase(locale4);
            upperCase4.getClass();
            nVar.getClass();
            nVar.f64082m = upperCase4;
            ((in.swiggy.android.smart_filters.j) e0Var.X().get()).i();
            dagger.a aVar5 = e0Var.Y1;
            if (aVar5 == null) {
                Intrinsics.l("searchFilterStateManager");
                throw null;
            }
            in.swiggy.android.smart_filters.f fVar = (in.swiggy.android.smart_filters.f) aVar5.get();
            String id5 = tab2.getId();
            fVar.getClass();
            id5.getClass();
            fVar.f64442c = id5;
            if (!zG) {
                e0Var.k().E1(true);
                o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(r1Var);
                if (o0VarY != null) {
                    String strK3 = x0.k(tab2.getId());
                    String id6 = tab.getId();
                    Locale locale5 = Locale.getDefault();
                    locale5.getClass();
                    String upperCase5 = id6.toUpperCase(locale5);
                    upperCase5.getClass();
                    marketplace.getClass();
                    o0VarY.R3();
                    in.swiggy.android.searchpagecommons.o oVar = o0VarY.q;
                    String str = o0VarY.F2;
                    oVar.s = true;
                    oVar.V.f(str);
                    o0VarY.s4(upperCase5);
                    o0VarY.N3 = upperCase5;
                    o0VarY.C3 = strK3;
                    in.swiggy.android.searchcommons.r rVarY4 = o0VarY.Y4(strK3);
                    if (o0VarY.W2) {
                        o0VarY.E3 = true;
                        o0VarY.f63529j.clear();
                        o0VarY.s.a();
                        o0VarY.t3 = null;
                        o0VarY.p3 = null;
                        in.swiggy.android.pagination.d dVarN4 = o0VarY.N4();
                        dVarN4.f61613j = 0;
                        dVarN4.f61615l = null;
                        dVarN4.f61616m = null;
                        dVarN4.f61614k = false;
                        dVarN4.n = null;
                    }
                    a0 a0Var = o0VarY.G;
                    String businessLineId = marketplace.getBusinessLineId();
                    if (Intrinsics.e(businessLineId, MarketPlaces.FOOD.getMarketplace().getBusinessLineId())) {
                        businessLine = BusinessLine.Food;
                    } else if (Intrinsics.e(businessLineId, MarketPlaces.INSTAMART.getMarketplace().getBusinessLineId())) {
                        businessLine = BusinessLine.Instamart;
                    } else if (Intrinsics.e(businessLineId, MarketPlaces.DINEOUT.getMarketplace().getBusinessLineId())) {
                        businessLine = BusinessLine.Dineout;
                    } else {
                        businessLine = Intrinsics.e(businessLineId, MarketPlaces.EVENTS.getMarketplace().getBusinessLineId()) ? BusinessLine.Events : null;
                    }
                    a0Var.invoke(businessLine);
                    o0VarY.O3.put(o0VarY.B4(), strK3);
                    if (rVarY4 != null) {
                        o0VarY.s3 = strK3;
                        in.swiggy.android.searchresults.c cVar = o0VarY.E;
                        in.swiggy.android.pagination.d dVarN5 = o0VarY.N4();
                        cVar.getClass();
                        dVarN5.getClass();
                        in.swiggy.android.searchcommons.u uVar = rVarY4.f63514e;
                        if (uVar != null) {
                            in.swiggy.android.tejas.feature.home.model.m mVar = uVar.f63576a;
                            int i2 = uVar.b;
                            mVar.getClass();
                            dVarN5.f61614k = mVar.f();
                            dVarN5.f61615l = mVar.b();
                            dVarN5.f61616m = mVar.c();
                            in.swiggy.android.tejas.feature.listing.pagination.model.a aVarD = mVar.d();
                            dVarN5.n = aVarD != null ? aVarD.getExtras() : null;
                            dVarN5.f61613j = i2;
                        }
                        o0VarY.F3 = rVarY4.f63515f;
                        o0VarY.r5(rVarY4, strK3, true);
                    } else {
                        o0VarY.F3 = null;
                        String strM4 = o0VarY.M4();
                        o0VarY.n.K0();
                        o0VarY.o.K0();
                        o0VarY.r.f15496a = false;
                        o0.j5(o0VarY, o0VarY.F2, strK3, kotlin.collections.z.c(marketplace), strM4, null, null, false, null, null, null, null, false, null, null, false, null, null, null, null, false, null, 66977768);
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}
