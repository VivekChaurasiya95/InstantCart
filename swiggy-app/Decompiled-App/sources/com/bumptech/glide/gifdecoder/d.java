package com.bumptech.glide.gifdecoder;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public ByteBuffer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f15060c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f15059a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15061d = 0;

    public final void a() {
        this.b = null;
        this.f15060c = null;
    }

    public final boolean b() {
        return this.f15060c.b != 0;
    }

    public final c c() {
        byte[] bArr;
        if (this.b == null) {
            defpackage.e.f("You must call setData() before parseHeader()");
            return null;
        }
        if (b()) {
            return this.f15060c;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 6; i2++) {
            sb.append((char) d());
        }
        boolean zStartsWith = sb.toString().startsWith("GIF");
        c cVar = this.f15060c;
        if (zStartsWith) {
            cVar.f15053f = this.b.getShort();
            this.f15060c.f15054g = this.b.getShort();
            int iD = d();
            c cVar2 = this.f15060c;
            cVar2.f15055h = (iD & 128) != 0;
            cVar2.f15056i = (int) Math.pow(2.0d, (iD & 7) + 1);
            this.f15060c.f15057j = d();
            c cVar3 = this.f15060c;
            d();
            cVar3.getClass();
            if (this.f15060c.f15055h && !b()) {
                c cVar4 = this.f15060c;
                cVar4.f15049a = f(cVar4.f15056i);
                c cVar5 = this.f15060c;
                cVar5.f15058k = cVar5.f15049a[cVar5.f15057j];
            }
        } else {
            cVar.b = 1;
        }
        if (!b()) {
            boolean z = false;
            while (!z && !b() && this.f15060c.f15050c <= Integer.MAX_VALUE) {
                int iD2 = d();
                if (iD2 == 33) {
                    int iD3 = d();
                    if (iD3 == 1) {
                        h();
                    } else if (iD3 == 249) {
                        this.f15060c.f15051d = new b();
                        d();
                        int iD4 = d();
                        b bVar = this.f15060c.f15051d;
                        int i3 = (iD4 & 28) >> 2;
                        bVar.f15044g = i3;
                        if (i3 == 0) {
                            bVar.f15044g = 1;
                        }
                        bVar.f15043f = (iD4 & 1) != 0;
                        short s = this.b.getShort();
                        if (s < 2) {
                            s = 10;
                        }
                        b bVar2 = this.f15060c.f15051d;
                        bVar2.f15046i = s * 10;
                        bVar2.f15045h = d();
                        d();
                    } else if (iD3 == 254) {
                        h();
                    } else if (iD3 != 255) {
                        h();
                    } else {
                        e();
                        StringBuilder sb2 = new StringBuilder();
                        int i4 = 0;
                        while (true) {
                            bArr = this.f15059a;
                            if (i4 >= 11) {
                                break;
                            }
                            sb2.append((char) bArr[i4]);
                            i4++;
                        }
                        if (sb2.toString().equals("NETSCAPE2.0")) {
                            do {
                                e();
                                if (bArr[0] == 1) {
                                    byte b = bArr[1];
                                    byte b2 = bArr[2];
                                    this.f15060c.getClass();
                                }
                                if (this.f15061d <= 0) {
                                    break;
                                }
                            } while (!b());
                        } else {
                            h();
                        }
                    }
                } else if (iD2 == 44) {
                    c cVar6 = this.f15060c;
                    if (cVar6.f15051d == null) {
                        cVar6.f15051d = new b();
                    }
                    cVar6.f15051d.f15039a = this.b.getShort();
                    this.f15060c.f15051d.b = this.b.getShort();
                    this.f15060c.f15051d.f15040c = this.b.getShort();
                    this.f15060c.f15051d.f15041d = this.b.getShort();
                    int iD5 = d();
                    boolean z2 = (iD5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iD5 & 7) + 1);
                    b bVar3 = this.f15060c.f15051d;
                    bVar3.f15042e = (iD5 & 64) != 0;
                    if (z2) {
                        bVar3.f15048k = f(iPow);
                    } else {
                        bVar3.f15048k = null;
                    }
                    this.f15060c.f15051d.f15047j = this.b.position();
                    d();
                    h();
                    if (!b()) {
                        c cVar7 = this.f15060c;
                        cVar7.f15050c++;
                        cVar7.f15052e.add(cVar7.f15051d);
                    }
                } else if (iD2 != 59) {
                    this.f15060c.b = 1;
                } else {
                    z = true;
                }
            }
            c cVar8 = this.f15060c;
            if (cVar8.f15050c < 0) {
                cVar8.b = 1;
            }
        }
        return this.f15060c;
    }

    public final int d() {
        try {
            return this.b.get() & 255;
        } catch (Exception unused) {
            this.f15060c.b = 1;
            return 0;
        }
    }

    public final void e() {
        int iD = d();
        this.f15061d = iD;
        if (iD <= 0) {
            return;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            try {
                int i4 = this.f15061d;
                if (i2 >= i4) {
                    return;
                }
                i3 = i4 - i2;
                this.b.get(this.f15059a, i2, i3);
                i2 += i3;
            } catch (Exception e2) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    StringBuilder sbU = w.u("Error Reading Block n: ", " count: ", i2, i3, " blockSize: ");
                    sbU.append(this.f15061d);
                    LogInstrumentation.d("GifHeaderParser", sbU.toString(), e2);
                }
                this.f15060c.b = 1;
                return;
            }
        }
    }

    public final int[] f(int i2) {
        byte[] bArr = new byte[i2 * 3];
        int[] iArr = null;
        try {
            this.b.get(bArr);
            iArr = new int[256];
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = bArr[i4] & 255;
                int i6 = i4 + 2;
                int i7 = bArr[i4 + 1] & 255;
                i4 += 3;
                int i8 = i3 + 1;
                iArr[i3] = (i7 << 8) | (i5 << 16) | (-16777216) | (bArr[i6] & 255);
                i3 = i8;
            }
            return iArr;
        } catch (BufferUnderflowException e2) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                LogInstrumentation.d("GifHeaderParser", "Format Error Reading Color Table", e2);
            }
            this.f15060c.b = 1;
            return iArr;
        }
    }

    public final void g(ByteBuffer byteBuffer) {
        this.b = null;
        Arrays.fill(this.f15059a, (byte) 0);
        this.f15060c = new c();
        this.f15061d = 0;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.b.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void h() {
        int iD;
        do {
            iD = d();
            this.b.position(Math.min(this.b.position() + iD, this.b.limit()));
        } while (iD > 0);
    }
}
