package in.swiggy.android.doeventdetail.viewmodels.events;

import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f47067a = new Regex("(\\d+)(?:st|nd|rd|th)");
    public static final Regex b = new Regex("\\s+onwards.*", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f47068c = {"-", "–", " to "};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Locale f47069d = Locale.ENGLISH;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f47070e = "12:00 AM";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List f47071f = a0.j("d MMM yyyy h:mma", "d MMM yyyy h:mm a", "d MMM h:mma yyyy", "d MMM h:mm a yyyy");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TimeZone f47072g = DesugarTimeZone.getTimeZone("UTC");

    public static String a(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", f47069d);
        simpleDateFormat.setTimeZone(f47072g);
        String str = simpleDateFormat.format(date);
        str.getClass();
        return str;
    }

    public static Date b(String str, String str2, TimeZone timeZone, int i2) {
        if (!new Regex("\\d{4}").a(str)) {
            str = androidx.compose.ui.unit.a.i(i2, str, " ");
        }
        String string = StringsKt.u0(str + " " + str2).toString();
        Iterator it = f47071f.iterator();
        while (it.hasNext()) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat((String) it.next(), f47069d);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(timeZone);
                Date date = simpleDateFormat.parse(string);
                if (date != null) {
                    return date;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static Pair c(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{"•"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(b0.q(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.u0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!StringsKt.T((String) obj)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.size() < 2) {
            return null;
        }
        String string = StringsKt.u0(f47067a.replace((CharSequence) arrayList2.get(0), "$1")).toString();
        String string2 = StringsKt.u0(b.replace((CharSequence) arrayList2.get(1), "")).toString();
        if (StringsKt.T(string) || StringsKt.T(string2)) {
            return null;
        }
        return new Pair(string, string2);
    }
}
