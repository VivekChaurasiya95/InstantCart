package kotlinx.datetime.serializers;

import com.facebook.internal.x;
import j$.time.format.DateTimeParseException;
import kotlin.Lazy;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.format.v;
import kotlinx.datetime.m;
import kotlinx.datetime.n;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.q1;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f88418a = new e();
    public static final q1 b = x.h("kotlinx.datetime.LocalDate", kotlinx.serialization.descriptors.f.f88481j);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        m mVar = LocalDate.Companion;
        String strY = decoder.y();
        int i2 = n.f88410a;
        Lazy lazy = v.f88349a;
        kotlinx.datetime.format.a aVar = (kotlinx.datetime.format.a) lazy.getF87262a();
        mVar.getClass();
        strY.getClass();
        aVar.getClass();
        if (aVar != ((kotlinx.datetime.format.a) lazy.getF87262a())) {
            return (LocalDate) aVar.c(strY);
        }
        try {
            String string = strY.toString();
            string.getClass();
            return new LocalDate(j$.time.LocalDate.parse(org.jose4j.keys.a.b(6, string.toString())));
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
        LocalDate localDate = (LocalDate) obj;
        localDate.getClass();
        encoder.G(localDate.toString());
    }
}
