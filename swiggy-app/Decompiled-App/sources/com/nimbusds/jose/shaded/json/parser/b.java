package com.nimbusds.jose.shaded.json.parser;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25045a;
    public c b;

    static {
        System.getProperty("JSON_SMART_SIMPLE");
    }

    public final Object a(String str) {
        if (this.b == null) {
            this.b = new c(this.f25045a);
        }
        c cVar = this.b;
        a aVar = a.f25044a;
        a aVar2 = a.b;
        cVar.s = str;
        cVar.r = str.length();
        cVar.f25051g = -1;
        cVar.b = aVar;
        cVar.f25047c = aVar2;
        try {
            cVar.d();
            Object objE = cVar.e(c.x);
            if (cVar.f25057m) {
                if (!cVar.n) {
                    cVar.k();
                }
                if (cVar.f25046a != 26) {
                    throw new ParseException(cVar.f25051g - 1, 1, Character.valueOf(cVar.f25046a));
                }
            }
            cVar.f25050f = null;
            cVar.f25049e = null;
            return objE;
        } catch (IOException e2) {
            throw new ParseException(ParseException.a(cVar.f25051g, 2, e2), e2);
        }
    }
}
