package androidx.appcompat.widget;

import android.view.textclassifier.TextClassifier;

/* JADX INFO: loaded from: classes3.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppCompatEditText f855a;

    public x(AppCompatEditText appCompatEditText) {
        this.f855a = appCompatEditText;
    }

    public final TextClassifier a() {
        return super/*android.widget.EditText*/.getTextClassifier();
    }

    public final void b(TextClassifier textClassifier) {
        super/*android.widget.EditText*/.setTextClassifier(textClassifier);
    }
}
