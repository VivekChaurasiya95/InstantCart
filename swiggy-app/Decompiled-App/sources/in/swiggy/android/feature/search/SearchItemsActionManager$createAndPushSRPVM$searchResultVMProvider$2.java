package in.swiggy.android.feature.search;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.searchresults.k0;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchutils.SearchEntryPoint;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$2 extends FunctionReferenceImpl implements Function1<k0, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view;
        BusinessLine businessLine;
        BusinessLine businessLine2;
        k0 k0Var = (k0) obj;
        k0Var.getClass();
        e0 e0Var = (e0) this.receiver;
        ObservableField observableField = e0Var.x2;
        ObservableField observableField2 = e0Var.w2;
        boolean z = e0Var.k2;
        boolean z2 = e0Var.i2;
        in.swiggy.android.mvvm.services.j jVar = e0Var.f50234a;
        if (k0Var instanceof in.swiggy.android.searchresults.g0) {
            in.swiggy.android.searchcommons.s sVarP = e0Var.q2.p();
            o0 o0Var = sVarP instanceof o0 ? (o0) sVarP : null;
            in.swiggy.android.repositories.listing.d dVarX4 = o0Var != null ? o0Var.X4() : null;
            if (dVarX4 != null) {
                dVarX4.f62808i = ((in.swiggy.android.searchresults.g0) k0Var).f64022a;
            }
            SearchEntryPoint searchEntryPoint = e0Var.f50236d;
            dagger.a aVar = e0Var.e1;
            if (aVar == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            Object obj2 = aVar.get();
            obj2.getClass();
            String strF = ((in.swiggy.android.instamart.repository.k) obj2).f(StoreType.PRIMARY);
            ArrayList arrayList = e0Var.f50241i;
            if (dVarX4 != null) {
                int i2 = in.swiggy.android.searchutils.b.b[searchEntryPoint.ordinal()];
                if (i2 == 1) {
                    businessLine2 = BusinessLine.Dineout;
                } else if (i2 == 2) {
                    businessLine2 = BusinessLine.Events;
                } else if (i2 != 3) {
                    businessLine2 = i2 != 5 ? BusinessLine.Food : BusinessLine.Gifting;
                } else {
                    businessLine2 = BusinessLine.Instamart;
                }
                dVarX4.c(businessLine2);
            }
            if (dVarX4 != null) {
                if (strF == null) {
                    strF = "";
                }
                Pair pair = new Pair("storeId", strF);
                Pair pair2 = new Pair("vposW", "0");
                Pair pair3 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "null");
                Pair pair4 = new Pair("bl", "IM");
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                dVarX4.f62811l = p0.i(pair, pair2, pair3, pair4, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList)));
            }
            if (z2) {
                businessLine = BusinessLine.Instamart;
            } else if (e0Var.j2) {
                businessLine = BusinessLine.Events;
            } else if (z) {
                businessLine = BusinessLine.Gifting;
            } else {
                businessLine = e0Var.f0() ? BusinessLine.Dineout : BusinessLine.Invalid;
            }
            String strY = e0Var.y();
            in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) jVar;
            lVar.getClass();
            businessLine.getClass();
            if (lVar.J() != null) {
                in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) lVar.f12629a;
                mVar.getClass();
                Context f30397e = mVar.getF30397e();
                if (f30397e != null) {
                    Activity activity = mVar.getActivity();
                    int i3 = FiltersActivityV3.E;
                    activity.startActivityForResult(in.swiggy.android.commonapp.navigator.d.u(f30397e, businessLine, strY, null, 8), 257);
                }
            }
        } else if (k0Var instanceof in.swiggy.android.searchresults.d0) {
            ((in.swiggy.android.searchresults.d0) k0Var).f63997a.invoke(e0Var.T1);
        } else if (k0Var instanceof in.swiggy.android.searchresults.i0) {
            in.swiggy.android.searchresults.i0 i0Var = (in.swiggy.android.searchresults.i0) k0Var;
            in.swiggy.android.feature.search.facets.f fVar = i0Var.f64032a;
            in.swiggy.android.discovery.viewmodels.e eVar = fVar instanceof in.swiggy.android.discovery.viewmodels.e ? (in.swiggy.android.discovery.viewmodels.e) fVar : null;
            if (eVar != null) {
                observableField2.f(eVar);
                e0Var.F2 = i0Var.b;
            } else {
                observableField2.f(null);
                e0Var.F2 = -1;
            }
        } else if (k0Var instanceof in.swiggy.android.searchresults.j0) {
            in.swiggy.android.searchresults.j0 j0Var = (in.swiggy.android.searchresults.j0) k0Var;
            in.swiggy.android.feature.search.facets.f fVar2 = j0Var.f64068a;
            in.swiggy.android.discovery.viewmodels.e eVar2 = fVar2 instanceof in.swiggy.android.discovery.viewmodels.e ? (in.swiggy.android.discovery.viewmodels.e) fVar2 : null;
            if (eVar2 != null) {
                observableField.f(eVar2);
                e0Var.G2 = j0Var.b;
            } else {
                observableField.f(null);
                e0Var.G2 = -1;
            }
        } else if (k0Var instanceof in.swiggy.android.searchresults.c0) {
            Object obj3 = observableField2.b;
            ((in.swiggy.android.searchresults.c0) k0Var).f63958a.invoke(obj3 instanceof in.swiggy.android.discovery.viewmodels.e ? (in.swiggy.android.discovery.viewmodels.e) obj3 : null);
        } else if (k0Var instanceof in.swiggy.android.searchresults.e0) {
            Object obj4 = observableField.b;
            ((in.swiggy.android.searchresults.e0) k0Var).f64010a.invoke(obj4 instanceof in.swiggy.android.discovery.viewmodels.e ? (in.swiggy.android.discovery.viewmodels.e) obj4 : null);
        } else if (k0Var.equals(in.swiggy.android.searchresults.b0.f63954d)) {
            e0Var.p0();
        } else if (k0Var.equals(in.swiggy.android.searchresults.b0.f63952a)) {
            e0Var.C2.f(true);
            e0Var.D2.f(true);
        } else {
            boolean z3 = false;
            if (k0Var instanceof in.swiggy.android.searchresults.f0) {
                f fVarO = e0Var.o();
                boolean z4 = ((in.swiggy.android.searchresults.f0) k0Var).f64012a;
                ObservableBoolean observableBoolean = fVarO.o;
                if (observableBoolean.b != z4) {
                    observableBoolean.f(z4);
                    boolean z5 = fVarO.v;
                    fVarO.d(z5, z5 && fVarO.a(), fVarO.w, false);
                }
            } else if (k0Var.equals(in.swiggy.android.searchresults.b0.b)) {
                f fVarO2 = e0Var.o();
                boolean z6 = fVarO2.v;
                if (z6 && fVarO2.a()) {
                    z3 = true;
                }
                fVarO2.d(z6, z3, fVarO2.w, true);
            } else if (k0Var.equals(in.swiggy.android.searchresults.b0.f63955e)) {
                in.swiggy.android.mvvm.services.m mVar2 = (in.swiggy.android.mvvm.services.m) ((in.swiggy.android.fragmentservices.impl.l) jVar).f12629a;
                if (mVar2 instanceof SearchFragment) {
                    ((v) ((SearchFragment) mVar2).u1()).M2.f(true);
                }
            } else if (k0Var instanceof in.swiggy.android.searchresults.z) {
                in.swiggy.android.mvvm.services.m mVar3 = (in.swiggy.android.mvvm.services.m) ((in.swiggy.android.fragmentservices.impl.l) jVar).f12629a;
                if (mVar3 instanceof SearchFragment) {
                    SearchFragment searchFragment = (SearchFragment) mVar3;
                    in.swiggy.android.commonapp_kit.feature.header.location.a aVar2 = searchFragment.w2;
                    if (aVar2 == null) {
                        Intrinsics.l("locationHeaderService");
                        throw null;
                    }
                    in.swiggy.android.commonapp_kit.feature.header.location.a.a(aVar2, false, ((v) searchFragment.u1()).E4() == SearchEntryPoint.INSTAMART ? BusinessLine.Instamart : BusinessLine.Food, 4);
                }
            } else if (k0Var instanceof in.swiggy.android.searchresults.a0) {
                in.swiggy.android.searchresults.a0 a0Var = (in.swiggy.android.searchresults.a0) k0Var;
                ((in.swiggy.android.fragmentservices.impl.l) jVar).G(a0Var.f63929a, a0Var.b);
            } else if (k0Var instanceof in.swiggy.android.searchresults.y) {
                if (z2) {
                    int i4 = ((in.swiggy.android.searchresults.y) k0Var).f64140a;
                    in.swiggy.android.fragmentservices.impl.l lVar2 = (in.swiggy.android.fragmentservices.impl.l) jVar;
                    if (lVar2.K() == SearchEntryPoint.INSTAMART && lVar2.v && (view = lVar2.w) != null) {
                        view.setVisibility(i4);
                    }
                }
            } else if (k0Var instanceof in.swiggy.android.searchresults.x) {
                if (z) {
                    e0Var.t0(((in.swiggy.android.searchresults.x) k0Var).f64139a);
                }
            } else if (k0Var instanceof in.swiggy.android.searchresults.h0) {
                boolean z7 = ((in.swiggy.android.searchresults.h0) k0Var).f64031a;
                in.swiggy.android.fragmentservices.impl.l lVar3 = (in.swiggy.android.fragmentservices.impl.l) jVar;
                AppCompatActivity appCompatActivityA0 = ((in.swiggy.android.mvvm.services.m) lVar3.f12629a).a0();
                if (appCompatActivityA0 != null) {
                    appCompatActivityA0.runOnUiThread(new androidx.camera.camera2.interop.a(lVar3, z7, 6));
                }
            } else {
                if (!k0Var.equals(in.swiggy.android.searchresults.b0.f63953c)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                ((androidx.work.impl.model.j) jVar).B();
            }
        }
        return Unit.f87273a;
    }
}
