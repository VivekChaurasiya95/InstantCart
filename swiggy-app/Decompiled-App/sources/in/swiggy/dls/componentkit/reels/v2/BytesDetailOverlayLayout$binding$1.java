package in.swiggy.dls.componentkit.reels.v2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.d;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class BytesDetailOverlayLayout$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, d> {
    public static final BytesDetailOverlayLayout$binding$1 b = new BytesDetailOverlayLayout$binding$1(2, d.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkBytesDetailOverlayLayoutBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_bytes_detail_overlay_layout, viewGroup);
        int i2 = g.addItemButton;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
        if (addItemButtonV2 != null) {
            i2 = g.aiVideoTag;
            ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
            if (imageView != null) {
                i2 = g.deliveryTime;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = g.divider))) != null) {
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
                                    if (((ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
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
                                                                        return new d(viewGroup, addItemButtonV2, imageView, dlsTextView, viewU, dlsTextView2, dlsIcon, dlsTextView3, imageView2, dlsTextView4, dlsTextView5, dlsTextView6, imageCard, dlsTextView7);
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
