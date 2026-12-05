package in.swiggy.android.restaurantlistingpage.repeatitems;

import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableInt;
import androidx.work.impl.model.p;
import com.google.android.material.shape.m;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.dls.componentkit.menuitem.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends g {
    public final boolean c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ListingMenuItem listingMenuItem, AnalyticsData analyticsData, io.reactivex.disposables.a aVar, int i2, HashMap map, RequestContextMetadata requestContextMetadata, HorizontalDishItemSource horizontalDishItemSource, in.swiggy.android.apputils.configurablerating.b bVar, boolean z) {
        super(listingMenuItem, analyticsData, aVar, i2, map, requestContextMetadata, horizontalDishItemSource, bVar);
        horizontalDishItemSource.getClass();
        this.c0 = z;
    }

    @Override // in.swiggy.android.restaurantlistingpage.repeatitems.g
    public final List d(MenuItem menuItem, Restaurant restaurant) {
        Drawable drawableF;
        String str;
        menuItem.getClass();
        restaurant.getClass();
        ArrayList arrayList = new ArrayList();
        a(arrayList);
        if (arrayList.size() < 1) {
            int i2 = menuItem.itemLevelDiscount;
            if (i2 == 1 || i2 == 3) {
                if (i2 != 1) {
                    drawableF = i2 != 3 ? g().f(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1) : g().f(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1);
                } else {
                    drawableF = g().f(in.swiggy.dls.componentkit.f.dls_ck_ic_b1g1);
                }
                arrayList.add(new r(drawableF));
            }
            RibbonData ribbonData = menuItem.ribbonData;
            if (ribbonData == null || (str = ribbonData.mText) == null) {
                str = "";
            }
            if (menuItem.isBestSeller.booleanValue() || (str.length() > 0 && "Bestseller".equalsIgnoreCase(str))) {
                arrayList.add(new r(g().f(in.swiggy.dls.componentkit.f.dls_ck_ic_bestseller)));
                return arrayList;
            }
        }
        return arrayList;
    }

    @Override // in.swiggy.android.restaurantlistingpage.repeatitems.g
    public final String f() {
        return "search/ordered_times_";
    }

    @Override // in.swiggy.android.restaurantlistingpage.repeatitems.g
    public final void j() {
        h();
        m mVar = new m();
        float fS = g().s(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        mVar.h(fS);
        mVar.j(fS, 0);
        mVar.d(fS);
        mVar.f(fS);
        this.V.f(mVar.a());
    }

    @Override // in.swiggy.android.restaurantlistingpage.repeatitems.g
    public final void m() {
        this.K = ((in.swiggy.android.commons.utils.contextservice.b) c()).b.d();
        int iN = g().n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
        int iN2 = g().n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        int iN3 = g().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        int i2 = a.f62865a[this.f62879g.ordinal()];
        ObservableInt observableInt = this.P;
        ObservableInt observableInt2 = this.O;
        ObservableInt observableInt3 = this.N;
        ObservableInt observableInt4 = this.M;
        if (i2 == 1) {
            this.L = this.c0 ? Integer.valueOf(this.K - com.google.android.play.core.appupdate.b.Q(34.0f, ((in.swiggy.android.commons.utils.contextservice.b) c()).f31949a)) : null;
            observableInt4.f(iN);
            observableInt3.f(iN);
            observableInt2.f(iN);
            observableInt.f(iN2);
            return;
        }
        if (i2 != 2) {
            p.j();
            return;
        }
        this.L = Integer.valueOf(this.K - com.google.android.play.core.appupdate.b.Q(34.0f, ((in.swiggy.android.commons.utils.contextservice.b) c()).f31949a));
        observableInt4.f(iN3);
        observableInt3.f(iN);
        observableInt2.f(iN3);
        observableInt.f(iN3);
    }
}
