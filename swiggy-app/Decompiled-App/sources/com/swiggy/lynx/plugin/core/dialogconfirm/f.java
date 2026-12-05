package com.swiggy.lynx.plugin.core.dialogconfirm;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26973a;

    public f(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.f26973a = str;
        } else {
            a2.b(i2, 1, d.b);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f26973a, ((f) obj).f26973a);
    }

    public final int hashCode() {
        String str = this.f26973a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return l.t(new StringBuilder("DialogConfirmResponsePayload(id="), this.f26973a, ')');
    }

    public f(String str) {
        this.f26973a = str;
    }
}
