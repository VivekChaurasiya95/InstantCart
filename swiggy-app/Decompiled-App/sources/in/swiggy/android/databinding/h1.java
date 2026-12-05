package in.swiggy.android.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h1 extends androidx.databinding.z {
    public static final /* synthetic */ int z = 0;
    public final AppCompatImageView w;
    public final MaterialCardView x;
    public final DlsTextView y;

    public h1(androidx.databinding.g gVar, View view, AppCompatImageView appCompatImageView, MaterialCardView materialCardView, DlsTextView dlsTextView) {
        super(0, view, gVar);
        this.w = appCompatImageView;
        this.x = materialCardView;
        this.y = dlsTextView;
    }
}
