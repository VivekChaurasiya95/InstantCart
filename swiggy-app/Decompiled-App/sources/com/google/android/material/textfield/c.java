package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22481a;
    public final /* synthetic */ o b;

    public /* synthetic */ c(o oVar, int i2) {
        this.f22481a = i2;
        this.b = oVar;
    }

    @Override // com.google.android.material.textfield.z
    public final void a(TextInputLayout textInputLayout, int i2) {
        int i3 = this.f22481a;
        o oVar = this.b;
        boolean z = false;
        switch (i3) {
            case 0:
                EditText editText = textInputLayout.getEditText();
                if (editText != null && i2 == 2) {
                    editText.post(new androidx.camera.core.impl.utils.futures.j(this, editText, z, 19));
                    if (editText.getOnFocusChangeListener() == ((g) oVar).f22486e) {
                        editText.setOnFocusChangeListener(null);
                    }
                    break;
                }
                break;
            case 1:
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
                if (autoCompleteTextView != null && i2 == 3) {
                    autoCompleteTextView.post(new androidx.camera.core.impl.utils.futures.j(this, autoCompleteTextView, z, 20));
                    if (autoCompleteTextView.getOnFocusChangeListener() == ((n) oVar).f22496e) {
                        autoCompleteTextView.setOnFocusChangeListener(null);
                    }
                    autoCompleteTextView.setOnTouchListener(null);
                    autoCompleteTextView.setOnDismissListener(null);
                    break;
                }
                break;
            default:
                EditText editText2 = textInputLayout.getEditText();
                if (editText2 != null && i2 == 1) {
                    editText2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    editText2.post(new com.google.common.util.concurrent.h(this, editText2, z, 22));
                    break;
                }
                break;
        }
    }
}
