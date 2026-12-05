package com.moengage.campaigns.core.model;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23919a;

    public /* synthetic */ c(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.f23919a = str;
        } else {
            a2.b(i2, 1, a.f23918a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f23919a, ((c) obj).f23919a);
    }

    public final int hashCode() {
        String str = this.f23919a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return l.t(new StringBuilder("AccessibilityData(contentDescription="), this.f23919a, ')');
    }

    public c(String str) {
        this.f23919a = str;
    }
}
