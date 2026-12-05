package kotlinx.serialization.json.internal;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.serialization.json.l f88662f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(kotlinx.serialization.json.b bVar, kotlinx.serialization.json.l lVar, String str) {
        super(bVar, str);
        bVar.getClass();
        lVar.getClass();
        this.f88662f = lVar;
        this.f88640a.add("primitive");
    }

    @Override // kotlinx.serialization.json.internal.a
    public final kotlinx.serialization.json.l F(String str) {
        str.getClass();
        if (str == "primitive") {
            return this.f88662f;
        }
        com.google.gson.internal.c.t("This input can only handle primitives with 'primitive' tag");
        return null;
    }

    @Override // kotlinx.serialization.json.internal.a
    public final kotlinx.serialization.json.l T() {
        return this.f88662f;
    }

    @Override // kotlinx.serialization.encoding.a
    public final int o(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return 0;
    }

    public /* synthetic */ n(kotlinx.serialization.json.b bVar, kotlinx.serialization.json.l lVar) {
        this(bVar, lVar, null);
    }
}
