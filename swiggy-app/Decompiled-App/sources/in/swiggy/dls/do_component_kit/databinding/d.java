package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d extends androidx.databinding.z {
    public final CardContainer w;
    public final AppCompatImageView x;
    public final ImageView y;
    public final DlsTextView z;

    public d(androidx.databinding.g gVar, View view, CardContainer cardContainer, AppCompatImageView appCompatImageView, ImageView imageView, DlsTextView dlsTextView) {
        super(0, view, gVar);
        this.w = cardContainer;
        this.x = appCompatImageView;
        this.y = imageView;
        this.z = dlsTextView;
    }
}
