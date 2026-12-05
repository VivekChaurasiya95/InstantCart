package androidx.profileinstaller;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import java.util.Locale;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements com.google.android.exoplayer2.source.rtsp.reader.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11318a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f11322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f11323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f11324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f11325i;

    public b(com.google.android.exoplayer2.source.rtsp.k kVar) {
        this.f11323g = new com.bumptech.glide.util.a(com.google.android.exoplayer2.util.b.f19695a);
        this.f11324h = kVar;
        this.f11322f = new com.bumptech.glide.util.a();
        this.b = -9223372036854775807L;
        this.f11319c = -1;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.c
    public void a(long j2, long j3) {
        this.b = j2;
        this.f11320d = 0;
        this.f11321e = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.c
    public void b(com.bumptech.glide.util.a aVar, long j2, int i2, boolean z) throws ParserException {
        try {
            int i3 = aVar.f15602a[0] & 31;
            com.google.android.exoplayer2.util.c.j((v) this.f11325i);
            if (i3 > 0 && i3 < 24) {
                int iA = aVar.a();
                this.f11320d = e() + this.f11320d;
                ((v) this.f11325i).c(iA, aVar);
                this.f11320d += iA;
                this.f11318a = (aVar.f15602a[0] & 31) != 5 ? 0 : 1;
            } else if (i3 == 24) {
                aVar.q();
                while (aVar.a() > 4) {
                    int iV = aVar.v();
                    this.f11320d = e() + this.f11320d;
                    ((v) this.f11325i).c(iV, aVar);
                    this.f11320d += iV;
                }
                this.f11318a = 0;
            } else {
                if (i3 != 28) {
                    throw ParserException.b(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i3)), null);
                }
                com.bumptech.glide.util.a aVar2 = (com.bumptech.glide.util.a) this.f11322f;
                byte[] bArr = aVar.f15602a;
                byte b = bArr[0];
                byte b2 = bArr[1];
                int i4 = (b & 224) | (b2 & 31);
                boolean z2 = (b2 & 128) > 0;
                boolean z3 = (b2 & 64) > 0;
                if (z2) {
                    this.f11320d = e() + this.f11320d;
                    byte[] bArr2 = aVar.f15602a;
                    bArr2[1] = (byte) i4;
                    aVar2.getClass();
                    aVar2.y(bArr2.length, bArr2);
                    aVar2.A(1);
                } else {
                    int iN = com.bumptech.glide.e.N(this.f11319c + 1);
                    if (i2 != iN) {
                        int i5 = x.f19759a;
                        Locale locale = Locale.US;
                        LogInstrumentation.w("RtpH264Reader", w.l("Received RTP packet with unexpected sequence number. Expected: ", "; received: ", iN, i2, ". Dropping packet."));
                    } else {
                        byte[] bArr3 = aVar.f15602a;
                        aVar2.getClass();
                        aVar2.y(bArr3.length, bArr3);
                        aVar2.A(2);
                    }
                }
                int iA2 = aVar2.a();
                ((v) this.f11325i).c(iA2, aVar2);
                this.f11320d += iA2;
                if (z3) {
                    this.f11318a = (i4 & 31) != 5 ? 0 : 1;
                }
            }
            if (z) {
                if (this.b == -9223372036854775807L) {
                    this.b = j2;
                }
                ((v) this.f11325i).e(this.f11321e + x.J(j2 - this.b, Constants.Network.MAX_PAYLOAD_SIZE, 90000L), this.f11318a, this.f11320d, 0, null);
                this.f11320d = 0;
            }
            this.f11319c = i2;
        } catch (IndexOutOfBoundsException e2) {
            throw ParserException.b(null, e2);
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.c
    public void c(l lVar, int i2) {
        v vVarY = lVar.y(i2, 2);
        this.f11325i = vVarY;
        int i3 = x.f19759a;
        vVarY.b(((com.google.android.exoplayer2.source.rtsp.k) this.f11324h).f18751c);
    }

    public int e() {
        com.bumptech.glide.util.a aVar = (com.bumptech.glide.util.a) this.f11323g;
        aVar.A(0);
        int iA = aVar.a();
        v vVar = (v) this.f11325i;
        vVar.getClass();
        vVar.c(iA, aVar);
        return iA;
    }

    public b(String str, String str2, long j2, int i2, int i3, int i4, int[] iArr, TreeMap treeMap) {
        this.f11322f = str;
        this.f11323g = str2;
        this.b = j2;
        this.f11321e = 0L;
        this.f11318a = i2;
        this.f11319c = i3;
        this.f11320d = i4;
        this.f11324h = iArr;
        this.f11325i = treeMap;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.c
    public void d(long j2) {
    }
}
