package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f521a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f528i;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        boolean z = false;
        setBackground(new b(this, 0));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.appcompat.j.ActionBar);
        this.f523d = typedArrayObtainStyledAttributes.getDrawable(androidx.appcompat.j.ActionBar_background);
        this.f524e = typedArrayObtainStyledAttributes.getDrawable(androidx.appcompat.j.ActionBar_backgroundStacked);
        this.f528i = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.j.ActionBar_height, -1);
        if (getId() == androidx.appcompat.f.split_action_bar) {
            this.f526g = true;
            this.f525f = typedArrayObtainStyledAttributes.getDrawable(androidx.appcompat.j.ActionBar_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f526g ? !(this.f523d != null || this.f524e != null) : this.f525f == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f523d;
        if (drawable != null && drawable.isStateful()) {
            this.f523d.setState(getDrawableState());
        }
        Drawable drawable2 = this.f524e;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f524e.setState(getDrawableState());
        }
        Drawable drawable3 = this.f525f;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f525f.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f523d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f524e;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f525f;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.b = findViewById(androidx.appcompat.f.action_bar);
        this.f522c = findViewById(androidx.appcompat.f.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f521a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        boolean z2 = true;
        if (this.f526g) {
            Drawable drawable = this.f525f;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.f523d == null) {
                z2 = false;
            } else if (this.b.getVisibility() == 0) {
                this.f523d.setBounds(this.b.getLeft(), this.b.getTop(), this.b.getRight(), this.b.getBottom());
            } else {
                View view = this.f522c;
                if (view == null || view.getVisibility() != 0) {
                    this.f523d.setBounds(0, 0, 0, 0);
                } else {
                    this.f523d.setBounds(this.f522c.getLeft(), this.f522c.getTop(), this.f522c.getRight(), this.f522c.getBottom());
                }
            }
            this.f527h = false;
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        if (this.b == null && View.MeasureSpec.getMode(i3) == Integer.MIN_VALUE && (i4 = this.f528i) >= 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(Math.min(i4, View.MeasureSpec.getSize(i3)), Integer.MIN_VALUE);
        }
        super.onMeasure(i2, i3);
        if (this.b == null) {
            return;
        }
        View.MeasureSpec.getMode(i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f523d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f523d);
        }
        this.f523d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.b;
            if (view != null) {
                this.f523d.setBounds(view.getLeft(), this.b.getTop(), this.b.getRight(), this.b.getBottom());
            }
        }
        boolean z = false;
        if (!this.f526g ? !(this.f523d != null || this.f524e != null) : this.f525f == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f525f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f525f);
        }
        this.f525f = drawable;
        boolean z = this.f526g;
        boolean z2 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z && (drawable2 = this.f525f) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z ? !(this.f523d != null || this.f524e != null) : this.f525f == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f524e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f524e);
        }
        this.f524e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f527h && this.f524e != null) {
                throw null;
            }
        }
        boolean z = false;
        if (!this.f526g ? !(this.f523d != null || this.f524e != null) : this.f525f == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(n2 n2Var) {
    }

    public void setTransitioning(boolean z) {
        this.f521a = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        boolean z = i2 == 0;
        Drawable drawable = this.f523d;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f524e;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f525f;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i2) {
        if (i2 != 0) {
            return super.startActionModeForChild(view, callback, i2);
        }
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f523d;
        boolean z = this.f526g;
        if (drawable == drawable2 && !z) {
            return true;
        }
        if (drawable == this.f524e && this.f527h) {
            return true;
        }
        return (drawable == this.f525f && z) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }
}
