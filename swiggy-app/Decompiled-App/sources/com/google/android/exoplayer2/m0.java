package com.google.android.exoplayer2;

import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f17897a = new HashSet();
    public static String b = "goog.exo.core";

    public static synchronized void a(String str) {
        if (f17897a.add(str)) {
            String str2 = b;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 2 + str.length());
            sb.append(str2);
            sb.append(", ");
            sb.append(str);
            b = sb.toString();
        }
    }
}
