package in.swiggy.android.track.v4.fragment;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.work.impl.model.p;
import com.google.android.exoplayer2.ui.g0;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.view.n;
import in.swiggy.android.widget.instamart.item.component.DescriptionContainerV4View;
import in.swiggy.android.widget.instamart.item.component.FullWidthHorizontalComponent;
import in.swiggy.android.widget.instamart.item.component.MultiCategoryRecentlyBrowsedDynamicItemComponent;
import in.swiggy.android.widget.instamart.item.component.MultiCategoryRecentlyBrowsedItemComponent;
import in.swiggy.android.widget.instamart.item.component.MultiCategoryYGTIItemComponent;
import in.swiggy.android.widget.instamart.item.component.MultiCategoryYmallItemComponent;
import in.swiggy.android.widget.instamart.item.component.OpenFullItemV3Component;
import in.swiggy.android.widget.instamart.item.component.OpenItemEmiInfo;
import in.swiggy.android.widget.instamart.item.component.OpenItemV3CrossSellComponent;
import in.swiggy.android.widget.instamart.item.component.ThreeColumnCardItemComponent;
import in.swiggy.android.widget.instamart.item.component.TopPicksComponent;
import in.swiggy.android.widget.instamart.item.component.b1;
import in.swiggy.android.widget.instamart.item.component.q;
import in.swiggy.android.widget.instamart.item.component.r;
import in.swiggy.android.widget.instamart.item.component.reels.VideoReelItemComponent;
import in.swiggy.android.widget.instamart.item.component.shoppingList.MultiCategoryShoppingListItemComponent;
import in.swiggy.android.widget.instamart.item.component.ymal.MultiCategoryYmallDynamicItemComponent;
import in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.ui.NearbyRxCardListingItem;
import in.swiggy.android.widgetitem.dishfirst.item.RecommendedDishFirstImmersiveItem;
import in.swiggy.dls.common_component_kit.radialfilterwidget.arc.ToggleCrossView;
import in.swiggy.dls.componentkit.menuitem.e0;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.ImageChicletCard;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.DlsCkRatingItemsRow;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import in.swiggy.dls.componentkit.restaurantcollection.RestaurantCollectionItem;
import in.swiggy.dls.im.componentkit.items.k1;
import in.swiggy.dls.im.componentkit.items.n0;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66828a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f66828a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Function1 function1;
        Function1 function2;
        Function1 function3;
        ToggleCrossView.IconState iconState;
        int i2 = this.f66828a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = OrderItemSummaryHalfCardFragment.a2;
                ((OrderItemSummaryHalfCardFragment) obj).dismiss();
                break;
            case 1:
                ((n) obj).f68277e.run();
                break;
            case 2:
                int i4 = DescriptionContainerV4View.f73765g;
                ((in.swiggy.android.widget.instamart.item.component.j) obj).invoke(view);
                break;
            case 3:
                FullWidthHorizontalComponent fullWidthHorizontalComponent = (FullWidthHorizontalComponent) obj;
                n0 n0Var = fullWidthHorizontalComponent.b;
                if (n0Var != null && (function1 = n0Var.s) != null) {
                    function1.invoke(fullWidthHorizontalComponent);
                    break;
                }
                break;
            case 4:
                q qVar = ((MultiCategoryRecentlyBrowsedDynamicItemComponent) obj).b;
                if (qVar != null) {
                    qVar.f73993c.invoke();
                }
                break;
            case 5:
                q qVar2 = ((MultiCategoryRecentlyBrowsedItemComponent) obj).b;
                if (qVar2 != null) {
                    qVar2.f73993c.invoke();
                }
                break;
            case 6:
                r rVar = ((MultiCategoryYGTIItemComponent) obj).b;
                if (rVar != null) {
                    rVar.f74003d.invoke();
                }
                break;
            case 7:
                in.swiggy.android.widget.instamart.item.component.shoppingList.h hVar = ((MultiCategoryYmallItemComponent) obj).b;
                if (hVar != null) {
                    hVar.f74094e.invoke();
                }
                break;
            case 8:
                OpenFullItemV3Component openFullItemV3Component = (OpenFullItemV3Component) obj;
                n0 n0Var2 = openFullItemV3Component.f73824d;
                if (n0Var2 != null && (function2 = n0Var2.s) != null) {
                    function2.invoke(openFullItemV3Component);
                    break;
                }
                break;
            case 9:
                int i5 = OpenItemEmiInfo.f73832c;
                ((in.swiggy.android.widget.faq.compose.a) obj).invoke(view);
                break;
            case 10:
                OpenItemV3CrossSellComponent openItemV3CrossSellComponent = (OpenItemV3CrossSellComponent) obj;
                n0 n0Var3 = openItemV3CrossSellComponent.f73849d;
                if (n0Var3 != null && (function3 = n0Var3.s) != null) {
                    function3.invoke(openItemV3CrossSellComponent);
                    break;
                }
                break;
            case 11:
                ((in.swiggy.android.widget.instamart.item.component.j) obj).invoke(view);
                break;
            case 12:
                ((in.swiggy.android.widget.instamart.item.component.j) obj).invoke(view);
                break;
            case 13:
                ((in.swiggy.android.widget.instamart.item.component.j) obj).invoke(view);
                break;
            case 14:
                ThreeColumnCardItemComponent threeColumnCardItemComponent = (ThreeColumnCardItemComponent) obj;
                in.swiggy.android.widget.instamart.item.component.d dVar = threeColumnCardItemComponent.b;
                if (dVar != null) {
                    dVar.f73934e.invoke(threeColumnCardItemComponent);
                }
                break;
            case 15:
                TopPicksComponent topPicksComponent = (TopPicksComponent) obj;
                in.swiggy.android.widget.grid.meals.view.di.a.C((ImageCard) topPicksComponent.b.f32423f, topPicksComponent.f73868a);
                b1 b1Var = topPicksComponent.f73869c;
                if (b1Var != null) {
                    b1Var.f73895e.invoke(topPicksComponent);
                }
                break;
            case 16:
                ((k1) obj).f83881f.invoke();
                break;
            case 17:
                AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = VideoReelItemComponent.f74019i;
                ((in.swiggy.android.widget.instamart.item.component.reels.g) obj).f74048i.invoke();
                break;
            case 18:
                in.swiggy.android.widget.instamart.item.component.shoppingList.g gVar = ((MultiCategoryShoppingListItemComponent) obj).b;
                if (gVar != null) {
                    gVar.f74082e.invoke();
                }
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.instamart.item.component.shoppingList.h hVar2 = ((MultiCategoryYmallDynamicItemComponent) obj).b;
                if (hVar2 != null) {
                    hVar2.f74094e.invoke();
                }
                break;
            case 20:
                ((in.swiggy.android.widget.menu.filter.badge.compose.b) obj).invoke();
                break;
            case 21:
                int i6 = NearbyRxCardListingItem.f79323d;
                Function0<Unit> onClick = ((in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a) obj).f79322m.getOnClick();
                if (onClick != null) {
                }
                break;
            case 22:
                int i7 = RecommendedDishFirstImmersiveItem.f79471c;
                ((e0) obj).f81053d.invoke();
                break;
            case 23:
                ToggleCrossView toggleCrossView = (ToggleCrossView) obj;
                int i8 = in.swiggy.dls.common_component_kit.radialfilterwidget.arc.a.f79746a[toggleCrossView.f79736a.ordinal()];
                if (i8 == 1) {
                    iconState = ToggleCrossView.IconState.CLOSE;
                } else if (i8 == 2) {
                    iconState = ToggleCrossView.IconState.CHECKMARK;
                } else if (i8 != 3) {
                    p.j();
                } else {
                    iconState = ToggleCrossView.IconState.TOGGLE;
                }
                toggleCrossView.d(iconState);
                break;
            case 24:
                ((in.swiggy.android.widget_item_textbanner.c) ((g0) obj).f19408f).invoke();
                break;
            case 25:
                ImageChicletCard.l((ImageChicletCard) obj);
                break;
            case 26:
                in.swiggy.dls.componentkit.orderTracking.orderStatus.models.e eVar = ((DlsCkRatingItemsRow) obj).b;
                if (eVar != null) {
                    eVar.b.invoke();
                }
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                int i9 = OrderTrackingStatusCardView.N;
                ((in.swiggy.dls.componentkit.orderTracking.orderStatus.models.g) obj).f81319d.invoke();
                break;
            case 28:
                int i10 = OrderTrackingStatusCardView.N;
                ((in.swiggy.dls.componentkit.orderTracking.orderStatus.models.b) obj).f81299g.invoke(new WeakReference(view));
                break;
            default:
                RestaurantCollectionItem.n((RestaurantCollectionItem) obj);
                break;
        }
    }
}
