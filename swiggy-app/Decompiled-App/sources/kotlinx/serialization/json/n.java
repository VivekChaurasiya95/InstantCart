package kotlinx.serialization.json;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f88699a = new n();
    public static final kotlinx.serialization.descriptors.g b = com.facebook.internal.x.v("kotlinx.serialization.json.JsonElement", kotlinx.serialization.descriptors.d.b, new SerialDescriptor[0], new in.swiggy.swiggylytics.core.store.e(5));

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return in.swiggy.android.network.interceptors.v.d(decoder).i();
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        in.swiggy.android.network.interceptors.v.e(encoder);
        if (lVar instanceof d0) {
            encoder.e(e0.f88611a, lVar);
            return;
        }
        if (lVar instanceof z) {
            encoder.e(b0.f88607a, lVar);
        } else if (lVar instanceof d) {
            encoder.e(f.f88612a, lVar);
        } else {
            androidx.work.impl.model.p.j();
        }
    }
}
