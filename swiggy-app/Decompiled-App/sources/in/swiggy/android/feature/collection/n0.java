package in.swiggy.android.feature.collection;

import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class n0 extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.common.base.k f48079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f48080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.b f48081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.discovery.pageskeleton.datamanager.b f48082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f48083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f48084i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f48085j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MediatorLiveData f48086k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MediatorLiveData f48087l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableArrayList f48088m;
    public List n;
    public in.swiggy.android.searchcommons.tabs.k o;
    public Tab p;
    public Tab q;
    public final in.swiggy.android.listingkit.c r;
    public final ObservableBoolean s;
    public final ObservableBoolean t;
    public in.swiggy.dls.componentkit.tabs.h u;
    public final ObservableInt v;

    public n0(com.google.common.base.k kVar) {
        kVar.getClass();
        this.f48079d = kVar;
        this.f48080e = new ObservableBoolean(false);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.f48086k = mediatorLiveData;
        this.f48087l = mediatorLiveData;
        this.f48088m = new ObservableArrayList();
        this.r = new in.swiggy.android.listingkit.c();
        this.s = new ObservableBoolean();
        this.t = new ObservableBoolean(false);
        this.v = new ObservableInt(23);
    }

    public final String R3() {
        String title;
        Tab tab = this.q;
        return (tab == null || (title = tab.getTitle()) == null) ? "" : title;
    }

    public final String S3() {
        BottomBarEntity bottomBarEntity;
        BottomBarInfo data;
        CTA cta;
        String link;
        List list = this.n;
        return (list == null || (bottomBarEntity = (BottomBarEntity) CollectionsKt.W(0, list)) == null || (data = bottomBarEntity.getData()) == null || (cta = data.getCta()) == null || (link = cta.getLink()) == null) ? "" : link;
    }

    public final in.swiggy.android.mndutils.model.l T3() {
        ArrayList arrayList = new ArrayList();
        List<BottomBarEntity> list = this.n;
        if (list != null) {
            for (BottomBarEntity bottomBarEntity : list) {
                String title = bottomBarEntity.getData().getTitle();
                String str = "";
                if (title == null) {
                    title = "";
                }
                String link = bottomBarEntity.getData().getCta().getLink();
                if (link != null) {
                    str = link;
                }
                arrayList.add(new in.swiggy.android.mndutils.model.k(title, str));
            }
        }
        return new in.swiggy.android.mndutils.model.l(arrayList);
    }

    public final ObservableBoolean U3() {
        return this.t;
    }

    public final boolean V3() {
        Bundle bundle = this.f57508a;
        return Intrinsics.e(bundle != null ? bundle.getString("tags", "") : null, CollectionType.QUICKS_OFFERZONE.getValue());
    }

    public final void W3(List list) {
        ArrayList arrayListS = androidx.activity.a.s(list);
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            BottomBarEntity bottomBarEntity = (BottomBarEntity) obj;
            String strValueOf = String.valueOf(i2);
            String title = bottomBarEntity.getData().getTitle();
            String str = title == null ? "" : title;
            String subTitle = bottomBarEntity.getData().getSubTitle();
            String str2 = subTitle == null ? "" : subTitle;
            boolean z = i2 == 0;
            String selectedTextColor = bottomBarEntity.getData().getSelectedTextColor();
            String str3 = selectedTextColor == null ? "" : selectedTextColor;
            String unSelectedTextColor = bottomBarEntity.getData().getUnSelectedTextColor();
            String str4 = unSelectedTextColor == null ? "" : unSelectedTextColor;
            String selectedTextColor2 = bottomBarEntity.getData().getSelectedTextColor();
            String str5 = selectedTextColor2 == null ? "" : selectedTextColor2;
            String unSelectedTextColor2 = bottomBarEntity.getData().getUnSelectedTextColor();
            String str6 = unSelectedTextColor2 == null ? "" : unSelectedTextColor2;
            String selectedAssetId = bottomBarEntity.getData().getSelectedAssetId();
            Tab tab = new Tab(strValueOf, str, z, "", "", str3, str4, str5, str6, selectedAssetId == null ? "" : selectedAssetId, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -2048, 15, null);
            String title2 = bottomBarEntity.getData().getTitle();
            in.swiggy.android.searchcommons.tabs.k kVar = new in.swiggy.android.searchcommons.tabs.k(tab, title2 == null ? "" : title2, i2 == 0, 0, null, new CollectionTabViewModel$populateData$1$tabVM$1(2, this, n0.class, "tabItemClickHandler", "tabItemClickHandler(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;Lin/swiggy/android/searchcommons/tabs/SearchTabItemViewModelUX4;)V", 0), 200);
            kVar.u = true;
            dagger.b bVar = this.f48081f;
            if (bVar == null) {
                Intrinsics.l("searchTabItemViewModelMembersInjector");
                throw null;
            }
            bVar.injectMembers(kVar);
            arrayListS.add(kVar);
            if (tab.isSelected()) {
                Z3(tab, kVar);
            }
            i2 = i3;
        }
        ObservableArrayList observableArrayList = this.f48088m;
        observableArrayList.clear();
        observableArrayList.addAll(arrayListS);
        ObservableBoolean observableBoolean = this.s;
        observableBoolean.f(true);
        observableBoolean.b();
    }

    public final void X3(int i2) {
        BottomBarEntity bottomBarEntity;
        List list = this.n;
        if (list == null || (bottomBarEntity = (BottomBarEntity) CollectionsKt.W(i2, list)) == null) {
            return;
        }
        String strValueOf = String.valueOf(i2);
        String title = bottomBarEntity.getData().getTitle();
        if (title == null) {
            title = "";
        }
        String subTitle = bottomBarEntity.getData().getSubTitle();
        String str = subTitle == null ? "" : subTitle;
        String selectedTextColor = bottomBarEntity.getData().getSelectedTextColor();
        String str2 = selectedTextColor == null ? "" : selectedTextColor;
        String unSelectedTextColor = bottomBarEntity.getData().getUnSelectedTextColor();
        String str3 = unSelectedTextColor == null ? "" : unSelectedTextColor;
        String selectedTextColor2 = bottomBarEntity.getData().getSelectedTextColor();
        String str4 = selectedTextColor2 == null ? "" : selectedTextColor2;
        String unSelectedTextColor2 = bottomBarEntity.getData().getUnSelectedTextColor();
        String str5 = unSelectedTextColor2 == null ? "" : unSelectedTextColor2;
        String selectedAssetId = bottomBarEntity.getData().getSelectedAssetId();
        this.q = new Tab(strValueOf, title, true, "", "", str2, str3, str4, str5, selectedAssetId == null ? "" : selectedAssetId, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -2048, 15, null);
    }

    public final void Y3(boolean z, boolean z2) {
        this.f48080e.f(z);
        this.t.f(z2);
    }

    public final void Z3(Tab tab, in.swiggy.android.searchcommons.tabs.k kVar) {
        BottomBarEntity bottomBarEntity;
        BottomBarInfo data;
        CTA cta;
        String link;
        this.q = tab;
        this.o = kVar;
        List list = this.n;
        if (list == null || (bottomBarEntity = (BottomBarEntity) CollectionsKt.W(com.facebook.appevents.j.S(0, tab.getId()), list)) == null || (data = bottomBarEntity.getData()) == null || (cta = data.getCta()) == null || (link = cta.getLink()) == null) {
            return;
        }
        boolean zK = StringsKt.K(link, "instamart/reorder", false);
        ObservableInt observableInt = this.v;
        if (zK) {
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.f48082g;
            if (bVar == null) {
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            }
            if (((in.swiggy.android.discovery.datamanager.c) bVar).B()) {
                observableInt.f(0);
                return;
            }
        }
        observableInt.f(23);
    }
}
