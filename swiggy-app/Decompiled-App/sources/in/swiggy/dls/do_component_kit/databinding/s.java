package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.view.SemiCircleBackgroundView;
import in.swiggy.dls.do_component_kit.expirytimer.ui.ExpiryTimerView;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends androidx.databinding.z {
    public static final SparseIntArray U;
    public final SemiCircleBackgroundView A;
    public final ImageCard B;
    public final FrameLayout C;
    public final View D;
    public final LinearLayout E;
    public final AppCompatImageView F;
    public final DlsTextView G;
    public final ExpiryTimerView H;
    public final ConstraintLayout I;
    public final DlsTextView J;
    public final ShapeableImageView K;
    public final DlsTextView L;
    public final DlsTextView M;
    public final LinearLayout N;
    public final AppCompatImageView O;
    public final DlsTextView P;
    public final DlsStrikethroughTextView Q;
    public final DlsTextView R;
    public final DlsTextView S;
    public long T;
    public final LinearLayout w;
    public final LinearLayout x;
    public final AppCompatImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        U = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.card_view, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.image_card_container, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.hero_image, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.category_icon_container, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.category_icon, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.expiry_timer, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.badge_container, 7);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.badge_icon, 8);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.badge_text, 9);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.title_container, 10);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.title, 11);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_heading, 12);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.subtext, 13);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.content_divider, 14);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.footer_layout, 15);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.active_footer, 16);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.price_layout, 17);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.strike_price_text, 18);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.dine_cash_price_container, 19);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.dine_cash_price_icon, 20);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.dine_cash_price_text, 21);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.insufficient_balance_text, 22);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.get_button, 23);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.status_footer, 24);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.status_icon, 25);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.status_text, 26);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 27, null, U);
        LinearLayout linearLayout = (LinearLayout) objArrX[16];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[7];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[8];
        DlsTextView dlsTextView = (DlsTextView) objArrX[9];
        SemiCircleBackgroundView semiCircleBackgroundView = (SemiCircleBackgroundView) objArrX[1];
        ImageCard imageCard = (ImageCard) objArrX[5];
        FrameLayout frameLayout = (FrameLayout) objArrX[4];
        View view2 = (View) objArrX[14];
        LinearLayout linearLayout3 = (LinearLayout) objArrX[19];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[20];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[21];
        ExpiryTimerView expiryTimerView = (ExpiryTimerView) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[15];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[23];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[3];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[22];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[12];
        LinearLayout linearLayout4 = (LinearLayout) objArrX[24];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[25];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[26];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[18];
        DlsTextView dlsTextView7 = (DlsTextView) objArrX[13];
        DlsTextView dlsTextView8 = (DlsTextView) objArrX[11];
        this.w = linearLayout;
        this.x = linearLayout2;
        this.y = appCompatImageView;
        this.z = dlsTextView;
        this.A = semiCircleBackgroundView;
        this.B = imageCard;
        this.C = frameLayout;
        this.D = view2;
        this.E = linearLayout3;
        this.F = appCompatImageView2;
        this.G = dlsTextView2;
        this.H = expiryTimerView;
        this.I = constraintLayout;
        this.J = dlsTextView3;
        this.K = shapeableImageView;
        this.L = dlsTextView4;
        this.M = dlsTextView5;
        this.N = linearLayout4;
        this.O = appCompatImageView3;
        this.P = dlsTextView6;
        this.Q = dlsStrikethroughTextView;
        this.R = dlsTextView7;
        this.S = dlsTextView8;
        this.T = -1L;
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
            this.T = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.T != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.T = 1L;
        }
        C();
    }
}
