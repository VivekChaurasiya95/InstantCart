package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import android.widget.RadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k extends androidx.databinding.z {
    public static final /* synthetic */ int F = 0;
    public final DlsTextView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final NormalButton D;
    public final DlsTextView E;
    public final DlsTextView w;
    public final View x;
    public final ConstraintLayout y;
    public final RadioButton z;

    public k(androidx.databinding.g gVar, View view, DlsTextView dlsTextView, View view2, ConstraintLayout constraintLayout, RadioButton radioButton, DlsTextView dlsTextView2, DlsTextView dlsTextView3, DlsTextView dlsTextView4, NormalButton normalButton, DlsTextView dlsTextView5) {
        super(0, view, gVar);
        this.w = dlsTextView;
        this.x = view2;
        this.y = constraintLayout;
        this.z = radioButton;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.C = dlsTextView4;
        this.D = normalButton;
        this.E = dlsTextView5;
    }
}
