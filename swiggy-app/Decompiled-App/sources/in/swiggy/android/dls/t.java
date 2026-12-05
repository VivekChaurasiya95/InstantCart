package in.swiggy.android.dls;

import defpackage.w;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45197a;

    public t(String str) {
        str.getClass();
        this.f45197a = str;
    }

    @Override // in.swiggy.android.dls.u
    public final String a() {
        return this.f45197a;
    }

    @Override // in.swiggy.android.dls.u
    public final void b(DlsTextView dlsTextView) {
        dlsTextView.getClass();
        dlsTextView.setCompoundDrawables(null, null, null, null);
        dlsTextView.setText(this.f45197a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Intrinsics.e(this.f45197a, ((t) obj).f45197a);
    }

    public final int hashCode() {
        return this.f45197a.hashCode();
    }

    public final String toString() {
        return w.D("WithoutIcon(text=", this.f45197a, ")");
    }
}
