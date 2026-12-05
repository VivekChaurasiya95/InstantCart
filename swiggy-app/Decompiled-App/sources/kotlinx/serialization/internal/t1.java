package kotlinx.serialization.internal;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public final class t1 implements SerialDescriptor, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SerialDescriptor f88574a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f88575c;

    public t1(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        this.f88574a = serialDescriptor;
        this.b = serialDescriptor.i() + '?';
        this.f88575c = j1.a(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.m
    public final Set a() {
        return this.f88575c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean b() {
        return true;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String str) {
        str.getClass();
        return this.f88574a.c(str);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final com.facebook.appevents.internal.e d() {
        return this.f88574a.d();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        return this.f88574a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t1) {
            return Intrinsics.e(this.f88574a, ((t1) obj).f88574a);
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i2) {
        return this.f88574a.f(i2);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List g(int i2) {
        return this.f88574a.g(i2);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return this.f88574a.getAnnotations();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor h(int i2) {
        return this.f88574a.h(i2);
    }

    public final int hashCode() {
        return this.f88574a.hashCode() * 31;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String i() {
        return this.b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean isInline() {
        return this.f88574a.isInline();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean j(int i2) {
        return this.f88574a.j(i2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f88574a);
        sb.append('?');
        return sb.toString();
    }
}
