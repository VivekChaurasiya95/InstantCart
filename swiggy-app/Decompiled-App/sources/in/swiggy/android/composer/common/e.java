package in.swiggy.android.composer.common;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f37657a = Pattern.compile("^#(([A-F0-9]{2}){3,4}|[A-F0-9]{3}|[A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$");

    public static boolean a(CharSequence charSequence) {
        charSequence.getClass();
        Pattern pattern = f37657a;
        Matcher matcher = pattern != null ? pattern.matcher(charSequence) : null;
        if (matcher != null) {
            return matcher.matches();
        }
        return false;
    }
}
