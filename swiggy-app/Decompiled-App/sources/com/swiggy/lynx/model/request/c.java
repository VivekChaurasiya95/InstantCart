package com.swiggy.lynx.model.request;

import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.lynx.plugin.d f26937a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f26938c;

    public c(int i2, com.swiggy.lynx.plugin.d dVar, String str, f fVar) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, a.b);
            throw null;
        }
        this.f26937a = dVar;
        this.b = str;
        this.f26938c = fVar;
    }

    public final f a() {
        return this.f26938c;
    }

    public final String b() {
        return this.b;
    }

    public final com.swiggy.lynx.plugin.d c() {
        return this.f26937a;
    }

    public c(com.swiggy.lynx.plugin.d dVar, String str, f fVar) {
        dVar.getClass();
        str.getClass();
        fVar.getClass();
        this.f26937a = dVar;
        this.b = str;
        this.f26938c = fVar;
    }
}
