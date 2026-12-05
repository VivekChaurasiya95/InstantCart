package com.google.android.material.textfield;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;

/* JADX INFO: loaded from: classes4.dex */
public class x extends androidx.core.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f22533a;

    public x(TextInputLayout textInputLayout) {
        this.f22533a = textInputLayout;
    }

    @Override // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.accessibility.e eVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = eVar.f9883a;
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        TextInputLayout textInputLayout = this.f22533a;
        EditText editText = textInputLayout.getEditText();
        CharSequence text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        boolean zIsEmpty2 = TextUtils.isEmpty(hint);
        boolean zIsHintExpanded = textInputLayout.isHintExpanded();
        boolean zIsEmpty3 = TextUtils.isEmpty(error);
        boolean z = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
        String string = !zIsEmpty2 ? hint.toString() : "";
        if (!zIsEmpty) {
            eVar.B(text);
        } else if (!TextUtils.isEmpty(string)) {
            eVar.B(string);
            if (!zIsHintExpanded && placeholderText != null) {
                eVar.B(string + ", " + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            eVar.B(placeholderText);
        }
        if (!TextUtils.isEmpty(string)) {
            if (Build.VERSION.SDK_INT >= 26) {
                eVar.u(string);
            } else {
                if (!zIsEmpty) {
                    string = ((Object) text) + ", " + string;
                }
                eVar.B(string);
            }
            eVar.A(zIsEmpty);
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z) {
            if (zIsEmpty3) {
                error = counterOverflowDescription;
            }
            accessibilityNodeInfo.setError(error);
        }
        if (editText != null) {
            editText.setLabelFor(com.google.android.material.f.textinput_helper_text);
        }
    }
}
