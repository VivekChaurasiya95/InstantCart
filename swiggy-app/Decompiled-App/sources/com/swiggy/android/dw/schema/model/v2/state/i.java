package com.swiggy.android.dw.schema.model.v2.state;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26110a;
    public final String b;

    public /* synthetic */ i(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, g.f26109a.getDescriptor());
            throw null;
        }
        this.f26110a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f26110a, iVar.f26110a) && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f26110a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("StateTrigger(name=", this.f26110a, ", value=", this.b, ")");
    }
}
