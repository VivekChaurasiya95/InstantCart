package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;
import in.swiggy.dls.im.componentkit.items.PassPrice;
import in.swiggy.dls.im.componentkit.items.Position;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u001b\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u000e2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b)\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b.\u0010 J\u0019\u00100\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b0\u00101R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/DescriptionContainerV4View;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/n0;", "Lin/swiggy/dls/im/componentkit/items/b0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/n0;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "", "Lin/swiggy/dls/im/componentkit/items/o;", "flipTextData", "setDiscount", "(Ljava/util/List;)V", "Lin/swiggy/dls/im/componentkit/items/tooltip/e;", "getTooltipTargets", "()Ljava/util/List;", "Lin/swiggy/dls/im/componentkit/models/j;", "dataModel", "setItemVariantQuantityTags", "(Lin/swiggy/dls/im/componentkit/models/j;)V", "Lin/swiggy/dls/im/componentkit/items/a0;", "maxSaverPriceDataModel", "setPriceOffers", "(Lin/swiggy/dls/im/componentkit/items/a0;)V", "Lin/swiggy/dls/im/componentkit/items/y0;", "slaTagDataModel", "setSlaTag", "(Lin/swiggy/dls/im/componentkit/items/y0;)V", "Lin/swiggy/dls/im/componentkit/items/productRating/b;", "setProductRatingTag", "(Lin/swiggy/dls/im/componentkit/items/productRating/b;)V", "Lin/swiggy/dls/im/componentkit/items/g0;", "setEmiInfo", "(Lin/swiggy/dls/im/componentkit/items/g0;)V", "Landroid/graphics/drawable/Drawable;", "getEmiChevronDrawable", "()Landroid/graphics/drawable/Drawable;", "setMaxSaverTag", "Lin/swiggy/dls/im/componentkit/items/w;", "setPassPrice", "(Lin/swiggy/dls/im/componentkit/items/w;)V", "Lin/swiggy/android/widget/instamart/item/component/h;", "f", "Lkotlin/Lazy;", "getCustomViewPool", "()Lin/swiggy/android/widget/instamart/item/component/h;", "customViewPool", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DescriptionContainerV4View extends ConstraintLayout implements in.swiggy.dls.im.componentkit.items.b0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f73765g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f73766a;
    public in.swiggy.dls.im.componentkit.items.n0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget_instamart_item.databinding.r f73767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f73768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f73769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final Lazy customViewPool;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DescriptionContainerV4View(Context context, AttributeSet attributeSet) {
        View viewU;
        View viewU2;
        super(context, attributeSet);
        context.getClass();
        this.f73766a = new ArrayList();
        this.customViewPool = LazyKt.lazy(new in.swiggy.android.commons.utils.z(context, 9));
        View.inflate(context, in.swiggy.android.widget_instamart_item.f.im_ck_open_item_v4_description_container, this);
        int i2 = in.swiggy.android.widget_instamart_item.e.actual_price;
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
        if (dlsStrikethroughTextView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.actual_price_v2;
            DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
            if (dlsStrikethroughTextView2 != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.attrTagIcon;
                AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                if (appCompatImageView != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.emi_sub_text;
                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                    if (dlsTextView != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.emi_text;
                        DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                        if (dlsTextView2 != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.flip_container;
                            OfferFlippingView offerFlippingView = (OfferFlippingView) com.facebook.appevents.c.u(this, i2);
                            if (offerFlippingView != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.inventoryText;
                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                if (dlsTextView3 != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.item_attribute_text;
                                    DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                    if (dlsTextView4 != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.item_attributes;
                                        LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(this, i2);
                                        if (linearLayout != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.item_description;
                                            DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                            if (dlsTextView5 != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.ivInventory;
                                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                                                if (appCompatImageView2 != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.max_saver_tag;
                                                    MaxSaverPriceV2 maxSaverPriceV2 = (MaxSaverPriceV2) com.facebook.appevents.c.u(this, i2);
                                                    if (maxSaverPriceV2 != null) {
                                                        i2 = in.swiggy.android.widget_instamart_item.e.max_saver_tag_bottom_spacer;
                                                        Space space = (Space) com.facebook.appevents.c.u(this, i2);
                                                        if (space != null) {
                                                            i2 = in.swiggy.android.widget_instamart_item.e.pass_price_tag;
                                                            PassPrice passPrice = (PassPrice) com.facebook.appevents.c.u(this, i2);
                                                            if (passPrice != null) {
                                                                i2 = in.swiggy.android.widget_instamart_item.e.pass_price_tag_bottom_spacer;
                                                                Space space2 = (Space) com.facebook.appevents.c.u(this, i2);
                                                                if (space2 != null) {
                                                                    i2 = in.swiggy.android.widget_instamart_item.e.ppu;
                                                                    DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                    if (dlsTextView6 != null) {
                                                                        i2 = in.swiggy.android.widget_instamart_item.e.prices_bottom_barrier;
                                                                        if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                            i2 = in.swiggy.android.widget_instamart_item.e.prices_end_barrier;
                                                                            if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                i2 = in.swiggy.android.widget_instamart_item.e.prices_top_barrier;
                                                                                if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.ratingAndSlaBottomBarrier;
                                                                                    if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.ratingSection;
                                                                                        IMProductRating iMProductRating = (IMProductRating) com.facebook.appevents.c.u(this, i2);
                                                                                        if (iMProductRating != null) {
                                                                                            i2 = in.swiggy.android.widget_instamart_item.e.rxTag;
                                                                                            DlsTextView dlsTextView7 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                            if (dlsTextView7 != null) {
                                                                                                i2 = in.swiggy.android.widget_instamart_item.e.selling_price;
                                                                                                DlsTextView dlsTextView8 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                                if (dlsTextView8 != null && (viewU = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.sla_separator))) != null) {
                                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.sla_text;
                                                                                                    DlsTextView dlsTextView9 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                                    if (dlsTextView9 != null) {
                                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.slot_info_msg;
                                                                                                        DlsTextView dlsTextView10 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                                        if (dlsTextView10 != null) {
                                                                                                            i2 = in.swiggy.android.widget_instamart_item.e.tags_bottom_barrier;
                                                                                                            if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                                                                i2 = in.swiggy.android.widget_instamart_item.e.tv_current_price_label;
                                                                                                                AppCompatTextView appCompatTextView = (AppCompatTextView) com.facebook.appevents.c.u(this, i2);
                                                                                                                if (appCompatTextView != null) {
                                                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.variant_quantity_tags;
                                                                                                                    SwiggyFlowView swiggyFlowView = (SwiggyFlowView) com.facebook.appevents.c.u(this, i2);
                                                                                                                    if (swiggyFlowView != null && (viewU2 = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.view_similar_container))) != null) {
                                                                                                                        DlsTextView dlsTextView11 = (DlsTextView) viewU2;
                                                                                                                        this.f73767c = new in.swiggy.android.widget_instamart_item.databinding.r(this, dlsStrikethroughTextView, dlsStrikethroughTextView2, appCompatImageView, dlsTextView, dlsTextView2, offerFlippingView, dlsTextView3, dlsTextView4, linearLayout, dlsTextView5, appCompatImageView2, maxSaverPriceV2, space, passPrice, space2, dlsTextView6, iMProductRating, dlsTextView7, dlsTextView8, viewU, dlsTextView9, dlsTextView10, appCompatTextView, swiggyFlowView, new in.swiggy.android.blpathways.databinding.h(dlsTextView11, dlsTextView11, 2));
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
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    private final h getCustomViewPool() {
        return (h) this.customViewPool.getF87262a();
    }

    private final Drawable getEmiChevronDrawable() {
        int currentTextColor = this.f73767c.f79193f.getCurrentTextColor();
        Drawable drawableMutate = this.f73768d;
        if (drawableMutate == null) {
            Drawable drawable = getContext().getDrawable(in.swiggy.dls.componentkit.f.dls_ck_chevron_right_8dp);
            if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
                drawableMutate = null;
            } else {
                drawableMutate.setBounds(0, 0, getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp), getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp));
                this.f73768d = drawableMutate;
            }
            if (drawableMutate == null) {
                return null;
            }
        }
        if (this.f73769e != currentTextColor) {
            drawableMutate.setTint(currentTextColor);
            this.f73769e = currentTextColor;
        }
        return drawableMutate;
    }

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
    private final void setEmiInfo(in.swiggy.dls.im.componentkit.items.g0 model) {
        in.swiggy.android.widget_instamart_item.databinding.r rVar = this.f73767c;
        if (model == null) {
            rVar.f79193f.setVisibility(8);
            rVar.f79192e.setVisibility(8);
            return;
        }
        CharSequence charSequence = model.f83828a;
        DlsTextView dlsTextView = rVar.f79193f;
        if (charSequence == null || StringsKt.T(charSequence)) {
            dlsTextView.setVisibility(8);
        } else {
            dlsTextView.setVisibility(0);
            TextStyleV2 textStyleV2 = model.f83830d;
            if (textStyleV2 != null) {
                dlsTextView.setTextStyleV2(textStyleV2);
            }
            TextColor textColor = model.f83829c;
            if (textColor != null) {
                dlsTextView.setTextColor(textColor);
            }
            Drawable emiChevronDrawable = getEmiChevronDrawable();
            if (emiChevronDrawable != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
                spannableStringBuilder.append((char) 160);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((char) 65532);
                spannableStringBuilder.setSpan(new in.swiggy.android.commonsui.ui.view.f(emiChevronDrawable, 1), length, length + 1, 33);
                charSequence = spannableStringBuilder;
            }
            dlsTextView.setText(charSequence);
            String str = model.f83833g;
            j jVar = (str == null || StringsKt.T(str)) ? null : new j(model, 0);
            dlsTextView.setOnClickListener(jVar != null ? new in.swiggy.android.track.v4.fragment.a(jVar, 2) : null);
        }
        DlsTextView dlsTextView2 = rVar.f79192e;
        String str2 = model.b;
        TextStyleV2 textStyleV3 = model.f83832f;
        TextColor textColor2 = model.f83831e;
        if (str2 == null || str2.length() == 0 || textStyleV3 == null) {
            if (dlsTextView2.getVisibility() == 0) {
                dlsTextView2.setVisibility(8);
                return;
            }
            return;
        }
        if (dlsTextView2.getVisibility() != 0) {
            dlsTextView2.setVisibility(0);
        }
        CharSequence text = dlsTextView2.getText();
        if (!Intrinsics.e(text != null ? text.toString() : null, str2)) {
            dlsTextView2.setText(str2);
        }
        dlsTextView2.setTextStyleV2(textStyleV3);
        if (textColor2 != null) {
            dlsTextView2.setTextColor(textColor2);
        }
    }

    private final void setItemVariantQuantityTags(in.swiggy.dls.im.componentkit.models.j dataModel) {
        in.swiggy.android.widget_instamart_item.databinding.r rVar = this.f73767c;
        if (dataModel == null) {
            rVar.y.setVisibility(8);
            return;
        }
        rVar.y.setVisibility(0);
        SwiggyFlowView swiggyFlowView = rVar.y;
        swiggyFlowView.setSharedViewPool(getCustomViewPool());
        swiggyFlowView.setDataModel(dataModel);
    }

    private final void setMaxSaverTag(in.swiggy.dls.im.componentkit.items.a0 model) {
        in.swiggy.android.widget_instamart_item.databinding.r rVar = this.f73767c;
        if (model == null) {
            o();
            rVar.f79200m.setVisibility(8);
            rVar.n.setVisibility(8);
        } else {
            MaxSaverPriceV2 maxSaverPriceV2 = rVar.f79200m;
            maxSaverPriceV2.setVisibility(0);
            maxSaverPriceV2.setDataModel(model);
            rVar.n.setVisibility(0);
            b(model.f83752d);
        }
    }

    private final void setPassPrice(in.swiggy.dls.im.componentkit.items.w model) {
        boolean z = (model != null ? model.f84182a.intValue() : 0) > 0;
        in.swiggy.android.widget_instamart_item.databinding.r rVar = this.f73767c;
        rVar.o.setVisibility(z ? 0 : 8);
        rVar.p.setVisibility(z ? 0 : 8);
        if (!z || model == null) {
            o();
            return;
        }
        rVar.o.setDataModel(in.swiggy.android.widget.multisizemxn.item.n.P(model));
        if (!model.f84188h) {
            n();
        }
    }

    private final void setPriceOffers(in.swiggy.dls.im.componentkit.items.a0 maxSaverPriceDataModel) {
        setMaxSaverTag(maxSaverPriceDataModel);
        if (maxSaverPriceDataModel != null) {
            boolean z = maxSaverPriceDataModel.f83756h;
            ArrayList arrayList = this.f73766a;
            if (z) {
                final int i2 = 0;
                arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.INSTARUSH, new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.component.i
                    public final /* synthetic */ DescriptionContainerV4View b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i3 = i2;
                        DescriptionContainerV4View descriptionContainerV4View = this.b;
                        switch (i3) {
                            case 0:
                                break;
                        }
                        return descriptionContainerV4View.f73767c.f79200m;
                    }
                }));
            } else {
                final int i3 = 1;
                arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.MAXSAVERR, new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.component.i
                    public final /* synthetic */ DescriptionContainerV4View b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        DescriptionContainerV4View descriptionContainerV4View = this.b;
                        switch (i4) {
                            case 0:
                                break;
                        }
                        return descriptionContainerV4View.f73767c.f79200m;
                    }
                }));
            }
        }
    }

    private final void setProductRatingTag(in.swiggy.dls.im.componentkit.items.productRating.b model) {
        in.swiggy.android.widget_instamart_item.databinding.r rVar = this.f73767c;
        if (model == null) {
            rVar.r.setVisibility(8);
            return;
        }
        IMProductRating iMProductRating = rVar.r;
        iMProductRating.setVisibility(0);
        iMProductRating.setDataModel(model);
    }

    private final void setSlaTag(in.swiggy.dls.im.componentkit.items.y0 slaTagDataModel) {
        String str;
        in.swiggy.android.widget_instamart_item.databinding.r rVar = this.f73767c;
        if (slaTagDataModel == null || (str = slaTagDataModel.f84200a) == null) {
            rVar.v.setVisibility(8);
            return;
        }
        Locale locale = Locale.ROOT;
        String strQ = o6.q(locale, str, locale);
        rVar.v.setVisibility(0);
        rVar.v.setText(strQ);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:53:0x0086  */
    /* JADX WARN: Code duplicated, block: B:55:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x008d  */
    @Override // in.swiggy.dls.im.componentkit.items.b0
    public final void b(boolean z) {
        in.swiggy.dls.im.componentkit.items.a0 a0Var;
        in.swiggy.dls.im.componentkit.items.n0 n0Var;
        String str;
        in.swiggy.dls.im.componentkit.items.w wVar;
        Function0 function0;
        in.swiggy.dls.im.componentkit.items.a0 a0Var2;
        in.swiggy.dls.im.componentkit.items.n0 n0Var2 = this.b;
        b1Var = null;
        in.swiggy.dls.im.componentkit.items.b1 b1Var = null;
        if (n0Var2 == null || (a0Var = n0Var2.N) == null) {
            setDiscount(n0Var2 != null ? n0Var2.W : null);
            o();
            return;
        }
        this.f73767c.f79200m.setDataModel(in.swiggy.dls.im.componentkit.items.a0.a(a0Var, z, false, null, 2039));
        in.swiggy.dls.im.componentkit.items.n0 n0Var3 = this.b;
        if (n0Var3 == null || (a0Var2 = n0Var3.N) == null || !a0Var2.f83756h) {
            in.swiggy.dls.im.componentkit.items.e eVar = (n0Var3 == null || (function0 = n0Var3.y) == null) ? null : (in.swiggy.dls.im.componentkit.items.e) function0.invoke();
            in.swiggy.dls.im.componentkit.items.n0 n0Var4 = this.b;
            String str2 = (n0Var4 == null || (wVar = n0Var4.j0) == null) ? null : wVar.f84187g;
            if (z) {
                setDiscount(a0Var.f83758j);
                n();
                if (str2 == null) {
                    str = a0Var.f83759k;
                } else {
                    str = !StringsKt.T(str2) ? str2 : null;
                    if (str == null) {
                        str = a0Var.f83759k;
                    }
                }
                if (str2 == null || StringsKt.T(str2)) {
                    if (eVar != null) {
                        b1Var = eVar.f83814l;
                    }
                } else if (eVar != null) {
                    b1Var = eVar.f83813k;
                }
                m(str, b1Var);
                return;
            }
            setDiscount(n0Var4 != null ? n0Var4.W : null);
            o();
            if (str2 == null) {
                n0Var = this.b;
                if (n0Var != null) {
                    str2 = n0Var.a0;
                } else {
                    str2 = null;
                }
            } else {
                if (StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    n0Var = this.b;
                    if (n0Var != null) {
                        str2 = n0Var.a0;
                    } else {
                        str2 = null;
                    }
                }
            }
            m(str2, eVar != null ? eVar.f83813k : null);
        }
    }

    @NotNull
    public final List<in.swiggy.dls.im.componentkit.items.tooltip.e> getTooltipTargets() {
        return this.f73766a;
    }

    public final void l() {
        in.swiggy.android.widget_instamart_item.databinding.r rVar = this.f73767c;
        rVar.f79194g.j();
        LinearLayout linearLayout = rVar.f79197j;
        linearLayout.setBackground(null);
        linearLayout.setBackgroundTintList(null);
        linearLayout.setPadding(0, 0, 0, 0);
        linearLayout.setMinimumHeight(0);
        rVar.f79196i.setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        rVar.f79191d.setImageTintList(null);
        s0.g(rVar.t, false, null, 0);
        this.f73766a.clear();
    }

    public final void m(String str, in.swiggy.dls.im.componentkit.items.b1 b1Var) {
        in.swiggy.android.widget_instamart_item.databinding.r rVar = this.f73767c;
        DlsTextView dlsTextView = rVar.q;
        String string = getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_ppu_price, str);
        TextStyleV2 textStyleV2 = b1Var != null ? b1Var.f83764a : null;
        TextColor textColor = b1Var != null ? b1Var.b : null;
        if (string != null && string.length() != 0 && textStyleV2 != null) {
            if (dlsTextView.getVisibility() != 0) {
                dlsTextView.setVisibility(0);
            }
            CharSequence text = dlsTextView.getText();
            if (!Intrinsics.e(text != null ? text.toString() : null, string)) {
                dlsTextView.setText(string);
            }
            dlsTextView.setTextStyleV2(textStyleV2);
            if (textColor != null) {
                dlsTextView.setTextColor(textColor);
            }
        } else if (dlsTextView.getVisibility() == 0) {
            dlsTextView.setVisibility(8);
        }
        if (b1Var != null) {
            rVar.q.setAlpha(b1Var.f83766d);
        }
    }

    public final void n() {
        DlsTextView dlsTextView = this.f73767c.t;
        dlsTextView.getPaint().setStrikeThruText(true);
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
        s0.h(dlsTextView, a1Var, TextColor.TEXT_COLOR_LOW_EMPHASIS);
    }

    public final void o() {
        in.swiggy.dls.im.componentkit.items.w wVar;
        DlsTextView dlsTextView = this.f73767c.t;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.b;
        if (((n0Var == null || (wVar = n0Var.j0) == null) ? 0 : wVar.f84182a.intValue()) <= 0) {
            dlsTextView.getPaint().setStrikeThruText(false);
            in.swiggy.dls.im.componentkit.items.n0 n0Var2 = this.b;
            in.swiggy.dls.im.componentkit.items.a1 a1Var = null;
            if (n0Var2 != null) {
                if (!s0.l(n0Var2)) {
                    n0Var2 = null;
                }
                if (n0Var2 != null) {
                    a1Var = n0Var2.n0;
                }
            }
            s0.h(dlsTextView, a1Var, TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.n0 model) {
        in.swiggy.dls.im.componentkit.items.b1 b1VarA;
        in.swiggy.dls.im.componentkit.items.b1 b1Var;
        int i2;
        int i3;
        int i4;
        h hVar;
        model.getClass();
        this.b = model;
        in.swiggy.dls.im.componentkit.items.a0 a0Var = model.N;
        in.swiggy.dls.im.componentkit.items.w wVar = model.j0;
        Function0 function0 = model.y;
        in.swiggy.dls.im.componentkit.items.e eVar = function0 != null ? (in.swiggy.dls.im.componentkit.items.e) function0.invoke() : null;
        String str = model.f83918h;
        TextStyleV2 textStyleV2 = eVar != null ? eVar.f83804a : null;
        in.swiggy.android.widget_instamart_item.databinding.r rVar = this.f73767c;
        DlsTextView dlsTextView = rVar.f79198k;
        DlsTextView dlsTextView2 = rVar.f79195h;
        in.swiggy.android.blpathways.databinding.h hVar2 = rVar.z;
        DlsTextView dlsTextView3 = rVar.s;
        LinearLayout linearLayout = rVar.f79197j;
        DescriptionContainerV4View descriptionContainerV4View = rVar.f79189a;
        DlsStrikethroughTextView dlsStrikethroughTextView = rVar.f79190c;
        AppCompatTextView appCompatTextView = rVar.x;
        DlsStrikethroughTextView dlsStrikethroughTextView2 = rVar.b;
        in.swiggy.android.instamart.utils.b.h(dlsTextView, str, textStyleV2, null);
        setDiscount(model.W);
        if (wVar == null || !wVar.f84188h) {
            appCompatTextView.setVisibility(8);
            if (wVar == null || wVar.f84182a.intValue() <= 0) {
                if (eVar != null) {
                    b1VarA = eVar.f83805c;
                } else {
                    b1VarA = null;
                }
            } else if (eVar == null || (b1Var = eVar.f83805c) == null) {
                b1VarA = null;
            } else {
                b1VarA = in.swiggy.dls.im.componentkit.items.b1.a(b1Var, Position.BOTTOM);
            }
            String str2 = model.f83921k;
            Position position = b1VarA != null ? b1VarA.f83765c : null;
            int i5 = position == null ? -1 : k.f73974a[position.ordinal()];
            if (i5 == 1) {
                dlsStrikethroughTextView2.setVisibility(8);
                dlsStrikethroughTextView.setVisibility(0);
            } else if (i5 == 2) {
                dlsStrikethroughTextView2.setVisibility(0);
                dlsStrikethroughTextView.setVisibility(8);
            } else if (i5 != 3) {
                dlsStrikethroughTextView2.setVisibility(8);
                dlsStrikethroughTextView.setVisibility(8);
            } else {
                dlsStrikethroughTextView2.setVisibility(8);
                dlsStrikethroughTextView.setVisibility(0);
            }
            if (dlsStrikethroughTextView2.getVisibility() == 0) {
                TextStyleV2 textStyleV3 = b1VarA.f83764a;
                TextColor textColor = b1VarA.b;
                if (str2 != null && str2.length() != 0 && textStyleV3 != null) {
                    if (dlsStrikethroughTextView2.getVisibility() != 0) {
                        dlsStrikethroughTextView2.setVisibility(0);
                    }
                    CharSequence text = dlsStrikethroughTextView2.getText();
                    if (!Intrinsics.e(text != null ? text.toString() : null, str2)) {
                        dlsStrikethroughTextView2.setText(str2);
                    }
                    dlsStrikethroughTextView2.setTextStyleV2(textStyleV3);
                    if (textColor != null) {
                        dlsStrikethroughTextView2.setTextColor(textColor);
                    }
                } else if (dlsStrikethroughTextView2.getVisibility() == 0) {
                    dlsStrikethroughTextView2.setVisibility(8);
                }
            } else if (dlsStrikethroughTextView.getVisibility() == 0) {
                TextStyleV2 textStyleV4 = b1VarA.f83764a;
                TextColor textColor2 = b1VarA.b;
                if (str2 != null && str2.length() != 0 && textStyleV4 != null) {
                    if (dlsStrikethroughTextView.getVisibility() != 0) {
                        dlsStrikethroughTextView.setVisibility(0);
                    }
                    CharSequence text2 = dlsStrikethroughTextView.getText();
                    if (!Intrinsics.e(text2 != null ? text2.toString() : null, str2)) {
                        dlsStrikethroughTextView.setText(str2);
                    }
                    dlsStrikethroughTextView.setTextStyleV2(textStyleV4);
                    if (textColor2 != null) {
                        dlsStrikethroughTextView.setTextColor(textColor2);
                    }
                } else if (dlsStrikethroughTextView.getVisibility() == 0) {
                    dlsStrikethroughTextView.setVisibility(8);
                }
            }
        } else {
            dlsStrikethroughTextView2.setVisibility(8);
            dlsStrikethroughTextView.setVisibility(8);
            appCompatTextView.setText(getContext().getString(in.swiggy.android.widget_instamart_item.g.im_ck_current_price_label));
            appCompatTextView.setVisibility(0);
        }
        DlsTextView dlsTextView4 = rVar.t;
        dlsTextView4.setPadding(0, 0, 0, 0);
        in.swiggy.android.instamart.utils.b.h(dlsTextView4, model.f83922l, eVar != null ? eVar.b : null, null);
        s0.g(dlsTextView4, s0.l(model), model.n0, 0);
        String str3 = wVar != null ? wVar.f84187g : null;
        if (str3 != null && !StringsKt.T(str3)) {
            m(str3, eVar != null ? eVar.f83813k : null);
        } else if (a0Var == null || !a0Var.f83752d || a0Var == null || !(!a0Var.f83756h)) {
            m(model.a0, eVar != null ? eVar.f83813k : null);
        } else {
            m(a0Var != null ? a0Var.f83759k : null, eVar != null ? eVar.f83814l : null);
        }
        setEmiInfo(model.X);
        setItemVariantQuantityTags(model.e0);
        setPassPrice(wVar);
        setPriceOffers(a0Var);
        in.swiggy.dls.im.componentkit.items.a aVar = model.L;
        in.swiggy.android.dls.imageloading.e eVar2 = model.f83912a;
        if (aVar != null) {
            List list = aVar.f83743a;
            in.swiggy.dls.im.componentkit.items.n0 n0Var = this.b;
            boolean z = n0Var != null && n0Var.m0 && list != null && (list.isEmpty() ^ true);
            List list2 = list;
            DlsTextView dlsTextView5 = rVar.f79196i;
            AppCompatImageView appCompatImageView = rVar.f79191d;
            String string = descriptionContainerV4View.getContext().getResources().getString(in.swiggy.android.widget_instamart_item.g.leading_and_trailing_space, descriptionContainerV4View.getContext().getResources().getString(in.swiggy.dls.componentkit.l.dot_text));
            string.getClass();
            String strB0 = CollectionsKt.b0(list2, string, null, null, null, 62);
            linearLayout.setVisibility(0);
            TextStyleV2 textStyleV5 = aVar.f83745d;
            TextColor textColor3 = aVar.b;
            if (strB0.length() != 0 && textStyleV5 != null) {
                if (dlsTextView5.getVisibility() != 0) {
                    dlsTextView5.setVisibility(0);
                }
                CharSequence text3 = dlsTextView5.getText();
                if (!Intrinsics.e(text3 != null ? text3.toString() : null, strB0)) {
                    dlsTextView5.setText(strB0);
                }
                dlsTextView5.setTextStyleV2(textStyleV5);
                if (textColor3 != null) {
                    dlsTextView5.setTextColor(textColor3);
                }
            } else if (dlsTextView5.getVisibility() == 0) {
                dlsTextView5.setVisibility(8);
            }
            if (z) {
                appCompatImageView.setVisibility(8);
                appCompatImageView.setImageDrawable(null);
                appCompatImageView.setImageTintList(null);
            } else {
                String str4 = aVar.f83749h;
                in.swiggy.android.dls.imageloading.h hVar3 = eVar2.b;
                in.swiggy.android.dls.imageloading.g gVar = eVar2.f45174c;
                appCompatImageView.setVisibility(!StringsKt.T(str4) ? 0 : 8);
                if (!StringsKt.T(str4)) {
                    int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp);
                    String strB = hVar3.b(dimensionPixelSize, dimensionPixelSize, StringsKt.u0(str4).toString());
                    if (StringsKt.T(strB)) {
                        appCompatImageView.setVisibility(8);
                    } else {
                        gVar.a(strB, appCompatImageView, new in.swiggy.android.mxn.feature.floatingwidget.view.a(14));
                    }
                }
            }
            if (aVar.f83747f) {
                linearLayout.setBackgroundResource(aVar.f83746e);
                linearLayout.setBackgroundTintList(ColorStateList.valueOf(aVar.f83748g));
                int dimensionPixelSize2 = linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp);
                linearLayout.setPadding(dimensionPixelSize2, linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp), dimensionPixelSize2, linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp));
                linearLayout.setMinimumHeight(linearLayout.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp));
                linearLayout.setGravity(16);
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                layoutParams.width = -2;
                linearLayout.setLayoutParams(layoutParams);
                hVar = null;
            } else {
                hVar = null;
                linearLayout.setBackground(null);
                linearLayout.setPadding(0, 0, 0, 0);
                linearLayout.setMinimumHeight(0);
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                layoutParams2.width = 0;
                linearLayout.setLayoutParams(layoutParams2);
            }
            if (z) {
                s0.a(linearLayout, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, hVar);
                if (linearLayout.getBackground() instanceof in.swiggy.dls.im.componentkit.items.switchstyle.a) {
                    s0.e(dlsTextView5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
                if (layoutParams3 != null) {
                    if (layoutParams3.width == -2) {
                        layoutParams3 = null;
                    }
                    if (layoutParams3 != null) {
                        layoutParams3.width = -2;
                        linearLayout.setLayoutParams(layoutParams3);
                    }
                }
            }
            i2 = 8;
        } else {
            i2 = 8;
            linearLayout.setVisibility(8);
        }
        boolean z2 = model.E;
        boolean z3 = model.F;
        if (z2 || z3) {
            dlsTextView3.setBackgroundResource(z2 ? in.swiggy.android.mxn_common.b.im_ck_rx_tag_bg : in.swiggy.android.mxn_common.b.im_ck_kyc_tag_bg);
            String string2 = dlsTextView3.getContext().getString(z2 ? in.swiggy.android.widget_instamart_item.g.im_ck_rx_tag_text : in.swiggy.android.widget_instamart_item.g.im_ck_kyc_tag_text);
            TextStyleV2 textStyleV6 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
            TextColor textColor4 = z2 ? TextColor.COLOR_PHARMA_GREEN : TextColor.COLOR_WARNING;
            if (string2 == null || string2.length() == 0 || textStyleV6 == null) {
                i3 = 0;
                if (dlsTextView3.getVisibility() == 0) {
                    i4 = 8;
                    dlsTextView3.setVisibility(8);
                }
            } else {
                if (dlsTextView3.getVisibility() == 0) {
                    i3 = 0;
                } else {
                    i3 = 0;
                    dlsTextView3.setVisibility(0);
                }
                CharSequence text4 = dlsTextView3.getText();
                if (!Intrinsics.e(text4 != null ? text4.toString() : null, string2)) {
                    dlsTextView3.setText(string2);
                }
                dlsTextView3.setTextStyleV2(textStyleV6);
                if (textColor4 != null) {
                    dlsTextView3.setTextColor(textColor4);
                }
            }
            i4 = 8;
        } else {
            dlsTextView3.setVisibility(i2);
            i4 = i2;
            i3 = 0;
        }
        in.swiggy.dls.im.componentkit.items.y0 y0Var = model.w;
        in.swiggy.dls.im.componentkit.items.productRating.b bVar = model.S;
        setSlaTag(y0Var);
        setProductRatingTag(bVar);
        rVar.u.setVisibility((y0Var == null || bVar == null) ? i4 : i3);
        boolean z4 = model.f83923m;
        String str5 = model.I;
        float f2 = z4 ? 1.0f : 0.5f;
        Iterator it = new androidx.core.view.a1(this).iterator();
        while (true) {
            androidx.core.view.b1 b1Var2 = (androidx.core.view.b1) it;
            if (!b1Var2.hasNext()) {
                break;
            }
            View view = (View) b1Var2.next();
            if (view.getId() != ((DlsTextView) hVar2.b).getId()) {
                view.setAlpha(f2);
            }
        }
        in.swiggy.android.instamart.utils.b.h(rVar.w, str5, eVar != null ? eVar.f83806d : null, null);
        String str6 = model.h0;
        int i6 = (str6 == null || StringsKt.T(str6)) ? 1 : i3;
        dlsTextView2.setVisibility(i6 == 0 ? i3 : i4);
        AppCompatImageView appCompatImageView2 = rVar.f79199l;
        if (i6 != 0) {
            i3 = i4;
        }
        appCompatImageView2.setVisibility(i3);
        in.swiggy.android.instamart.utils.b.h(dlsTextView2, str6, eVar != null ? eVar.f83815m : null, null);
        s0.i(hVar2, model.l0);
    }

    public final void setDiscount(List<in.swiggy.dls.im.componentkit.items.o> flipTextData) {
        List<in.swiggy.dls.im.componentkit.items.o> list = flipTextData;
        in.swiggy.android.widget_instamart_item.databinding.r rVar = this.f73767c;
        if (list != null && !list.isEmpty()) {
            List<in.swiggy.dls.im.componentkit.items.o> list2 = flipTextData;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (((in.swiggy.dls.im.componentkit.items.o) it.next()).f83925c == null) {
                    }
                }
            }
            OfferFlippingView offerFlippingView = rVar.f79194g;
            OfferFlippingView offerFlippingView2 = rVar.f79194g;
            offerFlippingView.setVisibility(0);
            if (flipTextData.size() == 1) {
                in.swiggy.dls.im.componentkit.items.o oVar = flipTextData.get(0);
                offerFlippingView2.setData(new in.swiggy.dls.im.componentkit.items.n(oVar.f83924a, oVar.b, null, oVar.f83925c, null, null, null, null, null, 1780));
                return;
            } else {
                if (flipTextData.size() == 2) {
                    in.swiggy.dls.im.componentkit.items.o oVar2 = flipTextData.get(0);
                    in.swiggy.dls.im.componentkit.items.o oVar3 = flipTextData.get(1);
                    offerFlippingView2.setData(new in.swiggy.dls.im.componentkit.items.n(oVar2.f83924a, oVar2.b, null, null, oVar3.f83924a, oVar3.b, oVar3.f83925c, null, null, 1612));
                    return;
                }
                return;
            }
        }
        rVar.f79194g.setVisibility(8);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.n0 m317getDataModel() {
        return this.b;
    }

    public /* synthetic */ DescriptionContainerV4View(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
