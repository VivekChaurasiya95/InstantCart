package org.xbill.DNS;

import com.google.gson.internal.c;
import defpackage.e;
import java.io.PrintStream;
import java.io.Serializable;
import java.text.DecimalFormat;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.jose4j.jwe.h;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public class Name implements Comparable, Serializable {
    private static final DecimalFormat byteFormat;
    public static final Name empty;
    private static final byte[] lowercase;
    public static final Name root;
    private static final long serialVersionUID = -7257019940971525644L;
    private static final Name wild;
    private int hashcode;
    private byte[] name;
    private long offsets;
    private static final byte[] emptyLabel = {0};
    private static final byte[] wildLabel = {1, 42};

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        byteFormat = decimalFormat;
        lowercase = new byte[256];
        decimalFormat.setMinimumIntegerDigits(3);
        int i2 = 0;
        while (true) {
            byte[] bArr = lowercase;
            if (i2 >= bArr.length) {
                Name name = new Name();
                root = name;
                name.appendSafe(emptyLabel, 0, 1);
                Name name2 = new Name();
                empty = name2;
                name2.name = new byte[0];
                Name name3 = new Name();
                wild = name3;
                name3.appendSafe(wildLabel, 0, 1);
                return;
            }
            if (i2 < 65 || i2 > 90) {
                bArr[i2] = (byte) i2;
            } else {
                bArr[i2] = (byte) (i2 + 32);
            }
            i2++;
        }
    }

    public Name(String str, Name name) throws TextParseException {
        int i2;
        boolean z;
        int i3;
        if (str.equals("")) {
            throw parseException(str, "empty name");
        }
        if (str.equals("@")) {
            if (name == null) {
                copy(empty, this);
                return;
            } else {
                copy(name, this);
                return;
            }
        }
        if (str.equals(CLConstants.DOT_SALT_DELIMETER)) {
            copy(root, this);
            return;
        }
        byte[] bArr = new byte[64];
        int i4 = 0;
        boolean z2 = false;
        int i5 = -1;
        int i6 = 1;
        int i7 = 0;
        for (int i8 = 0; i8 < str.length(); i8++) {
            byte bCharAt = (byte) str.charAt(i8);
            if (z2) {
                if (bCharAt >= 48 && bCharAt <= 57 && i4 < 3) {
                    i4++;
                    i7 = (i7 * 10) + (bCharAt - 48);
                    if (i7 > 255) {
                        throw parseException(str, "bad escape");
                    }
                    if (i4 < 3) {
                        continue;
                    } else {
                        bCharAt = (byte) i7;
                    }
                } else if (i4 > 0 && i4 < 3) {
                    throw parseException(str, "bad escape");
                }
                if (i6 > 63) {
                    throw parseException(str, "label too long");
                }
                i3 = i6 + 1;
                bArr[i6] = bCharAt;
                i5 = i6;
                z2 = false;
                i6 = i3;
            } else if (bCharAt == 92) {
                i4 = 0;
                i7 = 0;
                z2 = true;
            } else if (bCharAt != 46) {
                i5 = i5 == -1 ? i8 : i5;
                if (i6 > 63) {
                    throw parseException(str, "label too long");
                }
                i3 = i6 + 1;
                bArr[i6] = bCharAt;
                i6 = i3;
            } else {
                if (i5 == -1) {
                    throw parseException(str, "invalid empty label");
                }
                bArr[0] = (byte) (i6 - 1);
                appendFromString(str, bArr, 0, 1);
                i5 = -1;
                i6 = 1;
            }
        }
        if (i4 > 0 && i4 < 3) {
            throw parseException(str, "bad escape");
        }
        if (z2) {
            throw parseException(str, "bad escape");
        }
        if (i5 == -1) {
            z = true;
            i2 = 0;
            appendFromString(str, emptyLabel, 0, 1);
        } else {
            i2 = 0;
            bArr[0] = (byte) (i6 - 1);
            appendFromString(str, bArr, 0, 1);
            z = false;
        }
        if (name == null || z) {
            return;
        }
        appendFromString(str, name.name, name.offset(i2), name.getlabels());
    }

    private final void append(byte[] bArr, int i2, int i3) throws NameTooLongException {
        byte[] bArr2 = this.name;
        int length = bArr2 == null ? 0 : bArr2.length - offset(0);
        int i4 = i2;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = bArr[i4];
            if (i7 > 63) {
                e.f("invalid label");
                return;
            }
            int i8 = i7 + 1;
            i4 += i8;
            i5 += i8;
        }
        int i9 = length + i5;
        if (i9 > 255) {
            throw new NameTooLongException();
        }
        int i10 = getlabels();
        int i11 = i10 + i3;
        if (i11 > 128) {
            e.f("too many labels");
            return;
        }
        byte[] bArr3 = new byte[i9];
        if (length != 0) {
            System.arraycopy(this.name, offset(0), bArr3, 0, length);
        }
        System.arraycopy(bArr, i2, bArr3, length, i5);
        this.name = bArr3;
        for (int i12 = 0; i12 < i3; i12++) {
            setoffset(i10 + i12, length);
            length += bArr3[length] + 1;
        }
        setlabels(i11);
    }

    private final void appendFromString(String str, byte[] bArr, int i2, int i3) throws TextParseException {
        try {
            append(bArr, i2, i3);
        } catch (NameTooLongException unused) {
            throw parseException(str, "Name too long");
        }
    }

    private final void appendSafe(byte[] bArr, int i2, int i3) {
        try {
            append(bArr, i2, i3);
        } catch (NameTooLongException unused) {
        }
    }

    private String byteString(byte[] bArr, int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        int i3 = i2 + 1;
        int i4 = bArr[i2];
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            int i6 = bArr[i5] & 255;
            if (i6 <= 32 || i6 >= 127) {
                stringBuffer.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                stringBuffer.append(byteFormat.format(i6));
            } else if (i6 == 34 || i6 == 40 || i6 == 41 || i6 == 46 || i6 == 59 || i6 == 92 || i6 == 64 || i6 == 36) {
                stringBuffer.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                stringBuffer.append((char) i6);
            } else {
                stringBuffer.append((char) i6);
            }
        }
        return stringBuffer.toString();
    }

    public static Name concatenate(Name name, Name name2) throws NameTooLongException {
        if (name.isAbsolute()) {
            return name;
        }
        Name name3 = new Name();
        copy(name, name3);
        name3.append(name2.name, name2.offset(0), name2.getlabels());
        return name3;
    }

    private static final void copy(Name name, Name name2) {
        if (name.offset(0) == 0) {
            name2.name = name.name;
            name2.offsets = name.offsets;
            return;
        }
        int iOffset = name.offset(0);
        int length = name.name.length - iOffset;
        int iLabels = name.labels();
        byte[] bArr = new byte[length];
        name2.name = bArr;
        System.arraycopy(name.name, iOffset, bArr, 0, length);
        for (int i2 = 0; i2 < iLabels && i2 < 7; i2++) {
            name2.setoffset(i2, name.offset(i2) - iOffset);
        }
        name2.setlabels(iLabels);
    }

    private final boolean equals(byte[] bArr, int i2) {
        int iLabels = labels();
        int iOffset = offset(0);
        for (int i3 = 0; i3 < iLabels; i3++) {
            byte b = this.name[iOffset];
            if (b != bArr[i2]) {
                return false;
            }
            iOffset++;
            i2++;
            if (b > 63) {
                e.f("invalid label");
                return false;
            }
            int i4 = 0;
            while (i4 < b) {
                byte[] bArr2 = lowercase;
                int i5 = iOffset + 1;
                int i6 = i2 + 1;
                if (bArr2[this.name[iOffset] & 255] != bArr2[bArr[i2] & 255]) {
                    return false;
                }
                i4++;
                i2 = i6;
                iOffset = i5;
            }
        }
        return true;
    }

    public static Name fromString(String str, Name name) throws TextParseException {
        if (!str.equals("@") || name == null) {
            return str.equals(CLConstants.DOT_SALT_DELIMETER) ? root : new Name(str, name);
        }
        return name;
    }

    private final int getlabels() {
        return (int) (this.offsets & 255);
    }

    private final int offset(int i2) {
        if (i2 == 0 && getlabels() == 0) {
            return 0;
        }
        if (i2 < 0 || i2 >= getlabels()) {
            c.t("label out of range");
            return 0;
        }
        if (i2 < 7) {
            return ((int) (this.offsets >>> ((7 - i2) * 8))) & 255;
        }
        int iOffset = offset(6);
        for (int i3 = 6; i3 < i2; i3++) {
            iOffset += this.name[iOffset] + 1;
        }
        return iOffset;
    }

    private static TextParseException parseException(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer("'");
        stringBuffer.append(str);
        stringBuffer.append("': ");
        stringBuffer.append(str2);
        return new TextParseException(stringBuffer.toString());
    }

    private final void setlabels(int i2) {
        this.offsets = (this.offsets & (-256)) | ((long) i2);
    }

    private final void setoffset(int i2, int i3) {
        if (i2 >= 7) {
            return;
        }
        int i4 = (7 - i2) * 8;
        this.offsets = (((long) i3) << i4) | (this.offsets & (~(255 << i4)));
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Name name = (Name) obj;
        if (this == name) {
            return 0;
        }
        int iLabels = labels();
        int iLabels2 = name.labels();
        int i2 = iLabels > iLabels2 ? iLabels2 : iLabels;
        for (int i3 = 1; i3 <= i2; i3++) {
            int iOffset = offset(iLabels - i3);
            int iOffset2 = name.offset(iLabels2 - i3);
            byte b = this.name[iOffset];
            byte b2 = name.name[iOffset2];
            for (int i4 = 0; i4 < b && i4 < b2; i4++) {
                byte[] bArr = lowercase;
                int i5 = bArr[this.name[(i4 + iOffset) + 1] & 255] - bArr[name.name[(i4 + iOffset2) + 1] & 255];
                if (i5 != 0) {
                    return i5;
                }
            }
            if (b != b2) {
                return b - b2;
            }
        }
        return iLabels - iLabels2;
    }

    public Name fromDNAME(DNAMERecord dNAMERecord) throws NameTooLongException {
        Name name = dNAMERecord.getName();
        Name target = dNAMERecord.getTarget();
        if (!subdomain(name)) {
            return null;
        }
        int iLabels = labels() - name.labels();
        int length = length() - name.length();
        int iOffset = offset(0);
        int iLabels2 = target.labels();
        short length2 = target.length();
        int i2 = length + length2;
        if (i2 > 255) {
            throw new NameTooLongException();
        }
        Name name2 = new Name();
        int i3 = iLabels + iLabels2;
        name2.setlabels(i3);
        byte[] bArr = new byte[i2];
        name2.name = bArr;
        System.arraycopy(this.name, iOffset, bArr, 0, length);
        System.arraycopy(target.name, 0, name2.name, length, length2);
        int i4 = 0;
        for (int i5 = 0; i5 < 7 && i5 < i3; i5++) {
            name2.setoffset(i5, i4);
            i4 += name2.name[i4] + 1;
        }
        return name2;
    }

    public int hashCode() {
        int i2 = this.hashcode;
        if (i2 != 0) {
            return i2;
        }
        int i3 = 0;
        int iOffset = offset(0);
        while (true) {
            byte[] bArr = this.name;
            if (iOffset >= bArr.length) {
                this.hashcode = i3;
                return i3;
            }
            i3 += (i3 << 3) + lowercase[bArr[iOffset] & 255];
            iOffset++;
        }
    }

    public boolean isAbsolute() {
        int iLabels = labels();
        return iLabels != 0 && this.name[offset(iLabels - 1)] == 0;
    }

    public int labels() {
        return getlabels();
    }

    public short length() {
        if (getlabels() == 0) {
            return (short) 0;
        }
        return (short) (this.name.length - offset(0));
    }

    public boolean subdomain(Name name) {
        int iLabels = labels();
        int iLabels2 = name.labels();
        if (iLabels2 > iLabels) {
            return false;
        }
        return iLabels2 == iLabels ? equals(name) : name.equals(this.name, offset(iLabels - iLabels2));
    }

    public String toString(boolean z) {
        int iLabels = labels();
        if (iLabels == 0) {
            return "@";
        }
        if (iLabels == 1 && this.name[offset(0)] == 0) {
            return CLConstants.DOT_SALT_DELIMETER;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int iOffset = offset(0);
        for (int i2 = 0; i2 < iLabels; i2++) {
            byte b = this.name[iOffset];
            if (b > 63) {
                e.f("invalid label");
                return null;
            }
            if (b == 0) {
                if (!z) {
                    stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                    break;
                }
                break;
            }
            if (i2 > 0) {
                stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            }
            stringBuffer.append(byteString(this.name, iOffset));
            iOffset += b + 1;
        }
        return stringBuffer.toString();
    }

    public void toWire(DNSOutput dNSOutput, Compression compression) {
        if (!isAbsolute()) {
            c.t("toWire() called on non-absolute name");
            return;
        }
        int iLabels = labels();
        int i2 = 0;
        while (i2 < iLabels - 1) {
            Name name = i2 == 0 ? this : new Name(this, i2);
            int i3 = compression != null ? compression.get(name) : -1;
            if (i3 >= 0) {
                dNSOutput.writeU16(49152 | i3);
                return;
            }
            if (compression != null) {
                compression.add(dNSOutput.current(), name);
            }
            int iOffset = offset(i2);
            byte[] bArr = this.name;
            dNSOutput.writeByteArray(bArr, iOffset, bArr[iOffset] + 1);
            i2++;
        }
        dNSOutput.writeU8(0);
    }

    public byte[] toWireCanonical() {
        int iLabels = labels();
        if (iLabels == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[this.name.length - offset(0)];
        int iOffset = offset(0);
        int i2 = 0;
        for (int i3 = 0; i3 < iLabels; i3++) {
            byte b = this.name[iOffset];
            if (b > 63) {
                e.f("invalid label");
                return null;
            }
            iOffset++;
            bArr[i2] = b;
            i2++;
            int i4 = 0;
            while (i4 < b) {
                bArr[i2] = lowercase[this.name[iOffset] & 255];
                i4++;
                i2++;
                iOffset++;
            }
        }
        return bArr;
    }

    public static Name fromString(String str) throws TextParseException {
        return fromString(str, null);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof Name)) {
            return false;
        }
        Name name = (Name) obj;
        if (name.hashcode == 0) {
            name.hashCode();
        }
        if (this.hashcode == 0) {
            hashCode();
        }
        if (name.hashcode == this.hashcode && name.labels() == labels()) {
            return equals(name.name, name.offset(0));
        }
        return false;
    }

    public void toWire(DNSOutput dNSOutput, Compression compression, boolean z) {
        if (z) {
            toWireCanonical(dNSOutput);
        } else {
            toWire(dNSOutput, compression);
        }
    }

    public void toWireCanonical(DNSOutput dNSOutput) {
        dNSOutput.writeByteArray(toWireCanonical());
    }

    public String toString() {
        return toString(false);
    }

    private Name() {
    }

    public Name(DNSInput dNSInput) throws WireParseException {
        byte[] bArr = new byte[64];
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            int u8 = dNSInput.readU8();
            int i2 = u8 & 192;
            if (i2 != 0) {
                if (i2 == 192) {
                    int u9 = dNSInput.readU8() + ((u8 & (-193)) << 8);
                    if (Options.check("verbosecompression")) {
                        PrintStream printStream = System.err;
                        StringBuffer stringBuffer = new StringBuffer("currently ");
                        stringBuffer.append(dNSInput.current());
                        stringBuffer.append(", pointer to ");
                        stringBuffer.append(u9);
                        printStream.println(stringBuffer.toString());
                    }
                    if (u9 < dNSInput.current() - 2) {
                        if (!z2) {
                            dNSInput.save();
                            z2 = true;
                        }
                        dNSInput.jump(u9);
                        if (Options.check("verbosecompression")) {
                            PrintStream printStream2 = System.err;
                            StringBuffer stringBuffer2 = new StringBuffer("current name '");
                            stringBuffer2.append(this);
                            stringBuffer2.append("', seeking to ");
                            stringBuffer2.append(u9);
                            printStream2.println(stringBuffer2.toString());
                        }
                    } else {
                        h.h("bad compression");
                        throw null;
                    }
                } else {
                    h.h("bad label type");
                    throw null;
                }
            } else {
                if (getlabels() >= 128) {
                    h.h("too many labels");
                    throw null;
                }
                if (u8 == 0) {
                    append(emptyLabel, 0, 1);
                    z = true;
                } else {
                    bArr[0] = (byte) u8;
                    dNSInput.readByteArray(bArr, 1, u8);
                    append(bArr, 0, 1);
                }
            }
        }
        if (z2) {
            dNSInput.restore();
        }
    }

    public Name(Name name, int i2) {
        int iLabels = name.labels();
        if (i2 <= iLabels) {
            this.name = name.name;
            int i3 = iLabels - i2;
            setlabels(i3);
            for (int i4 = 0; i4 < 7 && i4 < i3; i4++) {
                setoffset(i4, name.offset(i4 + i2));
            }
            return;
        }
        c.t("attempted to remove too many labels");
        throw null;
    }
}
