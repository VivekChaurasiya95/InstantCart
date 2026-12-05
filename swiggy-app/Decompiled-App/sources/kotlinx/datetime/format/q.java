package kotlinx.datetime.format;

import androidx.core.view.d2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalTime;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements h0, kotlinx.datetime.internal.format.parser.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f88334a;
    public Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AmPmMarker f88335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f88336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f88337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f88338f;

    public q(Integer num, Integer num2, AmPmMarker amPmMarker, Integer num3, Integer num4, Integer num5) {
        this.f88334a = num;
        this.b = num2;
        this.f88335c = amPmMarker;
        this.f88336d = num3;
        this.f88337e = num4;
        this.f88338f = num5;
    }

    @Override // kotlinx.datetime.format.h0
    public final void a(AmPmMarker amPmMarker) {
        this.f88335c = amPmMarker;
    }

    public final LocalTime b() {
        int iIntValue;
        int iIntValue2;
        Integer num = this.f88334a;
        Integer num2 = this.b;
        Integer numValueOf = null;
        if (num != null) {
            iIntValue = num.intValue();
            if (num2 != null && ((iIntValue + 11) % 12) + 1 != (iIntValue2 = num2.intValue())) {
                kotlinx.io.a.q(defpackage.w.g(iIntValue, iIntValue2, "Inconsistent hour and hour-of-am-pm: hour is ", ", but hour-of-am-pm is "));
                return null;
            }
            AmPmMarker amPmMarker = this.f88335c;
            if (amPmMarker != null) {
                if ((amPmMarker == AmPmMarker.PM) != (iIntValue >= 12)) {
                    d2.f(", but the AM/PM marker is ", amPmMarker, "Inconsistent hour and the AM/PM marker: hour is ", iIntValue);
                    return null;
                }
            }
        } else {
            if (num2 != null) {
                int iIntValue3 = num2.intValue();
                AmPmMarker amPmMarker2 = this.f88335c;
                if (amPmMarker2 != null) {
                    if (iIntValue3 == 12) {
                        iIntValue3 = 0;
                    }
                    numValueOf = Integer.valueOf(iIntValue3 + (amPmMarker2 != AmPmMarker.PM ? 0 : 12));
                }
            }
            if (numValueOf == null) {
                throw new DateTimeFormatException("Incomplete time: missing hour");
            }
            iIntValue = numValueOf.intValue();
        }
        Integer num3 = this.f88336d;
        u0.a(num3, "minute");
        int iIntValue4 = num3.intValue();
        Integer num4 = this.f88337e;
        int iIntValue5 = num4 != null ? num4.intValue() : 0;
        Integer num5 = this.f88338f;
        return new LocalTime(iIntValue, iIntValue4, iIntValue5, num5 != null ? num5.intValue() : 0);
    }

    @Override // kotlinx.datetime.format.h0
    public final Integer c() {
        return this.f88338f;
    }

    @Override // kotlinx.datetime.internal.format.parser.b
    public final Object copy() {
        return new q(this.f88334a, this.b, this.f88335c, this.f88336d, this.f88337e, this.f88338f);
    }

    @Override // kotlinx.datetime.format.h0
    public final Integer d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f88334a, qVar.f88334a) && Intrinsics.e(this.b, qVar.b) && this.f88335c == qVar.f88335c && Intrinsics.e(this.f88336d, qVar.f88336d) && Intrinsics.e(this.f88337e, qVar.f88337e) && Intrinsics.e(this.f88338f, qVar.f88338f);
    }

    @Override // kotlinx.datetime.format.h0
    public final Integer h() {
        return this.f88337e;
    }

    public final int hashCode() {
        Integer num = this.f88334a;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.b;
        int iIntValue2 = ((num2 != null ? num2.intValue() : 0) * 31) + iIntValue;
        AmPmMarker amPmMarker = this.f88335c;
        int iHashCode = ((amPmMarker != null ? amPmMarker.hashCode() : 0) * 31) + iIntValue2;
        Integer num3 = this.f88336d;
        int iIntValue3 = ((num3 != null ? num3.intValue() : 0) * 31) + iHashCode;
        Integer num4 = this.f88337e;
        int iIntValue4 = ((num4 != null ? num4.intValue() : 0) * 31) + iIntValue3;
        Integer num5 = this.f88338f;
        return iIntValue4 + (num5 != null ? num5.intValue() : 0);
    }

    @Override // kotlinx.datetime.format.h0
    public final void i(Integer num) {
        this.f88337e = num;
    }

    @Override // kotlinx.datetime.format.h0
    public final AmPmMarker k() {
        return this.f88335c;
    }

    @Override // kotlinx.datetime.format.h0
    public final void l(Integer num) {
        this.b = num;
    }

    @Override // kotlinx.datetime.format.h0
    public final void m(Integer num) {
        this.f88338f = num;
    }

    @Override // kotlinx.datetime.format.h0
    public final Integer o() {
        return this.f88336d;
    }

    @Override // kotlinx.datetime.format.h0
    public final void p(Integer num) {
        this.f88336d = num;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    public final String toString() {
        String strW;
        StringBuilder sb = new StringBuilder();
        Object obj = this.f88334a;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append(':');
        Object obj2 = this.f88336d;
        if (obj2 == null) {
            obj2 = "??";
        }
        sb.append(obj2);
        sb.append(':');
        Integer num = this.f88337e;
        sb.append(num != null ? num : "??");
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        Integer num2 = this.f88338f;
        if (num2 != null) {
            String strValueOf = String.valueOf(num2.intValue());
            strW = StringsKt.W(9 - strValueOf.length(), strValueOf);
            if (strW == null) {
                strW = "???";
            }
        } else {
            strW = "???";
        }
        sb.append(strW);
        return sb.toString();
    }

    @Override // kotlinx.datetime.format.h0
    public final void w(Integer num) {
        this.f88334a = num;
    }

    @Override // kotlinx.datetime.format.h0
    public final Integer x() {
        return this.f88334a;
    }

    public /* synthetic */ q() {
        this(null, null, null, null, null, null);
    }
}
