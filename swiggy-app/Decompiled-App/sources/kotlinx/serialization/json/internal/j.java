package kotlinx.serialization.json.internal;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.serialization.internal.z f88658a;
    public boolean b;

    public j(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        this.f88658a = new kotlinx.serialization.internal.z(serialDescriptor, new JsonElementMarker$origin$1(2, this, j.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0));
    }
}
