package androidx.room.util;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11910a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f11911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f11912d;

    public f(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.f11910a = str;
        this.b = map;
        this.f11911c = abstractSet;
        this.f11912d = abstractSet2;
    }

    public static final f a(androidx.sqlite.db.framework.b bVar, String str) {
        return com.bumptech.glide.f.G(new androidx.room.driver.a(bVar), str);
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!this.f11910a.equals(fVar.f11910a) || !this.b.equals(fVar.b) || !Intrinsics.e(this.f11911c, fVar.f11911c)) {
            return false;
        }
        Set set2 = this.f11912d;
        if (set2 == null || (set = fVar.f11912d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.f11911c.hashCode() + androidx.activity.a.d(this.b, this.f11910a.hashCode() * 31, 31);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0053  */
    public final String toString() {
        Collection collectionS0;
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.f11910a);
        sb.append("',\n            |    columns = {");
        sb.append(g.z(CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(6), this.b.values())));
        sb.append("\n            |    foreignKeys = {");
        sb.append(g.z(this.f11911c));
        sb.append("\n            |    indices = {");
        Set set = this.f11912d;
        if (set != null) {
            collectionS0 = CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(7), set);
            if (collectionS0 == null) {
                collectionS0 = EmptyList.f87280a;
            }
        } else {
            collectionS0 = EmptyList.f87280a;
        }
        sb.append(g.z(collectionS0));
        sb.append("\n            |}\n        ");
        return r.d(sb.toString());
    }
}
