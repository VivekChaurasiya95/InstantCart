package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.e;
import com.google.android.material.k;
import com.google.android.material.l;
import com.google.android.material.shape.i;
import com.google.android.material.shape.o;
import com.google.android.material.shape.p;
import com.google.android.material.shape.q;
import com.google.android.material.shape.z;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;

/* JADX INFO: loaded from: classes4.dex */
public class ShapeableImageView extends AppCompatImageView implements z {
    public static final int s = k.Widget_MaterialComponents_ShapeableImageView;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f22166a;
    public final RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f22167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f22168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f22169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f22170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f22171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i f22172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o f22173i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f22174j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f22175k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f22176l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f22177m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public boolean r;

    /* JADX WARN: Illegal instructions before constructor call */
    public ShapeableImageView(Context context, AttributeSet attributeSet, int i2) {
        int i3 = s;
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, i3), attributeSet, i2);
        this.f22166a = p.f22350a;
        this.f22170f = new Path();
        this.r = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f22169e = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.b = new RectF();
        this.f22167c = new RectF();
        this.f22175k = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, l.ShapeableImageView, i2, i3);
        this.f22171g = e.m(context2, typedArrayObtainStyledAttributes, l.ShapeableImageView_strokeColor);
        this.f22174j = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.ShapeableImageView_strokeWidth, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.ShapeableImageView_contentPadding, 0);
        this.f22176l = dimensionPixelSize;
        this.f22177m = dimensionPixelSize;
        this.n = dimensionPixelSize;
        this.o = dimensionPixelSize;
        this.f22176l = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.ShapeableImageView_contentPaddingLeft, dimensionPixelSize);
        this.f22177m = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.ShapeableImageView_contentPaddingTop, dimensionPixelSize);
        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.ShapeableImageView_contentPaddingRight, dimensionPixelSize);
        this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.ShapeableImageView_contentPaddingBottom, dimensionPixelSize);
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.ShapeableImageView_contentPaddingStart, Integer.MIN_VALUE);
        this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.ShapeableImageView_contentPaddingEnd, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f22168d = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f22173i = o.b(context2, attributeSet, i2, i3).a();
        setOutlineProvider(new a(this));
    }

    public final boolean c() {
        return getLayoutDirection() == 1;
    }

    public final void d(int i2, int i3) {
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        float paddingRight = i2 - getPaddingRight();
        float paddingBottom = i3 - getPaddingBottom();
        RectF rectF = this.b;
        rectF.set(paddingLeft, paddingTop, paddingRight, paddingBottom);
        o oVar = this.f22173i;
        q qVar = this.f22166a;
        Path path = this.f22170f;
        qVar.a(oVar, 1.0f, rectF, null, path);
        Path path2 = this.f22175k;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.f22167c;
        rectF2.set(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, i2, i3);
        path2.addRect(rectF2, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.o;
    }

    public final int getContentPaddingEnd() {
        int i2 = this.q;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        return c() ? this.f22176l : this.n;
    }

    public int getContentPaddingLeft() {
        int i2 = this.q;
        int i3 = this.p;
        if (i3 != Integer.MIN_VALUE || i2 != Integer.MIN_VALUE) {
            if (c() && i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (!c() && i3 != Integer.MIN_VALUE) {
                return i3;
            }
        }
        return this.f22176l;
    }

    public int getContentPaddingRight() {
        int i2 = this.q;
        int i3 = this.p;
        if (i3 != Integer.MIN_VALUE || i2 != Integer.MIN_VALUE) {
            if (c() && i3 != Integer.MIN_VALUE) {
                return i3;
            }
            if (!c() && i2 != Integer.MIN_VALUE) {
                return i2;
            }
        }
        return this.n;
    }

    public final int getContentPaddingStart() {
        int i2 = this.p;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        return c() ? this.n : this.f22176l;
    }

    public int getContentPaddingTop() {
        return this.f22177m;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @Override // com.google.android.material.shape.z
    @NonNull
    public o getShapeAppearanceModel() {
        return this.f22173i;
    }

    public ColorStateList getStrokeColor() {
        return this.f22171g;
    }

    public float getStrokeWidth() {
        return this.f22174j;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setLayerType(2, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        setLayerType(0, null);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f22175k, this.f22169e);
        if (this.f22171g == null) {
            return;
        }
        float f2 = this.f22174j;
        Paint paint = this.f22168d;
        paint.setStrokeWidth(f2);
        int colorForState = this.f22171g.getColorForState(getDrawableState(), this.f22171g.getDefaultColor());
        if (this.f22174j <= b.DEFAULT_ASPECT_RATIO || colorForState == 0) {
            return;
        }
        paint.setColor(colorForState);
        canvas.drawPath(this.f22170f, paint);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (!this.r && isLayoutDirectionResolved()) {
            this.r = true;
            if (!isPaddingRelative() && this.p == Integer.MIN_VALUE && this.q == Integer.MIN_VALUE) {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            } else {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        d(i2, i3);
    }

    @Override // android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
        super.setPadding(getContentPaddingLeft() + i2, getContentPaddingTop() + i3, getContentPaddingRight() + i4, getContentPaddingBottom() + i5);
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i2, int i3, int i4, int i5) {
        super.setPaddingRelative(getContentPaddingStart() + i2, getContentPaddingTop() + i3, getContentPaddingEnd() + i4, getContentPaddingBottom() + i5);
    }

    @Override // com.google.android.material.shape.z
    public void setShapeAppearanceModel(@NonNull o oVar) {
        this.f22173i = oVar;
        i iVar = this.f22172h;
        if (iVar != null) {
            iVar.setShapeAppearanceModel(oVar);
        }
        d(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f22171g = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i2) {
        setStrokeColor(androidx.compose.ui.graphics.b.b(getContext(), i2));
    }

    public void setStrokeWidth(float f2) {
        if (this.f22174j != f2) {
            this.f22174j = f2;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i2) {
        setStrokeWidth(getResources().getDimensionPixelSize(i2));
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }
}
