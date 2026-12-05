package in.swiggy.android.feature.calendar.viewmodel;

import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import in.swiggy.android.composer.feature.calendar.data.b;
import in.swiggy.android.dls.compose.filterchip.c;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f47823a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f47824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f47825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f47827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f47828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f47829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f47830i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f47831j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f47832k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f47833l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f47834m;

    public a(long j2, long j3, long j4, Function1 function1) {
        int i2;
        function1.getClass();
        this.f47823a = j4;
        this.b = function1;
        this.f47824c = new ArrayList();
        this.f47833l = 262;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.f47823a);
        this.f47826e = calendar.get(2);
        int i3 = 1;
        this.f47827f = calendar.get(1);
        int i4 = 5;
        this.f47825d = calendar.get(5);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        this.f47831j = calendar2.get(2);
        this.f47832k = calendar2.get(1);
        this.f47830i = calendar2.get(5);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTimeInMillis(j2);
        int i5 = calendar3.get(2);
        int i6 = calendar3.get(1);
        Calendar calendar4 = Calendar.getInstance();
        calendar4.setTimeInMillis(j3);
        int i7 = calendar4.get(2);
        int i8 = calendar4.get(5);
        int i9 = calendar4.get(1);
        int i10 = i6 == i9 ? i7 - i5 : i9 > i6 ? ((i9 - i6) * 12) - (i5 - i7) : 0;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int i12 = calendar3.get(i4);
                int actualMaximum = calendar3.getActualMaximum(i4);
                String str = new SimpleDateFormat("MMMM").format(calendar3.getTime());
                str.getClass();
                int i13 = i7 == i5 ? i8 : Integer.MAX_VALUE;
                ArrayList arrayList = this.f47824c;
                int i14 = new GregorianCalendar(i6, i5, i3).get(7) - i3;
                int i15 = (i14 != 0 ? i14 : 7) - i3;
                ArrayList arrayList2 = new ArrayList();
                int i16 = 0;
                while (i16 < i15) {
                    int i17 = i16;
                    arrayList2.add(new in.swiggy.android.composer.feature.calendar.data.a(i17, 0, "", t.p(Boolean.FALSE), false, false));
                    i16 = i17 + 1;
                }
                boolean z = i6 == this.f47827f && this.f47826e == i5;
                int i18 = i7;
                boolean z2 = i6 == this.f47832k && i5 == this.f47831j;
                if (i15 + actualMaximum > 35) {
                    this.f47833l = 304;
                }
                if (1 <= actualMaximum) {
                    int i19 = 1;
                    while (true) {
                        boolean z3 = z2 && i19 == this.f47830i;
                        if (i12 > i19 || i19 > i13) {
                            int i20 = i19;
                            i19 = i20;
                            arrayList2.add(new in.swiggy.android.composer.feature.calendar.data.a(arrayList2.size(), i20, String.valueOf(i20), t.p(Boolean.FALSE), false, z3));
                        } else if (z && i19 == this.f47825d) {
                            this.f47828g = arrayList2.size();
                            this.f47829h = arrayList.size();
                            arrayList2.add(new in.swiggy.android.composer.feature.calendar.data.a(arrayList2.size(), i19, String.valueOf(i19), t.p(Boolean.TRUE), true, z3));
                        } else {
                            if (z2 && i19 == this.f47830i) {
                                i2 = i19;
                                arrayList2.add(new in.swiggy.android.composer.feature.calendar.data.a(arrayList2.size(), i2, String.valueOf(i19), t.p(Boolean.FALSE), true, true));
                            } else {
                                i2 = i19;
                                arrayList2.add(new in.swiggy.android.composer.feature.calendar.data.a(arrayList2.size(), i2, String.valueOf(i2), t.p(Boolean.FALSE), true, false));
                            }
                            i19 = i2;
                        }
                        if (i19 == actualMaximum) {
                            break;
                        } else {
                            i19++;
                        }
                    }
                }
                arrayList.add(new b(arrayList.size(), i5, i6, str, arrayList2));
                i5++;
                if (i5 == 12) {
                    i6++;
                    i5 = 0;
                }
                i3 = 1;
                calendar3.set(i6, i5, 1);
                if (i11 == i10) {
                    break;
                }
                i11++;
                i7 = i18;
                i4 = 5;
            }
        }
        this.f47834m = new c(this, 8);
    }

    public final void a(boolean z) {
        ArrayList arrayList = this.f47824c;
        int size = arrayList.size();
        int i2 = this.f47829h;
        if (size <= i2 || ((b) arrayList.get(i2)).f37844e.size() <= this.f47828g) {
            return;
        }
        ((w2) ((in.swiggy.android.composer.feature.calendar.data.a) ((b) arrayList.get(this.f47829h)).f37844e.get(this.f47828g)).f37838d).setValue(Boolean.valueOf(z));
        if (z) {
            long timeInMillis = new GregorianCalendar(((b) arrayList.get(this.f47829h)).f37843d, ((b) arrayList.get(this.f47829h)).b, ((in.swiggy.android.composer.feature.calendar.data.a) ((b) arrayList.get(this.f47829h)).f37844e.get(this.f47828g)).b).getTimeInMillis();
            this.f47823a = timeInMillis;
            this.b.invoke(Long.valueOf(timeInMillis));
        }
    }
}
