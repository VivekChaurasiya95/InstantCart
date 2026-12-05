package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.firebase.messaging.Constants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.im.componentkit.items.DiscountRibbon;
import in.swiggy.dls.im.componentkit.items.ItemBadgeType;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;
import in.swiggy.dls.im.componentkit.items.PassPrice;
import in.swiggy.dls.im.componentkit.items.j1;
import in.swiggy.dls.im.componentkit.items.productRating.IMProductRating;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000¥\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0006*\u0001e\b\u0016\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\u00020\u00022\u00020\u00022\u00020\u0002:\u0001\u000bB\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00060\u000bR\u00020\u0000H\u0004¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00112\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001aH\u0004¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b+\u0010\u0013J\u0019\u0010.\u001a\u00020\u00112\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b0\u0010\u0013J\u0017\u00101\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b1\u0010\u0013J\u0019\u00103\u001a\u00020\u00112\b\b\u0002\u00102\u001a\u00020\u0015H\u0002¢\u0006\u0004\b3\u0010\u0018J\u0019\u00106\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b8\u0010\u0013J\u0019\u0010;\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u0015H\u0002¢\u0006\u0004\b>\u0010\u0018J\u0019\u0010A\u001a\u00020\u00112\b\u0010@\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020\u00112\b\u0010@\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0004\bC\u0010BJ\u0017\u0010F\u001a\u00020\u00112\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00112\u0006\u0010H\u001a\u00020\u001aH\u0002¢\u0006\u0004\bI\u0010 J\u001d\u0010J\u001a\u00020\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\bJ\u0010\u001dJ\u001d\u0010K\u001a\u00020\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\bK\u0010\u001dJ\u0017\u0010M\u001a\u00020\u00112\u0006\u0010L\u001a\u00020!H\u0002¢\u0006\u0004\bM\u0010$J\u0019\u0010O\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010NH\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\u00112\u0006\u0010Q\u001a\u00020\u0015H\u0002¢\u0006\u0004\bR\u0010\u0018R\u001a\u0010X\u001a\u00020S8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR(\u0010^\u001a\b\u0018\u00010\u000bR\u00020\u00008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\r\"\u0004\b\\\u0010]R\u001d\u0010d\u001a\u0004\u0018\u00010_8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010a\u001a\u0004\bg\u0010h¨\u0006j"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/OpenItemV3Component;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/n0;", "Lin/swiggy/dls/im/componentkit/items/b0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/widget/instamart/item/component/y;", "getOrInflateNewBadge", "()Lin/swiggy/android/widget/instamart/item/component/y;", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/n0;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "setUpdatedDataModel", "", "favorite", "setFavorite", "(Z)V", "", "Lin/swiggy/dls/im/componentkit/items/u;", "badges", "setBadge", "(Ljava/util/List;)V", "toolTipBadge", "setTooltipBadge", "(Lin/swiggy/dls/im/componentkit/items/u;)V", "", "quantity", "setQuantity", "(I)V", "Landroid/view/View;", "getEntryView", "()Landroid/view/View;", "Landroid/widget/FrameLayout;", "getTopContainerView", "()Landroid/widget/FrameLayout;", "setActualPriceVisibility", "Lin/swiggy/dls/im/componentkit/items/g0;", "callout", "setOfferCallout", "(Lin/swiggy/dls/im/componentkit/items/g0;)V", "setPriceTextSize", "setInstaRushPrice", "isMaxSaverUnlocked", "setFlippingText", "Lin/swiggy/dls/im/componentkit/items/s0;", "qaTagDataModel", "setQATagModels", "(Lin/swiggy/dls/im/componentkit/items/s0;)V", "setTopBadges", "Lin/swiggy/dls/im/componentkit/items/s;", "healthTag", "setHealthTag", "(Lin/swiggy/dls/im/componentkit/items/s;)V", "inStock", "setAvailable", "", "price", "setActualPrice", "(Ljava/lang/String;)V", "setFinalPrice", "Lin/swiggy/android/dls/addbutton/g;", "addButtonDataModel", "setDataModels", "(Lin/swiggy/android/dls/addbutton/g;)V", "badge", "setupNewBadgeView", "setupPreviouslyBoughtBadge", "setupSourceBadge", "dimensionWidth", "setImageDimension", "Lin/swiggy/dls/im/componentkit/items/w;", "setPassPrice", "(Lin/swiggy/dls/im/componentkit/items/w;)V", "accessibilityEnabled", "setAccessibilityGoToCartView", "Lin/swiggy/android/widget_instamart_item/databinding/o;", "c", "Lin/swiggy/android/widget_instamart_item/databinding/o;", "getBinding", "()Lin/swiggy/android/widget_instamart_item/databinding/o;", CLConstants.CRED_TYPE_BINDING, "f", "Lin/swiggy/android/widget/instamart/item/component/y;", "getNewBadgeViews", "setNewBadgeViews", "(Lin/swiggy/android/widget/instamart/item/component/y;)V", "newBadgeViews", "Lin/swiggy/dls/im/componentkit/utils/c;", "l", "Lkotlin/Lazy;", "getFavIconHelper", "()Lin/swiggy/dls/im/componentkit/utils/c;", "favIconHelper", "in/swiggy/android/widget/instamart/item/component/z", "m", "getDummyImageLoader", "()Lin/swiggy/android/widget/instamart/item/component/z;", "dummyImageLoader", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class OpenItemV3Component extends ConstraintLayout implements in.swiggy.dls.im.componentkit.items.b0 {
    public static final /* synthetic */ int n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.restaurantlist.usecase.a f73834a;
    public final /* synthetic */ in.swiggy.dls.componentkit.snackbar.helpers.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final in.swiggy.android.widget_instamart_item.databinding.o binding;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.items.n0 f73836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.widget_instamart_item.databinding.j f73837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public y newBadgeViews;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PlayerView f73839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f73840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f73841i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f73842j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f73843k;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public final Lazy favIconHelper;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final Lazy dummyImageLoader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemV3Component(Context context, AttributeSet attributeSet) {
        View viewU;
        View viewU2;
        View viewU3;
        View viewU4;
        View viewU5;
        super(context, attributeSet);
        context.getClass();
        this.f73834a = new in.swiggy.dls.componentkit.restaurantlist.usecase.a(7);
        this.b = new in.swiggy.dls.componentkit.snackbar.helpers.c(7);
        this.f73840h = -1;
        this.f73842j = new HashMap(2);
        this.f73843k = new ArrayList();
        this.favIconHelper = LazyKt.lazy(new w(this, 1));
        this.dummyImageLoader = LazyKt.lazy(new in.swiggy.android.widget.dish.compose.kit.q(27));
        View.inflate(context, in.swiggy.android.widget_instamart_item.f.im_ck_open_item_v3, this);
        int i2 = in.swiggy.android.widget_instamart_item.e.above_price_barrier;
        if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null && (viewU = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.accessibility_go_to_cart_view))) != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.actual_price;
            DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
            if (dlsStrikethroughTextView != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.actual_price_bottom;
                DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
                if (dlsStrikethroughTextView2 != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.adIcon;
                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                    if (dlsTextView != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.add_to_cart;
                        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(this, i2);
                        if (addItemButtonV2 != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.badge_icon;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                            if (appCompatImageView != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.badge_text;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                if (dlsTextView2 != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.description;
                                    DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                    if (dlsTextView3 != null && (viewU2 = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.dotted_line))) != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.faster_icon;
                                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                                        if (appCompatImageView2 != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.final_price;
                                            DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                            if (dlsTextView4 != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.flip_container;
                                                OfferFlippingView offerFlippingView = (OfferFlippingView) com.facebook.appevents.c.u(this, i2);
                                                if (offerFlippingView != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.healthTagIcon;
                                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                                                    if (appCompatImageView3 != null) {
                                                        i2 = in.swiggy.android.widget_instamart_item.e.healthTagRow;
                                                        LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(this, i2);
                                                        if (linearLayout != null) {
                                                            i2 = in.swiggy.android.widget_instamart_item.e.healthTagText;
                                                            DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                            if (dlsTextView5 != null) {
                                                                i2 = in.swiggy.android.widget_instamart_item.e.im_badge_view_stub;
                                                                ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(this, i2);
                                                                if (viewStub != null) {
                                                                    i2 = in.swiggy.android.widget_instamart_item.e.image_container;
                                                                    CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(this, i2);
                                                                    if (cardContainer != null) {
                                                                        i2 = in.swiggy.android.widget_instamart_item.e.item_details_container;
                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                                                        if (constraintLayout != null) {
                                                                            i2 = in.swiggy.android.widget_instamart_item.e.max_saver_tag;
                                                                            MaxSaverPriceV2 maxSaverPriceV2 = (MaxSaverPriceV2) com.facebook.appevents.c.u(this, i2);
                                                                            if (maxSaverPriceV2 != null && (viewU3 = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.media_container))) != null) {
                                                                                in.swiggy.android.clusterwidget.databinding.g gVarB = in.swiggy.android.clusterwidget.databinding.g.b(viewU3);
                                                                                int i3 = in.swiggy.android.widget_instamart_item.e.newBadge;
                                                                                ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(this, i3);
                                                                                if (viewStub2 != null) {
                                                                                    i3 = in.swiggy.android.widget_instamart_item.e.offer;
                                                                                    DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                                                                                    if (dlsTextView6 != null) {
                                                                                        i3 = in.swiggy.android.widget_instamart_item.e.offer_row;
                                                                                        LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(this, i3);
                                                                                        if (linearLayout2 != null) {
                                                                                            i3 = in.swiggy.android.widget_instamart_item.e.offerSubtitle;
                                                                                            DlsTextView dlsTextView7 = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                                                                                            if (dlsTextView7 != null) {
                                                                                                i3 = in.swiggy.android.widget_instamart_item.e.offer_tag;
                                                                                                DiscountRibbon discountRibbon = (DiscountRibbon) com.facebook.appevents.c.u(this, i3);
                                                                                                if (discountRibbon != null) {
                                                                                                    i3 = in.swiggy.android.widget_instamart_item.e.offerTitle;
                                                                                                    DlsTextView dlsTextView8 = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                                                                                                    if (dlsTextView8 != null && (viewU4 = com.facebook.appevents.c.u(this, (i3 = in.swiggy.android.widget_instamart_item.e.offerTitleDottedLine))) != null) {
                                                                                                        i3 = in.swiggy.android.widget_instamart_item.e.old_offer;
                                                                                                        DlsTextView dlsTextView9 = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                                                                                                        if (dlsTextView9 != null && (viewU5 = com.facebook.appevents.c.u(this, (i3 = in.swiggy.android.widget_instamart_item.e.overlay))) != null) {
                                                                                                            i3 = in.swiggy.android.widget_instamart_item.e.pass_price_tag;
                                                                                                            PassPrice passPrice = (PassPrice) com.facebook.appevents.c.u(this, i3);
                                                                                                            if (passPrice != null) {
                                                                                                                i3 = in.swiggy.android.widget_instamart_item.e.ppu;
                                                                                                                DlsTextView dlsTextView10 = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                                                                                                                if (dlsTextView10 != null) {
                                                                                                                    i3 = in.swiggy.android.widget_instamart_item.e.price_bottom_barrier;
                                                                                                                    if (((Barrier) com.facebook.appevents.c.u(this, i3)) != null) {
                                                                                                                        i3 = in.swiggy.android.widget_instamart_item.e.price_bottom_barrier_with_maxsaver;
                                                                                                                        if (((Barrier) com.facebook.appevents.c.u(this, i3)) != null) {
                                                                                                                            i3 = in.swiggy.android.widget_instamart_item.e.price_right_barrier;
                                                                                                                            if (((Barrier) com.facebook.appevents.c.u(this, i3)) != null) {
                                                                                                                                i3 = in.swiggy.android.widget_instamart_item.e.qa_tag;
                                                                                                                                QuantityAttributeComponent quantityAttributeComponent = (QuantityAttributeComponent) com.facebook.appevents.c.u(this, i3);
                                                                                                                                if (quantityAttributeComponent != null) {
                                                                                                                                    i3 = in.swiggy.android.widget_instamart_item.e.ratingSection;
                                                                                                                                    IMProductRating iMProductRating = (IMProductRating) com.facebook.appevents.c.u(this, i3);
                                                                                                                                    if (iMProductRating != null) {
                                                                                                                                        i3 = in.swiggy.android.widget_instamart_item.e.short_description;
                                                                                                                                        DlsTextView dlsTextView11 = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                                                                                                                                        if (dlsTextView11 != null) {
                                                                                                                                            i3 = in.swiggy.android.widget_instamart_item.e.sla_tag;
                                                                                                                                            LinearLayout linearLayout3 = (LinearLayout) com.facebook.appevents.c.u(this, i3);
                                                                                                                                            if (linearLayout3 != null) {
                                                                                                                                                i3 = in.swiggy.android.widget_instamart_item.e.sla_text;
                                                                                                                                                DlsTextView dlsTextView12 = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                                                                                                                                                if (dlsTextView12 != null) {
                                                                                                                                                    i3 = in.swiggy.android.widget_instamart_item.e.sold_out_stamp_stub;
                                                                                                                                                    ViewStub viewStub3 = (ViewStub) com.facebook.appevents.c.u(this, i3);
                                                                                                                                                    if (viewStub3 != null) {
                                                                                                                                                        i3 = in.swiggy.android.widget_instamart_item.e.strike_price_left;
                                                                                                                                                        DlsStrikethroughTextView dlsStrikethroughTextView3 = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i3);
                                                                                                                                                        if (dlsStrikethroughTextView3 != null) {
                                                                                                                                                            i3 = in.swiggy.android.widget_instamart_item.e.topBarrier;
                                                                                                                                                            if (((Barrier) com.facebook.appevents.c.u(this, i3)) != null) {
                                                                                                                                                                i3 = in.swiggy.android.widget_instamart_item.e.top_container;
                                                                                                                                                                FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(this, i3);
                                                                                                                                                                if (frameLayout != null) {
                                                                                                                                                                    i3 = in.swiggy.android.widget_instamart_item.e.wishlist_icon;
                                                                                                                                                                    DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(this, i3);
                                                                                                                                                                    if (dLSLottieAnimationView != null) {
                                                                                                                                                                        this.binding = new in.swiggy.android.widget_instamart_item.databinding.o(this, viewU, dlsStrikethroughTextView, dlsStrikethroughTextView2, dlsTextView, addItemButtonV2, appCompatImageView, dlsTextView2, dlsTextView3, viewU2, appCompatImageView2, dlsTextView4, offerFlippingView, appCompatImageView3, linearLayout, dlsTextView5, viewStub, cardContainer, constraintLayout, maxSaverPriceV2, gVarB, viewStub2, dlsTextView6, linearLayout2, dlsTextView7, discountRibbon, dlsTextView8, viewU4, dlsTextView9, viewU5, passPrice, dlsTextView10, quantityAttributeComponent, iMProductRating, dlsTextView11, linearLayout3, dlsTextView12, viewStub3, dlsStrikethroughTextView3, frameLayout, dLSLottieAnimationView);
                                                                                                                                                                        viewStub.setOnInflateListener(new in.swiggy.android.discovery.fragmentcallback.a(this, 7));
                                                                                                                                                                        in.swiggy.android.dish.dishviewmodels.h0.l(this);
                                                                                                                                                                        cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BACKGROUND_SECONDARY), in.swiggy.android.dls.cardcontainer.f.n, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
                                                                                                                                                                        return;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                i2 = i3;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    private final z getDummyImageLoader() {
        return (z) this.dummyImageLoader.getF87262a();
    }

    private final void setAccessibilityGoToCartView(boolean accessibilityEnabled) {
        if (Intrinsics.e(this.f73841i, Boolean.valueOf(accessibilityEnabled))) {
            return;
        }
        this.f73841i = Boolean.valueOf(accessibilityEnabled);
        if (accessibilityEnabled) {
            View view = this.binding.b;
            view.setVisibility(0);
            in.swiggy.android.widget.instamart.item.kit.marker.c.B(view, view.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_goto_cart_cta_text), view.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_button), view.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_cart), 92);
            view.setOnClickListener(new x(this, 0));
        }
    }

    private final void setActualPrice(String price) {
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        oVar.f79163c.setText(price != null ? price : "");
        DlsStrikethroughTextView dlsStrikethroughTextView = oVar.f79164d;
        if (price == null) {
            price = "";
        }
        dlsStrikethroughTextView.setText(price);
    }

    private final void setActualPriceVisibility(in.swiggy.dls.im.componentkit.items.n0 model) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var = model.N;
        boolean z = model.O || (a0Var != null && a0Var.f83756h);
        boolean z2 = (a0Var == null || a0Var.f83756h) ? false : true;
        in.swiggy.dls.im.componentkit.items.w wVar = model.j0;
        boolean z3 = (wVar != null ? wVar.f84182a.intValue() : 0) > 0;
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        if (z || z2 || z3) {
            oVar.f79164d.setVisibility(8);
        } else {
            oVar.f79163c.setVisibility(8);
            oVar.f79164d.setVisibility(0);
        }
    }

    private final void setAvailable(boolean inStock) {
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        if (inStock) {
            oVar.f79166f.setVisibility(0);
            oVar.s.setAlpha(1.0f);
            oVar.L.setVisibility(8);
        } else {
            oVar.f79166f.setVisibility(8);
            oVar.s.setAlpha(0.5f);
            oVar.L.setVisibility(0);
        }
    }

    private final void setDataModels(in.swiggy.android.dls.addbutton.g addButtonDataModel) {
        this.binding.f79166f.setDataModel(addButtonDataModel);
    }

    private final void setFinalPrice(String price) {
        DlsTextView dlsTextView = this.binding.f79172l;
        if (price == null) {
            price = "";
        }
        dlsTextView.setText(price);
    }

    private final void setFlippingText(boolean isMaxSaverUnlocked) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        DlsTextView dlsTextView = oVar.w;
        OfferFlippingView offerFlippingView = oVar.f79173m;
        dlsTextView.setVisibility(8);
        oVar.f79170j.setVisibility(8);
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73836d;
        List list = null;
        if (isMaxSaverUnlocked) {
            if (n0Var != null && (a0Var = n0Var.N) != null) {
                list = a0Var.f83758j;
            }
        } else if (n0Var != null) {
            list = n0Var.W;
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            offerFlippingView.setVisibility(8);
            return;
        }
        offerFlippingView.setVisibility(0);
        if (list.isEmpty()) {
            offerFlippingView.setVisibility(8);
            return;
        }
        if (list.size() == 1) {
            in.swiggy.dls.im.componentkit.items.o oVar2 = (in.swiggy.dls.im.componentkit.items.o) list.get(0);
            offerFlippingView.setData(new in.swiggy.dls.im.componentkit.items.n(oVar2.f83924a, oVar2.b, null, null, null, null, null, null, null, 2044));
        } else if (list.size() == 2) {
            in.swiggy.dls.im.componentkit.items.o oVar3 = (in.swiggy.dls.im.componentkit.items.o) list.get(0);
            in.swiggy.dls.im.componentkit.items.o oVar4 = (in.swiggy.dls.im.componentkit.items.o) list.get(1);
            offerFlippingView.setData(new in.swiggy.dls.im.componentkit.items.n(oVar3.f83924a, oVar3.b, null, null, oVar4.f83924a, oVar4.b, null, null, null, 1996));
        }
    }

    private final void setHealthTag(in.swiggy.dls.im.componentkit.items.s healthTag) {
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        if (healthTag != null) {
            String str = healthTag.f83986c;
            List list = healthTag.f83985a;
            if (!list.isEmpty()) {
                LinearLayout linearLayout = oVar.o;
                AppCompatImageView appCompatImageView = oVar.n;
                DlsTextView dlsTextView = oVar.p;
                linearLayout.setVisibility(0);
                dlsTextView.setText((CharSequence) CollectionsKt.firstOrNull(list));
                dlsTextView.setTextColor(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(healthTag.b, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
                if (StringsKt.T(str)) {
                    return;
                }
                healthTag.f83987d.a(str, appCompatImageView, getDummyImageLoader());
                appCompatImageView.setVisibility(0);
                return;
            }
        }
        oVar.o.setVisibility(8);
    }

    private final void setImageDimension(int dimensionWidth) {
        if (dimensionWidth == this.f73840h) {
            return;
        }
        this.f73840h = dimensionWidth;
        int dimensionPixelSize = dimensionWidth - getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
        FrameLayout frameLayout = this.binding.N;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = (int) (((double) dimensionPixelSize) * 1.12d);
        layoutParams.width = dimensionPixelSize;
        frameLayout.setLayoutParams(layoutParams);
    }

    private final void setInstaRushPrice(in.swiggy.dls.im.componentkit.items.n0 model) {
        boolean z = model.O;
        String str = model.f83922l;
        in.swiggy.dls.im.componentkit.items.a0 a0Var = model.N;
        String str2 = model.f83921k;
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        if (!z && (a0Var == null || !a0Var.f83756h)) {
            DlsStrikethroughTextView dlsStrikethroughTextView = oVar.M;
            DlsTextView dlsTextView = oVar.f79172l;
            dlsStrikethroughTextView.setVisibility(8);
            dlsTextView.setVisibility(0);
            if (str == null) {
                str = "";
            }
            dlsTextView.setText(str);
            oVar.f79163c.setVisibility(0);
            return;
        }
        if (z) {
            oVar.M.setVisibility(0);
            DlsStrikethroughTextView dlsStrikethroughTextView2 = oVar.M;
            if (str2 == null) {
                str2 = "";
            }
            dlsStrikethroughTextView2.setText(str2);
            oVar.f79163c.setVisibility(8);
        } else {
            DlsStrikethroughTextView dlsStrikethroughTextView3 = oVar.M;
            DlsStrikethroughTextView dlsStrikethroughTextView4 = oVar.f79163c;
            dlsStrikethroughTextView3.setVisibility(8);
            dlsStrikethroughTextView4.setVisibility(!Intrinsics.e(str2, str) ? 0 : 8);
            if (str2 == null) {
                str2 = "";
            }
            dlsStrikethroughTextView4.setText(str2);
        }
        oVar.f79172l.setVisibility(!model.O ? 0 : 8);
        oVar.f79164d.setVisibility(8);
        n(a0Var != null ? a0Var.f83759k : null, false);
    }

    private final void setOfferCallout(in.swiggy.dls.im.componentkit.items.g0 callout) {
        if (callout != null) {
            String str = callout.b;
            String str2 = callout.f83828a;
            String str3 = callout.f83833g;
            boolean z = str3 == null || StringsKt.T(str3);
            boolean z2 = !z;
            in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
            DlsTextView dlsTextView = oVar.A;
            DlsTextView dlsTextView2 = oVar.A;
            DlsTextView dlsTextView3 = oVar.y;
            dlsTextView.setVisibility((str2 == null || str2.length() == 0) ? 8 : 0);
            dlsTextView3.setVisibility((str == null || StringsKt.T(str)) ? 8 : 0);
            oVar.B.setVisibility(z ? 8 : 0);
            dlsTextView3.setText(str);
            TextColor textColor = callout.f83831e;
            if (textColor != null) {
                dlsTextView3.setTextColor(textColor);
            }
            dlsTextView2.setText(str2);
            TextColor textColor2 = callout.f83829c;
            if (textColor2 != null) {
                dlsTextView2.setTextColor(textColor2);
            }
            dlsTextView2.setOnClickListener(new t(z2, callout, 1));
        }
    }

    private final void setPassPrice(in.swiggy.dls.im.componentkit.items.w model) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        boolean z = false;
        boolean z2 = (model != null ? model.f84182a.intValue() : 0) > 0;
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        oVar.E.setVisibility(z2 ? 0 : 8);
        if (z2 && model != null) {
            oVar.E.setDataModel(in.swiggy.android.widget.multisizemxn.item.n.P(model));
            DlsTextView dlsTextView = oVar.f79172l;
            dlsTextView.getPaint().setStrikeThruText(true);
            dlsTextView.setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
            return;
        }
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73836d;
        if (n0Var != null && (a0Var = n0Var.N) != null && a0Var.f83752d) {
            z = true;
        }
        if (z) {
            return;
        }
        o();
    }

    private final void setPriceTextSize(in.swiggy.dls.im.componentkit.items.n0 model) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var = model.N;
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        if (a0Var == null || !a0Var.f83754f) {
            oVar.f79172l.setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_BOLD);
            oVar.M.setTextStyleV2(TextStyleV2.BODY3_NEUTRAL_REGULAR);
            return;
        }
        int i2 = a0Var.f83750a;
        if (i2 >= 0 && i2 < 1000) {
            oVar.f79172l.setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_BOLD);
            oVar.M.setTextStyleV2(TextStyleV2.BODY3_NEUTRAL_REGULAR);
        } else if (1000 > i2 || i2 >= 10000) {
            oVar.f79172l.setTextStyleV2(TextStyleV2.OVERLINE_NEUTRAL_BOLD);
            oVar.M.setTextStyleV2(TextStyleV2.OVERLINE_NEUTRAL_REGULAR);
        } else {
            oVar.f79172l.setTextStyleV2(TextStyleV2.BODY3_NEUTRAL_BOLD);
            oVar.M.setTextStyleV2(TextStyleV2.BODY3_NEUTRAL_REGULAR);
        }
    }

    private final void setQATagModels(in.swiggy.dls.im.componentkit.items.s0 qaTagDataModel) {
        if (qaTagDataModel != null) {
            in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
            oVar.G.setVisibility(0);
            oVar.G.setDataModel(qaTagDataModel);
        }
    }

    private final void setTopBadges(in.swiggy.dls.im.componentkit.items.n0 model) {
        in.swiggy.dls.im.componentkit.items.v0 v0Var;
        boolean z = model.E;
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        if (!z || (v0Var = model.G) == null) {
            oVar.f79167g.setVisibility(8);
        } else {
            in.swiggy.android.commonsui.utils.dls.a aVar = v0Var.f84178c;
            String str = v0Var.b;
            AppCompatImageView appCompatImageView = oVar.f79167g;
            v0Var.f84179d.a(aVar.b(appCompatImageView.getLayoutParams().height, appCompatImageView.getLayoutParams().width, str), appCompatImageView, getDummyImageLoader());
            appCompatImageView.setVisibility(0);
        }
        setHealthTag(model.g0);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    private final void setupNewBadgeView(in.swiggy.dls.im.componentkit.items.u badge) {
        boolean z;
        y orInflateNewBadge = getOrInflateNewBadge();
        View view = orInflateNewBadge.f74118a;
        ImageCard imageCard = orInflateNewBadge.f74120d;
        View view2 = orInflateNewBadge.b;
        view.setVisibility(0);
        ItemBadgeType itemBadgeType = badge.f84162d;
        String strK = badge.f84160a;
        if (itemBadgeType == ItemBadgeType.BADGE_TYPE_SOURCE) {
            z = StringsKt.K(strK, Constants.MessagePayloadKeys.FROM, true) && strK.length() > 17;
        }
        DlsTextView dlsTextView = orInflateNewBadge.f74119c;
        if (z) {
            strK = defpackage.w.k("From", (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(strK, new String[]{Constants.MessagePayloadKeys.FROM}, false, 0, 6, null)));
        }
        dlsTextView.setText(strK);
        TextColor textColor = badge.b;
        if (textColor != null) {
            dlsTextView.setTextColor(textColor);
        }
        dlsTextView.setVisibility(0);
        String str = badge.f84161c;
        HashMap map = this.f73842j;
        Object obj = map.get(str);
        if (obj == null) {
            int iZ = in.swiggy.android.widget.grid.rxcards.view.di.b.Z(str, 0);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{iZ, androidx.core.graphics.b.e(iZ, 216), androidx.core.graphics.b.e(iZ, 137), androidx.core.graphics.b.e(iZ, 38), 0});
            map.put(str, gradientDrawable);
            obj = gradientDrawable;
        }
        view2.setBackground((GradientDrawable) obj);
        view2.setVisibility(0);
        in.swiggy.android.dls.imageloading.e eVar = badge.f84163e;
        if (eVar != null) {
            imageCard.setVisibility(0);
            String str2 = eVar.f45173a;
            in.swiggy.android.dls.imageloading.h hVar = eVar.b;
            in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
            o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str2).height, imageCard.getLayoutParams().width, str2), imageCard.getImageView$lib_release());
        }
    }

    private final void setupPreviouslyBoughtBadge(List<in.swiggy.dls.im.componentkit.items.u> badges) {
        Object next;
        String str;
        Iterator<T> it = badges.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((in.swiggy.dls.im.componentkit.items.u) next).f84162d != ItemBadgeType.BADGE_TYPE_PREVIOUSLY_BOUGHT);
        in.swiggy.dls.im.componentkit.items.u uVar = (in.swiggy.dls.im.componentkit.items.u) next;
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        DlsTextView dlsTextView = oVar.f79168h;
        if (uVar == null || (str = uVar.f84160a) == null) {
            str = "";
        }
        dlsTextView.setText(str);
        oVar.f79168h.setVisibility(0);
        oVar.D.setVisibility(0);
    }

    private final void setupSourceBadge(List<in.swiggy.dls.im.componentkit.items.u> badges) {
        Object next;
        String str;
        Iterator<T> it = badges.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((in.swiggy.dls.im.componentkit.items.u) next).f84162d != ItemBadgeType.BADGE_TYPE_SOURCE);
        in.swiggy.dls.im.componentkit.items.u uVar = (in.swiggy.dls.im.componentkit.items.u) next;
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        DlsTextView dlsTextView = oVar.f79168h;
        if (uVar == null || (str = uVar.f84160a) == null) {
            str = "";
        }
        dlsTextView.setText(str);
        oVar.f79168h.setVisibility(0);
        oVar.D.setVisibility(0);
    }

    @Override // in.swiggy.dls.im.componentkit.items.b0
    public final void b(boolean z) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        MaxSaverPriceV2 maxSaverPriceV2 = this.binding.t;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73836d;
        String str = null;
        in.swiggy.dls.im.componentkit.items.a0 a0Var2 = n0Var != null ? n0Var.N : null;
        String str2 = n0Var != null ? n0Var.f83919i : null;
        String str3 = n0Var != null ? n0Var.a0 : null;
        if (n0Var != null && (a0Var = n0Var.N) != null) {
            str = a0Var.f83751c;
        }
        OpenItemV3Component$maxSaverUnlocked$1 openItemV3Component$maxSaverUnlocked$1 = new OpenItemV3Component$maxSaverUnlocked$1(2, this, OpenItemV3Component.class, "setDiscount", "setDiscount(Ljava/lang/String;Z)V", 0);
        OpenItemV3Component$maxSaverUnlocked$2 openItemV3Component$maxSaverUnlocked$2 = new OpenItemV3Component$maxSaverUnlocked$2(2, this, OpenItemV3Component.class, "setPPU", "setPPU(Ljava/lang/String;Z)V", 0);
        OpenItemV3Component$maxSaverUnlocked$3 openItemV3Component$maxSaverUnlocked$3 = new OpenItemV3Component$maxSaverUnlocked$3(0, this, OpenItemV3Component.class, "strikeFinalPrice", "strikeFinalPrice()V", 0);
        OpenItemV3Component$maxSaverUnlocked$4 openItemV3Component$maxSaverUnlocked$4 = new OpenItemV3Component$maxSaverUnlocked$4(0, this, OpenItemV3Component.class, "unStrikeFinalPrice", "unStrikeFinalPrice()V", 0);
        this.f73834a.getClass();
        in.swiggy.dls.componentkit.restaurantlist.usecase.a.B(maxSaverPriceV2, a0Var2, str2, str3, str, z, openItemV3Component$maxSaverUnlocked$1, openItemV3Component$maxSaverUnlocked$2, openItemV3Component$maxSaverUnlocked$3, openItemV3Component$maxSaverUnlocked$4);
    }

    @NotNull
    public final in.swiggy.android.widget_instamart_item.databinding.o getBinding() {
        return this.binding;
    }

    @NotNull
    public final View getEntryView() {
        return this.binding.f79162a;
    }

    public final in.swiggy.dls.im.componentkit.utils.c getFavIconHelper() {
        return (in.swiggy.dls.im.componentkit.utils.c) this.favIconHelper.getF87262a();
    }

    public final y getNewBadgeViews() {
        return this.newBadgeViews;
    }

    @NotNull
    public final y getOrInflateNewBadge() {
        y yVar = this.newBadgeViews;
        if (yVar != null) {
            return yVar;
        }
        View viewInflate = this.binding.v.inflate();
        viewInflate.getClass();
        y yVar2 = new y(viewInflate);
        this.newBadgeViews = yVar2;
        return yVar2;
    }

    @NotNull
    public final FrameLayout getTopContainerView() {
        return this.binding.N;
    }

    public final void l(String str, HashMap map, Integer num, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, int i2, int i3) {
        String strA = hVar.a(str, i3, i2, map);
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.binding.u.f31142d;
        gVar.a(strA, appCompatImageView, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(20));
        if (num != null) {
            appCompatImageView.setBackgroundResource(num.intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    public void m(String str, boolean z) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        DlsTextView dlsTextView = oVar.C;
        View view = oVar.f79170j;
        DlsTextView dlsTextView2 = oVar.w;
        dlsTextView.setVisibility(8);
        oVar.z.setVisibility(8);
        LinearLayout linearLayout = oVar.x;
        linearLayout.setVisibility(0);
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73836d;
        if ((n0Var != null ? n0Var.N : null) == null || n0Var == null || (a0Var = n0Var.N) == null || !a0Var.f83756h) {
            List list = n0Var != null ? n0Var.W : null;
            if ((list != null && !list.isEmpty()) || z) {
                setFlippingText(z);
            } else if (str != null || str.length() == 0) {
                dlsTextView2.setVisibility(8);
                view.setVisibility(8);
            } else {
                dlsTextView2.setVisibility(0);
                view.setVisibility(0);
                dlsTextView2.setText(str);
            }
        } else if (str != null) {
            dlsTextView2.setVisibility(8);
            view.setVisibility(8);
        } else {
            dlsTextView2.setVisibility(8);
            view.setVisibility(8);
        }
        linearLayout.setVisibility((dlsTextView2.getVisibility() == 0 || oVar.f79173m.getVisibility() == 0) ? 0 : 8);
    }

    public final void n(String str, boolean z) {
        in.swiggy.dls.im.componentkit.items.n0 n0Var;
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        if (str == null || StringsKt.T(str) || !((n0Var = this.f73836d) == null || n0Var.b0)) {
            oVar.F.setVisibility(8);
            return;
        }
        TextColor textColor = z ? TextColor.MAX_SAVER_PRIMARY : TextColor.TEXT_COLOR_LOW_EMPHASIS;
        float f2 = z ? 0.6f : 1.0f;
        DlsTextView dlsTextView = oVar.F;
        dlsTextView.setTextColor(textColor);
        dlsTextView.setAlpha(f2);
        dlsTextView.setVisibility(0);
        dlsTextView.setText(dlsTextView.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_ppu_price, str));
    }

    public final void o() {
        in.swiggy.dls.im.componentkit.items.w wVar;
        DlsTextView dlsTextView = this.binding.f79172l;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73836d;
        if (((n0Var == null || (wVar = n0Var.j0) == null) ? 0 : wVar.f84182a.intValue()) <= 0) {
            dlsTextView.getPaint().setStrikeThruText(false);
            dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        in.swiggy.dls.im.componentkit.utils.c favIconHelper = getFavIconHelper();
        if (favIconHelper != null) {
            favIconHelper.b();
        }
        this.f73840h = -1;
        this.f73841i = null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x021b  */
    /* JADX WARN: Code duplicated, block: B:103:0x021d  */
    /* JADX WARN: Code duplicated, block: B:106:0x022c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0232  */
    /* JADX WARN: Code duplicated, block: B:112:0x024c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0250  */
    /* JADX WARN: Code duplicated, block: B:115:0x0263  */
    /* JADX WARN: Code duplicated, block: B:116:0x0276  */
    /* JADX WARN: Code duplicated, block: B:120:0x0282  */
    /* JADX WARN: Code duplicated, block: B:123:0x0288  */
    /* JADX WARN: Code duplicated, block: B:128:0x0294  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:134:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:137:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x0159  */
    /* JADX WARN: Code duplicated, block: B:57:0x016a  */
    /* JADX WARN: Code duplicated, block: B:76:0x019e  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:84:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:87:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:90:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:96:0x01fa  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18, types: [int] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r1v35, types: [android.view.View, in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void p(in.swiggy.dls.im.componentkit.items.n0 n0Var, boolean z) {
        FrameLayout frameLayout;
        ArrayList arrayList;
        in.swiggy.dls.im.componentkit.items.n0 n0Var2;
        Function1 function1;
        String str;
        String str2;
        int i2;
        boolean z2;
        in.swiggy.dls.im.componentkit.items.y0 y0Var;
        boolean z3;
        boolean z4;
        char c2;
        ArrayList arrayList2;
        ?? r1;
        ?? r10;
        boolean z5;
        Function1 function2;
        in.swiggy.dls.im.componentkit.utils.c favIconHelper;
        in.swiggy.dls.im.componentkit.models.k kVar;
        in.swiggy.android.dls.c cVar;
        in.swiggy.android.dls.imageloading.e eVar;
        String str3;
        int i3;
        boolean zT;
        DlsTextView dlsTextView;
        in.swiggy.dls.im.componentkit.items.n0 n0Var3;
        String string;
        View view;
        in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
        oVar.f79168h.setVisibility(8);
        oVar.D.setVisibility(8);
        oVar.f79165e.setVisibility(8);
        oVar.w.setVisibility(8);
        oVar.f79170j.setVisibility(8);
        LinearLayout linearLayout = oVar.J;
        linearLayout.setVisibility(8);
        oVar.q.setVisibility(8);
        in.swiggy.android.widget_instamart_item.databinding.j jVar = this.f73837e;
        if (jVar != null) {
            jVar.f79130a.setVisibility(8);
        }
        y yVar = this.newBadgeViews;
        if (yVar != null && (view = yVar.f74118a) != null) {
            view.setVisibility(8);
        }
        oVar.A.setVisibility(8);
        oVar.y.setVisibility(8);
        oVar.B.setVisibility(8);
        oVar.f79173m.setVisibility(8);
        oVar.F.setVisibility(8);
        PlayerView playerView = this.f73839g;
        if (playerView != null) {
            playerView.setVisibility(8);
        }
        ArrayList arrayList3 = this.f73843k;
        arrayList3.clear();
        in.swiggy.dls.im.componentkit.items.a0 a0Var = n0Var.N;
        int i4 = n0Var.o;
        boolean z6 = n0Var.f83923m;
        List list = n0Var.f83915e;
        in.swiggy.android.dls.imageloading.e eVar2 = n0Var.f83912a;
        in.swiggy.android.dls.imageloading.h hVar = eVar2.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar2.f45174c;
        boolean zIsEmpty = list.isEmpty();
        in.swiggy.android.clusterwidget.databinding.g gVar2 = oVar.u;
        if (!zIsEmpty) {
            FrameLayout frameLayout2 = (FrameLayout) gVar2.b;
            AppCompatImageView appCompatImageView = (AppCompatImageView) gVar2.f31142d;
            frameLayout2.setVisibility(0);
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
            in.swiggy.dls.im.componentkit.items.n0 n0Var4 = this.f73836d;
            int i5 = (int) ((i4 - (dimensionPixelSize * 2)) * (n0Var4 != null ? n0Var4.q : 1.0f));
            int i6 = (int) (((double) i5) * 1.12d);
            in.swiggy.dls.im.componentkit.items.f0 f0Var = (in.swiggy.dls.im.componentkit.items.f0) CollectionsKt.firstOrNull(list);
            if (f0Var != null) {
                if (f0Var instanceof in.swiggy.dls.im.componentkit.items.d0) {
                    in.swiggy.dls.im.componentkit.items.d0 d0Var = (in.swiggy.dls.im.componentkit.items.d0) f0Var;
                    PlayerView playerView2 = this.f73839g;
                    if (playerView2 != null) {
                        playerView2.setVisibility(8);
                    }
                    appCompatImageView.setVisibility(0);
                    frameLayout = frameLayout2;
                    l(d0Var.f83802a, d0Var.f83803c, d0Var.b, hVar, gVar, i5, i6);
                    arrayList = arrayList3;
                } else {
                    frameLayout = frameLayout2;
                    if (!(f0Var instanceof in.swiggy.dls.im.componentkit.items.e0)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    in.swiggy.dls.im.componentkit.items.e0 e0Var = (in.swiggy.dls.im.componentkit.items.e0) f0Var;
                    if (this.f73839g == null) {
                        View viewInflate = ((ViewStub) gVar2.f31141c).inflate();
                        this.f73839g = viewInflate instanceof PlayerView ? (PlayerView) viewInflate : null;
                    }
                    PlayerView playerView3 = this.f73839g;
                    if (playerView3 != null) {
                        playerView3.setVisibility(0);
                    }
                    appCompatImageView.setVisibility(0);
                    arrayList = arrayList3;
                    l(e0Var.f83818d, null, Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), hVar, gVar, i5, i6);
                    PlayerView playerView4 = this.f73839g;
                    if (playerView4 != null && (n0Var2 = this.f73836d) != null && (function1 = n0Var2.v) != null) {
                        function1.invoke(new j1(playerView4, appCompatImageView, e0Var));
                    }
                }
                frameLayout.setOnClickListener(new x(this, 1));
            }
            oVar.N.setAlpha(z6 ? 1.0f : 0.5f);
            str = n0Var.f83918h;
            str2 = n0Var.z;
            DlsTextView dlsTextView2 = oVar.f79169i;
            if (str == null) {
                str = "";
            }
            dlsTextView2.setText(str);
            DlsTextView dlsTextView3 = oVar.I;
            if (str2 != null || (string = StringsKt.u0(str2).toString()) == null) {
                i2 = 8;
            } else {
                if (!(!(string.length() == 0))) {
                    i2 = 8;
                } else {
                    in.swiggy.dls.im.componentkit.items.n0 n0Var5 = this.f73836d;
                    if (Intrinsics.e(n0Var5 != null ? n0Var5.P : null, in.swiggy.dls.im.componentkit.items.x.f84194e)) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                }
            }
            dlsTextView3.setVisibility(i2);
            if (str2 == null) {
                str2 = "";
            }
            dlsTextView3.setText(str2);
            setImageDimension(i4);
            setTopBadges(n0Var);
            setActualPrice(n0Var.f83921k);
            setFinalPrice(n0Var.f83922l);
            n(n0Var.a0, false);
            setInstaRushPrice(n0Var);
            setPriceTextSize(n0Var);
            String str4 = n0Var.f83919i;
            if (a0Var != null) {
                z2 = a0Var.f83752d;
            } else {
                z2 = false;
            }
            m(str4, z2);
            setBadge(n0Var.n);
            setOfferCallout(n0Var.X);
            if (!z) {
                setDataModels(n0Var.r);
            }
            setAvailable(z6);
            y0Var = n0Var.w;
            z3 = n0Var.x;
            if (y0Var != null) {
                eVar = y0Var.f84202d;
                str3 = y0Var.f84200a;
                if ((z3 && (n0Var3 = this.f73836d) != null && n0Var3.f83923m) || StringsKt.u0(str3).toString().length() == 0) {
                    z4 = false;
                    c2 = '\b';
                    linearLayout.setVisibility(8);
                } else {
                    z4 = false;
                    linearLayout.setVisibility(0);
                    AppCompatImageView appCompatImageView2 = oVar.f79171k;
                    if (StringsKt.T(eVar.f45173a)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    appCompatImageView2.setVisibility(i3);
                    zT = StringsKt.T(eVar.f45173a);
                    dlsTextView = oVar.K;
                    if (zT) {
                        dlsTextView.setText(str3);
                    } else {
                        Locale locale = Locale.ROOT;
                        locale.getClass();
                        String upperCase = str3.toUpperCase(locale);
                        upperCase.getClass();
                        dlsTextView.setText(upperCase);
                    }
                    c2 = '\b';
                }
            } else {
                z4 = false;
                c2 = '\b';
                linearLayout.setVisibility(8);
            }
            setQATagModels(n0Var.M);
            if (a0Var != null) {
                arrayList2 = arrayList;
            } else if (a0Var.f83756h) {
                arrayList2 = arrayList;
                arrayList2.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.INSTARUSH, new w(this, 2)));
            } else {
                arrayList2 = arrayList;
                arrayList2.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.MAXSAVERR, new w(this, 3)));
            }
            r1 = oVar.t;
            this.f73834a.getClass();
            r10 = c2;
            if (a0Var != null) {
                r10 = z4;
            }
            r1.setVisibility(r10);
            if (a0Var != null) {
                r1.setDataModel(a0Var);
            }
            if (a0Var == null && a0Var.f83752d) {
                z5 = true;
            } else {
                z5 = z4;
            }
            b(z5);
            setPassPrice(n0Var.j0);
            setAccessibilityGoToCartView(n0Var.R);
            IMProductRating iMProductRating = oVar.H;
            in.swiggy.dls.im.componentkit.items.productRating.b bVar = n0Var.S;
            this.b.getClass();
            in.swiggy.dls.componentkit.snackbar.helpers.c.u(iMProductRating, bVar, linearLayout, true);
            function2 = n0Var.u;
            if (function2 != null) {
                function2.invoke(arrayList2);
            }
            favIconHelper = getFavIconHelper();
            if (favIconHelper != null) {
                kVar = n0Var.U;
                if (kVar != null) {
                    cVar = kVar.f84234a;
                } else {
                    cVar = null;
                }
                favIconHelper.e(oVar.r.getElevation(), cVar);
            }
            setActualPriceVisibility(n0Var);
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.F(this);
        }
        ((FrameLayout) gVar2.b).setVisibility(8);
        arrayList = arrayList3;
        oVar.N.setAlpha(z6 ? 1.0f : 0.5f);
        str = n0Var.f83918h;
        str2 = n0Var.z;
        DlsTextView dlsTextView4 = oVar.f79169i;
        if (str == null) {
            str = "";
        }
        dlsTextView4.setText(str);
        DlsTextView dlsTextView5 = oVar.I;
        if (str2 != null) {
            i2 = 8;
        } else {
            i2 = 8;
        }
        dlsTextView5.setVisibility(i2);
        if (str2 == null) {
            str2 = "";
        }
        dlsTextView5.setText(str2);
        setImageDimension(i4);
        setTopBadges(n0Var);
        setActualPrice(n0Var.f83921k);
        setFinalPrice(n0Var.f83922l);
        n(n0Var.a0, false);
        setInstaRushPrice(n0Var);
        setPriceTextSize(n0Var);
        String str5 = n0Var.f83919i;
        if (a0Var != null) {
            z2 = a0Var.f83752d;
        } else {
            z2 = false;
        }
        m(str5, z2);
        setBadge(n0Var.n);
        setOfferCallout(n0Var.X);
        if (!z) {
            setDataModels(n0Var.r);
        }
        setAvailable(z6);
        y0Var = n0Var.w;
        z3 = n0Var.x;
        if (y0Var != null) {
            eVar = y0Var.f84202d;
            str3 = y0Var.f84200a;
            if (z3) {
                z4 = false;
                linearLayout.setVisibility(0);
                AppCompatImageView appCompatImageView3 = oVar.f79171k;
                if (StringsKt.T(eVar.f45173a)) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                appCompatImageView3.setVisibility(i3);
                zT = StringsKt.T(eVar.f45173a);
                dlsTextView = oVar.K;
                if (zT) {
                    dlsTextView.setText(str3);
                } else {
                    Locale locale2 = Locale.ROOT;
                    locale2.getClass();
                    String upperCase2 = str3.toUpperCase(locale2);
                    upperCase2.getClass();
                    dlsTextView.setText(upperCase2);
                }
                c2 = '\b';
            } else {
                z4 = false;
                linearLayout.setVisibility(0);
                AppCompatImageView appCompatImageView4 = oVar.f79171k;
                if (StringsKt.T(eVar.f45173a)) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                appCompatImageView4.setVisibility(i3);
                zT = StringsKt.T(eVar.f45173a);
                dlsTextView = oVar.K;
                if (zT) {
                    dlsTextView.setText(str3);
                } else {
                    Locale locale3 = Locale.ROOT;
                    locale3.getClass();
                    String upperCase3 = str3.toUpperCase(locale3);
                    upperCase3.getClass();
                    dlsTextView.setText(upperCase3);
                }
                c2 = '\b';
            }
        } else {
            z4 = false;
            c2 = '\b';
            linearLayout.setVisibility(8);
        }
        setQATagModels(n0Var.M);
        if (a0Var != null) {
            arrayList2 = arrayList;
        } else if (a0Var.f83756h) {
            arrayList2 = arrayList;
            arrayList2.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.INSTARUSH, new w(this, 2)));
        } else {
            arrayList2 = arrayList;
            arrayList2.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.MAXSAVERR, new w(this, 3)));
        }
        r1 = oVar.t;
        this.f73834a.getClass();
        r10 = c2;
        if (a0Var != null) {
            r10 = z4;
        }
        r1.setVisibility(r10);
        if (a0Var != null) {
            r1.setDataModel(a0Var);
        }
        if (a0Var == null) {
            z5 = z4;
        } else {
            z5 = z4;
        }
        b(z5);
        setPassPrice(n0Var.j0);
        setAccessibilityGoToCartView(n0Var.R);
        IMProductRating iMProductRating2 = oVar.H;
        in.swiggy.dls.im.componentkit.items.productRating.b bVar2 = n0Var.S;
        this.b.getClass();
        in.swiggy.dls.componentkit.snackbar.helpers.c.u(iMProductRating2, bVar2, linearLayout, true);
        function2 = n0Var.u;
        if (function2 != null) {
            function2.invoke(arrayList2);
        }
        favIconHelper = getFavIconHelper();
        if (favIconHelper != null) {
            kVar = n0Var.U;
            if (kVar != null) {
                cVar = kVar.f84234a;
            } else {
                cVar = null;
            }
            favIconHelper.e(oVar.r.getElevation(), cVar);
        }
        setActualPriceVisibility(n0Var);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.F(this);
    }

    public void setBadge(List<in.swiggy.dls.im.componentkit.items.u> badges) {
        in.swiggy.dls.im.componentkit.items.u uVar;
        ItemBadgeType itemBadgeType;
        View view;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73836d;
        if (n0Var == null || !n0Var.E) {
            in.swiggy.android.widget_instamart_item.databinding.o oVar = this.binding;
            DlsTextView dlsTextView = oVar.f79168h;
            DlsTextView dlsTextView2 = oVar.f79165e;
            dlsTextView.setVisibility(8);
            oVar.D.setVisibility(8);
            dlsTextView2.setVisibility(8);
            oVar.q.setVisibility(8);
            y yVar = this.newBadgeViews;
            if (yVar != null && (view = yVar.f74118a) != null) {
                view.setVisibility(8);
            }
            in.swiggy.dls.im.componentkit.items.n0 n0Var2 = this.f73836d;
            int i2 = 0;
            if (n0Var2 != null && n0Var2.Y) {
                if ((n0Var2.G != null && n0Var2.E) || badges == null || (uVar = (in.swiggy.dls.im.componentkit.items.u) CollectionsKt.firstOrNull(badges)) == null || (itemBadgeType = uVar.f84162d) == ItemBadgeType.BADGE_TYPE_INVALID) {
                    return;
                }
                if (itemBadgeType == ItemBadgeType.BADGE_TYPE_AD) {
                    dlsTextView2.setVisibility(0);
                    return;
                }
                setupNewBadgeView(uVar);
                if (itemBadgeType == ItemBadgeType.BADGE_TYPE_HANDPICKED || itemBadgeType == ItemBadgeType.BADGE_TYPE_GOURMET) {
                    this.f73843k.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.D(itemBadgeType), new w(this, i2)));
                    return;
                }
                return;
            }
            in.swiggy.dls.im.componentkit.items.u uVar2 = null;
            Object obj = null;
            if (badges != null) {
                for (Object obj2 : badges) {
                    ItemBadgeType itemBadgeType2 = ((in.swiggy.dls.im.componentkit.items.u) obj2).f84162d;
                    if (itemBadgeType2 == ItemBadgeType.BADGE_TYPE_HANDPICKED || itemBadgeType2 == ItemBadgeType.BADGE_TYPE_GOURMET) {
                        obj = obj2;
                        break;
                    }
                }
                uVar2 = (in.swiggy.dls.im.componentkit.items.u) obj;
            }
            if (badges != null) {
                List<in.swiggy.dls.im.componentkit.items.u> list = badges;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((in.swiggy.dls.im.componentkit.items.u) it.next()).f84162d == ItemBadgeType.BADGE_TYPE_AD) {
                            dlsTextView2.setVisibility(0);
                            return;
                        }
                    }
                }
            }
            if (badges != null) {
                List<in.swiggy.dls.im.componentkit.items.u> list2 = badges;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((in.swiggy.dls.im.componentkit.items.u) it2.next()).f84162d == ItemBadgeType.BADGE_TYPE_PREVIOUSLY_BOUGHT) {
                            setupPreviouslyBoughtBadge(badges);
                            return;
                        }
                    }
                }
            }
            if (uVar2 != null) {
                setTooltipBadge(uVar2);
                return;
            }
            if (badges != null) {
                List<in.swiggy.dls.im.componentkit.items.u> list3 = badges;
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    return;
                }
                Iterator<T> it3 = list3.iterator();
                while (it3.hasNext()) {
                    if (((in.swiggy.dls.im.componentkit.items.u) it3.next()).f84162d == ItemBadgeType.BADGE_TYPE_SOURCE) {
                        setupSourceBadge(badges);
                        return;
                    }
                }
            }
        }
    }

    @Override // 
    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.n0 model) {
        model.getClass();
        this.f73836d = model;
        p(model, false);
    }

    public final void setFavorite(boolean favorite) {
        in.swiggy.dls.im.componentkit.models.k kVar;
        in.swiggy.dls.im.componentkit.utils.c favIconHelper = getFavIconHelper();
        if (favIconHelper != null) {
            in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73836d;
            favIconHelper.d((n0Var == null || (kVar = n0Var.U) == null) ? null : kVar.f84234a, favorite);
        }
    }

    public final void setNewBadgeViews(y yVar) {
        this.newBadgeViews = yVar;
    }

    public final void setQuantity(int quantity) {
        this.binding.f79166f.B(quantity);
    }

    public final void setTooltipBadge(@NotNull in.swiggy.dls.im.componentkit.items.u toolTipBadge) {
        Function2 function2;
        toolTipBadge.getClass();
        in.swiggy.android.widget_instamart_item.databinding.j jVar = this.f73837e;
        if (jVar != null) {
            jVar.f79130a.setVisibility(0);
        } else {
            this.binding.q.setVisibility(0);
        }
        in.swiggy.android.widget_instamart_item.databinding.j jVar2 = this.f73837e;
        if (jVar2 != null) {
            DlsTextView dlsTextView = jVar2.f79133e;
            jVar2.f79130a.setVisibility(0);
            String str = toolTipBadge.f84160a;
            ItemBadgeType itemBadgeType = toolTipBadge.f84162d;
            dlsTextView.setText(str);
            TextColor textColor = toolTipBadge.b;
            if (textColor != null) {
                dlsTextView.setTextColor(textColor);
            }
            in.swiggy.android.dls.imageloading.e eVar = toolTipBadge.f84163e;
            if (eVar != null) {
                ImageCard imageCard = jVar2.f79131c;
                String str2 = eVar.f45173a;
                in.swiggy.android.dls.imageloading.h hVar = eVar.b;
                in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
                o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str2).height, imageCard.getLayoutParams().width, str2), imageCard.getImageView$lib_release());
            }
            ConstraintLayout constraintLayout = jVar2.b;
            if (itemBadgeType == ItemBadgeType.BADGE_TYPE_GOURMET) {
                constraintLayout.setBackground((GradientDrawable) in.swiggy.dls.im.componentkit.utils.e.f84340a.getF87262a());
                in.swiggy.android.widget_instamart_item.databinding.j jVar3 = this.f73837e;
                if (jVar3 != null) {
                    jVar3.f79133e.setTextColor(TextColor.COLOR_PRIMARY_GOURMET);
                    ViewGroup.LayoutParams layoutParams = jVar3.f79131c.getLayoutParams();
                    androidx.constraintlayout.widget.e eVar2 = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
                    if (eVar2 != null) {
                        ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin = 0;
                    }
                }
            } else {
                constraintLayout.setBackgroundColor(k.a.z(toolTipBadge.f84161c, "#1BA672"));
                constraintLayout.setAlpha(0.9f);
            }
            if (itemBadgeType != ItemBadgeType.BADGE_TYPE_INSTA_UPGRADE) {
                this.f73843k.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.D(itemBadgeType), new u(jVar2, 1)));
                in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73836d;
                if (n0Var == null || (function2 = n0Var.t) == null) {
                    return;
                }
                function2.invoke(jVar2, itemBadgeType);
            }
        }
    }

    public void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.n0 model) {
        if (model != null) {
            this.f73836d = model;
            p(model, true);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.n0 m331getDataModel() {
        return this.f73836d;
    }
}
