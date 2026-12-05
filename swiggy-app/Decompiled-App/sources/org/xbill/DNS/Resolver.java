package org.xbill.DNS;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public interface Resolver {
    Message send(Message message) throws IOException;

    Object sendAsync(Message message, ResolverListener resolverListener);

    void setTimeout(int i2);

    void setTimeout(int i2, int i3);
}
