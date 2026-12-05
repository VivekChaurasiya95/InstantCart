package in.swiggy.dls.componentkit.view.recycler;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.h0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends h0 {
    public final boolean q;
    public final float r;
    public final float s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, boolean z) {
        super(context);
        context.getClass();
        this.q = z;
        this.r = 100.0f;
        this.s = 25.0f;
    }

    @Override // androidx.recyclerview.widget.h0
    public final float q(DisplayMetrics displayMetrics) {
        float f2;
        float f3;
        displayMetrics.getClass();
        if (this.q) {
            f2 = displayMetrics.densityDpi;
            f3 = this.s;
        } else {
            f2 = displayMetrics.densityDpi;
            f3 = this.r;
        }
        return f3 / f2;
    }
}
