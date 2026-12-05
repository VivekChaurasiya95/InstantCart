package androidx.appcompat.widget;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends in.swiggy.android.feature.logout.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WeakReference f785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ w0 f786j;

    public r0(w0 w0Var, int i2, int i3, WeakReference weakReference) {
        this.f786j = w0Var;
        this.f783g = i2;
        this.f784h = i3;
        this.f785i = weakReference;
    }

    @Override // in.swiggy.android.feature.logout.a
    public final void O(int i2) {
    }

    @Override // in.swiggy.android.feature.logout.a
    public final void P(Typeface typeface) {
        int i2;
        if (Build.VERSION.SDK_INT >= 28 && (i2 = this.f783g) != -1) {
            typeface = v0.a(typeface, i2, (this.f784h & 2) != 0);
        }
        w0 w0Var = this.f786j;
        if (w0Var.f852m) {
            w0Var.f851l = typeface;
            TextView textView = (TextView) this.f785i.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i3 = w0Var.f849j;
                if (zIsAttachedToWindow) {
                    textView.post(new s0(textView, typeface, i3, 0));
                } else {
                    textView.setTypeface(typeface, i3);
                }
            }
        }
    }
}
