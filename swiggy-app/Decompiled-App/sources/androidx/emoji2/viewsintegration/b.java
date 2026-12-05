package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f10611a;
    public final in.swiggy.android.commonsui.ui.fragment.e b;

    public b(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        in.swiggy.android.commonsui.ui.fragment.e eVar = new in.swiggy.android.commonsui.ui.fragment.e(12);
        super(inputConnection, false);
        this.f10611a = textView;
        this.b = eVar;
        if (androidx.emoji2.text.i.d()) {
            androidx.emoji2.text.i.a().i(editorInfo);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i2, int i3) {
        Editable editableText = this.f10611a.getEditableText();
        this.b.getClass();
        return org.jose4j.jwa.e.w(this, editableText, i2, i3, false) || super.deleteSurroundingText(i2, i3);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i2, int i3) {
        Editable editableText = this.f10611a.getEditableText();
        this.b.getClass();
        return org.jose4j.jwa.e.w(this, editableText, i2, i3, true) || super.deleteSurroundingTextInCodePoints(i2, i3);
    }
}
