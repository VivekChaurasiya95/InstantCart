package io.ktor.util;

import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86244a;
    public final io.ktor.util.reflect.a b;

    public a(String str, io.ktor.util.reflect.a aVar) {
        this.f86244a = str;
        this.b = aVar;
        if (StringsKt.T(str)) {
            com.google.gson.internal.c.t("Name can't be blank");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f86244a.equals(aVar.f86244a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f86244a.hashCode() * 31);
    }

    public final String toString() {
        return "AttributeKey: ".concat(this.f86244a);
    }
}
