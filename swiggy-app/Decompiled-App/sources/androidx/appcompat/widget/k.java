package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends AppCompatImageView implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f726a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, Context context) {
        super(context, null, androidx.appcompat.a.actionOverflowButtonStyle);
        this.f726a = mVar;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        in.swiggy.android.discovery.services.b0.Z(this, getContentDescription());
        setOnTouchListener(new androidx.appcompat.view.menu.b(this, this));
    }

    @Override // androidx.appcompat.widget.n
    public final boolean a() {
        return false;
    }

    @Override // androidx.appcompat.widget.n
    public final boolean b() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f726a.l();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i2, int i3, int i4, int i5) {
        boolean frame = super.setFrame(i2, i3, i4, i5);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
