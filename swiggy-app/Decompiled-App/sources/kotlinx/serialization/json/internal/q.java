package kotlinx.serialization.json.internal;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.serialization.json.d f88673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f88674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f88675h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(kotlinx.serialization.json.b bVar, kotlinx.serialization.json.d dVar) {
        super(bVar, null);
        bVar.getClass();
        dVar.getClass();
        this.f88673f = dVar;
        this.f88674g = dVar.f88608a.size();
        this.f88675h = -1;
    }

    @Override // kotlinx.serialization.json.internal.a
    public final kotlinx.serialization.json.l F(String str) {
        str.getClass();
        return (kotlinx.serialization.json.l) this.f88673f.f88608a.get(Integer.parseInt(str));
    }

    @Override // kotlinx.serialization.json.internal.a
    public final String R(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return String.valueOf(i2);
    }

    @Override // kotlinx.serialization.json.internal.a
    public final kotlinx.serialization.json.l T() {
        return this.f88673f;
    }

    @Override // kotlinx.serialization.encoding.a
    public final int o(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        int i2 = this.f88675h;
        if (i2 >= this.f88674g - 1) {
            return -1;
        }
        int i3 = i2 + 1;
        this.f88675h = i3;
        return i3;
    }
}
