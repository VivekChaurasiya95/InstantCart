package org.xbill.DNS;

import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.gson.internal.c;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jose4j.jwe.h;
import org.xbill.DNS.utils.base16;

/* JADX INFO: loaded from: classes8.dex */
public class APLRecord extends Record {
    private static final long serialVersionUID = -1348173791712935864L;
    private List elements;

    private static int addressLength(byte[] bArr) {
        for (int length = bArr.length - 1; length >= 0; length--) {
            if (bArr[length] != 0) {
                return length + 1;
            }
        }
        return 0;
    }

    private static byte[] parseAddress(byte[] bArr, int i2) throws WireParseException {
        if (bArr.length > i2) {
            h.h("invalid address length");
            return null;
        }
        if (bArr.length == i2) {
            return bArr;
        }
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean validatePrefixLength(int i2, int i3) {
        if (i3 < 0 || i3 >= 256) {
            return false;
        }
        return (i2 != 1 || i3 <= 32) && (i2 != 2 || i3 <= 128);
    }

    @Override // org.xbill.DNS.Record
    public Record getObject() {
        return new APLRecord();
    }

    @Override // org.xbill.DNS.Record
    public void rrFromWire(DNSInput dNSInput) throws IOException {
        this.elements = new ArrayList(1);
        while (dNSInput.remaining() != 0) {
            int u16 = dNSInput.readU16();
            int u8 = dNSInput.readU8();
            int u9 = dNSInput.readU8();
            boolean z = (u9 & 128) != 0;
            byte[] byteArray = dNSInput.readByteArray(u9 & (-129));
            if (!validatePrefixLength(u16, u8)) {
                h.h("invalid prefix length");
                return;
            }
            this.elements.add((u16 == 1 || u16 == 2) ? new Element(z, InetAddress.getByAddress(parseAddress(byteArray, Address.addressLength(u16))), u8) : new Element(u16, z, byteArray, u8));
        }
    }

    @Override // org.xbill.DNS.Record
    public String rrToString() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = this.elements.iterator();
        while (it.hasNext()) {
            stringBuffer.append((Element) it.next());
            if (it.hasNext()) {
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }

    @Override // org.xbill.DNS.Record
    public void rrToWire(DNSOutput dNSOutput, Compression compression, boolean z) {
        byte[] address;
        int iAddressLength;
        for (Element element : this.elements) {
            int i2 = element.family;
            if (i2 == 1 || i2 == 2) {
                address = ((InetAddress) element.address).getAddress();
                iAddressLength = addressLength(address);
            } else {
                address = (byte[]) element.address;
                iAddressLength = address.length;
            }
            int i3 = element.negative ? iAddressLength | 128 : iAddressLength;
            dNSOutput.writeU16(element.family);
            dNSOutput.writeU8(element.prefixLength);
            dNSOutput.writeU8(i3);
            dNSOutput.writeByteArray(address, 0, iAddressLength);
        }
    }

    public static class Element {
        public final Object address;
        public final int family;
        public final boolean negative;
        public final int prefixLength;

        private Element(int i2, boolean z, Object obj, int i3) {
            this.family = i2;
            this.negative = z;
            this.address = obj;
            this.prefixLength = i3;
            if (APLRecord.validatePrefixLength(i2, i3)) {
                return;
            }
            c.t("invalid prefix length");
            throw null;
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof Element)) {
                Element element = (Element) obj;
                if (this.family == element.family && this.negative == element.negative && this.prefixLength == element.prefixLength && this.address.equals(element.address)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.address.hashCode() + this.prefixLength + (this.negative ? 1 : 0);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            if (this.negative) {
                stringBuffer.append("!");
            }
            stringBuffer.append(this.family);
            stringBuffer.append(":");
            int i2 = this.family;
            if (i2 == 1 || i2 == 2) {
                stringBuffer.append(((InetAddress) this.address).getHostAddress());
            } else {
                stringBuffer.append(base16.toString((byte[]) this.address));
            }
            stringBuffer.append(RemoteSettings.FORWARD_SLASH_STRING);
            stringBuffer.append(this.prefixLength);
            return stringBuffer.toString();
        }

        public Element(boolean z, InetAddress inetAddress, int i2) {
            this(Address.familyOf(inetAddress), z, inetAddress, i2);
        }
    }
}
