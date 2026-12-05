package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f10613a;
    public c b;

    public d(TextView textView) {
        this.f10613a = textView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r1 != 3) goto L27;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
        TextView textView = this.f10613a;
        if (!textView.isInEditMode()) {
            int iC = androidx.emoji2.text.i.a().c();
            if (iC != 0) {
                if (iC == 1) {
                    if ((i5 != 0 || i4 != 0 || spanned.length() != 0 || charSequence != textView.getText()) && charSequence != null) {
                        if (i2 != 0 || i3 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i2, i3);
                        }
                        return androidx.emoji2.text.i.a().g(0, charSequence.length(), 0, charSequence);
                    }
                }
            }
            androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
            if (this.b == null) {
                this.b = new c(textView, this);
            }
            iVarA.h(this.b);
            return charSequence;
        }
        return charSequence;
    }
}
