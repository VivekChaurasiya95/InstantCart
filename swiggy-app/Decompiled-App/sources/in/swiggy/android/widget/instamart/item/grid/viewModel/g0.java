package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.instamart.item.component.HorizontalOpenItemComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 extends w1 {
    public final in.swiggy.android.widget.instamart.item.dependencies.a A0;
    public final List C0;
    public final IMProductWithAnalytics Z;
    public final BusinessLine c0;
    public final int c1;
    public final InstamartProduct e1;
    public final Function0 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function1 function1, kotlin.jvm.functions.d dVar, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function2, ObservableInt observableInt, boolean z, boolean z2, in.swiggy.android.widget.instamart.item.dependencies.a aVar3) {
        super(iMProductWithAnalytics, analyticsData, function1, dVar, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, null, aVar2, ItemCollectionCard.ViewType.VIEW_TYPE_TOP_N_ITEMS.INSTANCE, cVar, yVar, kVar2, function2, observableInt, z, z2, aVar3, 6291456);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        cVar.getClass();
        kVar2.getClass();
        observableInt.getClass();
        aVar3.getClass();
        this.Z = iMProductWithAnalytics;
        this.c0 = businessLine;
        this.p0 = function0;
        this.A0 = aVar3;
        this.C0 = kotlin.collections.a0.j("InstamartAssets/Bleed%20Blue/1.png", "InstamartAssets/Bleed%20Blue/2.png", "InstamartAssets/Bleed%20Blue/3.png", "InstamartAssets/Bleed%20Blue/4.png", "InstamartAssets/Bleed%20Blue/5.png", "InstamartAssets/Bleed%20Blue/6.png", "InstamartAssets/Bleed%20Blue/7.png", "InstamartAssets/Bleed%20Blue/8.png", "InstamartAssets/Bleed%20Blue/9.png", "InstamartAssets/Bleed%20Blue/10.png", "InstamartAssets/Bleed%20Blue/11.png", "InstamartAssets/Bleed%20Blue/12.png", "InstamartAssets/Bleed%20Blue/13.png", "InstamartAssets/Bleed%20Blue/14.png", "InstamartAssets/Bleed%20Blue/15.png");
        this.c1 = bVar.f74366c;
        this.e1 = iMProductWithAnalytics.getItem();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final in.swiggy.dls.im.componentkit.items.n0 F1() {
        String strF = in.swiggy.android.instamart.utils.b.f(in.swiggy.android.instamart.utils.b.e(this.Z.getItem()));
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.A0;
        in.swiggy.android.commonsui.utils.dls.j jVar = aVar.f74128f;
        in.swiggy.android.mvvm.services.k kVar = aVar.f74130h;
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(strF, in.swiggy.android.commonsui.utils.dls.j.a(jVar, this.c0, Integer.valueOf(kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_open_collection_width)), Integer.valueOf(kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_open_collection_height)), false, false, 1010), in.swiggy.android.commonsui.utils.dls.i.c(aVar.f74129g, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24));
        List list = this.C0;
        int size = list.size();
        int i2 = this.c1;
        String str = (i2 < 0 || i2 >= size) ? null : (String) list.get(i2);
        in.swiggy.dls.im.componentkit.items.n0 n0VarF1 = super.F1();
        InstamartProduct instamartProduct = this.e1;
        return in.swiggy.dls.im.componentkit.items.n0.a(n0VarF1, eVar, s1(), null, null, null, instamartProduct.getBrand(), null, 0, Q0(K1()), null, null, null, instamartProduct.getVariations().size() > 1, new f(this, 2), null, str, null, null, null, false, null, null, null, null, false, null, false, false, null, null, null, null, null, false, null, null, -402784292, -33, 15);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final in.swiggy.android.dls.addbutton.w K1() {
        return new in.swiggy.android.dls.addbutton.v(in.swiggy.android.dls.addbutton.r.f43982c);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.A0;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final List f1(View view) {
        view.getClass();
        ArrayList arrayList = new ArrayList();
        HorizontalOpenItemComponent horizontalOpenItemComponent = view instanceof HorizontalOpenItemComponent ? (HorizontalOpenItemComponent) view : null;
        if (horizontalOpenItemComponent == null) {
            return arrayList;
        }
        arrayList.add(new in.swiggy.android.mndutils.model.j(horizontalOpenItemComponent.getEntryView(), "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"));
        return arrayList;
    }
}
