package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f10618a;
    public h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10619c = true;

    public i(EditText editText) {
        this.f10618a = editText;
    }

    public static void a(EditText editText, int i2) {
        int length;
        if (i2 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
            if (editableText == null) {
                length = 0;
            } else {
                iVarA.getClass();
                length = editableText.length();
            }
            iVarA.g(0, length, 0, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        EditText editText = this.f10618a;
        if (!editText.isInEditMode() && this.f10619c && androidx.emoji2.text.i.d() && i3 <= i4 && (charSequence instanceof Spannable)) {
            int iC = androidx.emoji2.text.i.a().c();
            if (iC != 0) {
                if (iC == 1) {
                    androidx.emoji2.text.i.a().g(i2, i4 + i2, 0, (Spannable) charSequence);
                    return;
                } else if (iC != 3) {
                    return;
                }
            }
            androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
            if (this.b == null) {
                this.b = new h(editText);
            }
            iVarA.h(this.b);
        }
    }
}
