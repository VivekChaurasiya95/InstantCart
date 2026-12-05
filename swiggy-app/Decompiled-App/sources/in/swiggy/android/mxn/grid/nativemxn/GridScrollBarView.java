package in.swiggy.android.mxn.grid.nativemxn;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class GridScrollBarView extends FrameLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f59423e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f59424a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f59425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f59426d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridScrollBarView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        View view = new View(getContext());
        this.f59424a = view;
        View view2 = new View(getContext());
        this.b = view2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, in.swiggy.android.mxn.p.GridScrollBarView);
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(in.swiggy.android.mxn.p.GridScrollBarView_thumbColor, getResources().getColor(in.swiggy.android.mxn.h.thumbScrollBarColor));
        int color2 = typedArrayObtainStyledAttributes.getColor(in.swiggy.android.mxn.p.GridScrollBarView_trackColor, getResources().getColor(in.swiggy.android.mxn.h.trackScrollBarColor));
        typedArrayObtainStyledAttributes.recycle();
        Drawable drawable = getContext().getDrawable(in.swiggy.android.mxn.j.bg_track_scrollbar);
        if (drawable != null) {
            drawable.setColorFilter(color, PorterDuff.Mode.SRC_IN);
        }
        view.setBackground(drawable);
        Drawable drawable2 = getContext().getDrawable(in.swiggy.android.mxn.j.bg_indicator_scrollbar);
        if (drawable2 != null) {
            drawable2.setColorFilter(color2, PorterDuff.Mode.SRC_IN);
        }
        view2.setBackground(drawable2);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        addView(view);
        addView(view2);
        if (!isLaidOut() || isLayoutRequested()) {
            addOnLayoutChangeListener(new d(this, 1));
        } else {
            setLayoutPerformed(true);
            a();
        }
    }

    public final void a() {
        postDelayed(new in.swiggy.android.imOverlay.ui.b(this, 15), 100L);
    }

    public final void b(float f2) {
        this.f59426d = f2;
        float width = (getWidth() * f2) / 100.0f;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.b.animate();
        viewPropertyAnimatorAnimate.setDuration(0L);
        viewPropertyAnimatorAnimate.x(width);
        viewPropertyAnimatorAnimate.start();
    }

    public final float getScrollPercentage() {
        return this.f59426d;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof GridScrollBarViewState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        GridScrollBarViewState gridScrollBarViewState = (GridScrollBarViewState) parcelable;
        super.onRestoreInstanceState(gridScrollBarViewState.getSuperState());
        float f2 = gridScrollBarViewState.f59427a;
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        this.f59426d = f2;
        if (!isLaidOut() || isLayoutRequested()) {
            addOnLayoutChangeListener(new d(this, 0));
            return;
        }
        setLayoutPerformed(true);
        a();
        b(getScrollPercentage());
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        parcelableOnSaveInstanceState.getClass();
        GridScrollBarViewState gridScrollBarViewState = new GridScrollBarViewState(parcelableOnSaveInstanceState);
        gridScrollBarViewState.f59427a = this.f59426d;
        return gridScrollBarViewState;
    }

    public final void setLayoutPerformed(boolean z) {
    }

    public final void setScrollPercentage(float f2) {
        this.f59426d = f2;
    }

    public final void setThumbColor(int i2) {
        Drawable drawable = getContext().getDrawable(in.swiggy.android.mxn.j.bg_indicator_scrollbar);
        if (drawable != null) {
            drawable.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        this.b.setBackground(drawable);
    }

    public final void setTrackColor(int i2) {
        Drawable drawable = getContext().getDrawable(in.swiggy.android.mxn.j.bg_track_scrollbar);
        if (drawable != null) {
            drawable.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        this.f59424a.setBackground(drawable);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GridScrollBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GridScrollBarView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GridScrollBarView(Context context) {
        this(context, null);
        context.getClass();
    }
}
