package in.swiggy.android.feature.dineoutShell;

import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static String a(String str) {
        str.getClass();
        return StringsKt.K(str, "swiggy://home", false) ? "swiggydiners://home" : new Regex("^dineout://", RegexOption.IGNORE_CASE).h(str, "swiggydiners://");
    }
}
