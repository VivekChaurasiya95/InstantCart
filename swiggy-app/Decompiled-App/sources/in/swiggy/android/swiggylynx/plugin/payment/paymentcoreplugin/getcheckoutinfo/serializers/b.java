package in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.getcheckoutinfo.serializers;

import com.facebook.internal.x;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.m;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.q1;
import kotlinx.serialization.json.l;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f65574a = new b();
    public static final q1 b = x.h("Restaurant", f.f88481j);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        Restaurant restaurant = (Restaurant) m.t().a(decoder.y(), Restaurant.class);
        restaurant.getClass();
        return restaurant;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        Restaurant restaurant = (Restaurant) obj;
        restaurant.getClass();
        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
        String string = restaurant.toString();
        string.getClass();
        encoder.e(l.Companion.serializer(), aVar.e(string));
    }
}
