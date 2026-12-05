package in.swiggy.android.compose.instamart.giftcard.customization.viewmodel;

import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33358a;

    public c(String str) {
        this.f33358a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f33358a.equals(((c) obj).f33358a);
    }

    public final int hashCode() {
        return this.f33358a.hashCode();
    }

    public final String toString() {
        return w.D("Error(message=", this.f33358a, ")");
    }
}
