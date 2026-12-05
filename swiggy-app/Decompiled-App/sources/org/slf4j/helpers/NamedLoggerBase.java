package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
abstract class NamedLoggerBase implements org.slf4j.b, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;

    public Object readResolve() throws ObjectStreamException {
        return org.slf4j.d.c("NOP");
    }
}
