package in.swiggy.android.mxn.gifting.grid.viewmodel;

import com.google.android.exoplayer2.util.k;
import com.swiggy.presentation.food.v2.ThemeType;
import in.swiggy.android.deeplinks.processor.DiscoveryScreenLinkProcessor;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.giftStore.ProductCardViewType;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import java.util.Set;
import kotlin.collections.a0;
import kotlin.collections.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f59324a = x0.b(q.a(in.swiggy.android.tejas.giftStore.models.a.class));
    public dagger.b b;

    public final in.swiggy.android.mxn.gifting.grid.viewmodel.section.a a(GridWidgetItem gridWidgetItem, int i2, int i3, GridLayout gridLayout, kotlin.jvm.functions.d dVar, String str, int i4, e eVar) throws Throwable {
        Throwable th;
        Object bVar;
        gridWidgetItem.getClass();
        gridLayout.getClass();
        str.getClass();
        eVar.getClass();
        if (!(gridWidgetItem instanceof in.swiggy.android.tejas.giftStore.models.a)) {
            return null;
        }
        in.swiggy.android.tejas.giftStore.models.a aVar = (in.swiggy.android.tejas.giftStore.models.a) gridWidgetItem;
        in.swiggy.android.mxn.gifting.grid.viewmodel.section.a aVar2 = new in.swiggy.android.mxn.gifting.grid.viewmodel.section.a(aVar, i2, i3, gridLayout, dVar, str, i4, eVar);
        dagger.b bVar2 = this.b;
        if (bVar2 == null) {
            Intrinsics.l("giftingItemCollectionSectionViewModelMembersInjector");
            throw null;
        }
        bVar2.injectMembers(aVar2);
        FavouriteItemStyle style = aVar.getStyle();
        if (style != null) {
            in.swiggy.swiggy.mxn_kit.common.d dVar2 = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, style.getWidth(), style.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
            eVar.g(dVar2);
            aVar2.f59344e = dVar2.e();
            aVar2.f59345f = dVar2.d();
        }
        ProductCardViewType productCardViewTypeD = aVar.d();
        int i5 = aVar2.f59344e;
        int i6 = aVar2.f59345f;
        Integer numB = aVar.b();
        b bVar3 = new b(productCardViewTypeD, i5, i6, numB != null ? numB.intValue() : i4, str, dVar, i2, i3, gridLayout.getItemOrdering(), aVar.c(), aVar.a());
        aVar2.f59343d = bVar3;
        dagger.b bVar4 = aVar2.f59342c;
        if (bVar4 == null) {
            Intrinsics.l("itemViewModelFactoryMemberInjector");
            throw null;
        }
        bVar4.injectMembers(bVar3);
        int i7 = 0;
        for (Object obj : aVar.getItems()) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                a0.p();
                throw null;
            }
            ProductCardWidgetDataModel productCardWidgetDataModel = (ProductCardWidgetDataModel) obj;
            b bVar5 = aVar2.f59343d;
            if (bVar5 == null) {
                Intrinsics.l("genericGiftingItemViewModelFactory");
                throw null;
            }
            productCardWidgetDataModel.getClass();
            String str2 = bVar5.f59314d;
            int i9 = bVar5.f59316f;
            int i10 = bVar5.f59317g;
            int i11 = bVar5.f59313c;
            GridItemOrdering gridItemOrdering = bVar5.f59318h;
            if (gridItemOrdering == null) {
                gridItemOrdering = GridItemOrdering.COLUMN_WISE;
            }
            in.swiggy.android.widget.instamart.item.kit.b bVar6 = new in.swiggy.android.widget.instamart.item.kit.b(i9, i10, i7, i11, gridItemOrdering);
            in.swiggy.android.analytics.interfaces.a aVar3 = bVar5.f59321k;
            if (aVar3 == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            k kVar = new k(productCardWidgetDataModel, str2, bVar6, aVar3, bVar5.f59315e);
            if (a.f59311a[bVar5.f59312a.ordinal()] == 1) {
                int iA = bVar5.a(productCardWidgetDataModel);
                int i12 = bVar5.b;
                String str3 = bVar5.f59314d;
                ProductCardViewType productCardViewType = bVar5.f59312a;
                ThemeType themeType = bVar5.f59319i;
                in.swiggy.android.tejas.commons.gradient.b bVar7 = bVar5.f59320j;
                GenericGiftingItemViewModelFactory$createGenericGiftingWidget$1 genericGiftingItemViewModelFactory$createGenericGiftingWidget$1 = new GenericGiftingItemViewModelFactory$createGenericGiftingWidget$1(1, bVar5, b.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;)V", 0);
                th = null;
                in.swiggy.android.giftingCart.d dVar3 = bVar5.n;
                if (dVar3 == null) {
                    Intrinsics.l(DiscoveryScreenLinkProcessor.QUERY_PARAM_OPEN_GIFTING_CART);
                    throw null;
                }
                in.swiggy.android.commonsui.exoplayerpool.c cVar = bVar5.f59322l;
                if (cVar == null) {
                    Intrinsics.l("exoPlayerProviderForGifting");
                    throw null;
                }
                bVar = new in.swiggy.android.mxn.gifting.grid.viewmodel.items.a(productCardWidgetDataModel, iA, i12, str3, themeType, productCardViewType, bVar7, kVar, genericGiftingItemViewModelFactory$createGenericGiftingWidget$1, dVar3, cVar);
            } else {
                th = null;
                int iA2 = bVar5.a(productCardWidgetDataModel);
                int i13 = bVar5.b;
                String str4 = bVar5.f59314d;
                ProductCardViewType productCardViewType2 = bVar5.f59312a;
                ThemeType themeType2 = bVar5.f59319i;
                in.swiggy.android.tejas.commons.gradient.b bVar8 = bVar5.f59320j;
                GenericGiftingItemViewModelFactory$createGenericGiftingWidget$2 genericGiftingItemViewModelFactory$createGenericGiftingWidget$2 = new GenericGiftingItemViewModelFactory$createGenericGiftingWidget$2(1, bVar5, b.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;)V", 0);
                in.swiggy.android.giftingCart.d dVar4 = bVar5.n;
                if (dVar4 == null) {
                    Intrinsics.l(DiscoveryScreenLinkProcessor.QUERY_PARAM_OPEN_GIFTING_CART);
                    throw null;
                }
                in.swiggy.android.commonsui.exoplayerpool.c cVar2 = bVar5.f59322l;
                if (cVar2 == null) {
                    Intrinsics.l("exoPlayerProviderForGifting");
                    throw null;
                }
                bVar = new in.swiggy.android.mxn.gifting.grid.viewmodel.items.b(productCardWidgetDataModel, iA2, i13, str4, themeType2, productCardViewType2, bVar8, kVar, genericGiftingItemViewModelFactory$createGenericGiftingWidget$2, dVar4, cVar2);
            }
            dagger.b bVar9 = bVar5.f59323m;
            if (bVar9 == null) {
                Intrinsics.l("giftingItemViewModelMembersInjector");
                throw th;
            }
            bVar9.injectMembers(bVar);
            aVar2.f59346g.add(bVar);
            i7 = i8;
        }
        return aVar2;
    }
}
