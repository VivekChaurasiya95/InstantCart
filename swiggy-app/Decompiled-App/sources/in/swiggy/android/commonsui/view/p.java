package in.swiggy.android.commonsui.view;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32883a;
    public final /* synthetic */ SwiggyEditTextView b;

    public p(SwiggyEditTextView swiggyEditTextView, String str) {
        this.b = swiggyEditTextView;
        this.f32883a = str;
        setBounds(0, 0, ((int) swiggyEditTextView.getPaint().measureText(str)) + 2, (int) swiggyEditTextView.getTextSize());
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        SwiggyEditTextView swiggyEditTextView = this.b;
        TextPaint paint = swiggyEditTextView.getPaint();
        paint.getClass();
        paint.setColor(swiggyEditTextView.getTextColors().getColorForState(swiggyEditTextView.getDrawableState(), 0));
        canvas.drawText(this.f32883a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, canvas.getClipBounds().top + swiggyEditTextView.getLineBounds(0, null), paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
