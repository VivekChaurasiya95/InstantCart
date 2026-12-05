package in.swiggy.dls.componentkit.progresswheel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import defpackage.w;
import in.swiggy.dls.componentkit.n;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class DlsCkProgressWheel extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f81539a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f81540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f81543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f81544g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f81545h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final double f81546i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f81547j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f81548k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f81549l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f81550m;
    public int n;
    public final Paint o;
    public final Paint p;
    public RectF q;
    public float r;
    public long s;
    public boolean t;
    public float u;
    public float v;
    public boolean w;
    public final boolean x;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/componentkit/progresswheel/DlsCkProgressWheel$WheelSavedState;", "Landroid/view/View$BaseSavedState;", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class WheelSavedState extends View.BaseSavedState {

        @NotNull
        public static final Parcelable.Creator<WheelSavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f81551a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f81552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f81553d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f81554e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f81555f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f81556g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f81557h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f81558i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f81559j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f81560k;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            super.writeToParcel(parcel, i2);
            parcel.writeFloat(this.f81551a);
            parcel.writeFloat(this.b);
            parcel.writeByte(this.f81552c ? (byte) 1 : (byte) 0);
            parcel.writeFloat(this.f81553d);
            parcel.writeInt(this.f81554e);
            parcel.writeInt(this.f81555f);
            parcel.writeInt(this.f81556g);
            parcel.writeInt(this.f81557h);
            parcel.writeInt(this.f81558i);
            parcel.writeByte(this.f81559j ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f81560k ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsCkProgressWheel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f81539a = 16;
        this.b = 270;
        this.f81540c = 200L;
        this.f81541d = 28;
        this.f81542e = 4;
        this.f81543f = 4;
        this.f81546i = 460.0d;
        this.f81548k = true;
        this.f81550m = -1442840576;
        this.n = 16777215;
        this.o = new Paint();
        this.p = new Paint();
        this.q = new RectF();
        this.r = 230.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.DlsCkProgressWheel);
        typedArrayObtainStyledAttributes.getClass();
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.f81542e = (int) TypedValue.applyDimension(1, this.f81542e, displayMetrics);
        this.f81543f = (int) TypedValue.applyDimension(1, this.f81543f, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, this.f81541d, displayMetrics);
        this.f81541d = iApplyDimension;
        this.f81541d = (int) typedArrayObtainStyledAttributes.getDimension(n.DlsCkProgressWheel_dls_ck_matProg_circleRadius, iApplyDimension);
        this.f81544g = typedArrayObtainStyledAttributes.getBoolean(n.DlsCkProgressWheel_dls_ck_matProg_fillRadius, false);
        this.f81542e = (int) typedArrayObtainStyledAttributes.getDimension(n.DlsCkProgressWheel_dls_ck_matProg_barWidth, this.f81542e);
        this.f81543f = (int) typedArrayObtainStyledAttributes.getDimension(n.DlsCkProgressWheel_dls_ck_matProg_rimWidth, this.f81543f);
        this.r = typedArrayObtainStyledAttributes.getFloat(n.DlsCkProgressWheel_dls_ck_matProg_spinSpeed, this.r / 360.0f) * 360.0f;
        this.f81546i = typedArrayObtainStyledAttributes.getInt(n.DlsCkProgressWheel_dls_ck_matProg_barSpinCycleTime, (int) this.f81546i);
        this.f81550m = typedArrayObtainStyledAttributes.getColor(n.DlsCkProgressWheel_dls_ck_matProg_barColor, this.f81550m);
        this.n = typedArrayObtainStyledAttributes.getColor(n.DlsCkProgressWheel_dls_ck_matProg_rimColor, this.n);
        this.t = typedArrayObtainStyledAttributes.getBoolean(n.DlsCkProgressWheel_dls_ck_matProg_linearProgress, false);
        if (typedArrayObtainStyledAttributes.getBoolean(n.DlsCkProgressWheel_dls_ck_matProg_progressIndeterminate, false)) {
            this.s = SystemClock.uptimeMillis();
            this.w = true;
            invalidate();
        }
        typedArrayObtainStyledAttributes.recycle();
        this.x = !(Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final void a() {
        int i2 = this.f81550m;
        Paint paint = this.o;
        paint.setColor(i2);
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(this.f81542e);
        int i3 = this.n;
        Paint paint2 = this.p;
        paint2.setColor(i3);
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setStrokeWidth(this.f81543f);
    }

    public final int getBarColor() {
        return this.f81550m;
    }

    public final int getBarWidth() {
        return this.f81542e;
    }

    public final int getCircleRadius() {
        return this.f81541d;
    }

    public final float getProgress() {
        if (this.w) {
            return -1.0f;
        }
        return this.u / 360.0f;
    }

    public final int getRimColor() {
        return this.n;
    }

    public final int getRimWidth() {
        return this.f81543f;
    }

    public final float getSpinSpeed() {
        return this.r / 360.0f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fPow;
        float f2;
        canvas.getClass();
        super.onDraw(canvas);
        canvas.drawArc(this.q, 360.0f, 360.0f, false, this.p);
        if (this.x) {
            boolean z = this.w;
            Paint paint = this.o;
            boolean z2 = true;
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.s;
                float f3 = (jUptimeMillis * this.r) / 1000.0f;
                long j2 = this.f81549l;
                long j3 = this.f81540c;
                int i2 = this.f81539a;
                if (j2 >= j3) {
                    double d2 = this.f81545h + jUptimeMillis;
                    this.f81545h = d2;
                    double d3 = this.f81546i;
                    if (d2 > d3) {
                        this.f81545h = d2 - d3;
                        this.f81549l = 0L;
                        this.f81548k = !this.f81548k;
                    }
                    float fCos = (((float) Math.cos(((this.f81545h / d3) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
                    float f4 = this.b - i2;
                    if (this.f81548k) {
                        this.f81547j = fCos * f4;
                    } else {
                        float f5 = (1.0f - fCos) * f4;
                        this.u = (this.f81547j - f5) + this.u;
                        this.f81547j = f5;
                    }
                } else {
                    this.f81549l = j2 + jUptimeMillis;
                }
                float f6 = this.u + f3;
                this.u = f6;
                if (f6 > 360.0f) {
                    this.u = f6 - 360.0f;
                }
                this.s = SystemClock.uptimeMillis();
                float f7 = this.u - 90.0f;
                float f8 = i2 + this.f81547j;
                if (isInEditMode()) {
                    f8 = 135.0f;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    f2 = f7;
                }
                canvas.drawArc(this.q, f2, f8, false, paint);
            } else {
                if (this.u == this.v) {
                    z2 = false;
                } else {
                    this.u = Math.min(this.u + (((SystemClock.uptimeMillis() - this.s) / 1000.0f) * this.r), this.v);
                    this.s = SystemClock.uptimeMillis();
                }
                float fPow2 = this.u;
                if (this.t) {
                    fPow = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    fPow = ((float) (1.0d - Math.pow(1.0f - (fPow2 / 360.0f), 4.0d))) * 360.0f;
                    fPow2 = ((float) (1.0d - Math.pow(1.0f - (this.u / 360.0f), 2.0d))) * 360.0f;
                }
                canvas.drawArc(this.q, fPow - 90.0f, isInEditMode() ? 360.0f : fPow2, false, paint);
            }
            if (z2) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int paddingRight = getPaddingRight() + getPaddingLeft() + this.f81541d;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + this.f81541d;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (mode == Integer.MIN_VALUE) {
            paddingRight = Math.min(paddingRight, size);
        } else if (mode == 1073741824) {
            paddingRight = size;
        }
        if (mode2 == 1073741824 || mode == 1073741824) {
            paddingBottom = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            paddingBottom = Math.min(paddingBottom, size2);
        }
        setMeasuredDimension(paddingRight, paddingBottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        parcelable.getClass();
        if (!(parcelable instanceof WheelSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        WheelSavedState wheelSavedState = (WheelSavedState) parcelable;
        super.onRestoreInstanceState(wheelSavedState.getSuperState());
        this.u = wheelSavedState.f81551a;
        this.v = wheelSavedState.b;
        this.w = wheelSavedState.f81552c;
        this.r = wheelSavedState.f81553d;
        this.f81542e = wheelSavedState.f81554e;
        this.f81550m = wheelSavedState.f81555f;
        this.f81543f = wheelSavedState.f81556g;
        this.n = wheelSavedState.f81557h;
        this.f81541d = wheelSavedState.f81558i;
        this.t = wheelSavedState.f81559j;
        this.f81544g = wheelSavedState.f81560k;
        this.s = SystemClock.uptimeMillis();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        WheelSavedState wheelSavedState = new WheelSavedState(super.onSaveInstanceState());
        wheelSavedState.f81551a = this.u;
        wheelSavedState.b = this.v;
        wheelSavedState.f81552c = this.w;
        wheelSavedState.f81553d = this.r;
        wheelSavedState.f81554e = this.f81542e;
        wheelSavedState.f81555f = this.f81550m;
        wheelSavedState.f81556g = this.f81543f;
        wheelSavedState.f81557h = this.n;
        wheelSavedState.f81558i = this.f81541d;
        wheelSavedState.f81559j = this.t;
        wheelSavedState.f81560k = this.f81544g;
        return wheelSavedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        RectF rectF;
        super.onSizeChanged(i2, i3, i4, i5);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        if (this.f81544g) {
            int i6 = this.f81542e;
            rectF = new RectF(paddingLeft + i6, paddingTop + i6, (i2 - paddingRight) - i6, (i3 - paddingBottom) - i6);
        } else {
            int i7 = (i2 - paddingLeft) - paddingRight;
            int iMin = Math.min(Math.min(i7, (i3 - paddingBottom) - paddingTop), (this.f81541d * 2) - (this.f81542e * 2));
            int iA = w.a(i7, iMin, 2, paddingLeft);
            int i8 = ((((i3 - paddingTop) - paddingBottom) - iMin) / 2) + paddingTop;
            int i9 = this.f81542e;
            rectF = new RectF(iA + i9, i8 + i9, (iA + iMin) - i9, (i8 + iMin) - i9);
        }
        this.q = rectF;
        a();
        invalidate();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        view.getClass();
        super.onVisibilityChanged(view, i2);
        if (i2 == 0) {
            this.s = SystemClock.uptimeMillis();
        }
    }

    public final void setBarColor(int i2) {
        this.f81550m = i2;
        a();
        if (this.w) {
            return;
        }
        invalidate();
    }

    public final void setBarStrokeCap(@NotNull Paint.Cap cap) {
        cap.getClass();
        this.o.setStrokeCap(cap);
        invalidate();
    }

    public final void setBarWidth(int i2) {
        this.f81542e = i2;
        if (this.w) {
            return;
        }
        invalidate();
    }

    public final void setCallback(a aVar) {
    }

    public final void setCircleRadius(int i2) {
        this.f81541d = i2;
        if (this.w) {
            return;
        }
        invalidate();
    }

    public final void setInstantProgress(float f2) {
        if (this.w) {
            this.u = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.w = false;
        }
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        } else if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = 0.0f;
        }
        if (f2 == this.v) {
            return;
        }
        float fMin = Math.min(f2 * 360.0f, 360.0f);
        this.v = fMin;
        this.u = fMin;
        this.s = SystemClock.uptimeMillis();
        invalidate();
    }

    public final void setLinearProgress(boolean z) {
        this.t = z;
        if (this.w) {
            return;
        }
        invalidate();
    }

    public final void setProgress(float f2) {
        if (this.w) {
            this.u = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.w = false;
        }
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        } else if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = 0.0f;
        }
        float f3 = this.v;
        if (f2 == f3) {
            return;
        }
        if (this.u == f3) {
            this.s = SystemClock.uptimeMillis();
        }
        this.v = Math.min(f2 * 360.0f, 360.0f);
        invalidate();
    }

    public final void setRimColor(int i2) {
        this.n = i2;
        a();
        if (this.w) {
            return;
        }
        invalidate();
    }

    public final void setRimWidth(int i2) {
        this.f81543f = i2;
        if (this.w) {
            return;
        }
        invalidate();
    }

    public final void setSpinSpeed(float f2) {
        this.r = f2 * 360.0f;
    }

    public DlsCkProgressWheel(Context context) {
        super(context);
        this.f81539a = 16;
        this.b = 270;
        this.f81540c = 200L;
        this.f81541d = 28;
        this.f81542e = 4;
        this.f81543f = 4;
        this.f81546i = 460.0d;
        this.f81548k = true;
        this.f81550m = -1442840576;
        this.n = 16777215;
        this.o = new Paint();
        this.p = new Paint();
        this.q = new RectF();
        this.r = 230.0f;
        this.x = true ^ (Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }
}
