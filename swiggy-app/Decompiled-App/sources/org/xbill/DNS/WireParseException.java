package org.xbill.DNS;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class WireParseException extends IOException {
    public WireParseException(String str, Throwable th) {
        super(str);
        initCause(th);
    }

    public WireParseException(String str) {
        super(str);
    }

    public WireParseException() {
    }
}
