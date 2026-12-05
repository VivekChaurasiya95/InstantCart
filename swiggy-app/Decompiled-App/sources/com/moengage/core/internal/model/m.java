package com.moengage.core.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class m {

    @NotNull
    public static final l Companion = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24354a;
    public final String b;

    public /* synthetic */ m(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, k.f24345a.getDescriptor());
            throw null;
        }
        this.f24354a = str;
        this.b = str2;
    }

    public static final /* synthetic */ void a(m mVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.z(serialDescriptor, 0, mVar.f24354a);
        bVar.z(serialDescriptor, 1, mVar.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f24354a, mVar.f24354a) && Intrinsics.e(this.b, mVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f24354a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntegrationMeta(type=");
        sb.append(this.f24354a);
        sb.append(", version=");
        return androidx.camera.camera2.internal.l.t(sb, this.b, ')');
    }
}
