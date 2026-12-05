package com.google.android.exoplayer2.ui;

import android.text.Html;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f19483a = Pattern.compile("(&#13;)?&#10;");

    public static String a(CharSequence charSequence) {
        return f19483a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }
}
