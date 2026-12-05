package androidx.compose.ui.text.android.selection;

import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import java.text.BreakIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BreakIterator f8344d;

    public c(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.f8344d = characterInstance;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.h
    public final int A(int i2) {
        return this.f8344d.following(i2);
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.h
    public final int B(int i2) {
        return this.f8344d.preceding(i2);
    }
}
