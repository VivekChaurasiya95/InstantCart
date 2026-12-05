package in.swiggy.android.widget.instamart.item.component.ymal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.appevents.c;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.d;
import in.swiggy.dls.im.componentkit.databinding.p;
import in.swiggy.dls.im.componentkit.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class MultiCategoryYmallDynamicItemComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, p> {
    public static final MultiCategoryYmallDynamicItemComponent$binding$1 b = new MultiCategoryYmallDynamicItemComponent$binding$1(2, p.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/im/componentkit/databinding/ImCkYmalDynamicCollectionItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(e.im_ck_ymal_dynamic_collection_item, viewGroup);
        int i2 = d.background_image;
        ShapeableImageView shapeableImageView = (ShapeableImageView) c.u(viewGroup, i2);
        if (shapeableImageView != null) {
            i2 = d.card_container;
            CardView cardView = (CardView) c.u(viewGroup, i2);
            if (cardView != null) {
                i2 = d.image_card_primary;
                ImageCard imageCard = (ImageCard) c.u(viewGroup, i2);
                if (imageCard != null) {
                    i2 = d.image_card_primary_frame;
                    FrameLayout frameLayout = (FrameLayout) c.u(viewGroup, i2);
                    if (frameLayout != null && (viewU = c.u(viewGroup, (i2 = d.image_card_primary_gradient))) != null) {
                        i2 = d.image_card_secondary;
                        ImageCard imageCard2 = (ImageCard) c.u(viewGroup, i2);
                        if (imageCard2 != null) {
                            i2 = d.image_card_secondary_frame;
                            FrameLayout frameLayout2 = (FrameLayout) c.u(viewGroup, i2);
                            if (frameLayout2 != null && (viewU2 = c.u(viewGroup, (i2 = d.image_card_secondary_gradient))) != null) {
                                i2 = d.outer_background_image;
                                ShapeableImageView shapeableImageView2 = (ShapeableImageView) c.u(viewGroup, i2);
                                if (shapeableImageView2 != null) {
                                    i2 = d.primary_image_container;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) c.u(viewGroup, i2);
                                    if (constraintLayout != null) {
                                        i2 = d.secondary_image_container;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) c.u(viewGroup, i2);
                                        if (constraintLayout2 != null) {
                                            i2 = d.title;
                                            DlsTextView dlsTextView = (DlsTextView) c.u(viewGroup, i2);
                                            if (dlsTextView != null) {
                                                i2 = d.titleContainer;
                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) c.u(viewGroup, i2);
                                                if (constraintLayout3 != null) {
                                                    i2 = d.title_primary;
                                                    DlsTextView dlsTextView2 = (DlsTextView) c.u(viewGroup, i2);
                                                    if (dlsTextView2 != null) {
                                                        i2 = d.title_secondary;
                                                        DlsTextView dlsTextView3 = (DlsTextView) c.u(viewGroup, i2);
                                                        if (dlsTextView3 != null) {
                                                            return new p(viewGroup, shapeableImageView, cardView, imageCard, frameLayout, viewU, imageCard2, frameLayout2, viewU2, shapeableImageView2, constraintLayout, constraintLayout2, dlsTextView, constraintLayout3, dlsTextView2, dlsTextView3);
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
