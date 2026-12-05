package androidx.emoji2.text;

import android.text.PrecomputedText;

/* JADX INFO: loaded from: classes3.dex */
public final class y extends in.swiggy.android.discovery.sheets.a {
    @Override // in.swiggy.android.discovery.sheets.a
    public final boolean F(CharSequence charSequence) {
        return (charSequence instanceof PrecomputedText) || (charSequence instanceof androidx.core.text.d);
    }
}
