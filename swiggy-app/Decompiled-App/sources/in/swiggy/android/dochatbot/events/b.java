package in.swiggy.android.dochatbot.events;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45518a;

    public b(String str) {
        this.f45518a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f45518a, ((b) obj).f45518a);
    }

    public final int hashCode() {
        String str = this.f45518a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("FocusTextField(text=", this.f45518a, ")");
    }
}
