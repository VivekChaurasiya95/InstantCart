package in.swiggy.android.swiggylynx.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.TextButton;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c extends z {
    public static final /* synthetic */ int z = 0;
    public final TextButton w;
    public final NormalButton x;
    public final ImageView y;

    public c(g gVar, View view, TextButton textButton, NormalButton normalButton, ImageView imageView) {
        super(0, view, gVar);
        this.w = textButton;
        this.x = normalButton;
        this.y = imageView;
    }
}
