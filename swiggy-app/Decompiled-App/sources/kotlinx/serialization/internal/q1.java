package kotlinx.serialization.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public final class q1 implements SerialDescriptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f88566a;
    public final kotlinx.serialization.descriptors.f b;

    public q1(String str, kotlinx.serialization.descriptors.f fVar) {
        fVar.getClass();
        this.f88566a = str;
        this.b = fVar;
    }

    public final void a() {
        throw new IllegalStateException(androidx.camera.camera2.internal.l.v(new StringBuilder("Primitive descriptor "), this.f88566a, " does not have elements"));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String str) {
        str.getClass();
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final com.facebook.appevents.internal.e d() {
        return this.b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return this.f88566a.equals(q1Var.f88566a) && Intrinsics.e(this.b, q1Var.b);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i2) {
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List g(int i2) {
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor h(int i2) {
        a();
        throw null;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.f88566a.hashCode();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String i() {
        return this.f88566a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean j(int i2) {
        a();
        throw null;
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("PrimitiveDescriptor("), this.f88566a, ')');
    }
}
