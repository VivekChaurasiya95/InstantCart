package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;

/* JADX INFO: loaded from: classes3.dex */
public class d0 extends RatingBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f646a;

    public d0(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        s2.a(getContext(), this);
        c0 c0Var = new c0(this);
        this.f646a = c0Var;
        c0Var.c(attributeSet, i2);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        Bitmap bitmap = (Bitmap) this.f646a.f642c;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i2, 0), getMeasuredHeight());
        }
    }

    public d0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.a.ratingBarStyle);
    }
}
