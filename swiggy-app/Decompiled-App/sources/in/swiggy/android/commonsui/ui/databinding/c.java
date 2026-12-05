package in.swiggy.android.commonsui.ui.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends z {
    public final DlsTextView A;
    public final DlsTextView B;
    public final View w;
    public final CardView x;
    public final ImageView y;
    public final LinearLayout z;

    public c(androidx.databinding.g gVar, View view, View view2, CardView cardView, ImageView imageView, LinearLayout linearLayout, DlsTextView dlsTextView, DlsTextView dlsTextView2) {
        super(0, view, gVar);
        this.w = view2;
        this.x = cardView;
        this.y = imageView;
        this.z = linearLayout;
        this.A = dlsTextView;
        this.B = dlsTextView2;
    }
}
