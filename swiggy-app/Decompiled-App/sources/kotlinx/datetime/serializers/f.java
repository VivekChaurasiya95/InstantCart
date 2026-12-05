package kotlinx.datetime.serializers;

import com.facebook.internal.x;
import j$.time.format.DateTimeParseException;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.p;
import kotlinx.datetime.q;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.q1;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f88419a = new f();
    public static final q1 b = x.h("kotlinx.datetime.LocalDateTime", kotlinx.serialization.descriptors.f.f88481j);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        p pVar = LocalDateTime.Companion;
        String strY = decoder.y();
        kotlinx.datetime.format.x xVar = q.f88413a;
        pVar.getClass();
        strY.getClass();
        xVar.getClass();
        try {
            String string = strY.toString();
            string.getClass();
            return new LocalDateTime(j$.time.LocalDateTime.parse(org.jose4j.keys.a.b(12, string.toString())));
        } catch (DateTimeParseException e2) {
            throw new DateTimeFormatException(e2);
        }
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        LocalDateTime localDateTime = (LocalDateTime) obj;
        localDateTime.getClass();
        encoder.G(localDateTime.toString());
    }
}
