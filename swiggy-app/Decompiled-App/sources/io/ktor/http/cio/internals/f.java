package io.ktor.http.cio.internals;

import io.ktor.http.r;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.ranges.IntRange;
import kotlin.ranges.j;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f86185a = 0;

    static {
        long j2;
        long j3;
        long j4;
        in.swiggy.android.restaurantlistingpage.repeatitems.e.i(r.f86212k, new io.ktor.client.b(6), new in.swiggy.dls.do_component_kit.offerwidget.v2.c((byte) 0, 8));
        IntRange intRange = new IntRange(0, 255, 1);
        ArrayList arrayList = new ArrayList(b0.q(intRange, 10));
        Iterator it = intRange.iterator();
        while (((j) it).f87490c) {
            int iNextInt = ((k0) it).nextInt();
            if (48 > iNextInt || iNextInt >= 58) {
                j2 = iNextInt;
                if (j2 < 97 || j2 > 102) {
                    if (j2 < 65 || j2 > 70) {
                        j3 = -1;
                    } else {
                        j4 = 55;
                    }
                    arrayList.add(Long.valueOf(j3));
                } else {
                    j4 = 87;
                }
            } else {
                j2 = iNextInt;
                j4 = 48;
            }
            j3 = j2 - j4;
            arrayList.add(Long.valueOf(j3));
        }
        CollectionsKt.F0(arrayList);
        IntRange intRange2 = new IntRange(0, 15, 1);
        ArrayList arrayList2 = new ArrayList(b0.q(intRange2, 10));
        Iterator it2 = intRange2.iterator();
        while (((j) it2).f87490c) {
            int iNextInt2 = ((k0) it2).nextInt();
            arrayList2.add(Byte.valueOf((byte) (iNextInt2 < 10 ? iNextInt2 + 48 : (char) (((char) (iNextInt2 + 97)) - '\n'))));
        }
        CollectionsKt.z0(arrayList2);
    }

    public static final int a(CharSequence charSequence, int i2, int i3) {
        charSequence.getClass();
        int i4 = 0;
        while (i2 < i3) {
            int iCharAt = charSequence.charAt(i2);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            i4 = (i4 * 31) + iCharAt;
            i2++;
        }
        return i4;
    }

    public static final void b(b bVar, int i2) {
        throw new NumberFormatException("Invalid number: " + ((Object) bVar) + ", wrong digit: " + bVar.charAt(i2) + " at position " + i2);
    }
}
