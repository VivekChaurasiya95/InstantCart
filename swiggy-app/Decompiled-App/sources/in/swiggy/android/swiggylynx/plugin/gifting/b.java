package in.swiggy.android.swiggylynx.plugin.gifting;

import com.facebook.internal.x;
import kotlin.jvm.internal.m;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.l;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f65364a = new b();

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        Object objA = m.t().a(decoder.y(), a.class);
        objA.getClass();
        return (a) objA;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return x.h("GiftingCartItem", f.f88481j);
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        a aVar = (a) obj;
        aVar.getClass();
        kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
        String strC = m.t().c(aVar);
        strC.getClass();
        encoder.e(l.Companion.serializer(), aVar2.e(strC));
    }
}
