package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends CheckedTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f813a;
    public final s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w0 f814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y f815d;

    /* JADX WARN: Illegal instructions before constructor call */
    public t(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        int i2 = androidx.appcompat.a.checkedTextViewStyle;
        t2.a(context);
        super(context, attributeSet, i2);
        s2.a(getContext(), this);
        w0 w0Var = new w0(this);
        this.f814c = w0Var;
        w0Var.f(attributeSet, i2);
        w0Var.b();
        s sVar = new s(this);
        this.b = sVar;
        sVar.d(attributeSet, i2);
        this.f813a = new u(this);
        androidx.work.impl.model.z zVarJ = androidx.work.impl.model.z.J(getContext(), attributeSet, androidx.appcompat.j.CheckedTextView, i2);
        TypedArray typedArray = (TypedArray) zVarJ.f12685c;
        androidx.core.view.x0.n(this, getContext(), androidx.appcompat.j.CheckedTextView, attributeSet, (TypedArray) zVarJ.f12685c, i2);
        try {
            if (typedArray.hasValue(androidx.appcompat.j.CheckedTextView_checkMarkCompat) && (resourceId2 = typedArray.getResourceId(androidx.appcompat.j.CheckedTextView_checkMarkCompat, 0)) != 0) {
                try {
                    setCheckMarkDrawable(com.bumptech.glide.e.q(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(androidx.appcompat.j.CheckedTextView_android_checkMark)) {
                        setCheckMarkDrawable(com.bumptech.glide.e.q(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(androidx.appcompat.j.CheckedTextView_android_checkMark) && (resourceId = typedArray.getResourceId(androidx.appcompat.j.CheckedTextView_android_checkMark, 0)) != 0) {
                setCheckMarkDrawable(com.bumptech.glide.e.q(getContext(), resourceId));
            }
            if (typedArray.hasValue(androidx.appcompat.j.CheckedTextView_checkMarkTint)) {
                setCheckMarkTintList(zVarJ.o(androidx.appcompat.j.CheckedTextView_checkMarkTint));
            }
            if (typedArray.hasValue(androidx.appcompat.j.CheckedTextView_checkMarkTintMode)) {
                setCheckMarkTintMode(l1.c(typedArray.getInt(androidx.appcompat.j.CheckedTextView_checkMarkTintMode, -1), null));
            }
            zVarJ.K();
            getEmojiTextViewHelper().b(attributeSet, i2);
        } catch (Throwable th) {
            zVarJ.K();
            throw th;
        }
    }

    @NonNull
    private y getEmojiTextViewHelper() {
        if (this.f815d == null) {
            this.f815d = new y(this);
        }
        return this.f815d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        w0 w0Var = this.f814c;
        if (w0Var != null) {
            w0Var.b();
        }
        s sVar = this.b;
        if (sVar != null) {
            sVar.a();
        }
        u uVar = this.f813a;
        if (uVar != null) {
            uVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return com.facebook.internal.x.K0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        s sVar = this.b;
        if (sVar != null) {
            return sVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        s sVar = this.b;
        if (sVar != null) {
            return sVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        u uVar = this.f813a;
        if (uVar != null) {
            return uVar.f818a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        u uVar = this.f813a;
        if (uVar != null) {
            return uVar.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f814c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f814c.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        com.facebook.appevents.codeless.i.E(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        s sVar = this.b;
        if (sVar != null) {
            sVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        s sVar = this.b;
        if (sVar != null) {
            sVar.f(i2);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        u uVar = this.f813a;
        if (uVar != null) {
            if (uVar.f821e) {
                uVar.f821e = false;
            } else {
                uVar.f821e = true;
                uVar.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        w0 w0Var = this.f814c;
        if (w0Var != null) {
            w0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        w0 w0Var = this.f814c;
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

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        s sVar = this.b;
        if (sVar != null) {
            sVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        s sVar = this.b;
        if (sVar != null) {
            sVar.i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        u uVar = this.f813a;
        if (uVar != null) {
            uVar.f818a = colorStateList;
            uVar.f819c = true;
            uVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        u uVar = this.f813a;
        if (uVar != null) {
            uVar.b = mode;
            uVar.f820d = true;
            uVar.b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        w0 w0Var = this.f814c;
        w0Var.k(colorStateList);
        w0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        w0 w0Var = this.f814c;
        w0Var.l(mode);
        w0Var.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        w0 w0Var = this.f814c;
        if (w0Var != null) {
            w0Var.g(context, i2);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i2) {
        setCheckMarkDrawable(com.bumptech.glide.e.q(getContext(), i2));
    }
}
