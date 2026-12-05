package in.swiggy.dls.componentkit.view.scratchView.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import in.swiggy.android.dls.h;
import in.swiggy.android.widget.multisizemxn.item.e;
import in.swiggy.dls.componentkit.view.RoundedFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.c;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final class DlsCkScratchView extends RoundedFrameLayout {
    public boolean A;
    public boolean B;
    public final e C;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f82314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f82315i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Bitmap f82316j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Canvas f82317k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f82318l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f82319m;
    public float n;
    public boolean o;
    public boolean p;
    public a q;
    public Rect r;
    public float s;
    public final Paint t;
    public Bitmap u;
    public Canvas v;
    public int[] w;
    public float x;
    public float y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsCkScratchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        context.getClass();
        this.f82314h = new Path();
        Paint paint = new Paint();
        this.f82315i = paint;
        this.n = 1.0f;
        this.s = 0.8f;
        this.t = new Paint(2);
        this.w = new int[0];
        this.C = new e(this, 17);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(80.0f);
        float dimensionPixelSize = getResources().getDimensionPixelSize(h.corner_radius_small);
        a(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
    }

    private final Bitmap getValidBitmap() {
        Bitmap bitmap = this.f82316j;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        return bitmap;
    }

    public final void b() {
        Bitmap bitmap;
        Bitmap validBitmap;
        if (!this.A || this.o || this.u == null) {
            return;
        }
        this.A = false;
        f();
        float f2 = this.f82318l;
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || this.f82319m / f2 <= this.n) {
            Rect rect = this.r;
            if (rect == null || (bitmap = this.u) == null || (validBitmap = getValidBitmap()) == null || rect.isEmpty()) {
                return;
            }
            float width = bitmap.getWidth() / validBitmap.getWidth();
            float height = bitmap.getHeight() / validBitmap.getHeight();
            int iD = r.d((int) Math.floor(rect.left * width), 0, bitmap.getWidth());
            int iD2 = r.d((int) Math.floor(rect.top * height), 0, bitmap.getHeight());
            int iD3 = r.d((int) Math.ceil(rect.right * width), 0, bitmap.getWidth());
            int iD4 = r.d((int) Math.ceil(rect.bottom * height), 0, bitmap.getHeight());
            if (iD3 <= iD || iD4 <= iD2) {
                return;
            }
            int i2 = 0;
            for (int i3 = iD2; i3 < iD4; i3++) {
                for (int i4 = iD; i4 < iD3; i4++) {
                    if (Color.alpha(this.w[(bitmap.getWidth() * i3) + i4]) == 0) {
                        i2++;
                    }
                }
            }
            if (i2 / ((iD4 - iD2) * (iD3 - iD)) < this.s) {
                return;
            }
        }
        this.o = true;
        removeCallbacks(this.C);
        this.B = false;
        setRevealEntireScratchCard(false);
        a aVar = this.q;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final void c() {
        removeCallbacks(this.C);
        this.B = false;
        this.A = false;
        this.v = null;
        Bitmap bitmap = this.u;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.u = null;
        this.w = new int[0];
        this.f82319m = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f82318l = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void d(int i2, int i3, boolean z) {
        Bitmap validBitmap = getValidBitmap();
        if (validBitmap == null) {
            return;
        }
        Bitmap bitmap = this.f82316j;
        boolean z2 = !z && (this.A || this.B);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(validBitmap, i2, i3, true);
        if (!bitmapCreateScaledBitmap.isMutable()) {
            Bitmap bitmapCopy = bitmapCreateScaledBitmap.copy(Bitmap.Config.ARGB_8888, true);
            if (!bitmapCreateScaledBitmap.equals(validBitmap)) {
                bitmapCreateScaledBitmap.recycle();
            }
            bitmapCreateScaledBitmap = bitmapCopy;
        }
        if (bitmap != null && bitmap != bitmapCreateScaledBitmap && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        if (bitmapCreateScaledBitmap.isRecycled()) {
            return;
        }
        this.f82316j = bitmapCreateScaledBitmap;
        this.f82317k = new Canvas(bitmapCreateScaledBitmap);
        this.z = false;
        removeCallbacks(this.C);
        this.B = false;
        this.A = false;
        this.v = null;
        Bitmap bitmap2 = this.u;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        float fMin = Math.min(1.0f, 100.0f / Math.max(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight()));
        int iB = c.b(bitmapCreateScaledBitmap.getWidth() * fMin);
        if (iB < 1) {
            iB = 1;
        }
        int iB2 = c.b(bitmapCreateScaledBitmap.getHeight() * fMin);
        if (iB2 < 1) {
            iB2 = 1;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iB, iB2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.scale(iB / bitmapCreateScaledBitmap.getWidth(), iB2 / bitmapCreateScaledBitmap.getHeight());
        canvas.drawBitmap(bitmapCreateScaledBitmap, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.t);
        this.u = bitmapCreateBitmap;
        this.v = canvas;
        int i4 = iB * iB2;
        if (this.w.length != i4) {
            this.w = new int[i4];
        }
        this.f82318l = i4;
        f();
        Path path = this.f82314h;
        if (z) {
            path.reset();
            this.o = false;
            this.p = false;
        } else {
            path.reset();
            if (z2) {
                this.A = true;
                b();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        super.dispatchDraw(canvas);
        Bitmap validBitmap = getValidBitmap();
        if (validBitmap != null) {
            canvas.drawBitmap(validBitmap, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.t);
        }
    }

    public final void e(float f2, float f3) {
        if (f2 == this.x && f3 == this.y) {
            return;
        }
        Path path = this.f82314h;
        path.rewind();
        path.moveTo(this.x, this.y);
        path.lineTo(f2, f3);
        Canvas canvas = this.f82317k;
        Paint paint = this.f82315i;
        if (canvas != null) {
            canvas.drawPath(path, paint);
        }
        Canvas canvas2 = this.v;
        if (canvas2 != null) {
            canvas2.drawPath(path, paint);
        }
        this.x = f2;
        this.y = f3;
        if (!this.p) {
            this.p = true;
            a aVar = this.q;
            if (aVar != null) {
                aVar.a();
            }
        }
        this.A = true;
        if (!this.B && !this.o) {
            this.B = postDelayed(this.C, 100L);
        }
        invalidate();
    }

    public final void f() {
        Bitmap bitmap = this.u;
        if (bitmap == null) {
            return;
        }
        bitmap.getPixels(this.w, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int i2 = 0;
        for (int i3 : this.w) {
            if (Color.alpha(i3) == 0) {
                i2++;
            }
        }
        this.f82319m = i2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
        this.z = false;
        Bitmap bitmap = this.f82316j;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f82316j = null;
        this.f82317k = null;
        this.r = null;
        this.q = null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return !this.o;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            getChildAt(i6).layout(0, 0, getRight() - getLeft(), getBottom() - getTop());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        measureChildren(i2, i3);
    }

    @Override // in.swiggy.dls.componentkit.view.RoundedFrameLayout, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        d(i2, i3, false);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (this.f82317k == null) {
                return super.onTouchEvent(motionEvent);
            }
            this.z = true;
            this.x = motionEvent.getX();
            this.y = motionEvent.getY();
            return true;
        }
        if (actionMasked == 1) {
            if (motionEvent.getActionMasked() == 1 && this.z) {
                e(motionEvent.getX(), motionEvent.getY());
            }
            this.z = false;
            removeCallbacks(this.C);
            this.B = false;
            b();
            this.f82314h.rewind();
            if (motionEvent.getActionMasked() == 1) {
                performClick();
            }
        } else if (actionMasked != 2) {
            if (actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
            if (motionEvent.getActionMasked() == 1) {
                e(motionEvent.getX(), motionEvent.getY());
            }
            this.z = false;
            removeCallbacks(this.C);
            this.B = false;
            b();
            this.f82314h.rewind();
            if (motionEvent.getActionMasked() == 1) {
                performClick();
            }
        } else if (this.z) {
            int historySize = motionEvent.getHistorySize();
            for (int i2 = 0; i2 < historySize; i2++) {
                e(motionEvent.getHistoricalX(i2), motionEvent.getHistoricalY(i2));
            }
            e(motionEvent.getX(), motionEvent.getY());
            return true;
        }
        return true;
    }

    public final void setCouponBounds(Rect rect) {
        this.r = rect;
    }

    public final void setCouponBoundsThreshold(float f2) {
        this.s = r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
    }

    public final void setOverlayBitmap(Bitmap bitmap) {
        removeCallbacks(this.C);
        this.B = false;
        this.z = false;
        this.f82316j = bitmap;
        this.f82317k = null;
        if (getWidth() <= 0 || getHeight() <= 0 || getValidBitmap() == null) {
            c();
        } else {
            d(getWidth(), getHeight(), true);
        }
        invalidate();
    }

    public final void setOverlayDrawable(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        if (drawable != null) {
            try {
                bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
            } catch (Exception unused) {
                bitmapCreateBitmap = null;
            }
            setOverlayBitmap(bitmapCreateBitmap);
        }
    }

    public final void setOverlayImgCornerRadius(float f2) {
        a(f2, f2, f2, f2);
    }

    public final void setRevealEntireScratchCard(boolean z) {
        Canvas canvas;
        if (!z || (canvas = this.f82317k) == null) {
            return;
        }
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(0, mode);
        Canvas canvas2 = this.v;
        if (canvas2 != null) {
            canvas2.drawColor(0, mode);
        }
        this.f82319m = this.f82318l;
        invalidate();
    }

    public final void setScratchListener(a aVar) {
        this.q = aVar;
    }

    public final void setScratchStrokeWidth(float f2) {
        this.f82315i.setStrokeWidth(f2);
    }

    public final void setScratchThreshold(float f2) {
        this.n = f2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DlsCkScratchView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DlsCkScratchView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
