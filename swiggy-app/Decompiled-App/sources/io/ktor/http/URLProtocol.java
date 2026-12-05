package io.ktor.http;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.o0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/URLProtocol;", "Ljava/io/Serializable;", "Lio/ktor/utils/io/JvmSerializable;", "ktor-http"}, k = 1, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class URLProtocol implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final URLProtocol f86104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f86105d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86106a;
    public final int b;

    static {
        URLProtocol uRLProtocol = new URLProtocol("http", 80);
        f86104c = uRLProtocol;
        List listJ = kotlin.collections.a0.j(uRLProtocol, new URLProtocol("https", 443), new URLProtocol("ws", 80), new URLProtocol("wss", 443), new URLProtocol("socks", 1080));
        int iA = o0.a(kotlin.collections.b0.q(listJ, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : listJ) {
            linkedHashMap.put(((URLProtocol) obj).f86106a, obj);
        }
        f86105d = linkedHashMap;
    }

    public URLProtocol(String str, int i2) {
        this.f86106a = str;
        this.b = i2;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (Character.toLowerCase(cCharAt) != cCharAt) {
                com.google.gson.internal.c.t("All characters should be lower case");
                throw null;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof URLProtocol)) {
            return false;
        }
        URLProtocol uRLProtocol = (URLProtocol) obj;
        return this.f86106a.equals(uRLProtocol.f86106a) && this.b == uRLProtocol.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f86106a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("URLProtocol(name=");
        sb.append(this.f86106a);
        sb.append(", defaultPort=");
        return defpackage.w.o(sb, this.b, ')');
    }
}
