package kotlinx.serialization.json;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.q0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements SerialDescriptor {
    public static final a0 b = new a0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f88602c = "kotlinx.serialization.json.JsonObject";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q0 f88603a;

    public a0() {
        com.facebook.appevents.j.V(kotlin.jvm.internal.t.f87459a);
        this.f88603a = com.facebook.appevents.j.d(z1.f88597a, n.f88699a).f88568c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean b() {
        this.f88603a.getClass();
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String str) {
        str.getClass();
        return this.f88603a.c(str);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final com.facebook.appevents.internal.e d() {
        this.f88603a.getClass();
        return kotlinx.serialization.descriptors.j.f88494d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        this.f88603a.getClass();
        return 2;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i2) {
        this.f88603a.getClass();
        return String.valueOf(i2);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List g(int i2) {
        return this.f88603a.g(i2);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        this.f88603a.getClass();
        return EmptyList.f87280a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor h(int i2) {
        return this.f88603a.h(i2);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String i() {
        return f88602c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean isInline() {
        this.f88603a.getClass();
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean j(int i2) {
        this.f88603a.j(i2);
        return false;
    }
}
