package org.npci.upi.security.pinactivitycomponent;

/* JADX INFO: loaded from: classes8.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f90801a;
    String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f90802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f90803d;

    public y(String str, String str2, String str3) {
        this.f90802c = str;
        this.b = str2;
        this.f90803d = str3;
    }

    public int a() {
        return this.f90801a;
    }

    public String b() {
        return this.f90802c;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.f90803d;
    }

    public y() {
    }

    public void a(int i2) {
        this.f90801a = i2;
    }

    public void b(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.f90803d = str;
    }

    public void a(String str) {
        this.f90802c = str;
    }
}
