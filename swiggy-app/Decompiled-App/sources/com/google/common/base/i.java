package com.google.common.base;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f22912a = Charset.forName("US-ASCII");
    public static final Charset b = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f22913c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f22914d;

    static {
        Charset.forName("UTF-16BE");
        Charset.forName("UTF-16LE");
        f22914d = Charset.forName("UTF-16");
    }
}
