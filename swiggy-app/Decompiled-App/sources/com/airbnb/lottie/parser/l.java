package com.airbnb.lottie.parser;

import android.content.Context;
import android.graphics.Color;
import android.os.WorkSource;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.google.android.gms.location.CurrentLocationRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements g0, com.google.android.gms.dynamite.c, com.google.android.play.core.splitinstall.testing.f, kotlinx.datetime.internal.format.parser.e, org.bouncycastle.math.ec.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14490a;
    public int b;

    public l() {
        this.f14490a = 3;
        this.b = 102;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
    @Override // com.airbnb.lottie.parser.g0
    public Object a(com.airbnb.lottie.parser.moshi.a aVar, float f2) {
        int i2;
        int iArgb;
        float f3;
        int iArgb2;
        float f4;
        float f5;
        ArrayList arrayList = new ArrayList();
        int i3 = 1;
        int i4 = 0;
        boolean z = aVar.G() == JsonReader$Token.BEGIN_ARRAY;
        if (z) {
            aVar.a();
        }
        while (aVar.r()) {
            arrayList.add(Float.valueOf((float) aVar.u()));
        }
        int i5 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.b = 2;
        }
        if (z) {
            aVar.e();
        }
        if (this.b == -1) {
            this.b = arrayList.size() / 4;
        }
        int i6 = this.b;
        float[] fArr = new float[i6];
        int[] iArr = new int[i6];
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = this.b * 4;
            if (i7 >= i2) {
                break;
            }
            int i10 = i7 / 4;
            double dFloatValue = ((Float) arrayList.get(i7)).floatValue();
            int i11 = i4;
            int i12 = i7 % 4;
            if (i12 != 0) {
                if (i12 == i3) {
                    i8 = (int) (dFloatValue * 255.0d);
                } else if (i12 == 2) {
                    i9 = (int) (dFloatValue * 255.0d);
                } else if (i12 == 3) {
                    iArr[i10] = Color.argb(255, i8, i9, (int) (dFloatValue * 255.0d));
                }
            } else if (i10 > 0) {
                float f6 = (float) dFloatValue;
                if (fArr[i10 - 1] >= f6) {
                    fArr[i10] = f6 + 0.01f;
                } else {
                    fArr[i10] = (float) dFloatValue;
                }
            } else {
                fArr[i10] = (float) dFloatValue;
            }
            i7++;
            i4 = i11;
            i3 = 1;
        }
        int i13 = i4;
        com.airbnb.lottie.model.content.c cVar = new com.airbnb.lottie.model.content.c(fArr, iArr);
        if (arrayList.size() <= i2) {
            return cVar;
        }
        int size = (arrayList.size() - i2) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i14 = i13;
        while (i2 < arrayList.size()) {
            if (i2 % 2 == 0) {
                fArr2[i14] = ((Float) arrayList.get(i2)).floatValue();
            } else {
                fArr3[i14] = ((Float) arrayList.get(i2)).floatValue();
                i14++;
            }
            i2++;
        }
        float[] fArrCopyOf = cVar.f14351a;
        if (fArrCopyOf.length == 0) {
            fArrCopyOf = fArr2;
        } else if (size != 0) {
            int length = fArrCopyOf.length + size;
            float[] fArr4 = new float[length];
            int i15 = i13;
            int i16 = i15;
            int i17 = i16;
            int i18 = i17;
            while (i15 < length) {
                float f7 = i17 < fArrCopyOf.length ? fArrCopyOf[i17] : Float.NaN;
                float f8 = i18 < size ? fArr2[i18] : Float.NaN;
                if (Float.isNaN(f8) || f7 < f8) {
                    fArr4[i15] = f7;
                    i17++;
                } else if (Float.isNaN(f7) || f8 < f7) {
                    fArr4[i15] = f8;
                    i18++;
                } else {
                    fArr4[i15] = f7;
                    i17++;
                    i18++;
                    i16++;
                }
                i15++;
            }
            fArrCopyOf = i16 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i16);
        }
        int length2 = fArrCopyOf.length;
        int[] iArr2 = new int[length2];
        int i19 = i13;
        while (i19 < length2) {
            float f9 = fArrCopyOf[i19];
            int iBinarySearch = Arrays.binarySearch(fArr, f9);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f9);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f10 = fArr3[iBinarySearch2];
                if (i6 < i5 || f9 == fArr[i13]) {
                    iArgb = iArr[i13];
                } else {
                    int i20 = 1;
                    while (true) {
                        if (i20 >= i6) {
                            com.google.gson.internal.c.t("Unreachable code.");
                            return null;
                        }
                        f3 = fArr[i20];
                        if (f3 >= f9 || i20 == i6 - 1) {
                            break;
                        }
                        i20++;
                    }
                    if (i20 != i6 - 1 || f9 < f3) {
                        int i21 = i20 - 1;
                        float f11 = fArr[i21];
                        int iL = in.swiggy.android.widget.instamart.item.kit.marker.c.l((f9 - f11) / (f3 - f11), iArr[i21], iArr[i20]);
                        iArgb = Color.argb((int) (f10 * 255.0f), Color.red(iL), Color.green(iL), Color.blue(iL));
                    } else {
                        iArgb = Color.argb((int) (f10 * 255.0f), Color.red(iArr[i20]), Color.green(iArr[i20]), Color.blue(iArr[i20]));
                    }
                }
                iArr2[i19] = iArgb;
            } else {
                int i22 = iArr[iBinarySearch];
                if (size < i5 || f9 <= fArr2[i13]) {
                    iArgb2 = Color.argb((int) (fArr3[i13] * 255.0f), Color.red(i22), Color.green(i22), Color.blue(i22));
                } else {
                    int i23 = 1;
                    while (true) {
                        if (i23 >= size) {
                            com.google.gson.internal.c.t("Unreachable code.");
                            return null;
                        }
                        f4 = fArr2[i23];
                        if (f4 >= f9 || i23 == size - 1) {
                            break;
                        }
                        i23++;
                    }
                    if (f4 <= f9) {
                        f5 = fArr3[i23];
                    } else {
                        int i24 = i23 - 1;
                        float f12 = fArr2[i24];
                        f5 = com.airbnb.lottie.utils.h.f(fArr3[i24], fArr3[i23], (f9 - f12) / (f4 - f12));
                    }
                    iArgb2 = Color.argb((int) (f5 * 255.0f), Color.red(i22), Color.green(i22), Color.blue(i22));
                }
                iArr2[i19] = iArgb2;
            }
            i19++;
            i5 = 2;
        }
        return new com.airbnb.lottie.model.content.c(fArrCopyOf, iArr2);
    }

    public CurrentLocationRequest b() {
        return new CurrentLocationRequest(60000L, 0, this.b, Long.MAX_VALUE, false, 0, null, new WorkSource(null), null);
    }

    @Override // com.google.android.gms.dynamite.c
    public int c(Context context, String str, boolean z) {
        return 0;
    }

    @Override // kotlinx.datetime.internal.format.parser.e
    public String d() {
        switch (this.f14490a) {
            case 6:
                return androidx.camera.camera2.internal.l.r(new StringBuilder("expected at least "), this.b, " digits");
            default:
                return androidx.camera.camera2.internal.l.r(new StringBuilder("expected at most "), this.b, " digits");
        }
    }

    public void e(int i2) {
        com.google.android.gms.location.g.a(i2);
        this.b = i2;
    }

    @Override // org.bouncycastle.math.ec.v
    public org.bouncycastle.math.ec.w i(org.bouncycastle.math.ec.w wVar) {
        org.bouncycastle.math.ec.a0 a0Var = wVar instanceof org.bouncycastle.math.ec.a0 ? (org.bouncycastle.math.ec.a0) wVar : null;
        if (a0Var != null && a0Var.b == this.b) {
            a0Var.f89551a = 0;
            return a0Var;
        }
        org.bouncycastle.math.ec.a0 a0Var2 = new org.bouncycastle.math.ec.a0();
        a0Var2.f89551a = 0;
        a0Var2.b = this.b;
        if (a0Var != null) {
            a0Var2.f89552c = a0Var.f89552c;
            a0Var2.f89553d = a0Var.f89553d;
            a0Var2.f89554e = a0Var.f89554e;
            a0Var2.f89555f = a0Var.f89555f;
        }
        return a0Var2;
    }

    @Override // com.google.android.play.core.splitinstall.testing.f
    public com.google.android.play.core.splitinstall.b j(com.google.android.play.core.splitinstall.b bVar) {
        int i2 = this.b;
        if (bVar == null) {
            return null;
        }
        int i3 = bVar.f22762a;
        long j2 = bVar.f22764d;
        long j3 = bVar.f22765e;
        List list = bVar.f22766f;
        ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
        List list2 = bVar.f22767g;
        return com.google.android.play.core.splitinstall.b.a(i3, 6, i2, j2, j3, arrayList, list2 != null ? new ArrayList(list2) : new ArrayList());
    }

    @Override // com.google.android.gms.dynamite.c
    public int k(Context context, String str) {
        return this.b;
    }

    public /* synthetic */ l(int i2) {
        this.f14490a = i2;
    }

    public /* synthetic */ l(int i2, int i3) {
        this.f14490a = i3;
        this.b = i2;
    }
}
