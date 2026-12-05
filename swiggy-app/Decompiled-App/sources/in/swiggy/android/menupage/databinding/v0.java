package in.swiggy.android.menupage.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class v0 extends androidx.databinding.z {
    public static final /* synthetic */ int A = 0;
    public final ConstraintLayout w;
    public final DlsTextView x;
    public final DlsTextView y;
    public in.swiggy.android.feature.menuv2.viewmodel.d z;

    public v0(View view, ConstraintLayout constraintLayout, androidx.databinding.g gVar, DlsTextView dlsTextView, DlsTextView dlsTextView2) {
        super(9, view, gVar);
        this.w = constraintLayout;
        this.x = dlsTextView;
        this.y = dlsTextView2;
    }

    public abstract void Z(in.swiggy.android.feature.menuv2.viewmodel.d dVar);
}
