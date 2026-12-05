package org.npci.upi.security.pinactivitycomponent.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.EditText;
import androidx.core.view.x0;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.Locale;
import java.util.WeakHashMap;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public class FormItemEditText extends EditText {
    private int[][] A;
    private int[] B;
    private ColorStateList C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f90761a;
    private StringBuilder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f90762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f90763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f90764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f90765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f90766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f90767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f90768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RectF[] f90769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float[] f90770k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Paint f90771l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Paint f90772m;
    private Paint n;
    private Drawable o;
    private Rect p;
    private boolean q;
    private View.OnClickListener r;
    private a s;
    private boolean t;
    private float u;
    private float v;
    private Paint w;
    private boolean x;
    private boolean y;
    private ColorStateList z;

    public interface a {
        void a(CharSequence charSequence);
    }

    public FormItemEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f90761a = null;
        this.b = null;
        this.f90762c = null;
        this.f90763d = 0;
        this.f90764e = 24.0f;
        this.f90766g = 4.0f;
        this.f90767h = 8.0f;
        this.f90768i = 4;
        this.p = new Rect();
        this.q = false;
        this.s = null;
        this.u = 1.0f;
        this.v = 2.0f;
        this.x = false;
        this.y = false;
        this.A = new int[][]{new int[]{R.attr.state_selected}, new int[]{R.attr.state_active}, new int[]{R.attr.state_focused}, new int[]{-16842908}};
        this.B = new int[]{-16711936, -65536, -16777216, -7829368};
        this.C = new ColorStateList(this.A, this.B);
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        this.u = a(this.u);
        this.v = a(this.v);
        this.f90764e = a(this.f90764e);
        this.f90767h = a(this.f90767h);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText, 0, 0);
        try {
            TypedValue typedValue = new TypedValue();
            typedArrayObtainStyledAttributes.getValue(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinAnimationType, typedValue);
            this.f90763d = typedValue.data;
            this.f90761a = typedArrayObtainStyledAttributes.getString(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinCharacterMask);
            this.f90762c = typedArrayObtainStyledAttributes.getString(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinRepeatedHint);
            this.u = typedArrayObtainStyledAttributes.getDimension(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinLineStroke, this.u);
            this.v = typedArrayObtainStyledAttributes.getDimension(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinLineStrokeSelected, this.v);
            this.t = typedArrayObtainStyledAttributes.getBoolean(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinLineStrokeCentered, false);
            this.f90765f = typedArrayObtainStyledAttributes.getDimension(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinCharacterSize, b.DEFAULT_ASPECT_RATIO);
            this.f90764e = typedArrayObtainStyledAttributes.getDimension(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinCharacterSpacing, this.f90764e);
            this.f90767h = typedArrayObtainStyledAttributes.getDimension(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinTextBottomPadding, this.f90767h);
            this.q = typedArrayObtainStyledAttributes.getBoolean(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinBackgroundIsSquare, this.q);
            this.o = typedArrayObtainStyledAttributes.getDrawable(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinBackgroundDrawable);
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(org.npci.upi.security.pinactivitycomponent.R.styleable.FormItemEditText_pinLineColors);
            if (colorStateList != null) {
                this.C = colorStateList;
            }
            typedArrayObtainStyledAttributes.recycle();
            this.f90771l = new Paint(getPaint());
            this.f90772m = new Paint(getPaint());
            this.n = new Paint(getPaint());
            Paint paint = new Paint(getPaint());
            this.w = paint;
            paint.setStrokeWidth(this.u);
            setFontSize(this.f90765f);
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(org.npci.upi.security.pinactivitycomponent.R.attr.colorControlActivated, typedValue2, true);
            int i2 = typedValue2.data;
            int[] iArr = this.B;
            iArr[0] = i2;
            iArr[1] = -7829368;
            iArr[2] = -7829368;
            setBackgroundResource(0);
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLength", 4);
            this.f90768i = attributeIntValue;
            this.f90766g = attributeIntValue;
            super.setOnClickListener(new View.OnClickListener() { // from class: org.npci.upi.security.pinactivitycomponent.widget.FormItemEditText.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    FormItemEditText formItemEditText = FormItemEditText.this;
                    formItemEditText.setSelection(formItemEditText.getText().length());
                    if (FormItemEditText.this.r != null) {
                        FormItemEditText.this.r.onClick(view);
                    }
                }
            });
            super.setOnLongClickListener(new View.OnLongClickListener() { // from class: org.npci.upi.security.pinactivitycomponent.widget.FormItemEditText.2
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    FormItemEditText formItemEditText = FormItemEditText.this;
                    formItemEditText.setSelection(formItemEditText.getText().length());
                    return true;
                }
            });
            if (((getInputType() & 128) == 128 && TextUtils.isEmpty(this.f90761a)) || ((getInputType() & 16) == 16 && TextUtils.isEmpty(this.f90761a))) {
                this.f90761a = "●";
            }
            if (!TextUtils.isEmpty(this.f90761a)) {
                this.b = getMaskChars();
            }
            getPaint().getTextBounds(CLConstants.SALT_DELIMETER, 0, 1, this.p);
            this.x = this.f90763d > -1;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private void b(boolean z, boolean z2) {
        if (this.y) {
            this.o.setState(new int[]{R.attr.state_active});
            return;
        }
        boolean zIsFocused = isFocused();
        Drawable drawable = this.o;
        if (!zIsFocused) {
            drawable.setState(new int[]{-16842908});
            return;
        }
        drawable.setState(new int[]{R.attr.state_focused});
        if (z2) {
            this.o.setState(new int[]{R.attr.state_focused, R.attr.state_selected});
        } else if (z) {
            this.o.setState(new int[]{R.attr.state_focused, R.attr.state_checked});
        }
    }

    private CharSequence getFullText() {
        return this.f90761a == null ? getText() : getMaskChars();
    }

    private StringBuilder getMaskChars() {
        if (this.b == null) {
            this.b = new StringBuilder();
        }
        int length = getText().length();
        while (true) {
            int length2 = this.b.length();
            StringBuilder sb = this.b;
            if (length2 == length) {
                return sb;
            }
            int length3 = sb.length();
            StringBuilder sb2 = this.b;
            if (length3 < length) {
                sb2.append(this.f90761a);
            } else {
                sb2.deleteCharAt(sb2.length() - 1);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        CharSequence charSequence;
        int i2;
        int i3;
        float f2;
        float f3;
        Paint paint;
        CharSequence fullText = getFullText();
        int length = fullText.length();
        float[] fArr = new float[length];
        getPaint().getTextWidths(fullText, 0, length, fArr);
        String str = this.f90762c;
        float f4 = b.DEFAULT_ASPECT_RATIO;
        if (str != null) {
            int length2 = str.length();
            float[] fArr2 = new float[length2];
            getPaint().getTextWidths(this.f90762c, fArr2);
            for (int i4 = 0; i4 < length2; i4++) {
                f4 += fArr2[i4];
            }
        }
        float f5 = f4;
        int i5 = 0;
        while (i5 < this.f90766g) {
            if (this.o != null) {
                b(i5 < length, i5 == length);
                Drawable drawable = this.o;
                RectF rectF = this.f90769j[i5];
                drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.o.draw(canvas);
            }
            float f6 = (this.f90765f / 2.0f) + this.f90769j[i5].left;
            if (length > i5) {
                if (this.x && i5 == length - 1) {
                    i3 = i5 + 1;
                    f2 = f6 - (fArr[i5] / 2.0f);
                    f3 = this.f90770k[i5];
                    paint = this.f90772m;
                } else {
                    i3 = i5 + 1;
                    f2 = f6 - (fArr[i5] / 2.0f);
                    f3 = this.f90770k[i5];
                    paint = this.f90771l;
                }
                canvas.drawText(fullText, i5, i3, f2, f3, paint);
                charSequence = fullText;
                i2 = i5;
            } else {
                charSequence = fullText;
                i2 = i5;
                String str2 = this.f90762c;
                if (str2 != null) {
                    canvas.drawText(str2, f6 - (f5 / 2.0f), this.f90770k[i2], this.n);
                }
            }
            if (this.o == null) {
                a(i2 < length, i2 == length);
                RectF rectF2 = this.f90769j[i2];
                canvas.drawLine(rectF2.left, rectF2.top + 20.0f, rectF2.right, 20.0f + rectF2.bottom, this.w);
            }
            i5 = i2 + 1;
            fullText = charSequence;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0080  */
    /* JADX WARN: Code duplicated, block: B:15:0x0090  */
    /* JADX WARN: Code duplicated, block: B:19:0x009c  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:31:0x0100  */
    /* JADX WARN: Code duplicated, block: B:36:0x0108 A[SYNTHETIC] */
    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        float f2;
        int height;
        int i6;
        int paddingStart;
        int i7;
        float f3;
        float f4;
        float f5;
        RectF rectF;
        float f6;
        boolean z;
        RectF[] rectFArr;
        super.onSizeChanged(i2, i3, i4, i5);
        ColorStateList textColors = getTextColors();
        this.z = textColors;
        if (textColors != null) {
            this.f90772m.setColor(textColors.getDefaultColor());
            this.f90771l.setColor(this.z.getDefaultColor());
            this.n.setColor(getCurrentHintTextColor());
        }
        int width = getWidth();
        WeakHashMap weakHashMap = x0.f10008a;
        int paddingEnd = (width - getPaddingEnd()) - getPaddingStart();
        float f7 = this.f90764e;
        if (f7 >= b.DEFAULT_ASPECT_RATIO) {
            if (this.f90765f == b.DEFAULT_ASPECT_RATIO) {
                float f8 = this.f90766g;
                f2 = (paddingEnd - ((f8 - 1.0f) * f7)) / f8;
            }
            float f9 = this.f90766g;
            this.f90769j = new RectF[(int) f9];
            this.f90770k = new float[(int) f9];
            height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            i6 = 1;
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                paddingStart = (int) ((getWidth() - getPaddingStart()) - this.f90765f);
                i6 = -1;
            } else {
                paddingStart = getPaddingStart();
            }
            for (i7 = 0; i7 < this.f90766g; i7++) {
                f3 = paddingStart;
                float f10 = height;
                this.f90769j[i7] = new RectF(f3, f10, this.f90765f + f3, f10);
                if (this.o != null) {
                    z = this.q;
                    rectFArr = this.f90769j;
                    if (z) {
                        rectFArr[i7].top = getPaddingTop();
                        RectF rectF2 = this.f90769j[i7];
                        rectF2.right = rectF2.height() + f3;
                    } else {
                        rectFArr[i7].top -= (this.f90767h * 2.0f) + this.p.height();
                    }
                }
                f4 = this.f90764e;
                f5 = this.f90765f;
                if (f4 < b.DEFAULT_ASPECT_RATIO) {
                    paddingStart = (int) ((i6 * f5 * 2.0f) + f3);
                } else {
                    paddingStart = (int) (((f5 + f4) * i6) + f3);
                }
                float[] fArr = this.f90770k;
                rectF = this.f90769j[i7];
                f6 = rectF.bottom;
                fArr[i7] = f6 - this.f90767h;
                if (this.t) {
                    rectF.top /= 2.0f;
                    rectF.bottom = f6 / 2.0f;
                }
            }
        }
        f2 = paddingEnd / ((this.f90766g * 2.0f) - 1.0f);
        this.f90765f = f2;
        float f11 = this.f90766g;
        this.f90769j = new RectF[(int) f11];
        this.f90770k = new float[(int) f11];
        height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        i6 = 1;
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            paddingStart = (int) ((getWidth() - getPaddingStart()) - this.f90765f);
            i6 = -1;
        } else {
            paddingStart = getPaddingStart();
        }
        while (i7 < this.f90766g) {
            f3 = paddingStart;
            float f12 = height;
            this.f90769j[i7] = new RectF(f3, f12, this.f90765f + f3, f12);
            if (this.o != null) {
                z = this.q;
                rectFArr = this.f90769j;
                if (z) {
                    rectFArr[i7].top = getPaddingTop();
                    RectF rectF3 = this.f90769j[i7];
                    rectF3.right = rectF3.height() + f3;
                } else {
                    rectFArr[i7].top -= (this.f90767h * 2.0f) + this.p.height();
                }
            }
            f4 = this.f90764e;
            f5 = this.f90765f;
            if (f4 < b.DEFAULT_ASPECT_RATIO) {
                paddingStart = (int) ((i6 * f5 * 2.0f) + f3);
            } else {
                paddingStart = (int) (((f5 + f4) * i6) + f3);
            }
            float[] fArr2 = this.f90770k;
            rectF = this.f90769j[i7];
            f6 = rectF.bottom;
            fArr2[i7] = f6 - this.f90767h;
            if (this.t) {
                rectF.top /= 2.0f;
                rectF.bottom = f6 / 2.0f;
            }
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        setError(false);
        if (this.f90769j == null || !this.x) {
            if (this.s == null || charSequence.length() != this.f90768i) {
                return;
            }
            this.s.a(charSequence);
            return;
        }
        int i5 = this.f90763d;
        if (i5 == -1) {
            invalidate();
        } else if (i4 > i3) {
            if (i5 == 0) {
                a(charSequence);
            } else {
                a(charSequence, i2);
            }
        }
    }

    public void setAnimateText(boolean z) {
        this.x = z;
    }

    public void setCharSize(float f2) {
        this.f90765f = f2;
        invalidate();
    }

    public void setColorStates(ColorStateList colorStateList) {
        this.C = colorStateList;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        throw new RuntimeException("setCustomSelectionActionModeCallback() not supported.");
    }

    public void setError(boolean z) {
        this.y = z;
    }

    public void setFontSize(float f2) {
        this.f90771l.setTextSize(f2);
        this.f90772m.setTextSize(f2);
        this.n.setTextSize(f2);
    }

    public void setLineStroke(float f2) {
        this.u = f2;
        invalidate();
    }

    public void setLineStrokeCentered(boolean z) {
        this.t = z;
        invalidate();
    }

    public void setLineStrokeSelected(float f2) {
        this.v = f2;
        invalidate();
    }

    public void setMargin(int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.setMargins(iArr[0], iArr[1], iArr[2], iArr[3]);
        setLayoutParams(marginLayoutParams);
    }

    public void setMaxLength(int i2) {
        this.f90768i = i2;
        this.f90766g = i2;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i2)});
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.r = onClickListener;
    }

    public void setOnPinEnteredListener(a aVar) {
        this.s = aVar;
    }

    public void setSpace(float f2) {
        this.f90764e = f2;
        invalidate();
    }

    public FormItemEditText(Context context) {
        super(context);
        this.f90761a = null;
        this.b = null;
        this.f90762c = null;
        this.f90763d = 0;
        this.f90764e = 24.0f;
        this.f90766g = 4.0f;
        this.f90767h = 8.0f;
        this.f90768i = 4;
        this.p = new Rect();
        this.q = false;
        this.s = null;
        this.u = 1.0f;
        this.v = 2.0f;
        this.x = false;
        this.y = false;
        this.A = new int[][]{new int[]{R.attr.state_selected}, new int[]{R.attr.state_active}, new int[]{R.attr.state_focused}, new int[]{-16842908}};
        this.B = new int[]{-16711936, -65536, -16777216, -7829368};
        this.C = new ColorStateList(this.A, this.B);
    }

    private int a(int... iArr) {
        return this.C.getColorForState(iArr, -7829368);
    }

    public FormItemEditText(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f90761a = null;
        this.b = null;
        this.f90762c = null;
        this.f90763d = 0;
        this.f90764e = 24.0f;
        this.f90766g = 4.0f;
        this.f90767h = 8.0f;
        this.f90768i = 4;
        this.p = new Rect();
        this.q = false;
        this.s = null;
        this.u = 1.0f;
        this.v = 2.0f;
        this.x = false;
        this.y = false;
        this.A = new int[][]{new int[]{R.attr.state_selected}, new int[]{R.attr.state_active}, new int[]{R.attr.state_focused}, new int[]{-16842908}};
        this.B = new int[]{-16711936, -65536, -16777216, -7829368};
        this.C = new ColorStateList(this.A, this.B);
        a(context, attributeSet);
    }

    @TargetApi(21)
    public FormItemEditText(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f90761a = null;
        this.b = null;
        this.f90762c = null;
        this.f90763d = 0;
        this.f90764e = 24.0f;
        this.f90766g = 4.0f;
        this.f90767h = 8.0f;
        this.f90768i = 4;
        this.p = new Rect();
        this.q = false;
        this.s = null;
        this.u = 1.0f;
        this.v = 2.0f;
        this.x = false;
        this.y = false;
        this.A = new int[][]{new int[]{R.attr.state_selected}, new int[]{R.attr.state_active}, new int[]{R.attr.state_focused}, new int[]{-16842908}};
        this.B = new int[]{-16711936, -65536, -16777216, -7829368};
        this.C = new ColorStateList(this.A, this.B);
        a(context, attributeSet);
    }

    public int a(float f2) {
        return (int) (f2 * (getResources().getDisplayMetrics().densityDpi / 160));
    }

    @TargetApi(11)
    private void a(CharSequence charSequence) {
        this.f90772m.setAlpha(125);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(125, 255);
        valueAnimatorOfInt.setDuration(150L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: org.npci.upi.security.pinactivitycomponent.widget.FormItemEditText.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                FormItemEditText.this.f90772m.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                FormItemEditText.this.invalidate();
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        if (charSequence.length() == this.f90768i && this.s != null) {
            animatorSet.addListener(new Animator.AnimatorListener() { // from class: org.npci.upi.security.pinactivitycomponent.widget.FormItemEditText.4
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    FormItemEditText.this.s.a(FormItemEditText.this.getText());
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
        }
        animatorSet.playTogether(valueAnimatorOfInt);
        animatorSet.start();
    }

    @TargetApi(11)
    private void a(CharSequence charSequence, final int i2) {
        float[] fArr = this.f90770k;
        float f2 = this.f90769j[i2].bottom - this.f90767h;
        fArr[i2] = f2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getPaint().getTextSize() + f2, this.f90770k[i2]);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: org.npci.upi.security.pinactivitycomponent.widget.FormItemEditText.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                FormItemEditText.this.f90770k[i2] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FormItemEditText.this.invalidate();
            }
        });
        this.f90772m.setAlpha(255);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: org.npci.upi.security.pinactivitycomponent.widget.FormItemEditText.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                FormItemEditText.this.f90772m.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        if (charSequence.length() == this.f90768i && this.s != null) {
            animatorSet.addListener(new Animator.AnimatorListener() { // from class: org.npci.upi.security.pinactivitycomponent.widget.FormItemEditText.7
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    FormItemEditText.this.s.a(FormItemEditText.this.getText());
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
        }
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfInt);
        animatorSet.start();
    }

    private void a(boolean z, boolean z2) {
        boolean z3 = this.y;
        Paint paint = this.w;
        if (z3) {
            paint.setColor(a(R.attr.state_active));
            return;
        }
        paint.setStrokeWidth(isFocused() ? this.v : this.u);
        if (z) {
            this.w.setColor(a(R.attr.state_selected));
            return;
        }
        boolean zIsFocused = isFocused();
        if (z2) {
            this.w.setColor(zIsFocused ? a(R.attr.state_last) : a(-16842918));
        } else {
            this.w.setColor(zIsFocused ? a(R.attr.state_focused) : a(-16842908));
        }
    }
}
