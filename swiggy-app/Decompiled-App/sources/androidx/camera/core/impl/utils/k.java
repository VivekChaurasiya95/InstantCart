package androidx.camera.core.impl.utils;

import android.util.Pair;
import com.google.firebase.sessions.settings.RemoteSettings;
import defpackage.w;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f1608c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f1609d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f1610e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ArrayList f1611f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1612a;
    public final ByteOrder b;

    static {
        i iVar = new i(0);
        iVar.b = 0;
        f1611f = Collections.list(iVar);
    }

    public k() {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        i iVar = new i(1);
        iVar.b = 0;
        this.f1612a = Collections.list(iVar);
        this.b = byteOrder;
    }

    public static Pair a(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairA = a(strArrSplit[0]);
            if (((Integer) pairA.first).intValue() == 2) {
                return pairA;
            }
            for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                Pair pairA2 = a(strArrSplit[i2]);
                int iIntValue = (((Integer) pairA2.first).equals(pairA.first) || ((Integer) pairA2.second).equals(pairA.first)) ? ((Integer) pairA.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairA.second).intValue() == -1 || !(((Integer) pairA2.first).equals(pairA.second) || ((Integer) pairA2.second).equals(pairA.second))) ? -1 : ((Integer) pairA.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairA = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairA = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairA;
        }
        if (!str.contains(RemoteSettings.FORWARD_SLASH_STRING)) {
            try {
                try {
                    long j2 = Long.parseLong(str);
                    if (j2 < 0 || j2 > 65535) {
                        return j2 < 0 ? new Pair(9, -1) : new Pair(4, -1);
                    }
                    return new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] strArrSplit2 = str.split(RemoteSettings.FORWARD_SLASH_STRING, -1);
        if (strArrSplit2.length == 2) {
            try {
                long j3 = (long) Double.parseDouble(strArrSplit2[0]);
                long j4 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j3 >= 0 && j4 >= 0) {
                    if (j3 <= 2147483647L && j4 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public final void b(String str, String str2, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsKey(str)) {
                return;
            }
        }
        c(str, str2, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0329  */
    /* JADX WARN: Code duplicated, block: B:104:0x033a A[LOOP:9: B:102:0x0337->B:104:0x033a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0353  */
    /* JADX WARN: Code duplicated, block: B:109:0x0364 A[LOOP:10: B:107:0x0361->B:109:0x0364, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x0386 A[LOOP:11: B:111:0x0384->B:112:0x0386, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:115:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:117:0x03db  */
    /* JADX WARN: Code duplicated, block: B:119:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:122:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:62:0x0177  */
    /* JADX WARN: Code duplicated, block: B:66:0x0184  */
    /* JADX WARN: Code duplicated, block: B:69:0x018f A[LOOP:1: B:67:0x018c->B:69:0x018f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x01b3 A[LOOP:2: B:71:0x01b1->B:72:0x01b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e3 A[LOOP:3: B:75:0x01e0->B:77:0x01e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0231 A[LOOP:4: B:79:0x022f->B:80:0x0231, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x025a  */
    /* JADX WARN: Code duplicated, block: B:86:0x026a A[LOOP:5: B:84:0x0267->B:86:0x026a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x028e A[LOOP:6: B:88:0x028c->B:89:0x028e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:94:0x02b9 A[LOOP:7: B:92:0x02b6->B:94:0x02b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x0302 A[LOOP:8: B:96:0x0300->B:97:0x0302, LOOP_END] */
    public final void c(String str, String str2, List list) {
        String str3;
        int i2;
        int i3;
        ByteOrder byteOrder;
        g gVar;
        String[] strArrSplit;
        int length;
        int[] iArr;
        int i4;
        ByteBuffer byteBufferWrap;
        int i5;
        int i6;
        String[] strArrSplit2;
        long[] jArr;
        int i7;
        int i8;
        String[] strArrSplit3;
        int length2;
        o[] oVarArr;
        int i9;
        int i10;
        ByteBuffer byteBufferWrap2;
        int i11;
        int i12;
        String[] strArrSplit4;
        int length3;
        int[] iArr2;
        int i13;
        ByteBuffer byteBufferWrap3;
        int i14;
        int i15;
        String[] strArrSplit5;
        int length4;
        o[] oVarArr2;
        int i16;
        ByteBuffer byteBufferWrap4;
        int i17;
        String[] strArrSplit6;
        int length5;
        double[] dArr;
        int i18;
        ByteBuffer byteBufferWrap5;
        int i19;
        String str4 = str;
        String strReplaceAll = str2;
        if (("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) && strReplaceAll != null) {
            boolean zFind = f1609d.matcher(strReplaceAll).find();
            boolean zFind2 = f1610e.matcher(strReplaceAll).find();
            if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                in.swiggy.android.instamart_widgets.di.b.h0("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll);
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
        }
        if ("ISOSpeedRatings".equals(str4)) {
            str4 = "PhotographicSensitivity";
        }
        String str5 = str4;
        int i20 = 3;
        int i21 = 2;
        int i22 = 1;
        if (strReplaceAll != null && l.f1615e.contains(str5)) {
            if (str5.equals("GPSTimeStamp")) {
                Matcher matcher = f1608c.matcher(strReplaceAll);
                if (!matcher.find()) {
                    in.swiggy.android.instamart_widgets.di.b.h0("ExifData", "Invalid value for " + str5 + " : " + strReplaceAll);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                String strGroup = matcher.group(1);
                strGroup.getClass();
                sb.append(Integer.parseInt(strGroup));
                sb.append("/1,");
                String strGroup2 = matcher.group(2);
                strGroup2.getClass();
                sb.append(Integer.parseInt(strGroup2));
                sb.append("/1,");
                String strGroup3 = matcher.group(3);
                strGroup3.getClass();
                sb.append(Integer.parseInt(strGroup3));
                sb.append("/1");
                strReplaceAll = sb.toString();
            } else {
                try {
                    strReplaceAll = ((long) (Double.parseDouble(strReplaceAll) * 10000.0d)) + "/10000";
                } catch (NumberFormatException e2) {
                    in.swiggy.android.instamart_widgets.di.b.i0("ExifData", w.n("Invalid value for ", str5, " : ", strReplaceAll), e2);
                    return;
                }
            }
        }
        int i23 = 0;
        int i24 = 0;
        while (true) {
            n[] nVarArr = l.f1613c;
            if (i24 >= 4) {
                return;
            }
            n nVar = (n) ((HashMap) f1611f.get(i24)).get(str5);
            if (nVar != null) {
                int i25 = nVar.f1625d;
                int i26 = nVar.f1624c;
                if (strReplaceAll != null) {
                    Pair pairA = a(strReplaceAll);
                    int i27 = -1;
                    if (i26 == ((Integer) pairA.first).intValue() || i26 == ((Integer) pairA.second).intValue()) {
                        i25 = i26;
                        byteOrder = this.b;
                        switch (i25) {
                            case 1:
                                str3 = str5;
                                int i28 = i22;
                                i21 = i21;
                                i3 = i20;
                                Map map = (Map) list.get(i24);
                                Charset charset = g.f1600d;
                                i2 = i28;
                                if (strReplaceAll.length() == i2) {
                                    i23 = 0;
                                    if (strReplaceAll.charAt(0) < '0' && strReplaceAll.charAt(0) <= '1') {
                                        byte[] bArr = new byte[i2];
                                        bArr[0] = (byte) (strReplaceAll.charAt(0) - '0');
                                        gVar = new g(i2, bArr, i2);
                                    }
                                    map.put(str3, gVar);
                                } else {
                                    i23 = 0;
                                }
                                byte[] bytes = strReplaceAll.getBytes(g.f1600d);
                                gVar = new g(i2, bytes, bytes.length);
                                map.put(str3, gVar);
                                break;
                            case 2:
                            case 7:
                                i3 = i20;
                                str3 = str5;
                                int i29 = i22;
                                Map map2 = (Map) list.get(i24);
                                Charset charset2 = g.f1600d;
                                byte[] bytes2 = strReplaceAll.concat("\u0000").getBytes(g.f1600d);
                                i21 = 2;
                                map2.put(str3, new g(2, bytes2, bytes2.length));
                                i2 = i29;
                                i23 = 0;
                                break;
                            case 3:
                                int i30 = i20;
                                str3 = str5;
                                int i31 = i22;
                                strArrSplit = strReplaceAll.split(",", -1);
                                length = strArrSplit.length;
                                iArr = new int[length];
                                while (i4 < strArrSplit.length) {
                                    iArr[i4] = Integer.parseInt(strArrSplit[i4]);
                                }
                                Map map3 = (Map) list.get(i24);
                                byteBufferWrap = ByteBuffer.wrap(new byte[g.f1602f[i30] * length]);
                                byteBufferWrap.order(byteOrder);
                                while (i5 < length) {
                                    byteBufferWrap.putShort((short) iArr[i5]);
                                }
                                i3 = i30;
                                map3.put(str3, new g(i3, byteBufferWrap.array(), length));
                                i2 = i31;
                                i23 = 0;
                                i21 = 2;
                                break;
                            case 4:
                                str3 = str5;
                                i6 = i22;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i7 < strArrSplit2.length) {
                                    jArr[i7] = Long.parseLong(strArrSplit2[i7]);
                                }
                                ((Map) list.get(i24)).put(str3, g.b(jArr, byteOrder));
                                i2 = i6;
                                i3 = i20;
                                i23 = 0;
                                i21 = 2;
                                break;
                            case 5:
                                i6 = i22;
                                i8 = -1;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit3.length;
                                oVarArr = new o[length2];
                                i9 = i23;
                                while (i9 < strArrSplit3.length) {
                                    String[] strArrSplit7 = strArrSplit3[i9].split(RemoteSettings.FORWARD_SLASH_STRING, i8);
                                    oVarArr[i9] = new o((long) Double.parseDouble(strArrSplit7[i23]), (long) Double.parseDouble(strArrSplit7[i6]), 0, (byte) 0);
                                    i9++;
                                    length2 = length2;
                                    str5 = str5;
                                    i8 = -1;
                                    i23 = 0;
                                }
                                String str6 = str5;
                                i10 = length2;
                                Map map4 = (Map) list.get(i24);
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[g.f1602f[5] * i10]);
                                byteBufferWrap2.order(byteOrder);
                                while (i11 < i10) {
                                    o oVar = oVarArr[i11];
                                    byteBufferWrap2.putInt((int) oVar.b);
                                    byteBufferWrap2.putInt((int) oVar.f1627c);
                                }
                                g gVar2 = new g(5, byteBufferWrap2.array(), i10);
                                str3 = str6;
                                map4.put(str3, gVar2);
                                i2 = i6;
                                i3 = i20;
                                i23 = 0;
                                i21 = 2;
                                break;
                            case 9:
                                i12 = i20;
                                int i32 = i22;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit4.length;
                                iArr2 = new int[length3];
                                while (i13 < strArrSplit4.length) {
                                    iArr2[i13] = Integer.parseInt(strArrSplit4[i13]);
                                }
                                Map map5 = (Map) list.get(i24);
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[g.f1602f[9] * length3]);
                                byteBufferWrap3.order(byteOrder);
                                while (i14 < length3) {
                                    byteBufferWrap3.putInt(iArr2[i14]);
                                }
                                map5.put(str5, new g(9, byteBufferWrap3.array(), length3));
                                str3 = str5;
                                i2 = i32;
                                i3 = i12;
                                break;
                            case 10:
                                i15 = i22;
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length4 = strArrSplit5.length;
                                oVarArr2 = new o[length4];
                                i16 = i23;
                                while (i16 < strArrSplit5.length) {
                                    String[] strArrSplit8 = strArrSplit5[i16].split(RemoteSettings.FORWARD_SLASH_STRING, i27);
                                    int i33 = i16;
                                    oVarArr2[i33] = new o((long) Double.parseDouble(strArrSplit8[i23]), (long) Double.parseDouble(strArrSplit8[i15]), 0, (byte) 0);
                                    i16 = i33 + 1;
                                    i20 = i20;
                                    strReplaceAll = strReplaceAll;
                                    i27 = -1;
                                }
                                i12 = i20;
                                String str7 = strReplaceAll;
                                Map map6 = (Map) list.get(i24);
                                byteBufferWrap4 = ByteBuffer.wrap(new byte[g.f1602f[10] * length4]);
                                byteBufferWrap4.order(byteOrder);
                                while (i17 < length4) {
                                    o oVar2 = oVarArr2[i17];
                                    byteBufferWrap4.putInt((int) oVar2.b);
                                    byteBufferWrap4.putInt((int) oVar2.f1627c);
                                }
                                map6.put(str5, new g(10, byteBufferWrap4.array(), length4));
                                str3 = str5;
                                i2 = i15;
                                strReplaceAll = str7;
                                i3 = i12;
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length5 = strArrSplit6.length;
                                dArr = new double[length5];
                                while (i18 < strArrSplit6.length) {
                                    dArr[i18] = Double.parseDouble(strArrSplit6[i18]);
                                }
                                Map map7 = (Map) list.get(i24);
                                byteBufferWrap5 = ByteBuffer.wrap(new byte[g.f1602f[12] * length5]);
                                byteBufferWrap5.order(byteOrder);
                                i19 = i23;
                                while (i19 < length5) {
                                    byteBufferWrap5.putDouble(dArr[i19]);
                                    i19++;
                                    i22 = i22;
                                }
                                map7.put(str5, new g(12, byteBufferWrap5.array(), length5));
                                str3 = str5;
                                i2 = i22;
                                i21 = i21;
                                i3 = i20;
                                break;
                        }
                    } else if (i25 != -1 && (i25 == ((Integer) pairA.first).intValue() || i25 == ((Integer) pairA.second).intValue())) {
                        byteOrder = this.b;
                        switch (i25) {
                            case 1:
                                str3 = str5;
                                int i210 = i22;
                                i21 = i21;
                                i3 = i20;
                                Map map8 = (Map) list.get(i24);
                                Charset charset3 = g.f1600d;
                                i2 = i210;
                                if (strReplaceAll.length() == i2) {
                                    i23 = 0;
                                    if (strReplaceAll.charAt(0) < '0') {
                                    }
                                    map8.put(str3, gVar);
                                } else {
                                    i23 = 0;
                                }
                                byte[] bytes3 = strReplaceAll.getBytes(g.f1600d);
                                gVar = new g(i2, bytes3, bytes3.length);
                                map8.put(str3, gVar);
                                break;
                            case 2:
                            case 7:
                                i3 = i20;
                                str3 = str5;
                                int i211 = i22;
                                Map map9 = (Map) list.get(i24);
                                Charset charset4 = g.f1600d;
                                byte[] bytes4 = strReplaceAll.concat("\u0000").getBytes(g.f1600d);
                                i21 = 2;
                                map9.put(str3, new g(2, bytes4, bytes4.length));
                                i2 = i211;
                                i23 = 0;
                                break;
                            case 3:
                                int i34 = i20;
                                str3 = str5;
                                int i35 = i22;
                                strArrSplit = strReplaceAll.split(",", -1);
                                length = strArrSplit.length;
                                iArr = new int[length];
                                for (i4 = 0; i4 < strArrSplit.length; i4++) {
                                    iArr[i4] = Integer.parseInt(strArrSplit[i4]);
                                }
                                Map map10 = (Map) list.get(i24);
                                byteBufferWrap = ByteBuffer.wrap(new byte[g.f1602f[i34] * length]);
                                byteBufferWrap.order(byteOrder);
                                for (i5 = 0; i5 < length; i5++) {
                                    byteBufferWrap.putShort((short) iArr[i5]);
                                }
                                i3 = i34;
                                map10.put(str3, new g(i3, byteBufferWrap.array(), length));
                                i2 = i35;
                                i23 = 0;
                                i21 = 2;
                                break;
                            case 4:
                                str3 = str5;
                                i6 = i22;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                for (i7 = 0; i7 < strArrSplit2.length; i7++) {
                                    jArr[i7] = Long.parseLong(strArrSplit2[i7]);
                                }
                                ((Map) list.get(i24)).put(str3, g.b(jArr, byteOrder));
                                i2 = i6;
                                i3 = i20;
                                i23 = 0;
                                i21 = 2;
                                break;
                            case 5:
                                i6 = i22;
                                i8 = -1;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit3.length;
                                oVarArr = new o[length2];
                                i9 = i23;
                                while (i9 < strArrSplit3.length) {
                                    String[] strArrSplit9 = strArrSplit3[i9].split(RemoteSettings.FORWARD_SLASH_STRING, i8);
                                    oVarArr[i9] = new o((long) Double.parseDouble(strArrSplit9[i23]), (long) Double.parseDouble(strArrSplit9[i6]), 0, (byte) 0);
                                    i9++;
                                    length2 = length2;
                                    str5 = str5;
                                    i8 = -1;
                                    i23 = 0;
                                }
                                String str8 = str5;
                                i10 = length2;
                                Map map11 = (Map) list.get(i24);
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[g.f1602f[5] * i10]);
                                byteBufferWrap2.order(byteOrder);
                                for (i11 = 0; i11 < i10; i11++) {
                                    o oVar3 = oVarArr[i11];
                                    byteBufferWrap2.putInt((int) oVar3.b);
                                    byteBufferWrap2.putInt((int) oVar3.f1627c);
                                }
                                g gVar3 = new g(5, byteBufferWrap2.array(), i10);
                                str3 = str8;
                                map11.put(str3, gVar3);
                                i2 = i6;
                                i3 = i20;
                                i23 = 0;
                                i21 = 2;
                                break;
                            case 9:
                                i12 = i20;
                                int i36 = i22;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit4.length;
                                iArr2 = new int[length3];
                                for (i13 = i23; i13 < strArrSplit4.length; i13++) {
                                    iArr2[i13] = Integer.parseInt(strArrSplit4[i13]);
                                }
                                Map map12 = (Map) list.get(i24);
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[g.f1602f[9] * length3]);
                                byteBufferWrap3.order(byteOrder);
                                for (i14 = i23; i14 < length3; i14++) {
                                    byteBufferWrap3.putInt(iArr2[i14]);
                                }
                                map12.put(str5, new g(9, byteBufferWrap3.array(), length3));
                                str3 = str5;
                                i2 = i36;
                                i3 = i12;
                                break;
                            case 10:
                                i15 = i22;
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length4 = strArrSplit5.length;
                                oVarArr2 = new o[length4];
                                i16 = i23;
                                while (i16 < strArrSplit5.length) {
                                    String[] strArrSplit10 = strArrSplit5[i16].split(RemoteSettings.FORWARD_SLASH_STRING, i27);
                                    int i37 = i16;
                                    oVarArr2[i37] = new o((long) Double.parseDouble(strArrSplit10[i23]), (long) Double.parseDouble(strArrSplit10[i15]), 0, (byte) 0);
                                    i16 = i37 + 1;
                                    i20 = i20;
                                    strReplaceAll = strReplaceAll;
                                    i27 = -1;
                                }
                                i12 = i20;
                                String str9 = strReplaceAll;
                                Map map13 = (Map) list.get(i24);
                                byteBufferWrap4 = ByteBuffer.wrap(new byte[g.f1602f[10] * length4]);
                                byteBufferWrap4.order(byteOrder);
                                for (i17 = i23; i17 < length4; i17++) {
                                    o oVar4 = oVarArr2[i17];
                                    byteBufferWrap4.putInt((int) oVar4.b);
                                    byteBufferWrap4.putInt((int) oVar4.f1627c);
                                }
                                map13.put(str5, new g(10, byteBufferWrap4.array(), length4));
                                str3 = str5;
                                i2 = i15;
                                strReplaceAll = str9;
                                i3 = i12;
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length5 = strArrSplit6.length;
                                dArr = new double[length5];
                                for (i18 = i23; i18 < strArrSplit6.length; i18++) {
                                    dArr[i18] = Double.parseDouble(strArrSplit6[i18]);
                                }
                                Map map14 = (Map) list.get(i24);
                                byteBufferWrap5 = ByteBuffer.wrap(new byte[g.f1602f[12] * length5]);
                                byteBufferWrap5.order(byteOrder);
                                i19 = i23;
                                while (i19 < length5) {
                                    byteBufferWrap5.putDouble(dArr[i19]);
                                    i19++;
                                    i22 = i22;
                                }
                                map14.put(str5, new g(12, byteBufferWrap5.array(), length5));
                                str3 = str5;
                                i2 = i22;
                                i21 = i21;
                                i3 = i20;
                                break;
                        }
                    } else {
                        if (i26 == i22 || i26 == 7 || i26 == i21) {
                            i25 = i26;
                            byteOrder = this.b;
                            switch (i25) {
                                case 1:
                                    str3 = str5;
                                    int i212 = i22;
                                    i21 = i21;
                                    i3 = i20;
                                    Map map15 = (Map) list.get(i24);
                                    Charset charset5 = g.f1600d;
                                    i2 = i212;
                                    if (strReplaceAll.length() == i2) {
                                        i23 = 0;
                                        if (strReplaceAll.charAt(0) < '0') {
                                        }
                                        map15.put(str3, gVar);
                                    } else {
                                        i23 = 0;
                                    }
                                    byte[] bytes5 = strReplaceAll.getBytes(g.f1600d);
                                    gVar = new g(i2, bytes5, bytes5.length);
                                    map15.put(str3, gVar);
                                    break;
                                case 2:
                                case 7:
                                    i3 = i20;
                                    str3 = str5;
                                    int i213 = i22;
                                    Map map16 = (Map) list.get(i24);
                                    Charset charset6 = g.f1600d;
                                    byte[] bytes6 = strReplaceAll.concat("\u0000").getBytes(g.f1600d);
                                    i21 = 2;
                                    map16.put(str3, new g(2, bytes6, bytes6.length));
                                    i2 = i213;
                                    i23 = 0;
                                    break;
                                case 3:
                                    int i38 = i20;
                                    str3 = str5;
                                    int i39 = i22;
                                    strArrSplit = strReplaceAll.split(",", -1);
                                    length = strArrSplit.length;
                                    iArr = new int[length];
                                    while (i4 < strArrSplit.length) {
                                        iArr[i4] = Integer.parseInt(strArrSplit[i4]);
                                    }
                                    Map map17 = (Map) list.get(i24);
                                    byteBufferWrap = ByteBuffer.wrap(new byte[g.f1602f[i38] * length]);
                                    byteBufferWrap.order(byteOrder);
                                    while (i5 < length) {
                                        byteBufferWrap.putShort((short) iArr[i5]);
                                    }
                                    i3 = i38;
                                    map17.put(str3, new g(i3, byteBufferWrap.array(), length));
                                    i2 = i39;
                                    i23 = 0;
                                    i21 = 2;
                                    break;
                                case 4:
                                    str3 = str5;
                                    i6 = i22;
                                    strArrSplit2 = strReplaceAll.split(",", -1);
                                    jArr = new long[strArrSplit2.length];
                                    while (i7 < strArrSplit2.length) {
                                        jArr[i7] = Long.parseLong(strArrSplit2[i7]);
                                    }
                                    ((Map) list.get(i24)).put(str3, g.b(jArr, byteOrder));
                                    i2 = i6;
                                    i3 = i20;
                                    i23 = 0;
                                    i21 = 2;
                                    break;
                                case 5:
                                    i6 = i22;
                                    i8 = -1;
                                    strArrSplit3 = strReplaceAll.split(",", -1);
                                    length2 = strArrSplit3.length;
                                    oVarArr = new o[length2];
                                    i9 = i23;
                                    while (i9 < strArrSplit3.length) {
                                        String[] strArrSplit11 = strArrSplit3[i9].split(RemoteSettings.FORWARD_SLASH_STRING, i8);
                                        oVarArr[i9] = new o((long) Double.parseDouble(strArrSplit11[i23]), (long) Double.parseDouble(strArrSplit11[i6]), 0, (byte) 0);
                                        i9++;
                                        length2 = length2;
                                        str5 = str5;
                                        i8 = -1;
                                        i23 = 0;
                                    }
                                    String str10 = str5;
                                    i10 = length2;
                                    Map map18 = (Map) list.get(i24);
                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[g.f1602f[5] * i10]);
                                    byteBufferWrap2.order(byteOrder);
                                    while (i11 < i10) {
                                        o oVar5 = oVarArr[i11];
                                        byteBufferWrap2.putInt((int) oVar5.b);
                                        byteBufferWrap2.putInt((int) oVar5.f1627c);
                                    }
                                    g gVar4 = new g(5, byteBufferWrap2.array(), i10);
                                    str3 = str10;
                                    map18.put(str3, gVar4);
                                    i2 = i6;
                                    i3 = i20;
                                    i23 = 0;
                                    i21 = 2;
                                    break;
                                case 9:
                                    i12 = i20;
                                    int i310 = i22;
                                    strArrSplit4 = strReplaceAll.split(",", -1);
                                    length3 = strArrSplit4.length;
                                    iArr2 = new int[length3];
                                    while (i13 < strArrSplit4.length) {
                                        iArr2[i13] = Integer.parseInt(strArrSplit4[i13]);
                                    }
                                    Map map19 = (Map) list.get(i24);
                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[g.f1602f[9] * length3]);
                                    byteBufferWrap3.order(byteOrder);
                                    while (i14 < length3) {
                                        byteBufferWrap3.putInt(iArr2[i14]);
                                    }
                                    map19.put(str5, new g(9, byteBufferWrap3.array(), length3));
                                    str3 = str5;
                                    i2 = i310;
                                    i3 = i12;
                                    break;
                                case 10:
                                    i15 = i22;
                                    strArrSplit5 = strReplaceAll.split(",", -1);
                                    length4 = strArrSplit5.length;
                                    oVarArr2 = new o[length4];
                                    i16 = i23;
                                    while (i16 < strArrSplit5.length) {
                                        String[] strArrSplit12 = strArrSplit5[i16].split(RemoteSettings.FORWARD_SLASH_STRING, i27);
                                        int i311 = i16;
                                        oVarArr2[i311] = new o((long) Double.parseDouble(strArrSplit12[i23]), (long) Double.parseDouble(strArrSplit12[i15]), 0, (byte) 0);
                                        i16 = i311 + 1;
                                        i20 = i20;
                                        strReplaceAll = strReplaceAll;
                                        i27 = -1;
                                    }
                                    i12 = i20;
                                    String str11 = strReplaceAll;
                                    Map map110 = (Map) list.get(i24);
                                    byteBufferWrap4 = ByteBuffer.wrap(new byte[g.f1602f[10] * length4]);
                                    byteBufferWrap4.order(byteOrder);
                                    while (i17 < length4) {
                                        o oVar6 = oVarArr2[i17];
                                        byteBufferWrap4.putInt((int) oVar6.b);
                                        byteBufferWrap4.putInt((int) oVar6.f1627c);
                                    }
                                    map110.put(str5, new g(10, byteBufferWrap4.array(), length4));
                                    str3 = str5;
                                    i2 = i15;
                                    strReplaceAll = str11;
                                    i3 = i12;
                                    break;
                                case 12:
                                    strArrSplit6 = strReplaceAll.split(",", -1);
                                    length5 = strArrSplit6.length;
                                    dArr = new double[length5];
                                    while (i18 < strArrSplit6.length) {
                                        dArr[i18] = Double.parseDouble(strArrSplit6[i18]);
                                    }
                                    Map map111 = (Map) list.get(i24);
                                    byteBufferWrap5 = ByteBuffer.wrap(new byte[g.f1602f[12] * length5]);
                                    byteBufferWrap5.order(byteOrder);
                                    i19 = i23;
                                    while (i19 < length5) {
                                        byteBufferWrap5.putDouble(dArr[i19]);
                                        i19++;
                                        i22 = i22;
                                    }
                                    map111.put(str5, new g(12, byteBufferWrap5.array(), length5));
                                    str3 = str5;
                                    i2 = i22;
                                    break;
                            }
                        }
                        i21 = i21;
                        i3 = i20;
                    }
                } else {
                    ((Map) list.get(i24)).remove(str5);
                }
                str3 = str5;
                i2 = i22;
                i21 = i21;
                i3 = i20;
            } else {
                str3 = str5;
                i2 = i22;
                i21 = i21;
                i3 = i20;
            }
            i24++;
            int i40 = i23;
            str5 = str3;
            i23 = i40;
            i20 = i3;
            i21 = i21;
            i22 = i2;
        }
    }

    public final void d(int i2) {
        int i3;
        if (i2 == 0) {
            i3 = 1;
        } else if (i2 == 90) {
            i3 = 6;
        } else if (i2 == 180) {
            i3 = 3;
        } else if (i2 != 270) {
            in.swiggy.android.instamart_widgets.di.b.h0("ExifData", "Unexpected orientation value: " + i2 + ". Must be one of 0, 90, 180, 270.");
            i3 = 0;
        } else {
            i3 = 8;
        }
        c("Orientation", String.valueOf(i3), this.f1612a);
    }
}
