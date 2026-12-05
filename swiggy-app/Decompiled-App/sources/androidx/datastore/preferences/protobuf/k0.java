package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.facebook.applinks.c f10435a;

    public k0(WireFormat$FieldType wireFormat$FieldType, WireFormat$FieldType wireFormat$FieldType2, androidx.datastore.preferences.j jVar) {
        this.f10435a = new com.facebook.applinks.c(6, wireFormat$FieldType, wireFormat$FieldType2, jVar);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x010e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0119  */
    /* JADX WARN: Code duplicated, block: B:43:0x011d  */
    /* JADX WARN: Code duplicated, block: B:44:0x012b  */
    /* JADX WARN: Code duplicated, block: B:45:0x013d  */
    /* JADX WARN: Code duplicated, block: B:46:0x014f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0158  */
    /* JADX WARN: Code duplicated, block: B:50:0x0161  */
    /* JADX WARN: Code duplicated, block: B:51:0x016e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0172  */
    /* JADX WARN: Code duplicated, block: B:55:0x0181  */
    /* JADX WARN: Code duplicated, block: B:56:0x018a  */
    /* JADX WARN: Code duplicated, block: B:58:0x018e  */
    /* JADX WARN: Code duplicated, block: B:59:0x019a  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:66:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01fc  */
    public static int a(com.facebook.applinks.c cVar, Object obj, Object obj2) {
        int iJ;
        int iA;
        int i2;
        int i3;
        WireFormat$FieldType wireFormat$FieldType;
        int iH;
        int iA2;
        int i4;
        WireFormat$FieldType wireFormat$FieldType2 = (WireFormat$FieldType) cVar.b;
        int i5 = t.f10475c;
        int iJ2 = 1;
        int iH2 = m.h(1);
        WireFormat$FieldType wireFormat$FieldType3 = WireFormat$FieldType.GROUP;
        if (wireFormat$FieldType2 == wireFormat$FieldType3) {
            iH2 *= 2;
        }
        int[] iArr = s.b;
        switch (iArr[wireFormat$FieldType2.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                iJ = 8;
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue >> 31) ^ (iIntValue << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue >> 63) ^ (jLongValue << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 2:
                ((Float) obj).getClass();
                iJ = 4;
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue2 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 3:
                iJ = m.j(((Long) obj).longValue());
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue3 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue3 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 4:
                iJ = m.j(((Long) obj).longValue());
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue4 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue4 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 5:
                iJ = m.j(((Integer) obj).intValue());
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue5 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue5 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 6:
                ((Long) obj).getClass();
                iJ = 8;
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue6 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue6 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 7:
                ((Integer) obj).getClass();
                iJ = 4;
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue7 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue7 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 8:
                ((Boolean) obj).getClass();
                iJ = 1;
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue8 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue8 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 9:
                iJ = ((z) ((a) obj)).a(null);
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue9 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue9 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 10:
                iA = ((z) ((a) obj)).a(null);
                i2 = m.i(iA);
                iJ = iA + i2;
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue10 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue10 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 11:
                if (obj instanceof ByteString) {
                    iA = ((ByteString) obj).size();
                    i2 = m.i(iA);
                    iJ = iA + i2;
                } else {
                    iJ = m.g((String) obj);
                }
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue11 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue11 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 12:
                if (obj instanceof ByteString) {
                    iA = ((ByteString) obj).size();
                    i2 = m.i(iA);
                } else {
                    iA = ((byte[]) obj).length;
                    i2 = m.i(iA);
                }
                iJ = iA + i2;
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue12 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue12 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 13:
                iJ = m.i(((Integer) obj).intValue());
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue13 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue13 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 14:
                ((Integer) obj).getClass();
                iJ = 4;
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue14 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue14 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 15:
                ((Long) obj).getClass();
                iJ = 8;
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue15 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue15 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 16:
                int iIntValue16 = ((Integer) obj).intValue();
                iJ = m.i((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue17 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue16 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 17:
                long jLongValue17 = ((Long) obj).longValue();
                iJ = m.j((jLongValue17 << 1) ^ (jLongValue17 >> 63));
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue18 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue18 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue18 >> 63) ^ (jLongValue18 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 18:
                iJ = m.j(((Integer) obj).intValue());
                i3 = iJ + iH2;
                wireFormat$FieldType = (WireFormat$FieldType) cVar.f16241c;
                iH = m.h(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iH *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 3:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 4:
                        iJ2 = m.j(((Long) obj2).longValue());
                        return iJ2 + iH + i3;
                    case 5:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i3;
                    case 9:
                        iJ2 = ((z) ((a) obj2)).a(null);
                        return iJ2 + iH + i3;
                    case 10:
                        iA2 = ((z) ((a) obj2)).a(null);
                        i4 = m.i(iA2);
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                            iJ2 = i4 + iA2;
                        } else {
                            iJ2 = m.g((String) obj2);
                        }
                        return iJ2 + iH + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            i4 = m.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i4 = m.i(iA2);
                        }
                        iJ2 = i4 + iA2;
                        return iJ2 + iH + i3;
                    case 13:
                        iJ2 = m.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i3;
                    case 16:
                        int iIntValue19 = ((Integer) obj2).intValue();
                        iJ2 = m.i((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                        return iJ2 + iH + i3;
                    case 17:
                        long jLongValue19 = ((Long) obj2).longValue();
                        iJ2 = m.j((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                        return iJ2 + iH + i3;
                    case 18:
                        iJ2 = m.j(((Integer) obj2).intValue());
                        return iJ2 + iH + i3;
                    default:
                        kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            default:
                kotlinx.io.a.s("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }
}
