package in.swiggy.android.widget.rating.item.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76574a;

    public a(String str) {
        str.getClass();
        this.f76574a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f76574a, ((a) obj).f76574a);
    }

    public final int hashCode() {
        return this.f76574a.hashCode();
    }

    public final String toString() {
        return w.D("ImageClicked(itemId=", this.f76574a, ")");
    }
}
