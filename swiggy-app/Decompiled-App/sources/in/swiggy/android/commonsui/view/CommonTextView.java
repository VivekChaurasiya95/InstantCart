package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.fonts.Font;

/* JADX INFO: loaded from: classes4.dex */
public class CommonTextView extends AppCompatTextView implements f {
    public static final Paint t = new Paint(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.emoji.widget.c f32708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f32709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f32710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f32711k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f32712l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f32713m;
    public final Path n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public boolean s;

    public CommonTextView(Context context) {
        super(context);
        this.f32709i = 0.5f;
        this.f32710j = 0.8f;
        this.f32711k = 1;
        this.f32712l = 4;
        this.f32713m = false;
        this.n = new Path();
        this.o = false;
        this.p = 0;
        this.q = 3;
        this.r = 0;
        this.s = true;
        if (isInEditMode()) {
            return;
        }
        q(null);
    }

    private androidx.emoji.widget.c getEmojiTextViewHelper() {
        if (this.f32708h == null && in.swiggy.android.commonsui.utils.j.f32649a.get()) {
            this.f32708h = new androidx.emoji.widget.c(this);
        }
        return this.f32708h;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f32713m) {
            return;
        }
        setVisibility(this.p);
        setGravity(this.q);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f32713m = false;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.f32713m) {
            super.onDraw(canvas);
            return;
        }
        Path path = this.n;
        path.reset();
        int paddingLeft = getPaddingLeft();
        int i2 = 0;
        if (!this.s) {
            paddingLeft = 0;
        }
        int width = (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * this.f32709i);
        int i3 = this.r;
        if (width < i3) {
            width = i3;
        }
        int lineHeight = (int) (((getLineHeight() - getLineSpacingExtra()) / getLineSpacingMultiplier()) * this.f32710j);
        Paint paint = t;
        paint.setStrokeWidth(lineHeight);
        int iA = (int) androidx.camera.camera2.internal.l.a(1.0f, this.f32710j, 2.0f, (getLineSpacingMultiplier() * getPaddingTop()) + (lineHeight / 2));
        float f2 = paddingLeft;
        path.moveTo(f2, iA);
        while (true) {
            int i4 = this.f32711k;
            if (i2 >= i4) {
                canvas.drawPath(path, paint);
                return;
            }
            if (i2 != 0 && i2 == i4 - 1) {
                width /= 2;
            }
            path.rLineTo(width, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            iA = (int) (((1.0f - this.f32710j) / 2.0f) + getLineHeight() + iA);
            path.moveTo(f2, iA);
            i2++;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (!this.f32713m) {
            super.onMeasure(i2, i3);
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int lineHeight = getLineHeight();
        int paddingEnd = getPaddingEnd() + getPaddingStart() + this.r;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + (getLineHeight() * this.f32711k);
        if (measuredWidth < this.r) {
            measuredWidth = paddingEnd;
        }
        if (lineHeight < paddingBottom) {
            lineHeight = paddingBottom;
        }
        setMeasuredDimension(measuredWidth, lineHeight);
    }

    public final void q(AttributeSet attributeSet) {
        CommonTextView commonTextView;
        TransformationMethod transformationMethod;
        androidx.emoji.widget.c emojiTextViewHelper = getEmojiTextViewHelper();
        if (emojiTextViewHelper != null && (transformationMethod = (commonTextView = (CommonTextView) emojiTextViewHelper.f10560a.b).getTransformationMethod()) != null && !(transformationMethod instanceof PasswordTransformationMethod)) {
            if (!(transformationMethod instanceof androidx.emoji.widget.d)) {
                transformationMethod = new androidx.emoji.widget.d(transformationMethod);
            }
            commonTextView.setTransformationMethod(transformationMethod);
        }
        this.p = getVisibility();
        this.q = getGravity();
        int color = getContext().getColor(in.swiggy.android.commonsui.ui.f.pale_grey);
        Paint paint = t;
        paint.setColor(color);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        setWillNotDraw(false);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, in.swiggy.android.commonsui.ui.p.CommonTextView);
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonTextView_swiggyFont)) {
                setTypeface(Font.values()[typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.CommonTextView_swiggyFont, Font.Regular.ordinal())]);
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonTextView_loaderWidthFraction)) {
                setLoaderWidthFraction(typedArrayObtainStyledAttributes.getFloat(in.swiggy.android.commonsui.ui.p.CommonTextView_loaderWidthFraction, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonTextView_loaderHeightFraction)) {
                setLoaderHeightFraction(typedArrayObtainStyledAttributes.getFloat(in.swiggy.android.commonsui.ui.p.CommonTextView_loaderHeightFraction, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonTextView_visibilityWhenLoading)) {
                setVisibilityWhenLoading(typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.CommonTextView_visibilityWhenLoading, 4));
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonTextView_minWidthWhenLoading)) {
                this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(in.swiggy.android.commonsui.ui.p.CommonTextView_minWidthWhenLoading, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonTextView_lineCountWhenLoading)) {
                this.f32711k = typedArrayObtainStyledAttributes.getInt(in.swiggy.android.commonsui.ui.p.CommonTextView_lineCountWhenLoading, 1);
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonTextView_loadingColor)) {
                paint.setColor(typedArrayObtainStyledAttributes.getColor(in.swiggy.android.commonsui.ui.p.CommonTextView_loadingColor, getContext().getColor(in.swiggy.android.commonsui.ui.f.pale_grey)));
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonTextView_considerPaddingLeft)) {
                this.s = typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.commonsui.ui.p.CommonTextView_considerPaddingLeft, true);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        androidx.emoji.widget.c emojiTextViewHelper = getEmojiTextViewHelper();
        if (emojiTextViewHelper != null) {
            com.airbnb.lottie.network.f fVar = emojiTextViewHelper.f10560a;
            if (!z) {
                fVar.getClass();
                return;
            }
            CommonTextView commonTextView = (CommonTextView) fVar.b;
            TransformationMethod transformationMethod = commonTextView.getTransformationMethod();
            if (transformationMethod == null || (transformationMethod instanceof PasswordTransformationMethod)) {
                return;
            }
            if (!(transformationMethod instanceof androidx.emoji.widget.d)) {
                transformationMethod = new androidx.emoji.widget.d(transformationMethod);
            }
            commonTextView.setTransformationMethod(transformationMethod);
        }
    }

    @Override // in.swiggy.android.commonsui.view.f
    public void setContentLoading(boolean z) {
        this.f32713m = z;
        if (!z) {
            requestLayout();
            setVisibility(this.p);
            setGravity(this.q);
            return;
        }
        if (this.f32712l == 0 && getMeasuredWidth() < this.r) {
            requestLayout();
        }
        this.o = true;
        setVisibility(this.f32712l);
        setGravity(3);
        this.o = false;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        androidx.emoji.widget.c emojiTextViewHelper = getEmojiTextViewHelper();
        if (emojiTextViewHelper == null) {
            super.setFilters(inputFilterArr);
            return;
        }
        com.airbnb.lottie.network.f fVar = emojiTextViewHelper.f10560a;
        fVar.getClass();
        int length = inputFilterArr.length;
        for (InputFilter inputFilter : inputFilterArr) {
            if (inputFilter instanceof androidx.emoji.widget.b) {
                super.setFilters(inputFilterArr);
            }
        }
        InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
        System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
        inputFilterArr2[length] = (androidx.emoji.widget.b) fVar.f14457c;
        inputFilterArr = inputFilterArr2;
        super.setFilters(inputFilterArr);
    }

    @Override // android.widget.TextView
    public void setGravity(int i2) {
        if (!this.o) {
            this.q = i2;
        }
        super.setGravity(i2);
    }

    public void setLoaderHeightFraction(float f2) {
        this.f32710j = f2;
    }

    public void setLoaderWidthFraction(float f2) {
        this.f32709i = f2;
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i2) {
        super.setTextAppearance(getContext(), i2);
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(i2, in.swiggy.android.commonsui.ui.p.CommonTextView);
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonTextView_swiggyFont)) {
                setTypeface(Font.values()[typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.CommonTextView_swiggyFont, Font.Regular.ordinal())]);
            }
        } catch (Throwable th) {
            w.l("CommonTextView", th);
        }
    }

    public void setTypeface(Font font) {
        setTypeface(in.swiggy.android.commonsui.view.fonts.d.b.e(getContext(), font));
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        if (!this.o) {
            this.p = i2;
        }
        super.setVisibility(i2);
    }

    public void setVisibilityWhenLoading(int i2) {
        this.f32712l = i2;
    }

    public CommonTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32709i = 0.5f;
        this.f32710j = 0.8f;
        this.f32711k = 1;
        this.f32712l = 4;
        this.f32713m = false;
        this.n = new Path();
        this.o = false;
        this.p = 0;
        this.q = 3;
        this.r = 0;
        this.s = true;
        if (isInEditMode()) {
            return;
        }
        q(attributeSet);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(i2, in.swiggy.android.commonsui.ui.p.CommonTextView);
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonTextView_swiggyFont)) {
                setTypeface(Font.values()[typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.CommonTextView_swiggyFont, Font.Regular.ordinal())]);
            }
        } catch (Throwable th) {
            w.l("CommonTextView", th);
        }
    }

    public CommonTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f32709i = 0.5f;
        this.f32710j = 0.8f;
        this.f32711k = 1;
        this.f32712l = 4;
        this.f32713m = false;
        this.n = new Path();
        this.o = false;
        this.p = 0;
        this.q = 3;
        this.r = 0;
        this.s = true;
        if (isInEditMode()) {
            return;
        }
        q(attributeSet);
    }
}
