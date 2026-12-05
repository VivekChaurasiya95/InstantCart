package kotlinx.datetime.serializers;

import com.facebook.internal.x;
import j$.time.format.DateTimeParseException;
import kotlin.Lazy;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.YearMonth;
import kotlinx.datetime.format.u0;
import kotlinx.datetime.y;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.q1;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f88425a = new l();
    public static final q1 b = x.h("kotlinx.datetime.YearMonth", kotlinx.serialization.descriptors.f.f88481j);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        y yVar = YearMonth.Companion;
        String strY = decoder.y();
        Lazy lazy = u0.b;
        kotlinx.datetime.format.a aVar = (kotlinx.datetime.format.a) lazy.getF87262a();
        yVar.getClass();
        strY.getClass();
        aVar.getClass();
        if (aVar != ((kotlinx.datetime.format.a) lazy.getF87262a())) {
            return (YearMonth) aVar.c(strY);
        }
        try {
            String string = strY.toString();
            string.getClass();
            return new YearMonth(j$.time.YearMonth.parse(org.jose4j.keys.a.b(3, string.toString())));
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
        YearMonth yearMonth = (YearMonth) obj;
        yearMonth.getClass();
        encoder.G(yearMonth.toString());
    }
}
