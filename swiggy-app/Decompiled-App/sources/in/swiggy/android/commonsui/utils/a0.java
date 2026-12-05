package in.swiggy.android.commonsui.utils;

import android.text.SpannableStringBuilder;
import in.swiggy.android.commonsui.view.fonts.Font;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f32549a = Pattern.compile("\\{\\{.*?\\}\\}");
    public static final Pattern b = Pattern.compile("\\[\\[.*?\\]\\]");

    public static SpannableStringBuilder a(String str, in.swiggy.android.commonsui.view.fonts.d dVar) {
        Font font = Font.Bold;
        str.getClass();
        dVar.getClass();
        font.getClass();
        Pattern pattern = f32549a;
        pattern.getClass();
        return c(str, pattern, dVar, font);
    }

    public static SpannableStringBuilder b(String str, in.swiggy.android.commonsui.view.fonts.d dVar, Font font) {
        dVar.getClass();
        font.getClass();
        Pattern pattern = b;
        pattern.getClass();
        return c(str, pattern, dVar, font);
    }

    public static SpannableStringBuilder c(String str, Pattern pattern, in.swiggy.android.commonsui.view.fonts.d dVar, Font font) {
        str.getClass();
        pattern.getClass();
        dVar.getClass();
        font.getClass();
        StringBuffer stringBuffer = new StringBuffer();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            stringBuffer.setLength(0);
            String strGroup = matcher.group();
            strGroup.getClass();
            String strSubstring = strGroup.substring(2, strGroup.length() - 2);
            matcher.appendReplacement(stringBuffer, strSubstring);
            spannableStringBuilder.append((CharSequence) stringBuffer.toString());
            spannableStringBuilder.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(font)), spannableStringBuilder.length() - strSubstring.length(), spannableStringBuilder.length(), 33);
        }
        stringBuffer.setLength(0);
        matcher.appendTail(stringBuffer);
        spannableStringBuilder.append((CharSequence) stringBuffer.toString());
        return spannableStringBuilder;
    }
}
