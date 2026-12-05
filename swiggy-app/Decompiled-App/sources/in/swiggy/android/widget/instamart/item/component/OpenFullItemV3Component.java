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
import androidx.constraintlayout.widget.Guideline;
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
import in.swiggy.dls.im.componentkit.items.ItemBadgeType;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;
import in.swiggy.dls.im.componentkit.items.j1;
import in.swiggy.dls.im.componentkit.items.productRating.IMProductRating;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.ArrayList;
import java.util.Collection;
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
@Metadata(d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001J\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\u00020\u00022\u00020\u00022\u00020\u0002B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u0010J\u0019\u0010 \u001a\u00020\u000e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u000e2\b\b\u0002\u0010\"\u001a\u00020\u0012H\u0002¢\u0006\u0004\b#\u0010\u0015J\u0019\u0010&\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b(\u0010\u0010J\u0019\u0010+\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0012H\u0002¢\u0006\u0004\b.\u0010\u0015J\u0019\u00101\u001a\u00020\u000e2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020\u000e2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b3\u00102J\u0017\u00106\u001a\u00020\u000e2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\u00020\u000e2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u000108H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u000e2\u0006\u0010=\u001a\u000209H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020\u0016H\u0002¢\u0006\u0004\bA\u0010\u0019J\u0017\u0010C\u001a\u00020\u000e2\u0006\u0010B\u001a\u000209H\u0002¢\u0006\u0004\bC\u0010?R\u001d\u0010I\u001a\u0004\u0018\u00010D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010F\u001a\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/OpenFullItemV3Component;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/n0;", "Lin/swiggy/dls/im/componentkit/items/b0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/n0;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "setUpdatedDataModel", "", "favorite", "setFavorite", "(Z)V", "", "quantity", "setQuantity", "(I)V", "Landroid/view/View;", "getEntryView", "()Landroid/view/View;", "setActualPriceVisibility", "Lin/swiggy/dls/im/componentkit/items/g0;", "callout", "setOfferCallout", "(Lin/swiggy/dls/im/componentkit/items/g0;)V", "isMaxSaverUnlocked", "setFlippingText", "Lin/swiggy/dls/im/componentkit/items/s0;", "qaTagDataModel", "setQATagModels", "(Lin/swiggy/dls/im/componentkit/items/s0;)V", "setTopBadges", "Lin/swiggy/dls/im/componentkit/items/s;", "healthTag", "setHealthTag", "(Lin/swiggy/dls/im/componentkit/items/s;)V", "inStock", "setAvailable", "", "price", "setActualPrice", "(Ljava/lang/String;)V", "setFinalPrice", "Lin/swiggy/android/dls/addbutton/g;", "addButtonDataModel", "setDataModels", "(Lin/swiggy/android/dls/addbutton/g;)V", "", "Lin/swiggy/dls/im/componentkit/items/u;", "badges", "setBadge", "(Ljava/util/List;)V", "toolTipBadge", "setTooltipBadge", "(Lin/swiggy/dls/im/componentkit/items/u;)V", "dimensionWidth", "setImageDimension", "badge", "setupNewBadgeBackground", "Lin/swiggy/dls/im/componentkit/utils/c;", "j", "Lkotlin/Lazy;", "getFavIconHelper", "()Lin/swiggy/dls/im/componentkit/utils/c;", "favIconHelper", "in/swiggy/android/widget/instamart/item/component/v", "k", "getDummyImageLoader", "()Lin/swiggy/android/widget/instamart/item/component/v;", "dummyImageLoader", "Lin/swiggy/android/widget_instamart_item/databinding/m;", "getBinding", "()Lin/swiggy/android/widget_instamart_item/databinding/m;", CLConstants.CRED_TYPE_BINDING, "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OpenFullItemV3Component extends ConstraintLayout implements in.swiggy.dls.im.componentkit.items.b0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f73821l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.restaurantlist.usecase.a f73822a;
    public final /* synthetic */ in.swiggy.dls.componentkit.snackbar.helpers.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.widget_instamart_item.databinding.m f73823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.items.n0 f73824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.widget_instamart_item.databinding.j f73825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f73826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PlayerView f73827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public GradientDrawable f73828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f73829i;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final Lazy favIconHelper;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public final Lazy dummyImageLoader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenFullItemV3Component(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f73822a = new in.swiggy.dls.componentkit.restaurantlist.usecase.a(7);
        this.b = new in.swiggy.dls.componentkit.snackbar.helpers.c(7);
        this.f73826f = new ArrayList();
        this.favIconHelper = LazyKt.lazy(new s(this, 1));
        this.dummyImageLoader = LazyKt.lazy(new in.swiggy.android.widget.dish.compose.kit.q(26));
        View.inflate(context, in.swiggy.android.widget_instamart_item.f.im_ck_open_full_item_v3, this);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0249 A[PHI: r0
  0x0249: PHI (r0v16 int) = 
  (r0v15 int)
  (r0v17 int)
  (r0v18 int)
  (r0v19 int)
  (r0v20 int)
  (r0v21 int)
  (r0v22 int)
  (r0v23 int)
  (r0v24 int)
  (r0v25 int)
  (r0v26 int)
  (r0v27 int)
  (r0v28 int)
 binds: [B:21:0x0063, B:23:0x006d, B:25:0x0077, B:27:0x0081, B:29:0x008b, B:31:0x0095, B:33:0x009f, B:35:0x00a9, B:37:0x00b3, B:39:0x00bd, B:41:0x00c7, B:43:0x00d1, B:45:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:101:0x024d A[PHI: r0
  0x024d: PHI (r0v3 int) = (r0v2 int), (r0v8 int), (r0v9 int), (r0v10 int), (r0v11 int), (r0v12 int), (r0v13 int), (r0v14 int) binds: [B:5:0x0011, B:7:0x001b, B:9:0x0025, B:11:0x002f, B:13:0x0039, B:15:0x0043, B:17:0x004d, B:19:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x022d A[PHI: r0
  0x022d: PHI (r0v36 int) = (r0v35 int), (r0v37 int), (r0v38 int), (r0v39 int) binds: [B:55:0x011e, B:57:0x0128, B:59:0x0132, B:61:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    private final in.swiggy.android.widget_instamart_item.databinding.m getBinding() {
        in.swiggy.android.widget_instamart_item.databinding.m mVar;
        String str;
        View viewU;
        if (this.f73823c == null) {
            int i2 = in.swiggy.android.widget_instamart_item.e.above_price_barrier;
            if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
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
                                        if (dlsTextView3 != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.dotted_line;
                                            View viewU2 = com.facebook.appevents.c.u(this, i2);
                                            if (viewU2 != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.faster_icon;
                                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                                                if (appCompatImageView2 != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.final_price;
                                                    DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                    if (dlsTextView4 != null) {
                                                        i2 = in.swiggy.android.widget_instamart_item.e.flip_container;
                                                        OfferFlippingView offerFlippingView = (OfferFlippingView) com.facebook.appevents.c.u(this, i2);
                                                        if (offerFlippingView != null) {
                                                            i2 = in.swiggy.android.widget_instamart_item.e.guide;
                                                            if (((Guideline) com.facebook.appevents.c.u(this, i2)) != null) {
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
                                                                                        if (maxSaverPriceV2 == null || (viewU = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.media_container))) == null) {
                                                                                            str = "Missing required view with ID: ";
                                                                                            mVar = null;
                                                                                        } else {
                                                                                            in.swiggy.android.clusterwidget.databinding.g gVarB = in.swiggy.android.clusterwidget.databinding.g.b(viewU);
                                                                                            int i3 = in.swiggy.android.widget_instamart_item.e.newBadge;
                                                                                            View viewU3 = com.facebook.appevents.c.u(this, i3);
                                                                                            if (viewU3 != null) {
                                                                                                int i4 = in.swiggy.dls.im.componentkit.d.background;
                                                                                                View viewU4 = com.facebook.appevents.c.u(viewU3, i4);
                                                                                                if (viewU4 != null) {
                                                                                                    i4 = in.swiggy.dls.im.componentkit.d.badgeIC;
                                                                                                    ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewU3, i4);
                                                                                                    if (imageCard != null) {
                                                                                                        i4 = in.swiggy.dls.im.componentkit.d.new_badge_text;
                                                                                                        DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(viewU3, i4);
                                                                                                        if (dlsTextView6 != null) {
                                                                                                            in.swiggy.android.dls.databinding.h hVar = new in.swiggy.android.dls.databinding.h((ViewGroup) viewU3, viewU4, (View) imageCard, dlsTextView6, 16);
                                                                                                            i2 = in.swiggy.android.widget_instamart_item.e.offer;
                                                                                                            DlsTextView dlsTextView7 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                                            if (dlsTextView7 != null) {
                                                                                                                i2 = in.swiggy.android.widget_instamart_item.e.offer_row;
                                                                                                                LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(this, i2);
                                                                                                                if (linearLayout2 != null) {
                                                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.offerSubtitle;
                                                                                                                    DlsTextView dlsTextView8 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                                                    if (dlsTextView8 != null) {
                                                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.offerTitle;
                                                                                                                        DlsTextView dlsTextView9 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                                                        if (dlsTextView9 != null) {
                                                                                                                            i2 = in.swiggy.android.widget_instamart_item.e.offerTitleDottedLine;
                                                                                                                            mVar = null;
                                                                                                                            View viewU5 = com.facebook.appevents.c.u(this, i2);
                                                                                                                            if (viewU5 != null) {
                                                                                                                                i2 = in.swiggy.android.widget_instamart_item.e.overlay;
                                                                                                                                str = "Missing required view with ID: ";
                                                                                                                                View viewU6 = com.facebook.appevents.c.u(this, i2);
                                                                                                                                if (viewU6 != null) {
                                                                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.ppu;
                                                                                                                                    DlsTextView dlsTextView10 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                                                                    if (dlsTextView10 != null) {
                                                                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.price_bottom_barrier;
                                                                                                                                        if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                                                                            i2 = in.swiggy.android.widget_instamart_item.e.price_bottom_barrier_with_maxsaver;
                                                                                                                                            if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                                                                                i2 = in.swiggy.android.widget_instamart_item.e.price_right_barrier;
                                                                                                                                                if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.qa_tag;
                                                                                                                                                    QuantityAttributeComponent quantityAttributeComponent = (QuantityAttributeComponent) com.facebook.appevents.c.u(this, i2);
                                                                                                                                                    if (quantityAttributeComponent != null) {
                                                                                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.ratingSection;
                                                                                                                                                        IMProductRating iMProductRating = (IMProductRating) com.facebook.appevents.c.u(this, i2);
                                                                                                                                                        if (iMProductRating != null) {
                                                                                                                                                            i2 = in.swiggy.android.widget_instamart_item.e.short_description;
                                                                                                                                                            DlsTextView dlsTextView11 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                                                                                            if (dlsTextView11 != null) {
                                                                                                                                                                i2 = in.swiggy.android.widget_instamart_item.e.sla_tag;
                                                                                                                                                                LinearLayout linearLayout3 = (LinearLayout) com.facebook.appevents.c.u(this, i2);
                                                                                                                                                                if (linearLayout3 != null) {
                                                                                                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.sla_text;
                                                                                                                                                                    DlsTextView dlsTextView12 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                                                                                                    if (dlsTextView12 != null) {
                                                                                                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.sold_out_stamp_stub;
                                                                                                                                                                        ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(this, i2);
                                                                                                                                                                        if (viewStub2 != null) {
                                                                                                                                                                            i2 = in.swiggy.android.widget_instamart_item.e.strike_price_left;
                                                                                                                                                                            DlsStrikethroughTextView dlsStrikethroughTextView3 = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
                                                                                                                                                                            if (dlsStrikethroughTextView3 != null) {
                                                                                                                                                                                i2 = in.swiggy.android.widget_instamart_item.e.top_container;
                                                                                                                                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                                                                                                                                                                if (constraintLayout2 != null) {
                                                                                                                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.top_row;
                                                                                                                                                                                    if (((FrameLayout) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                                                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.wishlist_icon;
                                                                                                                                                                                        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(this, i2);
                                                                                                                                                                                        if (dLSLottieAnimationView != null) {
                                                                                                                                                                                            this.f73823c = new in.swiggy.android.widget_instamart_item.databinding.m(this, dlsStrikethroughTextView, dlsStrikethroughTextView2, dlsTextView, addItemButtonV2, appCompatImageView, dlsTextView2, dlsTextView3, viewU2, appCompatImageView2, dlsTextView4, offerFlippingView, appCompatImageView3, linearLayout, dlsTextView5, viewStub, cardContainer, constraintLayout, maxSaverPriceV2, gVarB, hVar, dlsTextView7, linearLayout2, dlsTextView8, dlsTextView9, viewU5, viewU6, dlsTextView10, quantityAttributeComponent, iMProductRating, dlsTextView11, linearLayout3, dlsTextView12, viewStub2, dlsStrikethroughTextView3, constraintLayout2, dLSLottieAnimationView);
                                                                                                                                                                                            viewStub.setOnInflateListener(new in.swiggy.android.discovery.fragmentcallback.a(this, 6));
                                                                                                                                                                                            in.swiggy.android.dish.dishviewmodels.h0.l(this);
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
                                                                                                                        } else {
                                                                                                                            str = "Missing required view with ID: ";
                                                                                                                            mVar = null;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        str = "Missing required view with ID: ";
                                                                                                                        mVar = null;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    str = "Missing required view with ID: ";
                                                                                                                    mVar = null;
                                                                                                                }
                                                                                                            } else {
                                                                                                                str = "Missing required view with ID: ";
                                                                                                                mVar = null;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewU3.getResources().getResourceName(i4)));
                                                                                                return null;
                                                                                            }
                                                                                            str = "Missing required view with ID: ";
                                                                                            mVar = null;
                                                                                            i2 = i3;
                                                                                        }
                                                                                    } else {
                                                                                        str = "Missing required view with ID: ";
                                                                                        mVar = null;
                                                                                    }
                                                                                } else {
                                                                                    str = "Missing required view with ID: ";
                                                                                    mVar = null;
                                                                                }
                                                                            } else {
                                                                                str = "Missing required view with ID: ";
                                                                                mVar = null;
                                                                            }
                                                                        } else {
                                                                            str = "Missing required view with ID: ";
                                                                            mVar = null;
                                                                        }
                                                                    } else {
                                                                        str = "Missing required view with ID: ";
                                                                        mVar = null;
                                                                    }
                                                                } else {
                                                                    str = "Missing required view with ID: ";
                                                                    mVar = null;
                                                                }
                                                            } else {
                                                                str = "Missing required view with ID: ";
                                                                mVar = null;
                                                            }
                                                        } else {
                                                            str = "Missing required view with ID: ";
                                                            mVar = null;
                                                        }
                                                    } else {
                                                        str = "Missing required view with ID: ";
                                                        mVar = null;
                                                    }
                                                } else {
                                                    str = "Missing required view with ID: ";
                                                    mVar = null;
                                                }
                                            } else {
                                                str = "Missing required view with ID: ";
                                                mVar = null;
                                            }
                                        } else {
                                            mVar = null;
                                        }
                                        str = "Missing required view with ID: ";
                                    } else {
                                        mVar = null;
                                        str = "Missing required view with ID: ";
                                    }
                                } else {
                                    mVar = null;
                                    str = "Missing required view with ID: ";
                                }
                            } else {
                                mVar = null;
                                str = "Missing required view with ID: ";
                            }
                        } else {
                            mVar = null;
                            str = "Missing required view with ID: ";
                        }
                    } else {
                        mVar = null;
                        str = "Missing required view with ID: ";
                    }
                } else {
                    mVar = null;
                    str = "Missing required view with ID: ";
                }
            } else {
                mVar = null;
                str = "Missing required view with ID: ";
            }
            com.google.gson.internal.c.s(str.concat(getResources().getResourceName(i2)));
            return mVar;
        }
        in.swiggy.android.widget_instamart_item.databinding.m mVar2 = this.f73823c;
        mVar2.getClass();
        return mVar2;
    }

    private final v getDummyImageLoader() {
        return (v) this.dummyImageLoader.getF87262a();
    }

    private final in.swiggy.dls.im.componentkit.utils.c getFavIconHelper() {
        return (in.swiggy.dls.im.componentkit.utils.c) this.favIconHelper.getF87262a();
    }

    public static MaxSaverPriceV2 l(OpenFullItemV3Component openFullItemV3Component) {
        return openFullItemV3Component.getBinding().s;
    }

    public static in.swiggy.dls.im.componentkit.utils.c m(OpenFullItemV3Component openFullItemV3Component) {
        in.swiggy.dls.im.componentkit.models.k kVar;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = openFullItemV3Component.f73824d;
        if (n0Var != null && (kVar = n0Var.U) != null) {
            if (kVar.b) {
                return new in.swiggy.dls.im.componentkit.utils.c(openFullItemV3Component.getBinding().K, false, 6);
            }
            openFullItemV3Component.getBinding().K.setVisibility(8);
        }
        return null;
    }

    public static ConstraintLayout n(OpenFullItemV3Component openFullItemV3Component) {
        return (ConstraintLayout) openFullItemV3Component.getBinding().u.f44995d;
    }

    public static MaxSaverPriceV2 o(OpenFullItemV3Component openFullItemV3Component) {
        return openFullItemV3Component.getBinding().s;
    }

    public static void p(OpenFullItemV3Component openFullItemV3Component, in.swiggy.dls.im.componentkit.items.u uVar) {
        Function1 function1;
        Function2 function2;
        boolean zIsAttachedToWindow = openFullItemV3Component.isAttachedToWindow();
        ArrayList arrayList = openFullItemV3Component.f73826f;
        if (zIsAttachedToWindow) {
            openFullItemV3Component.getBinding().p.setVisibility(0);
            in.swiggy.android.widget_instamart_item.databinding.j jVar = openFullItemV3Component.f73825e;
            if (jVar != null) {
                ImageCard imageCard = jVar.f79131c;
                DlsTextView dlsTextView = jVar.f79133e;
                jVar.f79130a.setVisibility(0);
                String str = uVar.f84160a;
                ItemBadgeType itemBadgeType = uVar.f84162d;
                dlsTextView.setText(str);
                TextColor textColor = uVar.b;
                if (textColor != null) {
                    dlsTextView.setTextColor(textColor);
                }
                in.swiggy.android.dls.imageloading.e eVar = uVar.f84163e;
                if (eVar != null) {
                    String str2 = eVar.f45173a;
                    in.swiggy.android.dls.imageloading.h hVar = eVar.b;
                    in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
                    o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str2).height, imageCard.getLayoutParams().width, str2), imageCard.getImageView$lib_release());
                }
                ConstraintLayout constraintLayout = jVar.b;
                if (itemBadgeType == ItemBadgeType.BADGE_TYPE_GOURMET) {
                    constraintLayout.setBackground((GradientDrawable) in.swiggy.dls.im.componentkit.utils.e.f84340a.getF87262a());
                    dlsTextView.setTextColor(TextColor.COLOR_PRIMARY_GOURMET);
                    ViewGroup.LayoutParams layoutParams = imageCard.getLayoutParams();
                    androidx.constraintlayout.widget.e eVar2 = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
                    if (eVar2 != null) {
                        ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin = 0;
                    }
                } else {
                    constraintLayout.setBackgroundColor(k.a.z(uVar.f84161c, "#1BA672"));
                    constraintLayout.setAlpha(0.9f);
                }
                arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.D(itemBadgeType), new u(jVar, 0)));
                in.swiggy.dls.im.componentkit.items.n0 n0Var = openFullItemV3Component.f73824d;
                if (n0Var != null && (function2 = n0Var.t) != null) {
                    function2.invoke(jVar, itemBadgeType);
                }
                in.swiggy.dls.im.componentkit.items.n0 n0Var2 = openFullItemV3Component.f73824d;
                if (n0Var2 == null || (function1 = n0Var2.u) == null) {
                    return;
                }
                function1.invoke(arrayList);
            }
        }
    }

    public static final void q(OpenFullItemV3Component openFullItemV3Component) {
        DlsTextView dlsTextView = openFullItemV3Component.getBinding().f79147k;
        dlsTextView.getPaint().setStrikeThruText(true);
        dlsTextView.setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
    }

    public static final void r(OpenFullItemV3Component openFullItemV3Component) {
        DlsTextView dlsTextView = openFullItemV3Component.getBinding().f79147k;
        dlsTextView.getPaint().setStrikeThruText(false);
        dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
    }

    private final void setActualPrice(String price) {
        getBinding().b.setText(price != null ? price : "");
        DlsStrikethroughTextView dlsStrikethroughTextView = getBinding().f79139c;
        if (price == null) {
            price = "";
        }
        dlsStrikethroughTextView.setText(price);
    }

    private final void setActualPriceVisibility(in.swiggy.dls.im.componentkit.items.n0 model) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var = model.N;
        boolean z = model.O || (a0Var != null && a0Var.f83756h);
        boolean z2 = (a0Var == null || a0Var.f83756h) ? false : true;
        if (z || z2) {
            getBinding().f79139c.setVisibility(8);
        } else {
            getBinding().b.setVisibility(8);
            getBinding().f79139c.setVisibility(0);
        }
    }

    private final void setAvailable(boolean inStock) {
        if (inStock) {
            in.swiggy.android.widget_instamart_item.databinding.m binding = getBinding();
            binding.f79141e.setVisibility(0);
            binding.r.setAlpha(1.0f);
            binding.H.setVisibility(8);
            return;
        }
        in.swiggy.android.widget_instamart_item.databinding.m binding2 = getBinding();
        binding2.f79141e.setVisibility(8);
        binding2.r.setAlpha(0.5f);
        binding2.H.setVisibility(0);
    }

    private final void setBadge(List<in.swiggy.dls.im.componentkit.items.u> badges) {
        in.swiggy.dls.im.componentkit.items.u uVar;
        String str;
        String str2;
        Object next;
        ItemBadgeType itemBadgeType;
        in.swiggy.dls.im.componentkit.items.u uVar2;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73824d;
        if (n0Var == null || !n0Var.E) {
            getBinding().f79143g.setVisibility(8);
            getBinding().A.setVisibility(8);
            getBinding().f79140d.setVisibility(8);
            getBinding().p.setVisibility(8);
            ((ConstraintLayout) getBinding().u.f44995d).setVisibility(8);
            in.swiggy.dls.im.componentkit.items.n0 n0Var2 = this.f73824d;
            if (n0Var2 != null && n0Var2.Y) {
                if ((n0Var2.G != null && n0Var2.E) || badges == null || (uVar2 = (in.swiggy.dls.im.componentkit.items.u) CollectionsKt.firstOrNull(badges)) == null) {
                    return;
                }
                String strK = uVar2.f84160a;
                ItemBadgeType itemBadgeType2 = uVar2.f84162d;
                if (itemBadgeType2 == ItemBadgeType.BADGE_TYPE_INVALID) {
                    return;
                }
                if (itemBadgeType2 == ItemBadgeType.BADGE_TYPE_AD) {
                    getBinding().f79140d.setVisibility(0);
                    return;
                }
                ((ConstraintLayout) getBinding().u.f44995d).setVisibility(0);
                in.swiggy.android.dls.databinding.h hVar = getBinding().u;
                boolean z = itemBadgeType2 == ItemBadgeType.BADGE_TYPE_SOURCE && StringsKt.K(strK, Constants.MessagePayloadKeys.FROM, true) && strK.length() > 17;
                DlsTextView dlsTextView = (DlsTextView) hVar.b;
                ImageCard imageCard = (ImageCard) hVar.f44994c;
                if (z) {
                    strK = defpackage.w.k("From ", (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(strK, new String[]{Constants.MessagePayloadKeys.FROM}, false, 0, 6, null)));
                }
                dlsTextView.setText(strK);
                TextColor textColor = uVar2.b;
                if (textColor != null) {
                    dlsTextView.setTextColor(textColor);
                }
                dlsTextView.setVisibility(0);
                setupNewBadgeBackground(uVar2);
                in.swiggy.android.dls.imageloading.e eVar = uVar2.f84163e;
                if (eVar != null) {
                    imageCard.setVisibility(0);
                    String str3 = eVar.f45173a;
                    in.swiggy.android.dls.imageloading.h hVar2 = eVar.b;
                    in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
                    o6.w(imageCard, gVar, hVar2.b(j4.d(imageCard, gVar, hVar2, str3).height, imageCard.getLayoutParams().width, str3), imageCard.getImageView$lib_release());
                }
                if (itemBadgeType2 == ItemBadgeType.BADGE_TYPE_HANDPICKED || itemBadgeType2 == ItemBadgeType.BADGE_TYPE_GOURMET) {
                    this.f73826f.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.D(itemBadgeType2), new s(this, 0)));
                    return;
                }
                return;
            }
            Object obj = null;
            Object obj2 = null;
            in.swiggy.dls.im.componentkit.items.u uVar3 = null;
            Object obj3 = null;
            if (n0Var2 != null && n0Var2.Q) {
                if (badges != null) {
                    for (Object obj4 : badges) {
                        ItemBadgeType itemBadgeType3 = ((in.swiggy.dls.im.componentkit.items.u) obj4).f84162d;
                        if (itemBadgeType3 == ItemBadgeType.BADGE_TYPE_HANDPICKED || itemBadgeType3 == ItemBadgeType.BADGE_TYPE_GOURMET) {
                            obj2 = obj4;
                            break;
                        }
                    }
                    uVar3 = (in.swiggy.dls.im.componentkit.items.u) obj2;
                }
                if (badges != null) {
                    List<in.swiggy.dls.im.componentkit.items.u> list = badges;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (((in.swiggy.dls.im.componentkit.items.u) it.next()).f84162d == ItemBadgeType.BADGE_TYPE_AD) {
                                getBinding().f79140d.setVisibility(0);
                                return;
                            }
                        }
                    }
                }
                if (uVar3 != null) {
                    setTooltipBadge(uVar3);
                    return;
                }
                return;
            }
            if (badges != null) {
                Iterator<T> it2 = badges.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    itemBadgeType = ((in.swiggy.dls.im.componentkit.items.u) next).f84162d;
                    if (itemBadgeType == ItemBadgeType.BADGE_TYPE_HANDPICKED) {
                        break;
                    }
                } while (itemBadgeType != ItemBadgeType.BADGE_TYPE_GOURMET);
                uVar = (in.swiggy.dls.im.componentkit.items.u) next;
            } else {
                uVar = null;
            }
            if (badges != null) {
                List<in.swiggy.dls.im.componentkit.items.u> list2 = badges;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (((in.swiggy.dls.im.componentkit.items.u) it3.next()).f84162d == ItemBadgeType.BADGE_TYPE_AD) {
                            getBinding().f79140d.setVisibility(0);
                            return;
                        }
                    }
                }
            }
            String str4 = "";
            if (badges != null) {
                List<in.swiggy.dls.im.componentkit.items.u> list3 = badges;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator<T> it4 = list3.iterator();
                    while (it4.hasNext()) {
                        if (((in.swiggy.dls.im.componentkit.items.u) it4.next()).f84162d == ItemBadgeType.BADGE_TYPE_PREVIOUSLY_BOUGHT) {
                            for (Object obj5 : list3) {
                                if (((in.swiggy.dls.im.componentkit.items.u) obj5).f84162d == ItemBadgeType.BADGE_TYPE_PREVIOUSLY_BOUGHT) {
                                    obj3 = obj5;
                                    break;
                                }
                            }
                            in.swiggy.dls.im.componentkit.items.u uVar4 = (in.swiggy.dls.im.componentkit.items.u) obj3;
                            DlsTextView dlsTextView2 = getBinding().f79143g;
                            if (uVar4 != null && (str2 = uVar4.f84160a) != null) {
                                str4 = str2;
                            }
                            dlsTextView2.setText(str4);
                            getBinding().f79143g.setVisibility(0);
                            getBinding().A.setVisibility(0);
                            return;
                        }
                    }
                }
            }
            if (uVar != null) {
                setTooltipBadge(uVar);
                return;
            }
            if (badges != null) {
                List<in.swiggy.dls.im.componentkit.items.u> list4 = badges;
                if ((list4 instanceof Collection) && list4.isEmpty()) {
                    return;
                }
                Iterator<T> it5 = list4.iterator();
                while (it5.hasNext()) {
                    if (((in.swiggy.dls.im.componentkit.items.u) it5.next()).f84162d == ItemBadgeType.BADGE_TYPE_SOURCE) {
                        for (Object obj6 : list4) {
                            if (((in.swiggy.dls.im.componentkit.items.u) obj6).f84162d == ItemBadgeType.BADGE_TYPE_SOURCE) {
                                obj = obj6;
                                break;
                            }
                        }
                        in.swiggy.dls.im.componentkit.items.u uVar5 = (in.swiggy.dls.im.componentkit.items.u) obj;
                        DlsTextView dlsTextView3 = getBinding().f79143g;
                        if (uVar5 != null && (str = uVar5.f84160a) != null) {
                            str4 = str;
                        }
                        dlsTextView3.setText(str4);
                        getBinding().f79143g.setVisibility(0);
                        getBinding().A.setVisibility(0);
                        return;
                    }
                }
            }
        }
    }

    private final void setDataModels(in.swiggy.android.dls.addbutton.g addButtonDataModel) {
        getBinding().q.setDataModel(new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BACKGROUND_SECONDARY), in.swiggy.android.dls.cardcontainer.f.n, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        getBinding().f79141e.setDataModel(addButtonDataModel);
    }

    private final void setFinalPrice(String price) {
        DlsTextView dlsTextView = getBinding().f79147k;
        if (price == null) {
            price = "";
        }
        dlsTextView.setText(price);
    }

    private final void setFlippingText(boolean isMaxSaverUnlocked) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        getBinding().v.setVisibility(8);
        getBinding().f79145i.setVisibility(8);
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73824d;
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
            getBinding().f79148l.setVisibility(8);
            return;
        }
        getBinding().f79148l.setVisibility(0);
        if (list.isEmpty()) {
            getBinding().f79148l.setVisibility(8);
            return;
        }
        if (list.size() == 1) {
            in.swiggy.dls.im.componentkit.items.o oVar = (in.swiggy.dls.im.componentkit.items.o) list.get(0);
            getBinding().f79148l.setData(new in.swiggy.dls.im.componentkit.items.n(oVar.f83924a, oVar.b, null, null, null, null, null, null, null, 2044));
        } else if (list.size() == 2) {
            in.swiggy.dls.im.componentkit.items.o oVar2 = (in.swiggy.dls.im.componentkit.items.o) list.get(0);
            in.swiggy.dls.im.componentkit.items.o oVar3 = (in.swiggy.dls.im.componentkit.items.o) list.get(1);
            getBinding().f79148l.setData(new in.swiggy.dls.im.componentkit.items.n(oVar2.f83924a, oVar2.b, null, null, oVar3.f83924a, oVar3.b, null, null, null, 1996));
        }
    }

    private final void setHealthTag(in.swiggy.dls.im.componentkit.items.s healthTag) {
        if (healthTag != null) {
            String str = healthTag.f83986c;
            List list = healthTag.f83985a;
            if (!list.isEmpty()) {
                getBinding().n.setVisibility(0);
                getBinding().o.setText((CharSequence) CollectionsKt.firstOrNull(list));
                getBinding().o.setTextColor(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(healthTag.b, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
                if (StringsKt.T(str)) {
                    return;
                }
                healthTag.f83987d.a(str, getBinding().f79149m, getDummyImageLoader());
                getBinding().f79149m.setVisibility(0);
                return;
            }
        }
        getBinding().n.setVisibility(8);
    }

    private final void setImageDimension(int dimensionWidth) {
        int dimensionPixelSize = dimensionWidth - getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_22dp);
        ConstraintLayout constraintLayout = getBinding().J;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = (int) (((double) dimensionPixelSize) * 1.12d);
        layoutParams.width = dimensionPixelSize;
        constraintLayout.setLayoutParams(layoutParams);
    }

    private final void setOfferCallout(in.swiggy.dls.im.componentkit.items.g0 callout) {
        if (callout != null) {
            String str = callout.b;
            String str2 = callout.f83828a;
            String str3 = callout.f83833g;
            boolean z = str3 == null || StringsKt.T(str3);
            boolean z2 = !z;
            getBinding().y.setVisibility((str2 == null || str2.length() == 0) ? 8 : 0);
            getBinding().x.setVisibility((str == null || StringsKt.T(str)) ? 8 : 0);
            getBinding().z.setVisibility(z ? 8 : 0);
            getBinding().x.setText(str);
            TextColor textColor = callout.f83831e;
            if (textColor != null) {
                getBinding().x.setTextColor(textColor);
            }
            getBinding().y.setText(str2);
            TextColor textColor2 = callout.f83829c;
            if (textColor2 != null) {
                getBinding().y.setTextColor(textColor2);
            }
            getBinding().y.setOnClickListener(new t(z2, callout, 0));
        }
    }

    private final void setQATagModels(in.swiggy.dls.im.componentkit.items.s0 qaTagDataModel) {
        if (qaTagDataModel != null) {
            getBinding().C.setVisibility(0);
            getBinding().C.setDataModel(qaTagDataModel);
        }
    }

    private final void setTooltipBadge(in.swiggy.dls.im.componentkit.items.u toolTipBadge) {
        getBinding().f79138a.post(new in.swiggy.android.splashrevamped.helper.e(9, this, toolTipBadge));
    }

    private final void setTopBadges(in.swiggy.dls.im.componentkit.items.n0 model) {
        in.swiggy.dls.im.componentkit.items.v0 v0Var;
        if (!model.E || (v0Var = model.G) == null) {
            getBinding().f79142f.setVisibility(8);
        } else {
            v0Var.f84179d.a(v0Var.f84178c.b(getBinding().f79142f.getLayoutParams().height, getBinding().f79142f.getLayoutParams().width, v0Var.b), getBinding().f79142f, getDummyImageLoader());
            getBinding().f79142f.setVisibility(0);
        }
        setHealthTag(model.g0);
    }

    private final void setupNewBadgeBackground(in.swiggy.dls.im.componentkit.items.u badge) {
        String str = badge.f84161c;
        if (!Intrinsics.e(str, this.f73829i) || this.f73828h == null) {
            int iZ = in.swiggy.android.widget.grid.rxcards.view.di.b.Z(str, 0);
            this.f73828h = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{iZ, androidx.core.graphics.b.e(iZ, 216), androidx.core.graphics.b.e(iZ, 137), androidx.core.graphics.b.e(iZ, 38), 0});
            this.f73829i = str;
        }
        ((View) getBinding().u.f44996e).setBackground(this.f73828h);
        ((View) getBinding().u.f44996e).setVisibility(0);
    }

    @Override // in.swiggy.dls.im.componentkit.items.b0
    public final void b(boolean z) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        MaxSaverPriceV2 maxSaverPriceV2 = getBinding().s;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73824d;
        String str = null;
        in.swiggy.dls.im.componentkit.items.a0 a0Var2 = n0Var != null ? n0Var.N : null;
        String str2 = n0Var != null ? n0Var.f83919i : null;
        String str3 = n0Var != null ? n0Var.a0 : null;
        if (n0Var != null && (a0Var = n0Var.N) != null) {
            str = a0Var.f83751c;
        }
        OpenFullItemV3Component$maxSaverUnlocked$1 openFullItemV3Component$maxSaverUnlocked$1 = new OpenFullItemV3Component$maxSaverUnlocked$1(2, this, OpenFullItemV3Component.class, "setDiscount", "setDiscount(Ljava/lang/String;Z)V", 0);
        OpenFullItemV3Component$maxSaverUnlocked$2 openFullItemV3Component$maxSaverUnlocked$2 = new OpenFullItemV3Component$maxSaverUnlocked$2(2, this, OpenFullItemV3Component.class, "setPPU", "setPPU(Ljava/lang/String;Z)V", 0);
        OpenFullItemV3Component$maxSaverUnlocked$3 openFullItemV3Component$maxSaverUnlocked$3 = new OpenFullItemV3Component$maxSaverUnlocked$3(0, this, OpenFullItemV3Component.class, "strikeFinalPrice", "strikeFinalPrice()V", 0);
        OpenFullItemV3Component$maxSaverUnlocked$4 openFullItemV3Component$maxSaverUnlocked$4 = new OpenFullItemV3Component$maxSaverUnlocked$4(0, this, OpenFullItemV3Component.class, "unStrikeFinalPrice", "unStrikeFinalPrice()V", 0);
        this.f73822a.getClass();
        in.swiggy.dls.componentkit.restaurantlist.usecase.a.B(maxSaverPriceV2, a0Var2, str2, str3, str, z, openFullItemV3Component$maxSaverUnlocked$1, openFullItemV3Component$maxSaverUnlocked$2, openFullItemV3Component$maxSaverUnlocked$3, openFullItemV3Component$maxSaverUnlocked$4);
    }

    @NotNull
    public final View getEntryView() {
        return getBinding().f79138a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        in.swiggy.dls.im.componentkit.utils.c favIconHelper = getFavIconHelper();
        if (favIconHelper != null) {
            favIconHelper.b();
        }
        this.f73828h = null;
        this.f73829i = null;
        this.f73827g = null;
        this.f73825e = null;
    }

    public final void s(String str, Integer num, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, int i2, int i3) {
        String strB = hVar.b(i3, i2, str);
        AppCompatImageView appCompatImageView = (AppCompatImageView) getBinding().t.f31142d;
        gVar.a(strB, appCompatImageView, new in.swiggy.android.mxn_common.helpers.b(19));
        if (num != null) {
            appCompatImageView.setBackgroundResource(num.intValue());
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.n0 model) {
        model.getClass();
        this.f73824d = model;
        v(model, false);
    }

    public final void setFavorite(boolean favorite) {
        in.swiggy.dls.im.componentkit.models.k kVar;
        in.swiggy.dls.im.componentkit.utils.c favIconHelper = getFavIconHelper();
        if (favIconHelper != null) {
            in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73824d;
            favIconHelper.d((n0Var == null || (kVar = n0Var.U) == null) ? null : kVar.f84234a, favorite);
        }
    }

    public final void setQuantity(int quantity) {
        getBinding().f79141e.B(quantity);
    }

    public final void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.n0 model) {
        if (model != null) {
            this.f73824d = model;
            v(model, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0037  */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    public final void t(String str, boolean z) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        int i2 = 0;
        getBinding().w.setVisibility(0);
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73824d;
        if ((n0Var != null ? n0Var.N : null) == null || n0Var == null || (a0Var = n0Var.N) == null || !a0Var.f83756h) {
            List list = n0Var != null ? n0Var.W : null;
            if ((list != null && !list.isEmpty()) || z) {
                setFlippingText(z);
            } else if (str != null || str.length() == 0) {
                getBinding().v.setVisibility(8);
                getBinding().f79145i.setVisibility(8);
            } else {
                getBinding().v.setVisibility(0);
                getBinding().f79145i.setVisibility(0);
                getBinding().v.setText(str);
            }
        } else if (str != null) {
            getBinding().v.setVisibility(8);
            getBinding().f79145i.setVisibility(8);
        } else {
            getBinding().v.setVisibility(8);
            getBinding().f79145i.setVisibility(8);
        }
        LinearLayout linearLayout = getBinding().w;
        if (getBinding().v.getVisibility() != 0 && getBinding().f79148l.getVisibility() != 0) {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
    }

    public final void u(String str, boolean z) {
        in.swiggy.dls.im.componentkit.items.n0 n0Var;
        if (str == null || StringsKt.T(str) || !((n0Var = this.f73824d) == null || n0Var.b0)) {
            getBinding().B.setVisibility(8);
            return;
        }
        TextColor textColor = z ? TextColor.MAX_SAVER_PRIMARY : TextColor.TEXT_COLOR_LOW_EMPHASIS;
        float f2 = z ? 0.6f : 1.0f;
        DlsTextView dlsTextView = getBinding().B;
        dlsTextView.setTextColor(textColor);
        dlsTextView.setAlpha(f2);
        dlsTextView.setVisibility(0);
        dlsTextView.setText(dlsTextView.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_ppu_price, str));
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x0228  */
    /* JADX WARN: Multi-variable type inference failed */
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
    public final void v(in.swiggy.dls.im.componentkit.items.n0 n0Var, boolean z) {
        boolean z2;
        in.swiggy.dls.im.componentkit.items.n0 n0Var2;
        Function1 function1;
        int i2;
        String string;
        char c2;
        in.swiggy.dls.im.componentkit.items.n0 n0Var3;
        in.swiggy.android.widget_instamart_item.databinding.m binding = getBinding();
        DlsTextView dlsTextView = binding.f79143g;
        in.swiggy.android.dls.databinding.h hVar = binding.u;
        dlsTextView.setVisibility(8);
        binding.A.setVisibility(8);
        binding.f79140d.setVisibility(8);
        binding.v.setVisibility(8);
        binding.F.setVisibility(8);
        binding.p.setVisibility(8);
        in.swiggy.android.widget_instamart_item.databinding.j jVar = this.f73825e;
        if (jVar != null) {
            jVar.f79130a.setVisibility(8);
        }
        ((ConstraintLayout) hVar.f44995d).setVisibility(8);
        ((View) hVar.f44996e).setVisibility(8);
        ((DlsTextView) hVar.b).setVisibility(8);
        ((ImageCard) hVar.f44994c).setVisibility(8);
        binding.y.setVisibility(8);
        binding.x.setVisibility(8);
        binding.z.setVisibility(8);
        binding.f79148l.setVisibility(8);
        binding.B.setVisibility(8);
        ArrayList arrayList = this.f73826f;
        arrayList.clear();
        in.swiggy.dls.im.componentkit.items.a0 a0Var = n0Var.N;
        String str = n0Var.f83922l;
        String str2 = n0Var.f83921k;
        int i3 = n0Var.o;
        boolean z3 = n0Var.f83923m;
        boolean z4 = n0Var.O;
        List list = n0Var.f83915e;
        in.swiggy.android.dls.imageloading.e eVar = n0Var.f83912a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add((in.swiggy.dls.im.componentkit.items.f0) it.next());
        }
        in.swiggy.android.dls.imageloading.h hVar2 = eVar.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        if (arrayList2.isEmpty()) {
            ((FrameLayout) getBinding().t.b).setVisibility(8);
            z2 = false;
        } else {
            ((FrameLayout) getBinding().t.b).setVisibility(0);
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_22dp);
            in.swiggy.dls.im.componentkit.items.n0 n0Var4 = this.f73824d;
            int i4 = (int) ((i3 - (dimensionPixelSize * 2)) * (n0Var4 != null ? n0Var4.q : 1.0f));
            int i5 = (int) (((double) i4) * 1.12d);
            in.swiggy.dls.im.componentkit.items.f0 f0Var = (in.swiggy.dls.im.componentkit.items.f0) CollectionsKt.firstOrNull(arrayList2);
            if (f0Var == null) {
                z2 = false;
            } else {
                if (f0Var instanceof in.swiggy.dls.im.componentkit.items.d0) {
                    in.swiggy.dls.im.componentkit.items.d0 d0Var = (in.swiggy.dls.im.componentkit.items.d0) f0Var;
                    PlayerView playerView = this.f73827g;
                    if (playerView != null) {
                        playerView.setVisibility(8);
                    }
                    ((AppCompatImageView) getBinding().t.f31142d).setVisibility(0);
                    z2 = false;
                    s(d0Var.f83802a, d0Var.b, hVar2, gVar, i4, i5);
                } else {
                    z2 = false;
                    z2 = false;
                    z2 = false;
                    z2 = false;
                    if (!(f0Var instanceof in.swiggy.dls.im.componentkit.items.e0)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    in.swiggy.dls.im.componentkit.items.e0 e0Var = (in.swiggy.dls.im.componentkit.items.e0) f0Var;
                    if (this.f73827g == null) {
                        PlayerView playerView2 = (PlayerView) ((FrameLayout) getBinding().t.b).findViewById(in.swiggy.dls.im.componentkit.d.playerViewLayout);
                        this.f73827g = playerView2;
                        if (playerView2 == null) {
                            ViewStub viewStub = (ViewStub) getBinding().t.f31141c;
                            if (viewStub.getParent() != null) {
                                viewStub.inflate();
                                this.f73827g = (PlayerView) ((FrameLayout) getBinding().t.b).findViewById(in.swiggy.dls.im.componentkit.d.playerViewLayout);
                            }
                        }
                    }
                    PlayerView playerView3 = this.f73827g;
                    if (playerView3 != null) {
                        playerView3.setVisibility(0);
                    }
                    ((AppCompatImageView) getBinding().t.f31142d).setVisibility(0);
                    s(e0Var.f83818d, Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), hVar2, gVar, i4, i5);
                    PlayerView playerView4 = this.f73827g;
                    if (playerView4 != null && (n0Var2 = this.f73824d) != null && (function1 = n0Var2.v) != null) {
                        function1.invoke(new j1(playerView4, (AppCompatImageView) getBinding().t.f31142d, e0Var));
                    }
                }
                ((FrameLayout) getBinding().t.b).setOnClickListener(new in.swiggy.android.track.v4.fragment.a(this, 8));
            }
        }
        getBinding().J.setAlpha(z3 ? 1.0f : 0.5f);
        String str3 = n0Var.f83918h;
        String str4 = n0Var.z;
        DlsTextView dlsTextView2 = getBinding().f79144h;
        if (str3 == null) {
            str3 = "";
        }
        dlsTextView2.setText(str3);
        in.swiggy.dls.im.componentkit.items.n0 n0Var5 = this.f73824d;
        if (n0Var5 == null || !n0Var5.Q) {
            DlsTextView dlsTextView3 = getBinding().E;
            if (str4 == null || (string = StringsKt.u0(str4).toString()) == null) {
                i2 = 8;
            } else {
                if (((string.length() == 0 ? (char) 1 : z2 ? 1 : 0) ^ 1) != 1) {
                    i2 = 8;
                } else {
                    in.swiggy.dls.im.componentkit.items.n0 n0Var6 = this.f73824d;
                    if (Intrinsics.e(n0Var6 != null ? n0Var6.P : null, in.swiggy.dls.im.componentkit.items.x.f84194e)) {
                        i2 = z2 ? 1 : 0;
                    } else {
                        i2 = 8;
                    }
                }
            }
            dlsTextView3.setVisibility(i2);
            if (str4 == null) {
                str4 = "";
            }
            dlsTextView3.setText(str4);
        } else {
            getBinding().E.setVisibility(8);
        }
        setImageDimension(i3);
        setTopBadges(n0Var);
        setActualPrice(str2);
        setFinalPrice(str);
        t(n0Var.f83919i, a0Var != null ? a0Var.f83752d : z2 ? 1 : 0);
        setBadge(n0Var.n);
        setOfferCallout(n0Var.X);
        if (!z) {
            setDataModels(n0Var.r);
        }
        setAvailable(z3);
        in.swiggy.dls.im.componentkit.items.y0 y0Var = n0Var.w;
        boolean z5 = n0Var.x;
        if (y0Var != null) {
            String str5 = y0Var.f84200a;
            if ((z5 || (n0Var3 = this.f73824d) == null || !n0Var3.f83923m) && StringsKt.u0(str5).toString().length() != 0) {
                getBinding().F.setVisibility(z2 ? 1 : 0);
                AppCompatImageView appCompatImageView = getBinding().f79146j;
                in.swiggy.dls.im.componentkit.items.n0 n0Var7 = this.f73824d;
                appCompatImageView.setVisibility((n0Var7 == null || !n0Var7.f83923m || y0Var.f84202d.f45173a.length() <= 0) ? 8 : z2 ? 1 : 0);
                DlsTextView dlsTextView4 = getBinding().G;
                Locale locale = Locale.ROOT;
                locale.getClass();
                String upperCase = str5.toUpperCase(locale);
                upperCase.getClass();
                dlsTextView4.setText(upperCase);
            } else {
                getBinding().F.setVisibility(8);
            }
        } else {
            getBinding().F.setVisibility(8);
        }
        setQATagModels(n0Var.M);
        u(n0Var.a0, z2);
        if (z4 || (a0Var != null && a0Var.f83756h)) {
            getBinding().I.setVisibility(z4 ? z2 ? 1 : 0 : 8);
            DlsStrikethroughTextView dlsStrikethroughTextView = getBinding().I;
            if (str2 == null) {
                str2 = "";
            }
            dlsStrikethroughTextView.setText(str2);
            getBinding().f79147k.setVisibility(!z4 ? z2 ? 1 : 0 : 8);
            c2 = '\b';
            getBinding().b.setVisibility(8);
            getBinding().f79139c.setVisibility(8);
            u(a0Var != null ? a0Var.f83759k : null, z2);
        } else {
            getBinding().I.setVisibility(8);
            getBinding().f79147k.setVisibility(z2 ? 1 : 0);
            DlsTextView dlsTextView5 = getBinding().f79147k;
            if (str == null) {
                str = "";
            }
            dlsTextView5.setText(str);
            getBinding().b.setVisibility(z2 ? 1 : 0);
            getBinding().f79139c.setVisibility(z2 ? 1 : 0);
            c2 = '\b';
        }
        if (a0Var != null) {
            if (a0Var.f83756h) {
                arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.INSTARUSH, new s(this, 2)));
            } else {
                arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.MAXSAVERR, new s(this, 3)));
            }
        }
        MaxSaverPriceV2 maxSaverPriceV2 = getBinding().s;
        this.f73822a.getClass();
        maxSaverPriceV2.setVisibility(a0Var == null ? c2 : z2 ? 1 : 0);
        if (a0Var != null) {
            maxSaverPriceV2.setDataModel(a0Var);
        }
        if (a0Var != null && a0Var.f83752d) {
            z2 = true;
        }
        b(z2);
        IMProductRating iMProductRating = getBinding().D;
        in.swiggy.dls.im.componentkit.items.productRating.b bVar = n0Var.S;
        LinearLayout linearLayout = getBinding().F;
        this.b.getClass();
        in.swiggy.dls.componentkit.snackbar.helpers.c.u(iMProductRating, bVar, linearLayout, true);
        in.swiggy.dls.im.componentkit.utils.c favIconHelper = getFavIconHelper();
        if (favIconHelper != null) {
            in.swiggy.dls.im.componentkit.models.k kVar = n0Var.U;
            favIconHelper.e(getBinding().q.getElevation(), kVar != null ? kVar.f84234a : null);
        }
        setActualPriceVisibility(n0Var);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.F(this);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.n0 m329getDataModel() {
        return this.f73824d;
    }
}
