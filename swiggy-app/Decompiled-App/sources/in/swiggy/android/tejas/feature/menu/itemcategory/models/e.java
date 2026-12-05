package in.swiggy.android.tejas.feature.menu.itemcategory.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final String iconId;
    private final boolean isEnabled;

    public e(String str, boolean z) {
        this.iconId = str;
        this.isEnabled = z;
    }

    public final String a() {
        return this.iconId;
    }

    public final boolean b() {
        return this.isEnabled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.iconId, eVar.iconId) && this.isEnabled == eVar.isEnabled;
    }

    public final int hashCode() {
        String str = this.iconId;
        return Boolean.hashCode(this.isEnabled) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("OOSTile(iconId=", this.iconId, ", isEnabled=", this.isEnabled, ")");
    }

    public /* synthetic */ e(int i2) {
        this(null, false);
    }

    public e() {
        this(0);
    }
}
