package org.xbill.DNS;

import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import org.xbill.DNS.utils.hexdump;

/* JADX INFO: loaded from: classes8.dex */
abstract class Client {
    protected long endTime;
    protected SelectionKey key;

    public Client(SelectableChannel selectableChannel, long j2) throws Throwable {
        Selector selectorOpen;
        this.endTime = j2;
        try {
            selectorOpen = Selector.open();
            try {
                selectableChannel.configureBlocking(false);
                this.key = selectableChannel.register(selectorOpen, 1);
            } catch (Throwable th) {
                th = th;
                if (selectorOpen != null) {
                    selectorOpen.close();
                }
                selectableChannel.close();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            selectorOpen = null;
        }
    }

    public static void blockUntil(SelectionKey selectionKey, long j2) throws IOException {
        int iSelectNow;
        long jCurrentTimeMillis = j2 - System.currentTimeMillis();
        if (jCurrentTimeMillis > 0) {
            iSelectNow = selectionKey.selector().select(jCurrentTimeMillis);
        } else {
            iSelectNow = jCurrentTimeMillis == 0 ? selectionKey.selector().selectNow() : 0;
        }
        if (iSelectNow == 0) {
            throw new SocketTimeoutException();
        }
    }

    public static void verboseLog(String str, SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr) {
        if (Options.check("verbosemsg")) {
            System.err.println(hexdump.dump(str, bArr));
        }
    }

    public void cleanup() throws IOException {
        this.key.selector().close();
        this.key.channel().close();
    }
}
