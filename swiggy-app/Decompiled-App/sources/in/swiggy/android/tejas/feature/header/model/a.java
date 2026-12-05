package in.swiggy.android.tejas.feature.header.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String icon;

    public a(String str) {
        str.getClass();
        this.icon = str;
    }

    public final String a() {
        return this.icon;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.icon, ((a) obj).icon);
    }

    public final int hashCode() {
        return this.icon.hashCode();
    }

    public final String toString() {
        return w.D("AccountIconData(icon=", this.icon, ")");
    }
}
