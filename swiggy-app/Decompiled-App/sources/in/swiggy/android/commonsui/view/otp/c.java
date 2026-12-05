package in.swiggy.android.commonsui.view.otp;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.View;
import in.swiggy.android.commons.validation.d;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.commonsui.ui.p;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends SwiggyEditTextView {
    public boolean A;
    public final long B;
    public float C;
    public float D;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f32867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f32868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AtomicBoolean f32869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f32870m;
    public int n;
    public int o;
    public float p;
    public float q;
    public int r;
    public int s;
    public final d t;
    public Paint u;
    public Paint v;
    public Paint w;
    public Paint x;
    public float y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f32867j = (int) e(60.0f);
        this.f32869l = new AtomicBoolean(false);
        this.f32870m = -1.0f;
        this.n = 6;
        this.p = e(3.0f);
        this.q = e(0.5f);
        this.r = context.getColor(f.inactivePinFieldColor);
        this.s = context.getColor(f.activePinFieldColor);
        d dVar = new d();
        this.t = dVar;
        this.u = new Paint();
        this.v = new Paint();
        this.w = new Paint();
        this.x = new Paint();
        this.y = e(10.0f);
        this.z = true;
        this.A = true;
        this.B = 500L;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.n)});
        setWillNotDraw(false);
        setMaxLines(1);
        this.u.setColor(this.r);
        this.u.setAntiAlias(true);
        this.u.setStyle(Paint.Style.STROKE);
        this.u.setStrokeWidth(this.p);
        this.v.setColor(getCurrentTextColor());
        this.v.setAntiAlias(true);
        this.v.setTextSize(getTextSize());
        Paint paint = this.v;
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        Paint paint2 = this.v;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.w.setColor(getHintTextColors().getDefaultColor());
        this.w.setAntiAlias(true);
        this.w.setTextSize(getTextSize());
        this.w.setTextAlign(align);
        this.w.setStyle(style);
        Paint paint3 = new Paint(this.u);
        this.x = paint3;
        paint3.setColor(this.s);
        this.x.setStrokeWidth(this.p);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, p.PinField, 0, 0);
            typedArrayObtainStyledAttributes.getClass();
            try {
                setNumberOfFields(typedArrayObtainStyledAttributes.getInt(p.PinField_noOfFields, this.n));
                setLineThickness(typedArrayObtainStyledAttributes.getDimension(p.PinField_lineThickness, this.q));
                setDistanceInBetween(typedArrayObtainStyledAttributes.getDimension(p.PinField_distanceInBetween, -1.0f));
                setFieldColor(typedArrayObtainStyledAttributes.getColor(p.PinField_fieldColor, this.r));
                setHighlightPaintColor(typedArrayObtainStyledAttributes.getColor(p.PinField_highlightColor, this.s));
                this.z = typedArrayObtainStyledAttributes.getBoolean(p.PinField_highlightEnabled, this.z);
                setCustomBackground(typedArrayObtainStyledAttributes.getBoolean(p.PinField_isCustomBackground, false));
                setCursorEnabled(typedArrayObtainStyledAttributes.getBoolean(p.PinField_isCursorEnabled, false));
                this.A = typedArrayObtainStyledAttributes.getBoolean(p.PinField_highlightSingleFieldMode, false);
                this.v.setTypeface(getTypeface());
                typedArrayObtainStyledAttributes.recycle();
                String string = getResources().getString(n.enter_otp);
                string.getClass();
                dVar.c(new in.swiggy.android.commons.validation.b(string, false));
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
    }

    public static float e(float f2) {
        return f2 * Resources.getSystem().getDisplayMetrics().density;
    }

    public final void f() {
        AtomicBoolean atomicBoolean = this.f32869l;
        if (atomicBoolean == null || !atomicBoolean.get()) {
            return;
        }
        this.f32869l.set(false);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(26)
    public int getAutofillType() {
        return 0;
    }

    public final Integer getCurrentTouchPosition() {
        return this.f32868k;
    }

    public final long getCursorTimeout() {
        return this.B;
    }

    public float getDefaultDistanceInBetween() {
        return this.o / (this.n - 1);
    }

    public final float getDistanceInBetween() {
        return this.f32870m;
    }

    public final int getFieldColor() {
        return this.r;
    }

    @NotNull
    public final Paint getFieldPaint() {
        return this.u;
    }

    public final float getHighLightThickness() {
        return this.p;
    }

    @NotNull
    public final Paint getHighlightPaint() {
        return this.x;
    }

    public final int getHighlightPaintColor() {
        return this.s;
    }

    public final boolean getHighlightSingleFieldMode() {
        return this.A;
    }

    @NotNull
    public final Paint getHintPaint() {
        return this.w;
    }

    public final float getLineThickness() {
        return this.q;
    }

    public final int getNumberOfFields() {
        return this.n;
    }

    @NotNull
    public final d getOtpFieldValidator() {
        return this.t;
    }

    @NotNull
    public final AtomicBoolean getSelectAll() {
        return this.f32869l;
    }

    public final int getSingleFieldWidth() {
        return this.o;
    }

    @NotNull
    public final Paint getTextPaint() {
        return this.v;
    }

    public final float getXPos() {
        return this.C;
    }

    public final float getYPadding() {
        return this.y;
    }

    public final float getYPos() {
        return this.D;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onCheckIsTextEditor() {
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        int iMin = this.f32867j * this.n;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, size);
        } else if (mode == 1073741824) {
            iMin = size;
        }
        int iMin2 = iMin / this.n;
        this.o = iMin2;
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (mode2 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, size2);
        } else if (mode2 == 1073741824) {
            iMin2 = size2;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.widget.TextView
    public final void onSelectionChanged(int i2, int i3) {
        AtomicBoolean atomicBoolean;
        int i4 = this.n;
        if (i4 > 0 && (atomicBoolean = this.f32869l) != null) {
            if (i2 == i4 && i3 == i4) {
                atomicBoolean.set(false);
                invalidate();
            } else if (i2 == 0 && i3 == i4) {
                atomicBoolean.set(true);
                invalidate();
            } else {
                atomicBoolean.set(false);
            }
        }
        super.onSelectionChanged(i2, i3);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        if (charSequence == null || charSequence.length() == 0 || this.n <= 0 || charSequence.length() != this.n) {
            this.f32868k = Integer.valueOf(i2);
        } else {
            this.f32868k = null;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.view.View
    public final void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
    }

    public final void setCurrentTouchPosition(Integer num) {
        this.f32868k = num;
    }

    public final void setCursorEnabled(boolean z) {
        invalidate();
    }

    public final void setCustomBackground(boolean z) {
        if (z) {
            return;
        }
        setBackgroundResource(f.pinFieldLibraryTransparent);
    }

    public final void setDistanceInBetween(float f2) {
        this.f32870m = f2;
        requestLayout();
        invalidate();
    }

    public final void setFieldColor(int i2) {
        this.r = i2;
        this.u.setColor(i2);
        invalidate();
    }

    public final void setFieldPaint(@NotNull Paint paint) {
        paint.getClass();
        this.u = paint;
    }

    public final void setHighLightThickness(float f2) {
        this.p = f2;
    }

    public final void setHighlightEnabled(boolean z) {
        this.z = z;
    }

    public final void setHighlightPaint(@NotNull Paint paint) {
        paint.getClass();
        this.x = paint;
    }

    public final void setHighlightPaintColor(int i2) {
        this.s = i2;
        this.x.setColor(i2);
        invalidate();
    }

    public final void setHighlightSingleFieldMode(boolean z) {
        this.A = z;
    }

    public final void setHintPaint(@NotNull Paint paint) {
        paint.getClass();
        this.w = paint;
    }

    public final void setLineThickness(float f2) {
        this.q = f2;
        this.u.setStrokeWidth(f2);
        this.x.setStrokeWidth(this.p);
        invalidate();
    }

    public final void setNumberOfFields(int i2) {
        this.n = i2;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.n)});
        invalidate();
    }

    public final void setSelectAll(@NotNull AtomicBoolean atomicBoolean) {
        atomicBoolean.getClass();
        this.f32869l = atomicBoolean;
    }

    public final void setSingleFieldWidth(int i2) {
        this.o = i2;
    }

    public final void setTextPaint(@NotNull Paint paint) {
        paint.getClass();
        this.v = paint;
    }

    @Override // android.view.View
    public final void setWillNotDraw(boolean z) {
        super.setWillNotDraw(z);
    }

    public final void setXPos(float f2) {
        this.C = f2;
    }

    public final void setYPadding(float f2) {
        this.y = f2;
    }

    public final void setYPos(float f2) {
        this.D = f2;
    }
}
