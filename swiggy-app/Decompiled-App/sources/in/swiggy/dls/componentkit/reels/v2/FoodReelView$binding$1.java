package in.swiggy.dls.componentkit.reels.v2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.ui.PlayerView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.r;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class FoodReelView$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, r> {
    public static final FoodReelView$binding$1 b = new FoodReelView$binding$1(2, r.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkFoodReelViewBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_food_reel_view, viewGroup);
        int i2 = g.addItemButton;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
        if (addItemButtonV2 != null) {
            i2 = g.aiVideoTag;
            ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
            if (imageView != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = g.bottomDivider))) != null) {
                i2 = g.deliveryTime;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = g.divider))) != null) {
                    i2 = g.finalPrice;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView2 != null) {
                        i2 = g.muteIcon;
                        DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                        if (dlsIcon != null) {
                            i2 = g.name;
                            DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (dlsTextView3 != null) {
                                i2 = g.offerImage;
                                ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (imageView2 != null) {
                                    i2 = g.offer_view;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (constraintLayout != null) {
                                        i2 = g.player_view;
                                        PlayerView playerView = (PlayerView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (playerView != null) {
                                            i2 = g.price;
                                            DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (dlsTextView4 != null) {
                                                i2 = g.priceRow;
                                                if (((LinearLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                                    i2 = g.ratingCount;
                                                    DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (dlsTextView5 != null) {
                                                        i2 = g.ratingIcon;
                                                        if (((ImageView) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                                            i2 = g.shareIcon;
                                                            DlsIcon dlsIcon2 = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (dlsIcon2 != null) {
                                                                i2 = g.subDetailsRow;
                                                                if (((LinearLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                                                    i2 = g.subheading;
                                                                    DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (dlsTextView6 != null) {
                                                                        i2 = g.thumbnailView;
                                                                        ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                                                                        if (imageCard != null) {
                                                                            i2 = g.txtOffer;
                                                                            DlsTextView dlsTextView7 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                            if (dlsTextView7 != null) {
                                                                                return new r(viewGroup, addItemButtonV2, imageView, viewU, dlsTextView, viewU2, dlsTextView2, dlsIcon, dlsTextView3, imageView2, constraintLayout, playerView, dlsTextView4, dlsTextView5, dlsIcon2, dlsTextView6, imageCard, dlsTextView7);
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
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
