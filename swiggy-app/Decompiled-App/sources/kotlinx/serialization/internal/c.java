package kotlinx.serialization.internal;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends s0 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(SerialDescriptor serialDescriptor, int i2) {
        super(serialDescriptor);
        this.b = i2;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String i() {
        switch (this.b) {
            case 0:
                return "kotlin.Array";
            default:
                return "kotlin.collections.HashSet";
        }
    }
}
