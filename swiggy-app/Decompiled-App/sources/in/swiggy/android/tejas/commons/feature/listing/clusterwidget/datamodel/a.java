package in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends b {

    @NotNull
    private final String hexValue;

    public a(String str) {
        super(0);
        this.hexValue = str;
    }

    public final String b() {
        return this.hexValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.hexValue, ((a) obj).hexValue);
    }

    public final int hashCode() {
        return this.hexValue.hashCode();
    }

    public final String toString() {
        return w.D("Color(hexValue=", this.hexValue, ")");
    }
}
