package androidx.compose.ui.autofill;

import android.view.autofill.AutofillValue;

/* JADX INFO: loaded from: classes.dex */
public final class g implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AutofillValue f6870a;

    public g(AutofillValue autofillValue) {
        this.f6870a = autofillValue;
    }

    public final Boolean a() {
        if (this.f6870a.isToggle()) {
            return Boolean.valueOf(this.f6870a.getToggleValue());
        }
        return null;
    }

    public final CharSequence b() {
        if (this.f6870a.isText()) {
            return this.f6870a.getTextValue();
        }
        return null;
    }
}
