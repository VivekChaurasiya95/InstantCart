package com.facebook.internal;

import com.facebook.LoggingBehavior;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.moengage.pushbase.a f16328d = new com.moengage.pushbase.a(20);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f16329e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LoggingBehavior f16330a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public StringBuilder f16331c;

    public r(LoggingBehavior loggingBehavior) {
        loggingBehavior.getClass();
        this.f16330a = loggingBehavior;
        com.facebook.appevents.cloudbridge.c.P("Request", "tag");
        this.b = "FacebookSDK.Request";
        this.f16331c = new StringBuilder();
    }

    public final void a() {
        com.facebook.k.g(this.f16330a);
    }
}
