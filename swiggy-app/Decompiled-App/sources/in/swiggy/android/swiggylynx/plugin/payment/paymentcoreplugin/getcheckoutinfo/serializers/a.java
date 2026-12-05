package in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.getcheckoutinfo.serializers;

import com.facebook.internal.x;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.j;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.jvm.internal.m;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.q1;
import kotlinx.serialization.json.l;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f65573a = new a();
    public static final q1 b = x.h(j.LABEL_TYPE_ADDRESS, f.f88481j);

    /* JADX WARN: Code duplicated, block: B:6:0x002b  */
    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        Address.Companion companion = Address.INSTANCE;
        String strY = decoder.y();
        companion.getClass();
        strY.getClass();
        Address address = (Address) m.t().a(strY, Address.class);
        if (address.getAnnotationString() != null) {
            String annotationString = address.getAnnotationString();
            annotationString.getClass();
            if (annotationString.length() == 0) {
                address.x0("Other");
            }
        } else {
            address.x0("Other");
        }
        String annotationString2 = address.getAnnotationString();
        if ("Home".equalsIgnoreCase(annotationString2)) {
            i2 = 1;
        } else if ("Work".equalsIgnoreCase(annotationString2)) {
            i2 = 2;
        } else {
            i2 = "Friends and Family".equalsIgnoreCase(annotationString2) ? 4 : 3;
        }
        address.annotationTag = i2;
        return address;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        Address address = (Address) obj;
        address.getClass();
        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
        String strC = m.t().c(address);
        strC.getClass();
        encoder.e(l.Companion.serializer(), aVar.e(strC));
    }
}
