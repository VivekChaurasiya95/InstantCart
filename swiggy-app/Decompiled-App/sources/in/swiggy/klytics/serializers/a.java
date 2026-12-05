package in.swiggy.klytics.serializers;

import com.facebook.internal.x;
import in.swiggy.klytics.model.input.e;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f84651a = new a();

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return new e();
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return x.h("ExtraParams", f.f88481j);
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        eVar.f84632a.getClass();
        encoder.G("-");
    }
}
