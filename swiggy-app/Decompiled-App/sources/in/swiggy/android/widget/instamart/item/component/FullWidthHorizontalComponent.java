package in.swiggy.android.widget.instamart.item.component;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.ui.PlayerView;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.im.componentkit.items.ItemBadgeType;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;
import in.swiggy.dls.im.componentkit.items.j1;
import in.swiggy.dls.im.componentkit.items.productRating.IMProductRating;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\u000e2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b)\u0010\u0010J\u0019\u0010,\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u000e2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010$H\u0002¢\u0006\u0004\b0\u0010(J\u0019\u00103\u001a\u00020\u000e2\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010>\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/FullWidthHorizontalComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/n0;", "Lin/swiggy/dls/im/componentkit/items/b0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/n0;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "setUpdatedDataModel", "", "quantity", "setQuantity", "(I)V", "Lin/swiggy/android/dls/cardcontainer/CardContainer;", "getEntryView", "()Lin/swiggy/android/dls/cardcontainer/CardContainer;", "", "inStock", "setAvailable", "(Z)V", "Lin/swiggy/dls/im/componentkit/items/y0;", "slaTagDataModel", "setSlaTag", "(Lin/swiggy/dls/im/componentkit/items/y0;)V", "Lin/swiggy/dls/im/componentkit/items/productRating/b;", "setProductRatingTag", "(Lin/swiggy/dls/im/componentkit/items/productRating/b;)V", "", "Lin/swiggy/dls/im/componentkit/items/u;", "itemBadges", "setBadge", "(Ljava/util/List;)V", "setPrices", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "setDescription", "(Ljava/lang/String;)V", "Lin/swiggy/dls/im/componentkit/items/o;", "flipTextData", "setOfferHighlights", "Lin/swiggy/dls/im/componentkit/items/a0;", "maxSaverPriceDataModel", "setMaxSaverTag", "(Lin/swiggy/dls/im/componentkit/items/a0;)V", "Lin/swiggy/android/widget/instamart/item/component/h;", "o", "Lkotlin/Lazy;", "getCustomViewPool", "()Lin/swiggy/android/widget/instamart/item/component/h;", "customViewPool", "p", "getSwitchPriceTagVerticalInsetPx", "()I", "switchPriceTagVerticalInsetPx", "Lin/swiggy/android/widget_instamart_item/databinding/i;", "getBinding", "()Lin/swiggy/android/widget_instamart_item/databinding/i;", CLConstants.CRED_TYPE_BINDING, "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FullWidthHorizontalComponent extends ConstraintLayout implements in.swiggy.dls.im.componentkit.items.b0 {
    public static final /* synthetic */ int q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget_instamart_item.databinding.i f73781a;
    public in.swiggy.dls.im.componentkit.items.n0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PlayerView f73782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j1 f73783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f73784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Triple f73785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ValueAnimator f73786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f73787h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f73788i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Function0 f73789j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.widget.instamart.item.component.shoppingList.a f73790k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f73791l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f73792m;
    public int n;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy customViewPool;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy switchPriceTagVerticalInsetPx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullWidthHorizontalComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f73792m = -1;
        this.n = -1;
        this.customViewPool = LazyKt.lazy(new in.swiggy.android.commons.utils.z(context, 12));
        this.switchPriceTagVerticalInsetPx = LazyKt.lazy(new m(this, 2));
        View.inflate(context, in.swiggy.android.widget_instamart_item.f.im_ck_full_width_horizontal_item, this);
    }

    private final in.swiggy.android.widget_instamart_item.databinding.i getBinding() {
        View viewU;
        View viewU2;
        in.swiggy.android.widget_instamart_item.databinding.i iVar = this.f73781a;
        if (iVar != null) {
            return iVar;
        }
        int i2 = in.swiggy.android.widget_instamart_item.e.actual_price;
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
        if (dlsStrikethroughTextView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.actual_price_v2;
            DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
            if (dlsStrikethroughTextView2 != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.adIcon;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                if (dlsTextView != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.add_to_cart;
                    AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(this, i2);
                    if (addItemButtonV2 != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.description;
                        DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                        if (dlsTextView2 != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.final_price;
                            DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                            if (dlsTextView3 != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.flip_container;
                                OfferFlippingView offerFlippingView = (OfferFlippingView) com.facebook.appevents.c.u(this, i2);
                                if (offerFlippingView != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.image_container;
                                    CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(this, i2);
                                    if (cardContainer != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.max_saver_tag;
                                        MaxSaverPriceV2 maxSaverPriceV2 = (MaxSaverPriceV2) com.facebook.appevents.c.u(this, i2);
                                        if (maxSaverPriceV2 != null && (viewU = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.media_container))) != null) {
                                            in.swiggy.android.clusterwidget.databinding.g gVarB = in.swiggy.android.clusterwidget.databinding.g.b(viewU);
                                            i2 = in.swiggy.android.widget_instamart_item.e.prices_end_barrier;
                                            if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.rating_and_sla_bottom_barrier;
                                                if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.ratingSection;
                                                    IMProductRating iMProductRating = (IMProductRating) com.facebook.appevents.c.u(this, i2);
                                                    if (iMProductRating != null && (viewU2 = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.sla_separator))) != null) {
                                                        i2 = in.swiggy.android.widget_instamart_item.e.sla_text;
                                                        DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                        if (dlsTextView4 != null) {
                                                            i2 = in.swiggy.android.widget_instamart_item.e.sold_out_stamp_stub;
                                                            ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(this, i2);
                                                            if (viewStub != null) {
                                                                i2 = in.swiggy.android.widget_instamart_item.e.switch_item_animation_overlay;
                                                                SwitchItemAnimationOverlayView switchItemAnimationOverlayView = (SwitchItemAnimationOverlayView) com.facebook.appevents.c.u(this, i2);
                                                                if (switchItemAnimationOverlayView != null) {
                                                                    i2 = in.swiggy.android.widget_instamart_item.e.variant_quantity_tags;
                                                                    SwiggyFlowView swiggyFlowView = (SwiggyFlowView) com.facebook.appevents.c.u(this, i2);
                                                                    if (swiggyFlowView != null) {
                                                                        i2 = in.swiggy.android.widget_instamart_item.e.variation_tags_flow;
                                                                        SwiggyFlowView swiggyFlowView2 = (SwiggyFlowView) com.facebook.appevents.c.u(this, i2);
                                                                        if (swiggyFlowView2 != null) {
                                                                            in.swiggy.android.widget_instamart_item.databinding.i iVar2 = new in.swiggy.android.widget_instamart_item.databinding.i(this, dlsStrikethroughTextView, dlsStrikethroughTextView2, dlsTextView, addItemButtonV2, dlsTextView2, dlsTextView3, offerFlippingView, cardContainer, maxSaverPriceV2, gVarB, iMProductRating, viewU2, dlsTextView4, viewStub, switchItemAnimationOverlayView, swiggyFlowView, swiggyFlowView2);
                                                                            this.f73781a = iVar2;
                                                                            return iVar2;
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
        return null;
    }

    private final h getCustomViewPool() {
        return (h) this.customViewPool.getF87262a();
    }

    private final int getSwitchPriceTagVerticalInsetPx() {
        return ((Number) this.switchPriceTagVerticalInsetPx.getF87262a()).intValue();
    }

    private final void setAvailable(boolean inStock) {
        float f2 = inStock ? 1.0f : 0.5f;
        getBinding().f79121e.setVisibility(inStock ? 0 : 8);
        getBinding().o.setVisibility(!inStock ? 0 : 8);
        in.swiggy.android.widget_instamart_item.databinding.i binding = getBinding();
        for (View view : kotlin.collections.x.r(new View[]{(FrameLayout) binding.f79127k.b, binding.p, binding.f79128l, binding.f79129m, binding.n, binding.f79122f, binding.r, binding.q, binding.f79124h, binding.f79123g, binding.b, binding.f79119c, binding.f79126j})) {
            if (view != null) {
                view.setAlpha(f2);
            }
        }
    }

    private final void setBadge(List<in.swiggy.dls.im.componentkit.items.u> itemBadges) {
        Object next;
        if (itemBadges != null) {
            Iterator<T> it = itemBadges.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((in.swiggy.dls.im.componentkit.items.u) next).f84162d != ItemBadgeType.BADGE_TYPE_AD);
            if (((in.swiggy.dls.im.componentkit.items.u) next) != null) {
                getBinding().f79120d.setVisibility(0);
                return;
            }
        }
        getBinding().f79120d.setVisibility(8);
    }

    private final void setDescription(String description) {
        boolean z = description == null || description.length() == 0;
        getBinding().f79122f.setVisibility(z ? 8 : 0);
        if (!z) {
            getBinding().f79122f.setText(description);
        }
        AddItemButtonV2 addItemButtonV2 = getBinding().f79121e;
        Resources resources = getResources();
        int i2 = in.swiggy.android.widget_instamart_item.g.im_full_width_item_add_to_cart_a11y;
        if (description == null) {
            description = "";
        }
        addItemButtonV2.setContentDescription(resources.getString(i2, description));
    }

    private final void setMaxSaverTag(in.swiggy.dls.im.componentkit.items.a0 maxSaverPriceDataModel) {
        getBinding().f79126j.setVisibility(maxSaverPriceDataModel != null ? 0 : 8);
        if (maxSaverPriceDataModel != null) {
            b(maxSaverPriceDataModel.f83752d);
        } else {
            in.swiggy.dls.im.componentkit.items.n0 n0Var = this.b;
            setOfferHighlights(n0Var != null ? n0Var.W : null);
        }
    }

    private final void setOfferHighlights(List<in.swiggy.dls.im.componentkit.items.o> flipTextData) {
        List<in.swiggy.dls.im.componentkit.items.o> list = flipTextData;
        if (list != null && !list.isEmpty()) {
            List<in.swiggy.dls.im.componentkit.items.o> list2 = flipTextData;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (((in.swiggy.dls.im.componentkit.items.o) it.next()).f83925c == null) {
                    }
                }
            }
            getBinding().f79124h.setVisibility(0);
            if (flipTextData.size() == 1) {
                in.swiggy.dls.im.componentkit.items.o oVar = flipTextData.get(0);
                getBinding().f79124h.setData(new in.swiggy.dls.im.componentkit.items.n(oVar.f83924a, oVar.b, null, oVar.f83925c, null, null, null, null, null, 1780));
                return;
            } else {
                if (flipTextData.size() == 2) {
                    in.swiggy.dls.im.componentkit.items.o oVar2 = flipTextData.get(0);
                    in.swiggy.dls.im.componentkit.items.o oVar3 = flipTextData.get(1);
                    getBinding().f79124h.setData(new in.swiggy.dls.im.componentkit.items.n(oVar2.f83924a, oVar2.b, null, null, oVar3.f83924a, oVar3.b, oVar3.f83925c, null, null, 1612));
                    return;
                }
                return;
            }
        }
        getBinding().f79124h.setVisibility(8);
    }

    private final void setPrices(in.swiggy.dls.im.componentkit.items.n0 model) {
        boolean z = model.O;
        String str = model.f83921k;
        in.swiggy.dls.im.componentkit.items.a0 a0Var = model.N;
        boolean z2 = z && a0Var != null && a0Var.f83756h;
        String str2 = z2 ? str : model.f83922l;
        getBinding().f79123g.setVisibility((str2 == null || str2.length() == 0) ? 8 : 0);
        if (getBinding().f79123g.getVisibility() == 0) {
            getBinding().f79123g.setText(str2);
            s0.g(getBinding().f79123g, s0.l(model), model.n0, getSwitchPriceTagVerticalInsetPx());
            r(z2, TextColor.TEXT_COLOR_DISABLED);
        }
        boolean z3 = (str == null || str.length() == 0 || z2) ? false : true;
        getBinding().b.setVisibility((z3 && a0Var == null) ? 0 : 8);
        getBinding().f79119c.setVisibility((!z3 || a0Var == null) ? 8 : 0);
        if (z3) {
            in.swiggy.android.widget_instamart_item.databinding.i binding = getBinding();
            (a0Var != null ? binding.f79119c : binding.b).setText(str);
        }
    }

    private final void setProductRatingTag(in.swiggy.dls.im.componentkit.items.productRating.b model) {
        if (model == null || model.f83962a <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            getBinding().f79128l.setVisibility(8);
        } else {
            getBinding().f79128l.setVisibility(0);
            getBinding().f79128l.setDataModel(model);
        }
    }

    private final void setSlaTag(in.swiggy.dls.im.componentkit.items.y0 slaTagDataModel) {
        String strQ;
        String str;
        if (slaTagDataModel == null || (str = slaTagDataModel.f84200a) == null) {
            strQ = null;
        } else {
            Locale locale = Locale.ROOT;
            strQ = o6.q(locale, str, locale);
        }
        getBinding().n.setVisibility(strQ != null ? 0 : 8);
        if (strQ != null) {
            getBinding().n.setText(strQ);
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.b0
    public final void b(boolean z) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.b;
        if (n0Var == null || (a0Var = n0Var.N) == null) {
            return;
        }
        boolean z2 = a0Var.f83756h;
        boolean z3 = false;
        List<in.swiggy.dls.im.componentkit.items.o> list = null;
        getBinding().f79126j.setDataModel(in.swiggy.dls.im.componentkit.items.a0.a(a0Var, z, false, null, 2039));
        if (z && !z2) {
            z3 = true;
        }
        if (!z2) {
            r(z3, TextColor.TEXT_COLOR_LOW_EMPHASIS);
        }
        if (z3) {
            list = a0Var.f83758j;
        } else {
            in.swiggy.dls.im.componentkit.items.n0 n0Var2 = this.b;
            if (n0Var2 != null) {
                list = n0Var2.W;
            }
        }
        setOfferHighlights(list);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        in.swiggy.dls.im.componentkit.items.a1 a1Var;
        Integer num;
        canvas.getClass();
        super.dispatchDraw(canvas);
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.b;
        if (n0Var == null || (a1Var = n0Var.n0) == null || (num = a1Var.f83760a) == null) {
            return;
        }
        int iIntValue = num.intValue();
        in.swiggy.android.widget.instamart.item.component.shoppingList.a aVar = this.f73790k;
        if (aVar == null) {
            aVar = new in.swiggy.android.widget.instamart.item.component.shoppingList.a(getResources().getDimension(in.swiggy.android.widget_instamart_item.c.im_ck_switch_oic_border_arm_length), getResources().getDimension(in.swiggy.android.widget_instamart_item.c.im_ck_switch_oic_border_corner_radius), getResources().getDimension(in.swiggy.android.widget_instamart_item.c.im_ck_switch_oic_border_stroke_width));
            this.f73790k = aVar;
        }
        Integer num2 = this.f73791l;
        if (num2 == null || num2.intValue() != iIntValue) {
            aVar.e(iIntValue);
            this.f73791l = num;
        }
        if (this.f73792m != getWidth() || this.n != getHeight()) {
            aVar.setBounds(0, 0, getWidth(), getHeight());
            this.f73792m = getWidth();
            this.n = getHeight();
        }
        aVar.draw(canvas);
    }

    @NotNull
    public final CardContainer getEntryView() {
        return getBinding().f79125i;
    }

    public final void l() {
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.b;
        float f2 = (n0Var != null && n0Var.m0 && this.f73788i) ? 1.0f : 0.0f;
        if (this.f73787h == f2) {
            return;
        }
        ValueAnimator valueAnimator = this.f73786g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f73787h, f2);
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.setInterpolator(f2 > this.f73787h ? new PathInterpolator(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.58f, 1.0f) : new PathInterpolator(0.42f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new androidx.camera.view.l(this, 29));
        valueAnimatorOfFloat.start();
        this.f73786g = valueAnimatorOfFloat;
    }

    public final boolean m(SwiggyFlowView swiggyFlowView, in.swiggy.dls.im.componentkit.models.j jVar) {
        if (jVar == null || jVar.f84229a.isEmpty()) {
            swiggyFlowView.setVisibility(8);
            return false;
        }
        swiggyFlowView.setVisibility(0);
        swiggyFlowView.setSharedViewPool(getCustomViewPool());
        swiggyFlowView.setDataModel(jVar);
        return true;
    }

    public final void n(Object obj, in.swiggy.android.commons.utils.l lVar) {
        Function0 function0;
        boolean z;
        v0 v0Var = obj instanceof v0 ? (v0) obj : null;
        this.f73789j = v0Var != null ? new FullWidthHorizontalComponent$bindSwitchItemAnimation$1$1(0, v0Var, v0.class, "clearSwitchItemAnimationEvent", "clearSwitchItemAnimationEvent()V", 0) : null;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.b;
        if (n0Var == null || !(z = n0Var.m0)) {
            if (lVar != null) {
            }
            if (lVar == null || (function0 = this.f73789j) == null) {
                return;
            }
            ((FullWidthHorizontalComponent$bindSwitchItemAnimation$1$1) function0).invoke();
            return;
        }
        boolean z2 = z && isAttachedToWindow() && hasWindowFocus();
        if (z2 || lVar == null) {
            getBinding().p.q(obj, lVar, z2, new in.swiggy.android.widget.faq.compose.a(this, 16), new m(this, 0), new m(this, 1));
        } else {
            p();
        }
    }

    public final PlayerView o() {
        PlayerView playerView = this.f73782c;
        if (playerView != null) {
            return playerView;
        }
        PlayerView playerView2 = (PlayerView) ((FrameLayout) getBinding().f79127k.b).findViewById(in.swiggy.dls.im.componentkit.d.playerViewLayout);
        if (playerView2 == null) {
            return null;
        }
        this.f73782c = playerView2;
        return playerView2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        p();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            return;
        }
        p();
    }

    public final void p() {
        this.f73788i = false;
        ValueAnimator valueAnimator = this.f73786g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f73786g = null;
        this.f73787h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Function0 function0 = this.f73789j;
        if (function0 != null) {
            ((FullWidthHorizontalComponent$bindSwitchItemAnimation$1$1) function0).invoke();
        }
        SwitchItemAnimationOverlayView switchItemAnimationOverlayView = getBinding().p;
        switchItemAnimationOverlayView.r();
        switchItemAnimationOverlayView.s();
        u0 u0Var = switchItemAnimationOverlayView.w;
        if (u0Var != null) {
            u0Var.d();
        }
        switchItemAnimationOverlayView.w = null;
        s(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final void q(String str, Integer num, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, int i2, int i3) {
        String strB = hVar.b(i3, i2, str);
        AppCompatImageView appCompatImageView = (AppCompatImageView) getBinding().f79127k.f31142d;
        gVar.a(strB, appCompatImageView, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(17));
        appCompatImageView.setBackground(null);
        appCompatImageView.setBackgroundResource(num.intValue());
    }

    public final void r(boolean z, TextColor textColor) {
        DlsTextView dlsTextView = getBinding().f79123g;
        dlsTextView.getPaint().setStrikeThruText(z);
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.b;
        in.swiggy.dls.im.componentkit.items.a1 a1Var = null;
        if (n0Var != null) {
            if (!s0.l(n0Var)) {
                n0Var = null;
            }
            if (n0Var != null) {
                a1Var = n0Var.n0;
            }
        }
        if (!z) {
            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        }
        s0.h(dlsTextView, a1Var, textColor);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    public final void s(float f2) {
        boolean z;
        List list;
        this.f73787h = f2;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.b;
        if (n0Var != null && getBinding().r.getVisibility() == 0) {
            SwiggyFlowView swiggyFlowView = getBinding().r;
            boolean z2 = n0Var.m0;
            in.swiggy.dls.im.componentkit.models.j jVar = n0Var.f0;
            if (!z2 || jVar == null || (list = jVar.f84229a) == null) {
                z = false;
            } else {
                List<in.swiggy.dls.im.componentkit.models.i> list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    z = false;
                } else {
                    for (in.swiggy.dls.im.componentkit.models.i iVar : list2) {
                        if ((iVar instanceof in.swiggy.dls.im.componentkit.models.h) || (iVar instanceof in.swiggy.dls.im.componentkit.models.f)) {
                            z = true;
                        }
                    }
                    z = false;
                }
            }
            s0.c(swiggyFlowView, z, f2);
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.n0 model) {
        model.getClass();
        t(model, false);
    }

    public final void setQuantity(int quantity) {
        getBinding().f79121e.B(quantity);
    }

    public final void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.n0 model) {
        if (model != null) {
            t(model, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x022c A[EDGE_INSN: B:104:0x022c->B:105:0x022d BREAK  A[LOOP:0: B:97:0x0217->B:124:?]] */
    public final void t(in.swiggy.dls.im.componentkit.items.n0 n0Var, boolean z) {
        List list;
        in.swiggy.dls.im.componentkit.models.i iVar;
        PlayerView playerView;
        Function1 function1;
        FullWidthHorizontalComponent fullWidthHorizontalComponent = this;
        in.swiggy.dls.im.componentkit.items.n0 n0Var2 = fullWidthHorizontalComponent.b;
        boolean z2 = true;
        if (n0Var2 != null && n0Var2.m0 && (!n0Var.m0 || !in.swiggy.android.widget.list.expandable.cta.di.a.G(n0Var2, n0Var))) {
            fullWidthHorizontalComponent.p();
        } else if (!n0Var.m0) {
            fullWidthHorizontalComponent.f73788i = false;
            fullWidthHorizontalComponent.f73787h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        boolean z3 = n0Var.f83923m;
        int i2 = n0Var.o;
        fullWidthHorizontalComponent.b = n0Var;
        if (i2 > 0) {
            ViewGroup.LayoutParams layoutParams = fullWidthHorizontalComponent.getBinding().f79125i.getLayoutParams();
            if (layoutParams.width != i2 || layoutParams.height != i2) {
                layoutParams.width = i2;
                layoutParams.height = i2;
                fullWidthHorizontalComponent.getBinding().f79125i.setLayoutParams(layoutParams);
            }
        }
        if (!fullWidthHorizontalComponent.f73784e) {
            fullWidthHorizontalComponent.f73784e = true;
            fullWidthHorizontalComponent.getBinding().f79125i.setDataModel(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.o.b, in.swiggy.android.dls.cardcontainer.f.p, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        }
        List list2 = n0Var.f83915e;
        in.swiggy.android.dls.imageloading.e eVar = n0Var.f83912a;
        Triple triple = new Triple(list2, Integer.valueOf(i2), Float.valueOf(n0Var.q));
        if (!Intrinsics.e(fullWidthHorizontalComponent.f73785f, triple)) {
            fullWidthHorizontalComponent.f73785f = triple;
            in.swiggy.android.dls.imageloading.h hVar = eVar.b;
            in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
            j1 j1Var = fullWidthHorizontalComponent.f73783d;
            if (j1Var != null) {
                j1Var.f();
            }
            fullWidthHorizontalComponent.f73783d = null;
            PlayerView playerView2 = fullWidthHorizontalComponent.f73782c;
            if (playerView2 != null) {
                playerView2.setPlayer(null);
            }
            if (list2.isEmpty()) {
                ((FrameLayout) fullWidthHorizontalComponent.getBinding().f79127k.b).setVisibility(8);
            } else {
                ((FrameLayout) fullWidthHorizontalComponent.getBinding().f79127k.b).setVisibility(0);
                int dimensionPixelSize = fullWidthHorizontalComponent.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
                in.swiggy.dls.im.componentkit.items.n0 n0Var3 = fullWidthHorizontalComponent.b;
                int i3 = (int) ((i2 - (dimensionPixelSize * 2)) * (n0Var3 != null ? n0Var3.q : 1.0f));
                int i4 = (int) (((double) i3) * 1.1d);
                in.swiggy.dls.im.componentkit.items.f0 f0Var = (in.swiggy.dls.im.componentkit.items.f0) CollectionsKt.firstOrNull(list2);
                if (f0Var != null) {
                    if (f0Var instanceof in.swiggy.dls.im.componentkit.items.d0) {
                        in.swiggy.dls.im.componentkit.items.d0 d0Var = (in.swiggy.dls.im.componentkit.items.d0) f0Var;
                        PlayerView playerViewO = fullWidthHorizontalComponent.o();
                        if (playerViewO != null) {
                            playerViewO.setVisibility(8);
                        }
                        ((AppCompatImageView) fullWidthHorizontalComponent.getBinding().f79127k.f31142d).setVisibility(0);
                        String str = d0Var.f83802a;
                        Integer num = d0Var.b;
                        fullWidthHorizontalComponent.q(str, Integer.valueOf(num != null ? num.intValue() : in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), hVar, gVar, i3, i4);
                        fullWidthHorizontalComponent = this;
                    } else {
                        if (!(f0Var instanceof in.swiggy.dls.im.componentkit.items.e0)) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        in.swiggy.dls.im.componentkit.items.e0 e0Var = (in.swiggy.dls.im.componentkit.items.e0) f0Var;
                        if (StringsKt.T(e0Var.f83816a)) {
                            String str2 = e0Var.f83818d;
                            str2.getClass();
                            PlayerView playerViewO2 = o();
                            if (playerViewO2 != null) {
                                playerViewO2.setVisibility(8);
                            }
                            ((AppCompatImageView) getBinding().f79127k.f31142d).setVisibility(0);
                            fullWidthHorizontalComponent = this;
                            fullWidthHorizontalComponent.q(str2, Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), hVar, gVar, i3, i4);
                        } else {
                            PlayerView playerViewO3 = o();
                            if (playerViewO3 == null) {
                                View viewInflate = ((ViewStub) getBinding().f79127k.f31141c).inflate();
                                playerViewO3 = viewInflate instanceof PlayerView ? (PlayerView) viewInflate : null;
                                if (playerViewO3 != null) {
                                    this.f73782c = playerViewO3;
                                    playerView = playerViewO3;
                                } else {
                                    playerView = null;
                                }
                            } else {
                                playerView = playerViewO3;
                            }
                            if (playerView != null) {
                                playerView.setVisibility(0);
                            }
                            ((AppCompatImageView) getBinding().f79127k.f31142d).setVisibility(0);
                            fullWidthHorizontalComponent = this;
                            fullWidthHorizontalComponent.q(e0Var.f83818d, Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), hVar, gVar, i3, i4);
                            if (playerView != null) {
                                j1 j1Var2 = new j1(playerView, (AppCompatImageView) fullWidthHorizontalComponent.getBinding().f79127k.f31142d, e0Var);
                                fullWidthHorizontalComponent.f73783d = j1Var2;
                                in.swiggy.dls.im.componentkit.items.n0 n0Var4 = fullWidthHorizontalComponent.b;
                                if (n0Var4 != null && (function1 = n0Var4.v) != null) {
                                    function1.invoke(j1Var2);
                                }
                            }
                        }
                    }
                    ((FrameLayout) fullWidthHorizontalComponent.getBinding().f79127k.b).setOnClickListener(new in.swiggy.android.track.v4.fragment.a(fullWidthHorizontalComponent, 3));
                }
            }
        }
        fullWidthHorizontalComponent.setDescription(n0Var.f83918h);
        setPrices(n0Var);
        in.swiggy.dls.im.componentkit.models.j jVar = n0Var.f0;
        boolean z4 = n0Var.m0;
        if (fullWidthHorizontalComponent.m(fullWidthHorizontalComponent.getBinding().r, jVar)) {
            SwiggyFlowView swiggyFlowView = fullWidthHorizontalComponent.getBinding().r;
            if (z4 && jVar != null && (list = jVar.f84229a) != null) {
                List list3 = list;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator it = list3.iterator();
                    do {
                        if (!it.hasNext()) {
                            z2 = false;
                            break;
                        } else {
                            iVar = (in.swiggy.dls.im.componentkit.models.i) it.next();
                            if (iVar instanceof in.swiggy.dls.im.componentkit.models.h) {
                                break;
                            }
                        }
                    } while (!(iVar instanceof in.swiggy.dls.im.componentkit.models.f));
                } else {
                    z2 = false;
                    break;
                }
            } else {
                z2 = false;
                break;
            }
            s0.d(swiggyFlowView, z2, fullWidthHorizontalComponent.f73787h);
        }
        fullWidthHorizontalComponent.m(fullWidthHorizontalComponent.getBinding().q, n0Var.e0);
        fullWidthHorizontalComponent.setMaxSaverTag(n0Var.N);
        in.swiggy.dls.im.componentkit.items.y0 y0Var = n0Var.w;
        in.swiggy.dls.im.componentkit.items.productRating.b bVar = n0Var.S;
        fullWidthHorizontalComponent.setSlaTag(y0Var);
        fullWidthHorizontalComponent.setProductRatingTag(bVar);
        fullWidthHorizontalComponent.getBinding().f79129m.setVisibility((fullWidthHorizontalComponent.getBinding().n.getVisibility() == 0 && fullWidthHorizontalComponent.getBinding().f79128l.getVisibility() == 0) ? 0 : 8);
        fullWidthHorizontalComponent.setAvailable(z3);
        fullWidthHorizontalComponent.setBadge(n0Var.n);
        if (z) {
            return;
        }
        in.swiggy.android.dls.addbutton.g gVar2 = n0Var.r;
        if (z3) {
            fullWidthHorizontalComponent.getBinding().f79121e.setDataModel(gVar2);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.n0 m321getDataModel() {
        return this.b;
    }
}
