package com.google.android.material.textfield;

import android.graphics.drawable.Drawable;
import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f22527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f22528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f22529f;

    public t(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f22527d = new j(this, 1);
        int i2 = 2;
        this.f22528e = new b(this, i2);
        this.f22529f = new c(this, i2);
    }

    public static boolean d(t tVar) {
        EditText editText = tVar.f22505a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    @Override // com.google.android.material.textfield.o
    public final void a() {
        Drawable drawableQ = com.bumptech.glide.e.q(this.b, com.google.android.material.e.design_password_eye);
        TextInputLayout textInputLayout = this.f22505a;
        textInputLayout.setEndIconDrawable(drawableQ);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(com.google.android.material.j.password_toggle_content_description));
        textInputLayout.setEndIconOnClickListener(new d(this, 2));
        textInputLayout.addOnEditTextAttachedListener(this.f22528e);
        textInputLayout.addOnEndIconChangedListener(this.f22529f);
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }
}
