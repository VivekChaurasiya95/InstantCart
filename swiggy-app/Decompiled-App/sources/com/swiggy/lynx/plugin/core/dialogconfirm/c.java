package com.swiggy.lynx.plugin.core.dialogconfirm;

import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class c extends com.swiggy.lynx.model.request.f {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26970a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f26971c;

    public c(int i2, String str, String str2, List list) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, a.b);
            throw null;
        }
        this.f26970a = str;
        this.b = str2;
        this.f26971c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f26970a, cVar.f26970a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f26971c, cVar.f26971c);
    }

    public final int hashCode() {
        return this.f26971c.hashCode() + w.b(this.f26970a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DialogConfirmRequestPayload(message=");
        sb.append(this.f26970a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", buttonLabels=");
        return androidx.activity.a.p(sb, this.f26971c, ')');
    }
}
