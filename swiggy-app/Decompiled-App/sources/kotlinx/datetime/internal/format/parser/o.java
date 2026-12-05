package kotlinx.datetime.internal.format.parser;

import defpackage.w;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f88389a;

    public o(String str) {
        str.getClass();
        this.f88389a = str;
        if (str.length() <= 0) {
            com.google.gson.internal.c.t("Empty string is not allowed");
            throw null;
        }
        if (org.jose4j.keys.a.a(str.charAt(0))) {
            kotlinx.io.a.q(w.D("String '", str, "' starts with a digit"));
            throw null;
        }
        if (org.jose4j.keys.a.a(str.charAt(str.length() - 1))) {
            kotlinx.io.a.q(w.D("String '", str, "' ends with a digit"));
            throw null;
        }
    }

    @Override // kotlinx.datetime.internal.format.parser.l
    public final Object a(b bVar, final String str, final int i2) {
        String str2 = this.f88389a;
        if (str2.length() + i2 > str.length()) {
            return new g(i2, new in.swiggy.android.widget_item_textbanner.c(this, 27));
        }
        int length = str2.length();
        for (final int i3 = 0; i3 < length; i3++) {
            if (str.charAt(i2 + i3) != str2.charAt(i3)) {
                return new g(i2, new Function0() { // from class: kotlinx.datetime.internal.format.parser.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        StringBuilder sb = new StringBuilder("Expected ");
                        sb.append(this.f88386a.f88389a);
                        sb.append(" but got ");
                        int i4 = i2;
                        sb.append(str.subSequence(i4, i3 + i4 + 1).toString());
                        return sb.toString();
                    }
                });
            }
        }
        return Integer.valueOf(str2.length() + i2);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("'"), this.f88389a, '\'');
    }
}
