package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class ByteString implements Iterable<Byte>, Serializable {
    public static final ByteString b = new LiteralByteString(c0.b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f10386c;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10387a;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class BoundedByteString extends LiteralByteString {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f10388e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f10389f;

        public BoundedByteString(byte[] bArr, int i2, int i3) {
            super(bArr);
            ByteString.b(i2, i2 + i3, bArr.length);
            this.f10388e = i2;
            this.f10389f = i3;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public final byte a(int i2) {
            int i3 = this.f10389f;
            if (((i3 - (i2 + 1)) | i2) >= 0) {
                return this.f10390d[this.f10388e + i2];
            }
            if (i2 < 0) {
                throw new ArrayIndexOutOfBoundsException(androidx.camera.camera2.internal.l.i(i2, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(defpackage.w.g(i2, i3, "Index > length: ", ", "));
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public final void d(int i2, byte[] bArr) {
            System.arraycopy(this.f10390d, this.f10388e, bArr, 0, i2);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public final byte f(int i2) {
            return this.f10390d[this.f10388e + i2];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString
        public final int g() {
            return this.f10388e;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public final int size() {
            return this.f10389f;
        }

        public Object writeReplace() {
            byte[] bArr;
            int size = size();
            if (size == 0) {
                bArr = c0.b;
            } else {
                byte[] bArr2 = new byte[size];
                d(size, bArr2);
                bArr = bArr2;
            }
            return new LiteralByteString(bArr);
        }
    }

    public static abstract class LeafByteString extends ByteString {
        private static final long serialVersionUID = 1;

        @Override // java.lang.Iterable
        public final Iterator<Byte> iterator() {
            return new e(this);
        }
    }

    public static class LiteralByteString extends LeafByteString {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f10390d;

        public LiteralByteString(byte[] bArr) {
            this.f10387a = 0;
            bArr.getClass();
            this.f10390d = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public byte a(int i2) {
            return this.f10390d[i2];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public void d(int i2, byte[] bArr) {
            System.arraycopy(this.f10390d, 0, bArr, 0, i2);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if ((obj instanceof ByteString) && size() == ((ByteString) obj).size()) {
                if (size() == 0) {
                    return true;
                }
                if (!(obj instanceof LiteralByteString)) {
                    return obj.equals(this);
                }
                LiteralByteString literalByteString = (LiteralByteString) obj;
                int i2 = this.f10387a;
                int i3 = literalByteString.f10387a;
                if (i2 == 0 || i3 == 0 || i2 == i3) {
                    int size = size();
                    if (size > literalByteString.size()) {
                        com.google.android.exoplayer2.extractor.mp3.d.d(size, size());
                        return false;
                    }
                    if (size > literalByteString.size()) {
                        StringBuilder sbR = defpackage.w.r(size, "Ran off end of other: 0, ", ", ");
                        sbR.append(literalByteString.size());
                        throw new IllegalArgumentException(sbR.toString());
                    }
                    byte[] bArr = literalByteString.f10390d;
                    int iG = g() + size;
                    int iG2 = g();
                    int iG3 = literalByteString.g();
                    while (iG2 < iG) {
                        if (this.f10390d[iG2] == bArr[iG3]) {
                            iG2++;
                            iG3++;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public byte f(int i2) {
            return this.f10390d[i2];
        }

        public int g() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public int size() {
            return this.f10390d.length;
        }
    }

    static {
        f10386c = c.a() ? new g() : new in.swiggy.android.commonsui.ui.fragment.e(10);
    }

    public static int b(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            kotlinx.io.a.i(androidx.camera.camera2.internal.l.j(i2, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i3 < i2) {
            kotlinx.io.a.i(defpackage.w.g(i2, i3, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        kotlinx.io.a.i(defpackage.w.g(i3, i4, "End index: ", " >= "));
        return 0;
    }

    public static ByteString c(int i2, byte[] bArr, int i3) {
        b(i2, i2 + i3, bArr.length);
        return new LiteralByteString(f10386c.h(i2, bArr, i3));
    }

    public abstract byte a(int i2);

    public abstract void d(int i2, byte[] bArr);

    public abstract boolean equals(Object obj);

    public abstract byte f(int i2);

    public final int hashCode() {
        int i2 = this.f10387a;
        if (i2 != 0) {
            return i2;
        }
        int size = size();
        LiteralByteString literalByteString = (LiteralByteString) this;
        int iG = literalByteString.g();
        int i3 = size;
        for (int i4 = iG; i4 < iG + size; i4++) {
            i3 = (i3 * 31) + literalByteString.f10390d[i4];
        }
        if (i3 == 0) {
            i3 = 1;
        }
        this.f10387a = i3;
        return i3;
    }

    public abstract int size();

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = in.swiggy.android.discovery.b.v(this);
        } else {
            LiteralByteString literalByteString = (LiteralByteString) this;
            int iB = b(0, 47, literalByteString.size());
            strConcat = in.swiggy.android.discovery.b.v(iB == 0 ? b : new BoundedByteString(literalByteString.f10390d, literalByteString.g(), iB)).concat("...");
        }
        return androidx.camera.camera2.internal.l.v(androidx.activity.a.r(size, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
