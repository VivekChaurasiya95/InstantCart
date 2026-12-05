package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButtonV2;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.view.SemiCircleBackgroundView;
import in.swiggy.dls.do_component_kit.expirytimer.ui.ExpiryTimerView;

/* JADX INFO: loaded from: classes8.dex */
public final class q1 extends androidx.databinding.z {
    public static final SparseIntArray T;
    public final AppCompatImageView A;
    public final DlsTextView B;
    public final ConstraintLayout C;
    public final ImageCard D;
    public final FrameLayout E;
    public final SemiCircleBackgroundView F;
    public final AppCompatImageView G;
    public final DlsTextView H;
    public final DlsTextView I;
    public final View J;
    public final ExpiryTimerView K;
    public final ShapeableImageView L;
    public final DlsTextView M;
    public final AppCompatImageView N;
    public final DlsTextView O;
    public final UnavailableItemButtonV2 P;
    public final DlsStrikethroughTextView Q;
    public final FrameLayout R;
    public long S;
    public final DlsTextView w;
    public final AddItemButtonV2 x;
    public final FrameLayout y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.card_view, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.image_card_container, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.hero_image, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.brand_logo_container, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.brand_logo, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.expiryTimer, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.badge_container, 7);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.badge_icon, 8);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.badge_text, 9);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.title_container, 10);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.dietary_icon, 11);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.dish_item, 12);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.bottom_layout, 13);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.price_parent, 14);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.price_layout, 15);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.strike_price_text, 16);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.actual_price_text, 17);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.add_to_cart_parent, 18);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.add_to_cart_button, 19);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.sold_out_button, 20);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.divider, 21);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.restaurant_name, 22);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.distance, 23);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.rating, 24);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.rating_star, 25);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 26, null, T);
        DlsTextView dlsTextView = (DlsTextView) objArrX[17];
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) objArrX[19];
        FrameLayout frameLayout = (FrameLayout) objArrX[18];
        LinearLayout linearLayout = (LinearLayout) objArrX[7];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[8];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[13];
        ImageCard imageCard = (ImageCard) objArrX[5];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[4];
        SemiCircleBackgroundView semiCircleBackgroundView = (SemiCircleBackgroundView) objArrX[1];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[11];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[12];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[23];
        View view2 = (View) objArrX[21];
        ExpiryTimerView expiryTimerView = (ExpiryTimerView) objArrX[6];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[3];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[24];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[25];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[22];
        UnavailableItemButtonV2 unavailableItemButtonV2 = (UnavailableItemButtonV2) objArrX[20];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[16];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[10];
        this.w = dlsTextView;
        this.x = addItemButtonV2;
        this.y = frameLayout;
        this.z = linearLayout;
        this.A = appCompatImageView;
        this.B = dlsTextView2;
        this.C = constraintLayout;
        this.D = imageCard;
        this.E = frameLayout2;
        this.F = semiCircleBackgroundView;
        this.G = appCompatImageView2;
        this.H = dlsTextView3;
        this.I = dlsTextView4;
        this.J = view2;
        this.K = expiryTimerView;
        this.L = shapeableImageView;
        this.M = dlsTextView5;
        this.N = appCompatImageView3;
        this.O = dlsTextView6;
        this.P = unavailableItemButtonV2;
        this.Q = dlsStrikethroughTextView;
        this.R = frameLayout3;
        this.S = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
