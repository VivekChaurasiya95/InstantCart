package in.swiggy.dls.componentkit.ratingbar;

import android.content.Context;
import android.util.AttributeSet;
import androidx.databinding.i;
import in.swiggy.android.mvvm.bindingadapters.e;

/* JADX INFO: loaded from: classes8.dex */
public class SwiggyRatingBar extends d {
    public static final /* synthetic */ int M = 0;

    public SwiggyRatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        g(attributeSet);
        e();
    }

    public static void i(d dVar, i iVar) {
        e eVar = iVar == null ? null : new e(iVar, 1);
        if (eVar != null) {
            dVar.setOnRatingBarChangeListener(eVar);
        }
    }

    public static void j(d dVar, float f2) {
        if (f2 != dVar.getRating()) {
            dVar.setRating(f2);
        }
    }

    public SwiggyRatingBar(Context context) {
        super(context);
        e();
    }

    public SwiggyRatingBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
