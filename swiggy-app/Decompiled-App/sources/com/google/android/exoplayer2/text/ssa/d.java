package com.google.android.exoplayer2.text.ssa;

import android.graphics.PointF;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f19138a = Pattern.compile("\\{([^}]*)\\}");
    public static final Pattern b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f19139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f19140d;

    static {
        int i2 = x.f19759a;
        Locale locale = Locale.US;
        b = Pattern.compile(String.format(locale, "\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        f19139c = Pattern.compile(String.format(locale, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        f19140d = Pattern.compile("\\\\an(\\d+)");
    }

    public static PointF a(String str) {
        String strGroup;
        String strGroup2;
        Matcher matcher = b.matcher(str);
        Matcher matcher2 = f19139c.matcher(str);
        boolean zFind = matcher.find();
        boolean zFind2 = matcher2.find();
        if (zFind) {
            if (zFind2) {
                StringBuilder sb = new StringBuilder(str.length() + 82);
                sb.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                sb.append(str);
                sb.append("'");
                LogInstrumentation.i("SsaStyle.Overrides", sb.toString());
            }
            strGroup = matcher.group(1);
            strGroup2 = matcher.group(2);
        } else {
            if (!zFind2) {
                return null;
            }
            strGroup = matcher2.group(1);
            strGroup2 = matcher2.group(2);
        }
        strGroup.getClass();
        float f2 = Float.parseFloat(strGroup.trim());
        strGroup2.getClass();
        return new PointF(f2, Float.parseFloat(strGroup2.trim()));
    }
}
