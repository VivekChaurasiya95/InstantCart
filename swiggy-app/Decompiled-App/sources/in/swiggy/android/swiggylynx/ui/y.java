package in.swiggy.android.swiggylynx.ui;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.hyper.constants.Labels;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f66024a = new Regex("^[A-Za-z0-9][A-Za-z0-9._/-]{0,79}$");

    /* JADX WARN: Code duplicated, block: B:43:0x00c8  */
    public static String a(String str, String str2) {
        Object failure;
        Object failure2;
        List listD0;
        Object objInvoke;
        String str3;
        str2.getClass();
        if (str == null || StringsKt.T(str)) {
            return Labels.Android.WEBVIEW;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = new URI(str).getPath();
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        String str4 = null;
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        String str5 = (String) failure;
        if (!StringsKt.T(str2) && str5 != null) {
            if (str5.equalsIgnoreCase(str2)) {
                return "review_cart";
            }
            if (kotlin.text.x.x(str5, StringsKt.x0(str2, IOUtils.DIR_SEPARATOR_UNIX) + RemoteSettings.FORWARD_SLASH_STRING, true)) {
                return "review_cart";
            }
        }
        try {
            String rawQuery = new URI(str).getRawQuery();
            if (rawQuery == null || (listD0 = StringsKt.d0(rawQuery, new char[]{'&'})) == null) {
                failure2 = null;
            } else {
                kotlin.sequences.u uVarL = kotlin.sequences.s.l(new kotlin.collections.w(listD0, 1), new in.swiggy.android.swiggylynx.plugin.cart.h(9));
                Iterator it = uVarL.f87531a.iterator();
                do {
                    if (!it.hasNext()) {
                        objInvoke = null;
                        break;
                    }
                    objInvoke = uVarL.b.invoke(it.next());
                } while (!Intrinsics.e((String) ((Pair) objInvoke).f87263a, "screen_name"));
                Pair pair = (Pair) objInvoke;
                if (pair == null || (str3 = (String) pair.b) == null) {
                    failure2 = null;
                } else {
                    failure2 = URLDecoder.decode(str3, StandardCharsets.UTF_8.name());
                }
            }
        } catch (Throwable th2) {
            kotlin.k kVar3 = Result.b;
            failure2 = new Result.Failure(th2);
        }
        kotlin.k kVar4 = Result.b;
        if (failure2 instanceof Result.Failure) {
            failure2 = null;
        }
        String str6 = (String) failure2;
        if (str6 == null) {
            return Labels.Android.WEBVIEW;
        }
        if (str6.length() <= 80 && f66024a.f(str6)) {
            str4 = str6;
        }
        return str4 != null ? str4 : Labels.Android.WEBVIEW;
    }
}
