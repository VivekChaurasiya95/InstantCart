package in.swiggy.android.discovery.services;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.commonapp.databinding.a1;
import in.swiggy.android.commonapp.databinding.z0;
import in.swiggy.android.databinding.f0;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.HomeDiscoveryFragment;
import in.swiggy.android.discovery.usecases.i1;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.header_widget.tooltip_manager.DiscoveryTooltipType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42400a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42401c;

    public /* synthetic */ i(int i2, Object obj, Object obj2) {
        this.f42400a = i2;
        this.b = obj;
        this.f42401c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context;
        ConstraintLayout constraintLayout;
        in.swiggy.android.mndutils.model.f fVarM;
        int i2 = this.f42400a;
        char c2 = 1;
        Object obj = this.f42401c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                o oVar = (o) obj2;
                String str = (String) obj;
                Fragment fragment = oVar.f42409a;
                if (oVar.m() && (context = fragment.getF30397e()) != null) {
                    if (fragment instanceof in.swiggy.android.discovery.interfaces.e) {
                        constraintLayout = ((f0) ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) fragment)).t1()).E;
                        constraintLayout.getClass();
                    } else if (fragment instanceof in.swiggy.android.discovery.interfaces.d) {
                        constraintLayout = ((in.swiggy.android.food.databinding.k) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) fragment)).t1()).I;
                        constraintLayout.getClass();
                    } else if (fragment instanceof DiscoveryFragment) {
                        androidx.databinding.z zVar = (androidx.databinding.z) ((z0) ((DiscoveryFragment) fragment).t1()).A.b;
                        a1 a1Var = zVar instanceof a1 ? (a1) zVar : null;
                        if (a1Var != null && (constraintLayout = a1Var.F) != null) {
                        }
                    } else {
                        in.swiggy.android.commons.utils.w.o("DiscoveryFragmentService", "showAddressReDefaultingNudge: unhandled fragment type " + kotlin.jvm.internal.q.a(fragment.getClass()).f());
                    }
                    ConstraintLayout constraintLayout2 = constraintLayout;
                    if (oVar.f42417j.d()) {
                        q0 q0Var = in.swiggy.android.header_widget.tooltip_manager.b.f51822a;
                        DiscoveryTooltipType discoveryTooltipType = DiscoveryTooltipType.ADDRESS_DEFAULTING;
                        if (in.swiggy.android.header_widget.tooltip_manager.b.b(discoveryTooltipType)) {
                            in.swiggy.android.mndutils.interfaces.t tVar = oVar.E;
                            if (tVar == null || (fVarM = ((in.swiggy.android.mvvm.home.services.o) tVar).m()) == null) {
                                in.swiggy.android.header_widget.tooltip_manager.b.a(discoveryTooltipType);
                            } else {
                                oVar.e(context, constraintLayout2, fVarM.f57198a, fVarM.b, true, str, new in.swiggy.android.discovery.fragment.c(17));
                            }
                        }
                    } else {
                        View viewO = ((in.swiggy.android.mndutils.interfaces.r) oVar.b.get()).o();
                        if (viewO != null) {
                            oVar.e(context, constraintLayout2, ((int) viewO.getX()) + ((in.swiggy.android.mvvm.services.k) oVar.G().get()).n(in.swiggy.android.commonsui.ui.g.dimen_10dp), ((in.swiggy.android.mvvm.services.k) oVar.G().get()).p() + viewO.getBottom() + ((in.swiggy.android.mvvm.services.k) oVar.G().get()).n(in.swiggy.android.commonsui.ui.g.dimen_8dp), false, str, null);
                        }
                    }
                }
                return Unit.f87273a;
            case 1:
                y yVar = (y) obj2;
                i1 i1Var = (i1) obj;
                HashMap mapP = androidx.compose.ui.unit.a.p("bl", "IM");
                LinkedHashMap linkedHashMap = i1Var.f42851g;
                ArrayList arrayList = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    arrayList.add(p0.g(new Pair("item_id", (String) entry.getKey()), new Pair("price", String.valueOf(((in.swiggy.android.tejas.im.activatePass.g) entry.getValue()).getPrice()))));
                }
                String strC = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList);
                strC.getClass();
                mapP.put(FirebaseAnalytics.Param.ITEMS, strC);
                HashMap map = new HashMap(mapP);
                map.put("screenName", "store-menu-subscription-select-instamart");
                in.swiggy.android.analytics.interfaces.a aVar = yVar.f42433c;
                aVar.d(aVar.i("store-menu-subscription-select-instamart", "click-cta", i1Var.f42849e, null, null, mapP));
                i1Var.a(LifecycleOwnerKt.getLifecycleScope(yVar.f42432a), new t(yVar, map), new s(yVar, c2 == true ? 1 : 0));
                return Unit.f87273a;
            default:
                int iD = in.swiggy.android.dodineoutwidgets.di.a.D(((a0) obj2).f42377a);
                return Boolean.valueOf(((Ref$IntRef) obj).f87427a == iD && iD == 0);
        }
    }
}
