package in.swiggy.android.widget_item_dinersone_restaurant.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget_item_dinersone_restaurant.w;
import in.swiggy.dls.common_component_kit.view.dotIndicator.CanvasDotIndicator;
import in.swiggy.dls.componentkit.highlights.ui.HighlightsComponentV2;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import in.swiggy.dls.componentkit.view.dietindicator.VegClassifierImageView;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends z {
    public static final SparseIntArray T;
    public final VegClassifierImageView A;
    public final View B;
    public final LinearLayout C;
    public final LinearLayout D;
    public final HighlightsComponentV2 E;
    public final AutoScrollRecyclerView F;
    public final RestaurantRatingComponent G;
    public final DlsTextView H;
    public final DlsTextView I;
    public final DlsTextView J;
    public final DlsTextView K;
    public final AppCompatImageView L;
    public final ConstraintLayout M;
    public final LinearLayout N;
    public final CardContainer O;
    public final ConstraintLayout P;
    public final CanvasDotIndicator Q;
    public final DLSLottieAnimationView R;
    public long S;
    public final MaterialTextView w;
    public final View x;
    public final ExoPlayerCustomVideoView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(w.root_container, 1);
        sparseIntArray.put(w.media_container, 2);
        sparseIntArray.put(w.infinite_recycler_view, 3);
        sparseIntArray.put(w.customVideoView, 4);
        sparseIntArray.put(w.bottom_arc, 5);
        sparseIntArray.put(w.rx_dots, 6);
        sparseIntArray.put(w.default_image, 7);
        sparseIntArray.put(w.ribbon_container, 8);
        sparseIntArray.put(w.list_item_ribbon_strip, 9);
        sparseIntArray.put(w.ad_tv, 10);
        sparseIntArray.put(w.vertical_list_fav_icon, 11);
        sparseIntArray.put(w.list_item_restaurant_name, 12);
        sparseIntArray.put(w.list_item_rating_layout, 13);
        sparseIntArray.put(w.list_item_restaurant_ratings, 14);
        sparseIntArray.put(w.list_item_restaurant_outlet_and_distance, 15);
        sparseIntArray.put(w.dietary_icon, 16);
        sparseIntArray.put(w.list_item_restaurant_cuisines1, 17);
        sparseIntArray.put(w.highlight_component, 18);
        sparseIntArray.put(w.divider_line, 19);
        sparseIntArray.put(w.dls_ck_restaurant__parent_offers_layout, 20);
        sparseIntArray.put(w.dls_ck_restaurant_offers_layout, 21);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 22, null, T);
        MaterialTextView materialTextView = (MaterialTextView) objArrX[10];
        View view2 = (View) objArrX[5];
        ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) objArrX[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[7];
        VegClassifierImageView vegClassifierImageView = (VegClassifierImageView) objArrX[16];
        View view3 = (View) objArrX[19];
        LinearLayout linearLayout = (LinearLayout) objArrX[21];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[20];
        HighlightsComponentV2 highlightsComponentV2 = (HighlightsComponentV2) objArrX[18];
        AutoScrollRecyclerView autoScrollRecyclerView = (AutoScrollRecyclerView) objArrX[3];
        RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) objArrX[13];
        DlsTextView dlsTextView = (DlsTextView) objArrX[17];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[12];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[15];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[14];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        LinearLayout linearLayout3 = (LinearLayout) objArrX[8];
        CardContainer cardContainer = (CardContainer) objArrX[1];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        CanvasDotIndicator canvasDotIndicator = (CanvasDotIndicator) objArrX[6];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[11];
        this.w = materialTextView;
        this.x = view2;
        this.y = exoPlayerCustomVideoView;
        this.z = appCompatImageView;
        this.A = vegClassifierImageView;
        this.B = view3;
        this.C = linearLayout;
        this.D = linearLayout2;
        this.E = highlightsComponentV2;
        this.F = autoScrollRecyclerView;
        this.G = restaurantRatingComponent;
        this.H = dlsTextView;
        this.I = dlsTextView2;
        this.J = dlsTextView3;
        this.K = dlsTextView4;
        this.L = appCompatImageView2;
        this.M = constraintLayout;
        this.N = linearLayout3;
        this.O = cardContainer;
        this.P = constraintLayout2;
        this.Q = canvasDotIndicator;
        this.R = dLSLottieAnimationView;
        this.S = -1L;
        constraintLayout2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.S = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.S != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.S = 1L;
        }
        C();
    }
}
