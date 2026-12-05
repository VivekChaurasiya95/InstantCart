package in.swiggy.android.mxn.grid.nativemxn;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.usecases.n1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59478a;
    public final /* synthetic */ u b;

    public /* synthetic */ q(u uVar, int i2) {
        this.f59478a = i2;
        this.b = uVar;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0141  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        boolean z2;
        RecyclerView recyclerView;
        int i2 = this.f59478a;
        String str = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        u uVar = this.b;
        switch (i2) {
            case 0:
                return u.l1(uVar);
            case 1:
                n1 n1Var = uVar.B3;
                if (n1Var != null) {
                    return new in.swiggy.android.mxn.usecase.b(n1Var, ((Boolean) uVar.F3.getF87262a()).booleanValue(), uVar.I);
                }
                Intrinsics.l("parallaxViewProvider");
                throw null;
            case 2:
                return u.m1(uVar);
            case 3:
                ObservableInt observableInt = uVar.L;
                observableInt.f(0);
                observableInt.b();
                return Unit.f87273a;
            case 4:
                ArrayList arrayList = uVar.I;
                ObservableBoolean observableBoolean = uVar.k4;
                ObservableInt observableInt2 = uVar.C4;
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(arrayList);
                uVar.v3 = "MANUAL";
                if (uVar.j2) {
                    if (aVar instanceof in.swiggy.android.mxn.feature.home.a) {
                        observableInt2.f(((Number) ((in.swiggy.android.mxn.feature.home.a) aVar).x.invoke()).intValue());
                        observableInt2.b();
                    }
                    if (aVar instanceof in.swiggy.android.mxn.feature.home.b) {
                        observableInt2.f(((Number) ((in.swiggy.android.mxn.feature.home.b) aVar).u.invoke()).intValue());
                        observableInt2.b();
                    }
                    observableBoolean.f(true);
                    observableBoolean.b();
                }
                in.swiggy.android.mxn.grid.helpers.a aVar2 = uVar.X2;
                if (aVar2 != null) {
                    aVar2.c();
                }
                if (((Boolean) uVar.V3.getF87262a()).booleanValue()) {
                    in.swiggy.android.widget.commons.relevance.b bVar = uVar.A3;
                    if (bVar == null) {
                        Intrinsics.l("similarRestaurantsDriver");
                        throw null;
                    }
                    bVar.a();
                } else if (uVar.J2) {
                    in.swiggy.android.widget.commons.relevance.b bVar2 = uVar.A3;
                    if (bVar2 == null) {
                        Intrinsics.l("similarRestaurantsDriver");
                        throw null;
                    }
                    bVar2.f69626f.clear();
                    bVar2.f69624d = 0;
                }
                return Boolean.FALSE;
            case 5:
                return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(uVar.g3, uVar.I));
            case 6:
                String value = uVar.g3.getValue("enable_parallax_in_grid_widget");
                if (value != null) {
                    str = value;
                }
                boolean zO = com.facebook.appevents.j.O(str, false);
                if (uVar.B3 == null) {
                    Intrinsics.l("parallaxViewProvider");
                    throw null;
                }
                Set setB = x0.b(in.swiggy.android.widget_item_dinersone_restaurant_kit.g.class);
                ArrayList arrayList2 = uVar.I;
                if (arrayList2 == null || !arrayList2.isEmpty()) {
                    Iterator it = arrayList2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) it.next();
                            Set set = setB;
                            if (!(set instanceof Collection) || !set.isEmpty()) {
                                Iterator it2 = set.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        continue;
                                    } else if (((Class) it2.next()).isInstance(aVar3)) {
                                        z = true;
                                    }
                                }
                            }
                        } else {
                            z = false;
                        }
                    }
                } else {
                    z = false;
                }
                if (zO && z) {
                    in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                    z2 = in.swiggy.android.commons.liteListing.g.f31891a.b ? false : true;
                }
                return Boolean.valueOf(z2);
            case 7:
                ArrayList arrayList3 = uVar.I;
                in.swiggy.android.widget.commons.grid.a aVar4 = uVar.I2;
                if ((aVar4 instanceof in.swiggy.android.widget.instamart.grid.viewModel.section.g ? (in.swiggy.android.widget.instamart.grid.viewModel.section.g) aVar4 : null) == null && !(uVar.f59351a.getData().getWidgetItem() instanceof in.swiggy.android.tejas.im.reels.models.b)) {
                    return new a(new in.swiggy.android.listingkit.rv.b(arrayList3));
                }
                in.swiggy.android.listingkit.rv.c cVar = new in.swiggy.android.listingkit.rv.c(arrayList3);
                in.swiggy.android.widget.commons.grid.a aVar5 = uVar.I2;
                return new k(cVar, aVar5 instanceof in.swiggy.android.widget.instamart.grid.viewModel.section.g ? (in.swiggy.android.widget.instamart.grid.viewModel.section.g) aVar5 : null);
            case 8:
                in.swiggy.android.listingkit.rv.b bVar3 = (in.swiggy.android.listingkit.rv.b) uVar.R3.getF87262a();
                WeakReference weakReference = bVar3.f55447f;
                if (weakReference == null || (recyclerView = (RecyclerView) weakReference.get()) == null) {
                    return null;
                }
                d1 layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager == null || bVar3.f55443a.isEmpty()) {
                    return null;
                }
                int iJ = bVar3.j(linearLayoutManager.Y0());
                int iJ2 = bVar3.j(linearLayoutManager.c1());
                if (iJ < 0 || iJ2 < 0 || iJ > iJ2) {
                    return null;
                }
                return new IntRange(iJ, iJ2, 1);
            case 9:
                return uVar.s1().b();
            case 10:
                return uVar.I;
            case 11:
                uVar.f59351a.getData().getWidgetItem();
                return null;
            case 12:
                IFeatureFlags iFeatureFlags = uVar.g3;
                iFeatureFlags.getClass();
                String value2 = iFeatureFlags.getValue("im_pdp_ard_changes");
                if (value2 != null) {
                    str = value2;
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(str, false));
            default:
                d0 d0Var = uVar.z3;
                if (d0Var != null) {
                    return Boolean.valueOf(d0Var.h());
                }
                Intrinsics.l("themeManager");
                throw null;
        }
    }
}
