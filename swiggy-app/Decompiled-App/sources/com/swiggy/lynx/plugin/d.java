package com.swiggy.lynx.plugin;

import com.swiggy.lynx.model.request.f;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27007a;
    public final kotlinx.serialization.b b;

    public /* synthetic */ d(int i2, String str) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, b.f26941a.getDescriptor());
            throw null;
        }
        this.f27007a = str;
        this.b = f.Companion.serializer();
    }

    public final String toString() {
        return this.f27007a;
    }

    public d(String str, kotlinx.serialization.b bVar) {
        bVar.getClass();
        this.f27007a = str;
        this.b = bVar;
    }

    public /* synthetic */ d(String str) {
        this(str, f.Companion.serializer());
    }
}
