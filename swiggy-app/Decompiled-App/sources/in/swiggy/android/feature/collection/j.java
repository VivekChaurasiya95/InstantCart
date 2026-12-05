package in.swiggy.android.feature.collection;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends androidx.recyclerview.widget.h0 {
    public final /* synthetic */ int q;
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, int i2) {
        super(context);
        this.q = 3;
        this.r = i2;
    }

    @Override // androidx.recyclerview.widget.h0
    public int n(int i2, int i3, int i4, int i5, int i6) {
        switch (this.q) {
            case 0:
                return (i4 + this.r) - i2;
            default:
                return super.n(i2, i3, i4, i5, i6);
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public int o(View view, int i2) {
        switch (this.q) {
            case 2:
                return super.o(view, i2) - this.r;
            default:
                return super.o(view, i2);
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public int p(View view, int i2) {
        int i3 = this.q;
        int i4 = this.r;
        switch (i3) {
            case 1:
                view.getClass();
                return super.p(view, i2) - i4;
            case 2:
                return super.p(view, i2) - i4;
            case 3:
                return super.p(view, i2) + i4;
            default:
                return super.p(view, i2);
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public float q(DisplayMetrics displayMetrics) {
        float f2;
        float f3;
        switch (this.q) {
            case 2:
                displayMetrics.getClass();
                f2 = displayMetrics.densityDpi;
                f3 = 100.0f;
                break;
            case 3:
                f2 = displayMetrics.densityDpi;
                f3 = 30.0f;
                break;
            default:
                return super.q(displayMetrics);
        }
        return f3 / f2;
    }

    @Override // androidx.recyclerview.widget.h0
    public int t() {
        switch (this.q) {
            case 2:
                return -1;
            default:
                return super.t();
        }
    }

    @Override // androidx.recyclerview.widget.h0
    public final int u() {
        switch (this.q) {
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Context context, int i2, int i3) {
        super(context);
        this.q = i3;
        this.r = i2;
    }
}
