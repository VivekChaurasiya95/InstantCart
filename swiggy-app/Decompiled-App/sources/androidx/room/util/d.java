package androidx.room.util;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11903a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f11905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f11906e;

    public d(List list, List list2, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        list2.getClass();
        this.f11903a = str;
        this.b = str2;
        this.f11904c = str3;
        this.f11905d = list;
        this.f11906e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (Intrinsics.e(this.f11903a, dVar.f11903a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f11904c, dVar.f11904c) && Intrinsics.e(this.f11905d, dVar.f11905d)) {
            return Intrinsics.e(this.f11906e, dVar.f11906e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11906e.hashCode() + l.d(w.b(w.b(this.f11903a.hashCode() * 31, 31, this.b), 31, this.f11904c), 31, this.f11905d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |ForeignKey {\n            |   referenceTable = '");
        sb.append(this.f11903a);
        sb.append("',\n            |   onDelete = '");
        sb.append(this.b);
        sb.append("',\n            |   onUpdate = '");
        sb.append(this.f11904c);
        sb.append("',\n            |   columnNames = {");
        r.b(CollectionsKt.b0(CollectionsKt.r0(this.f11905d), ",", null, null, null, 62));
        r.b("},");
        Unit unit = Unit.f87273a;
        sb.append(unit);
        sb.append("\n            |   referenceColumnNames = {");
        r.b(CollectionsKt.b0(CollectionsKt.r0(this.f11906e), ",", null, null, null, 62));
        r.b(" }");
        sb.append(unit);
        sb.append("\n            |}\n        ");
        return r.b(r.d(sb.toString()));
    }
}
