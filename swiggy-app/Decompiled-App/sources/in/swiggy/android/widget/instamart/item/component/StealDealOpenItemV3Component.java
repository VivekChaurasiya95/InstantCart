package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.material.card.MaterialCardView;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.items.j1;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButton;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001f\u0010\u000fJ\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b(\u0010'J\u0019\u0010*\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b*\u0010'J\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u0010H\u0002¢\u0006\u0004\b0\u0010\u0013J\u0017\u00102\u001a\u00020\r2\u0006\u00101\u001a\u00020 H\u0002¢\u0006\u0004\b2\u0010#R\u0014\u00106\u001a\u0002038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/StealDealOpenItemV3Component;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/n0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/n0;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "", "quantity", "setQuantity", "(I)V", "Lin/swiggy/dls/im/componentkit/items/z0;", "claimable", "setClaimable", "(Lin/swiggy/dls/im/componentkit/items/z0;)V", "Landroid/view/View;", "getEntryView", "()Landroid/view/View;", "Lin/swiggy/dls/im/componentkit/items/s0;", "qaTagDataModel", "setQATagModels", "(Lin/swiggy/dls/im/componentkit/items/s0;)V", "setTopBadges", "", "inStock", "setAvailable", "(Z)V", "", "price", "setActualPrice", "(Ljava/lang/String;)V", "setFinalPrice", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "setDescription", "Lin/swiggy/android/dls/addbutton/g;", "addButtonDataModel", "setDataModels", "(Lin/swiggy/android/dls/addbutton/g;)V", "dimensionWidth", "setImageDimension", "accessibilityEnabled", "setAccessibilityGoToCartView", "Lin/swiggy/android/widget_instamart_item/databinding/y;", "getBinding", "()Lin/swiggy/android/widget_instamart_item/databinding/y;", CLConstants.CRED_TYPE_BINDING, "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StealDealOpenItemV3Component extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget_instamart_item.databinding.y f73856a;
    public in.swiggy.dls.im.componentkit.items.n0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f73857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f73858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PlayerView f73859e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StealDealOpenItemV3Component(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f73858d = new ArrayList();
        View.inflate(context, in.swiggy.android.widget_instamart_item.f.im_ck_steal_deal_open_item_v3, this);
    }

    private final in.swiggy.android.widget_instamart_item.databinding.y getBinding() {
        View viewU;
        View viewU2;
        if (this.f73856a == null) {
            int i2 = in.swiggy.android.widget_instamart_item.e.accessibility_go_to_cart_view;
            View viewU3 = com.facebook.appevents.c.u(this, i2);
            if (viewU3 != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.actual_price;
                DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
                if (dlsStrikethroughTextView != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.add_to_cart;
                    AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(this, i2);
                    if (addItemButtonV2 != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.badge_icon;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                        if (appCompatImageView != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.bar_layout;
                            MaterialCardView materialCardView = (MaterialCardView) com.facebook.appevents.c.u(this, i2);
                            if (materialCardView != null && (viewU = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.barView))) != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.description;
                                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                if (dlsTextView != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.final_price;
                                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                    if (dlsTextView2 != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.image_container;
                                        CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(this, i2);
                                        if (cardContainer != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.item_details_container;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                            if (constraintLayout != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.lock_button_container;
                                                FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(this, i2);
                                                if (frameLayout != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.lock_icon;
                                                    if (((DlsIcon) com.facebook.appevents.c.u(this, i2)) != null && (viewU2 = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.media_container))) != null) {
                                                        in.swiggy.android.clusterwidget.databinding.g gVarB = in.swiggy.android.clusterwidget.databinding.g.b(viewU2);
                                                        i2 = in.swiggy.android.widget_instamart_item.e.price_row;
                                                        if (((LinearLayout) com.facebook.appevents.c.u(this, i2)) != null) {
                                                            i2 = in.swiggy.android.widget_instamart_item.e.qa_tag;
                                                            QuantityAttributeComponent quantityAttributeComponent = (QuantityAttributeComponent) com.facebook.appevents.c.u(this, i2);
                                                            if (quantityAttributeComponent != null) {
                                                                i2 = in.swiggy.android.widget_instamart_item.e.sd_offer_description;
                                                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                if (dlsTextView3 != null) {
                                                                    i2 = in.swiggy.android.widget_instamart_item.e.sd_offer_icon;
                                                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                                                                    if (appCompatImageView2 != null) {
                                                                        i2 = in.swiggy.android.widget_instamart_item.e.select_item;
                                                                        SelectableButton selectableButton = (SelectableButton) com.facebook.appevents.c.u(this, i2);
                                                                        if (selectableButton != null) {
                                                                            this.f73856a = new in.swiggy.android.widget_instamart_item.databinding.y(this, viewU3, dlsStrikethroughTextView, addItemButtonV2, appCompatImageView, materialCardView, viewU, dlsTextView, dlsTextView2, cardContainer, constraintLayout, frameLayout, gVarB, quantityAttributeComponent, dlsTextView3, appCompatImageView2, selectableButton);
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
            com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
            return null;
        }
        in.swiggy.android.widget_instamart_item.databinding.y yVar = this.f73856a;
        yVar.getClass();
        return yVar;
    }

    public static View l(StealDealOpenItemV3Component stealDealOpenItemV3Component) {
        return stealDealOpenItemV3Component.getBinding().q.getSpotlightAnchorView();
    }

    public static View m(StealDealOpenItemV3Component stealDealOpenItemV3Component) {
        return stealDealOpenItemV3Component.getBinding().q.getSpotlightAnchorView();
    }

    private final void setAccessibilityGoToCartView(boolean accessibilityEnabled) {
        if (accessibilityEnabled) {
            View view = getBinding().b;
            view.setVisibility(0);
            in.swiggy.android.widget.instamart.item.kit.marker.c.B(view, view.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_goto_cart_cta_text), view.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_button), view.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_cart), 92);
            view.setOnClickListener(new p0(this, 0));
        }
    }

    private final void setActualPrice(String price) {
        DlsStrikethroughTextView dlsStrikethroughTextView = getBinding().f79251c;
        if (price == null) {
            price = "";
        }
        dlsStrikethroughTextView.setText(price);
    }

    private final void setAvailable(boolean inStock) {
        if (inStock) {
            in.swiggy.android.widget_instamart_item.databinding.y binding = getBinding();
            binding.f79252d.setVisibility(0);
            binding.f79259k.setAlpha(1.0f);
        } else {
            in.swiggy.android.widget_instamart_item.databinding.y binding2 = getBinding();
            binding2.f79252d.setVisibility(8);
            binding2.f79259k.setAlpha(0.5f);
        }
    }

    private final void setDataModels(in.swiggy.android.dls.addbutton.g addButtonDataModel) {
        getBinding().f79258j.setDataModel(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.l.b, in.swiggy.android.dls.cardcontainer.f.n, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 40));
        ((FrameLayout) getBinding().f79261m.b).setBackgroundResource(in.swiggy.android.widget_instamart_item.d.im_ck_image_white_bg);
        getBinding().f79252d.setDataModel(addButtonDataModel);
    }

    private final void setDescription(String description) {
        DlsTextView dlsTextView = getBinding().f79256h;
        if (description == null) {
            description = "";
        }
        dlsTextView.setText(description);
    }

    private final void setFinalPrice(String price) {
        DlsTextView dlsTextView = getBinding().f79257i;
        if (price == null) {
            price = "";
        }
        dlsTextView.setText(price);
    }

    private final void setImageDimension(int dimensionWidth) {
        int dimensionPixelSize = dimensionWidth - getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
        FrameLayout frameLayout = (FrameLayout) getBinding().f79261m.b;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = (int) (((double) dimensionPixelSize) * 1.12d);
        layoutParams.width = dimensionPixelSize;
        frameLayout.setLayoutParams(layoutParams);
    }

    private final void setQATagModels(in.swiggy.dls.im.componentkit.items.s0 qaTagDataModel) {
        if (qaTagDataModel == null) {
            getBinding().n.setVisibility(8);
            return;
        }
        boolean z = false;
        getBinding().n.setVisibility(0);
        getBinding().n.setDataModel(qaTagDataModel);
        if (!this.f73857c) {
            Context context = getContext();
            context.getClass();
            z = !(in.swiggy.android.widget.list.label.di.a.t(context) instanceof in.swiggy.dls.im.componentkit.items.t);
        }
        if (z) {
            getBinding().n.f73854a.b.setBackgroundResource(in.swiggy.dls.im.componentkit.c.im_ck_placeholder_white);
        }
    }

    private final void setTopBadges(in.swiggy.dls.im.componentkit.items.n0 model) {
        in.swiggy.dls.im.componentkit.items.v0 v0Var;
        if (!model.E || (v0Var = model.G) == null) {
            getBinding().f79253e.setVisibility(4);
        } else {
            v0Var.f84179d.a(v0Var.f84178c.b(getBinding().f79253e.getLayoutParams().height, getBinding().f79253e.getLayoutParams().width, v0Var.b), getBinding().f79253e, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(22));
            getBinding().f79253e.setVisibility(0);
        }
    }

    @NotNull
    public final View getEntryView() {
        return getBinding().f79250a;
    }

    public final void n(String str, Integer num, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, int i2, int i3) {
        String strB = hVar.b(i3, i2, str);
        AppCompatImageView appCompatImageView = (AppCompatImageView) getBinding().f79261m.f31142d;
        gVar.a(strB, appCompatImageView, new in.swiggy.android.mxn_common.helpers.b(21));
        if (num != null) {
            appCompatImageView.setBackgroundResource(num.intValue());
        }
    }

    public final void o(in.swiggy.dls.im.componentkit.items.z0 z0Var) {
        in.swiggy.dls.im.componentkit.items.u0 u0Var;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.b;
        boolean z = (n0Var == null || n0Var.f83923m) ? false : true;
        if (z0Var == null || (u0Var = z0Var.f84210h) == null) {
            getBinding().q.setVisibility(8);
            getBinding().f79252d.setVisibility(z ? 8 : 0);
            return;
        }
        boolean z2 = u0Var.f84166a;
        getBinding().q.setVisibility((!z2 || z) ? 8 : 0);
        getBinding().f79252d.setVisibility((z2 || z) ? 8 : 0);
        if (z2) {
            getBinding().q.setDataModel(u0Var.b);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f73859e = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0009  */
    public final void p(in.swiggy.dls.im.componentkit.items.z0 z0Var) {
        boolean z;
        if (z0Var != null) {
            z = z0Var.f84211i;
        }
        getBinding().f79260l.setVisibility(z ? 0 : 8);
        if (z) {
            getBinding().q.setVisibility(8);
            getBinding().f79252d.setVisibility(8);
            getBinding().o.setVisibility(8);
            getBinding().p.setVisibility(8);
            getBinding().f79254f.setVisibility(8);
        }
    }

    public final void q(in.swiggy.dls.im.componentkit.items.z0 z0Var, int i2, in.swiggy.android.dls.imageloading.e eVar) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
        int i3 = i2 - dimensionPixelSize;
        getBinding().f79254f.setVisibility((z0Var != null ? z0Var.f84205c : null) != null ? 0 : 8);
        getBinding().p.setVisibility(z0Var != null ? 0 : 8);
        getBinding().o.setVisibility(z0Var != null ? 0 : 8);
        if (z0Var != null) {
            int i4 = z0Var.f84209g;
            String str = z0Var.b;
            String str2 = z0Var.f84204a;
            Integer num = z0Var.f84205c;
            if (num != null) {
                int iIntValue = num.intValue();
                View view = getBinding().f79255g;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                } else {
                    layoutParams.width = (int) ((iIntValue / 100.0f) * i3);
                    view.setLayoutParams(layoutParams);
                }
            }
            float f2 = num == null ? 0.6f : 1.0f;
            getBinding().o.setAlpha(f2);
            getBinding().p.setAlpha(f2);
            if (str2.length() > 0) {
                getBinding().o.setText("      " + str);
                int i5 = (dimensionPixelSize / 2) + dimensionPixelSize;
                eVar.f45174c.a(eVar.b.b(i5, i5, str2), getBinding().p, new in.swiggy.android.mxn.feature.floatingwidget.view.a(22));
            } else {
                getBinding().o.setText(String.valueOf(str));
            }
            getBinding().o.setTextColor(z0Var.f84207e);
            Context context = getContext();
            context.getClass();
            int iG0 = in.swiggy.android.feature.logout.a.g0(context, z0Var.f84208f);
            if (iG0 != 0) {
                getBinding().f79255g.setBackgroundColor(iG0);
            }
            Context context2 = getContext();
            context2.getClass();
            if (in.swiggy.android.feature.logout.a.g0(context2, i4) != 0) {
                MaterialCardView materialCardView = getBinding().f79254f;
                Context context3 = getContext();
                context3.getClass();
                materialCardView.setCardBackgroundColor(in.swiggy.android.feature.logout.a.g0(context3, i4));
            }
        }
    }

    public final void setClaimable(in.swiggy.dls.im.componentkit.items.z0 claimable) {
        if (claimable != null) {
            getBinding().f79252d.z(claimable.f84206d);
            in.swiggy.dls.im.componentkit.items.n0 n0Var = this.b;
            if (n0Var != null) {
                q(claimable, n0Var.o, n0Var.f83912a);
                o(claimable);
                p(claimable);
                n0Var.T = claimable;
            }
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.n0 model) {
        in.swiggy.dls.im.componentkit.items.n0 n0Var;
        Function1 function1;
        model.getClass();
        this.b = model;
        this.f73857c = model.d0;
        ArrayList arrayList = this.f73858d;
        arrayList.clear();
        List list = model.f83915e;
        in.swiggy.android.dls.imageloading.e eVar = model.f83912a;
        int i2 = model.o;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add((in.swiggy.dls.im.componentkit.items.f0) it.next());
        }
        in.swiggy.android.dls.imageloading.h hVar = eVar.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        final int i3 = 1;
        final int i4 = 0;
        if (arrayList2.isEmpty()) {
            ((FrameLayout) getBinding().f79261m.b).setVisibility(8);
        } else {
            ((FrameLayout) getBinding().f79261m.b).setVisibility(0);
            int dimensionPixelSize = i2 - (getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp) * 2);
            int i5 = (int) (((double) dimensionPixelSize) * 1.12d);
            in.swiggy.dls.im.componentkit.items.f0 f0Var = (in.swiggy.dls.im.componentkit.items.f0) CollectionsKt.firstOrNull(arrayList2);
            if (f0Var != null) {
                if (f0Var instanceof in.swiggy.dls.im.componentkit.items.d0) {
                    in.swiggy.dls.im.componentkit.items.d0 d0Var = (in.swiggy.dls.im.componentkit.items.d0) f0Var;
                    PlayerView playerView = this.f73859e;
                    if (playerView != null) {
                        playerView.setVisibility(8);
                    }
                    ((AppCompatImageView) getBinding().f79261m.f31142d).setVisibility(0);
                    n(d0Var.f83802a, d0Var.b, hVar, gVar, dimensionPixelSize, i5);
                } else {
                    if (!(f0Var instanceof in.swiggy.dls.im.componentkit.items.e0)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    in.swiggy.dls.im.componentkit.items.e0 e0Var = (in.swiggy.dls.im.componentkit.items.e0) f0Var;
                    if (this.f73859e == null) {
                        View viewInflate = ((ViewStub) getBinding().f79261m.f31141c).inflate();
                        this.f73859e = viewInflate instanceof PlayerView ? (PlayerView) viewInflate : null;
                    }
                    PlayerView playerView2 = this.f73859e;
                    if (playerView2 != null) {
                        playerView2.setVisibility(0);
                    }
                    ((AppCompatImageView) getBinding().f79261m.f31142d).setVisibility(0);
                    n(e0Var.f83818d, Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), hVar, gVar, dimensionPixelSize, i5);
                    PlayerView playerView3 = this.f73859e;
                    if (playerView3 != null && (n0Var = this.b) != null && (function1 = n0Var.v) != null) {
                        function1.invoke(new j1(playerView3, (AppCompatImageView) getBinding().f79261m.f31142d, e0Var));
                    }
                }
                ((FrameLayout) getBinding().f79261m.b).setOnClickListener(new p0(this, 1));
            }
        }
        setDescription(model.f83918h);
        setImageDimension(i2);
        setActualPrice(model.f83921k);
        setFinalPrice(model.f83922l);
        setDataModels(model.r);
        setAvailable(model.f83923m);
        setTopBadges(model);
        setQATagModels(model.M);
        setAccessibilityGoToCartView(model.R);
        q(model.T, i2, eVar);
        o(model.T);
        p(model.T);
        arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.RE_X_PRESELECT_AWARENESS, new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.component.q0
            public final /* synthetic */ StealDealOpenItemV3Component b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i4;
                StealDealOpenItemV3Component stealDealOpenItemV3Component = this.b;
                switch (i6) {
                    case 0:
                        return StealDealOpenItemV3Component.l(stealDealOpenItemV3Component);
                    default:
                        return StealDealOpenItemV3Component.m(stealDealOpenItemV3Component);
                }
            }
        }));
        arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.RE_X_PRESELECT_INTERACTION, new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.component.q0
            public final /* synthetic */ StealDealOpenItemV3Component b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i3;
                StealDealOpenItemV3Component stealDealOpenItemV3Component = this.b;
                switch (i6) {
                    case 0:
                        return StealDealOpenItemV3Component.l(stealDealOpenItemV3Component);
                    default:
                        return StealDealOpenItemV3Component.m(stealDealOpenItemV3Component);
                }
            }
        }));
        Function1 function2 = model.u;
        if (function2 != null) {
            function2.invoke(arrayList);
        }
    }

    public final void setQuantity(int quantity) {
        getBinding().f79252d.B(quantity);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.n0 m335getDataModel() {
        return this.b;
    }
}
