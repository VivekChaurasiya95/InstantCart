package in.swiggy.android.widget.instamart.item.grid.viewModel;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.dls.im.componentkit.items.QATagType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d1 extends w1 {
    public final BusinessLine A0;
    public final Function0 C0;
    public final IMProductWithAnalytics Z;
    public final AnalyticsData c0;
    public final in.swiggy.android.widget.grid.meals.view.di.a c1;
    public final in.swiggy.android.widget.instamart.item.dependencies.a e1;
    public final ObservableField g1;
    public final in.swiggy.android.widget.grid.open.item.v4.compose.a p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function2 function2, androidx.compose.animation.graphics.res.e eVar, in.swiggy.android.widget.grid.open.item.v4.compose.a aVar, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar2, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.commonsui.exoplayerpool.c cVar, WidgetVariant widgetVariant, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function1, ObservableInt observableInt, boolean z, boolean z2, in.swiggy.android.widget.instamart.item.dependencies.a aVar3) {
        super(iMProductWithAnalytics, analyticsData, new c1(0, function2), eVar, kVar, i2, i3, aVar2, str, map, businessLine, bVar, function0, null, null, ItemCollectionCard.ViewType.VIEW_TYPE_OPEN_ITEM_COLLECTION_V3.INSTANCE, cVar, yVar, kVar2, function1, observableInt, z, z2, aVar3, 6291456);
        j4.t(iMProductWithAnalytics, kVar, aVar2, str, businessLine);
        cVar.getClass();
        widgetVariant.getClass();
        kVar2.getClass();
        observableInt.getClass();
        aVar3.getClass();
        this.Z = iMProductWithAnalytics;
        this.c0 = analyticsData;
        this.p0 = aVar;
        this.A0 = businessLine;
        this.C0 = function0;
        this.c1 = in.swiggy.dls.im.componentkit.items.x.f84194e;
        this.e1 = aVar3;
        this.g1 = new ObservableField();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final void B1() {
        this.g1.f(F1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final in.swiggy.dls.im.componentkit.items.n0 F1() {
        char c2;
        String quantityPrimaryDescription;
        QATagType qATagType;
        String quantityPrimaryDescription2;
        Variation variation = this.s;
        Variation variation2 = null;
        final int i2 = 0;
        IMProductWithAnalytics iMProductWithAnalytics = this.Z;
        if (variation == null) {
            InstamartProduct item = iMProductWithAnalytics.getItem();
            if (!in.swiggy.android.dagger.n0.A(item)) {
                Iterator<T> it = item.getVariations().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        variation = item.getVariations().get(0);
                        break;
                    }
                    Variation variation3 = (Variation) it.next();
                    if (variation3.isListingVariant()) {
                        variation = variation3;
                        break;
                    }
                }
            } else {
                variation = null;
            }
        }
        String strF = in.swiggy.android.instamart.utils.b.f(variation);
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.e1;
        in.swiggy.android.commonsui.utils.dls.j jVar = aVar.f74128f;
        in.swiggy.android.mvvm.services.k kVar = aVar.f74130h;
        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, this.A0, Integer.valueOf(kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_open_collection_width)), Integer.valueOf(kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_open_collection_height)), false, false, 1010);
        boolean zO = com.facebook.appevents.j.O(aVar.f74126d.getValue("enable_quick_pdp_image_optimization"), false);
        in.swiggy.android.commonsui.utils.dls.i iVar = aVar.f74129g;
        final char c3 = 1;
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(strF, aVarA, zO ? in.swiggy.android.commonsui.utils.dls.i.e(iVar, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, true, BucketKey$BucketKeyValue.MODERATE_HIGH, BusinessLine.Instamart) : in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24));
        in.swiggy.dls.im.componentkit.items.n0 n0VarF1 = super.F1();
        String brand = iMProductWithAnalytics.getItem().getBrand();
        boolean z = iMProductWithAnalytics.getItem().getVariations().size() > c3 ? c3 : 0;
        in.swiggy.android.dls.addbutton.g gVarA = in.swiggy.android.dls.addbutton.g.a(Q0(K1()), null, 0, Intrinsics.e(aVar.f74126d.getValue("add_to_cart_button_3x2_srp"), "green") ? AddItemButtonV2Variant.PRIMARY_BACKGROUND : AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT, 261119);
        Variation variation4 = this.s;
        if (variation4 == null) {
            InstamartProduct item2 = iMProductWithAnalytics.getItem();
            if (!in.swiggy.android.dagger.n0.A(item2)) {
                Iterator<T> it2 = item2.getVariations().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        variation2 = item2.getVariations().get(0);
                        break;
                    }
                    Variation variation5 = (Variation) it2.next();
                    if (variation5.isListingVariant()) {
                        variation2 = variation5;
                        break;
                    }
                }
            }
            variation4 = variation2;
        }
        boolean z2 = (iMProductWithAnalytics.getItem().isAvailable() && iMProductWithAnalytics.getItem().getInStock()) ? c3 : 0;
        List<Variation> variations = iMProductWithAnalytics.getItem().getVariations();
        if (!(variations instanceof Collection) || !variations.isEmpty()) {
            Iterator<T> it3 = variations.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    c2 = 0;
                    break;
                }
                List<String> attributeTags = ((Variation) it3.next()).getAttributeTags();
                if (attributeTags != null && ((attributeTags.isEmpty() ? 1 : 0) ^ c3) == c3) {
                    c2 = c3;
                    break;
                }
            }
        } else {
            c2 = 0;
            break;
        }
        char c4 = (iMProductWithAnalytics.getItem().getShowQuantity() || c2 == 0) ? c3 : (char) 0;
        ArrayList arrayList = new ArrayList();
        if (c4 != 0) {
            if (variation4 == null || (quantityPrimaryDescription2 = variation4.getQuantityPrimaryDescription()) == null) {
                quantityPrimaryDescription2 = "";
            }
            arrayList.add(new in.swiggy.dls.im.componentkit.items.t0(quantityPrimaryDescription2, (iMProductWithAnalytics.getItem().getVariations().size() <= c3 || z2 == 0) ? QATagType.SINGLE_QUANTITY : QATagType.MULTIPLE_QUANTITY));
        }
        if (c2 != 0) {
            Iterator<T> it4 = iMProductWithAnalytics.getItem().getVariations().iterator();
            while (it4.hasNext()) {
                List<String> attributeTags2 = ((Variation) it4.next()).getAttributeTags();
                if (attributeTags2 != null) {
                    Iterator<T> it5 = attributeTags2.iterator();
                    while (it5.hasNext()) {
                        arrayList.add(new in.swiggy.dls.im.componentkit.items.t0((String) it5.next(), QATagType.ATTRIBUTES));
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it6 = arrayList.iterator();
            do {
                if (!it6.hasNext()) {
                    CollectionsKt.s0(new in.swiggy.android.feature.address.a(23), CollectionsKt.E0(CollectionsKt.H0(arrayList)));
                    break;
                }
                qATagType = ((in.swiggy.dls.im.componentkit.items.t0) it6.next()).b;
                if (qATagType == QATagType.SINGLE_QUANTITY) {
                    break;
                }
            } while (qATagType != QATagType.MULTIPLE_QUANTITY);
        } else {
            CollectionsKt.s0(new in.swiggy.android.feature.address.a(23), CollectionsKt.E0(CollectionsKt.H0(arrayList)));
            break;
        }
        int size = arrayList.size();
        List listC = arrayList;
        if (size > c3) {
            listC = kotlin.collections.z.c(CollectionsKt.U(arrayList));
        }
        return in.swiggy.dls.im.componentkit.items.n0.a(n0VarF1, eVar, null, null, null, null, brand, (variation == null || (quantityPrimaryDescription = variation.getQuantityPrimaryDescription()) == null) ? "" : quantityPrimaryDescription, 0, gVarA, new e(this, 4), null, null, z, new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.b1
            public final /* synthetic */ d1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                d1 d1Var = this.b;
                switch (i3) {
                    case 0:
                        d1Var.y1(d1Var.Z);
                        break;
                    default:
                        d1Var.z1(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, null);
                        d1Var.y1(new IMProductWithAnalytics(d1Var.Z.getItem(), d1Var.c0, null, null, null, false, 60, null));
                        break;
                }
                return Unit.f87273a;
            }
        }, null, null, new in.swiggy.dls.im.componentkit.items.s0(listC, new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.b1
            public final /* synthetic */ d1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = c3;
                d1 d1Var = this.b;
                switch (i3) {
                    case 0:
                        d1Var.y1(d1Var.Z);
                        break;
                    default:
                        d1Var.z1(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, null);
                        d1Var.y1(new IMProductWithAnalytics(d1Var.Z.getItem(), d1Var.c0, null, null, null, false, 60, null));
                        break;
                }
                return Unit.f87273a;
            }
        }, z2, false), null, this.c1, false, null, null, null, null, false, null, false, false, null, null, null, null, null, false, null, null, -403046946, -1153, 15);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final in.swiggy.android.dls.addbutton.w K1() {
        return new in.swiggy.android.dls.addbutton.v(in.swiggy.android.dls.addbutton.u.f43985c);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final InstamartProduct N1() {
        return this.Z.getItem();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.e1;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.dls.im.componentkit.items.a0 a1(Variation variation) {
        Price price;
        MaxSaverPrice maxSaverPrice;
        if (variation == null || (price = variation.getPrice()) == null || (maxSaverPrice = price.getMaxSaverPrice()) == null) {
            return null;
        }
        int price2 = maxSaverPrice.getPrice();
        int mov = maxSaverPrice.getMov();
        String discount = maxSaverPrice.getDiscount();
        if (discount == null) {
            discount = "";
        }
        return new in.swiggy.dls.im.componentkit.items.a0(price2, mov, discount, this.r.b, variation.getInStock(), true, null, null, null, 1952);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final String a2(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        return "";
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final ObservableField b2() {
        return this.g1;
    }

    public final void onClick() {
        ArrayList arrayListX = null;
        Map mapZ1 = z1(EventType.CLICK, null);
        BusinessLine businessLine = BusinessLine.Instamart;
        AnalyticsData analyticsData = this.c0;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        businessLine.getClass();
        if (mapZ1 != null) {
            HashMap mapR = androidx.appcompat.widget.a1.r(mapZ1);
            if (screenName != null) {
                mapR.put("screenName", screenName);
            }
            arrayListX = in.swiggy.android.dagger.n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
            mapR.remove("storeId");
            arrayListX.add(mapR);
        }
        this.p0.invoke(this.Z, arrayListX);
    }
}
