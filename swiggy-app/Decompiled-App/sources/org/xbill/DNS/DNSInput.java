package org.xbill.DNS;

import com.google.gson.internal.c;
import defpackage.e;
import java.nio.ByteBuffer;
import org.jose4j.jwe.h;

/* JADX INFO: loaded from: classes8.dex */
public class DNSInput {
    private ByteBuffer byteBuffer;
    private int saved_pos = -1;
    private int saved_end = -1;

    public DNSInput(byte[] bArr) {
        this.byteBuffer = ByteBuffer.wrap(bArr);
    }

    private void require(int i2) throws WireParseException {
        if (i2 <= remaining()) {
            return;
        }
        h.h("end of input");
    }

    public void clearActive() {
        ByteBuffer byteBuffer = this.byteBuffer;
        byteBuffer.limit(byteBuffer.capacity());
    }

    public int current() {
        return this.byteBuffer.position();
    }

    public void jump(int i2) {
        if (i2 >= this.byteBuffer.capacity()) {
            c.t("cannot jump past end of input");
            return;
        }
        this.byteBuffer.position(i2);
        ByteBuffer byteBuffer = this.byteBuffer;
        byteBuffer.limit(byteBuffer.capacity());
    }

    public byte[] readByteArray() {
        int iRemaining = remaining();
        byte[] bArr = new byte[iRemaining];
        this.byteBuffer.get(bArr, 0, iRemaining);
        return bArr;
    }

    public byte[] readCountedString() throws WireParseException {
        return readByteArray(readU8());
    }

    public int readU16() throws WireParseException {
        require(2);
        return this.byteBuffer.getShort() & 65535;
    }

    public long readU32() throws WireParseException {
        require(4);
        return ((long) this.byteBuffer.getInt()) & 4294967295L;
    }

    public int readU8() throws WireParseException {
        require(1);
        return this.byteBuffer.get() & 255;
    }

    public int remaining() {
        return this.byteBuffer.remaining();
    }

    public void restore() {
        int i2 = this.saved_pos;
        if (i2 < 0) {
            e.f("no previous state");
            return;
        }
        this.byteBuffer.position(i2);
        this.byteBuffer.limit(this.saved_end);
        this.saved_pos = -1;
        this.saved_end = -1;
    }

    public void restoreActive(int i2) {
        if (i2 > this.byteBuffer.capacity()) {
            c.t("cannot set active region past end of input");
        } else {
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.limit(byteBuffer.position());
        }
    }

    public void save() {
        this.saved_pos = this.byteBuffer.position();
        this.saved_end = this.byteBuffer.limit();
    }

    public int saveActive() {
        return this.byteBuffer.limit();
    }

    public void setActive(int i2) {
        if (i2 > this.byteBuffer.capacity() - this.byteBuffer.position()) {
            c.t("cannot set active region past end of input");
        } else {
            ByteBuffer byteBuffer = this.byteBuffer;
            byteBuffer.limit(byteBuffer.position() + i2);
        }
    }

    public byte[] readByteArray(int i2) throws WireParseException {
        require(i2);
        byte[] bArr = new byte[i2];
        this.byteBuffer.get(bArr, 0, i2);
        return bArr;
    }

    public void readByteArray(byte[] bArr, int i2, int i3) throws WireParseException {
        require(i3);
        this.byteBuffer.get(bArr, i2, i3);
    }
}
