package androidx.emoji.widget;

import android.text.InputFilter;
import android.text.Spanned;
import in.swiggy.android.commonsui.view.CommonTextView;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CommonTextView f10559a;
    public a b;

    public b(CommonTextView commonTextView) {
        this.f10559a = commonTextView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
    
        if (r1 != 3) goto L26;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
        CommonTextView commonTextView = this.f10559a;
        if (!commonTextView.isInEditMode()) {
            int iB = androidx.emoji.text.d.a().b();
            if (iB != 0) {
                if (iB == 1) {
                    if ((i5 != 0 || i4 != 0 || spanned.length() != 0 || charSequence != commonTextView.getText()) && charSequence != null) {
                        if (i2 != 0 || i3 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i2, i3);
                        }
                        return androidx.emoji.text.d.a().d(charSequence.length(), charSequence);
                    }
                }
            }
            androidx.emoji.text.d dVarA = androidx.emoji.text.d.a();
            if (this.b == null) {
                this.b = new a(commonTextView);
            }
            a aVar = this.b;
            dVarA.getClass();
            in.swiggy.android.feature.logout.a.n(aVar, "initCallback cannot be null");
            ReentrantReadWriteLock reentrantReadWriteLock = dVarA.f10529a;
            reentrantReadWriteLock.writeLock().lock();
            try {
                int i6 = dVarA.f10530c;
                if (i6 == 1 || i6 == 2) {
                    dVarA.f10531d.post(new androidx.emoji.text.c(Arrays.asList(aVar), i6, null));
                } else {
                    dVarA.b.add(aVar);
                }
                return charSequence;
            } finally {
                reentrantReadWriteLock.writeLock().unlock();
            }
        }
        return charSequence;
    }
}
