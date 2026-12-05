package org.xbill.DNS;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.jose4j.jwe.h;

/* JADX INFO: loaded from: classes8.dex */
public class ClientSubnetOption extends EDNSOption {
    private InetAddress address;
    private int family;
    private int scopeNetmask;
    private int sourceNetmask;

    public ClientSubnetOption() {
        super(8);
    }

    @Override // org.xbill.DNS.EDNSOption
    public void optionFromWire(DNSInput dNSInput) throws WireParseException {
        int u16 = dNSInput.readU16();
        this.family = u16;
        if (u16 != 1 && u16 != 2) {
            h.h("unknown address family");
            return;
        }
        int u8 = dNSInput.readU8();
        this.sourceNetmask = u8;
        if (u8 > Address.addressLength(this.family) * 8) {
            h.h("invalid source netmask");
            return;
        }
        int u9 = dNSInput.readU8();
        this.scopeNetmask = u9;
        if (u9 > Address.addressLength(this.family) * 8) {
            h.h("invalid scope netmask");
            return;
        }
        byte[] byteArray = dNSInput.readByteArray();
        if (byteArray.length != (this.sourceNetmask + 7) / 8) {
            h.h("invalid address");
            return;
        }
        byte[] bArr = new byte[Address.addressLength(this.family)];
        System.arraycopy(byteArray, 0, bArr, 0, byteArray.length);
        try {
            InetAddress byAddress = InetAddress.getByAddress(bArr);
            this.address = byAddress;
            if (Address.truncate(byAddress, this.sourceNetmask).equals(this.address)) {
                return;
            }
            h.h("invalid padding");
        } catch (UnknownHostException e2) {
            throw new WireParseException("invalid address", e2);
        }
    }

    @Override // org.xbill.DNS.EDNSOption
    public String optionToString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.address.getHostAddress());
        stringBuffer.append(RemoteSettings.FORWARD_SLASH_STRING);
        stringBuffer.append(this.sourceNetmask);
        stringBuffer.append(", scope netmask ");
        stringBuffer.append(this.scopeNetmask);
        return stringBuffer.toString();
    }

    @Override // org.xbill.DNS.EDNSOption
    public void optionToWire(DNSOutput dNSOutput) {
        dNSOutput.writeU16(this.family);
        dNSOutput.writeU8(this.sourceNetmask);
        dNSOutput.writeU8(this.scopeNetmask);
        dNSOutput.writeByteArray(this.address.getAddress(), 0, (this.sourceNetmask + 7) / 8);
    }
}
