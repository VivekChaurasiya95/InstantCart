package androidx.room.util;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.r;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11897a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f11900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11902g;

    public c(int i2, int i3, String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        this.f11897a = str;
        this.b = str2;
        this.f11898c = z;
        this.f11899d = i2;
        this.f11900e = str3;
        this.f11901f = i3;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.f11902g = StringsKt.K(upperCase, "INT", false) ? 3 : (StringsKt.K(upperCase, "CHAR", false) || StringsKt.K(upperCase, "CLOB", false) || StringsKt.K(upperCase, "TEXT", false)) ? 2 : StringsKt.K(upperCase, "BLOB", false) ? 5 : (StringsKt.K(upperCase, "REAL", false) || StringsKt.K(upperCase, "FLOA", false) || StringsKt.K(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c) {
                boolean z = this.f11899d > 0;
                c cVar = (c) obj;
                int i2 = cVar.f11901f;
                if (z == (cVar.f11899d > 0) && Intrinsics.e(this.f11897a, cVar.f11897a) && this.f11898c == cVar.f11898c) {
                    String str = cVar.f11900e;
                    int i3 = this.f11901f;
                    String str2 = this.f11900e;
                    if ((i3 != 1 || i2 != 2 || str2 == null || g.s(str2, str)) && ((i3 != 2 || i2 != 1 || str == null || g.s(str, str2)) && ((i3 == 0 || i3 != i2 || (str2 == null ? str == null : g.s(str2, str))) && this.f11902g == cVar.f11902g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.f11897a.hashCode() * 31) + this.f11902g) * 31) + (this.f11898c ? 1231 : 1237)) * 31) + this.f11899d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.f11897a);
        sb.append("',\n            |   type = '");
        sb.append(this.b);
        sb.append("',\n            |   affinity = '");
        sb.append(this.f11902g);
        sb.append("',\n            |   notNull = '");
        sb.append(this.f11898c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.f11899d);
        sb.append("',\n            |   defaultValue = '");
        String str = this.f11900e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return r.b(r.d(sb.toString()));
    }
}
