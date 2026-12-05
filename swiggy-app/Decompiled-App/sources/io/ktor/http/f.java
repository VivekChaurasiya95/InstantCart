package io.ktor.http;

import java.nio.charset.Charset;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f86194a = 0;

    static {
        kotlin.collections.x.U(new String[]{"json", "ld+json", "xml", "xhtml+xml", "rss+xml", "atom+xml", "x-www-form-urlencoded", "svg+xml"});
    }

    public static final Charset a(e eVar) {
        eVar.getClass();
        String strA = eVar.a("charset");
        if (strA == null) {
            return null;
        }
        try {
            Charsets.f87533a.getClass();
            Charset charsetForName = Charset.forName(strA);
            charsetForName.getClass();
            return charsetForName;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
