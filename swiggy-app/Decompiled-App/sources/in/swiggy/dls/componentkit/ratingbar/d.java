package in.swiggy.dls.componentkit.ratingbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.BounceInterpolator;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.dls.componentkit.n;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d extends View {
    public Paint A;
    public Paint B;
    public CornerPathEffect C;
    public Path D;
    public b E;
    public View.OnClickListener F;
    public boolean G;
    public float[] H;
    public RectF I;
    public RectF J;
    public Canvas K;
    public Bitmap L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f81571a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f81572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f81575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f81576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f81577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f81578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f81579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f81580k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f81581l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f81582m;
    public float n;
    public float o;
    public boolean p;
    public SimpleRatingBar$Gravity q;
    public float r;
    public float s;
    public boolean t;
    public float u;
    public float v;
    public Paint w;
    public Paint x;
    public Paint y;
    public Paint z;

    public d(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        g(attributeSet);
        e();
    }

    public final int a(float f2, boolean z) {
        int paddingBottom;
        int iRound = Math.round(f2);
        if (z) {
            paddingBottom = getPaddingBottom() + getPaddingTop();
        } else {
            paddingBottom = 0;
        }
        return iRound + paddingBottom;
    }

    public final int b(float f2, float f3, int i2, boolean z) {
        int paddingRight;
        int iRound = Math.round((f3 * (i2 - 1)) + (f2 * i2));
        if (z) {
            paddingRight = getPaddingRight() + getPaddingLeft();
        } else {
            paddingRight = 0;
        }
        return iRound + paddingRight;
    }

    public void c(Canvas canvas, float f2, float f3, float f4, SimpleRatingBar$Gravity simpleRatingBar$Gravity) {
        Path path;
        float f5 = this.u * f4;
        this.D.reset();
        Path path2 = this.D;
        float[] fArr = this.H;
        path2.moveTo(fArr[0] + f2, fArr[1] + f3);
        int i2 = 2;
        while (true) {
            float[] fArr2 = this.H;
            int length = fArr2.length;
            path = this.D;
            if (i2 >= length) {
                break;
            }
            path.lineTo(fArr2[i2] + f2, fArr2[i2 + 1] + f3);
            i2 += 2;
        }
        path.close();
        canvas.drawPath(this.D, this.w);
        SimpleRatingBar$Gravity simpleRatingBar$Gravity2 = SimpleRatingBar$Gravity.Left;
        float f6 = this.u;
        if (simpleRatingBar$Gravity == simpleRatingBar$Gravity2) {
            float f7 = f5 + f2;
            canvas.drawRect(f2, f3, (0.02f * f6) + f7, f3 + f6, this.z);
            float f8 = this.u;
            canvas.drawRect(f7, f3, f2 + f8, f3 + f8, this.B);
        } else {
            canvas.drawRect((f2 + f6) - ((0.02f * f6) + f5), f3, f2 + f6, f3 + f6, this.z);
            float f9 = this.u;
            canvas.drawRect(f2, f3, (f2 + f9) - f5, f3 + f9, this.B);
        }
        if (this.t) {
            canvas.drawPath(this.D, f4 == 1.0f ? this.y : this.x);
        }
    }

    public final void d(int i2, int i3) {
        Bitmap bitmap = this.L;
        if (bitmap != null) {
            bitmap.recycle();
        }
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        this.L = bitmapCreateBitmap;
        bitmapCreateBitmap.eraseColor(0);
        this.K = new Canvas(this.L);
    }

    public final void e() {
        this.D = new Path();
        this.C = new CornerPathEffect(this.s);
        Paint paint = new Paint(5);
        this.w = paint;
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        this.w.setAntiAlias(true);
        this.w.setDither(true);
        Paint paint2 = this.w;
        Paint.Join join = Paint.Join.ROUND;
        paint2.setStrokeJoin(join);
        Paint paint3 = this.w;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        this.w.setColor(-16777216);
        this.w.setPathEffect(this.C);
        Paint paint4 = new Paint(5);
        this.x = paint4;
        Paint.Style style2 = Paint.Style.STROKE;
        paint4.setStyle(style2);
        this.x.setStrokeJoin(join);
        this.x.setStrokeCap(cap);
        this.x.setStrokeWidth(this.r);
        this.x.setPathEffect(this.C);
        Paint paint5 = new Paint(5);
        this.y = paint5;
        paint5.setStyle(style2);
        this.y.setStrokeJoin(join);
        this.y.setStrokeCap(cap);
        this.y.setStrokeWidth(this.r);
        this.y.setPathEffect(this.C);
        Paint paint6 = new Paint(5);
        this.B = paint6;
        paint6.setStyle(style);
        this.B.setAntiAlias(true);
        this.B.setDither(true);
        this.B.setStrokeJoin(join);
        this.B.setStrokeCap(cap);
        Paint paint7 = new Paint(5);
        this.z = paint7;
        paint7.setStyle(style);
        this.z.setAntiAlias(true);
        this.z.setDither(true);
        this.z.setStrokeJoin(join);
        this.z.setStrokeCap(cap);
        Paint paint8 = new Paint();
        this.A = paint8;
        paint8.setShadowLayer(100.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, -16777216);
        this.v = TypedValue.applyDimension(1, 30.0f, getResources().getDisplayMetrics());
    }

    public final float f(float f2) {
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            LogInstrumentation.w("SimpleRatingBar", String.format("Assigned rating is less than 0 (%f < 0), I will set it to exactly 0", Float.valueOf(f2)));
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if (f2 <= this.f81579j) {
            return f2;
        }
        LogInstrumentation.w("SimpleRatingBar", String.format("Assigned rating is greater than numberOfStars (%f > %d), I will set it to exactly numberOfStars", Float.valueOf(f2), Integer.valueOf(this.f81579j)));
        return this.f81579j;
    }

    public final void g(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, n.SimpleRatingBar);
        this.f81571a = typedArrayObtainStyledAttributes.getColor(n.SimpleRatingBar_srb_borderColor, getContext().getColor(in.swiggy.dls.componentkit.d.rating_fill_color));
        this.b = typedArrayObtainStyledAttributes.getColor(n.SimpleRatingBar_srb_selectedBorderColor, getContext().getColor(in.swiggy.dls.componentkit.d.rating_fill_color));
        this.f81572c = typedArrayObtainStyledAttributes.getColor(n.SimpleRatingBar_srb_fillColor, this.f81571a);
        this.f81574e = typedArrayObtainStyledAttributes.getColor(n.SimpleRatingBar_srb_starBackgroundColor, 0);
        this.f81573d = typedArrayObtainStyledAttributes.getColor(n.SimpleRatingBar_srb_backgroundColor, 0);
        this.f81575f = typedArrayObtainStyledAttributes.getColor(n.SimpleRatingBar_srb_pressedBorderColor, this.f81571a);
        this.f81576g = typedArrayObtainStyledAttributes.getColor(n.SimpleRatingBar_srb_pressedFillColor, this.f81572c);
        this.f81578i = typedArrayObtainStyledAttributes.getColor(n.SimpleRatingBar_srb_pressedStarBackgroundColor, this.f81574e);
        this.f81577h = typedArrayObtainStyledAttributes.getColor(n.SimpleRatingBar_srb_pressedBackgroundColor, this.f81573d);
        this.f81579j = typedArrayObtainStyledAttributes.getInteger(n.SimpleRatingBar_srb_numberOfStars, 5);
        this.f81580k = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.SimpleRatingBar_srb_starsSeparation, (int) TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics()));
        this.f81582m = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.SimpleRatingBar_srb_maxStarSize, Integer.MAX_VALUE);
        this.f81581l = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.SimpleRatingBar_srb_starSize, Integer.MAX_VALUE);
        this.n = typedArrayObtainStyledAttributes.getFloat(n.SimpleRatingBar_srb_stepSize, 0.1f);
        this.r = typedArrayObtainStyledAttributes.getFloat(n.SimpleRatingBar_srb_starBorderWidth, 5.0f);
        this.s = typedArrayObtainStyledAttributes.getFloat(n.SimpleRatingBar_srb_starCornerRadius, 6.0f);
        this.o = f(typedArrayObtainStyledAttributes.getFloat(n.SimpleRatingBar_srb_rating, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.p = typedArrayObtainStyledAttributes.getBoolean(n.SimpleRatingBar_srb_isIndicator, false);
        this.t = typedArrayObtainStyledAttributes.getBoolean(n.SimpleRatingBar_srb_drawBorderEnabled, true);
        this.q = SimpleRatingBar$Gravity.fromId(typedArrayObtainStyledAttributes.getInt(n.SimpleRatingBar_srb_gravity, SimpleRatingBar$Gravity.Left.id));
        typedArrayObtainStyledAttributes.recycle();
        int i2 = this.f81579j;
        if (i2 <= 0) {
            kotlinx.io.a.m("SimpleRatingBar initialized with invalid value for numberOfStars. Found %d, but should be greater than 0", new Object[]{Integer.valueOf(i2)});
            return;
        }
        float f2 = this.f81581l;
        if (f2 != 2.14748365E9f) {
            float f3 = this.f81582m;
            if (f3 != 2.14748365E9f && f2 > f3) {
                LogInstrumentation.w("SimpleRatingBar", String.format("Initialized with conflicting values: starSize is greater than maxStarSize (%f > %f). I will ignore maxStarSize", Float.valueOf(f2), Float.valueOf(this.f81582m)));
            }
        }
        float f4 = this.n;
        if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            kotlinx.io.a.m("SimpleRatingBar initialized with invalid value for stepSize. Found %f, but should be greater than 0", new Object[]{Float.valueOf(f4)});
            return;
        }
        float f5 = this.r;
        if (f5 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            kotlinx.io.a.m("SimpleRatingBar initialized with invalid value for starBorderWidth. Found %f, but should be greater than 0", new Object[]{Float.valueOf(f5)});
        } else {
            if (this.s >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return;
            }
            kotlinx.io.a.m("SimpleRatingBar initialized with invalid value for starCornerRadius. Found %f, but should be greater or equal than 0", new Object[]{Float.valueOf(f5)});
        }
    }

    public a getAnimationBuilder() {
        a aVar = new a();
        new BounceInterpolator();
        getNumberOfStars();
        return aVar;
    }

    public int getBorderColor() {
        return this.f81571a;
    }

    public int getFillColor() {
        return this.f81572c;
    }

    public SimpleRatingBar$Gravity getGravity() {
        return this.q;
    }

    public float getMaxStarSize() {
        return this.f81582m;
    }

    public int getNumberOfStars() {
        return this.f81579j;
    }

    public int getPressedBorderColor() {
        return this.f81575f;
    }

    public int getPressedFillColor() {
        return this.f81576g;
    }

    public int getPressedStarBackgroundColor() {
        return this.f81578i;
    }

    public float getRating() {
        return this.o;
    }

    public int getSelectedBorderColor() {
        return this.b;
    }

    public int getStarBackgroundColor() {
        return this.f81574e;
    }

    public float getStarBorderWidth() {
        return this.r;
    }

    public float getStarCornerRadius() {
        return this.s;
    }

    public float getStarSize() {
        return this.u;
    }

    public float getStarsSeparation() {
        return this.f81580k;
    }

    public float getStepSize() {
        return this.n;
    }

    public final void h(float f2) {
        if (this.q != SimpleRatingBar$Gravity.Left) {
            f2 = getWidth() - f2;
        }
        RectF rectF = this.I;
        float f3 = rectF.left;
        if (f2 < f3) {
            this.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            return;
        }
        float f4 = rectF.right;
        int i2 = this.f81579j;
        if (f2 > f4) {
            this.o = i2;
            return;
        }
        float fWidth = (i2 / rectF.width()) * (f2 - f3);
        this.o = fWidth;
        float f5 = this.n;
        float f6 = fWidth % f5;
        if (f6 < f5 / 4.0f) {
            float f7 = fWidth - f6;
            this.o = f7;
            this.o = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7);
        } else {
            float f8 = (fWidth - f6) + f5;
            this.o = f8;
            this.o = Math.min(this.f81579j, f8);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d dVar;
        super.onDraw(canvas);
        int height = getHeight();
        if (getWidth() == 0 || height == 0) {
            return;
        }
        Canvas canvas2 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        int i2 = 0;
        canvas2.drawColor(0, mode);
        boolean z = this.G;
        Paint paint = this.x;
        if (z) {
            paint.setColor(this.f81575f);
            this.y.setColor(this.b);
            this.z.setColor(this.f81576g);
            int i3 = this.f81576g;
            Paint paint2 = this.z;
            if (i3 != 0) {
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
            } else {
                paint2.setXfermode(new PorterDuffXfermode(mode));
            }
            this.B.setColor(this.f81578i);
            int i4 = this.f81578i;
            Paint paint3 = this.B;
            if (i4 != 0) {
                paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
            } else {
                paint3.setXfermode(new PorterDuffXfermode(mode));
            }
        } else {
            paint.setColor(this.f81571a);
            this.y.setColor(this.b);
            this.z.setColor(this.f81572c);
            int i5 = this.f81572c;
            Paint paint4 = this.z;
            if (i5 != 0) {
                paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
            } else {
                paint4.setXfermode(new PorterDuffXfermode(mode));
            }
            this.B.setColor(this.f81574e);
            int i6 = this.f81574e;
            Paint paint5 = this.B;
            if (i6 != 0) {
                paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
            } else {
                paint5.setXfermode(new PorterDuffXfermode(mode));
            }
        }
        SimpleRatingBar$Gravity simpleRatingBar$Gravity = this.q;
        SimpleRatingBar$Gravity simpleRatingBar$Gravity2 = SimpleRatingBar$Gravity.Left;
        Canvas canvas3 = this.K;
        float f2 = this.o;
        if (simpleRatingBar$Gravity == simpleRatingBar$Gravity2) {
            RectF rectF = this.I;
            float f3 = rectF.left;
            float f4 = rectF.top;
            float f5 = f3;
            float f6 = f2;
            while (i2 < this.f81579j) {
                if (f6 >= 1.0f) {
                    c(canvas3, f5, f4, 1.0f, SimpleRatingBar$Gravity.Left);
                    f6 -= 1.0f;
                } else {
                    c(canvas3, f5, f4, f6, SimpleRatingBar$Gravity.Left);
                    f6 = 0.0f;
                }
                f5 += this.f81580k + this.u;
                i2++;
            }
        } else {
            RectF rectF2 = this.I;
            float f7 = rectF2.right - this.u;
            float f8 = rectF2.top;
            float f9 = f7;
            float f10 = f2;
            while (i2 < this.f81579j) {
                if (f10 >= 1.0f) {
                    dVar = this;
                    dVar.c(canvas3, f9, f8, 1.0f, SimpleRatingBar$Gravity.Right);
                    f10 -= 1.0f;
                } else {
                    dVar = this;
                    dVar.c(canvas3, f9, f8, f10, SimpleRatingBar$Gravity.Right);
                    f10 = 0.0f;
                }
                f9 -= dVar.f81580k + dVar.u;
                i2++;
                this = dVar;
            }
        }
        d dVar2 = this;
        if (dVar2.G) {
            canvas.drawColor(dVar2.f81577h);
        } else {
            canvas.drawColor(dVar2.f81573d);
        }
        canvas.drawBitmap(dVar2.L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar2.A);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        float fMin;
        super.onLayout(z, i2, i3, i4, i5);
        int width = getWidth();
        int height = getHeight();
        float f2 = this.f81581l;
        if (f2 == 2.14748365E9f) {
            float f3 = this.f81582m;
            if (f3 != 2.14748365E9f) {
                float fB = b(f3, this.f81580k, this.f81579j, true);
                float fA = a(this.f81582m, true);
                if (fB >= width || fA >= height) {
                    float paddingLeft = (width - getPaddingLeft()) - getPaddingRight();
                    float f4 = this.f81580k;
                    int i6 = this.f81579j;
                    fMin = Math.min((paddingLeft - (f4 * (i6 - 1))) / i6, (height - getPaddingTop()) - getPaddingBottom());
                } else {
                    fMin = this.f81582m;
                }
            } else {
                float paddingLeft2 = (width - getPaddingLeft()) - getPaddingRight();
                float f5 = this.f81580k;
                int i7 = this.f81579j;
                fMin = Math.min((paddingLeft2 - (f5 * (i7 - 1))) / i7, (height - getPaddingTop()) - getPaddingBottom());
            }
            this.u = fMin;
        } else {
            this.u = f2;
        }
        float fB2 = b(this.u, this.f81580k, this.f81579j, false);
        float fA2 = a(this.u, false);
        float paddingLeft3 = ((((width - getPaddingLeft()) - getPaddingRight()) / 2) - (fB2 / 2.0f)) + getPaddingLeft();
        float paddingTop = ((((height - getPaddingTop()) - getPaddingBottom()) / 2) - (fA2 / 2.0f)) + getPaddingTop();
        RectF rectF = new RectF(paddingLeft3, paddingTop, fB2 + paddingLeft3, fA2 + paddingTop);
        this.I = rectF;
        float fWidth = rectF.width() * 0.05f;
        RectF rectF2 = this.I;
        this.J = new RectF(rectF2.left - fWidth, rectF2.top, rectF2.right + fWidth, rectF2.bottom);
        float f6 = this.u;
        float f7 = 0.2f * f6;
        float f8 = 0.32f * f6;
        float f9 = 0.5f * f6;
        float f10 = 0.05f * f6;
        float f11 = 0.03f * f6;
        float f12 = 0.35f * f6;
        float f13 = 0.3f * f6;
        float f14 = 0.6f * f6;
        float f15 = f6 - f11;
        float f16 = f6 - f10;
        this.H = new float[]{f11, f12, f11 + f8, f12, f9, f10, f15 - f8, f12, f15, f12, f6 - f13, f14, f6 - f7, f16, f9, f6 - (0.24f * f6), f7, f16, f13, f14};
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (mode != 1073741824) {
            float f2 = this.f81581l;
            if (mode == Integer.MIN_VALUE) {
                if (f2 != 2.14748365E9f) {
                    size = Math.min(b(f2, this.f81580k, this.f81579j, true), size);
                } else {
                    float f3 = this.f81582m;
                    if (f3 != 2.14748365E9f) {
                        size = Math.min(b(f3, this.f81580k, this.f81579j, true), size);
                    } else {
                        size = Math.min(b(this.v, this.f81580k, this.f81579j, true), size);
                    }
                }
            } else if (f2 != 2.14748365E9f) {
                size = b(f2, this.f81580k, this.f81579j, true);
            } else {
                float f4 = this.f81582m;
                if (f4 != 2.14748365E9f) {
                    size = b(f4, this.f81580k, this.f81579j, true);
                } else {
                    size = b(this.v, this.f81580k, this.f81579j, true);
                }
            }
        }
        float paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        float f5 = this.f81580k;
        int i4 = this.f81579j;
        float f6 = (paddingLeft - (f5 * (i4 - 1))) / i4;
        if (mode2 != 1073741824) {
            float f7 = this.f81581l;
            if (mode2 == Integer.MIN_VALUE) {
                if (f7 != 2.14748365E9f) {
                    size2 = Math.min(a(f7, true), size2);
                } else {
                    float f8 = this.f81582m;
                    size2 = f8 != 2.14748365E9f ? Math.min(a(f8, true), size2) : Math.min(a(f6, true), size2);
                }
            } else if (f7 != 2.14748365E9f) {
                size2 = a(f7, true);
            } else {
                float f9 = this.f81582m;
                size2 = f9 != 2.14748365E9f ? a(f9, true) : a(f6, true);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SimpleRatingBar$SavedState simpleRatingBar$SavedState = (SimpleRatingBar$SavedState) parcelable;
        super.onRestoreInstanceState(simpleRatingBar$SavedState.getSuperState());
        setRating(simpleRatingBar$SavedState.f81570a);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SimpleRatingBar$SavedState simpleRatingBar$SavedState = new SimpleRatingBar$SavedState(super.onSaveInstanceState());
        simpleRatingBar$SavedState.f81570a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        simpleRatingBar$SavedState.f81570a = getRating();
        return simpleRatingBar$SavedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        d(i2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0034  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        b bVar;
        if (!this.p) {
            int action = motionEvent.getAction() & 255;
            if (action != 0) {
                if (action == 1) {
                    float x = motionEvent.getX();
                    motionEvent.getY();
                    h(x);
                    View.OnClickListener onClickListener = this.F;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                } else if (action != 2) {
                    if (action == 3) {
                    }
                } else if (this.J.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.G = true;
                    float x2 = motionEvent.getX();
                    motionEvent.getY();
                    h(x2);
                } else {
                    if (this.G) {
                        bVar.a(this, this.o, true);
                    }
                    this.G = false;
                }
                b bVar2 = this.E;
                if (bVar2 != null) {
                    bVar2.a(this, this.o, true);
                }
                this.G = false;
            } else if (this.J.contains(motionEvent.getX(), motionEvent.getY())) {
                this.G = true;
                float x3 = motionEvent.getX();
                motionEvent.getY();
                h(x3);
            } else {
                if (this.G && (bVar = this.E) != null) {
                    bVar.a(this, this.o, true);
                }
                this.G = false;
            }
            invalidate();
            return true;
        }
        return false;
    }

    public void setBorderColor(int i2) {
        this.f81571a = i2;
        invalidate();
    }

    public void setDrawBorderEnabled(boolean z) {
        this.t = z;
        invalidate();
    }

    public void setFillColor(int i2) {
        this.f81572c = i2;
        invalidate();
    }

    public void setGravity(SimpleRatingBar$Gravity simpleRatingBar$Gravity) {
        this.q = simpleRatingBar$Gravity;
        invalidate();
    }

    public void setIndicator(boolean z) {
        this.p = z;
        this.G = false;
    }

    public void setMaxStarSize(float f2) {
        this.f81582m = f2;
        if (this.u > f2) {
            requestLayout();
            d(getWidth(), getHeight());
            invalidate();
        }
    }

    public void setNumberOfStars(int i2) {
        this.f81579j = i2;
        if (i2 <= 0) {
            kotlinx.io.a.m("SimpleRatingBar initialized with invalid value for numberOfStars. Found %d, but should be greater than 0", new Object[]{Integer.valueOf(i2)});
            return;
        }
        this.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        requestLayout();
        d(getWidth(), getHeight());
        invalidate();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.F = onClickListener;
    }

    public void setOnRatingBarChangeListener(b bVar) {
        this.E = bVar;
    }

    public void setPressedBorderColor(int i2) {
        this.f81575f = i2;
        invalidate();
    }

    public void setPressedFillColor(int i2) {
        this.f81576g = i2;
        invalidate();
    }

    public void setPressedStarBackgroundColor(int i2) {
        this.f81578i = i2;
        invalidate();
    }

    public void setRating(float f2) {
        this.o = f(f2);
        invalidate();
        b bVar = this.E;
        if (bVar != null) {
            bVar.a(this, f2, false);
        }
    }

    public void setSelectedBorderColor(int i2) {
        this.b = i2;
        invalidate();
    }

    public void setStarBackgroundColor(int i2) {
        this.f81574e = i2;
        invalidate();
    }

    public void setStarBorderWidth(float f2) {
        this.r = f2;
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            kotlinx.io.a.m("SimpleRatingBar initialized with invalid value for starBorderWidth. Found %f, but should be greater than 0", new Object[]{Float.valueOf(f2)});
            return;
        }
        this.x.setStrokeWidth(f2);
        this.y.setStrokeWidth(f2);
        invalidate();
    }

    public void setStarCornerRadius(float f2) {
        this.s = f2;
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            kotlinx.io.a.m("SimpleRatingBar initialized with invalid value for starCornerRadius. Found %f, but should be greater or equal than 0", new Object[]{Float.valueOf(f2)});
            return;
        }
        CornerPathEffect cornerPathEffect = new CornerPathEffect(f2);
        this.C = cornerPathEffect;
        this.x.setPathEffect(cornerPathEffect);
        this.y.setPathEffect(this.C);
        this.w.setPathEffect(this.C);
        invalidate();
    }

    public void setStarSize(float f2) {
        this.f81581l = f2;
        if (f2 != 2.14748365E9f) {
            float f3 = this.f81582m;
            if (f3 != 2.14748365E9f && f2 > f3) {
                LogInstrumentation.w("SimpleRatingBar", String.format("Initialized with conflicting values: starSize is greater than maxStarSize (%f > %f). I will ignore maxStarSize", Float.valueOf(f2), Float.valueOf(this.f81582m)));
            }
        }
        requestLayout();
        d(getWidth(), getHeight());
        invalidate();
    }

    public void setStarsSeparation(float f2) {
        this.f81580k = f2;
        requestLayout();
        d(getWidth(), getHeight());
        invalidate();
    }

    public void setStepSize(float f2) {
        this.n = f2;
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            invalidate();
        } else {
            kotlinx.io.a.m("SimpleRatingBar initialized with invalid value for stepSize. Found %f, but should be greater than 0", new Object[]{Float.valueOf(f2)});
        }
    }
}
