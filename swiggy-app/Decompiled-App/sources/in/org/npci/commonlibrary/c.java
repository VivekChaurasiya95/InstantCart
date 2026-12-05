package in.org.npci.commonlibrary;

import com.payu.threeDS2.constants.LoggingConstants;

/* JADX INFO: loaded from: classes5.dex */
public class c extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27779a;
    private String b;

    public c(d dVar) {
        super(dVar.a());
        this.f27779a = dVar.b();
        this.b = dVar.a();
    }

    public int a() {
        return this.f27779a;
    }

    public String b() {
        return this.b;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return LoggingConstants.LOGGING_ERROR_KEY + this.f27779a + " : " + this.b;
    }

    public c() {
    }
}
