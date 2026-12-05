package com.swiggy.lynx.plugin.core.getsupportednbtypes;

import java.util.List;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f26976a;

    public c(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.f26976a = list;
        } else {
            a2.b(i2, 1, a.b);
            throw null;
        }
    }

    public c(List list) {
        list.getClass();
        this.f26976a = list;
    }
}
