package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.camera2.internal.f2;
import androidx.constraintlayout.widget.Barrier;
import com.airbnb.lottie.LottieAnimationView;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.widget.instamart.item.component.carousel.ListingMediaPagerView;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/ThemedOpenItemV4ComponentPriceFirst;", "Lin/swiggy/android/widget/instamart/item/component/BaseOpenItemV4ComponentPriceFirst;", "Lin/swiggy/android/widget_instamart_item/databinding/a0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/im/componentkit/items/l;", ComposeSessionReplayConstants.CSS.STYLE, "", "setFestiveItemStyle", "(Lin/swiggy/dls/im/componentkit/items/l;)V", "Lin/swiggy/android/dls/addbutton/g;", "addButtonDataModel", "setAddButton", "(Lin/swiggy/android/dls/addbutton/g;)V", "Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "getAddToCart", "()Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "addToCart", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ThemedOpenItemV4ComponentPriceFirst extends BaseOpenItemV4ComponentPriceFirst<in.swiggy.android.widget_instamart_item.databinding.a0> {
    public static final /* synthetic */ int B = 0;
    public a1 A;
    public in.swiggy.dls.im.componentkit.items.l y;
    public f2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemedOpenItemV4ComponentPriceFirst(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    public final void H(in.swiggy.android.dls.addbutton.g gVar) {
        in.swiggy.dls.im.componentkit.items.l lVar = this.y;
        AddItemButtonV2 addToCart = getAddToCart();
        addToCart.getClass();
        FestiveAddButtonV2 festiveAddButtonV2 = (FestiveAddButtonV2) addToCart;
        if (lVar != null) {
            festiveAddButtonV2.E(gVar, lVar.f83885e, lVar.f83886f, lVar.f83887g, lVar.f83888h, lVar.f83889i, lVar.f83891k, lVar.f83892l);
        } else {
            festiveAddButtonV2.setDataModel(gVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.widget.instamart.item.component.BaseOpenItemV4ComponentPriceFirst
    @NotNull
    public AddItemButtonV2 getAddToCart() {
        return ((in.swiggy.android.widget_instamart_item.databinding.a0) getBinding()).b;
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final androidx.viewbinding.a r() {
        View.inflate(getContext(), in.swiggy.android.widget_instamart_item.f.im_ck_themed_open_item_v4_price_first, this);
        int i2 = in.swiggy.android.widget_instamart_item.e.add_to_cart;
        FestiveAddButtonV2 festiveAddButtonV2 = (FestiveAddButtonV2) com.facebook.appevents.c.u(this, i2);
        if (festiveAddButtonV2 != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.background_image;
            SwiggyImageView swiggyImageView = (SwiggyImageView) com.facebook.appevents.c.u(this, i2);
            if (swiggyImageView != null) {
                return new in.swiggy.android.widget_instamart_item.databinding.a0(this, festiveAddButtonV2, swiggyImageView);
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseOpenItemV4ComponentPriceFirst
    public void setAddButton(@NotNull in.swiggy.android.dls.addbutton.g addButtonDataModel) {
        addButtonDataModel.getClass();
        in.swiggy.dls.im.componentkit.items.n0 n0VarM315getDataModel = m315getDataModel();
        if (n0VarM315getDataModel == null || !n0VarM315getDataModel.f83923m) {
            getAddToCart().setVisibility(8);
        } else {
            getAddToCart().setVisibility(0);
            H(addButtonDataModel);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009b  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d8  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setFestiveItemStyle(in.swiggy.dls.im.componentkit.items.l style) {
        float dimension;
        in.swiggy.dls.im.componentkit.items.n0 n0VarM315getDataModel;
        int width;
        int i2;
        Integer numValueOf;
        this.y = style;
        f2 f2Var = this.z;
        if (f2Var == null) {
            Intrinsics.l("themedDescriptionBinder");
            throw null;
        }
        if (!Intrinsics.e((in.swiggy.dls.im.componentkit.items.l) f2Var.f1069d, style)) {
            f2Var.f1069d = style;
            in.swiggy.dls.im.componentkit.items.n0 n0Var = (in.swiggy.dls.im.componentkit.items.n0) f2Var.f1068c;
            if (n0Var != null) {
                f2Var.c(n0Var);
            }
        }
        a1 a1Var = this.A;
        if (a1Var == null) {
            Intrinsics.l("themedImageBinder");
            throw null;
        }
        Context context = a1Var.f73877a;
        if (style != null) {
            Float f2 = style.n;
            dimension = (f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) * context.getResources().getDisplayMetrics().density;
        } else {
            dimension = context.getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
        }
        if (a1Var.p != dimension) {
            a1Var.p = dimension;
            ((ListingMediaPagerView) a1Var.b.f79030g).invalidateOutline();
            View view = a1Var.o;
            if (view != null) {
                view.invalidateOutline();
            }
            LottieAnimationView lottieAnimationView = a1Var.f73888m;
            if (lottieAnimationView != null) {
                lottieAnimationView.invalidateOutline();
            }
        }
        in.swiggy.dls.im.componentkit.items.l lVar = this.y;
        in.swiggy.android.dls.imageloading.e eVar = lVar != null ? lVar.f83890j : null;
        SwiggyImageView swiggyImageView = ((in.swiggy.android.widget_instamart_item.databinding.a0) getBinding()).f79024c;
        if (eVar != null) {
            String str = eVar.f45173a;
            if (StringsKt.T(str)) {
                swiggyImageView.setVisibility(8);
                swiggyImageView.setImageDrawable(null);
            } else {
                swiggyImageView.setVisibility(0);
                in.swiggy.android.dls.imageloading.h hVar = eVar.b;
                in.swiggy.dls.im.componentkit.items.l lVar2 = this.y;
                if (lVar2 != null) {
                    Integer num = lVar2.s;
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    if (num != null) {
                        width = num.intValue();
                    } else {
                        n0VarM315getDataModel = m315getDataModel();
                        if (n0VarM315getDataModel != null) {
                            i2 = n0VarM315getDataModel.o;
                            numValueOf = Integer.valueOf(i2);
                            if (i2 <= 0) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                width = numValueOf.intValue();
                            } else {
                                width = ((in.swiggy.android.widget_instamart_item.databinding.a0) getBinding()).f79024c.getWidth();
                            }
                        } else {
                            width = ((in.swiggy.android.widget_instamart_item.databinding.a0) getBinding()).f79024c.getWidth();
                        }
                    }
                } else {
                    n0VarM315getDataModel = m315getDataModel();
                    if (n0VarM315getDataModel != null) {
                        i2 = n0VarM315getDataModel.o;
                        numValueOf = Integer.valueOf(i2);
                        if (i2 <= 0) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            width = numValueOf.intValue();
                        } else {
                            width = ((in.swiggy.android.widget_instamart_item.databinding.a0) getBinding()).f79024c.getWidth();
                        }
                    } else {
                        width = ((in.swiggy.android.widget_instamart_item.databinding.a0) getBinding()).f79024c.getWidth();
                    }
                }
                in.swiggy.dls.im.componentkit.items.n0 n0VarM315getDataModel2 = m315getDataModel();
                eVar.f45174c.a(hVar.a(str, -1, width, n0VarM315getDataModel2 != null ? n0VarM315getDataModel2.b : null), swiggyImageView, new in.swiggy.android.mxn_common.helpers.b(22));
            }
        } else {
            swiggyImageView.setVisibility(8);
            swiggyImageView.setImageDrawable(null);
        }
        in.swiggy.dls.im.componentkit.items.n0 n0VarM315getDataModel3 = m315getDataModel();
        if (n0VarM315getDataModel3 == null || !n0VarM315getDataModel3.f83923m) {
            return;
        }
        H(n0VarM315getDataModel3.r);
    }

    @Override // in.swiggy.android.widget.instamart.item.component.BaseItemV4Component
    public final void t(androidx.viewbinding.a aVar) {
        ((in.swiggy.android.widget_instamart_item.databinding.a0) aVar).getClass();
        setClipChildren(false);
        Context context = getContext();
        context.getClass();
        int i2 = in.swiggy.android.widget_instamart_item.e.actual_price;
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
        if (dlsStrikethroughTextView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.actual_price_v2;
            DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
            if (dlsStrikethroughTextView2 != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.description_top_anchor;
                Space space = (Space) com.facebook.appevents.c.u(this, i2);
                if (space != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.flip_container;
                    OfferFlippingView offerFlippingView = (OfferFlippingView) com.facebook.appevents.c.u(this, i2);
                    if (offerFlippingView != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.item_description;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                        if (dlsTextView != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.max_saver_tag;
                            MaxSaverPriceV2 maxSaverPriceV2 = (MaxSaverPriceV2) com.facebook.appevents.c.u(this, i2);
                            if (maxSaverPriceV2 != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.max_saver_tag_bottom_spacer;
                                Space space2 = (Space) com.facebook.appevents.c.u(this, i2);
                                if (space2 != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.prices_bottom_barrier;
                                    Barrier barrier = (Barrier) com.facebook.appevents.c.u(this, i2);
                                    if (barrier != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.prices_end_barrier;
                                        Barrier barrier2 = (Barrier) com.facebook.appevents.c.u(this, i2);
                                        if (barrier2 != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.selling_price;
                                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                            if (dlsTextView2 != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.tags_bottom_barrier;
                                                Barrier barrier3 = (Barrier) com.facebook.appevents.c.u(this, i2);
                                                if (barrier3 != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.variant_quantity_tags;
                                                    SwiggyFlowView swiggyFlowView = (SwiggyFlowView) com.facebook.appevents.c.u(this, i2);
                                                    if (swiggyFlowView != null) {
                                                        i2 = in.swiggy.android.widget_instamart_item.e.variation_tags_flow;
                                                        SwiggyFlowView swiggyFlowView2 = (SwiggyFlowView) com.facebook.appevents.c.u(this, i2);
                                                        if (swiggyFlowView2 != null) {
                                                            i2 = in.swiggy.android.widget_instamart_item.e.view_similar_container;
                                                            ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(this, i2);
                                                            if (viewStub != null) {
                                                                in.swiggy.android.widget_instamart_item.databinding.z zVar = new in.swiggy.android.widget_instamart_item.databinding.z(this, dlsStrikethroughTextView, dlsStrikethroughTextView2, space, offerFlippingView, dlsTextView, maxSaverPriceV2, space2, barrier, barrier2, dlsTextView2, barrier3, swiggyFlowView, swiggyFlowView2, viewStub);
                                                                context.getClass();
                                                                f2 f2Var = new f2();
                                                                f2Var.f1067a = context;
                                                                f2Var.b = zVar;
                                                                f2Var.f1070e = LazyKt.lazy(new in.swiggy.android.view.filtergroup.s(f2Var, 29));
                                                                this.z = f2Var;
                                                                setDescriptionBinder$widget_instamart_item(f2Var);
                                                                Context context2 = getContext();
                                                                context2.getClass();
                                                                int i3 = in.swiggy.android.widget_instamart_item.e.badge_icon;
                                                                AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i3);
                                                                if (appCompatImageView != null) {
                                                                    i3 = in.swiggy.android.widget_instamart_item.e.dot_indicator_and_type_classifier_spacer;
                                                                    if (((Space) com.facebook.appevents.c.u(this, i3)) != null) {
                                                                        i3 = in.swiggy.android.widget_instamart_item.e.dot_indicator_barrier;
                                                                        if (((Barrier) com.facebook.appevents.c.u(this, i3)) != null) {
                                                                            i3 = in.swiggy.android.widget_instamart_item.e.dot_indicator_start_anchor;
                                                                            if (((Space) com.facebook.appevents.c.u(this, i3)) != null) {
                                                                                i3 = in.swiggy.android.widget_instamart_item.e.media_dots;
                                                                                MediaDotsView mediaDotsView = (MediaDotsView) com.facebook.appevents.c.u(this, i3);
                                                                                if (mediaDotsView != null) {
                                                                                    i3 = in.swiggy.android.widget_instamart_item.e.media_recycler;
                                                                                    ListingMediaPagerView listingMediaPagerView = (ListingMediaPagerView) com.facebook.appevents.c.u(this, i3);
                                                                                    if (listingMediaPagerView != null) {
                                                                                        i3 = in.swiggy.android.widget_instamart_item.e.new_badge;
                                                                                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                                                                                        if (dlsTextView3 != null) {
                                                                                            i3 = in.swiggy.android.widget_instamart_item.e.sold_out_stamp_stub;
                                                                                            ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(this, i3);
                                                                                            if (viewStub2 != null) {
                                                                                                i3 = in.swiggy.android.widget_instamart_item.e.switch_item_lottie_stub;
                                                                                                ViewStub viewStub3 = (ViewStub) com.facebook.appevents.c.u(this, i3);
                                                                                                if (viewStub3 != null) {
                                                                                                    i3 = in.swiggy.android.widget_instamart_item.e.type_classifier_img;
                                                                                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(this, i3);
                                                                                                    if (appCompatImageView2 != null) {
                                                                                                        i3 = in.swiggy.android.widget_instamart_item.e.wishlist_icon;
                                                                                                        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(this, i3);
                                                                                                        if (dLSLottieAnimationView != null) {
                                                                                                            a1 a1Var = new a1(context2, new in.swiggy.android.widget_instamart_item.databinding.b0(this, appCompatImageView, mediaDotsView, listingMediaPagerView, dlsTextView3, viewStub2, viewStub3, appCompatImageView2, dLSLottieAnimationView));
                                                                                                            a1Var.f73886k = new in.swiggy.android.view.filtergroup.s(this, 28);
                                                                                                            this.A = a1Var;
                                                                                                            setImageBinder$widget_instamart_item(a1Var);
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
                                                                com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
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
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
    }
}
