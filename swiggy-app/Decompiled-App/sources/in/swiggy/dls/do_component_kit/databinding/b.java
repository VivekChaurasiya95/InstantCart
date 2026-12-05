package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b extends androidx.databinding.z {
    public static final /* synthetic */ int A = 0;
    public final CardContainer w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public final AppCompatImageView z;

    public b(androidx.databinding.g gVar, View view, CardContainer cardContainer, AppCompatImageView appCompatImageView, DlsTextView dlsTextView, AppCompatImageView appCompatImageView2) {
        super(0, view, gVar);
        this.w = cardContainer;
        this.x = appCompatImageView;
        this.y = dlsTextView;
        this.z = appCompatImageView2;
    }
}
