package in.swiggy.android.mxn.grid.nativemxn;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends u implements in.swiggy.android.widget_item_dinersone_restaurant_kit.h {
    public final IFeatureFlags L4;
    public in.swiggy.swiggy.mxn_kit.dineout.a M4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(GridEntity gridEntity, in.swiggy.android.mvvm.e eVar, AnalyticsData analyticsData, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, IFeatureFlags iFeatureFlags, dagger.b bVar, dagger.b bVar2, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.mndutils.interfaces.p pVar, io.reactivex.internal.disposables.a aVar2, in.swiggy.android.differentialapps.b bVar3, MutableLiveData mutableLiveData, in.swiggy.android.mxn.utils.extras.a aVar3, BusinessLine businessLine, ThemeType themeType, Function0 function0, HashMap map, HashMap map2, in.swiggy.android.viewmodelfactoryutils.b bVar4) {
        super(gridEntity, eVar, analyticsData, kVar, dVar, aVar, cVar, iFeatureFlags, bVar, bVar2, kVar2, pVar, aVar2, bVar3, mutableLiveData, aVar3, businessLine, themeType, function0, map, map2, bVar4, 8388608);
        gridEntity.getClass();
        eVar.getClass();
        analyticsData.getClass();
        kVar.getClass();
        dVar.getClass();
        aVar.getClass();
        cVar.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        bVar2.getClass();
        kVar2.getClass();
        pVar.getClass();
        aVar2.getClass();
        bVar3.getClass();
        mutableLiveData.getClass();
        businessLine.getClass();
        themeType.getClass();
        this.L4 = iFeatureFlags;
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant_kit.h
    public final void X(in.swiggy.swiggy.mxn_kit.dineout.a aVar) {
        this.M4 = aVar;
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.u, in.swiggy.android.mxn.grid.basevm.d, in.swiggy.android.landingkit.viewmodels.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.I) {
            if (obj instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.h) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.widget_item_dinersone_restaurant_kit.h) it.next()).X(this.M4);
        }
    }
}
