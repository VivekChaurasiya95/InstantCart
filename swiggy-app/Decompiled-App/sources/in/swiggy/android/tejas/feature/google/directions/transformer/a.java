package in.swiggy.android.tejas.feature.google.directions.transformer;

import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static ArrayList a(String str) {
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList2 = new ArrayList();
        if (str != null) {
            int length = str.length();
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (i5 < length) {
                int i8 = 1;
                int i9 = 0;
                while (true) {
                    i3 = i5 + 1;
                    int iCharAt = str.charAt(i5) - '@';
                    i8 += iCharAt << i9;
                    i9 += 5;
                    if (iCharAt < 31) {
                        break;
                    }
                    i5 = i3;
                }
                int i10 = ((i8 & 1) != 0 ? ~(i8 >> 1) : i8 >> 1) + i6;
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i4 = i3 + 1;
                    int iCharAt2 = str.charAt(i3) - '@';
                    i11 += iCharAt2 << i12;
                    i12 += 5;
                    if (iCharAt2 < 31) {
                        break;
                    }
                    i3 = i4;
                }
                int i13 = i11 & 1;
                int i14 = i11 >> 1;
                if (i13 != 0) {
                    i14 = ~i14;
                }
                i7 += i14;
                arrayList2.add(new LatLng(((double) i10) * 1.0E-5d, ((double) i7) * 1.0E-5d));
                i6 = i10;
                i5 = i4;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i15 = 1;
        while (i15 < size) {
            LatLng latLng = (LatLng) arrayList2.get(i15 - 1);
            LatLng latLng2 = (LatLng) arrayList2.get(i15);
            double d2 = latLng.f21233a;
            double d3 = latLng.b;
            double d4 = latLng2.f21233a;
            double d5 = latLng2.b;
            double d6 = (0.017453292519943295d * d5) - (d3 * 0.017453292519943295d);
            double dAtan = Math.atan(Math.tan(d2 * 0.017453292519943295d) * 0.996647189328169d);
            double dAtan2 = Math.atan(Math.tan(d4 * 0.017453292519943295d) * 0.996647189328169d);
            double dCos = Math.cos(dAtan);
            double dCos2 = Math.cos(dAtan2);
            double dSin = Math.sin(dAtan);
            double dSin2 = Math.sin(dAtan2);
            double d7 = dCos * dCos2;
            double d8 = dSin * dSin2;
            double d9 = d6;
            double d10 = 0.0d;
            double d11 = 0.0d;
            double d12 = 0.0d;
            int i16 = 0;
            while (true) {
                if (i16 >= 20) {
                    arrayList = arrayList2;
                    i2 = size;
                    break;
                }
                double dCos3 = Math.cos(d9);
                double dSin3 = Math.sin(d9);
                double d13 = dCos2 * dSin3;
                double d14 = (dCos * dSin2) - ((dSin * dCos2) * dCos3);
                ArrayList arrayList4 = arrayList2;
                int i17 = i16;
                double dSqrt = Math.sqrt((d14 * d14) + (d13 * d13));
                arrayList = arrayList4;
                i2 = size;
                double d15 = (dCos3 * d7) + d8;
                double dAtan3 = Math.atan2(dSqrt, d15);
                double d16 = dSqrt == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0.0d : (dSin3 * d7) / dSqrt;
                double d17 = 1.0d - (d16 * d16);
                double d18 = d17 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0.0d : d15 - ((d8 * 2.0d) / d17);
                double d19 = 0.006739496756586903d * d17;
                double d20 = ((((((320.0d - (175.0d * d19)) * d19) - 768.0d) * d19) + 4096.0d) * (d19 / 16384.0d)) + 1.0d;
                double d21 = (((((74.0d - (47.0d * d19)) * d19) - 128.0d) * d19) + 256.0d) * (d19 / 1024.0d);
                double d22 = (((4.0d - (d17 * 3.0d)) * 0.0033528106718309896d) + 4.0d) * 2.0955066698943685E-4d * d17;
                double d23 = d18 * d18;
                double d24 = ((((((d23 * 2.0d) - 1.0d) * d15) - (((d23 * 4.0d) - 3.0d) * ((((dSqrt * 4.0d) * dSqrt) - 3.0d) * ((d21 / 6.0d) * d18)))) * (d21 / 4.0d)) + d18) * d21 * dSqrt;
                double d25 = ((((((((2.0d * d18) * d18) - 1.0d) * d22 * d15) + d18) * dSqrt * d22) + dAtan3) * (1.0d - d22) * 0.0033528106718309896d * d16) + d6;
                if (Math.abs((d25 - d9) / d25) < 1.0E-12d) {
                    d11 = dAtan3;
                    d12 = d24;
                    d10 = d20;
                    break;
                }
                i16 = i17 + 1;
                size = i2;
                d11 = dAtan3;
                arrayList2 = arrayList;
                d9 = d25;
                d12 = d24;
                d10 = d20;
            }
            float f2 = ((float) ((6356752.3142d * d10) * (d11 - d12))) / 5.0f;
            int i18 = (int) f2;
            if (1 <= i18) {
                int i19 = 1;
                while (true) {
                    double d26 = latLng2.f21233a;
                    int i20 = i19;
                    double d27 = latLng.f21233a;
                    double d28 = d26 - d27;
                    double d29 = i19 / f2;
                    arrayList3.add(new LatLng((d28 * d29) + d27, ((d5 - d3) * d29) + d3));
                    if (i20 != i18) {
                        i19 = i20 + 1;
                    }
                }
            }
            i15++;
            size = i2;
            arrayList2 = arrayList;
        }
        return arrayList3;
    }
}
