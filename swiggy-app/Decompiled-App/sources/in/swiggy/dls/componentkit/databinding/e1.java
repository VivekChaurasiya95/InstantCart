package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.view.dietindicator.VegClassifierImageView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e1 extends androidx.databinding.z {
    public static final /* synthetic */ int z = 0;
    public final DlsTextView w;
    public final LinearLayout x;
    public final VegClassifierImageView y;

    public e1(androidx.databinding.g gVar, View view, DlsTextView dlsTextView, LinearLayout linearLayout, VegClassifierImageView vegClassifierImageView) {
        super(0, view, gVar);
        this.w = dlsTextView;
        this.x = linearLayout;
        this.y = vegClassifierImageView;
    }
}
