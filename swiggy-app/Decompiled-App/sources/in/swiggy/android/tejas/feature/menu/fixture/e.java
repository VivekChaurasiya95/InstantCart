package in.swiggy.android.tejas.feature.menu.fixture;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    private static final long MENU_CLOSE_AFTER_SECONDS = 600;
    private static final DateTimeFormatter MENU_CLOSE_TIME_FORMATTER = DateTimeFormatter.ofPattern(PayU3DS2Constants.DD_MM_YY_HH_MM_SS_DATE_FORMAT).withZone(ZoneId.of(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));

    @NotNull
    private static final String MENU_FIXTURE_CLOSE_TIME = "__MENU_FIXTURE_CLOSE_TIME__";

    @NotNull
    private static final String MENU_FIXTURE_MATCH_END_EPOCH = "__MENU_FIXTURE_MATCH_END_EPOCH__";

    @NotNull
    private static final String MENU_FIXTURE_NOW_ISO = "__MENU_FIXTURE_NOW_ISO__";
    private static final long MENU_MATCH_END_AFTER_SECONDS = 300;

    public static final String a(String str, Instant instant) {
        str.getClass();
        instant.getClass();
        String string = instant.toString();
        string.getClass();
        String strT = x.t(str, MENU_FIXTURE_NOW_ISO, string, false);
        String str2 = MENU_CLOSE_TIME_FORMATTER.format(instant.plusSeconds(600L));
        str2.getClass();
        return x.t(x.t(strT, MENU_FIXTURE_CLOSE_TIME, str2, false), MENU_FIXTURE_MATCH_END_EPOCH, String.valueOf(instant.plusSeconds(300L).getEpochSecond()), false);
    }
}
