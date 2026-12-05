package kotlinx.datetime.serializers;

import com.facebook.internal.x;
import j$.time.format.DateTimeParseException;
import kotlin.Lazy;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.format.a0;
import kotlinx.datetime.format.b0;
import kotlinx.datetime.r;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.q1;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f88420a = new g();
    public static final q1 b = x.h("kotlinx.datetime.LocalTime", kotlinx.serialization.descriptors.f.f88481j);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        r rVar = LocalTime.Companion;
        String strY = decoder.y();
        Lazy lazy = b0.f88304a;
        a0 a0Var = (a0) lazy.getF87262a();
        rVar.getClass();
        strY.getClass();
        a0Var.getClass();
        if (a0Var != ((a0) lazy.getF87262a())) {
            return (LocalTime) a0Var.c(strY);
        }
        try {
            return new LocalTime(j$.time.LocalTime.parse(strY));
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
        LocalTime localTime = (LocalTime) obj;
        localTime.getClass();
        encoder.G(localTime.toString());
    }
}
