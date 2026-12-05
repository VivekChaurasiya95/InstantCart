package in.swiggy.android.dochatbot.utils;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.h0;
import com.google.mlkit.common.MlKitException;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends h0 {
    public final float q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        context.getClass();
        this.q = 0.8f;
    }

    @Override // androidx.recyclerview.widget.h0
    public final float q(DisplayMetrics displayMetrics) {
        displayMetrics.getClass();
        return (this.q * 25.0f) / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.h0
    public final int r(int i2) {
        return Math.max(super.r(i2), 150);
    }

    @Override // androidx.recyclerview.widget.h0
    public final int s(int i2) {
        return Math.max(super.s(i2), MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
    }

    @Override // androidx.recyclerview.widget.h0
    public final int u() {
        return 1;
    }
}
