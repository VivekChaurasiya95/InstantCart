package in.swiggy.android.listingkit.handlers;

import androidx.databinding.ObservableInt;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.clusterwidget.h;
import in.swiggy.android.commonsui.model.f;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.feature.home.model.dynamicinfov2.StaggeredRefreshInfo;
import in.swiggy.android.widget.rxcards.viewmodels.l;
import in.swiggy.dls.componentkit.snackbar.datamodels.g;
import in.swiggy.koordinates.core.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface c {
    static /* synthetic */ void o0(c cVar, String str, String str2, String str3, String str4, ArrayList arrayList, int i2) {
        if ((i2 & 64) != 0) {
            str4 = null;
        }
        cVar.D3(str, str2, str3, str4, arrayList);
    }

    default void B() {
    }

    default void D3(String str, String str2, String str3, String str4, ArrayList arrayList) {
        str2.getClass();
    }

    default void I0(boolean z) {
    }

    default void I2(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar) {
        cVar.getClass();
        aVar.getClass();
    }

    default void J1(RestaurantEntity restaurantEntity, Map map, e eVar, Map map2, l lVar) {
        restaurantEntity.getClass();
        eVar.getClass();
    }

    default void T(StaggeredRefreshInfo staggeredRefreshInfo, String str) {
        staggeredRefreshInfo.getClass();
        str.getClass();
    }

    default void U1(List list, boolean z, int i2, int i3, ObservableInt observableInt, int[] iArr, ObservableInt observableInt2, boolean z2) {
        list.getClass();
        observableInt.getClass();
    }

    default void V2(String str) {
        str.getClass();
    }

    default void a1() {
    }

    default boolean a3(String str) {
        return false;
    }

    default void d1() {
    }

    default void e0(PopupInfo popupInfo) {
        popupInfo.getClass();
    }

    default void h(g gVar) {
    }

    default void h1(StaggeredRefreshInfo staggeredRefreshInfo) {
        staggeredRefreshInfo.getClass();
    }

    default void i3(String str) {
        str.getClass();
    }

    default void l0(boolean z) {
    }

    default void l2(String str, String str2, boolean z) {
        str.getClass();
    }

    default void r3(String str, in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar) {
        str.getClass();
    }

    default void s0(boolean z) {
    }

    default void s2(in.swiggy.android.commonsui.model.b bVar, BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        themeType.getClass();
    }

    default String t() {
        return "";
    }

    default void t2(f fVar) {
    }

    default void x0(String str, RequestMode requestMode) {
        requestMode.getClass();
    }

    default void z2(int i2) {
    }

    default void D2() {
    }

    default void v0(in.swiggy.android.widget.instamart.item.grid.viewModel.e eVar) {
    }

    default void X0(String str, h hVar) {
    }

    default void h2(String str, ArrayList arrayList, String str2, in.swiggy.android.feature.collection.compose.b bVar) {
    }
}
