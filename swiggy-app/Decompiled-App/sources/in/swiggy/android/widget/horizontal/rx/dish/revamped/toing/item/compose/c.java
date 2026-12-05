package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose;

import androidx.compose.animation.core.w;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73372a;

    @Override // androidx.compose.animation.core.w
    public final float a(float f2) {
        switch (this.f73372a) {
            case 0:
                return f2 * f2;
            case 1:
                float f3 = 1.0f - f2;
                return 1.0f - (f3 * f3);
            case 2:
                return f2 * f2;
            case 3:
                float f4 = f2 - 1.0f;
                return (f4 * f4 * f4 * f4 * f4) + 1.0f;
            case 4:
                return (((float) Math.cos(((double) (f2 + 1.0f)) * 3.141592653589793d)) / 2.0f) + 0.5f;
            case 5:
                return (((float) Math.cos(((double) (f2 + 1.0f)) * 3.141592653589793d)) / 2.0f) + 0.5f;
            default:
                return (float) ((Math.cos(((double) (f2 + 1.0f)) * 3.141592653589793d) / 2.0d) + 0.5d);
        }
    }
}
