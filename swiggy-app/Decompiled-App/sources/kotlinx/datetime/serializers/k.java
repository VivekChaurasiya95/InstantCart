package kotlinx.datetime.serializers;

import com.facebook.internal.x;
import j$.time.format.DateTimeFormatter;
import kotlin.Lazy;
import kotlinx.datetime.UtcOffset;
import kotlinx.datetime.format.k0;
import kotlinx.datetime.format.l0;
import kotlinx.datetime.u;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.q1;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f88424a = new k();
    public static final q1 b = x.h("kotlinx.datetime.UtcOffset", kotlinx.serialization.descriptors.f.f88481j);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        u uVar = UtcOffset.Companion;
        String strY = decoder.y();
        Lazy lazy = l0.f88318a;
        k0 k0Var = (k0) lazy.getF87262a();
        uVar.getClass();
        strY.getClass();
        k0Var.getClass();
        if (k0Var == ((k0) lazy.getF87262a())) {
            DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) kotlinx.datetime.x.f88428a.getF87262a();
            dateTimeFormatter.getClass();
            return kotlinx.datetime.x.b(strY, dateTimeFormatter);
        }
        if (k0Var == ((k0) l0.b.getF87262a())) {
            DateTimeFormatter dateTimeFormatter2 = (DateTimeFormatter) kotlinx.datetime.x.b.getF87262a();
            dateTimeFormatter2.getClass();
            return kotlinx.datetime.x.b(strY, dateTimeFormatter2);
        }
        if (k0Var != ((k0) l0.f88319c.getF87262a())) {
            return (UtcOffset) k0Var.c(strY);
        }
        DateTimeFormatter dateTimeFormatter3 = (DateTimeFormatter) kotlinx.datetime.x.f88429c.getF87262a();
        dateTimeFormatter3.getClass();
        return kotlinx.datetime.x.b(strY, dateTimeFormatter3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        UtcOffset utcOffset = (UtcOffset) obj;
        utcOffset.getClass();
        encoder.G(utcOffset.toString());
    }
}
