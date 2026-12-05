package org.xbill.DNS;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;
import java.util.Arrays;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.jose4j.jwe.h;

/* JADX INFO: loaded from: classes8.dex */
public abstract class EDNSOption {
    private final int code;

    public static class Code {
        private static Mnemonic codes;

        static {
            Mnemonic mnemonic = new Mnemonic("EDNS Option Codes", 2);
            codes = mnemonic;
            mnemonic.setMaximum(Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
            codes.setPrefix("CODE");
            codes.setNumericAllowed(true);
            codes.add(3, "NSID");
            codes.add(8, "CLIENT_SUBNET");
        }

        public static String string(int i2) {
            return codes.getText(i2);
        }
    }

    public EDNSOption(int i2) {
        this.code = Record.checkU16("code", i2);
    }

    public static EDNSOption fromWire(DNSInput dNSInput) throws IOException {
        EDNSOption nSIDOption;
        int u16 = dNSInput.readU16();
        int u17 = dNSInput.readU16();
        if (dNSInput.remaining() < u17) {
            h.h("truncated option");
            return null;
        }
        int iSaveActive = dNSInput.saveActive();
        dNSInput.setActive(u17);
        if (u16 != 3) {
            nSIDOption = u16 != 8 ? new GenericEDNSOption(u16) : new ClientSubnetOption();
        } else {
            nSIDOption = new NSIDOption();
        }
        nSIDOption.optionFromWire(dNSInput);
        dNSInput.restoreActive(iSaveActive);
        return nSIDOption;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof EDNSOption)) {
            return false;
        }
        EDNSOption eDNSOption = (EDNSOption) obj;
        if (this.code != eDNSOption.code) {
            return false;
        }
        return Arrays.equals(getData(), eDNSOption.getData());
    }

    public byte[] getData() {
        DNSOutput dNSOutput = new DNSOutput();
        optionToWire(dNSOutput);
        return dNSOutput.toByteArray();
    }

    public int hashCode() {
        int i2 = 0;
        for (byte b : getData()) {
            i2 += (i2 << 3) + (b & 255);
        }
        return i2;
    }

    public abstract void optionFromWire(DNSInput dNSInput) throws IOException;

    public abstract String optionToString();

    public abstract void optionToWire(DNSOutput dNSOutput);

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("{");
        stringBuffer.append(Code.string(this.code));
        stringBuffer.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
        stringBuffer.append(optionToString());
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    public void toWire(DNSOutput dNSOutput) {
        dNSOutput.writeU16(this.code);
        int iCurrent = dNSOutput.current();
        dNSOutput.writeU16(0);
        optionToWire(dNSOutput);
        dNSOutput.writeU16At((dNSOutput.current() - iCurrent) - 2, iCurrent);
    }
}
