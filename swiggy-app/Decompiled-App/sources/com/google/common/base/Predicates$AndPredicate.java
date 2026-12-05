package com.google.common.base;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class Predicates$AndPredicate<T> implements m, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f22900a;

    public Predicates$AndPredicate(List list) {
        this.f22900a = list;
    }

    @Override // com.google.common.base.m
    public final boolean apply(Object obj) {
        int i2 = 0;
        while (true) {
            List list = this.f22900a;
            if (i2 >= list.size()) {
                return true;
            }
            if (!((m) list.get(i2)).apply(obj)) {
                return false;
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Predicates$AndPredicate) {
            return this.f22900a.equals(((Predicates$AndPredicate) obj).f22900a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f22900a.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z = true;
        for (T t : this.f22900a) {
            if (!z) {
                sb.append(',');
            }
            sb.append(t);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
