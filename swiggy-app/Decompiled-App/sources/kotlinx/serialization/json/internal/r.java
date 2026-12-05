package kotlinx.serialization.json.internal;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlinx.serialization.json.z f88676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f88677k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f88678l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f88679m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(kotlinx.serialization.json.b bVar, kotlinx.serialization.json.z zVar) {
        super(bVar, zVar, (String) null, 12);
        bVar.getClass();
        this.f88676j = zVar;
        List listE0 = CollectionsKt.E0(zVar.f88705a.keySet());
        this.f88677k = listE0;
        this.f88678l = listE0.size() * 2;
        this.f88679m = -1;
    }

    @Override // kotlinx.serialization.json.internal.p, kotlinx.serialization.json.internal.a
    public final kotlinx.serialization.json.l F(String str) {
        str.getClass();
        return this.f88679m % 2 == 0 ? kotlinx.serialization.json.m.c(str) : (kotlinx.serialization.json.l) p0.d(this.f88676j, str);
    }

    @Override // kotlinx.serialization.json.internal.p, kotlinx.serialization.json.internal.a
    public final String R(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return (String) this.f88677k.get(i2 / 2);
    }

    @Override // kotlinx.serialization.json.internal.p, kotlinx.serialization.json.internal.a
    public final kotlinx.serialization.json.l T() {
        return this.f88676j;
    }

    @Override // kotlinx.serialization.json.internal.p
    /* JADX INFO: renamed from: Y */
    public final kotlinx.serialization.json.z T() {
        return this.f88676j;
    }

    @Override // kotlinx.serialization.json.internal.p, kotlinx.serialization.json.internal.a, kotlinx.serialization.encoding.a
    public final void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    @Override // kotlinx.serialization.json.internal.p, kotlinx.serialization.encoding.a
    public final int o(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        int i2 = this.f88679m;
        if (i2 >= this.f88678l - 1) {
            return -1;
        }
        int i3 = i2 + 1;
        this.f88679m = i3;
        return i3;
    }
}
