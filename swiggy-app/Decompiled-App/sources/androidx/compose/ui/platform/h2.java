package androidx.compose.ui.platform;

import android.graphics.Rect;
import java.text.BreakIterator;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h2 {
    public static k1 a(androidx.compose.ui.unit.f fVar) {
        return new k1(0L, fVar.q(com.facebook.appevents.cloudbridge.c.g0(0L)));
    }

    public static androidx.compose.runtime.h1 b() {
        return w2.f8158a;
    }

    public static c c(Locale locale) {
        if (c.f8005e == null) {
            c cVar = new c(0);
            cVar.f8008d = BreakIterator.getCharacterInstance(locale);
            c.f8005e = cVar;
        }
        c cVar2 = c.f8005e;
        cVar2.getClass();
        return cVar2;
    }

    public static e d() {
        if (e.f8028e == null) {
            e eVar = new e();
            new Rect();
            e.f8028e = eVar;
        }
        e eVar2 = e.f8028e;
        eVar2.getClass();
        return eVar2;
    }

    public static c e(Locale locale) {
        if (c.f8006f == null) {
            c cVar = new c(1);
            cVar.f8008d = BreakIterator.getWordInstance(locale);
            c.f8006f = cVar;
        }
        c cVar2 = c.f8006f;
        cVar2.getClass();
        return cVar2;
    }

    public static final String f(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static final androidx.compose.ui.q g(androidx.compose.ui.q qVar, String str) {
        return qVar.then(new g2(str));
    }
}
