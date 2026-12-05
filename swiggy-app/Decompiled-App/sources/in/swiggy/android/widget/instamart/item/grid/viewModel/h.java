package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imCart.models.discount.BxGyOfferStatus;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.ListingVariantDisplayStyle;
import in.swiggy.android.instamart_base.product.ListingVariantInfo;
import in.swiggy.android.instamart_base.product.ListingVariantOption;
import in.swiggy.android.instamart_base.product.StealDealInfo;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends m1 {
    public final in.swiggy.android.imCart.u r2;
    public final ItemType s2;
    public boolean t2;
    public boolean u2;
    public final ObservableBoolean v2;
    public final String w2;
    public final IMProductWithAnalytics x2;
    public final Lazy y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function2 function2, kotlin.jvm.functions.d dVar, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, WidgetVariant widgetVariant, in.swiggy.android.imCart.y yVar, in.swiggy.android.imCart.u uVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.listingkit.handlers.c cVar2, Function1 function3, ObservableInt observableInt, in.swiggy.android.widget.instamart.item.dependencies.a aVar3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, ThemeType themeType, int i4, int i5) {
        super(iMProductWithAnalytics, analyticsData, function2, dVar, function1, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, aVar2, cVar, widgetVariant, yVar, kVar2, cVar2, function3, observableInt, aVar3, z, z2, z3, z4, z5, themeType, i4, i5, 0);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        cVar.getClass();
        widgetVariant.getClass();
        uVar.getClass();
        kVar2.getClass();
        observableInt.getClass();
        aVar3.getClass();
        themeType.getClass();
        this.r2 = uVar;
        this.s2 = ItemType.BXGY_FREEBIE;
        this.u2 = true;
        this.v2 = new ObservableBoolean(true);
        this.w2 = str;
        this.x2 = iMProductWithAnalytics;
        this.y2 = LazyKt.lazy(new f(aVar3, 0));
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.m1, in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final in.swiggy.dls.im.componentkit.models.j J2(ListingVariantInfo listingVariantInfo, String str, boolean z) {
        String quantityPrimaryDescription;
        if (listingVariantInfo == null) {
            Variation variationR0 = R0();
            ListingVariantInfo listingVariantInfo2 = null;
            if (variationR0 != null && (quantityPrimaryDescription = variationR0.getQuantityPrimaryDescription()) != null) {
                if (StringsKt.T(quantityPrimaryDescription)) {
                    quantityPrimaryDescription = null;
                }
                if (quantityPrimaryDescription != null) {
                    listingVariantInfo2 = new ListingVariantInfo(ListingVariantDisplayStyle.DISPLAY_STYLE_WITH_TEXT, kotlin.collections.z.c(new ListingVariantOption(str == null ? "" : str, quantityPrimaryDescription)));
                }
            }
            listingVariantInfo = listingVariantInfo2;
        }
        return super.J2(listingVariantInfo, str, z);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final ItemType X0() {
        return this.s2;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:60:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:87:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:? A[LOOP:3: B:55:0x00f2->B:89:?, LOOP_END, SYNTHETIC] */
    public final void Y2() {
        Iterator it;
        StealDealInfo stealDealInfo;
        StealDealInfo stealDealInfo2;
        String offerId;
        Map map;
        Variation variationR0 = R0();
        in.swiggy.android.imCart.u uVar = this.r2;
        BxGyOfferStatus bxGyOfferStatus = null;
        in.swiggy.android.imCart.models.discount.a aVar = (variationR0 == null || (stealDealInfo2 = variationR0.getStealDealInfo()) == null || (offerId = stealDealInfo2.getOfferId()) == null || (map = (Map) uVar.f52467k.getValue()) == null) ? null : (in.swiggy.android.imCart.models.discount.a) map.get(offerId);
        Variation variationR1 = R0();
        String spinId = variationR1 != null ? variationR1.getSpinId() : null;
        Variation variationR2 = R0();
        String offerId2 = (variationR2 == null || (stealDealInfo = variationR2.getStealDealInfo()) == null) ? null : stealDealInfo.getOfferId();
        Map map2 = (Map) uVar.f52465i.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map2.entrySet()) {
            if (((in.swiggy.android.imCart.h) entry.getKey()).f52338a.equals(offerId2)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            ((in.swiggy.android.imCart.i) obj).getClass();
            arrayList.add(obj);
        }
        in.swiggy.android.imCart.i iVar = (offerId2 == null || spinId == null) ? null : (in.swiggy.android.imCart.i) map2.get(new in.swiggy.android.imCart.h(offerId2, spinId));
        boolean z = spinId != null && ((Set) uVar.f52463g.getValue()).contains(spinId);
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((in.swiggy.android.imCart.i) it2.next()).f52369a) {
                        bxGyOfferStatus = BxGyOfferStatus.CLAIMED;
                    }
                } else if (arrayList.isEmpty()) {
                    it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!((in.swiggy.android.imCart.i) it.next()).f52369a) {
                                bxGyOfferStatus = BxGyOfferStatus.UNLOCKED;
                            }
                        } else if (aVar != null) {
                            bxGyOfferStatus = aVar.f52396a;
                        }
                    }
                } else if (aVar != null) {
                    bxGyOfferStatus = aVar.f52396a;
                }
            }
        } else if (arrayList.isEmpty()) {
            it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!((in.swiggy.android.imCart.i) it.next()).f52369a) {
                        bxGyOfferStatus = BxGyOfferStatus.UNLOCKED;
                    }
                } else if (aVar != null) {
                    bxGyOfferStatus = aVar.f52396a;
                }
            }
        } else if (aVar != null) {
            bxGyOfferStatus = aVar.f52396a;
        }
        int i2 = bxGyOfferStatus == null ? -1 : g.f74209a[bxGyOfferStatus.ordinal()];
        ObservableBoolean observableBoolean = this.v2;
        if (i2 == 1) {
            this.u2 = true;
            observableBoolean.f(false);
            this.t2 = false;
        } else if (i2 != 2) {
            this.u2 = false;
            observableBoolean.f(true);
            this.t2 = false;
        } else {
            this.t2 = false;
            observableBoolean.f(true);
        }
        if (z) {
            this.t2 = true;
            observableBoolean.f(false);
        }
        if (iVar != null) {
            this.t2 = iVar.f52369a;
            observableBoolean.f(false);
        }
        this.U.f(l2());
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1, in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        LifecycleOwner lifecycleOwner2;
        LifecycleCoroutineScope lifecycleScope2;
        LifecycleOwner lifecycleOwner3;
        LifecycleCoroutineScope lifecycleScope3;
        super.init();
        Y2();
        WeakReference<LifecycleOwner> lifecycleOwner4 = getLifecycleOwner();
        if (lifecycleOwner4 != null && (lifecycleOwner3 = lifecycleOwner4.get()) != null && (lifecycleScope3 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner3)) != null) {
            kotlinx.coroutines.n.w(lifecycleScope3, null, null, new BxGyFreebieViewModel$init$1(this, null), 3);
        }
        WeakReference<LifecycleOwner> lifecycleOwner5 = getLifecycleOwner();
        if (lifecycleOwner5 != null && (lifecycleOwner2 = lifecycleOwner5.get()) != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2)) != null) {
            kotlinx.coroutines.n.w(lifecycleScope2, null, null, new BxGyFreebieViewModel$init$2(this, null), 3);
        }
        WeakReference<LifecycleOwner> lifecycleOwner6 = getLifecycleOwner();
        if (lifecycleOwner6 == null || (lifecycleOwner = lifecycleOwner6.get()) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            return;
        }
        kotlinx.coroutines.n.w(lifecycleScope, null, null, new BxGyFreebieViewModel$init$3(this, null), 3);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.m1, in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final in.swiggy.dls.im.componentkit.items.n0 l2() {
        in.swiggy.dls.im.componentkit.items.n0 n0VarL2 = super.l2();
        boolean z = this.t2;
        boolean z2 = this.u2;
        return in.swiggy.dls.im.componentkit.items.n0.a(n0VarL2, null, null, null, null, null, null, null, 0, null, new BxGyFreebieViewModel$buildDataModel$2(1, this, h.class, "handleBxGyItemClick", "handleBxGyItemClick(Landroid/view/View;)V", 0), null, null, false, null, null, null, null, null, null, false, null, null, null, null, false, null, false, false, null, null, null, null, new in.swiggy.dls.im.componentkit.items.b(z, this.v2, new e(this, 0), z2), false, null, null, -262145, 2147450879, 15);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.m1, in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final int p2(in.swiggy.dls.im.componentkit.items.n0 n0Var) {
        in.swiggy.dls.im.componentkit.items.e eVar;
        int lineCount;
        List list;
        n0Var.getClass();
        Function0 function0 = n0Var.y;
        int iN2 = 0;
        if (function0 == null || (eVar = (in.swiggy.dls.im.componentkit.items.e) function0.invoke()) == null) {
            return 0;
        }
        int iT2 = t2();
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.A0;
        in.swiggy.android.mvvm.services.k kVar = aVar.f74130h;
        in.swiggy.android.mvvm.services.k kVar2 = aVar.f74130h;
        int iN = kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp) + iT2;
        in.swiggy.dls.im.componentkit.models.j jVar = n0Var.e0;
        boolean z = (jVar == null || (list = jVar.f84229a) == null || !(list.isEmpty() ^ true)) ? false : true;
        if (z) {
            iN += kVar2.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_23dp);
        }
        String str = n0Var.f83921k;
        boolean z2 = str == null || StringsKt.T(str);
        if (!z2) {
            if (z) {
                iN += kVar2.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
            }
            iN = (kVar2.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp) * 2) + N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_21dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_22dp) + iN;
        }
        TextStyleV2 textStyleV2 = eVar.f83804a;
        if (textStyleV2 == null) {
            return iN;
        }
        if (!z2) {
            iN += kVar2.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
        }
        float fS = r2() > 410.0f ? kVar2.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp) : kVar2.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
        String str2 = n0Var.f83918h;
        int iV2 = v2();
        Typeface typefaceA = ((in.swiggy.android.commonsui.view.fonts.d) aVar.f74127e.get()).a(Font.DLSGilroyMedium);
        float fK = kVar2.k(textStyleV2);
        typefaceA.getClass();
        if (iV2 <= 0) {
            lineCount = 1;
        } else {
            TextPaint textPaint = new TextPaint();
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(fS);
            textPaint.setTypeface(typefaceA);
            textPaint.setLetterSpacing(fK);
            lineCount = new StaticLayout(str2, textPaint, iV2, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
        }
        int iMin = Math.min(2, lineCount);
        if (iMin != 0) {
            iN2 = iMin != 1 ? N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_33dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_35dp) : N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_17dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_18dp);
        }
        return iN + iN2;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final Map u1(LinkedHashMap linkedHashMap) {
        StealDealInfo stealDealInfo;
        String offerId;
        in.swiggy.android.imCart.models.discount.a aVar;
        BxGyOfferStatus bxGyOfferStatus;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        Variation variationR0 = R0();
        if (variationR0 != null && (stealDealInfo = variationR0.getStealDealInfo()) != null && (offerId = stealDealInfo.getOfferId()) != null) {
            Map map = (Map) this.r2.f52467k.getValue();
            String str = "LOCKED";
            if (map != null && (aVar = (in.swiggy.android.imCart.models.discount.a) map.get(offerId)) != null && (bxGyOfferStatus = aVar.f52396a) != null) {
                int i2 = in.swiggy.android.imCart.models.discount.b.f52397a[bxGyOfferStatus.ordinal()];
                if (i2 == 1) {
                    str = "UNLOCKED";
                } else if (i2 == 2) {
                    str = "CLAIMED";
                } else if (i2 != 3) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
            }
            linkedHashMap2.put("BxGy_offer_state", str);
        }
        return linkedHashMap2;
    }
}
