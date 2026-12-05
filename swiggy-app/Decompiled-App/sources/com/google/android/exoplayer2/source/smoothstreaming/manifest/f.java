package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.text.TextUtils;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o0 f18894e;

    public static ArrayList m(String str) {
        byte[][] bArr;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            int i2 = x.f19759a;
            int length = str.length() / 2;
            byte[] bArr2 = new byte[length];
            for (int i3 = 0; i3 < length; i3++) {
                int i4 = i3 * 2;
                bArr2[i3] = (byte) (Character.digit(str.charAt(i4 + 1), 16) + (Character.digit(str.charAt(i4), 16) << 4));
            }
            if (length <= 4) {
                bArr = null;
                break;
            }
            int i5 = 0;
            while (true) {
                byte[] bArr3 = com.google.android.exoplayer2.util.c.f19702a;
                if (i5 >= 4) {
                    ArrayList arrayList2 = new ArrayList();
                    int i6 = 0;
                    do {
                        arrayList2.add(Integer.valueOf(i6));
                        i6 += 4;
                        int i7 = length - 4;
                        while (true) {
                            if (i6 > i7) {
                                i6 = -1;
                                break;
                            }
                            if (length - i6 > 4) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= 4) {
                                        break;
                                    }
                                    if (bArr2[i6 + i8] != bArr3[i8]) {
                                        break;
                                    }
                                    i8++;
                                }
                            }
                            i6++;
                        }
                    } while (i6 != -1);
                    byte[][] bArr4 = new byte[arrayList2.size()][];
                    int i9 = 0;
                    while (i9 < arrayList2.size()) {
                        int iIntValue = ((Integer) arrayList2.get(i9)).intValue();
                        int iIntValue2 = (i9 < arrayList2.size() + (-1) ? ((Integer) arrayList2.get(i9 + 1)).intValue() : length) - iIntValue;
                        byte[] bArr5 = new byte[iIntValue2];
                        System.arraycopy(bArr2, iIntValue, bArr5, 0, iIntValue2);
                        bArr4[i9] = bArr5;
                        i9++;
                    }
                    bArr = bArr4;
                    break;
                }
                if (bArr2[i5] != bArr3[i5]) {
                    bArr = null;
                    break;
                }
                i5++;
            }
            if (bArr == null) {
                arrayList.add(bArr2);
                return arrayList;
            }
            Collections.addAll(arrayList, bArr);
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final Object b() {
        return this.f18894e;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x015b  */
    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final void j(XmlPullParser xmlPullParser) throws SsManifestParser$MissingFieldException {
        String str;
        int i2;
        n0 n0Var = new n0();
        String attributeValue = xmlPullParser.getAttributeValue(null, "FourCC");
        if (attributeValue == null) {
            throw new SsManifestParser$MissingFieldException("FourCC");
        }
        if (attributeValue.equalsIgnoreCase("H264") || attributeValue.equalsIgnoreCase("X264") || attributeValue.equalsIgnoreCase("AVC1") || attributeValue.equalsIgnoreCase("DAVC")) {
            str = "video/avc";
        } else if (attributeValue.equalsIgnoreCase("AAC") || attributeValue.equalsIgnoreCase("AACL") || attributeValue.equalsIgnoreCase("AACH") || attributeValue.equalsIgnoreCase("AACP")) {
            str = "audio/mp4a-latm";
        } else if (attributeValue.equalsIgnoreCase("TTML") || attributeValue.equalsIgnoreCase("DFXP")) {
            str = "application/ttml+xml";
        } else if (attributeValue.equalsIgnoreCase("ac-3") || attributeValue.equalsIgnoreCase("dac3")) {
            str = "audio/ac3";
        } else if (attributeValue.equalsIgnoreCase("ec-3") || attributeValue.equalsIgnoreCase("dec3")) {
            str = "audio/eac3";
        } else if (attributeValue.equalsIgnoreCase("dtsc")) {
            str = "audio/vnd.dts";
        } else if (attributeValue.equalsIgnoreCase("dtsh") || attributeValue.equalsIgnoreCase("dtsl")) {
            str = "audio/vnd.dts.hd";
        } else if (attributeValue.equalsIgnoreCase("dtse")) {
            str = "audio/vnd.dts.hd;profile=lbr";
        } else {
            str = attributeValue.equalsIgnoreCase("opus") ? "audio/opus" : null;
        }
        int iIntValue = ((Integer) c("Type")).intValue();
        if (iIntValue == 2) {
            ArrayList arrayListM = m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
            n0Var.f18066j = "video/mp4";
            n0Var.p = d.i(xmlPullParser, "MaxWidth");
            n0Var.q = d.i(xmlPullParser, "MaxHeight");
            n0Var.f18069m = arrayListM;
        } else if (iIntValue == 1) {
            if (str == null) {
                str = "audio/mp4a-latm";
            }
            int i3 = d.i(xmlPullParser, "Channels");
            int i4 = d.i(xmlPullParser, "SamplingRate");
            ArrayList arrayListM2 = m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
            boolean zIsEmpty = arrayListM2.isEmpty();
            List listSingletonList = arrayListM2;
            if (zIsEmpty) {
                listSingletonList = arrayListM2;
                if ("audio/mp4a-latm".equals(str)) {
                    listSingletonList = Collections.singletonList(com.google.android.exoplayer2.audio.a.a(i4, i3));
                }
            }
            n0Var.f18066j = "audio/mp4";
            n0Var.x = i3;
            n0Var.y = i4;
            n0Var.f18069m = listSingletonList;
        } else if (iIntValue == 3) {
            String str2 = (String) c("Subtype");
            if (str2 == null) {
                i2 = 0;
            } else if (str2.equals("CAPT")) {
                i2 = 64;
            } else if (str2.equals("DESC")) {
                i2 = 1024;
            } else {
                i2 = 0;
            }
            n0Var.f18066j = "application/mp4";
            n0Var.f18061e = i2;
        } else {
            n0Var.f18066j = "application/mp4";
        }
        n0Var.f18058a = xmlPullParser.getAttributeValue(null, "Index");
        n0Var.b = (String) c("Name");
        n0Var.f18067k = str;
        n0Var.f18062f = d.i(xmlPullParser, "Bitrate");
        n0Var.f18059c = (String) c("Language");
        this.f18894e = new o0(n0Var);
    }
}
