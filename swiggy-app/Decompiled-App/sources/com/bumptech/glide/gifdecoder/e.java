package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.engine.bitmap_recycle.h;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f15062a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.impl.model.e f15063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f15064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f15065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short[] f15066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f15067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f15068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f15069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f15070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15071k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f15072l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f15073m;
    public final boolean n;
    public int o;
    public final int p;
    public final int q;
    public final int r;
    public Boolean s;
    public final int[] b = new int[256];
    public Bitmap.Config t = Bitmap.Config.ARGB_8888;

    public e(androidx.work.impl.model.e eVar, c cVar, ByteBuffer byteBuffer, int i2) {
        this.f15063c = eVar;
        this.f15072l = new c();
        synchronized (this) {
            try {
                if (i2 <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i2);
                }
                int iHighestOneBit = Integer.highestOneBit(i2);
                this.o = 0;
                this.f15072l = cVar;
                this.f15071k = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f15064d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.f15064d.order(ByteOrder.LITTLE_ENDIAN);
                this.n = false;
                Iterator it = cVar.f15052e.iterator();
                while (it.hasNext()) {
                    if (((b) it.next()).f15044g == 3) {
                        this.n = true;
                        break;
                    }
                }
                this.p = iHighestOneBit;
                int i3 = cVar.f15053f;
                this.r = i3 / iHighestOneBit;
                int i4 = cVar.f15054g;
                this.q = i4 / iHighestOneBit;
                int i5 = i3 * i4;
                h hVar = (h) this.f15063c.f12623c;
                this.f15069i = hVar == null ? new byte[i5] : (byte[]) hVar.c(i5, byte[].class);
                androidx.work.impl.model.e eVar2 = this.f15063c;
                int i6 = this.r * this.q;
                h hVar2 = (h) eVar2.f12623c;
                this.f15070j = hVar2 == null ? new int[i6] : (int[]) hVar2.c(i6, int[].class);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        this.f15071k = (this.f15071k + 1) % this.f15072l.f15050c;
    }

    public final Bitmap b() {
        Boolean bool = this.s;
        Bitmap bitmapD = ((com.bumptech.glide.load.engine.bitmap_recycle.b) this.f15063c.b).d(this.r, this.q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t);
        bitmapD.setHasAlpha(true);
        return bitmapD;
    }

    public final synchronized Bitmap c() {
        try {
            if (this.f15072l.f15050c <= 0 || this.f15071k < 0) {
                if (Log.isLoggable("e", 3)) {
                    LogInstrumentation.d("e", "Unable to decode frame, frameCount=" + this.f15072l.f15050c + ", framePointer=" + this.f15071k);
                }
                this.o = 1;
            }
            int i2 = this.o;
            if (i2 != 1 && i2 != 2) {
                this.o = 0;
                if (this.f15065e == null) {
                    h hVar = (h) this.f15063c.f12623c;
                    this.f15065e = hVar == null ? new byte[255] : (byte[]) hVar.c(255, byte[].class);
                }
                b bVar = (b) this.f15072l.f15052e.get(this.f15071k);
                int i3 = this.f15071k - 1;
                b bVar2 = i3 >= 0 ? (b) this.f15072l.f15052e.get(i3) : null;
                int[] iArr = bVar.f15048k;
                if (iArr == null) {
                    iArr = this.f15072l.f15049a;
                }
                this.f15062a = iArr;
                if (iArr == null) {
                    if (Log.isLoggable("e", 3)) {
                        LogInstrumentation.d("e", "No valid color table found for frame #" + this.f15071k);
                    }
                    this.o = 1;
                    return null;
                }
                if (bVar.f15043f) {
                    System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                    int[] iArr2 = this.b;
                    this.f15062a = iArr2;
                    iArr2[bVar.f15045h] = 0;
                    if (bVar.f15044g == 2 && this.f15071k == 0) {
                        this.s = Boolean.TRUE;
                    }
                }
                return e(bVar, bVar2);
            }
            if (Log.isLoggable("e", 3)) {
                LogInstrumentation.d("e", "Unable to decode frame, status=" + this.o);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void d(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.t = config;
        } else {
            com.google.android.exoplayer2.extractor.mp3.d.h("Unsupported format: ", config, ", must be one of ", config3, " or ", config2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e7 A[PHI: r7
  0x01e7: PHI (r7v18 int) = (r7v12 int), (r7v20 int), (r7v20 int) binds: [B:95:0x01d3, B:97:0x01de, B:98:0x01e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v29, types: [short] */
    /* JADX WARN: Type inference failed for: r8v31 */
    public final Bitmap e(b bVar, b bVar2) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        short s;
        int i8;
        int i9;
        androidx.work.impl.model.e eVar = this.f15063c;
        byte b = 0;
        int[] iArr2 = this.f15070j;
        if (bVar2 == null) {
            Bitmap bitmap = this.f15073m;
            if (bitmap != null) {
                ((com.bumptech.glide.load.engine.bitmap_recycle.b) eVar.b).g(bitmap);
            }
            this.f15073m = null;
            Arrays.fill(iArr2, 0);
        }
        if (bVar2 != null && bVar2.f15044g == 3 && this.f15073m == null) {
            Arrays.fill(iArr2, 0);
        }
        int i10 = this.r;
        int i11 = this.p;
        if (bVar2 != null && (i8 = bVar2.f15044g) > 0) {
            if (i8 == 2) {
                if (bVar.f15043f) {
                    i9 = 0;
                } else {
                    c cVar = this.f15072l;
                    i9 = cVar.f15058k;
                    if (bVar.f15048k != null && cVar.f15057j == bVar.f15045h) {
                        i9 = 0;
                    }
                }
                int i12 = bVar2.f15041d / i11;
                int i13 = bVar2.b / i11;
                int i14 = bVar2.f15040c / i11;
                int i15 = (i13 * i10) + (bVar2.f15039a / i11);
                int i16 = (i12 * i10) + i15;
                while (i15 < i16) {
                    int i17 = i15 + i14;
                    for (int i18 = i15; i18 < i17; i18++) {
                        iArr2[i18] = i9;
                    }
                    i15 += i10;
                }
            } else if (i8 == 3) {
                Bitmap bitmap2 = this.f15073m;
                if (bitmap2 != null) {
                    int i19 = this.q;
                    int i20 = this.r;
                    bitmap2.getPixels(iArr2, 0, i20, 0, 0, i20, i19);
                }
            }
        }
        this.f15064d.position(bVar.f15047j);
        int i21 = bVar.f15040c * bVar.f15041d;
        byte[] bArr = this.f15069i;
        if (bArr == null || bArr.length < i21) {
            h hVar = (h) eVar.f12623c;
            this.f15069i = hVar == null ? new byte[i21] : (byte[]) hVar.c(i21, byte[].class);
        }
        byte[] bArr2 = this.f15069i;
        if (this.f15066f == null) {
            this.f15066f = new short[4096];
        }
        short[] sArr = this.f15066f;
        if (this.f15067g == null) {
            this.f15067g = new byte[4096];
        }
        byte[] bArr3 = this.f15067g;
        if (this.f15068h == null) {
            this.f15068h = new byte[4097];
        }
        byte[] bArr4 = this.f15068h;
        int i22 = this.f15064d.get() & 255;
        int i23 = 1 << i22;
        int i24 = i23 + 1;
        int i25 = i23 + 2;
        int i26 = i22 + 1;
        int i27 = (1 << i26) - 1;
        for (int i28 = 0; i28 < i23; i28++) {
            sArr[i28] = 0;
            bArr3[i28] = (byte) i28;
        }
        byte[] bArr5 = this.f15065e;
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        int i33 = 0;
        int i34 = 0;
        int i35 = 0;
        int i36 = 0;
        int i37 = i26;
        int i38 = i25;
        int i39 = i27;
        int i40 = -1;
        int i41 = -1;
        while (true) {
            if (i29 >= i21) {
                iArr2 = iArr2;
                break;
            }
            if (i30 == 0) {
                i30 = this.f15064d.get() & 255;
                if (i30 > 0) {
                    ByteBuffer byteBuffer = this.f15064d;
                    byteBuffer.get(this.f15065e, 0, Math.min(i30, byteBuffer.remaining()));
                }
                if (i30 <= 0) {
                    this.o = 3;
                    b = 0;
                    break;
                }
                i31 = 0;
            } else {
                iArr2 = iArr2;
                sArr = sArr;
                bArr5 = bArr5;
            }
            i33 += (bArr5[i31] & 255) << i32;
            i31++;
            i30--;
            i41 = i41;
            i32 += 8;
            i38 = i38;
            int i42 = i37;
            bArr3 = bArr3;
            i36 = i36;
            while (true) {
                i32 = i32;
                if (i32 < i42) {
                    i37 = i42;
                    i40 = -1;
                    break;
                }
                int i43 = i33 & i39;
                i33 >>= i42;
                i32 -= i42;
                if (i43 == i23) {
                    i42 = i26;
                    i38 = i25;
                    i39 = i27;
                    i41 = i40;
                    i32 = i32;
                } else {
                    if (i43 == i24) {
                        i37 = i42;
                        break;
                    }
                    int i44 = i42;
                    if (i41 == i40) {
                        bArr2[i34] = bArr3[i43];
                        i34++;
                        i29++;
                        i41 = i43;
                        i36 = i41;
                        i42 = i44;
                    } else {
                        if (i43 >= i38) {
                            bArr4[i35] = (byte) i36;
                            i35++;
                            s = i41;
                        } else {
                            s = i43;
                        }
                        while (s >= i23) {
                            bArr4[i35] = bArr3[s];
                            i35++;
                            s = sArr[s];
                        }
                        i36 = bArr3[s] & 255;
                        byte b2 = (byte) i36;
                        bArr2[i34] = b2;
                        while (true) {
                            i34++;
                            i29++;
                            if (i35 <= 0) {
                                break;
                            }
                            i35--;
                            bArr2[i34] = bArr4[i35];
                        }
                        int i45 = i23;
                        if (i38 < 4096) {
                            sArr[i38] = (short) i41;
                            bArr3[i38] = b2;
                            i38++;
                            if ((i38 & i39) != 0 || i38 >= 4096) {
                                i42 = i44;
                            } else {
                                i42 = i44 + 1;
                                i39 += i38;
                            }
                        } else {
                            i42 = i44;
                        }
                        i41 = i43;
                        i23 = i45;
                    }
                    i40 = -1;
                }
            }
            b = 0;
        }
        Arrays.fill(bArr2, i34, i21, b);
        boolean z = bVar.f15042e;
        int[] iArr3 = this.f15070j;
        if (z || i11 != 1) {
            int i46 = bVar.f15041d / i11;
            int i47 = bVar.b / i11;
            int i48 = bVar.f15040c / i11;
            int i49 = bVar.f15039a / i11;
            boolean z2 = this.f15071k == 0;
            byte[] bArr6 = this.f15069i;
            int[] iArr4 = this.f15062a;
            Boolean bool = this.s;
            int i50 = 8;
            int i51 = 0;
            int i52 = 0;
            int i53 = 1;
            while (i51 < i46) {
                int i54 = i47;
                if (bVar.f15042e) {
                    if (i52 >= i46) {
                        i53++;
                        if (i53 == 2) {
                            i52 = 4;
                        } else if (i53 == 3) {
                            i50 = 4;
                            i52 = 2;
                        } else if (i53 == 4) {
                            i52 = 1;
                            i50 = 2;
                        }
                    }
                    i2 = i52 + i50;
                } else {
                    i2 = i52;
                    i52 = i51;
                }
                int i55 = i52 + i54;
                int i56 = i46;
                boolean z3 = i11 == 1;
                if (i55 < this.q) {
                    int i57 = i55 * i10;
                    int i58 = i57 + i49;
                    int i59 = i58 + i48;
                    int i60 = i57 + i10;
                    if (i60 < i59) {
                        i59 = i60;
                    }
                    i3 = i2;
                    int i61 = i51 * i11 * bVar.f15040c;
                    if (z3) {
                        int i62 = i58;
                        while (i62 < i59) {
                            int i63 = i62;
                            int i64 = iArr4[bArr6[i61] & 255];
                            if (i64 != 0) {
                                iArr3[i63] = i64;
                            } else if (z2 && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i61 += i11;
                            i62 = i63 + 1;
                        }
                    } else {
                        int i65 = ((i59 - i58) * i11) + i61;
                        Boolean bool2 = bool;
                        int i66 = i61;
                        int i67 = i58;
                        while (i67 < i59) {
                            int i68 = i59;
                            int i69 = bVar.f15040c;
                            int i70 = i48;
                            int i71 = i66;
                            int i72 = 0;
                            int i73 = 0;
                            int i74 = 0;
                            int i75 = 0;
                            int i76 = 0;
                            while (true) {
                                if (i71 >= i66 + i11) {
                                    i6 = i49;
                                    break;
                                }
                                byte[] bArr7 = this.f15069i;
                                i6 = i49;
                                if (i71 >= bArr7.length || i71 >= i65) {
                                    break;
                                }
                                int i77 = this.f15062a[bArr7[i71] & 255];
                                if (i77 != 0) {
                                    i72 += (i77 >> 24) & 255;
                                    i73 += (i77 >> 16) & 255;
                                    i74 += (i77 >> 8) & 255;
                                    i75 += i77 & 255;
                                    i76++;
                                }
                                i71++;
                                i49 = i6;
                            }
                            int i78 = i66 + i69;
                            int i79 = i78;
                            while (i79 < i78 + i11) {
                                byte[] bArr8 = this.f15069i;
                                int i80 = i78;
                                if (i79 >= bArr8.length || i79 >= i65) {
                                    break;
                                }
                                int i81 = this.f15062a[bArr8[i79] & 255];
                                if (i81 != 0) {
                                    i72 += (i81 >> 24) & 255;
                                    i73 += (i81 >> 16) & 255;
                                    i74 += (i81 >> 8) & 255;
                                    i75 += i81 & 255;
                                    i76++;
                                }
                                i79++;
                                i78 = i80;
                            }
                            int i82 = i76 == 0 ? 0 : ((i72 / i76) << 24) | ((i73 / i76) << 16) | ((i74 / i76) << 8) | (i75 / i76);
                            if (i82 != 0) {
                                iArr3[i67] = i82;
                            } else if (z2 && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i66 += i11;
                            i67++;
                            i59 = i68;
                            i48 = i70;
                            i49 = i6;
                        }
                        i5 = i48;
                        i4 = i49;
                        bool = bool2;
                    }
                    i51++;
                    i47 = i54;
                    i46 = i56;
                    i52 = i3;
                    i48 = i5;
                    i49 = i4;
                } else {
                    i3 = i2;
                }
                i5 = i48;
                i4 = i49;
                i51++;
                i47 = i54;
                i46 = i56;
                i52 = i3;
                i48 = i5;
                i49 = i4;
            }
            if (this.s == null) {
                this.s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
            }
        } else {
            int i83 = bVar.f15041d;
            int i84 = bVar.b;
            int i85 = bVar.f15040c;
            int i86 = bVar.f15039a;
            byte b3 = this.f15071k == 0 ? (byte) 1 : b;
            byte[] bArr9 = this.f15069i;
            int[] iArr5 = this.f15062a;
            byte b4 = -1;
            for (int i87 = b; i87 < i83; i87++) {
                int i88 = (i87 + i84) * i10;
                int i89 = i88 + i86;
                int i90 = i89 + i85;
                int i91 = i88 + i10;
                if (i91 < i90) {
                    i90 = i91;
                }
                int i92 = bVar.f15040c * i87;
                while (i89 < i90) {
                    int i93 = i83;
                    byte b5 = bArr9[i92];
                    int[] iArr6 = iArr3;
                    int i94 = b5 & 255;
                    if (i94 != b4) {
                        int i95 = iArr5[i94];
                        if (i95 != 0) {
                            iArr6[i89] = i95;
                        } else {
                            b4 = b5;
                        }
                    }
                    i92++;
                    i89++;
                    i83 = i93;
                    iArr3 = iArr6;
                }
            }
            Boolean bool3 = this.s;
            this.s = Boolean.valueOf((bool3 != null && bool3.booleanValue()) || !(this.s != null || b3 == 0 || b4 == -1));
        }
        if (this.n && ((i7 = bVar.f15044g) == 0 || i7 == 1)) {
            if (this.f15073m == null) {
                this.f15073m = b();
            }
            Bitmap bitmap3 = this.f15073m;
            int i96 = this.q;
            int i97 = this.r;
            iArr = iArr2;
            bitmap3.setPixels(iArr, 0, i97, 0, 0, i97, i96);
        } else {
            iArr = iArr2;
        }
        Bitmap bitmapB = b();
        int i98 = this.q;
        int i99 = this.r;
        bitmapB.setPixels(iArr, 0, i99, 0, 0, i99, i98);
        return bitmapB;
    }
}
