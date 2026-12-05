package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.w;
import com.newrelic.agent.android.util.Constants;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements com.google.android.exoplayer2.extractor.j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f18591g = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f18592h = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18593a;
    public final w b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.l f18595d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18597f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.util.a f18594c = new com.bumptech.glide.util.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f18596e = new byte[1024];

    public t(String str, w wVar) {
        this.f18593a = str;
        this.b = wVar;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        throw new IllegalStateException();
    }

    public final v b(long j2) {
        v vVarY = this.f18595d.y(0, 3);
        n0 n0Var = new n0();
        n0Var.f18067k = "text/vtt";
        n0Var.f18059c = this.f18593a;
        n0Var.o = j2;
        vVarY.b(new o0(n0Var));
        this.f18595d.x();
        return vVarY;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(com.google.android.exoplayer2.extractor.k kVar) {
        com.google.android.exoplayer2.extractor.g gVar = (com.google.android.exoplayer2.extractor.g) kVar;
        gVar.i(this.f18596e, 0, 6, false);
        byte[] bArr = this.f18596e;
        com.bumptech.glide.util.a aVar = this.f18594c;
        aVar.y(6, bArr);
        Pattern pattern = com.google.android.exoplayer2.text.webvtt.j.f19231a;
        String strE = aVar.e();
        if (strE != null && strE.startsWith("WEBVTT")) {
            return true;
        }
        gVar.i(this.f18596e, 6, 3, false);
        aVar.y(9, this.f18596e);
        String strE2 = aVar.e();
        return strE2 != null && strE2.startsWith("WEBVTT");
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(com.google.android.exoplayer2.extractor.l lVar) {
        this.f18595d = lVar;
        lVar.v(new com.google.android.exoplayer2.extractor.n(-9223372036854775807L));
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(com.google.android.exoplayer2.extractor.k kVar, com.google.android.exoplayer2.extractor.m mVar) throws ParserException, EOFException, InterruptedIOException {
        String strE;
        this.f18595d.getClass();
        int i2 = (int) ((com.google.android.exoplayer2.extractor.g) kVar).f17290c;
        int i3 = this.f18597f;
        byte[] bArr = this.f18596e;
        int i4 = -1;
        if (i3 == bArr.length) {
            this.f18596e = Arrays.copyOf(bArr, ((i2 != -1 ? i2 : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f18596e;
        int i5 = this.f18597f;
        int i6 = ((com.google.android.exoplayer2.extractor.g) kVar).read(bArr2, i5, bArr2.length - i5);
        if (i6 != -1) {
            int i7 = this.f18597f + i6;
            this.f18597f = i7;
            if (i2 == -1 || i7 != i2) {
                return 0;
            }
        }
        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(this.f18596e);
        com.google.android.exoplayer2.text.webvtt.j.c(aVar);
        String strE2 = aVar.e();
        long j2 = 0;
        long jB = 0;
        while (true) {
            int i8 = i4;
            Matcher matcher = null;
            if (TextUtils.isEmpty(strE2)) {
                while (true) {
                    String strE3 = aVar.e();
                    if (strE3 == null) {
                        break;
                    }
                    if (com.google.android.exoplayer2.text.webvtt.j.f19231a.matcher(strE3).matches()) {
                        do {
                            strE = aVar.e();
                            if (strE == null) {
                                break;
                            }
                        } while (!strE.isEmpty());
                    } else {
                        Matcher matcher2 = com.google.android.exoplayer2.text.webvtt.h.f19227a.matcher(strE3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    b(0L);
                    return i8;
                }
                String strGroup = matcher.group(1);
                strGroup.getClass();
                long jB2 = com.google.android.exoplayer2.text.webvtt.j.b(strGroup);
                long jB3 = this.b.b(((((j2 + jB2) - jB) * 90000) / Constants.Network.MAX_PAYLOAD_SIZE) % 8589934592L);
                v vVarB = b(jB3 - jB2);
                byte[] bArr3 = this.f18596e;
                int i9 = this.f18597f;
                com.bumptech.glide.util.a aVar2 = this.f18594c;
                aVar2.y(i9, bArr3);
                vVarB.c(this.f18597f, aVar2);
                vVarB.e(jB3, 1, this.f18597f, 0, null);
                return i8;
            }
            if (strE2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = f18591g.matcher(strE2);
                if (!matcher3.find()) {
                    throw ParserException.a(strE2.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strE2) : new String("X-TIMESTAMP-MAP doesn't contain local timestamp: "), null);
                }
                Matcher matcher4 = f18592h.matcher(strE2);
                if (!matcher4.find()) {
                    throw ParserException.a(strE2.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strE2) : new String("X-TIMESTAMP-MAP doesn't contain media timestamp: "), null);
                }
                String strGroup2 = matcher3.group(1);
                strGroup2.getClass();
                jB = com.google.android.exoplayer2.text.webvtt.j.b(strGroup2);
                String strGroup3 = matcher4.group(1);
                strGroup3.getClass();
                j2 = (Long.parseLong(strGroup3) * Constants.Network.MAX_PAYLOAD_SIZE) / 90000;
            }
            strE2 = aVar.e();
            i4 = i8;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}
