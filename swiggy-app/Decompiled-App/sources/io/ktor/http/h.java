package io.ktor.http;

import java.util.List;
import java.util.Set;
import kotlin.collections.EmptySet;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f86196c = new h();

    @Override // io.ktor.util.h
    public final Set a() {
        return EmptySet.f87282a;
    }

    @Override // io.ktor.util.h
    public final boolean c() {
        return true;
    }

    @Override // io.ktor.util.h
    public final List d(String str) {
        str.getClass();
        return null;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w) && ((w) obj).isEmpty();
    }

    @Override // io.ktor.util.h
    public final boolean isEmpty() {
        return true;
    }

    public final String toString() {
        return "Parameters " + EmptySet.f87282a;
    }
}
