package j$.time.format;

import j$.time.DateTimeException;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalQuery;
import java.text.ParsePosition;
import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public class s implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Map.Entry f87107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Map.Entry f87108d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TemporalQuery f87109a;
    public final String b;

    public s(TemporalQuery temporalQuery, String str) {
        this.f87109a = temporalQuery;
        this.b = str;
    }

    public static int b(u uVar, CharSequence charSequence, int i2, int i3, j jVar) {
        String upperCase = charSequence.subSequence(i2, i3).toString().toUpperCase();
        if (i3 >= charSequence.length()) {
            uVar.e(ZoneId.of(upperCase));
            return i3;
        }
        if (charSequence.charAt(i3) == '0' || uVar.a(charSequence.charAt(i3), 'Z')) {
            uVar.e(ZoneId.of(upperCase));
            return i3;
        }
        u uVar2 = new u(uVar.f87115a);
        uVar2.b = uVar.b;
        uVar2.f87116c = uVar.f87116c;
        int iY = jVar.y(uVar2, charSequence, i3);
        try {
            if (iY >= 0) {
                uVar.e(ZoneId.C(upperCase, ZoneOffset.ofTotalSeconds((int) uVar2.d(ChronoField.OFFSET_SECONDS).longValue())));
                return iY;
            }
            if (jVar == j.f87085e) {
                return ~i2;
            }
            uVar.e(ZoneId.of(upperCase));
            return i3;
        } catch (DateTimeException unused) {
            return ~i2;
        }
    }

    public m a(u uVar) {
        Set<String> set = j$.time.zone.h.f87211d;
        int size = set.size();
        Map.Entry simpleImmutableEntry = uVar.b ? f87107c : f87108d;
        if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
            synchronized (this) {
                try {
                    simpleImmutableEntry = uVar.b ? f87107c : f87108d;
                    if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
                        Integer numValueOf = Integer.valueOf(size);
                        m mVar = uVar.b ? new m("", null, null) : new l("", null, null);
                        for (String str : set) {
                            mVar.a(str, str);
                        }
                        simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(numValueOf, mVar);
                        if (uVar.b) {
                            f87107c = simpleImmutableEntry;
                        } else {
                            f87108d = simpleImmutableEntry;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (m) simpleImmutableEntry.getValue();
    }

    @Override // j$.time.format.e
    public boolean p(w wVar, StringBuilder sb) {
        ZoneId zoneId = (ZoneId) wVar.b(this.f87109a);
        if (zoneId == null) {
            return false;
        }
        sb.append(zoneId.getId());
        return true;
    }

    public final String toString() {
        return this.b;
    }

    @Override // j$.time.format.e
    public final int y(u uVar, CharSequence charSequence, int i2) {
        int i3;
        int length = charSequence.length();
        if (i2 > length) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == length) {
            return ~i2;
        }
        char cCharAt = charSequence.charAt(i2);
        if (cCharAt == '+' || cCharAt == '-') {
            return b(uVar, charSequence, i2, i2, j.f87085e);
        }
        int i4 = i2 + 2;
        if (length >= i4) {
            char cCharAt2 = charSequence.charAt(i2 + 1);
            if (uVar.a(cCharAt, 'U') && uVar.a(cCharAt2, 'T')) {
                int i5 = i2 + 3;
                return (length < i5 || !uVar.a(charSequence.charAt(i4), 'C')) ? b(uVar, charSequence, i2, i4, j.f87086f) : b(uVar, charSequence, i2, i5, j.f87086f);
            }
            if (uVar.a(cCharAt, 'G') && length >= (i3 = i2 + 3) && uVar.a(cCharAt2, 'M') && uVar.a(charSequence.charAt(i4), 'T')) {
                int i6 = i2 + 4;
                if (length < i6 || !uVar.a(charSequence.charAt(i3), '0')) {
                    return b(uVar, charSequence, i2, i3, j.f87086f);
                }
                uVar.e(ZoneId.of("GMT0"));
                return i6;
            }
        }
        m mVarA = a(uVar);
        ParsePosition parsePosition = new ParsePosition(i2);
        String strC = mVarA.c(charSequence, parsePosition);
        if (strC != null) {
            uVar.e(ZoneId.of(strC));
            return parsePosition.getIndex();
        }
        if (!uVar.a(cCharAt, 'Z')) {
            return ~i2;
        }
        uVar.e(ZoneOffset.UTC);
        return i2 + 1;
    }
}
