package androidx.emoji.widget;

import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import in.swiggy.android.commonsui.view.CommonTextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends androidx.emoji.text.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f10558a;

    public a(CommonTextView commonTextView) {
        this.f10558a = new WeakReference(commonTextView);
    }

    @Override // androidx.emoji.text.b
    public final void b() throws Throwable {
        int length;
        TextView textView = (TextView) this.f10558a.get();
        if (textView == null || !textView.isAttachedToWindow()) {
            return;
        }
        androidx.emoji.text.d dVarA = androidx.emoji.text.d.a();
        CharSequence text = textView.getText();
        if (text == null) {
            length = 0;
        } else {
            dVarA.getClass();
            length = text.length();
        }
        CharSequence charSequenceD = dVarA.d(length, text);
        int selectionStart = Selection.getSelectionStart(charSequenceD);
        int selectionEnd = Selection.getSelectionEnd(charSequenceD);
        textView.setText(charSequenceD);
        if (charSequenceD instanceof Spannable) {
            Spannable spannable = (Spannable) charSequenceD;
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(spannable, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(spannable, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(spannable, selectionEnd);
            }
        }
    }
}
