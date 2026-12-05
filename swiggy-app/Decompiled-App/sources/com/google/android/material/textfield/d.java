package com.google.android.material.textfield;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22482a;
    public final /* synthetic */ o b;

    public /* synthetic */ d(o oVar, int i2) {
        this.f22482a = i2;
        this.b = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f22482a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                TextInputLayout textInputLayout = ((g) oVar).f22505a;
                Editable text = textInputLayout.getEditText().getText();
                if (text != null) {
                    text.clear();
                }
                textInputLayout.refreshEndIconDrawableState();
                break;
            case 1:
                n nVar = (n) oVar;
                n.d(nVar, (AutoCompleteTextView) nVar.f22505a.getEditText());
                break;
            default:
                t tVar = (t) oVar;
                TextInputLayout textInputLayout2 = tVar.f22505a;
                EditText editText = textInputLayout2.getEditText();
                if (editText != null) {
                    int selectionEnd = editText.getSelectionEnd();
                    if (t.d(tVar)) {
                        editText.setTransformationMethod(null);
                    } else {
                        editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    if (selectionEnd >= 0) {
                        editText.setSelection(selectionEnd);
                    }
                    textInputLayout2.refreshEndIconDrawableState();
                    break;
                }
                break;
        }
    }
}
