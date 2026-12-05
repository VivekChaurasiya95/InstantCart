package in.swiggy.dls.common_component_kit.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.dls.common_component_kit.g;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class CircleImageView extends AppCompatImageView {
    public static final ImageView.ScaleType u = ImageView.ScaleType.CENTER_CROP;
    public static final Bitmap.Config v = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f79791a;
    public final RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f79792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f79793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f79794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f79795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f79796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f79797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f79798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Bitmap f79799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public BitmapShader f79800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f79801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f79802m;
    public float n;
    public float o;
    public ColorFilter p;
    public final boolean q;
    public boolean r;
    public boolean s;
    public boolean t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        attributeSet.getClass();
        this.f79791a = new RectF();
        this.b = new RectF();
        this.f79792c = new Matrix();
        this.f79793d = new Paint();
        this.f79794e = new Paint();
        this.f79795f = new Paint();
        this.f79796g = -16777216;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.Dls_ck_CircleImageView, i2, 0);
        typedArrayObtainStyledAttributes.getClass();
        this.f79797h = typedArrayObtainStyledAttributes.getDimensionPixelSize(g.Dls_ck_CircleImageView_dls_ck_civ_border_width, 0);
        this.f79796g = typedArrayObtainStyledAttributes.getColor(g.Dls_ck_CircleImageView_dls_ck_civ_border_color, -16777216);
        this.s = typedArrayObtainStyledAttributes.getBoolean(g.Dls_ck_CircleImageView_dls_ck_civ_border_overlay, false);
        if (typedArrayObtainStyledAttributes.hasValue(g.Dls_ck_CircleImageView_dls_ck_civ_circle_background_color)) {
            this.f79798i = typedArrayObtainStyledAttributes.getColor(g.Dls_ck_CircleImageView_dls_ck_civ_circle_background_color, 0);
        } else if (typedArrayObtainStyledAttributes.hasValue(g.Dls_ck_CircleImageView_dls_ck_civ_fill_color)) {
            this.f79798i = typedArrayObtainStyledAttributes.getColor(g.Dls_ck_CircleImageView_dls_ck_civ_fill_color, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        super.setScaleType(u);
        this.q = true;
        setOutlineProvider(new com.google.android.material.chip.b(this, 3));
        if (this.r) {
            d();
            this.r = false;
        }
    }

    public final void c() {
        Drawable drawable;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap = null;
        if (!this.t && (drawable = getDrawable()) != null) {
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
            } else {
                try {
                    boolean z = drawable instanceof ColorDrawable;
                    Bitmap.Config config = v;
                    if (z) {
                        bitmapCreateBitmap = Bitmap.createBitmap(2, 2, config);
                        bitmapCreateBitmap.getClass();
                    } else {
                        bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), config);
                        bitmapCreateBitmap.getClass();
                    }
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    drawable.draw(canvas);
                    bitmap = bitmapCreateBitmap;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        this.f79799j = bitmap;
        d();
    }

    public final void d() {
        float fWidth;
        float fHeight;
        int i2;
        if (!this.q) {
            this.r = true;
            return;
        }
        if (getWidth() == 0 && getHeight() == 0) {
            return;
        }
        if (this.f79799j == null) {
            invalidate();
            return;
        }
        Bitmap bitmap = this.f79799j;
        bitmap.getClass();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f79800k = new BitmapShader(bitmap, tileMode, tileMode);
        Paint paint = this.f79793d;
        paint.setAntiAlias(true);
        paint.setShader(this.f79800k);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint2 = this.f79794e;
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f79796g);
        paint2.setStrokeWidth(this.f79797h);
        Paint.Style style2 = Paint.Style.FILL;
        Paint paint3 = this.f79795f;
        paint3.setStyle(style2);
        paint3.setAntiAlias(true);
        paint3.setColor(this.f79798i);
        Bitmap bitmap2 = this.f79799j;
        bitmap2.getClass();
        this.f79802m = bitmap2.getHeight();
        Bitmap bitmap3 = this.f79799j;
        bitmap3.getClass();
        this.f79801l = bitmap3.getWidth();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int iMin = Math.min(width, height);
        float paddingLeft = ((width - iMin) / 2.0f) + getPaddingLeft();
        float paddingTop = ((height - iMin) / 2.0f) + getPaddingTop();
        float f2 = iMin;
        RectF rectF = new RectF(paddingLeft, paddingTop, paddingLeft + f2, f2 + paddingTop);
        RectF rectF2 = this.b;
        rectF2.set(rectF);
        this.o = Math.min((rectF2.height() - this.f79797h) / 2.0f, (rectF2.width() - this.f79797h) / 2.0f);
        RectF rectF3 = this.f79791a;
        rectF3.set(rectF2);
        if (!this.s && (i2 = this.f79797h) > 0) {
            float f3 = i2 - 1.0f;
            rectF3.inset(f3, f3);
        }
        this.n = Math.min(rectF3.height() / 2.0f, rectF3.width() / 2.0f);
        paint.setColorFilter(this.p);
        Matrix matrix = this.f79792c;
        matrix.set(null);
        float fHeight2 = rectF3.height() * this.f79801l;
        float fWidth2 = rectF3.width() * this.f79802m;
        float fWidth3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (fHeight2 > fWidth2) {
            fWidth = rectF3.height() / this.f79802m;
            fHeight = 0.0f;
            fWidth3 = (rectF3.width() - (this.f79801l * fWidth)) * 0.5f;
        } else {
            fWidth = rectF3.width() / this.f79801l;
            fHeight = (rectF3.height() - (this.f79802m * fWidth)) * 0.5f;
        }
        matrix.setScale(fWidth, fWidth);
        matrix.postTranslate(((int) (fWidth3 + 0.5f)) + rectF3.left, ((int) (fHeight + 0.5f)) + rectF3.top);
        BitmapShader bitmapShader = this.f79800k;
        bitmapShader.getClass();
        bitmapShader.setLocalMatrix(matrix);
        invalidate();
    }

    public final int getBorderColor() {
        return this.f79796g;
    }

    public final int getBorderWidth() {
        return this.f79797h;
    }

    public final int getCircleBackgroundColor() {
        return this.f79798i;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.p;
    }

    @kotlin.d
    public final int getFillColor() {
        return getCircleBackgroundColor();
    }

    @Override // android.widget.ImageView
    @NotNull
    public ImageView.ScaleType getScaleType() {
        return u;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.t) {
            super.onDraw(canvas);
            return;
        }
        if (this.f79799j == null) {
            return;
        }
        int i2 = this.f79798i;
        RectF rectF = this.f79791a;
        if (i2 != 0) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), this.n, this.f79795f);
        }
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), this.n, this.f79793d);
        if (this.f79797h > 0) {
            RectF rectF2 = this.b;
            canvas.drawCircle(rectF2.centerX(), rectF2.centerY(), this.o, this.f79794e);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        d();
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        if (z) {
            com.google.gson.internal.c.t("adjustViewBounds not supported.");
        }
    }

    public final void setBorderColor(int i2) {
        if (i2 == this.f79796g) {
            return;
        }
        this.f79796g = i2;
        this.f79794e.setColor(i2);
        invalidate();
    }

    @kotlin.d
    public final void setBorderColorResource(int i2) {
        setBorderColor(getContext().getResources().getColor(i2));
    }

    public final void setBorderOverlay(boolean z) {
        if (z == this.s) {
            return;
        }
        this.s = z;
        d();
    }

    public final void setBorderWidth(int i2) {
        if (i2 == this.f79797h) {
            return;
        }
        this.f79797h = i2;
        d();
    }

    public final void setCircleBackgroundColor(int i2) {
        if (i2 == this.f79798i) {
            return;
        }
        this.f79798i = i2;
        this.f79795f.setColor(i2);
        invalidate();
    }

    public final void setCircleBackgroundColorResource(int i2) {
        setCircleBackgroundColor(getContext().getResources().getColor(i2));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(@NotNull ColorFilter colorFilter) {
        colorFilter.getClass();
        if (colorFilter == this.p) {
            return;
        }
        this.p = colorFilter;
        this.f79793d.setColorFilter(colorFilter);
        invalidate();
    }

    public final void setDisableCircularTransformation(boolean z) {
        if (this.t == z) {
            return;
        }
        this.t = z;
        c();
    }

    @kotlin.d
    public final void setFillColor(int i2) {
        setCircleBackgroundColor(i2);
    }

    @kotlin.d
    public final void setFillColorResource(int i2) {
        setCircleBackgroundColorResource(i2);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(@NotNull Bitmap bitmap) {
        bitmap.getClass();
        super.setImageBitmap(bitmap);
        c();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        c();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i2) {
        super.setImageResource(i2);
        c();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        c();
    }

    @Override // android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
        super.setPadding(i2, i3, i4, i5);
        d();
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i2, int i3, int i4, int i5) {
        super.setPaddingRelative(i2, i3, i4, i5);
        d();
    }

    @Override // android.widget.ImageView
    public void setScaleType(@NotNull ImageView.ScaleType scaleType) {
        scaleType.getClass();
        if (scaleType == u) {
            return;
        }
        kotlinx.io.a.m("ScaleType %s not supported.", Arrays.copyOf(new Object[]{scaleType}, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleImageView(Context context) {
        super(context);
        context.getClass();
        this.f79791a = new RectF();
        this.b = new RectF();
        this.f79792c = new Matrix();
        this.f79793d = new Paint();
        this.f79794e = new Paint();
        this.f79795f = new Paint();
        this.f79796g = -16777216;
        super.setScaleType(u);
        this.q = true;
        setOutlineProvider(new com.google.android.material.chip.b(this, 3));
        if (this.r) {
            d();
            this.r = false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
        attributeSet.getClass();
    }

    public /* synthetic */ CircleImageView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
