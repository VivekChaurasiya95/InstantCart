package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.IBinder;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class SwitchCompat extends CompoundButton {
    public static final q2 R = new q2(Float.class, "thumbPos", 0);
    public static final int[] S = {R.attr.state_checked};
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public final TextPaint I;
    public final ColorStateList J;
    public StaticLayout K;
    public StaticLayout L;
    public final androidx.appcompat.text.a M;
    public ObjectAnimator N;
    public y O;
    public r2 P;
    public final Rect Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f602a;
    public ColorStateList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f613m;
    public boolean n;
    public CharSequence o;
    public CharSequence p;
    public CharSequence q;
    public CharSequence r;
    public boolean s;
    public int t;
    public final int u;
    public float v;
    public float w;
    public final VelocityTracker x;
    public final int y;
    public float z;

    public SwitchCompat(Context context, AttributeSet attributeSet, int i2) {
        Typeface typeface;
        int resourceId;
        super(context, attributeSet, i2);
        this.b = null;
        this.f603c = null;
        this.f604d = false;
        this.f605e = false;
        this.f607g = null;
        this.f608h = null;
        this.f609i = false;
        this.f610j = false;
        this.x = VelocityTracker.obtain();
        this.H = true;
        this.Q = new Rect();
        s2.a(getContext(), this);
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        androidx.work.impl.model.z zVarJ = androidx.work.impl.model.z.J(context, attributeSet, androidx.appcompat.j.SwitchCompat, i2);
        TypedArray typedArray = (TypedArray) zVarJ.f12685c;
        androidx.core.view.x0.n(this, context, androidx.appcompat.j.SwitchCompat, attributeSet, typedArray, i2);
        Drawable drawableT = zVarJ.t(androidx.appcompat.j.SwitchCompat_android_thumb);
        this.f602a = drawableT;
        if (drawableT != null) {
            drawableT.setCallback(this);
        }
        Drawable drawableT2 = zVarJ.t(androidx.appcompat.j.SwitchCompat_track);
        this.f606f = drawableT2;
        if (drawableT2 != null) {
            drawableT2.setCallback(this);
        }
        setTextOnInternal(typedArray.getText(androidx.appcompat.j.SwitchCompat_android_textOn));
        setTextOffInternal(typedArray.getText(androidx.appcompat.j.SwitchCompat_android_textOff));
        this.s = typedArray.getBoolean(androidx.appcompat.j.SwitchCompat_showText, true);
        this.f611k = typedArray.getDimensionPixelSize(androidx.appcompat.j.SwitchCompat_thumbTextPadding, 0);
        this.f612l = typedArray.getDimensionPixelSize(androidx.appcompat.j.SwitchCompat_switchMinWidth, 0);
        this.f613m = typedArray.getDimensionPixelSize(androidx.appcompat.j.SwitchCompat_switchPadding, 0);
        this.n = typedArray.getBoolean(androidx.appcompat.j.SwitchCompat_splitTrack, false);
        ColorStateList colorStateListO = zVarJ.o(androidx.appcompat.j.SwitchCompat_thumbTint);
        if (colorStateListO != null) {
            this.b = colorStateListO;
            this.f604d = true;
        }
        PorterDuff.Mode modeC = l1.c(typedArray.getInt(androidx.appcompat.j.SwitchCompat_thumbTintMode, -1), null);
        if (this.f603c != modeC) {
            this.f603c = modeC;
            this.f605e = true;
        }
        if (this.f604d || this.f605e) {
            a();
        }
        ColorStateList colorStateListO2 = zVarJ.o(androidx.appcompat.j.SwitchCompat_trackTint);
        if (colorStateListO2 != null) {
            this.f607g = colorStateListO2;
            this.f609i = true;
        }
        PorterDuff.Mode modeC2 = l1.c(typedArray.getInt(androidx.appcompat.j.SwitchCompat_trackTintMode, -1), null);
        if (this.f608h != modeC2) {
            this.f608h = modeC2;
            this.f610j = true;
        }
        if (this.f609i || this.f610j) {
            b();
        }
        int resourceId2 = typedArray.getResourceId(androidx.appcompat.j.SwitchCompat_switchTextAppearance, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, androidx.appcompat.j.TextAppearance);
            int i3 = androidx.appcompat.j.TextAppearance_android_textColor;
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes.hasValue(i3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(i3, 0)) == 0 || (colorStateList = androidx.compose.ui.graphics.b.b(context, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(i3) : colorStateList;
            if (colorStateList != null) {
                this.J = colorStateList;
            } else {
                this.J = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.j.TextAppearance_android_textSize, 0);
            if (dimensionPixelSize != 0) {
                float f2 = dimensionPixelSize;
                if (f2 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f2);
                    requestLayout();
                }
            }
            int i4 = typedArrayObtainStyledAttributes.getInt(androidx.appcompat.j.TextAppearance_android_typeface, -1);
            int i5 = typedArrayObtainStyledAttributes.getInt(androidx.appcompat.j.TextAppearance_android_textStyle, -1);
            if (i4 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i4 != 2) {
                typeface = i4 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (i5 > 0) {
                Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i5) : Typeface.create(typeface, i5);
                setSwitchTypeface(typefaceDefaultFromStyle);
                int i6 = i5 & (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0));
                textPaint.setFakeBoldText((i6 & 1) != 0);
                textPaint.setTextSkewX((i6 & 2) != 0 ? -0.25f : f3);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                setSwitchTypeface(typeface);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.TextAppearance_textAllCaps, false)) {
                Context context2 = getContext();
                androidx.appcompat.text.a aVar = new androidx.appcompat.text.a();
                aVar.f354a = context2.getResources().getConfiguration().locale;
                this.M = aVar;
            } else {
                this.M = null;
            }
            setTextOnInternal(this.o);
            setTextOffInternal(this.q);
            typedArrayObtainStyledAttributes.recycle();
        }
        new w0(this).f(attributeSet, i2);
        zVarJ.K();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.u = viewConfiguration.getScaledTouchSlop();
        this.y = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(attributeSet, i2);
        refreshDrawableState();
        setChecked(isChecked());
    }

    @NonNull
    private y getEmojiTextViewHelper() {
        if (this.O == null) {
            this.O = new y(this);
        }
        return this.O;
    }

    private boolean getTargetCheckedState() {
        return this.z > 0.5f;
    }

    private int getThumbOffset() {
        boolean z = l3.f739a;
        int layoutDirection = getLayoutDirection();
        float f2 = this.z;
        if (layoutDirection == 1) {
            f2 = 1.0f - f2;
        }
        return (int) ((f2 * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f606f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.Q;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f602a;
        Rect rectB = drawable2 != null ? l1.b(drawable2) : l1.f738c;
        return ((((this.A - this.C) - rect.left) - rect.right) - rectB.left) - rectB.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.q = charSequence;
        TransformationMethod transformationMethodX = ((com.bumptech.glide.e) getEmojiTextViewHelper().b.f330a).X(this.M);
        if (transformationMethodX != null) {
            charSequence = transformationMethodX.getTransformation(charSequence, this);
        }
        this.r = charSequence;
        this.L = null;
        if (this.s) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.o = charSequence;
        TransformationMethod transformationMethodX = ((com.bumptech.glide.e) getEmojiTextViewHelper().b.f330a).X(this.M);
        if (transformationMethodX != null) {
            charSequence = transformationMethodX.getTransformation(charSequence, this);
        }
        this.p = charSequence;
        this.K = null;
        if (this.s) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f602a;
        if (drawable != null) {
            if (this.f604d || this.f605e) {
                Drawable drawableMutate = drawable.mutate();
                this.f602a = drawableMutate;
                if (this.f604d) {
                    drawableMutate.setTintList(this.b);
                }
                if (this.f605e) {
                    this.f602a.setTintMode(this.f603c);
                }
                if (this.f602a.isStateful()) {
                    this.f602a.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f606f;
        if (drawable != null) {
            if (this.f609i || this.f610j) {
                Drawable drawableMutate = drawable.mutate();
                this.f606f = drawableMutate;
                if (this.f609i) {
                    drawableMutate.setTintList(this.f607g);
                }
                if (this.f610j) {
                    this.f606f.setTintMode(this.f608h);
                }
                if (this.f606f.isStateful()) {
                    this.f606f.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.o);
        setTextOffInternal(this.q);
        requestLayout();
    }

    public final void d() {
        if (this.P == null && ((com.bumptech.glide.e) this.O.b.f330a).C() && androidx.emoji2.text.i.d()) {
            androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
            int iC = iVarA.c();
            if (iC == 3 || iC == 0) {
                r2 r2Var = new r2(this);
                this.P = r2Var;
                iVarA.h(r2Var);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i2;
        int i3;
        int i4 = this.D;
        int i5 = this.E;
        int i6 = this.F;
        int i7 = this.G;
        int thumbOffset = getThumbOffset() + i4;
        Drawable drawable = this.f602a;
        Rect rectB = drawable != null ? l1.b(drawable) : l1.f738c;
        Drawable drawable2 = this.f606f;
        Rect rect = this.Q;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i8 = rect.left;
            thumbOffset += i8;
            if (rectB != null) {
                int i9 = rectB.left;
                if (i9 > i8) {
                    i4 += i9 - i8;
                }
                int i10 = rectB.top;
                int i11 = rect.top;
                i2 = i10 > i11 ? (i10 - i11) + i5 : i5;
                int i12 = rectB.right;
                int i13 = rect.right;
                if (i12 > i13) {
                    i6 -= i12 - i13;
                }
                int i14 = rectB.bottom;
                int i15 = rect.bottom;
                if (i14 > i15) {
                    i3 = i7 - (i14 - i15);
                }
                this.f606f.setBounds(i4, i2, i6, i3);
            } else {
                i2 = i5;
            }
            i3 = i7;
            this.f606f.setBounds(i4, i2, i6, i3);
        }
        Drawable drawable3 = this.f602a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i16 = thumbOffset - rect.left;
            int i17 = thumbOffset + this.C + rect.right;
            this.f602a.setBounds(i16, i5, i17, i7);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i16, i5, i17, i7);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f2, float f3) {
        super.drawableHotspotChanged(f2, f3);
        Drawable drawable = this.f602a;
        if (drawable != null) {
            drawable.setHotspot(f2, f3);
        }
        Drawable drawable2 = this.f606f;
        if (drawable2 != null) {
            drawable2.setHotspot(f2, f3);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f602a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f606f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        boolean z = l3.f739a;
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f613m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        boolean z = l3.f739a;
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f613m : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return com.facebook.internal.x.K0(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.s;
    }

    public boolean getSplitTrack() {
        return this.n;
    }

    public int getSwitchMinWidth() {
        return this.f612l;
    }

    public int getSwitchPadding() {
        return this.f613m;
    }

    public CharSequence getTextOff() {
        return this.q;
    }

    public CharSequence getTextOn() {
        return this.o;
    }

    public Drawable getThumbDrawable() {
        return this.f602a;
    }

    public final float getThumbPosition() {
        return this.z;
    }

    public int getThumbTextPadding() {
        return this.f611k;
    }

    public ColorStateList getThumbTintList() {
        return this.b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f603c;
    }

    public Drawable getTrackDrawable() {
        return this.f606f;
    }

    public ColorStateList getTrackTintList() {
        return this.f607g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f608h;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f602a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f606f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.N;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.N.end();
        this.N = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i2) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i2 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, S);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f606f;
        Rect rect = this.Q;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i2 = this.E;
        int i3 = this.G;
        int i4 = i2 + rect.top;
        int i5 = i3 - rect.bottom;
        Drawable drawable2 = this.f602a;
        if (drawable != null) {
            if (!this.n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectB = l1.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectB.left;
                rect.right -= rectB.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.K : this.L;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            TextPaint textPaint = this.I;
            ColorStateList colorStateList = this.J;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i4 + i5) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.o : this.q;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(SafeJsonPrimitive.NULL_CHAR);
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z, i2, i3, i4, i5);
        int iMax2 = 0;
        if (this.f602a != null) {
            Drawable drawable = this.f606f;
            Rect rect = this.Q;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectB = l1.b(this.f602a);
            iMax = Math.max(0, rectB.left - rect.left);
            iMax2 = Math.max(0, rectB.right - rect.right);
        } else {
            iMax = 0;
        }
        boolean z2 = l3.f739a;
        if (getLayoutDirection() == 1) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.A + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.A) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i6 = this.B;
            int i7 = height2 - (i6 / 2);
            height = i6 + i7;
            paddingTop = i7;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.B + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.B;
        }
        this.D = paddingLeft;
        this.E = paddingTop;
        this.G = height;
        this.F = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int intrinsicHeight2 = 0;
        if (this.s) {
            StaticLayout staticLayout = this.K;
            TextPaint textPaint = this.I;
            if (staticLayout == null) {
                CharSequence charSequence = this.p;
                this.K = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true);
            }
            if (this.L == null) {
                CharSequence charSequence2 = this.r;
                this.L = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true);
            }
        }
        Drawable drawable = this.f602a;
        Rect rect = this.Q;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f602a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f602a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.s) {
            iMax = (this.f611k * 2) + Math.max(this.K.getWidth(), this.L.getWidth());
        } else {
            iMax = 0;
        }
        this.C = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f606f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f606f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f602a;
        if (drawable3 != null) {
            Rect rectB = l1.b(drawable3);
            iMax2 = Math.max(iMax2, rectB.left);
            iMax3 = Math.max(iMax3, rectB.right);
        }
        boolean z = this.H;
        int iMax4 = this.f612l;
        if (z) {
            iMax4 = Math.max(iMax4, (this.C * 2) + iMax2 + iMax3);
        }
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.A = iMax4;
        this.B = iMax5;
        super.onMeasure(i2, i3);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.o : this.q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f2;
        VelocityTracker velocityTracker = this.x;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i2 = this.u;
        if (actionMasked != 0) {
            float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (actionMasked == 1) {
                if (this.t == 2) {
                    this.t = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    zIsChecked = isChecked();
                    if (z) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) > this.y) {
                            boolean z2 = l3.f739a;
                            targetCheckedState = getLayoutDirection() == 1 ? xVelocity > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : xVelocity < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.t = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i3 = this.t;
                if (i3 == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    float f4 = i2;
                    if (Math.abs(x - this.v) > f4 || Math.abs(y - this.w) > f4) {
                        this.t = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.v = x;
                        this.w = y;
                        return true;
                    }
                } else if (i3 == 2) {
                    float x2 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f5 = x2 - this.v;
                    if (thumbScrollRange != 0) {
                        f2 = f5 / thumbScrollRange;
                    } else {
                        f2 = f5 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1.0f : -1.0f;
                    }
                    boolean z3 = l3.f739a;
                    if (getLayoutDirection() == 1) {
                        f2 = -f2;
                    }
                    float f6 = this.z;
                    float f7 = f2 + f6;
                    if (f7 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        f3 = f7 > 1.0f ? 1.0f : f7;
                    }
                    if (f3 != f6) {
                        this.v = x2;
                        setThumbPosition(f3);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.t == 2) {
                    this.t = 0;
                    if (motionEvent.getAction() == 1) {
                        z = false;
                    } else {
                        z = false;
                    }
                    zIsChecked = isChecked();
                    if (z) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) > this.y) {
                            boolean z4 = l3.f739a;
                            if (getLayoutDirection() == 1) {
                            }
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.t = 0;
                velocityTracker.clear();
            }
        } else {
            float x3 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (isEnabled() && this.f602a != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f602a;
                Rect rect = this.Q;
                drawable.getPadding(rect);
                int i4 = this.E - i2;
                int i5 = (this.D + thumbOffset) - i2;
                int i6 = this.C + i5 + rect.left + rect.right + i2;
                int i7 = this.G + i2;
                if (x3 > i5 && x3 < i6 && y2 > i4 && y2 < i7) {
                    this.t = 1;
                    this.v = x3;
                    this.w = y2;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object string = this.o;
                if (string == null) {
                    string = getResources().getString(androidx.appcompat.h.abc_capital_on);
                }
                Object obj = string;
                WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                new androidx.core.view.k0(androidx.core.e.tag_state_description, CharSequence.class, 64, 30, 2).a(this, obj);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object string2 = this.q;
            if (string2 == null) {
                string2 = getResources().getString(androidx.appcompat.h.abc_capital_off);
            }
            Object obj2 = string2;
            WeakHashMap weakHashMap2 = androidx.core.view.x0.f10008a;
            new androidx.core.view.k0(androidx.core.e.tag_state_description, CharSequence.class, 64, 30, 2).a(this, obj2);
        }
        IBinder windowToken = getWindowToken();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (windowToken == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.N;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            if (zIsChecked) {
                f2 = 1.0f;
            }
            setThumbPosition(f2);
            return;
        }
        if (zIsChecked) {
            f2 = 1.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, R, f2);
        this.N = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.N.setAutoCancel(true);
        this.N.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(com.facebook.internal.x.N0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
        setTextOnInternal(this.o);
        setTextOffInternal(this.q);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z) {
        this.H = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z) {
        if (this.s != z) {
            this.s = z;
            requestLayout();
            if (z) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.n = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i2) {
        this.f612l = i2;
        requestLayout();
    }

    public void setSwitchPadding(int i2) {
        this.f613m = i2;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.I;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.q;
        if (string == null) {
            string = getResources().getString(androidx.appcompat.h.abc_capital_off);
        }
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        new androidx.core.view.k0(androidx.core.e.tag_state_description, CharSequence.class, 64, 30, 2).a(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.o;
        if (string == null) {
            string = getResources().getString(androidx.appcompat.h.abc_capital_on);
        }
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        new androidx.core.view.k0(androidx.core.e.tag_state_description, CharSequence.class, 64, 30, 2).a(this, string);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f602a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f602a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f2) {
        this.z = f2;
        invalidate();
    }

    public void setThumbResource(int i2) {
        setThumbDrawable(com.bumptech.glide.e.q(getContext(), i2));
    }

    public void setThumbTextPadding(int i2) {
        this.f611k = i2;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.b = colorStateList;
        this.f604d = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f603c = mode;
        this.f605e = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f606f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f606f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i2) {
        setTrackDrawable(com.bumptech.glide.e.q(getContext(), i2));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f607g = colorStateList;
        this.f609i = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f608h = mode;
        this.f610j = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f602a || drawable == this.f606f;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.a.switchStyle);
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }
}
