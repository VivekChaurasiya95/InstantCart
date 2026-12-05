package in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.serializers;

import com.facebook.internal.x;
import in.swiggy.android.tejas.oldapi.models.cart.d;
import kotlin.jvm.internal.m;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.q1;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.l;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f65126a = new a();
    public static final q1 b = x.h("CartItems", f.f88481j);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        Object objA = m.t().a(decoder.y(), d.class);
        objA.getClass();
        return (d) objA;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        kotlinx.serialization.json.a aVar = b.f88604d;
        String strC = m.t().c(dVar);
        strC.getClass();
        encoder.e(l.Companion.serializer(), aVar.e(strC));
    }
}
