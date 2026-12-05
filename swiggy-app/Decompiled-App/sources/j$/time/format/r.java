package j$.time.format;

import j$.time.DayOfWeek;
import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class r extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final char f87105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f87106h;

    public r(char c2, int i2, int i3, int i4, int i5) {
        super(null, i3, i4, SignStyle.NOT_NEGATIVE, i5);
        this.f87105g = c2;
        this.f87106h = i2;
    }

    @Override // j$.time.format.i
    public final i d() {
        if (this.f87083e == -1) {
            return this;
        }
        return new r(this.f87105g, this.f87106h, this.b, this.f87081c, -1);
    }

    @Override // j$.time.format.i
    public final i e(int i2) {
        return new r(this.f87105g, this.f87106h, this.b, this.f87081c, this.f87083e + i2);
    }

    public final i f(Locale locale) {
        j$.time.temporal.r rVar;
        ConcurrentMap concurrentMap = j$.time.temporal.s.f87175g;
        Objects.requireNonNull(locale, "locale");
        Calendar calendar = Calendar.getInstance(new Locale(locale.getLanguage(), locale.getCountry()));
        j$.time.temporal.s sVarA = j$.time.temporal.s.a(DayOfWeek.f86960a[((((int) (((long) (calendar.getFirstDayOfWeek() - 1)) % 7)) + 7) + DayOfWeek.SUNDAY.ordinal()) % 7], calendar.getMinimalDaysInFirstWeek());
        char c2 = this.f87105g;
        if (c2 == 'W') {
            rVar = sVarA.f87179d;
        } else {
            if (c2 == 'Y') {
                j$.time.temporal.r rVar2 = sVarA.f87181f;
                int i2 = this.f87106h;
                if (i2 == 2) {
                    return new o(rVar2, 2, 2, o.f87099h, this.f87083e);
                }
                return new i(rVar2, i2, 19, i2 < 4 ? SignStyle.NORMAL : SignStyle.EXCEEDS_PAD, this.f87083e);
            }
            if (c2 == 'c' || c2 == 'e') {
                rVar = sVarA.f87178c;
            } else {
                if (c2 != 'w') {
                    throw new IllegalStateException("unreachable");
                }
                rVar = sVarA.f87180e;
            }
        }
        return new i(rVar, this.b, this.f87081c, SignStyle.NOT_NEGATIVE, this.f87083e);
    }

    @Override // j$.time.format.i, j$.time.format.e
    public final boolean p(w wVar, StringBuilder sb) {
        return f(wVar.b.b).p(wVar, sb);
    }

    @Override // j$.time.format.i
    public final String toString() {
        StringBuilder sb = new StringBuilder(30);
        sb.append("Localized(");
        int i2 = this.f87106h;
        char c2 = this.f87105g;
        if (c2 != 'Y') {
            if (c2 == 'W') {
                sb.append("WeekOfMonth");
            } else if (c2 == 'c' || c2 == 'e') {
                sb.append("DayOfWeek");
            } else if (c2 == 'w') {
                sb.append("WeekOfWeekBasedYear");
            }
            sb.append(",");
            sb.append(i2);
        } else if (i2 == 1) {
            sb.append("WeekBasedYear");
        } else if (i2 == 2) {
            sb.append("ReducedValue(WeekBasedYear,2,2,2000-01-01)");
        } else {
            sb.append("WeekBasedYear,");
            sb.append(i2);
            sb.append(",19,");
            sb.append(i2 < 4 ? SignStyle.NORMAL : SignStyle.EXCEEDS_PAD);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // j$.time.format.i, j$.time.format.e
    public final int y(u uVar, CharSequence charSequence, int i2) {
        return f(uVar.f87115a.b).y(uVar, charSequence, i2);
    }
}
