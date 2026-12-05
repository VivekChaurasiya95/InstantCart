package org.npci.upi.security.pinactivitycomponent;

/* JADX INFO: loaded from: classes8.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f90735a;
    private String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f90736c;

    public String a() {
        return this.f90735a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.f90736c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OtpSms{, sms='");
        sb.append(this.f90735a);
        sb.append("', otp='");
        sb.append(this.b);
        sb.append("', id='");
        return androidx.camera.camera2.internal.l.v(sb, this.f90736c, "'}");
    }

    public void a(String str) {
        this.f90735a = str;
    }

    public void b(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.f90736c = str;
    }
}
