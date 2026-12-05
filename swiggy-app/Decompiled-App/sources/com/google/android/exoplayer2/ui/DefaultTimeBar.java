package com.google.android.exoplayer2.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultTimeBar extends View implements y0 {
    public static final /* synthetic */ int P = 0;
    public int A;
    public long B;
    public int C;
    public Rect D;
    public final ValueAnimator E;
    public float F;
    public boolean G;
    public boolean H;
    public long I;
    public long J;
    public long K;
    public long L;
    public int M;
    public long[] N;
    public boolean[] O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f19328a;
    public final Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f19329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f19330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f19331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f19332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f19333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f19334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f19335i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f19336j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Drawable f19337k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f19338l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f19339m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final StringBuilder u;
    public final Formatter v;
    public final com.appsflyer.internal.i w;
    public final CopyOnWriteArraySet x;
    public final Point y;
    public final float z;

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i2, AttributeSet attributeSet2, int i3) {
        super(context, attributeSet, i2);
        this.f19328a = new Rect();
        this.b = new Rect();
        this.f19329c = new Rect();
        this.f19330d = new Rect();
        Paint paint = new Paint();
        this.f19331e = paint;
        Paint paint2 = new Paint();
        this.f19332f = paint2;
        Paint paint3 = new Paint();
        this.f19333g = paint3;
        Paint paint4 = new Paint();
        this.f19334h = paint4;
        Paint paint5 = new Paint();
        this.f19335i = paint5;
        Paint paint6 = new Paint();
        this.f19336j = paint6;
        paint6.setAntiAlias(true);
        this.x = new CopyOnWriteArraySet();
        this.y = new Point();
        float f2 = context.getResources().getDisplayMetrics().density;
        this.z = f2;
        this.t = a(f2, -50);
        int iA = a(f2, 4);
        int iA2 = a(f2, 26);
        int iA3 = a(f2, 4);
        int iA4 = a(f2, 12);
        int iA5 = a(f2, 0);
        int iA6 = a(f2, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, w.DefaultTimeBar, i2, i3);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(w.DefaultTimeBar_scrubber_drawable);
                this.f19337k = drawable;
                if (drawable != null) {
                    int i4 = com.google.android.exoplayer2.util.x.f19759a;
                    if (i4 >= 23) {
                        int layoutDirection = getLayoutDirection();
                        if (i4 < 23 || drawable.setLayoutDirection(layoutDirection)) {
                        }
                    }
                    iA2 = Math.max(drawable.getMinimumHeight(), iA2);
                }
                this.f19338l = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.DefaultTimeBar_bar_height, iA);
                this.f19339m = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.DefaultTimeBar_touch_target_height, iA2);
                this.n = typedArrayObtainStyledAttributes.getInt(w.DefaultTimeBar_bar_gravity, 0);
                this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.DefaultTimeBar_ad_marker_width, iA3);
                this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.DefaultTimeBar_scrubber_enabled_size, iA4);
                this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.DefaultTimeBar_scrubber_disabled_size, iA5);
                this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.DefaultTimeBar_scrubber_dragged_size, iA6);
                int i5 = typedArrayObtainStyledAttributes.getInt(w.DefaultTimeBar_played_color, -1);
                int i6 = typedArrayObtainStyledAttributes.getInt(w.DefaultTimeBar_scrubber_color, -1);
                int i7 = typedArrayObtainStyledAttributes.getInt(w.DefaultTimeBar_buffered_color, -855638017);
                int i8 = typedArrayObtainStyledAttributes.getInt(w.DefaultTimeBar_unplayed_color, 872415231);
                int i9 = typedArrayObtainStyledAttributes.getInt(w.DefaultTimeBar_ad_marker_color, -1291845888);
                int i10 = typedArrayObtainStyledAttributes.getInt(w.DefaultTimeBar_played_ad_marker_color, 872414976);
                paint.setColor(i5);
                paint6.setColor(i6);
                paint2.setColor(i7);
                paint3.setColor(i8);
                paint4.setColor(i9);
                paint5.setColor(i10);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.f19338l = iA;
            this.f19339m = iA2;
            this.n = 0;
            this.o = iA3;
            this.p = iA4;
            this.q = iA5;
            this.r = iA6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f19337k = null;
        }
        StringBuilder sb = new StringBuilder();
        this.u = sb;
        this.v = new Formatter(sb, Locale.getDefault());
        this.w = new com.appsflyer.internal.i(this, 9);
        Drawable drawable2 = this.f19337k;
        int i11 = 2;
        if (drawable2 != null) {
            this.s = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.s = (Math.max(this.q, Math.max(this.p, this.r)) + 1) / 2;
        }
        this.F = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.E = valueAnimator;
        valueAnimator.addUpdateListener(new androidx.camera.view.l(this, i11));
        this.J = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.A = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static int a(float f2, int i2) {
        return (int) ((i2 * f2) + 0.5f);
    }

    private long getPositionIncrement() {
        long j2 = this.B;
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        long j3 = this.J;
        if (j3 == -9223372036854775807L) {
            return 0L;
        }
        return j3 / ((long) this.A);
    }

    private String getProgressText() {
        return com.google.android.exoplayer2.util.x.x(this.u, this.v, this.K);
    }

    private long getScrubberPosition() {
        Rect rect = this.b;
        if (rect.width() <= 0 || this.J == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.f19330d.width()) * this.J) / ((long) rect.width());
    }

    public final boolean b(long j2) {
        long j3 = this.J;
        if (j3 <= 0) {
            return false;
        }
        long j4 = this.H ? this.I : this.K;
        long j5 = com.google.android.exoplayer2.util.x.j(j4 + j2, 0L, j3);
        if (j5 == j4) {
            return false;
        }
        if (this.H) {
            f(j5);
        } else {
            c(j5);
        }
        e();
        return true;
    }

    public final void c(long j2) {
        this.I = j2;
        this.H = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((x0) it.next()).onScrubStart(this, j2);
        }
    }

    public final void d(boolean z) {
        removeCallbacks(this.w);
        this.H = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((x0) it.next()).onScrubStop(this, this.I, z);
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f19337k;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    public final void e() {
        Rect rect = this.f19329c;
        Rect rect2 = this.b;
        rect.set(rect2);
        Rect rect3 = this.f19330d;
        rect3.set(rect2);
        long j2 = this.H ? this.I : this.K;
        if (this.J > 0) {
            rect.right = Math.min(rect2.left + ((int) ((((long) rect2.width()) * this.L) / this.J)), rect2.right);
            rect3.right = Math.min(rect2.left + ((int) ((((long) rect2.width()) * j2) / this.J)), rect2.right);
        } else {
            int i2 = rect2.left;
            rect.right = i2;
            rect3.right = i2;
        }
        invalidate(this.f19328a);
    }

    public final void f(long j2) {
        if (this.I == j2) {
            return;
        }
        this.I = j2;
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((x0) it.next()).onScrubMove(this, j2);
        }
    }

    @Override // com.google.android.exoplayer2.ui.y0
    public long getPreferredUpdateDelay() {
        int iWidth = (int) (this.b.width() / this.z);
        if (iWidth == 0) {
            return Long.MAX_VALUE;
        }
        long j2 = this.J;
        if (j2 == 0 || j2 == -9223372036854775807L) {
            return Long.MAX_VALUE;
        }
        return j2 / ((long) iWidth);
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f19337k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i2;
        canvas.save();
        Rect rect = this.b;
        int iHeight = rect.height();
        int iCenterY = rect.centerY() - (iHeight / 2);
        int i3 = iCenterY + iHeight;
        long j2 = this.J;
        Paint paint = this.f19333g;
        Rect rect2 = this.f19330d;
        if (j2 <= 0) {
            canvas2 = canvas;
            canvas2.drawRect(rect.left, iCenterY, rect.right, i3, paint);
        } else {
            Rect rect3 = this.f19329c;
            int i4 = rect3.left;
            int i5 = rect3.right;
            int iMax = Math.max(Math.max(rect.left, i5), rect2.right);
            int i6 = rect.right;
            if (iMax < i6) {
                canvas.drawRect(iMax, iCenterY, i6, i3, paint);
            }
            int iMax2 = Math.max(i4, rect2.right);
            if (i5 > iMax2) {
                canvas.drawRect(iMax2, iCenterY, i5, i3, this.f19332f);
            }
            if (rect2.width() > 0) {
                canvas.drawRect(rect2.left, iCenterY, rect2.right, i3, this.f19331e);
            }
            if (this.M != 0) {
                long[] jArr = this.N;
                jArr.getClass();
                boolean[] zArr = this.O;
                zArr.getClass();
                int i7 = this.o;
                int i8 = i7 / 2;
                int i9 = 0;
                int i10 = 0;
                while (i10 < this.M) {
                    int iMin = Math.min(rect.width() - i7, Math.max(i9, ((int) ((((long) rect.width()) * com.google.android.exoplayer2.util.x.j(jArr[i10], 0L, this.J)) / this.J)) - i8)) + rect.left;
                    int i11 = i10;
                    canvas.drawRect(iMin, iCenterY, iMin + i7, i3, zArr[i10] ? this.f19335i : this.f19334h);
                    i10 = i11 + 1;
                    i9 = i9;
                }
            }
            canvas2 = canvas;
        }
        if (this.J > 0) {
            int i12 = com.google.android.exoplayer2.util.x.i(rect2.right, rect2.left, rect.right);
            int iCenterY2 = rect2.centerY();
            Drawable drawable = this.f19337k;
            if (drawable == null) {
                if (this.H || isFocused()) {
                    i2 = this.r;
                } else {
                    i2 = isEnabled() ? this.p : this.q;
                }
                canvas2.drawCircle(i12, iCenterY2, (int) ((i2 * this.F) / 2.0f), this.f19336j);
            } else {
                int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.F)) / 2;
                int intrinsicHeight = ((int) (drawable.getIntrinsicHeight() * this.F)) / 2;
                drawable.setBounds(i12 - intrinsicWidth, iCenterY2 - intrinsicHeight, i12 + intrinsicWidth, iCenterY2 + intrinsicHeight);
                drawable.draw(canvas2);
            }
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        super.onFocusChanged(z, i2, rect);
        if (!this.H || z) {
            return;
        }
        d(false);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.J <= 0) {
            return;
        }
        if (com.google.android.exoplayer2.util.x.f19759a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i2 != 66) {
                switch (i2) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (b(positionIncrement)) {
                            com.appsflyer.internal.i iVar = this.w;
                            removeCallbacks(iVar);
                            postDelayed(iVar, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (b(positionIncrement)) {
                            com.appsflyer.internal.i iVar2 = this.w;
                            removeCallbacks(iVar2);
                            postDelayed(iVar2, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        if (this.H) {
                            d(false);
                            return true;
                        }
                        break;
                }
            } else if (this.H) {
                d(false);
                return true;
            }
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int paddingBottom;
        int paddingBottom2;
        Rect rect;
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i6 - getPaddingRight();
        int i8 = this.G ? 0 : this.s;
        int i9 = this.n;
        int i10 = this.f19338l;
        int i11 = this.f19339m;
        if (i9 == 1) {
            paddingBottom = (i7 - getPaddingBottom()) - i11;
            paddingBottom2 = ((i7 - getPaddingBottom()) - i10) - Math.max(i8 - (i10 / 2), 0);
        } else {
            paddingBottom = (i7 - i11) / 2;
            paddingBottom2 = (i7 - i10) / 2;
        }
        Rect rect2 = this.f19328a;
        rect2.set(paddingLeft, paddingBottom, paddingRight, i11 + paddingBottom);
        this.b.set(rect2.left + i8, paddingBottom2, rect2.right - i8, i10 + paddingBottom2);
        if (com.google.android.exoplayer2.util.x.f19759a >= 29 && ((rect = this.D) == null || rect.width() != i6 || this.D.height() != i7)) {
            Rect rect3 = new Rect(0, 0, i6, i7);
            this.D = rect3;
            setSystemGestureExclusionRects(Collections.singletonList(rect3));
        }
        e();
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int i4 = this.f19339m;
        if (mode == 0) {
            size = i4;
        } else if (mode != 1073741824) {
            size = Math.min(i4, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i2), size);
        Drawable drawable = this.f19337k;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        Drawable drawable = this.f19337k;
        if (drawable == null || com.google.android.exoplayer2.util.x.f19759a < 23 || !drawable.setLayoutDirection(i2)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:27:0x0079  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.J > 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            Point point = this.y;
            point.set(x, y);
            int i2 = point.x;
            int i3 = point.y;
            int action = motionEvent.getAction();
            Rect rect = this.b;
            Rect rect2 = this.f19330d;
            if (action == 0) {
                int i4 = i2;
                if (this.f19328a.contains(i4, i3)) {
                    rect2.right = com.google.android.exoplayer2.util.x.i(i4, rect.left, rect.right);
                    c(getScrubberPosition());
                    e();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.H) {
                    d(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.H) {
                        d(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.H) {
                if (i3 < this.t) {
                    int i5 = this.C;
                    rect2.right = com.google.android.exoplayer2.util.x.i(defpackage.w.a(i2, i5, 3, i5), rect.left, rect.right);
                } else {
                    this.C = i2;
                    rect2.right = com.google.android.exoplayer2.util.x.i(i2, rect.left, rect.right);
                }
                f(getScrubberPosition());
                e();
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i2, Bundle bundle) {
        if (super.performAccessibilityAction(i2, bundle)) {
            return true;
        }
        if (this.J <= 0) {
            return false;
        }
        if (i2 == 8192) {
            if (b(-getPositionIncrement())) {
                d(false);
            }
        } else {
            if (i2 != 4096) {
                return false;
            }
            if (b(getPositionIncrement())) {
                d(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(int i2) {
        this.f19334h.setColor(i2);
        invalidate(this.f19328a);
    }

    public void setBufferedColor(int i2) {
        this.f19332f.setColor(i2);
        invalidate(this.f19328a);
    }

    @Override // com.google.android.exoplayer2.ui.y0
    public void setBufferedPosition(long j2) {
        if (this.L == j2) {
            return;
        }
        this.L = j2;
        e();
    }

    @Override // com.google.android.exoplayer2.ui.y0
    public void setDuration(long j2) {
        if (this.J == j2) {
            return;
        }
        this.J = j2;
        if (this.H && j2 == -9223372036854775807L) {
            d(true);
        }
        e();
    }

    @Override // android.view.View, com.google.android.exoplayer2.ui.y0
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.H || z) {
            return;
        }
        d(true);
    }

    public void setKeyCountIncrement(int i2) {
        com.google.android.exoplayer2.util.c.e(i2 > 0);
        this.A = i2;
        this.B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j2) {
        com.google.android.exoplayer2.util.c.e(j2 > 0);
        this.A = -1;
        this.B = j2;
    }

    public void setPlayedAdMarkerColor(int i2) {
        this.f19335i.setColor(i2);
        invalidate(this.f19328a);
    }

    public void setPlayedColor(int i2) {
        this.f19331e.setColor(i2);
        invalidate(this.f19328a);
    }

    @Override // com.google.android.exoplayer2.ui.y0
    public void setPosition(long j2) {
        if (this.K == j2) {
            return;
        }
        this.K = j2;
        setContentDescription(getProgressText());
        e();
    }

    public void setScrubberColor(int i2) {
        this.f19336j.setColor(i2);
        invalidate(this.f19328a);
    }

    public void setUnplayedColor(int i2) {
        this.f19333g.setColor(i2);
        invalidate(this.f19328a);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, attributeSet);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i2, AttributeSet attributeSet2) {
        this(context, attributeSet, i2, attributeSet2, 0);
    }

    public DefaultTimeBar(Context context) {
        this(context, null);
    }
}
