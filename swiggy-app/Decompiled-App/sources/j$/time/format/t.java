package j$.time.format;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.ZonedDateTime;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import j$.time.zone.ZoneRules;
import java.lang.ref.SoftReference;
import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Map f87110i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f87111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f87112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f87113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f87114h;

    public t(d0 d0Var, boolean z) {
        super(j$.time.temporal.n.f87161e, "ZoneText(" + d0Var + ")");
        this.f87113g = new HashMap();
        this.f87114h = new HashMap();
        Objects.requireNonNull(d0Var, "textStyle");
        this.f87111e = d0Var;
        this.f87112f = z;
    }

    @Override // j$.time.format.s
    public final m a(u uVar) {
        m mVar;
        if (this.f87111e == d0.NARROW) {
            return super.a(uVar);
        }
        Locale locale = uVar.f87115a.b;
        boolean z = uVar.b;
        Set set = j$.time.zone.h.f87211d;
        int size = set.size();
        Map map = z ? this.f87113g : this.f87114h;
        Map.Entry entry = (Map.Entry) map.get(locale);
        if (entry != null && ((Integer) entry.getKey()).intValue() == size && (mVar = (m) ((SoftReference) entry.getValue()).get()) != null) {
            return mVar;
        }
        m mVar2 = uVar.b ? new m("", null, null) : new l("", null, null);
        for (String[] strArr : DateFormatSymbols.getInstance(locale).getZoneStrings()) {
            String str = strArr[0];
            if (set.contains(str)) {
                mVar2.a(str, str);
                HashMap map2 = (HashMap) e0.f87073d;
                String str2 = (String) map2.get(str);
                if (str2 == null) {
                    HashMap map3 = (HashMap) e0.f87076g;
                    if (map3.containsKey(str)) {
                        str = (String) map3.get(str);
                        str2 = (String) map2.get(str);
                    }
                }
                if (str2 != null) {
                    Map map4 = (Map) ((HashMap) e0.f87075f).get(str2);
                    str = (map4 == null || !map4.containsKey(locale.getCountry())) ? (String) ((HashMap) e0.f87074e).get(str2) : (String) map4.get(locale.getCountry());
                }
                HashMap map5 = (HashMap) e0.f87076g;
                if (map5.containsKey(str)) {
                    str = (String) map5.get(str);
                }
                for (int i2 = this.f87111e == d0.FULL ? 1 : 2; i2 < strArr.length; i2 += 2) {
                    mVar2.a(strArr[i2], str);
                }
            }
        }
        map.put(locale, new AbstractMap.SimpleImmutableEntry(Integer.valueOf(size), new SoftReference(mVar2)));
        return mVar2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // j$.time.format.s, j$.time.format.e
    public final boolean p(w wVar, StringBuilder sb) {
        boolean zG;
        String[] strArr;
        ZoneId zoneId = (ZoneId) wVar.b(j$.time.temporal.n.f87158a);
        if (zoneId == null) {
            return false;
        }
        String id = zoneId.getId();
        if (!(zoneId instanceof ZoneOffset)) {
            TemporalAccessor temporalAccessor = wVar.f87122a;
            String str = null;
            Map concurrentHashMap = null;
            if (this.f87112f) {
                zG = 2;
            } else if (temporalAccessor.h(ChronoField.INSTANT_SECONDS)) {
                zG = zoneId.getRules().g(Instant.from(temporalAccessor));
            } else {
                ChronoField chronoField = ChronoField.EPOCH_DAY;
                if (temporalAccessor.h(chronoField)) {
                    ChronoField chronoField2 = ChronoField.NANO_OF_DAY;
                    if (temporalAccessor.h(chronoField2)) {
                        LocalDate localDateOfEpochDay = LocalDate.ofEpochDay(temporalAccessor.j(chronoField));
                        LocalTime localTimeOfNanoOfDay = LocalTime.ofNanoOfDay(temporalAccessor.j(chronoField2));
                        localDateOfEpochDay.getClass();
                        LocalDateTime localDateTimeOf = LocalDateTime.of(localDateOfEpochDay, localTimeOfNanoOfDay);
                        Object objE = zoneId.getRules().e(localDateTimeOf);
                        if ((objE instanceof j$.time.zone.b ? (j$.time.zone.b) objE : null) == null) {
                            ZoneRules rules = zoneId.getRules();
                            localDateTimeOf.getClass();
                            zG = rules.g(ZonedDateTime.C(localDateTimeOf, zoneId, null).toInstant());
                        } else {
                            zG = 2;
                        }
                    } else {
                        zG = 2;
                    }
                } else {
                    zG = 2;
                }
            }
            Locale locale = wVar.b.b;
            d0 d0Var = d0.NARROW;
            d0 d0Var2 = this.f87111e;
            if (d0Var2 != d0Var) {
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) f87110i;
                SoftReference softReference = (SoftReference) concurrentHashMap2.get(id);
                if (softReference == null || (concurrentHashMap = (Map) softReference.get()) == null || (strArr = (String[]) concurrentHashMap.get(locale)) == null) {
                    TimeZone timeZone = TimeZone.getTimeZone(id);
                    String[] strArr2 = {id, timeZone.getDisplayName(false, 1, locale), timeZone.getDisplayName(false, 0, locale), timeZone.getDisplayName(true, 1, locale), timeZone.getDisplayName(true, 0, locale), id, id};
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    concurrentHashMap.put(locale, strArr2);
                    concurrentHashMap2.put(id, new SoftReference(concurrentHashMap));
                    strArr = strArr2;
                }
                if (zG != 0) {
                    str = zG != 1 ? strArr[d0Var2.f87070a + 5] : strArr[d0Var2.f87070a + 3];
                } else {
                    str = strArr[d0Var2.f87070a + 1];
                }
            }
            if (str != null) {
                id = str;
            }
        }
        sb.append(id);
        return true;
    }
}
