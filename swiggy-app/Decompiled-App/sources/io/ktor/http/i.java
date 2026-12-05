package io.ktor.http;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86197a;
    public final List b;

    public i(String str, List list) {
        Object next;
        String str2;
        str.getClass();
        list.getClass();
        this.f86197a = str;
        this.b = list;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((j) next).f86198a, "q"));
        j jVar = (j) next;
        if (jVar == null || (str2 = jVar.b) == null) {
            return;
        }
        kotlin.text.w.f(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f86197a, iVar.f86197a) && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f86197a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeaderValue(value=");
        sb.append(this.f86197a);
        sb.append(", params=");
        return androidx.activity.a.p(sb, this.b, ')');
    }
}
