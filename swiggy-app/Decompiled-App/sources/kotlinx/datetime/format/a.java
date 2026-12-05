package kotlinx.datetime.format;

import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.internal.format.parser.ParseException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public abstract kotlinx.datetime.internal.format.d a();

    public abstract kotlinx.datetime.internal.format.parser.b b();

    public final Object c(String str) {
        String str2;
        try {
            kotlinx.datetime.internal.format.parser.m mVar = a().f88361c;
            mVar.getClass();
            try {
                return d(com.facebook.appevents.codeless.i.C(mVar, str, b()));
            } catch (IllegalArgumentException e2) {
                String message = e2.getMessage();
                if (message == null) {
                    str2 = "The value parsed from '" + ((Object) str) + "' is invalid";
                } else {
                    str2 = message + " (when parsing '" + ((Object) str) + "')";
                }
                throw new DateTimeFormatException(str2, e2);
            }
        } catch (ParseException e3) {
            throw new DateTimeFormatException("Failed to parse value from '" + ((Object) str) + '\'', e3);
        }
    }

    public abstract Object d(kotlinx.datetime.internal.format.parser.b bVar);
}
