package com.google.android.material.textfield;

import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22530a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u(Object obj, int i2) {
        this.f22530a = i2;
        this.b = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i2 = this.f22530a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                TextInputLayout textInputLayout = (TextInputLayout) obj;
                textInputLayout.updateLabelState(!textInputLayout.restoringSavedState);
                if (textInputLayout.counterEnabled) {
                    textInputLayout.updateCounter(editable.length());
                }
                if (textInputLayout.placeholderEnabled) {
                    textInputLayout.updatePlaceholderText(editable.length());
                }
                break;
            default:
                g gVar = (g) obj;
                TextInputLayout textInputLayout2 = gVar.f22505a;
                if (textInputLayout2.getSuffixText() == null) {
                    gVar.d(textInputLayout2.hasFocus() && editable.length() > 0);
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        int i5 = this.f22530a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        int i5 = this.f22530a;
    }

    private final void a(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void b(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void c(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void d(int i2, int i3, int i4, CharSequence charSequence) {
    }
}
