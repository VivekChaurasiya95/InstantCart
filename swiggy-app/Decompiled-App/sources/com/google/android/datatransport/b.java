package com.google.android.datatransport;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f16609a;

    public b(Integer num) {
        this.f16609a = num;
    }

    public static b b(Integer num) {
        return new b(num);
    }

    public final Integer a() {
        return this.f16609a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return this.f16609a.equals(((b) obj).f16609a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f16609a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return a1.l(new StringBuilder("ProductData{productId="), this.f16609a, "}");
    }
}
