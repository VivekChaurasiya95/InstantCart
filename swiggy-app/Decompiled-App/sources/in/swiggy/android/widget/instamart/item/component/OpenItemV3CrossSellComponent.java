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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.exoplayer2.ui.PlayerView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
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
import in.swiggy.dls.im.componentkit.items.MaxSaverPrice;
import in.swiggy.dls.im.componentkit.items.j1;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\u00020\u00022\u00020\u0002B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u0010J\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b#\u0010\"J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\u000e2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020)H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u0012H\u0002¢\u0006\u0004\b1\u0010\u0015R\u0014\u00105\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/OpenItemV3CrossSellComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/n0;", "Lin/swiggy/dls/im/componentkit/items/b0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/n0;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "setUpdatedDataModel", "", "quantity", "setQuantity", "(I)V", "Lin/swiggy/dls/im/componentkit/items/s0;", "qaTagDataModel", "setQATagModels", "(Lin/swiggy/dls/im/componentkit/items/s0;)V", "setTopBadges", "", "inStock", "setAvailable", "(Z)V", "", "price", "setActualPrice", "(Ljava/lang/String;)V", "setFinalPrice", "Lin/swiggy/android/dls/addbutton/g;", "addButtonDataModel", "setDataModels", "(Lin/swiggy/android/dls/addbutton/g;)V", "", "Lin/swiggy/dls/im/componentkit/items/u;", "badges", "setBadge", "(Ljava/util/List;)V", "toolTipBadge", "setTooltipBadge", "(Lin/swiggy/dls/im/componentkit/items/u;)V", "dimensionWidth", "setImageDimension", "Lin/swiggy/android/widget_instamart_item/databinding/p;", "getBinding", "()Lin/swiggy/android/widget_instamart_item/databinding/p;", CLConstants.CRED_TYPE_BINDING, "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OpenItemV3CrossSellComponent extends ConstraintLayout implements in.swiggy.dls.im.componentkit.items.b0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f73846h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.restaurantlist.usecase.a f73847a;
    public final /* synthetic */ in.swiggy.android.mxn_common.helpers.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.widget_instamart_item.databinding.p f73848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.items.n0 f73849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.widget_instamart_item.databinding.j f73850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f73851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PlayerView f73852g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemV3CrossSellComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f73847a = new in.swiggy.dls.componentkit.restaurantlist.usecase.a(7);
        this.b = new in.swiggy.android.mxn_common.helpers.b(14);
        this.f73851f = new ArrayList();
        View.inflate(context, in.swiggy.android.widget_instamart_item.f.im_ck_open_item_v3_cross_sell, this);
    }

    private final in.swiggy.android.widget_instamart_item.databinding.p getBinding() {
        View viewU;
        View viewU2;
        View viewU3;
        if (this.f73848c == null) {
            int i2 = in.swiggy.android.widget_instamart_item.e.actual_price;
            DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
            if (dlsStrikethroughTextView != null) {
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
                                if (dlsTextView3 != null && (viewU = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.dotted_line))) != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.emi_info;
                                    OpenItemEmiInfo openItemEmiInfo = (OpenItemEmiInfo) com.facebook.appevents.c.u(this, i2);
                                    if (openItemEmiInfo != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.faster_icon;
                                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                                        if (appCompatImageView2 != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.final_price;
                                            DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                            if (dlsTextView4 != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.guide;
                                                if (((Guideline) com.facebook.appevents.c.u(this, i2)) != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.handpicked_badge_view_stub;
                                                    ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(this, i2);
                                                    if (viewStub != null) {
                                                        i2 = in.swiggy.android.widget_instamart_item.e.image_container;
                                                        CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(this, i2);
                                                        if (cardContainer != null) {
                                                            i2 = in.swiggy.android.widget_instamart_item.e.item_details_container;
                                                            ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                                            if (constraintLayout != null) {
                                                                i2 = in.swiggy.android.widget_instamart_item.e.max_saver_tag;
                                                                MaxSaverPrice maxSaverPrice = (MaxSaverPrice) com.facebook.appevents.c.u(this, i2);
                                                                if (maxSaverPrice != null && (viewU2 = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.media_container))) != null) {
                                                                    in.swiggy.android.clusterwidget.databinding.g gVarB = in.swiggy.android.clusterwidget.databinding.g.b(viewU2);
                                                                    i2 = in.swiggy.android.widget_instamart_item.e.offer;
                                                                    DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                    if (dlsTextView5 != null) {
                                                                        i2 = in.swiggy.android.widget_instamart_item.e.offer_tag;
                                                                        DiscountRibbon discountRibbon = (DiscountRibbon) com.facebook.appevents.c.u(this, i2);
                                                                        if (discountRibbon != null) {
                                                                            i2 = in.swiggy.android.widget_instamart_item.e.old_offer;
                                                                            DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                            if (dlsTextView6 != null && (viewU3 = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.overlay))) != null) {
                                                                                i2 = in.swiggy.android.widget_instamart_item.e.ppu;
                                                                                DlsTextView dlsTextView7 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                if (dlsTextView7 != null) {
                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.price_row;
                                                                                    if (((LinearLayout) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.qa_tag;
                                                                                        QuantityAttributeComponent quantityAttributeComponent = (QuantityAttributeComponent) com.facebook.appevents.c.u(this, i2);
                                                                                        if (quantityAttributeComponent != null) {
                                                                                            i2 = in.swiggy.android.widget_instamart_item.e.short_description;
                                                                                            DlsTextView dlsTextView8 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                            if (dlsTextView8 != null) {
                                                                                                i2 = in.swiggy.android.widget_instamart_item.e.sla_tag;
                                                                                                LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(this, i2);
                                                                                                if (linearLayout != null) {
                                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.sla_text;
                                                                                                    DlsTextView dlsTextView9 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                                    if (dlsTextView9 != null) {
                                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.sold_out_stamp_stub;
                                                                                                        ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(this, i2);
                                                                                                        if (viewStub2 != null) {
                                                                                                            i2 = in.swiggy.android.widget_instamart_item.e.top_container;
                                                                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                                                                                            if (constraintLayout2 != null) {
                                                                                                                this.f73848c = new in.swiggy.android.widget_instamart_item.databinding.p(this, dlsStrikethroughTextView, dlsTextView, addItemButtonV2, appCompatImageView, dlsTextView2, dlsTextView3, viewU, openItemEmiInfo, appCompatImageView2, dlsTextView4, viewStub, cardContainer, constraintLayout, maxSaverPrice, gVarB, dlsTextView5, discountRibbon, dlsTextView6, viewU3, dlsTextView7, quantityAttributeComponent, dlsTextView8, linearLayout, dlsTextView9, viewStub2, constraintLayout2);
                                                                                                                viewStub.setOnInflateListener(new in.swiggy.android.discovery.fragmentcallback.a(this, 8));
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
        in.swiggy.android.widget_instamart_item.databinding.p pVar = this.f73848c;
        pVar.getClass();
        return pVar;
    }

    public static MaxSaverPrice l(OpenItemV3CrossSellComponent openItemV3CrossSellComponent) {
        return openItemV3CrossSellComponent.getBinding().o;
    }

    public static final void m(OpenItemV3CrossSellComponent openItemV3CrossSellComponent) {
        DlsTextView dlsTextView = openItemV3CrossSellComponent.getBinding().f79183k;
        dlsTextView.getPaint().setStrikeThruText(true);
        dlsTextView.setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
    }

    public static final void n(OpenItemV3CrossSellComponent openItemV3CrossSellComponent) {
        DlsTextView dlsTextView = openItemV3CrossSellComponent.getBinding().f79183k;
        dlsTextView.getPaint().setStrikeThruText(false);
        dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
    }

    private final void setActualPrice(String price) {
        DlsStrikethroughTextView dlsStrikethroughTextView = getBinding().b;
        if (price == null) {
            price = "";
        }
        dlsStrikethroughTextView.setText(price);
    }

    private final void setAvailable(boolean inStock) {
        if (inStock) {
            in.swiggy.android.widget_instamart_item.databinding.p binding = getBinding();
            binding.f79176d.setVisibility(0);
            binding.n.setAlpha(1.0f);
            binding.z.setVisibility(8);
            return;
        }
        in.swiggy.android.widget_instamart_item.databinding.p binding2 = getBinding();
        binding2.f79176d.setVisibility(8);
        binding2.n.setAlpha(0.5f);
        binding2.z.setVisibility(0);
    }

    private final void setBadge(List<in.swiggy.dls.im.componentkit.items.u> badges) {
        in.swiggy.dls.im.componentkit.items.u uVar;
        String str;
        String str2;
        Object next;
        ItemBadgeType itemBadgeType;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73849d;
        if (n0Var == null || !n0Var.E) {
            getBinding().f79178f.setVisibility(8);
            getBinding().t.setVisibility(8);
            getBinding().f79175c.setVisibility(8);
            getBinding().f79184l.setVisibility(8);
            Object obj = null;
            if (badges != null) {
                Iterator<T> it = badges.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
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
                List<in.swiggy.dls.im.componentkit.items.u> list = badges;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((in.swiggy.dls.im.componentkit.items.u) it2.next()).f84162d == ItemBadgeType.BADGE_TYPE_AD) {
                            getBinding().f79175c.setVisibility(0);
                            return;
                        }
                    }
                }
            }
            String str3 = "";
            if (badges != null) {
                List<in.swiggy.dls.im.componentkit.items.u> list2 = badges;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (((in.swiggy.dls.im.componentkit.items.u) it3.next()).f84162d == ItemBadgeType.BADGE_TYPE_PREVIOUSLY_BOUGHT) {
                            for (Object obj2 : list2) {
                                if (((in.swiggy.dls.im.componentkit.items.u) obj2).f84162d == ItemBadgeType.BADGE_TYPE_PREVIOUSLY_BOUGHT) {
                                    obj = obj2;
                                    break;
                                }
                            }
                            in.swiggy.dls.im.componentkit.items.u uVar2 = (in.swiggy.dls.im.componentkit.items.u) obj;
                            DlsTextView dlsTextView = getBinding().f79178f;
                            if (uVar2 != null && (str2 = uVar2.f84160a) != null) {
                                str3 = str2;
                            }
                            dlsTextView.setText(str3);
                            getBinding().f79178f.setVisibility(0);
                            getBinding().t.setVisibility(0);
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
                List<in.swiggy.dls.im.componentkit.items.u> list3 = badges;
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    return;
                }
                Iterator<T> it4 = list3.iterator();
                while (it4.hasNext()) {
                    if (((in.swiggy.dls.im.componentkit.items.u) it4.next()).f84162d == ItemBadgeType.BADGE_TYPE_SOURCE) {
                        for (Object obj3 : list3) {
                            if (((in.swiggy.dls.im.componentkit.items.u) obj3).f84162d == ItemBadgeType.BADGE_TYPE_SOURCE) {
                                obj = obj3;
                                break;
                            }
                        }
                        in.swiggy.dls.im.componentkit.items.u uVar3 = (in.swiggy.dls.im.componentkit.items.u) obj;
                        DlsTextView dlsTextView2 = getBinding().f79178f;
                        if (uVar3 != null && (str = uVar3.f84160a) != null) {
                            str3 = str;
                        }
                        dlsTextView2.setText(str3);
                        getBinding().f79178f.setVisibility(0);
                        getBinding().t.setVisibility(0);
                        return;
                    }
                }
            }
        }
    }

    private final void setDataModels(in.swiggy.android.dls.addbutton.g addButtonDataModel) {
        getBinding().f79185m.setDataModel(new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BACKGROUND_SECONDARY), in.swiggy.android.dls.cardcontainer.f.n, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        getBinding().f79176d.setDataModel(addButtonDataModel);
    }

    private final void setFinalPrice(String price) {
        DlsTextView dlsTextView = getBinding().f79183k;
        if (price == null) {
            price = "";
        }
        dlsTextView.setText(price);
    }

    private final void setImageDimension(int dimensionWidth) {
        int dimensionPixelSize = dimensionWidth - getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
        ConstraintLayout constraintLayout = getBinding().A;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = (int) (((double) dimensionPixelSize) * 1.12d);
        layoutParams.width = dimensionPixelSize;
        constraintLayout.setLayoutParams(layoutParams);
    }

    private final void setQATagModels(in.swiggy.dls.im.componentkit.items.s0 qaTagDataModel) {
        if (qaTagDataModel != null) {
            getBinding().v.setVisibility(0);
            getBinding().v.setDataModel(qaTagDataModel);
        }
    }

    private final void setTooltipBadge(in.swiggy.dls.im.componentkit.items.u toolTipBadge) {
        Function2 function2;
        getBinding().f79184l.setVisibility(0);
        in.swiggy.android.widget_instamart_item.databinding.j jVar = this.f73850e;
        if (jVar != null) {
            DlsTextView dlsTextView = jVar.f79133e;
            jVar.f79130a.setVisibility(0);
            String str = toolTipBadge.f84160a;
            ItemBadgeType itemBadgeType = toolTipBadge.f84162d;
            if (str == null) {
                str = "";
            }
            dlsTextView.setText(str);
            TextColor textColor = toolTipBadge.b;
            if (textColor != null) {
                dlsTextView.setTextColor(textColor);
            }
            in.swiggy.android.dls.imageloading.e eVar = toolTipBadge.f84163e;
            if (eVar != null) {
                ImageCard imageCard = jVar.f79131c;
                String str2 = eVar.f45173a;
                in.swiggy.android.dls.imageloading.h hVar = eVar.b;
                in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
                o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str2).height, imageCard.getLayoutParams().width, str2), imageCard.getImageView$lib_release());
            }
            ConstraintLayout constraintLayout = jVar.b;
            if (itemBadgeType == ItemBadgeType.BADGE_TYPE_GOURMET) {
                constraintLayout.setBackground((GradientDrawable) in.swiggy.dls.im.componentkit.utils.e.f84340a.getF87262a());
                in.swiggy.android.widget_instamart_item.databinding.j jVar2 = this.f73850e;
                if (jVar2 != null) {
                    jVar2.f79133e.setTextColor(TextColor.COLOR_PRIMARY_GOURMET);
                    ViewGroup.LayoutParams layoutParams = jVar2.f79131c.getLayoutParams();
                    androidx.constraintlayout.widget.e eVar2 = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
                    if (eVar2 != null) {
                        ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin = 0;
                    }
                }
            } else {
                constraintLayout.setBackgroundColor(k.a.z(toolTipBadge.f84161c, "#1BA672"));
                constraintLayout.setAlpha(0.9f);
            }
            this.f73851f.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.D(itemBadgeType), new u(jVar, 2)));
            in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73849d;
            if (n0Var == null || (function2 = n0Var.t) == null) {
                return;
            }
            function2.invoke(jVar, itemBadgeType);
        }
    }

    private final void setTopBadges(in.swiggy.dls.im.componentkit.items.n0 model) {
        in.swiggy.dls.im.componentkit.items.v0 v0Var;
        if (!model.E || (v0Var = model.G) == null) {
            getBinding().f79177e.setVisibility(8);
        } else {
            v0Var.f84179d.a(v0Var.f84178c.b(getBinding().f79177e.getLayoutParams().height, getBinding().f79177e.getLayoutParams().width, v0Var.b), getBinding().f79177e, new in.swiggy.android.mxn_common.helpers.b(20));
            getBinding().f79177e.setVisibility(0);
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.b0
    public final void b(boolean z) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        MaxSaverPrice maxSaverPrice = getBinding().o;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73849d;
        in.swiggy.dls.im.componentkit.items.a0 a0Var2 = n0Var != null ? n0Var.N : null;
        String str = n0Var != null ? n0Var.f83919i : null;
        String str2 = n0Var != null ? n0Var.a0 : null;
        String str3 = (n0Var == null || (a0Var = n0Var.N) == null) ? null : a0Var.f83751c;
        OpenItemV3CrossSellComponent$maxSaverUnlocked$1 openItemV3CrossSellComponent$maxSaverUnlocked$1 = new OpenItemV3CrossSellComponent$maxSaverUnlocked$1(2, this, OpenItemV3CrossSellComponent.class, "setDiscount", "setDiscount(Ljava/lang/String;Z)V", 0);
        OpenItemV3CrossSellComponent$maxSaverUnlocked$2 openItemV3CrossSellComponent$maxSaverUnlocked$2 = new OpenItemV3CrossSellComponent$maxSaverUnlocked$2(2, this, OpenItemV3CrossSellComponent.class, "setPPU", "setPPU(Ljava/lang/String;Z)V", 0);
        OpenItemV3CrossSellComponent$maxSaverUnlocked$3 openItemV3CrossSellComponent$maxSaverUnlocked$3 = new OpenItemV3CrossSellComponent$maxSaverUnlocked$3(0, this, OpenItemV3CrossSellComponent.class, "strikeFinalPrice", "strikeFinalPrice()V", 0);
        OpenItemV3CrossSellComponent$maxSaverUnlocked$4 openItemV3CrossSellComponent$maxSaverUnlocked$4 = new OpenItemV3CrossSellComponent$maxSaverUnlocked$4(0, this, OpenItemV3CrossSellComponent.class, "unStrikeFinalPrice", "unStrikeFinalPrice()V", 0);
        this.f73847a.getClass();
        if (a0Var2 == null) {
            openItemV3CrossSellComponent$maxSaverUnlocked$1.invoke(str, Boolean.FALSE);
            openItemV3CrossSellComponent$maxSaverUnlocked$4.invoke();
            return;
        }
        maxSaverPrice.setDataModel(in.swiggy.dls.im.componentkit.items.a0.a(a0Var2, z, false, null, 2039));
        if (a0Var2.f83756h) {
            return;
        }
        if (z) {
            Boolean bool = Boolean.TRUE;
            openItemV3CrossSellComponent$maxSaverUnlocked$1.invoke(str3, bool);
            openItemV3CrossSellComponent$maxSaverUnlocked$3.invoke();
            openItemV3CrossSellComponent$maxSaverUnlocked$2.invoke(a0Var2.f83759k, bool);
            return;
        }
        Boolean bool2 = Boolean.FALSE;
        openItemV3CrossSellComponent$maxSaverUnlocked$1.invoke(str, bool2);
        openItemV3CrossSellComponent$maxSaverUnlocked$4.invoke();
        openItemV3CrossSellComponent$maxSaverUnlocked$2.invoke(str2, bool2);
    }

    public final void o() {
        in.swiggy.android.widget_instamart_item.databinding.p binding = getBinding();
        binding.f79179g.setMaxLines(2);
        binding.f79179g.setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_MEDIUM);
        binding.x.setVisibility(8);
        binding.f79178f.setVisibility(8);
        binding.w.setVisibility(8);
        binding.t.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PlayerView playerView = this.f73852g;
        if (playerView != null) {
            playerView.setPlayer(null);
        }
        this.f73852g = null;
        this.f73850e = null;
    }

    public final void p(String str, Integer num, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, int i2, int i3) {
        String strB = hVar.b(i3, i2, str);
        AppCompatImageView appCompatImageView = (AppCompatImageView) getBinding().p.f31142d;
        gVar.a(strB, appCompatImageView, new in.swiggy.android.mxn.feature.floatingwidget.view.a(20));
        if (num != null) {
            appCompatImageView.setBackgroundResource(num.intValue());
        }
    }

    public final void q(String str, boolean z) {
        getBinding().q.setVisibility(8);
        getBinding().f79180h.setVisibility(8);
        if (str == null || str.length() == 0) {
            getBinding().s.setVisibility(8);
            getBinding().r.setVisibility(8);
        } else {
            getBinding().s.setVisibility(0);
            getBinding().r.setVisibility(0);
            getBinding().s.setText(str);
        }
    }

    public final void r(String str, boolean z) {
        in.swiggy.dls.im.componentkit.items.n0 n0Var;
        if (str == null || StringsKt.T(str) || !((n0Var = this.f73849d) == null || n0Var.b0)) {
            getBinding().u.setVisibility(8);
            return;
        }
        TextColor textColor = z ? TextColor.MAX_SAVER_PRIMARY : TextColor.TEXT_COLOR_LOW_EMPHASIS;
        float f2 = z ? 0.6f : 1.0f;
        DlsTextView dlsTextView = getBinding().u;
        dlsTextView.setTextColor(textColor);
        dlsTextView.setAlpha(f2);
        dlsTextView.setVisibility(0);
        dlsTextView.setText(dlsTextView.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_ppu_price, str));
    }

    /* JADX WARN: Code duplicated, block: B:109:0x029a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0200  */
    public final void s(in.swiggy.dls.im.componentkit.items.n0 n0Var, boolean z) {
        in.swiggy.dls.im.componentkit.items.n0 n0Var2;
        Function1 function1;
        PlayerView playerView;
        int i2;
        boolean z2;
        in.swiggy.dls.im.componentkit.items.n0 n0Var3;
        String string;
        in.swiggy.android.widget_instamart_item.databinding.p binding = getBinding();
        binding.f79178f.setVisibility(8);
        binding.t.setVisibility(8);
        binding.f79175c.setVisibility(8);
        binding.q.setVisibility(8);
        binding.x.setVisibility(8);
        binding.f79184l.setVisibility(8);
        in.swiggy.android.widget_instamart_item.databinding.j jVar = this.f73850e;
        if (jVar != null) {
            jVar.f79130a.setVisibility(8);
        }
        binding.u.setVisibility(8);
        ArrayList arrayList = this.f73851f;
        arrayList.clear();
        List list = n0Var.f83915e;
        int i3 = n0Var.o;
        boolean z3 = n0Var.f83923m;
        in.swiggy.dls.im.componentkit.items.a0 a0Var = n0Var.N;
        in.swiggy.android.dls.imageloading.e eVar = n0Var.f83912a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add((in.swiggy.dls.im.componentkit.items.f0) it.next());
        }
        in.swiggy.android.dls.imageloading.h hVar = eVar.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        if (arrayList2.isEmpty()) {
            ((FrameLayout) getBinding().p.b).setVisibility(8);
        } else {
            ((FrameLayout) getBinding().p.b).setVisibility(0);
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
            in.swiggy.dls.im.componentkit.items.n0 n0Var4 = this.f73849d;
            int i4 = (int) ((i3 - (dimensionPixelSize * 2)) * (n0Var4 != null ? n0Var4.q : 1.0f));
            int i5 = (int) (((double) i4) * 1.12d);
            in.swiggy.dls.im.componentkit.items.f0 f0Var = (in.swiggy.dls.im.componentkit.items.f0) CollectionsKt.firstOrNull(arrayList2);
            if (f0Var != null) {
                if (f0Var instanceof in.swiggy.dls.im.componentkit.items.d0) {
                    in.swiggy.dls.im.componentkit.items.d0 d0Var = (in.swiggy.dls.im.componentkit.items.d0) f0Var;
                    PlayerView playerView2 = this.f73852g;
                    if (playerView2 != null) {
                        playerView2.setVisibility(8);
                    }
                    ((AppCompatImageView) getBinding().p.f31142d).setVisibility(0);
                    p(d0Var.f83802a, d0Var.b, hVar, gVar, i4, i5);
                } else {
                    if (!(f0Var instanceof in.swiggy.dls.im.componentkit.items.e0)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    in.swiggy.dls.im.componentkit.items.e0 e0Var = (in.swiggy.dls.im.componentkit.items.e0) f0Var;
                    if (this.f73852g == null) {
                        ViewStub viewStub = (ViewStub) getBinding().p.f31141c;
                        PlayerView playerView3 = (PlayerView) ((FrameLayout) getBinding().p.b).findViewById(in.swiggy.dls.im.componentkit.d.playerView);
                        this.f73852g = playerView3;
                        if (playerView3 == null && viewStub.getParent() != null) {
                            try {
                                View viewInflate = viewStub.inflate();
                                playerView = viewInflate instanceof PlayerView ? (PlayerView) viewInflate : null;
                            } catch (Exception unused) {
                                playerView = (PlayerView) ((FrameLayout) getBinding().p.b).findViewById(in.swiggy.dls.im.componentkit.d.playerView);
                            }
                            this.f73852g = playerView;
                            if (playerView == null) {
                                this.f73852g = (PlayerView) ((FrameLayout) getBinding().p.b).findViewById(in.swiggy.dls.im.componentkit.d.playerView);
                            }
                        } else if (this.f73852g == null) {
                            this.f73852g = (PlayerView) ((FrameLayout) getBinding().p.b).findViewById(in.swiggy.dls.im.componentkit.d.playerView);
                        }
                    }
                    PlayerView playerView4 = this.f73852g;
                    if (playerView4 != null) {
                        playerView4.setVisibility(0);
                    }
                    ((AppCompatImageView) getBinding().p.f31142d).setVisibility(0);
                    p(e0Var.f83818d, Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), hVar, gVar, i4, i5);
                    PlayerView playerView5 = this.f73852g;
                    if (playerView5 != null && (n0Var2 = this.f73849d) != null && (function1 = n0Var2.v) != null) {
                        function1.invoke(new j1(playerView5, (AppCompatImageView) getBinding().p.f31142d, e0Var));
                    }
                }
                ((FrameLayout) getBinding().p.b).setOnClickListener(new in.swiggy.android.track.v4.fragment.a(this, 10));
            }
        }
        getBinding().A.setAlpha(z3 ? 1.0f : 0.5f);
        String str = n0Var.f83918h;
        String str2 = n0Var.z;
        DlsTextView dlsTextView = getBinding().f79179g;
        if (str == null) {
            str = "";
        }
        dlsTextView.setText(str);
        DlsTextView dlsTextView2 = getBinding().w;
        if (str2 == null || (string = StringsKt.u0(str2).toString()) == null) {
            i2 = 8;
        } else {
            if (!(!(string.length() == 0))) {
                i2 = 8;
            } else {
                in.swiggy.dls.im.componentkit.items.n0 n0Var5 = this.f73849d;
                if (Intrinsics.e(n0Var5 != null ? n0Var5.P : null, in.swiggy.dls.im.componentkit.items.x.f84194e)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
            }
        }
        dlsTextView2.setVisibility(i2);
        if (str2 == null) {
            str2 = "";
        }
        dlsTextView2.setText(str2);
        setImageDimension(i3);
        setTopBadges(n0Var);
        setActualPrice(n0Var.f83921k);
        setFinalPrice(n0Var.f83922l);
        q(n0Var.f83919i, false);
        setBadge(n0Var.n);
        if (!z) {
            setDataModels(n0Var.r);
        }
        setAvailable(z3);
        in.swiggy.dls.im.componentkit.items.y0 y0Var = n0Var.w;
        boolean z4 = n0Var.x;
        if (y0Var != null) {
            in.swiggy.android.dls.imageloading.e eVar2 = y0Var.f84202d;
            String str3 = y0Var.f84200a;
            if ((z4 || (n0Var3 = this.f73849d) == null || !n0Var3.f83923m) && StringsKt.u0(str3).toString().length() != 0) {
                getBinding().x.setVisibility(0);
                getBinding().f79182j.setVisibility(!StringsKt.T(eVar2.f45173a) ? 0 : 8);
                if (StringsKt.T(eVar2.f45173a)) {
                    getBinding().y.setText(str3);
                } else {
                    DlsTextView dlsTextView3 = getBinding().y;
                    Locale locale = Locale.ROOT;
                    locale.getClass();
                    String upperCase = str3.toUpperCase(locale);
                    upperCase.getClass();
                    dlsTextView3.setText(upperCase);
                }
            } else {
                getBinding().x.setVisibility(8);
            }
        } else {
            getBinding().x.setVisibility(8);
        }
        setQATagModels(n0Var.M);
        if (a0Var != null) {
            arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.MAXSAVERR, new in.swiggy.android.view.filtergroup.s(this, 25)));
        }
        MaxSaverPrice maxSaverPrice = getBinding().o;
        this.f73847a.getClass();
        maxSaverPrice.setVisibility(a0Var == null ? 8 : 0);
        if (a0Var != null) {
            maxSaverPrice.setDataModel(a0Var);
        }
        b(a0Var != null && a0Var.f83752d);
        Function1 function2 = n0Var.u;
        if (function2 != null) {
            function2.invoke(arrayList);
        }
        in.swiggy.dls.im.componentkit.items.k kVar = n0Var.V;
        OpenItemEmiInfo openItemEmiInfo = getBinding().f79181i;
        this.b.getClass();
        if (kVar == null) {
            openItemEmiInfo.setVisibility(8);
            z2 = false;
        } else {
            z2 = false;
            openItemEmiInfo.setVisibility(0);
            openItemEmiInfo.setDataModel(kVar);
        }
        r(n0Var.a0, z2);
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.n0 model) {
        model.getClass();
        this.f73849d = model;
        s(model, false);
        o();
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.F(this);
    }

    public final void setQuantity(int quantity) {
        getBinding().f79176d.B(quantity);
    }

    public final void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.n0 model) {
        if (model != null) {
            this.f73849d = model;
            s(model, true);
            o();
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.F(this);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.n0 m332getDataModel() {
        return this.f73849d;
    }
}
