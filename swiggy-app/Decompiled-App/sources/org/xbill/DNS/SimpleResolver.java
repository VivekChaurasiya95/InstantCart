package org.xbill.DNS;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.jose4j.jwe.h;

/* JADX INFO: loaded from: classes8.dex */
public class SimpleResolver implements Resolver {
    private static String defaultResolver = "localhost";
    private static int uniqueID;
    private InetSocketAddress address;
    private boolean ignoreTruncation;
    private InetSocketAddress localAddress;
    private OPTRecord queryOPT;
    private long timeoutValue;
    private boolean useTCP;

    public SimpleResolver(String str) throws UnknownHostException {
        this.timeoutValue = 10000L;
        if (str == null && (str = ResolverConfig.getCurrentConfig().server()) == null) {
            str = defaultResolver;
        }
        this.address = new InetSocketAddress(str.equals("0") ? InetAddress.getLocalHost() : InetAddress.getByName(str), 53);
    }

    private void applyEDNS(Message message) {
        if (this.queryOPT == null || message.getOPT() != null) {
            return;
        }
        message.addRecord(this.queryOPT, 3);
    }

    private int maxUDPSize(Message message) {
        OPTRecord opt = message.getOPT();
        if (opt == null) {
            return 512;
        }
        return opt.getPayloadSize();
    }

    private Message parseMessage(byte[] bArr) throws WireParseException {
        try {
            return new Message(bArr);
        } catch (IOException e2) {
            e = e2;
            if (Options.check("verbose")) {
                e.printStackTrace();
            }
            if (!(e instanceof WireParseException)) {
                e = new WireParseException("Error parsing message");
            }
            throw ((WireParseException) e);
        }
    }

    private Message sendAXFR(Message message) throws IOException {
        ZoneTransferIn zoneTransferInNewAXFR = ZoneTransferIn.newAXFR(message.getQuestion().getName(), this.address, null);
        zoneTransferInNewAXFR.setTimeout((int) (getTimeout() / 1000));
        zoneTransferInNewAXFR.setLocalAddress(this.localAddress);
        try {
            zoneTransferInNewAXFR.run();
            List axfr = zoneTransferInNewAXFR.getAXFR();
            Message message2 = new Message(message.getHeader().getID());
            message2.getHeader().setFlag(5);
            message2.getHeader().setFlag(0);
            message2.addRecord(message.getQuestion(), 0);
            Iterator it = axfr.iterator();
            while (it.hasNext()) {
                message2.addRecord((Record) it.next(), 1);
            }
            return message2;
        } catch (ZoneTransferException e2) {
            h.h(e2.getMessage());
            return null;
        }
    }

    private void verifyTSIG(Message message, Message message2, byte[] bArr, TSIG tsig) {
    }

    public InetSocketAddress getAddress() {
        return this.address;
    }

    public long getTimeout() {
        return this.timeoutValue;
    }

    @Override // org.xbill.DNS.Resolver
    public Message send(Message message) throws IOException {
        Record question;
        if (Options.check("verbose")) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer("Sending to ");
            stringBuffer.append(this.address.getAddress().getHostAddress());
            stringBuffer.append(":");
            stringBuffer.append(this.address.getPort());
            printStream.println(stringBuffer.toString());
        }
        if (message.getHeader().getOpcode() == 0 && (question = message.getQuestion()) != null && question.getType() == 252) {
            return sendAXFR(message);
        }
        Message message2 = (Message) message.clone();
        applyEDNS(message2);
        byte[] wire = message2.toWire(Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
        int iMaxUDPSize = maxUDPSize(message2);
        long jCurrentTimeMillis = this.timeoutValue + System.currentTimeMillis();
        boolean z = false;
        while (true) {
            boolean z2 = (this.useTCP || wire.length > iMaxUDPSize) ? true : z;
            InetSocketAddress inetSocketAddress = this.localAddress;
            byte[] bArrSendrecv = z2 ? TCPClient.sendrecv(inetSocketAddress, this.address, wire, jCurrentTimeMillis) : UDPClient.sendrecv(inetSocketAddress, this.address, wire, iMaxUDPSize, jCurrentTimeMillis);
            if (bArrSendrecv.length < 12) {
                h.h("invalid DNS header - too short");
                return null;
            }
            int i2 = ((bArrSendrecv[0] & 255) << 8) + (bArrSendrecv[1] & 255);
            int id = message2.getHeader().getID();
            if (i2 != id) {
                StringBuffer stringBuffer2 = new StringBuffer("invalid message id: expected ");
                stringBuffer2.append(id);
                stringBuffer2.append("; got id ");
                stringBuffer2.append(i2);
                String string = stringBuffer2.toString();
                if (z2) {
                    h.h(string);
                    return null;
                }
                if (Options.check("verbose")) {
                    System.err.println(string);
                }
                z = z2;
            } else {
                Message message3 = parseMessage(bArrSendrecv);
                verifyTSIG(message2, message3, bArrSendrecv, null);
                if (z2 || this.ignoreTruncation || !message3.getHeader().getFlag(6)) {
                    return message3;
                }
                z = true;
            }
        }
    }

    @Override // org.xbill.DNS.Resolver
    public Object sendAsync(Message message, ResolverListener resolverListener) {
        Integer num;
        synchronized (this) {
            int i2 = uniqueID;
            uniqueID = i2 + 1;
            num = new Integer(i2);
        }
        Record question = message.getQuestion();
        String string = question != null ? question.getName().toString() : "(none)";
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getClass());
        stringBuffer.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
        stringBuffer.append(string);
        String string2 = stringBuffer.toString();
        ResolveThread resolveThread = new ResolveThread(this, message, num, resolverListener);
        resolveThread.setName(string2);
        resolveThread.setDaemon(true);
        resolveThread.start();
        return num;
    }

    @Override // org.xbill.DNS.Resolver
    public void setTimeout(int i2, int i3) {
        this.timeoutValue = (((long) i2) * 1000) + ((long) i3);
    }

    @Override // org.xbill.DNS.Resolver
    public void setTimeout(int i2) {
        setTimeout(i2, 0);
    }

    public SimpleResolver() throws UnknownHostException {
        this(null);
    }
}
