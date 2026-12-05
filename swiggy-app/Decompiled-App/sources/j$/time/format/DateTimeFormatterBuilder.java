package j$.time.format;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalField;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class DateTimeFormatterBuilder {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j$.time.e f87048h = new j$.time.e(4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Map f87049i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DateTimeFormatterBuilder f87050a;
    public final DateTimeFormatterBuilder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f87051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f87052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f87053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char f87054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f87055g;

    static {
        HashMap map = new HashMap();
        f87049i = map;
        map.put('G', ChronoField.ERA);
        map.put('y', ChronoField.YEAR_OF_ERA);
        map.put('u', ChronoField.YEAR);
        j$.time.temporal.g gVar = j$.time.temporal.i.f87150a;
        map.put('Q', gVar);
        map.put('q', gVar);
        ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
        map.put('M', chronoField);
        map.put('L', chronoField);
        map.put('D', ChronoField.DAY_OF_YEAR);
        map.put('d', ChronoField.DAY_OF_MONTH);
        map.put('F', ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        ChronoField chronoField2 = ChronoField.DAY_OF_WEEK;
        map.put('E', chronoField2);
        map.put('c', chronoField2);
        map.put('e', chronoField2);
        map.put('a', ChronoField.AMPM_OF_DAY);
        map.put('H', ChronoField.HOUR_OF_DAY);
        map.put('k', ChronoField.CLOCK_HOUR_OF_DAY);
        map.put('K', ChronoField.HOUR_OF_AMPM);
        map.put('h', ChronoField.CLOCK_HOUR_OF_AMPM);
        map.put('m', ChronoField.MINUTE_OF_HOUR);
        map.put('s', ChronoField.SECOND_OF_MINUTE);
        ChronoField chronoField3 = ChronoField.NANO_OF_SECOND;
        map.put('S', chronoField3);
        map.put('A', ChronoField.MILLI_OF_DAY);
        map.put('n', chronoField3);
        map.put('N', ChronoField.NANO_OF_DAY);
        map.put('g', j$.time.temporal.k.f87156a);
    }

    public DateTimeFormatterBuilder() {
        this.f87050a = this;
        this.f87051c = new ArrayList();
        this.f87055g = -1;
        this.b = null;
        this.f87052d = false;
    }

    public final void a(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        d dVar = dateTimeFormatter.f87043a;
        if (dVar.b) {
            dVar = new d(dVar.f87069a, false);
        }
        c(dVar);
    }

    public DateTimeFormatterBuilder appendLiteral(char c2) {
        c(new c(c2));
        return this;
    }

    public DateTimeFormatterBuilder appendOffset(String str, String str2) {
        c(new j(str, str2));
        return this;
    }

    public DateTimeFormatterBuilder appendOffsetId() {
        c(j.f87085e);
        return this;
    }

    public DateTimeFormatterBuilder appendValue(TemporalField temporalField, int i2, int i3, SignStyle signStyle) {
        if (i2 == i3 && signStyle == SignStyle.NOT_NEGATIVE) {
            return appendValue(temporalField, i3);
        }
        Objects.requireNonNull(temporalField, "field");
        Objects.requireNonNull(signStyle, "signStyle");
        if (i2 < 1 || i2 > 19) {
            j$.time.g.k("The minimum width must be from 1 to 19 inclusive but was ", i2);
            return null;
        }
        if (i3 < 1 || i3 > 19) {
            j$.time.g.k("The maximum width must be from 1 to 19 inclusive but was ", i3);
            return null;
        }
        if (i3 >= i2) {
            h(new i(temporalField, i2, i3, signStyle));
            return this;
        }
        throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i3 + " < " + i2);
    }

    public final void b(ChronoField chronoField, int i2, int i3, boolean z) {
        if (i2 != i3 || z) {
            c(new f(chronoField, i2, i3, z));
        } else {
            h(new f(chronoField, i2, i3, z));
        }
    }

    public final int c(e eVar) {
        Objects.requireNonNull(eVar, "pp");
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f87050a;
        int i2 = dateTimeFormatterBuilder.f87053e;
        if (i2 > 0) {
            k kVar = new k(eVar, i2, dateTimeFormatterBuilder.f87054f);
            dateTimeFormatterBuilder.f87053e = 0;
            dateTimeFormatterBuilder.f87054f = (char) 0;
            eVar = kVar;
        }
        ((ArrayList) dateTimeFormatterBuilder.f87051c).add(eVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.f87050a;
        dateTimeFormatterBuilder2.f87055g = -1;
        return ((ArrayList) dateTimeFormatterBuilder2.f87051c).size() - 1;
    }

    public final void d(String str) {
        Objects.requireNonNull(str, "literal");
        if (str.isEmpty()) {
            return;
        }
        if (str.length() == 1) {
            c(new c(str.charAt(0)));
        } else {
            c(new h(str, 1));
        }
    }

    public final void e(d0 d0Var) {
        Objects.requireNonNull(d0Var, ComposeSessionReplayConstants.CSS.STYLE);
        if (d0Var != d0.FULL && d0Var != d0.SHORT) {
            throw new IllegalArgumentException("Style must be either full or short");
        }
        c(new h(d0Var, 0));
    }

    public final void f(ChronoField chronoField, Map map) {
        Objects.requireNonNull(chronoField, "field");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        d0 d0Var = d0.FULL;
        c(new q(chronoField, d0Var, new a(new y(Collections.singletonMap(d0Var, linkedHashMap)))));
    }

    public final void g(TemporalField temporalField, d0 d0Var) {
        Objects.requireNonNull(d0Var, "textStyle");
        c(new q(temporalField, d0Var, z.f87126c));
    }

    public final void h(i iVar) {
        i iVarD;
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f87050a;
        int i2 = dateTimeFormatterBuilder.f87055g;
        if (i2 < 0) {
            dateTimeFormatterBuilder.f87055g = c(iVar);
            return;
        }
        i iVar2 = (i) ((ArrayList) dateTimeFormatterBuilder.f87051c).get(i2);
        int i3 = iVar.b;
        int i4 = iVar.f87081c;
        if (i3 == i4 && iVar.f87082d == SignStyle.NOT_NEGATIVE) {
            iVarD = iVar2.e(i4);
            c(iVar.d());
            this.f87050a.f87055g = i2;
        } else {
            iVarD = iVar2.d();
            this.f87050a.f87055g = c(iVar);
        }
        ((ArrayList) this.f87050a.f87051c).set(i2, iVarD);
    }

    public final void i(TemporalField temporalField) {
        h(new i(temporalField, 1, 19, SignStyle.NORMAL));
    }

    public final void j() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f87050a;
        if (dateTimeFormatterBuilder.b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        int size = ((ArrayList) dateTimeFormatterBuilder.f87051c).size();
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.f87050a;
        if (size <= 0) {
            this.f87050a = dateTimeFormatterBuilder2.b;
            return;
        }
        d dVar = new d(dateTimeFormatterBuilder2.f87051c, dateTimeFormatterBuilder2.f87052d);
        this.f87050a = this.f87050a.b;
        c(dVar);
    }

    public final void k() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f87050a;
        dateTimeFormatterBuilder.f87055g = -1;
        this.f87050a = new DateTimeFormatterBuilder(dateTimeFormatterBuilder);
    }

    public final DateTimeFormatter l(c0 c0Var, j$.time.chrono.j jVar) {
        return m(Locale.getDefault(), c0Var, jVar);
    }

    public final DateTimeFormatter m(Locale locale, c0 c0Var, j$.time.chrono.j jVar) {
        Objects.requireNonNull(locale, "locale");
        while (this.f87050a.b != null) {
            j();
        }
        return new DateTimeFormatter(new d(this.f87051c, false), locale, a0.f87058a, c0Var, jVar, null);
    }

    public DateTimeFormatterBuilder parseCaseInsensitive() {
        c(p.INSENSITIVE);
        return this;
    }

    public DateTimeFormatter toFormatter() {
        return m(Locale.getDefault(), c0.SMART, null);
    }

    public DateTimeFormatterBuilder(DateTimeFormatterBuilder dateTimeFormatterBuilder) {
        this.f87050a = this;
        this.f87051c = new ArrayList();
        this.f87055g = -1;
        this.b = dateTimeFormatterBuilder;
        this.f87052d = true;
    }

    public DateTimeFormatterBuilder appendValue(TemporalField temporalField, int i2) {
        Objects.requireNonNull(temporalField, "field");
        if (i2 >= 1 && i2 <= 19) {
            h(new i(temporalField, i2, i2, SignStyle.NOT_NEGATIVE));
            return this;
        }
        j$.time.g.k("The width must be from 1 to 19 inclusive but was ", i2);
        return null;
    }
}
