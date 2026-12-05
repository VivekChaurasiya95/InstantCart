package in.swiggy.android.tejas.feature.scenefloatingwidget.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final String info;

    public e(String str) {
        this.info = str;
    }

    public final String a() {
        return this.info;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.info, ((e) obj).info);
    }

    public final int hashCode() {
        String str = this.info;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("TextInfo(info=", this.info, ")");
    }

    public e() {
        this(null);
    }
}
