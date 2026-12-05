package org.jose4j.jwx;

import androidx.camera.core.impl.utils.o;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import j$.time.DateTimeException;
import j$.time.ZoneId;
import j$.time.ZonedDateTime;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.m;
import kotlin.time.DurationUnit;
import kotlin.time.Instant;
import kotlin.time.f;
import kotlinx.datetime.DateTimeArithmeticException;
import kotlinx.datetime.e;
import kotlinx.datetime.g;
import kotlinx.datetime.i;
import kotlinx.datetime.j;
import kotlinx.datetime.t;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static String[] a(String str) {
        String[] strArrSplit = str.split("\\.");
        if (!str.endsWith(CLConstants.DOT_SALT_DELIMETER)) {
            return strArrSplit;
        }
        String[] strArr = new String[strArrSplit.length + 1];
        System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
        strArr[strArrSplit.length] = "";
        return strArr;
    }

    public static final Instant b(Instant instant, int i2, j jVar, t tVar) throws Exception {
        j$.time.Instant instant2;
        instant.getClass();
        jVar.getClass();
        long j2 = i2;
        ZoneId zoneId = tVar.f88426a;
        try {
            try {
                j$.time.Instant instantOfEpochSecond = j$.time.Instant.ofEpochSecond(instant.f87571a, instant.b);
                instantOfEpochSecond.getClass();
                ZonedDateTime zonedDateTimeAtZone = instantOfEpochSecond.atZone(zoneId);
                zonedDateTimeAtZone.getClass();
                if (jVar instanceof i) {
                    Instant instantC = c(instant, j2, (i) jVar);
                    instantC.getClass();
                    instant2 = j$.time.Instant.ofEpochSecond(instantC.f87571a, instantC.b);
                    instant2.getClass();
                    instant2.atZone(zoneId);
                } else if (jVar instanceof e) {
                    instant2 = zonedDateTimeAtZone.plusDays(Math.multiplyExact(j2, ((e) jVar).b)).toInstant();
                } else {
                    if (!(jVar instanceof g)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    instant2 = zonedDateTimeAtZone.plusMonths(Math.multiplyExact(j2, ((g) jVar).b)).toInstant();
                }
                instant2.getClass();
                Instant instant3 = Instant.f87569c;
                return m.p(instant2.getEpochSecond(), instant2.getNano());
            } catch (DateTimeException e2) {
                throw new DateTimeArithmeticException(e2);
            }
        } catch (Exception e3) {
            if (!(e3 instanceof DateTimeException) && !(e3 instanceof ArithmeticException)) {
                throw e3;
            }
            throw new DateTimeArithmeticException("Instant " + instant + " cannot be represented as local date when adding " + j2 + SafeJsonPrimitive.NULL_CHAR + jVar + " to it", e3);
        }
    }

    public static final Instant c(Instant instant, long j2, i iVar) throws Exception {
        instant.getClass();
        iVar.getClass();
        try {
            o oVarA = kotlinx.datetime.internal.b.a(j2, iVar.b);
            long j3 = oVarA.b;
            long j4 = oVarA.f1627c;
            kotlin.time.e eVar = f.b;
            return instant.b(com.google.android.play.core.appupdate.b.K0(j3, DurationUnit.SECONDS)).b(com.google.android.play.core.appupdate.b.K0(j4, DurationUnit.NANOSECONDS));
        } catch (Exception e2) {
            if (!(e2 instanceof DateTimeException) && !(e2 instanceof ArithmeticException)) {
                throw e2;
            }
            Instant instant2 = Instant.f87569c;
            return m.p(j2 > 0 ? Long.MAX_VALUE : Long.MIN_VALUE, 0L);
        }
    }

    public static String d(String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str = strArr[i2];
            if (str == null) {
                str = "";
            }
            sb.append(str);
            if (i2 != strArr.length - 1) {
                sb.append(CLConstants.DOT_SALT_DELIMETER);
            }
        }
        return sb.toString();
    }
}
