package com.swiggy.lynx.plugin.core.dialogalert;

import androidx.camera.camera2.internal.l;
import com.swiggy.lynx.model.request.f;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class c extends f {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26967a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26968c;

    public c(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, a.b);
            throw null;
        }
        this.f26967a = str;
        this.b = str2;
        this.f26968c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f26967a, cVar.f26967a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f26968c, cVar.f26968c);
    }

    public final int hashCode() {
        return this.f26968c.hashCode() + w.b(this.f26967a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DialogAlertRequestPayload(message=");
        sb.append(this.f26967a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", buttonName=");
        return l.t(sb, this.f26968c, ')');
    }
}
