package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f571a;
    public final w0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.foundation.text.input.internal.n f572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y f573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.gms.auth.api.signin.internal.h f575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Future f576g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        t2.a(context);
        this.f574e = false;
        this.f575f = null;
        s2.a(getContext(), this);
        s sVar = new s(this);
        this.f571a = sVar;
        sVar.d(attributeSet, i2);
        w0 w0Var = new w0(this);
        this.b = w0Var;
        w0Var.f(attributeSet, i2);
        w0Var.b();
        androidx.compose.foundation.text.input.internal.n nVar = new androidx.compose.foundation.text.input.internal.n(1);
        nVar.b = this;
        this.f572c = nVar;
        getEmojiTextViewHelper().b(attributeSet, i2);
    }

    @NonNull
    private y getEmojiTextViewHelper() {
        if (this.f573d == null) {
            this.f573d = new y(this);
        }
        return this.f573d;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        s sVar = this.f571a;
        if (sVar != null) {
            sVar.a();
        }
        w0 w0Var = this.b;
        if (w0Var != null) {
            w0Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (l3.f740c) {
            return ((com.google.android.gms.auth.api.signin.internal.h) getSuperCaller()).E();
        }
        w0 w0Var = this.b;
        if (w0Var != null) {
            return Math.round(w0Var.f848i.f677e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (l3.f740c) {
            return ((com.google.android.gms.auth.api.signin.internal.h) getSuperCaller()).F();
        }
        w0 w0Var = this.b;
        if (w0Var != null) {
            return Math.round(w0Var.f848i.f676d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (l3.f740c) {
            return ((com.google.android.gms.auth.api.signin.internal.h) getSuperCaller()).G();
        }
        w0 w0Var = this.b;
        if (w0Var != null) {
            return Math.round(w0Var.f848i.f675c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (l3.f740c) {
            return ((com.google.android.gms.auth.api.signin.internal.h) getSuperCaller()).H();
        }
        w0 w0Var = this.b;
        return w0Var != null ? w0Var.f848i.f678f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (l3.f740c) {
            return ((com.google.android.gms.auth.api.signin.internal.h) getSuperCaller()).I() == 1 ? 1 : 0;
        }
        w0 w0Var = this.b;
        if (w0Var != null) {
            return w0Var.f848i.f674a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return com.facebook.internal.x.K0(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public x0 getSuperCaller() {
        if (this.f575f == null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 34) {
                this.f575f = new z0(this);
            } else if (i2 >= 28) {
                this.f575f = new y0(this);
            } else if (i2 >= 26) {
                this.f575f = new com.google.android.gms.auth.api.signin.internal.h(this, 3);
            }
        }
        return this.f575f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        s sVar = this.f571a;
        if (sVar != null) {
            return sVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        s sVar = this.f571a;
        if (sVar != null) {
            return sVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.f576g;
        if (future != null) {
            try {
                this.f576g = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                com.facebook.internal.x.c0(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    @NonNull
    public TextClassifier getTextClassifier() {
        androidx.compose.foundation.text.input.internal.n nVar;
        if (Build.VERSION.SDK_INT >= 28 || (nVar = this.f572c) == null) {
            return ((com.google.android.gms.auth.api.signin.internal.h) getSuperCaller()).P();
        }
        TextClassifier textClassifier = (TextClassifier) nVar.f4810c;
        return textClassifier == null ? q0.a((TextView) nVar.b) : textClassifier;
    }

    @NonNull
    public androidx.core.text.c getTextMetricsParamsCompat() {
        return com.facebook.internal.x.c0(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        if (Build.VERSION.SDK_INT < 30 && inputConnectionOnCreateInputConnection != null) {
            androidx.core.view.inputmethod.b.c(editorInfo, getText());
        }
        com.facebook.appevents.codeless.i.E(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30 || i2 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        w0 w0Var = this.b;
        if (w0Var == null || l3.f740c) {
            return;
        }
        w0Var.f848i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i2, int i3) {
        Future future = this.f576g;
        if (future != null) {
            try {
                this.f576g = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                com.facebook.internal.x.c0(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i2, i3);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        w0 w0Var = this.b;
        if (w0Var != null) {
            f1 f1Var = w0Var.f848i;
            if (l3.f740c || !f1Var.f()) {
                return;
            }
            f1Var.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i2, int i3, int i4, int i5) {
        if (l3.f740c) {
            ((com.google.android.gms.auth.api.signin.internal.h) getSuperCaller()).c0(i2, i3, i4, i5);
            return;
        }
        w0 w0Var = this.b;
        if (w0Var != null) {
            w0Var.h(i2, i3, i4, i5);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i2) {
        if (l3.f740c) {
            ((com.google.android.gms.auth.api.signin.internal.h) getSuperCaller()).d0(iArr, i2);
            return;
        }
        w0 w0Var = this.b;
        if (w0Var != null) {
            w0Var.i(iArr, i2);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i2) {
        if (l3.f740c) {
            ((com.google.android.gms.auth.api.signin.internal.h) getSuperCaller()).e0(i2);
            return;
        }
        w0 w0Var = this.b;
        if (w0Var != null) {
            w0Var.j(i2);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        s sVar = this.f571a;
        if (sVar != null) {
            sVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        s sVar = this.f571a;
        if (sVar != null) {
            sVar.f(i2);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        w0 w0Var = this.b;
        if (w0Var != null) {
            w0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        w0 w0Var = this.b;
        if (w0Var != null) {
            w0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i2 != 0 ? com.bumptech.glide.e.q(context, i2) : null, i3 != 0 ? com.bumptech.glide.e.q(context, i3) : null, i4 != 0 ? com.bumptech.glide.e.q(context, i4) : null, i5 != 0 ? com.bumptech.glide.e.q(context, i5) : null);
        w0 w0Var = this.b;
        if (w0Var != null) {
            w0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i2 != 0 ? com.bumptech.glide.e.q(context, i2) : null, i3 != 0 ? com.bumptech.glide.e.q(context, i3) : null, i4 != 0 ? com.bumptech.glide.e.q(context, i4) : null, i5 != 0 ? com.bumptech.glide.e.q(context, i5) : null);
        w0 w0Var = this.b;
        if (w0Var != null) {
            w0Var.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(com.facebook.internal.x.N0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().z(i2);
        } else {
            com.facebook.internal.x.B0(this, i2);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().r(i2);
        } else {
            com.facebook.internal.x.C0(this, i2);
        }
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i2, float f2) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            getSuperCaller().v(i2, f2);
        } else if (i3 >= 34) {
            androidx.camera.core.imagecapture.g.j(f2, i2, this);
        } else {
            com.facebook.internal.x.D0(this, Math.round(TypedValue.applyDimension(i2, f2, getResources().getDisplayMetrics())));
        }
    }

    public void setPrecomputedText(@NonNull androidx.core.text.d dVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        com.facebook.internal.x.c0(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        s sVar = this.f571a;
        if (sVar != null) {
            sVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        s sVar = this.f571a;
        if (sVar != null) {
            sVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        w0 w0Var = this.b;
        w0Var.k(colorStateList);
        w0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        w0 w0Var = this.b;
        w0Var.l(mode);
        w0Var.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        w0 w0Var = this.b;
        if (w0Var != null) {
            w0Var.g(context, i2);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        androidx.compose.foundation.text.input.internal.n nVar;
        if (Build.VERSION.SDK_INT >= 28 || (nVar = this.f572c) == null) {
            ((com.google.android.gms.auth.api.signin.internal.h) getSuperCaller()).k0(textClassifier);
        } else {
            nVar.f4810c = textClassifier;
        }
    }

    public void setTextFuture(Future<androidx.core.text.d> future) {
        this.f576g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(@NonNull androidx.core.text.c cVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristicC = cVar.c();
        TextDirectionHeuristic textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i2 = 1;
        if (textDirectionHeuristicC != textDirectionHeuristic2 && textDirectionHeuristicC != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristicC == TextDirectionHeuristics.ANYRTL_LTR) {
                i2 = 2;
            } else if (textDirectionHeuristicC == TextDirectionHeuristics.LTR) {
                i2 = 3;
            } else if (textDirectionHeuristicC == TextDirectionHeuristics.RTL) {
                i2 = 4;
            } else if (textDirectionHeuristicC == TextDirectionHeuristics.LOCALE) {
                i2 = 5;
            } else if (textDirectionHeuristicC == textDirectionHeuristic) {
                i2 = 6;
            } else if (textDirectionHeuristicC == textDirectionHeuristic2) {
                i2 = 7;
            }
        }
        setTextDirection(i2);
        getPaint().set(cVar.d());
        com.payu.otpparser.d.W(this, cVar.a());
        com.payu.otpparser.d.a0(this, cVar.b());
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i2, float f2) {
        boolean z = l3.f740c;
        if (z) {
            super.setTextSize(i2, f2);
            return;
        }
        w0 w0Var = this.b;
        if (w0Var != null) {
            f1 f1Var = w0Var.f848i;
            if (z || f1Var.f()) {
                return;
            }
            f1Var.g(f2, i2);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i2) {
        Typeface typefaceCreate;
        if (this.f574e) {
            return;
        }
        if (typeface == null || i2 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            com.facebook.appevents.c cVar = androidx.core.graphics.h.f9777a;
            if (context == null) {
                com.google.gson.internal.c.t("Context cannot be null");
                return;
            }
            typefaceCreate = Typeface.create(typeface, i2);
        }
        this.f574e = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i2);
        } finally {
            this.f574e = false;
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i2) {
        com.facebook.internal.x.D0(this, i2);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        w0 w0Var = this.b;
        if (w0Var != null) {
            w0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        w0 w0Var = this.b;
        if (w0Var != null) {
            w0Var.b();
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public AppCompatTextView(Context context) {
        this(context, null);
    }
}
