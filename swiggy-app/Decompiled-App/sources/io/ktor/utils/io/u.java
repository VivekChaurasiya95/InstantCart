package io.ktor.utils.io;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes8.dex */
public final class u {
    public static final List b = a0.j(new u(1), new u(2), new u(4));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86424a;

    public /* synthetic */ u(int i2) {
        this.f86424a = i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            return this.f86424a == ((u) obj).f86424a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f86424a);
    }

    public final String toString() {
        int i2 = this.f86424a;
        if (i2 == 1) {
            return "CR";
        }
        if (i2 == 2) {
            return "LF";
        }
        if (i2 == 4) {
            return "CRLF";
        }
        List list = b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if ((((u) obj).f86424a | i2) == i2) {
                arrayList.add(obj);
            }
        }
        return arrayList.toString();
    }
}
