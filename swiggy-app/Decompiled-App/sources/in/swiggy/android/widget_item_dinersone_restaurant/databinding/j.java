package in.swiggy.android.widget_item_dinersone_restaurant.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget_item_dinersone_restaurant.w;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends z {
    public static final SparseIntArray F;
    public final NormalButton A;
    public final DlsTextView B;
    public final ShapeableImageView C;
    public final DlsTextView D;
    public long E;
    public final View w;
    public final RestaurantRatingComponent x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(w.rx_image, 2);
        sparseIntArray.put(w.guideline, 3);
        sparseIntArray.put(w.rx_title, 4);
        sparseIntArray.put(w.list_item_rating_layout, 5);
        sparseIntArray.put(w.list_item_restaurant_ratings, 6);
        sparseIntArray.put(w.dot, 7);
        sparseIntArray.put(w.rx_cuisine, 8);
        sparseIntArray.put(w.offer_title, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 10, null, F);
        View view2 = (View) objArrX[7];
        RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[9];
        NormalButton normalButton = (NormalButton) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[2];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[4];
        this.w = view2;
        this.x = restaurantRatingComponent;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = normalButton;
        this.B = dlsTextView3;
        this.C = shapeableImageView;
        this.D = dlsTextView4;
        this.E = -1L;
        normalButton.setTag(null);
        constraintLayout.setTag(null);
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
        long j2;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        if ((j2 & 1) != 0) {
            this.A.setButtonSize(NormalButtonSize.Small);
            this.A.setButtonType(ButtonType.Primary);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 1L;
        }
        C();
    }
}
