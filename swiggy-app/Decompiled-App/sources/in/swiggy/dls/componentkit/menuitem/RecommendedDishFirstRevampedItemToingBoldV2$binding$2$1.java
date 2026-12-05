package in.swiggy.dls.componentkit.menuitem;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.r0;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class RecommendedDishFirstRevampedItemToingBoldV2$binding$2$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, r0> {
    public static final RecommendedDishFirstRevampedItemToingBoldV2$binding$2$1 b = new RecommendedDishFirstRevampedItemToingBoldV2$binding$2$1(2, r0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkLayoutRecommendedDishFirstRevampedItemToingBoldV2Binding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.componentkit.i.dls_ck_layout_recommended_dish_first_revamped_item_toing_bold_v2, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.add_item_button_toing_layout;
        View viewU = com.facebook.appevents.c.u(viewGroup, i2);
        if (viewU != null) {
            in.swiggy.dls.componentkit.databinding.b bVarA = in.swiggy.dls.componentkit.databinding.b.a(viewU);
            i2 = in.swiggy.dls.componentkit.g.barrier_price_cluster_bottom;
            if (((Barrier) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                i2 = in.swiggy.dls.componentkit.g.horizontal_item_price_colored;
                MaterialTextView materialTextView = (MaterialTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (materialTextView != null) {
                    i2 = in.swiggy.dls.componentkit.g.image_card;
                    ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                    if (imageCard != null) {
                        i2 = in.swiggy.dls.componentkit.g.layout_image_card;
                        if (((FrameLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                            i2 = in.swiggy.dls.componentkit.g.offer_subtitle;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (appCompatTextView != null) {
                                i2 = in.swiggy.dls.componentkit.g.offer_title;
                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (appCompatTextView2 != null) {
                                    i2 = in.swiggy.dls.componentkit.g.price_comparison_comms_stub;
                                    ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (viewStub != null) {
                                        i2 = in.swiggy.dls.componentkit.g.price_text;
                                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (dlsTextView != null) {
                                            i2 = in.swiggy.dls.componentkit.g.rating_background;
                                            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (appCompatImageView != null) {
                                                i2 = in.swiggy.dls.componentkit.g.rating_card_container_parent;
                                                MenuItemRating menuItemRating = (MenuItemRating) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (menuItemRating != null) {
                                                    i2 = in.swiggy.dls.componentkit.g.restaurant_name;
                                                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (dlsTextView2 != null) {
                                                        i2 = in.swiggy.dls.componentkit.g.strike_price_text_v2;
                                                        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (dlsStrikethroughTextView != null) {
                                                            i2 = in.swiggy.dls.componentkit.g.tag_icon;
                                                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (appCompatImageView2 != null) {
                                                                i2 = in.swiggy.dls.componentkit.g.title;
                                                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (dlsTextView3 != null) {
                                                                    i2 = in.swiggy.dls.componentkit.g.unavailable_item_button_view_stub;
                                                                    ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (viewStub2 != null) {
                                                                        return new r0(viewGroup, bVarA, materialTextView, imageCard, appCompatTextView, appCompatTextView2, viewStub, dlsTextView, appCompatImageView, menuItemRating, dlsTextView2, dlsStrikethroughTextView, appCompatImageView2, dlsTextView3, viewStub2);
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
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
