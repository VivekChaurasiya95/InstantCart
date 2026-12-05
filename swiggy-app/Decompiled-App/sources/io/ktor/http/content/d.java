package io.ktor.http.content;

import io.ktor.http.e;
import io.ktor.http.f;
import java.nio.charset.Charset;
import kotlin.text.Charsets;
import kotlin.text.b0;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86187a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f86188c;

    public d(String str, e eVar) {
        str.getClass();
        eVar.getClass();
        this.f86187a = str;
        this.b = eVar;
        Charset charsetA = f.a(eVar);
        this.f86188c = in.swiggy.android.widget.instamart.grid.di.a.B(str, charsetA == null ? Charsets.UTF_8 : charsetA);
    }

    @Override // io.ktor.http.content.c
    public final Long a() {
        return Long.valueOf(this.f86188c.length);
    }

    @Override // io.ktor.http.content.c
    public final e b() {
        return this.b;
    }

    @Override // io.ktor.http.content.b
    public final byte[] d() {
        return this.f86188c;
    }

    public final String toString() {
        return "TextContent[" + this.b + "] \"" + b0.I(30, this.f86187a) + '\"';
    }
}
