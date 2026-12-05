package in.swiggy.android.docombinedinventory.deeplink;

import android.net.Uri;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.x;
import kotlin.sequences.k;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f45700a = x.U(new String[]{"date", "dineIn-st", "datesCount", "subPage"});

    public static String a(String str) {
        String strValueOf;
        String strValueOf2;
        String queryParameter;
        Long lS0;
        Long lS1;
        String path;
        String path2;
        String path3;
        int iR;
        Object next;
        String str2 = "";
        if (str != null && (iR = StringsKt.R(str, "/dineout", 0, false, 6)) != -1) {
            k kVar = new k(Regex.c(new Regex("\\d+"), str.substring(0, iR)));
            if (kVar.hasNext()) {
                next = kVar.next();
                while (kVar.hasNext()) {
                    next = kVar.next();
                }
            } else {
                next = null;
            }
            MatchResult matchResult = (MatchResult) next;
            String value = matchResult != null ? matchResult.getValue() : null;
            if (value != null) {
                str2 = value;
            }
        }
        Uri uri = str != null ? Uri.parse(str) : null;
        if (uri != null && (path3 = uri.getPath()) != null && kotlin.text.x.p(path3, "/dineout/menu", false)) {
            return w.D("gallery/", str2, "/true");
        }
        if (uri != null && (path2 = uri.getPath()) != null && kotlin.text.x.p(path2, "/dineout/photos", false)) {
            return "gallery/".concat(str2);
        }
        if (uri == null || (path = uri.getPath()) == null || !kotlin.text.x.p(path, "/dineout/book", false)) {
            Set set = f45700a;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while ((uri != null ? uri.getQueryParameter((String) it.next()) : null) == null);
            }
            return "swiggydiners://details/".concat(str2);
        }
        Uri uri2 = str != null ? Uri.parse(str) : null;
        String queryParameter2 = uri2 != null ? uri2.getQueryParameter("date") : null;
        if (queryParameter2 == null || (lS1 = StringsKt.s0(10, queryParameter2)) == null) {
            strValueOf = null;
        } else {
            long jLongValue = lS1.longValue();
            if (jLongValue > 9999999999L) {
                jLongValue /= 1000;
            }
            strValueOf = String.valueOf(jLongValue);
        }
        String queryParameter3 = uri2 != null ? uri2.getQueryParameter("dineIn-st") : null;
        if (queryParameter3 == null || (lS0 = StringsKt.s0(10, queryParameter3)) == null) {
            strValueOf2 = null;
        } else {
            long jLongValue2 = lS0.longValue();
            if (jLongValue2 <= 9999999999L) {
                jLongValue2 *= 1000;
            }
            strValueOf2 = String.valueOf(jLongValue2);
        }
        String queryParameter4 = uri2 != null ? uri2.getQueryParameter("datesCount") : null;
        if (uri2 == null || (queryParameter = uri2.getQueryParameter("subPage")) == null) {
            queryParameter = "DINEOUT_COMBINED_DEALS_V2";
        }
        Uri.Builder builderBuildUpon = Uri.parse("swiggydiners://buydeal").buildUpon();
        builderBuildUpon.appendQueryParameter(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str2);
        builderBuildUpon.appendQueryParameter("subPage", queryParameter);
        if (strValueOf != null && strValueOf.length() != 0) {
            builderBuildUpon.appendQueryParameter("date", strValueOf);
        }
        if (strValueOf2 != null && strValueOf2.length() != 0) {
            builderBuildUpon.appendQueryParameter("dineIn-st", strValueOf2);
        }
        if (queryParameter4 != null && queryParameter4.length() != 0) {
            builderBuildUpon.appendQueryParameter("datesCount", queryParameter4);
        }
        String string = builderBuildUpon.build().toString();
        string.getClass();
        return string;
    }
}
