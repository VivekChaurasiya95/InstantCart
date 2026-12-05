package androidx.appcompat.app;

import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {
    public static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static androidx.core.os.i b(Configuration configuration) {
        return androidx.core.os.i.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(androidx.core.os.i iVar) {
        LocaleList.setDefault(LocaleList.forLanguageTags(iVar.f9805a.f9806a.toLanguageTags()));
    }

    public static void d(Configuration configuration, androidx.core.os.i iVar) {
        configuration.setLocales(LocaleList.forLanguageTags(iVar.f9805a.f9806a.toLanguageTags()));
    }
}
