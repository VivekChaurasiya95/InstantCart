package androidx.room.util;

import androidx.camera.camera2.internal.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import kotlin.text.x;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11907a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f11908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f11909d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    public e(String str, boolean z, List list, List list2) {
        str.getClass();
        list.getClass();
        list2.getClass();
        this.f11907a = str;
        this.b = z;
        this.f11908c = list;
        this.f11909d = list2;
        List arrayList = list2;
        if (arrayList.isEmpty()) {
            int size = list.size();
            arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add("ASC");
            }
        }
        this.f11909d = (List) arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            String str = eVar.f11907a;
            if (this.b == eVar.b && Intrinsics.e(this.f11908c, eVar.f11908c) && Intrinsics.e(this.f11909d, eVar.f11909d)) {
                String str2 = this.f11907a;
                return x.x(str2, "index_", false) ? x.x(str, "index_", false) : str2.equals(str);
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f11907a;
        return this.f11909d.hashCode() + l.d((((x.x(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.b ? 1 : 0)) * 31, 31, this.f11908c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Index {\n            |   name = '");
        sb.append(this.f11907a);
        sb.append("',\n            |   unique = '");
        sb.append(this.b);
        sb.append("',\n            |   columns = {");
        r.b(CollectionsKt.b0(this.f11908c, ",", null, null, null, 62));
        r.b("},");
        Unit unit = Unit.f87273a;
        sb.append(unit);
        sb.append("\n            |   orders = {");
        r.b(CollectionsKt.b0(this.f11909d, ",", null, null, null, 62));
        r.b(" }");
        sb.append(unit);
        sb.append("\n            |}\n        ");
        return r.b(r.d(sb.toString()));
    }
}
