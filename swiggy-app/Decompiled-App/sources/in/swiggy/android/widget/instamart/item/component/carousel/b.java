package in.swiggy.android.widget.instamart.item.component.carousel;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import com.appsflyer.internal.k;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.feature.container.CardContainerWidget;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.instamart.item.component.shoppingList.MultiCategoryShoppingListItemComponent;
import in.swiggy.android.widget.multisizemxn.item.g;
import in.swiggy.android.widget.primaryfilters.internal.f;
import in.swiggy.android.widget.stackedDiscovery.animation.d;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.componentkit.databinding.m2;
import in.swiggy.dls.componentkit.progressbutton.FloatingProgressView;
import in.swiggy.dls.componentkit.view.lightraysview.ui.DlsCkLightRaysView;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.BuyDealSlotTabLayoutView;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.BuyDealSlotsWidget;
import in.swiggy.dls.im.componentkit.croutons.cart.MultiSegmentProgressBar;
import in.swiggy.dls.im.componentkit.croutons.cart.e;
import in.swiggy.dls.im.componentkit.image.ZoomableImageView;
import in.swiggy.dls.im.componentkit.stackedWidget.StackedWidgetImageSquareTab;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73924a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f73924a = i2;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f73924a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ListingMediaPagerView listingMediaPagerView = (ListingMediaPagerView) obj;
                in.swiggy.android.mxn_common.helpers.b bVar = ListingMediaPagerView.K;
                listingMediaPagerView.r = ((Float) k.f(valueAnimator)).floatValue();
                listingMediaPagerView.b();
                break;
            case 1:
                in.swiggy.android.widget.instamart.item.component.shoppingList.a aVar = (in.swiggy.android.widget.instamart.item.component.shoppingList.a) obj;
                int i3 = MultiCategoryShoppingListItemComponent.f74054f;
                float fFloatValue = ((Float) k.f(valueAnimator)).floatValue();
                aVar.f74061d = r.c(r.c((0.5f * fFloatValue) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                aVar.invalidateSelf();
                aVar.f74064g = r.c(r.c((1.0f - fFloatValue) * 0.3f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                aVar.invalidateSelf();
                break;
            case 2:
                int i4 = MultiCategoryShoppingListItemComponent.f74054f;
                ((MultiCategoryShoppingListItemComponent) obj).f74055a.f79243c.setAlpha(((Float) k.f(valueAnimator)).floatValue());
                break;
            case 3:
                g gVar = (g) obj;
                valueAnimator.getClass();
                if (!gVar.f75941m) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    animatedValue.getClass();
                    int iFloatValue = (int) (((Float) animatedValue).floatValue() * 100.0f);
                    gVar.f75939k.invoke(Integer.valueOf(iFloatValue));
                    if (iFloatValue == 100) {
                        gVar.p.f(false);
                        gVar.onClick();
                        in.swiggy.android.analytics.interfaces.a aVar2 = gVar.f75935g;
                        AnalyticsData analyticsData = gVar.f75936h;
                        String screenName = analyticsData.getScreenName();
                        String value = analyticsData.getValue();
                        Integer position = analyticsData.getPosition();
                        gVar.f75935g.d(aVar2.s(screenName, "auto-transition-event", value, position != null ? position.intValue() : 9999, analyticsData.getContext(), analyticsData.getExtraData()));
                    }
                }
                break;
            case 4:
                valueAnimator.getClass();
                ObservableField observableField = ((f) obj).s;
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                observableField.f((Float) animatedValue2);
                break;
            case 5:
                ((d) obj).f(((Float) k.f(valueAnimator)).floatValue());
                break;
            case 6:
                DotIndicator.b((DotIndicator) obj, valueAnimator);
                break;
            case 7:
                valueAnimator.getClass();
                ConstraintLayout constraintLayout = ((m2) obj).f80592a;
                constraintLayout.getClass();
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    Object animatedValue3 = valueAnimator.getAnimatedValue();
                    animatedValue3.getClass();
                    layoutParams.width = ((Integer) animatedValue3).intValue();
                    constraintLayout.setLayoutParams(layoutParams);
                }
                break;
            case 8:
                FloatingProgressView floatingProgressView = (FloatingProgressView) obj;
                int i5 = FloatingProgressView.v;
                floatingProgressView.f81532m = ((Float) k.f(valueAnimator)).floatValue();
                floatingProgressView.invalidate();
                break;
            case 9:
                CardContainerWidget cardContainerWidget = (CardContainerWidget) obj;
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams2 = cardContainerWidget.getLayoutParams();
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                Integer num = animatedValue4 instanceof Integer ? (Integer) animatedValue4 : null;
                if (num != null) {
                    layoutParams2.height = num.intValue();
                }
                cardContainerWidget.setLayoutParams(layoutParams2);
                break;
            case 10:
                DlsCkLightRaysView dlsCkLightRaysView = (DlsCkLightRaysView) obj;
                int i6 = DlsCkLightRaysView.f82284l;
                float fFloatValue2 = ((Float) k.f(valueAnimator)).floatValue();
                dlsCkLightRaysView.f82286c = fFloatValue2;
                float fAbs = Math.abs(fFloatValue2 - dlsCkLightRaysView.f82287d) % 360.0f;
                if (Math.min(fAbs, 360.0f - fAbs) >= 0.5f) {
                    dlsCkLightRaysView.invalidate();
                }
                break;
            case 11:
                BuyDealSlotsWidget buyDealSlotsWidget = (BuyDealSlotsWidget) obj;
                int i7 = BuyDealSlotTabLayoutView.f82609g;
                buyDealSlotsWidget.getLayoutParams().height = ((Integer) k.f(valueAnimator)).intValue();
                buyDealSlotsWidget.requestLayout();
                break;
            case 12:
                e eVar = (e) obj;
                eVar.u = ((Float) k.f(valueAnimator)).floatValue();
                eVar.invalidate();
                break;
            case 13:
                MultiSegmentProgressBar multiSegmentProgressBar = (MultiSegmentProgressBar) obj;
                int i8 = MultiSegmentProgressBar.u;
                multiSegmentProgressBar.p = ((Float) k.f(valueAnimator)).floatValue();
                multiSegmentProgressBar.d();
                break;
            case 14:
                ZoomableImageView zoomableImageView = (ZoomableImageView) obj;
                int i9 = ZoomableImageView.t;
                zoomableImageView.f83709c = ((Float) k.f(valueAnimator)).floatValue();
                zoomableImageView.f();
                break;
            default:
                int i10 = StackedWidgetImageSquareTab.f84247h;
                valueAnimator.getClass();
                DlsTextView dlsTextView = (DlsTextView) ((StackedWidgetImageSquareTab) obj).f84248a.b;
                Object animatedValue5 = valueAnimator.getAnimatedValue();
                animatedValue5.getClass();
                dlsTextView.setTextColor(((Integer) animatedValue5).intValue());
                break;
        }
    }
}
