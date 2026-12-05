package in.swiggy.android.tejas.feature.referral.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final String permission;

    @NotNull
    private final Map<String, String> queryMap;

    public d(String str, LinkedHashMap linkedHashMap) {
        this.permission = str;
        this.queryMap = linkedHashMap;
    }

    public final String a() {
        return this.permission;
    }

    public final Map b() {
        return this.queryMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.permission, dVar.permission) && Intrinsics.e(this.queryMap, dVar.queryMap);
    }

    public final int hashCode() {
        return this.queryMap.hashCode() + (this.permission.hashCode() * 31);
    }

    public final String toString() {
        return "ContactSyncRequestHeader(permission=" + this.permission + ", queryMap=" + this.queryMap + ")";
    }
}
