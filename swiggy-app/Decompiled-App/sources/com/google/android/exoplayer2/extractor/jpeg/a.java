package com.google.android.exoplayer2.extractor.jpeg;

import androidx.compose.foundation.gestures.n1;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.j;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.m;
import com.google.android.exoplayer2.extractor.mp4.o;
import com.google.android.exoplayer2.extractor.n;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.common.collect.ImmutableList;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.EOFException;
import java.io.InterruptedIOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements j {
    public l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17300e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MotionPhotoMetadata f17302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f17303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n1 f17304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.mp4.l f17305j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17297a = new com.bumptech.glide.util.a(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17301f = -1;

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        if (j2 == 0) {
            this.f17298c = 0;
            this.f17305j = null;
        } else if (this.f17298c == 5) {
            com.google.android.exoplayer2.extractor.mp4.l lVar = this.f17305j;
            lVar.getClass();
            lVar.a(j2, j3);
        }
    }

    public final void b() {
        e(new Metadata.Entry[0]);
        l lVar = this.b;
        lVar.getClass();
        lVar.x();
        this.b.v(new n(-9223372036854775807L));
        this.f17298c = 6;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(k kVar) throws EOFException, InterruptedIOException {
        g gVar = (g) kVar;
        com.bumptech.glide.util.a aVar = this.f17297a;
        aVar.x(2);
        gVar.i(aVar.f15602a, 0, 2, false);
        if (aVar.v() == 65496) {
            aVar.x(2);
            gVar.i(aVar.f15602a, 0, 2, false);
            int iV = aVar.v();
            this.f17299d = iV;
            if (iV == 65504) {
                aVar.x(2);
                gVar.i(aVar.f15602a, 0, 2, false);
                gVar.b(aVar.v() - 2, false);
                aVar.x(2);
                gVar.i(aVar.f15602a, 0, 2, false);
                this.f17299d = aVar.v();
            }
            if (this.f17299d == 65505) {
                gVar.b(2, false);
                aVar.x(6);
                gVar.i(aVar.f15602a, 0, 6, false);
                if (aVar.r() == 1165519206 && aVar.v() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(l lVar) {
        this.b = lVar;
    }

    public final void e(Metadata.Entry... entryArr) {
        l lVar = this.b;
        lVar.getClass();
        v vVarY = lVar.y(1024, 4);
        n0 n0Var = new n0();
        n0Var.f18066j = "image/jpeg";
        n0Var.f18065i = new Metadata(entryArr);
        vVarY.b(new o0(n0Var));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e7  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(k kVar, m mVar) throws EOFException, InterruptedIOException {
        String strL;
        c cVarA;
        MotionPhotoMetadata motionPhotoMetadata;
        long j2;
        int i2 = this.f17298c;
        long j3 = -1;
        com.bumptech.glide.util.a aVar = this.f17297a;
        if (i2 == 0) {
            aVar.x(2);
            ((g) kVar).m(aVar.f15602a, 0, 2, false);
            int iV = aVar.v();
            this.f17299d = iV;
            if (iV == 65498) {
                if (this.f17301f != -1) {
                    this.f17298c = 4;
                    return 0;
                }
                b();
                return 0;
            }
            if ((iV < 65488 || iV > 65497) && iV != 65281) {
                this.f17298c = 1;
            }
            return 0;
        }
        if (i2 == 1) {
            aVar.x(2);
            ((g) kVar).m(aVar.f15602a, 0, 2, false);
            this.f17300e = aVar.v() - 2;
            this.f17298c = 2;
            return 0;
        }
        if (i2 != 2) {
            if (i2 != 4) {
                if (i2 != 5) {
                    if (i2 == 6) {
                        return -1;
                    }
                    kotlinx.io.a.z();
                    return 0;
                }
                if (this.f17304i == null || kVar != this.f17303h) {
                    this.f17303h = kVar;
                    this.f17304i = new n1(kVar, this.f17301f);
                }
                com.google.android.exoplayer2.extractor.mp4.l lVar = this.f17305j;
                lVar.getClass();
                int iF = lVar.f(this.f17304i, mVar);
                if (iF == 1) {
                    mVar.f17312a += this.f17301f;
                }
                return iF;
            }
            long j4 = ((g) kVar).f17291d;
            long j5 = this.f17301f;
            if (j4 != j5) {
                mVar.f17312a = j5;
                return 1;
            }
            g gVar = (g) kVar;
            if (!gVar.i(aVar.f15602a, 0, 1, true)) {
                b();
                return 0;
            }
            gVar.f17293f = 0;
            if (this.f17305j == null) {
                this.f17305j = new com.google.android.exoplayer2.extractor.mp4.l(0);
            }
            n1 n1Var = new n1(kVar, this.f17301f);
            this.f17304i = n1Var;
            this.f17305j.getClass();
            if (!o.a(n1Var, false, false)) {
                b();
                return 0;
            }
            com.google.android.exoplayer2.extractor.mp4.l lVar2 = this.f17305j;
            long j6 = this.f17301f;
            l lVar3 = this.b;
            lVar3.getClass();
            n1 n1Var2 = new n1();
            n1Var2.f3402a = j6;
            n1Var2.b = lVar3;
            lVar2.q = n1Var2;
            MotionPhotoMetadata motionPhotoMetadata2 = this.f17302g;
            motionPhotoMetadata2.getClass();
            e(motionPhotoMetadata2);
            this.f17298c = 5;
            return 0;
        }
        int i3 = this.f17299d;
        int i4 = this.f17300e;
        if (i3 == 65505) {
            com.bumptech.glide.util.a aVar2 = new com.bumptech.glide.util.a(i4);
            ((g) kVar).m(aVar2.f15602a, 0, this.f17300e, false);
            if (this.f17302g == null && "http://ns.adobe.com/xap/1.0/".equals(aVar2.l()) && (strL = aVar2.l()) != null) {
                long j7 = ((g) kVar).f17290c;
                if (j7 == -1) {
                    motionPhotoMetadata = null;
                } else {
                    try {
                        cVarA = e.a(strL);
                    } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
                        LogInstrumentation.w("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        cVarA = null;
                    }
                    if (cVarA == null) {
                        motionPhotoMetadata = null;
                    } else {
                        ImmutableList immutableList = cVarA.b;
                        if (immutableList.size() < 2) {
                            motionPhotoMetadata = null;
                        } else {
                            int size = immutableList.size() - 1;
                            long j8 = -1;
                            long j9 = -1;
                            long j10 = -1;
                            long j11 = -1;
                            boolean z = false;
                            while (size >= 0) {
                                b bVar = (b) immutableList.get(size);
                                long j12 = j3;
                                boolean zEquals = "video/mp4".equals(bVar.f17306a) | z;
                                if (size == 0) {
                                    j7 -= bVar.f17307c;
                                    j2 = 0;
                                } else {
                                    j2 = j7 - bVar.b;
                                }
                                long j13 = j7;
                                j7 = j2;
                                if (!zEquals || j7 == j13) {
                                    z = zEquals;
                                } else {
                                    j11 = j13 - j7;
                                    j10 = j7;
                                    z = false;
                                }
                                if (size == 0) {
                                    j9 = j13;
                                    j8 = j7;
                                }
                                size--;
                                j3 = j12;
                            }
                            long j14 = j3;
                            if (j10 == j14 || j11 == j14 || j8 == j14 || j9 == j14) {
                                motionPhotoMetadata = null;
                            } else {
                                motionPhotoMetadata = new MotionPhotoMetadata(j8, j9, cVarA.f17308a, j10, j11);
                            }
                        }
                    }
                }
                this.f17302g = motionPhotoMetadata;
                if (motionPhotoMetadata != null) {
                    this.f17301f = motionPhotoMetadata.f18019d;
                }
            }
        } else {
            ((g) kVar).w(i4);
        }
        this.f17298c = 0;
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
        com.google.android.exoplayer2.extractor.mp4.l lVar = this.f17305j;
        if (lVar != null) {
            lVar.getClass();
        }
    }
}
