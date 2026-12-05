package com.google.android.exoplayer2.text.tx3g;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.e;
import com.google.android.exoplayer2.text.f;
import com.google.android.exoplayer2.util.x;
import com.google.common.base.i;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.bumptech.glide.util.a f19192m = new com.bumptech.glide.util.a();
    public final boolean n;
    public final int o;
    public final int p;
    public final String q;
    public final float r;
    public final int s;

    public a(List list) {
        int size = list.size();
        String str = ComposeSessionReplayConstants.CSS.SANS_SERIF;
        if (size != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.o = 0;
            this.p = -1;
            this.q = ComposeSessionReplayConstants.CSS.SANS_SERIF;
            this.n = false;
            this.r = 0.85f;
            this.s = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.o = bArr[24];
        this.p = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.q = "Serif".equals(new String(bArr, 43, bArr.length - 43, i.f22913c)) ? ComposeSessionReplayConstants.CSS.SERIF : str;
        int i2 = bArr[25] * 20;
        this.s = i2;
        boolean z = (bArr[0] & 32) != 0;
        this.n = z;
        if (z) {
            this.r = x.h(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.95f);
        } else {
            this.r = 0.85f;
        }
    }

    public static void h(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i2 >>> 8) | ((i2 & 255) << 24)), i4, i5, i6 | 33);
        }
    }

    public static void i(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            int i7 = i6 | 33;
            boolean z = (i2 & 1) != 0;
            boolean z2 = (i2 & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i4, i5, i7);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i4, i5, i7);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i4, i5, i7);
            }
            boolean z3 = (i2 & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, i5, i7);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i4, i5, i7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    @Override // com.google.android.exoplayer2.text.e
    public final f e(int i2, boolean z, byte[] bArr) throws SubtitleDecoderException {
        String strO;
        float f2;
        com.bumptech.glide.util.a aVar = this.f19192m;
        aVar.y(i2, bArr);
        int i3 = 2;
        if (aVar.a() < 2) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
        int iV = aVar.v();
        int i4 = 8;
        int i5 = 1;
        if (iV == 0) {
            strO = "";
        } else if (aVar.a() >= 2) {
            byte[] bArr2 = aVar.f15602a;
            int i6 = aVar.b;
            char c2 = (char) ((bArr2[i6 + 1] & 255) | ((bArr2[i6] & 255) << 8));
            if (c2 == 65279 || c2 == 65534) {
                strO = aVar.o(iV, i.f22914d);
            } else {
                strO = aVar.o(iV, i.f22913c);
            }
        } else {
            strO = aVar.o(iV, i.f22913c);
        }
        if (strO.isEmpty()) {
            return b.b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strO);
        i(spannableStringBuilder, this.o, 0, 0, spannableStringBuilder.length(), 16711680);
        h(spannableStringBuilder, this.p, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        int i7 = 0;
        String str = this.q;
        if (str != ComposeSessionReplayConstants.CSS.SANS_SERIF) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fH = this.r;
        while (aVar.a() >= i4) {
            int i8 = aVar.b;
            int iD = aVar.d();
            int iD2 = aVar.d();
            if (iD2 != 1937013100) {
                f2 = fH;
                if (iD2 == 1952608120 && this.n) {
                    i3 = 2;
                    if (aVar.a() < 2) {
                        throw new SubtitleDecoderException("Unexpected subtitle format.");
                    }
                    fH = x.h(aVar.v() / this.s, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.95f);
                } else {
                    i3 = 2;
                }
                aVar.A(i8 + iD);
                i4 = 8;
                i5 = 1;
                i7 = 0;
            } else {
                if (aVar.a() < i3) {
                    throw new SubtitleDecoderException("Unexpected subtitle format.");
                }
                int iV2 = aVar.v();
                int i9 = i7;
                while (i9 < iV2) {
                    if (aVar.a() < 12) {
                        throw new SubtitleDecoderException("Unexpected subtitle format.");
                    }
                    int iV3 = aVar.v();
                    int iV4 = aVar.v();
                    aVar.B(i3);
                    int i10 = iV2;
                    int iQ = aVar.q();
                    aVar.B(i5);
                    int iD3 = aVar.d();
                    if (iV4 > spannableStringBuilder.length()) {
                        int length2 = spannableStringBuilder.length();
                        StringBuilder sb = new StringBuilder(68);
                        sb.append("Truncating styl end (");
                        sb.append(iV4);
                        sb.append(") to cueText.length() (");
                        sb.append(length2);
                        sb.append(").");
                        LogInstrumentation.w("Tx3gDecoder", sb.toString());
                        iV4 = spannableStringBuilder.length();
                    }
                    if (iV3 >= iV4) {
                        StringBuilder sb2 = new StringBuilder(60);
                        sb2.append("Ignoring styl with start (");
                        sb2.append(iV3);
                        sb2.append(") >= end (");
                        sb2.append(iV4);
                        sb2.append(").");
                        LogInstrumentation.w("Tx3gDecoder", sb2.toString());
                    } else {
                        i(spannableStringBuilder, iQ, this.o, iV3, iV4, 0);
                        h(spannableStringBuilder, iD3, this.p, iV3, iV4, 0);
                    }
                    i9++;
                    iV2 = i10;
                    fH = fH;
                    i3 = 2;
                    i5 = 1;
                }
                f2 = fH;
            }
            fH = f2;
            aVar.A(i8 + iD);
            i4 = 8;
            i5 = 1;
            i7 = 0;
        }
        return new b(new com.google.android.exoplayer2.text.b(spannableStringBuilder, null, null, null, fH, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
    }
}
