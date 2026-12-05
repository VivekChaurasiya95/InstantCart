package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f818a = null;
    public PorterDuff.Mode b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f819c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f820d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f822f;

    public /* synthetic */ u(TextView textView) {
        this.f822f = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f822f;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.f819c || this.f820d) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.f819c) {
                    drawableMutate.setTintList(this.f818a);
                }
                if (this.f820d) {
                    drawableMutate.setTintMode(this.b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b() {
        t tVar = (t) this.f822f;
        Drawable checkMarkDrawable = tVar.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f819c || this.f820d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f819c) {
                    drawableMutate.setTintList(this.f818a);
                }
                if (this.f820d) {
                    drawableMutate.setTintMode(this.b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(tVar.getDrawableState());
                }
                tVar.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public void c(AttributeSet attributeSet, int i2) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f822f;
        androidx.work.impl.model.z zVarJ = androidx.work.impl.model.z.J(compoundButton.getContext(), attributeSet, androidx.appcompat.j.CompoundButton, i2);
        TypedArray typedArray = (TypedArray) zVarJ.f12685c;
        androidx.core.view.x0.n(compoundButton, compoundButton.getContext(), androidx.appcompat.j.CompoundButton, attributeSet, (TypedArray) zVarJ.f12685c, i2);
        try {
            if (typedArray.hasValue(androidx.appcompat.j.CompoundButton_buttonCompat) && (resourceId2 = typedArray.getResourceId(androidx.appcompat.j.CompoundButton_buttonCompat, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(com.bumptech.glide.e.q(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(androidx.appcompat.j.CompoundButton_android_button)) {
                        compoundButton.setButtonDrawable(com.bumptech.glide.e.q(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(androidx.appcompat.j.CompoundButton_android_button) && (resourceId = typedArray.getResourceId(androidx.appcompat.j.CompoundButton_android_button, 0)) != 0) {
                compoundButton.setButtonDrawable(com.bumptech.glide.e.q(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(androidx.appcompat.j.CompoundButton_buttonTint)) {
                compoundButton.setButtonTintList(zVarJ.o(androidx.appcompat.j.CompoundButton_buttonTint));
            }
            if (typedArray.hasValue(androidx.appcompat.j.CompoundButton_buttonTintMode)) {
                compoundButton.setButtonTintMode(l1.c(typedArray.getInt(androidx.appcompat.j.CompoundButton_buttonTintMode, -1), null));
            }
        } finally {
            zVarJ.K();
        }
    }
}
