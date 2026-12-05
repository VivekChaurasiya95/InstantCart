package in.swiggy.android.dodineoutwidgets.databinding;

import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.DineoutMediaContainerView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class q extends androidx.databinding.z {
    public static final /* synthetic */ int J = 0;
    public final LinearLayout A;
    public final LinearLayout B;
    public final DineoutMediaContainerView C;
    public final LinearLayout D;
    public final LinearLayout E;
    public final DlsTextView F;
    public final LinearLayout G;
    public final DlsTextView H;
    public in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.o I;
    public final MaterialCardView w;
    public final MaterialCardView x;
    public final View y;
    public final ShapeableImageView z;

    public q(androidx.databinding.g gVar, View view, MaterialCardView materialCardView, MaterialCardView materialCardView2, View view2, ShapeableImageView shapeableImageView, LinearLayout linearLayout, LinearLayout linearLayout2, DineoutMediaContainerView dineoutMediaContainerView, LinearLayout linearLayout3, LinearLayout linearLayout4, DlsTextView dlsTextView, LinearLayout linearLayout5, DlsTextView dlsTextView2) {
        super(1, view, gVar);
        this.w = materialCardView;
        this.x = materialCardView2;
        this.y = view2;
        this.z = shapeableImageView;
        this.A = linearLayout;
        this.B = linearLayout2;
        this.C = dineoutMediaContainerView;
        this.D = linearLayout3;
        this.E = linearLayout4;
        this.F = dlsTextView;
        this.G = linearLayout5;
        this.H = dlsTextView2;
    }

    public abstract void Z(in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.o oVar);
}
