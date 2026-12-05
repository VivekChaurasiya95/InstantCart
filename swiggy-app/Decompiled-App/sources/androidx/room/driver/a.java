package androidx.room.driver;

import java.io.IOException;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class a implements androidx.sqlite.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.sqlite.db.framework.b f11784a;

    public a(androidx.sqlite.db.framework.b bVar) {
        bVar.getClass();
        this.f11784a = bVar;
    }

    @Override // androidx.sqlite.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final i u1(String str) {
        int i2;
        str.getClass();
        androidx.sqlite.db.framework.b bVar = this.f11784a;
        bVar.getClass();
        String upperCase = StringsKt.u0(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        int length = upperCase.length() - 2;
        int i3 = -1;
        if (length >= 0) {
            int iQ = 0;
            loop0: while (iQ < length) {
                char cCharAt = upperCase.charAt(iQ);
                if (Intrinsics.f(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iQ2 = iQ + 1;
                            if (upperCase.charAt(iQ2) == '*') {
                                do {
                                    iQ2 = StringsKt.Q(upperCase, '*', iQ2 + 1, 4);
                                    if (iQ2 >= 0) {
                                        i2 = iQ2 + 1;
                                        if (i2 >= length) {
                                            break;
                                        }
                                    } else {
                                        break loop0;
                                    }
                                } while (upperCase.charAt(i2) != '/');
                                iQ = iQ2 + 2;
                            }
                        }
                        i3 = iQ;
                        break;
                    }
                    if (upperCase.charAt(iQ + 1) == '-') {
                        iQ = StringsKt.Q(upperCase, '\n', iQ + 2, 4);
                        if (iQ < 0) {
                            break;
                        }
                    } else {
                        i3 = iQ;
                        break;
                    }
                }
                iQ++;
            }
        }
        String strSubstring = (i3 < 0 || i3 > upperCase.length()) ? null : upperCase.substring(i3, Math.min(i3 + 3, upperCase.length()));
        if (strSubstring == null) {
            return new h(bVar, str);
        }
        int iHashCode = strSubstring.hashCode();
        if (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) {
            return new h(bVar, str);
        }
        g gVar = new g(bVar, str);
        gVar.f11790d = new int[0];
        gVar.f11791e = new long[0];
        gVar.f11792f = new double[0];
        gVar.f11793g = new String[0];
        gVar.f11794h = new byte[0][];
        return gVar;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f11784a.close();
    }
}
