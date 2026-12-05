package in.swiggy.android.tejas.feature.search.models;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final String contextualSearchMetadata;

    public b(String str) {
        this.contextualSearchMetadata = str;
    }

    public final String a() {
        return this.contextualSearchMetadata;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.contextualSearchMetadata, ((b) obj).contextualSearchMetadata);
    }

    public final int hashCode() {
        String str = this.contextualSearchMetadata;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("SearchRequestParameters(contextualSearchMetadata=", this.contextualSearchMetadata, ")");
    }

    public b() {
        this(null);
    }
}
