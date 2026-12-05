package kotlinx.datetime;

import j$.time.DateTimeException;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class s {
    public static t a() {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        zoneIdSystemDefault.getClass();
        return c(zoneIdSystemDefault);
    }

    public static t b(String str) throws Exception {
        str.getClass();
        try {
            if (str.equals("z")) {
                str = "Z";
            }
            ZoneId zoneIdOf = ZoneId.of(str);
            zoneIdOf.getClass();
            return c(zoneIdOf);
        } catch (Exception e2) {
            if (e2 instanceof DateTimeException) {
                throw new IllegalTimeZoneException(e2);
            }
            throw e2;
        }
    }

    public static t c(ZoneId zoneId) {
        boolean zIsFixedOffset;
        zoneId.getClass();
        if (zoneId instanceof ZoneOffset) {
            ZoneOffset zoneOffset = (ZoneOffset) zoneId;
            new UtcOffset(zoneOffset);
            return new l(zoneOffset);
        }
        try {
            zIsFixedOffset = zoneId.getRules().isFixedOffset();
        } catch (ArrayIndexOutOfBoundsException unused) {
            zIsFixedOffset = false;
        }
        if (!zIsFixedOffset) {
            return new t(zoneId);
        }
        ZoneId zoneIdNormalized = zoneId.normalized();
        zoneIdNormalized.getClass();
        new UtcOffset((ZoneOffset) zoneIdNormalized);
        return new l(zoneId);
    }

    @NotNull
    public final KSerializer serializer() {
        return kotlinx.datetime.serializers.j.f88423a;
    }
}
