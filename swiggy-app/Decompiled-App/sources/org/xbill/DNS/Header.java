package org.xbill.DNS;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.e;
import java.io.IOException;
import java.util.Random;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.jose4j.jwe.h;

/* JADX INFO: loaded from: classes8.dex */
public class Header implements Cloneable {
    private static Random random = new Random();
    private int[] counts;
    private int flags;
    private int id;

    public Header(DNSInput dNSInput) throws IOException {
        this(dNSInput.readU16());
        this.flags = dNSInput.readU16();
        int i2 = 0;
        while (true) {
            int[] iArr = this.counts;
            if (i2 >= iArr.length) {
                return;
            }
            iArr[i2] = dNSInput.readU16();
            i2++;
        }
    }

    private static void checkFlag(int i2) {
        if (validFlag(i2)) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer("invalid flag bit ");
        stringBuffer.append(i2);
        h.k(stringBuffer);
    }

    private void init() {
        this.counts = new int[4];
        this.flags = 0;
        this.id = -1;
    }

    public static int setFlag(int i2, int i3, boolean z) {
        checkFlag(i3);
        return z ? i2 | (1 << (15 - i3)) : i2 & (~(1 << (15 - i3)));
    }

    private static boolean validFlag(int i2) {
        return i2 >= 0 && i2 <= 15 && Flags.isFlag(i2);
    }

    public Object clone() {
        Header header = new Header();
        header.id = this.id;
        header.flags = this.flags;
        int[] iArr = this.counts;
        System.arraycopy(iArr, 0, header.counts, 0, iArr.length);
        return header;
    }

    public int getCount(int i2) {
        return this.counts[i2];
    }

    public boolean getFlag(int i2) {
        checkFlag(i2);
        return (this.flags & (1 << (15 - i2))) != 0;
    }

    public int getFlagsByte() {
        return this.flags;
    }

    public int getID() {
        int i2;
        int i3 = this.id;
        if (i3 >= 0) {
            return i3;
        }
        synchronized (this) {
            try {
                if (this.id < 0) {
                    this.id = random.nextInt(Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
                }
                i2 = this.id;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    public int getOpcode() {
        return (this.flags >> 11) & 15;
    }

    public int getRcode() {
        return this.flags & 15;
    }

    public void incCount(int i2) {
        int[] iArr = this.counts;
        int i3 = iArr[i2];
        if (i3 != 65535) {
            iArr[i2] = i3 + 1;
        } else {
            e.f("DNS section count cannot be incremented");
        }
    }

    public String printFlags() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < 16; i2++) {
            if (validFlag(i2) && getFlag(i2)) {
                stringBuffer.append(Flags.string(i2));
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }

    public void setID(int i2) {
        if (i2 >= 0 && i2 <= 65535) {
            this.id = i2;
            return;
        }
        StringBuffer stringBuffer = new StringBuffer("DNS message ID ");
        stringBuffer.append(i2);
        stringBuffer.append(" is out of range");
        h.k(stringBuffer);
    }

    public void setOpcode(int i2) {
        if (i2 >= 0 && i2 <= 15) {
            this.flags = (i2 << 11) | (this.flags & 34815);
        } else {
            StringBuffer stringBuffer = new StringBuffer("DNS Opcode ");
            stringBuffer.append(i2);
            stringBuffer.append("is out of range");
            h.k(stringBuffer);
        }
    }

    public String toString() {
        return toStringWithRcode(getRcode());
    }

    public String toStringWithRcode(int i2) {
        StringBuffer stringBuffer = new StringBuffer(";; ->>HEADER<<- ");
        StringBuffer stringBuffer2 = new StringBuffer("opcode: ");
        stringBuffer2.append(Opcode.string(getOpcode()));
        stringBuffer.append(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer(", status: ");
        stringBuffer3.append(Rcode.string(i2));
        stringBuffer.append(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer(", id: ");
        stringBuffer4.append(getID());
        stringBuffer.append(stringBuffer4.toString());
        stringBuffer.append("\n");
        StringBuffer stringBuffer5 = new StringBuffer(";; flags: ");
        stringBuffer5.append(printFlags());
        stringBuffer.append(stringBuffer5.toString());
        stringBuffer.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        for (int i3 = 0; i3 < 4; i3++) {
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(Section.string(i3));
            stringBuffer6.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
            stringBuffer6.append(getCount(i3));
            stringBuffer6.append(" ");
            stringBuffer.append(stringBuffer6.toString());
        }
        return stringBuffer.toString();
    }

    public void toWire(DNSOutput dNSOutput) {
        dNSOutput.writeU16(getID());
        dNSOutput.writeU16(this.flags);
        int i2 = 0;
        while (true) {
            int[] iArr = this.counts;
            if (i2 >= iArr.length) {
                return;
            }
            dNSOutput.writeU16(iArr[i2]);
            i2++;
        }
    }

    public void setFlag(int i2) {
        checkFlag(i2);
        this.flags = setFlag(this.flags, i2, true);
    }

    public Header() {
        init();
    }

    public Header(int i2) {
        init();
        setID(i2);
    }
}
