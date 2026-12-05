package com.facebook;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16405a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f16406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16407d;

    public v(boolean z, String str) {
        this.f16405a = z;
        this.b = str;
    }

    public final boolean a() {
        Boolean bool = this.f16406c;
        return bool != null ? bool.booleanValue() : this.f16405a;
    }
}
