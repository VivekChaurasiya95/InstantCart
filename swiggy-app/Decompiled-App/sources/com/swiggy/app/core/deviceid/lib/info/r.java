package com.swiggy.app.core.deviceid.lib.info;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class r {

    @NotNull
    public static final q Companion = new q();
    public static final KSerializer[] b = {new kotlinx.serialization.internal.e(m.f26450a, 0)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f26476a;

    public /* synthetic */ r(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.f26476a = list;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, p.f26465a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && Intrinsics.e(this.f26476a, ((r) obj).f26476a);
    }

    public final int hashCode() {
        return this.f26476a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("CameraInfo(cameraList=", ")", this.f26476a);
    }

    public r(List list) {
        list.getClass();
        this.f26476a = list;
    }
}
