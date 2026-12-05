package in.swiggy.android.widget_item_dinersone_restaurant.view;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.a1;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.h;
import androidx.recyclerview.widget.i1;
import com.google.android.material.textview.MaterialTextView;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dinersone.dineoutHalfCard.f;
import in.swiggy.android.discovery.usecases.z0;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.d;
import in.swiggy.android.dls.cardcontainer.g;
import in.swiggy.android.dls.cardcontainer.o;
import in.swiggy.android.dls.e;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.widget_item_dinersone_restaurant.databinding.c;
import in.swiggy.android.widget_item_dinersone_restaurant.x;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.view.dotIndicator.CanvasDotIndicator;
import in.swiggy.dls.componentkit.highlights.ui.HighlightsComponentV2;
import in.swiggy.dls.componentkit.l;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.componentkit.view.dietindicator.VegClassifierImageView;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010\u0016J\u001f\u0010$\u001a\u00020\r2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b&\u0010\u000fJ\u0017\u0010'\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b'\u0010\u000fJ\u0019\u0010*\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\r2\b\u0010,\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b-\u0010+J\u0019\u0010/\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b/\u0010+J\u0017\u00100\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b0\u0010\u000fJ\u0017\u00101\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b1\u0010\u000fJ\u0017\u00102\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b2\u0010\u000fJ\u0017\u00103\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b3\u0010\u000fJ\u0017\u00104\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b4\u0010\u000fJ\u0017\u00105\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b5\u0010\u000fJ\u0017\u00106\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b6\u0010\u000fJ\u0017\u00107\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b7\u0010\u000fJ\u0017\u00108\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b8\u0010\u000fJ\u0017\u00109\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b9\u0010\u000fJ\u0017\u0010:\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b:\u0010\u000fR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010;\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b<\u0010=\"\u0004\b>\u0010\u000fR.\u0010F\u001a\u0004\u0018\u00010?2\b\u0010;\u001a\u0004\u0018\u00010?8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER.\u0010N\u001a\u0004\u0018\u00010G2\b\u0010;\u001a\u0004\u0018\u00010G8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001b\u0010X\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010P\u001a\u0004\bV\u0010WR\u0017\u0010^\u001a\u00020Y8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lin/swiggy/android/widget_item_dinersone_restaurant/view/DineoutRestaurantListingItemV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/dineout/restaurantlisting/datamodels/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/dineout/restaurantlisting/datamodels/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/dineout/restaurantlisting/datamodels/a;)V", "Lin/swiggy/dls/componentkit/view/recycler/AutoScrollRecyclerView;", "getParallaxView", "()Lin/swiggy/dls/componentkit/view/recycler/AutoScrollRecyclerView;", "", "marginHorizontal", "setCardContainerMarginHorizontal", "(I)V", "", "favorite", "setFavorite", "(Z)V", "Lin/swiggy/android/widget_item_dinersone_restaurant/m;", "vm", "setTooltipViewModel", "(Lin/swiggy/android/widget_item_dinersone_restaurant/m;)V", "size", "setVerticalCardGradient", "", "Lin/swiggy/dls/do_component_kit/dineout/restaurantlisting/datamodels/b;", "offerModelList", "setDividerLine", "(Ljava/util/List;)V", "setCuisinesText", "setDescription2", "Lin/swiggy/dls/common_component_kit/model/DoTextInfoV2;", "titleStyle", "setTitleTextStylesV2", "(Lin/swiggy/dls/common_component_kit/model/DoTextInfoV2;)V", "description1Style", "setDescription1StyleV2", "description2Style", "setDescription2StyleV2", "setBottomArc", "setAccessibility", "setDietIcon", "setInfiniteImages", "setMediaContainerAspectRatio", "setHighlights", "setRibbon", "setRibbonV2", "setOfferBar", "setRating", "setAdImage", "value", "a", "Lin/swiggy/dls/do_component_kit/dineout/restaurantlisting/datamodels/a;", "setModel", "Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoModel;", "c", "Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoModel;", "getExoPlayerCustomVideoModel", "()Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoModel;", "setExoPlayerCustomVideoModel", "(Lin/swiggy/android/commonsui/view/video/ExoPlayerCustomVideoModel;)V", "exoPlayerCustomVideoModel", "Lin/swiggy/android/commonsui/view/video/LifeCycleVideoViewConstants;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/commonsui/view/video/LifeCycleVideoViewConstants;", "getOnExoPlayerCustomVideoViewStateChanged", "()Lin/swiggy/android/commonsui/view/video/LifeCycleVideoViewConstants;", "setOnExoPlayerCustomVideoViewStateChanged", "(Lin/swiggy/android/commonsui/view/video/LifeCycleVideoViewConstants;)V", "onExoPlayerCustomVideoViewStateChanged", "e", "Lkotlin/Lazy;", "getOffersIconHeight", "()I", "offersIconHeight", "Lin/swiggy/dls/componentkit/util/b;", "g", "getFavIconHelper", "()Lin/swiggy/dls/componentkit/util/b;", "favIconHelper", "Landroidx/recyclerview/widget/i1;", "h", "Landroidx/recyclerview/widget/i1;", "getScrollListener", "()Landroidx/recyclerview/widget/i1;", "scrollListener", "widget-item-dinersone-restaurant"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutRestaurantListingItemV2 extends ConstraintLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f79337i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model;
    public final Haptic b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public ExoPlayerCustomVideoModel exoPlayerCustomVideoModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public LifeCycleVideoViewConstants onExoPlayerCustomVideoViewStateChanged;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final Lazy offersIconHeight;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f79342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final Lazy favIconHelper;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.github.rubensousa.gravitysnaphelper.a f79344h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutRestaurantListingItemV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        Haptic haptic = Haptic.Weak;
        this.b = haptic;
        this.offersIconHeight = LazyKt.lazy(new a(this, 1));
        c cVar = (c) h.d(LayoutInflater.from(context), x.dls_ck_dineout_restaurant_list_item_v2, this, true, null);
        this.f79342f = cVar;
        this.favIconHelper = LazyKt.lazy(new a(this, 2));
        this.b = m.v(context, attributeSet, haptic);
        cVar.f10142e.setStateListAnimator(AnimatorInflater.loadStateListAnimator(getContext(), e.scale_down_on_press));
        cVar.O.setDataModel(new in.swiggy.android.dls.cardcontainer.a(o.b, new d(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), new g(in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp), CardThemeColor.COLOR_BACKGROUND_PRIMARY, b.DEFAULT_ASPECT_RATIO, false, 48));
        this.f79344h = new com.github.rubensousa.gravitysnaphelper.a(6);
    }

    private final in.swiggy.dls.componentkit.util.b getFavIconHelper() {
        return (in.swiggy.dls.componentkit.util.b) this.favIconHelper.getF87262a();
    }

    private final int getOffersIconHeight() {
        return ((Number) this.offersIconHeight.getF87262a()).intValue();
    }

    public static GradientDrawable l(Context context, GradientDrawable.Orientation orientation, boolean z) {
        ArrayList arrayListL = a0.l(Integer.valueOf(context.getColor(in.swiggy.dls.componentkit.d.dls_ck_rx_tile_gradient_start)), Integer.valueOf(context.getColor(in.swiggy.dls.componentkit.d.dls_ck_rx_tile_gradient_center)));
        if (z) {
            arrayListL.add(Integer.valueOf(context.getColor(in.swiggy.dls.componentkit.d.white_80_percent)));
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, CollectionsKt.D0(arrayListL));
        gradientDrawable.setGradientType(0);
        return gradientDrawable;
    }

    private final void setAccessibility(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        setContentDescription(model.q.f43904a);
        x0.o(this.f79342f.f10142e, new androidx.viewpager.widget.e(model, 13));
    }

    private final void setAdImage(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        c cVar = this.f79342f;
        MaterialTextView materialTextView = cVar.w;
        materialTextView.getClass();
        materialTextView.setVisibility(model.f82787k ? 0 : 8);
        cVar.w.setClipToOutline(true);
        cVar.w.setOutlineProvider(new f(16, getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_dimen_3dp), false));
        cVar.w.setText(l.ad_text);
    }

    private final void setBottomArc(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        this.f79342f.x.setVisibility(Intrinsics.e(model.n, Boolean.TRUE) ? 0 : 8);
    }

    private final void setCuisinesText(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        DlsTextView dlsTextView = this.f79342f.H;
        String str = model.f82783g;
        String strM = model.f82780d;
        if (str != null && !StringsKt.T(str)) {
            strM = w.m(strM, " • ", model.f82783g);
        }
        dlsTextView.setText(strM);
    }

    private final void setDescription1StyleV2(DoTextInfoV2 description1Style) {
        if (description1Style != null) {
            TextStyleV2 textStyleV2 = description1Style.f79602c;
            c cVar = this.f79342f;
            if (textStyleV2 != null) {
                cVar.J.setTextStyleV2(textStyleV2);
            }
            cVar.J.setTextColor(description1Style.b);
        }
    }

    private final void setDescription2(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        boolean z = model.s;
        String str = model.f82784h;
        String str2 = model.f82782f;
        String strV = null;
        if (z) {
            if (str2 != null) {
                strV = in.swiggy.android.menupage.fragment.g.v(30, str2);
            }
        } else if (str2 != null) {
            strV = in.swiggy.android.menupage.fragment.g.v(40, str2);
        }
        if (str != null && str.length() > 0) {
            strV = w.m(strV, " ", str);
        }
        this.f79342f.J.setText(strV);
    }

    private final void setDescription2StyleV2(DoTextInfoV2 description2Style) {
        if (description2Style != null) {
            TextStyleV2 textStyleV2 = description2Style.f79602c;
            c cVar = this.f79342f;
            if (textStyleV2 != null) {
                cVar.H.setTextStyleV2(textStyleV2);
            }
            cVar.H.setTextColor(description2Style.b);
        }
    }

    private final void setDietIcon(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        String str = model.f82781e;
        c cVar = this.f79342f;
        if (str == null) {
            VegClassifierImageView vegClassifierImageView = cVar.A;
            vegClassifierImageView.getClass();
            androidx.work.impl.utils.a.f(vegClassifierImageView, false);
        } else {
            cVar.A.setDietImage(str);
            VegClassifierImageView vegClassifierImageView2 = cVar.A;
            vegClassifierImageView2.getClass();
            androidx.work.impl.utils.a.q(vegClassifierImageView2, false);
        }
    }

    private final void setDividerLine(List<in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.b> offerModelList) {
        View view = this.f79342f.B;
        view.getClass();
        List<in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.b> list = offerModelList;
        view.setVisibility(list == null || list.isEmpty() ? 8 : 0);
    }

    private final void setHighlights(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        in.swiggy.dls.componentkit.highlights.datamodels.b bVar = model.p;
        c cVar = this.f79342f;
        if (bVar == null) {
            HighlightsComponentV2 highlightsComponentV2 = cVar.E;
            highlightsComponentV2.getClass();
            androidx.work.impl.utils.a.f(highlightsComponentV2, false);
        } else {
            HighlightsComponentV2 highlightsComponentV3 = cVar.E;
            highlightsComponentV3.getClass();
            androidx.work.impl.utils.a.q(highlightsComponentV3, false);
            cVar.E.setDataModel(bVar);
        }
    }

    private final void setInfiniteImages(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        setMediaContainerAspectRatio(model);
        List list = model.f82788l;
        boolean zIsEmpty = list.isEmpty();
        c cVar = this.f79342f;
        if (zIsEmpty) {
            CanvasDotIndicator canvasDotIndicator = cVar.Q;
            canvasDotIndicator.getClass();
            androidx.work.impl.utils.a.f(canvasDotIndicator, false);
            AutoScrollRecyclerView autoScrollRecyclerView = cVar.F;
            autoScrollRecyclerView.getClass();
            androidx.work.impl.utils.a.f(autoScrollRecyclerView, false);
            AppCompatImageView appCompatImageView = cVar.z;
            appCompatImageView.getClass();
            androidx.work.impl.utils.a.q(appCompatImageView, false);
        } else {
            AppCompatImageView appCompatImageView2 = cVar.z;
            CanvasDotIndicator canvasDotIndicator2 = cVar.Q;
            AutoScrollRecyclerView autoScrollRecyclerView2 = cVar.F;
            appCompatImageView2.getClass();
            androidx.work.impl.utils.a.f(appCompatImageView2, false);
            autoScrollRecyclerView2.D0();
            autoScrollRecyclerView2.setAdapter(new in.swiggy.dls.componentkit.overflow.adapters.b(model.f82788l, model.f82789m, (Integer) null, (Integer) null, new a(this, 3)));
            autoScrollRecyclerView2.getClass();
            androidx.work.impl.utils.a.q(autoScrollRecyclerView2, false);
            autoScrollRecyclerView2.setOnScrollListener(new z0(autoScrollRecyclerView2, list.size(), this, 1));
            if (list.size() <= 1 || this.exoPlayerCustomVideoModel != null) {
                if (autoScrollRecyclerView2 != null) {
                    autoScrollRecyclerView2.E0();
                }
                canvasDotIndicator2.getClass();
                androidx.work.impl.utils.a.f(canvasDotIndicator2, false);
            } else {
                canvasDotIndicator2.setSize(list.size());
                canvasDotIndicator2.getClass();
                androidx.work.impl.utils.a.q(canvasDotIndicator2, false);
            }
        }
        boolean z = model.x;
        com.github.rubensousa.gravitysnaphelper.a aVar = this.f79344h;
        if (!z) {
            cVar.F.p0(aVar);
        } else {
            cVar.F.p0(aVar);
            cVar.F.l(aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    private final void setMediaContainerAspectRatio(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        float fFloatValue;
        Float f2 = model.f82789m;
        if (f2 != null) {
            fFloatValue = f2.floatValue();
            if (fFloatValue <= b.DEFAULT_ASPECT_RATIO) {
                fFloatValue = 1.7777778f;
            }
        } else {
            fFloatValue = 1.7777778f;
        }
        c cVar = this.f79342f;
        ViewGroup.LayoutParams layoutParams = cVar.M.getLayoutParams();
        androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
        if (eVar != null) {
            eVar.G = a1.j("H,", fFloatValue, ":1");
        }
        cVar.M.setLayoutParams(eVar);
    }

    private final void setModel(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a aVar) {
        this.model = aVar;
        if (aVar != null) {
            String str = aVar.f82780d;
            setAccessibility(aVar);
            boolean z = aVar.s;
            in.swiggy.android.dls.c cVar = aVar.f82786j;
            ArrayList arrayList = aVar.f82785i;
            c cVar2 = this.f79342f;
            if (z) {
                LinearLayout linearLayout = cVar2.D;
                DlsTextView dlsTextView = cVar2.J;
                DlsTextView dlsTextView2 = cVar2.H;
                DlsTextView dlsTextView3 = cVar2.K;
                DlsTextView dlsTextView4 = cVar2.I;
                Context context = getContext();
                context.getClass();
                linearLayout.setBackground(l(context, GradientDrawable.Orientation.LEFT_RIGHT, false));
                CardContainer cardContainer = cVar2.O;
                cardContainer.setPadding(cardContainer.getPaddingLeft(), cardContainer.getPaddingTop(), cardContainer.getPaddingRight(), 0);
                ViewGroup.LayoutParams layoutParams = dlsTextView4.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(8.0f, getContext()));
                }
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginStart(kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(8.0f, getContext())));
                }
                dlsTextView4.setLayoutParams(marginLayoutParams);
                ViewGroup.LayoutParams layoutParams2 = dlsTextView3.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.setMarginEnd(kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(8.0f, getContext())));
                }
                dlsTextView3.setLayoutParams(marginLayoutParams2);
                ViewGroup.LayoutParams layoutParams3 = dlsTextView2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.topMargin = kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(1.0f, getContext()));
                }
                dlsTextView2.setLayoutParams(marginLayoutParams3);
                ViewGroup.LayoutParams layoutParams4 = dlsTextView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                if (marginLayoutParams4 != null) {
                    marginLayoutParams4.topMargin = kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(1.0f, getContext()));
                }
                dlsTextView.setLayoutParams(marginLayoutParams4);
                ViewGroup.LayoutParams layoutParams5 = linearLayout.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                if (marginLayoutParams5 != null) {
                    marginLayoutParams5.topMargin = kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(4.0f, getContext()));
                }
                linearLayout.setLayoutParams(marginLayoutParams5);
            } else {
                setVerticalCardGradient(arrayList.size());
                setDividerLine(arrayList);
            }
            setTitleTextStylesV2(aVar.t);
            setDescription1StyleV2(aVar.u);
            setDescription2StyleV2(aVar.v);
            ObservableBoolean observableBoolean = aVar.r;
            if (observableBoolean != null) {
                observableBoolean.z(new in.swiggy.android.composer.common.m(17, aVar, this));
            }
            setDescription2(aVar);
            setCuisinesText(aVar);
            View view = cVar2.f10142e;
            ConstraintLayout constraintLayout = cVar2.P;
            view.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(22, this, aVar));
            cVar2.I.setText(aVar.f82778a);
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.b) it.next()).b);
            }
            String strB0 = CollectionsKt.b0(arrayList2, ",", null, null, null, 62);
            constraintLayout.setContentDescription(Intrinsics.e(aVar.n, Boolean.TRUE) ? getResources().getString(l.dls_ck_restaurant_small_list_item_content_desc, aVar.f82778a, aVar.f82782f, aVar.b, str, aVar.f82783g, strB0) : getResources().getString(l.dls_ck_restaurant_list_item_content_desc, aVar.f82778a, aVar.f82782f, aVar.f82784h, aVar.b, str, aVar.f82783g, strB0));
            x0.o(constraintLayout, new androidx.viewpager.widget.e(this, 14));
            setDietIcon(aVar);
            setInfiniteImages(aVar);
            getFavIconHelper().f(cVar2.O.getElevation(), cVar);
            getFavIconHelper().e(cVar, cVar.f44036a);
            setAdImage(aVar);
            setRating(aVar);
            setOfferBar(aVar);
            List list = aVar.y;
            if (list == null || list.isEmpty()) {
                setRibbon(aVar);
            } else {
                setRibbonV2(aVar);
            }
            setHighlights(aVar);
            setBottomArc(aVar);
        }
    }

    private final void setOfferBar(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        LinearLayout linearLayout = this.f79342f.C;
        linearLayout.getClass();
        linearLayout.removeAllViews();
        for (in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.b bVar : model.f82785i) {
            View viewInflate = LayoutInflater.from(linearLayout.getContext()).inflate(in.swiggy.dls.do_component_kit.g.dls_ck_dineout_restaurant_offer_bar_v2, (ViewGroup) linearLayout, false);
            int i2 = in.swiggy.dls.do_component_kit.f.line_seperator;
            View viewU = com.facebook.appevents.c.u(viewInflate, i2);
            if (viewU != null) {
                i2 = in.swiggy.dls.do_component_kit.f.more_text;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i2);
                if (dlsTextView != null) {
                    i2 = in.swiggy.dls.do_component_kit.f.offer_image_1;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewInflate, i2);
                    if (appCompatImageView != null) {
                        LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                        int i3 = in.swiggy.dls.do_component_kit.f.offer_text_1;
                        DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
                        if (dlsTextView2 != null) {
                            i3 = in.swiggy.dls.do_component_kit.f.tvoffer_text;
                            DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
                            if (dlsTextView3 != null) {
                                String str = bVar.f82798j;
                                String str2 = bVar.f82792d;
                                TextStyleV2 textStyleV2 = bVar.f82794f;
                                String string = str != null ? StringsKt.u0(str).toString() : null;
                                if (string == null || string.length() == 0) {
                                    string = null;
                                }
                                String strU = string != null ? in.swiggy.android.menupage.fragment.g.u(20, string) : null;
                                dlsTextView3.setText(strU == null ? "" : strU);
                                if (textStyleV2 != null) {
                                    dlsTextView3.setTextStyleV2(textStyleV2);
                                }
                                viewU.setVisibility(strU == null ? 8 : 0);
                                in.swiggy.android.dls.imageloading.e eVar = bVar.f82791c;
                                if (eVar != null) {
                                    androidx.work.impl.utils.a.q(appCompatImageView, false);
                                    in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView, eVar, getOffersIconHeight(), 0, 12);
                                } else {
                                    androidx.work.impl.utils.a.f(appCompatImageView, false);
                                }
                                TextStyleV2 textStyleV3 = bVar.f82795g;
                                if (textStyleV3 != null) {
                                    dlsTextView2.setTextStyleV2(textStyleV3);
                                }
                                TextColor textColor = bVar.f82796h;
                                if (textColor != null) {
                                    dlsTextView2.setTextColor(textColor);
                                }
                                dlsTextView2.setText(bVar.b);
                                if (str2 == null || str2.length() <= 0) {
                                    androidx.work.impl.utils.a.f(dlsTextView, false);
                                } else {
                                    if (textStyleV2 != null) {
                                        dlsTextView.setTextStyleV2(textStyleV2);
                                    }
                                    TextColor textColor2 = bVar.f82793e;
                                    if (textColor2 != null) {
                                        dlsTextView.setTextColor(textColor2);
                                    }
                                    dlsTextView.setText(str2);
                                    androidx.work.impl.utils.a.q(dlsTextView, false);
                                }
                                linearLayout.addView(linearLayout2);
                            }
                        }
                        i2 = i3;
                    }
                }
            }
            com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
            return;
        }
    }

    private final void setRating(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        c cVar = this.f79342f;
        cVar.K.setText(model.b);
        cVar.G.setDataModel(new in.swiggy.dls.componentkit.rating.b(model.f82779c, RatingAssetBracket.EXPERIMENT_OFF, ConfigurableRatingType.FILLED, null, in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp));
    }

    private final void setRibbon(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        in.swiggy.android.dls.imageloading.e eVar;
        c cVar = this.f79342f;
        LinearLayout linearLayout = cVar.N;
        AppCompatImageView appCompatImageView = cVar.L;
        linearLayout.removeAllViews();
        LinearLayout linearLayout2 = cVar.N;
        linearLayout2.getClass();
        androidx.work.impl.utils.a.f(linearLayout2, false);
        in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar = model.o;
        if (aVar == null || (eVar = aVar.f80890g) == null) {
            appCompatImageView.getClass();
            androidx.work.impl.utils.a.f(appCompatImageView, false);
        } else {
            appCompatImageView.getClass();
            androidx.work.impl.utils.a.q(appCompatImageView, false);
            appCompatImageView.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView, eVar, -1, -1, 8);
        }
    }

    private final void setRibbonV2(in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        c cVar = this.f79342f;
        AppCompatImageView appCompatImageView = cVar.L;
        appCompatImageView.getClass();
        androidx.work.impl.utils.a.f(appCompatImageView, false);
        LinearLayout linearLayout = cVar.N;
        linearLayout.removeAllViews();
        List list = model.y;
        List listS = list != null ? CollectionsKt.S(list) : null;
        if (listS == null) {
            listS = EmptyList.f87280a;
        }
        if (listS.isEmpty()) {
            linearLayout.getClass();
            androidx.work.impl.utils.a.f(linearLayout, false);
            return;
        }
        int iB = kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(22.0f, getContext()));
        int i2 = 0;
        for (Object obj : listS) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.dls.imageloading.e eVar = ((in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a) obj).f80890g;
            if (eVar != null) {
                AppCompatImageView appCompatImageView2 = new AppCompatImageView(getContext());
                appCompatImageView2.setScaleType(ImageView.ScaleType.FIT_START);
                appCompatImageView2.setAdjustViewBounds(true);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, iB);
                if (i2 != listS.size() - 1) {
                    layoutParams.setMarginEnd(kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(4.0f, appCompatImageView2.getContext())));
                }
                appCompatImageView2.setLayoutParams(layoutParams);
                appCompatImageView2.setImageDrawable(null);
                in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView2, eVar, -1, -1, 8);
                linearLayout.addView(appCompatImageView2);
            }
            i2 = i3;
        }
        linearLayout.getClass();
        if (linearLayout.getChildCount() == 0) {
            linearLayout.getClass();
            androidx.work.impl.utils.a.f(linearLayout, false);
        } else {
            linearLayout.getClass();
            androidx.work.impl.utils.a.q(linearLayout, false);
        }
    }

    private final void setTitleTextStylesV2(DoTextInfoV2 titleStyle) {
        if (titleStyle != null) {
            TextColor textColor = titleStyle.b;
            TextStyleV2 textStyleV2 = titleStyle.f79602c;
            c cVar = this.f79342f;
            if (textStyleV2 != null) {
                cVar.I.setTextStyleV2(textStyleV2);
            }
            if (textStyleV2 != null) {
                cVar.K.setTextStyleV2(textStyleV2);
            }
            cVar.I.setTextColor(textColor);
            cVar.K.setTextColor(textColor);
        }
    }

    private final void setVerticalCardGradient(int size) {
        boolean z = size >= 2;
        LinearLayout linearLayout = this.f79342f.D;
        Context context = getContext();
        context.getClass();
        linearLayout.setBackground(l(context, GradientDrawable.Orientation.BOTTOM_TOP, z));
    }

    public final ExoPlayerCustomVideoModel getExoPlayerCustomVideoModel() {
        return this.exoPlayerCustomVideoModel;
    }

    public final LifeCycleVideoViewConstants getOnExoPlayerCustomVideoViewStateChanged() {
        return this.onExoPlayerCustomVideoViewStateChanged;
    }

    @NotNull
    /* JADX INFO: renamed from: getParallaxView, reason: collision with other method in class */
    public AutoScrollRecyclerView m350getParallaxView() {
        AutoScrollRecyclerView autoScrollRecyclerView = this.f79342f.F;
        autoScrollRecyclerView.getClass();
        return autoScrollRecyclerView;
    }

    @NotNull
    public final i1 getScrollListener() {
        return this.f79344h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AutoScrollRecyclerView autoScrollRecyclerView;
        super.onDetachedFromWindow();
        getFavIconHelper().f82233a.f();
        c cVar = this.f79342f;
        if (cVar != null && (autoScrollRecyclerView = cVar.F) != null) {
            autoScrollRecyclerView.E0();
        }
        setOnExoPlayerCustomVideoViewStateChanged(LifeCycleVideoViewConstants.ON_DISAPPEARED);
    }

    public final void setCardContainerMarginHorizontal(int marginHorizontal) {
        ViewGroup.LayoutParams layoutParams = this.f79342f.O.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(marginHorizontal);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginEnd(marginHorizontal);
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a model) {
        model.getClass();
        setModel(model);
    }

    public final void setExoPlayerCustomVideoModel(ExoPlayerCustomVideoModel exoPlayerCustomVideoModel) {
        String videoId;
        this.exoPlayerCustomVideoModel = exoPlayerCustomVideoModel;
        c cVar = this.f79342f;
        if (exoPlayerCustomVideoModel == null || ((videoId = exoPlayerCustomVideoModel.getVideoId()) != null && videoId.length() == 0)) {
            cVar.F.setVisibility(0);
            cVar.y.setVisibility(8);
        } else {
            cVar.F.setVisibility(4);
            cVar.y.setVisibility(0);
            CanvasDotIndicator canvasDotIndicator = cVar.Q;
            canvasDotIndicator.getClass();
            canvasDotIndicator.setVisibility(4);
        }
        cVar.y.bindViewModelV2(this.exoPlayerCustomVideoModel);
    }

    public final void setFavorite(boolean favorite) {
        in.swiggy.dls.componentkit.util.b favIconHelper = getFavIconHelper();
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a aVar = this.model;
        favIconHelper.e(aVar != null ? aVar.f82786j : null, favorite);
    }

    public final void setOnExoPlayerCustomVideoViewStateChanged(LifeCycleVideoViewConstants lifeCycleVideoViewConstants) {
        this.onExoPlayerCustomVideoViewStateChanged = lifeCycleVideoViewConstants;
        if (lifeCycleVideoViewConstants == null || lifeCycleVideoViewConstants == null) {
            return;
        }
        this.f79342f.y.onVideoViewStateChanged(lifeCycleVideoViewConstants);
    }

    public final void setTooltipViewModel(in.swiggy.android.widget_item_dinersone_restaurant.m vm) {
        if (vm != null) {
            vm.T1 = new a(this, 0);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a m349getDataModel() {
        return this.model;
    }

    public /* bridge */ View getParallaxView() {
        return m350getParallaxView();
    }
}
