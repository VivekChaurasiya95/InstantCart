package in.swiggy.dls.componentkit.view.dietindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.i;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class VegClassifierImageView extends AppCompatImageView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VegClassifierImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    public final void setDietImage(@NotNull String str) {
        str.getClass();
        if (Intrinsics.e(str, MenuItem.NON_VEG)) {
            setImageDrawable(getContext().getDrawable(i.dls_ic_non_veg_16dp));
        } else if (Intrinsics.e(str, MenuItem.EGG)) {
            setImageDrawable(getContext().getDrawable(i.dls_ic_egg_16dp));
        } else {
            setImageDrawable(getContext().getDrawable(i.dls_ic_veg_16dp));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VegClassifierImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }
}
