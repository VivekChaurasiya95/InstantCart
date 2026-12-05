package in.swiggy.android.widget_item_dinersone_restaurant.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget_item_dinersone_restaurant.t;
import in.swiggy.android.widget_item_dinersone_restaurant.w;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.ImageChicletCard;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends z {
    public static final SparseIntArray H;
    public final ImageChicletCard A;
    public final ConstraintLayout B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final DlsTextView E;
    public t F;
    public long G;
    public final View w;
    public final RestaurantRatingComponent x;
    public final DlsTextView y;
    public final NormalButton z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(w.rx_title, 3);
        sparseIntArray.put(w.list_item_rating_layout, 4);
        sparseIntArray.put(w.list_item_restaurant_ratings, 5);
        sparseIntArray.put(w.dot, 6);
        sparseIntArray.put(w.rx_distance, 7);
        sparseIntArray.put(w.rx_cuisine, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, null, H);
        View view2 = (View) objArrX[6];
        RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        NormalButton normalButton = (NormalButton) objArrX[2];
        ImageChicletCard imageChicletCard = (ImageChicletCard) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[3];
        this.w = view2;
        this.x = restaurantRatingComponent;
        this.y = dlsTextView;
        this.z = normalButton;
        this.A = imageChicletCard;
        this.B = constraintLayout;
        this.C = dlsTextView2;
        this.D = dlsTextView3;
        this.E = dlsTextView4;
        this.G = -1L;
        normalButton.setTag(null);
        imageChicletCard.setTag(null);
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((t) obj);
        return true;
    }

    public final void Z(t tVar) {
        this.F = tVar;
        synchronized (this) {
            this.G |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        t tVar = this.F;
        long j3 = 7 & j2;
        int i2 = 0;
        if (j3 != 0) {
            ObservableInt observableInt = tVar != null ? tVar.X : null;
            R(0, observableInt);
            if (observableInt != null) {
                i2 = observableInt.b;
            }
        }
        if ((j2 & 4) != 0) {
            this.z.setButtonSize(NormalButtonSize.Small);
            this.z.setButtonType(ButtonType.Secondary);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.l0(this.z, i2);
            com.facebook.appevents.c.k0(this.A, i2);
            com.facebook.appevents.c.l0(this.A, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 4L;
        }
        C();
    }
}
