package j$.time.zone;

import j$.time.ZoneOffset;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Externalizable {
    private static final long serialVersionUID = -8885321777449118786L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f87194a;
    public Object b;

    public a(byte b, Object obj) {
        this.f87194a = b;
        this.b = obj;
    }

    public static long a(DataInput dataInput) {
        int i2 = dataInput.readByte() & 255;
        if (i2 == 255) {
            return dataInput.readLong();
        }
        return (((long) (((i2 << 16) + ((dataInput.readByte() & 255) << 8)) + (dataInput.readByte() & 255))) * 900) - 4575744000L;
    }

    public static ZoneOffset b(DataInput dataInput) throws IOException {
        byte b = dataInput.readByte();
        return b == 127 ? ZoneOffset.ofTotalSeconds(dataInput.readInt()) : ZoneOffset.ofTotalSeconds(b * 900);
    }

    public static void c(long j2, DataOutput dataOutput) throws IOException {
        if (j2 < -4575744000L || j2 >= 10413792000L || j2 % 900 != 0) {
            dataOutput.writeByte(255);
            dataOutput.writeLong(j2);
        } else {
            int i2 = (int) ((j2 + 4575744000L) / 900);
            dataOutput.writeByte((i2 >>> 16) & 255);
            dataOutput.writeByte((i2 >>> 8) & 255);
            dataOutput.writeByte(i2 & 255);
        }
    }

    public static void d(ZoneOffset zoneOffset, DataOutput dataOutput) throws IOException {
        int totalSeconds = zoneOffset.getTotalSeconds();
        int i2 = totalSeconds % 900 == 0 ? totalSeconds / 900 : 127;
        dataOutput.writeByte(i2);
        if (i2 == 127) {
            dataOutput.writeInt(totalSeconds);
        }
    }

    private Object readResolve() {
        return this.b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object zoneRules;
        byte b = objectInput.readByte();
        this.f87194a = b;
        if (b == 1) {
            long[] jArr = ZoneRules.f87183i;
            int i2 = objectInput.readInt();
            long[] jArr2 = i2 == 0 ? jArr : new long[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                jArr2[i3] = a(objectInput);
            }
            int i4 = i2 + 1;
            ZoneOffset[] zoneOffsetArr = new ZoneOffset[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                zoneOffsetArr[i5] = b(objectInput);
            }
            int i6 = objectInput.readInt();
            if (i6 != 0) {
                jArr = new long[i6];
            }
            long[] jArr3 = jArr;
            for (int i7 = 0; i7 < i6; i7++) {
                jArr3[i7] = a(objectInput);
            }
            int i8 = i6 + 1;
            ZoneOffset[] zoneOffsetArr2 = new ZoneOffset[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                zoneOffsetArr2[i9] = b(objectInput);
            }
            int i10 = objectInput.readByte();
            e[] eVarArr = i10 == 0 ? ZoneRules.f87184j : new e[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                eVarArr[i11] = e.a(objectInput);
            }
            zoneRules = new ZoneRules(jArr2, zoneOffsetArr, jArr3, zoneOffsetArr2, eVarArr);
        } else if (b == 2) {
            int i12 = b.f87195e;
            long jA = a(objectInput);
            ZoneOffset zoneOffsetB = b(objectInput);
            ZoneOffset zoneOffsetB2 = b(objectInput);
            if (zoneOffsetB.equals(zoneOffsetB2)) {
                throw new IllegalArgumentException("Offsets must not be equal");
            }
            zoneRules = new b(jA, zoneOffsetB, zoneOffsetB2);
        } else if (b == 3) {
            zoneRules = e.a(objectInput);
        } else {
            if (b != 100) {
                throw new StreamCorruptedException("Unknown serialized type");
            }
            zoneRules = new ZoneRules(TimeZone.getTimeZone(objectInput.readUTF()));
        }
        this.b = zoneRules;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b = this.f87194a;
        Object obj = this.b;
        objectOutput.writeByte(b);
        if (b != 1) {
            if (b == 2) {
                b bVar = (b) obj;
                c(bVar.f87196a, objectOutput);
                d(bVar.f87197c, objectOutput);
                d(bVar.f87198d, objectOutput);
                return;
            }
            if (b == 3) {
                ((e) obj).b(objectOutput);
                return;
            } else {
                if (b != 100) {
                    throw new InvalidClassException("Unknown serialized type");
                }
                objectOutput.writeUTF(((ZoneRules) obj).f87192g.getID());
                return;
            }
        }
        ZoneRules zoneRules = (ZoneRules) obj;
        objectOutput.writeInt(zoneRules.f87187a.length);
        for (long j2 : zoneRules.f87187a) {
            c(j2, objectOutput);
        }
        for (ZoneOffset zoneOffset : zoneRules.b) {
            d(zoneOffset, objectOutput);
        }
        objectOutput.writeInt(zoneRules.f87188c.length);
        for (long j3 : zoneRules.f87188c) {
            c(j3, objectOutput);
        }
        for (ZoneOffset zoneOffset2 : zoneRules.f87190e) {
            d(zoneOffset2, objectOutput);
        }
        objectOutput.writeByte(zoneRules.f87191f.length);
        for (e eVar : zoneRules.f87191f) {
            eVar.b(objectOutput);
        }
    }

    public a() {
    }
}
