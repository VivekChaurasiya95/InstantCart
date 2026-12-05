package androidx.compose.ui.text.android.selection;

import android.text.TextPaint;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f8342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextPaint f8343e;

    public b(CharSequence charSequence, TextPaint textPaint) {
        this.f8342d = charSequence;
        this.f8343e = textPaint;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.h
    public final int A(int i2) {
        CharSequence charSequence = this.f8342d;
        return this.f8343e.getTextRunCursor(charSequence, 0, charSequence.length(), false, i2, 0);
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.h
    public final int B(int i2) {
        CharSequence charSequence = this.f8342d;
        return this.f8343e.getTextRunCursor(charSequence, 0, charSequence.length(), false, i2, 2);
    }
}
