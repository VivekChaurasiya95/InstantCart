package in.swiggy.android.network.waf;

import android.os.SystemClock;
import com.amazonaws.waf.mobilesdk.publicmodel.SDKError;
import com.amazonaws.waf.mobilesdk.token.WAFTokenRefreshObserver;

/* JADX INFO: loaded from: classes.dex */
public final class f implements WAFTokenRefreshObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f60303a;
    public volatile long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f60304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f60305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f60306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f60307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f60308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f60309h;

    public f(e eVar) {
        eVar.getClass();
        this.f60303a = eVar;
        this.b = SystemClock.uptimeMillis();
        this.f60304c = -1L;
        this.f60305d = -1L;
        this.f60306e = -1L;
        this.f60307f = -1L;
        this.f60308g = -1L;
        this.f60309h = -1L;
    }

    public final long a() {
        return SystemClock.uptimeMillis() - this.b;
    }

    public final long b(long j2) {
        if (j2 < 0) {
            return -1L;
        }
        return j2 - this.f60304c;
    }

    @Override // com.amazonaws.waf.mobilesdk.token.WAFTokenRefreshObserver
    public final synchronized void onChallengeAcquired(long j2) {
        this.f60307f = a();
    }

    @Override // com.amazonaws.waf.mobilesdk.token.WAFTokenRefreshObserver
    public final synchronized void onChallengeSolved(long j2) {
        this.f60308g = a();
    }

    @Override // com.amazonaws.waf.mobilesdk.token.WAFTokenRefreshObserver
    public final synchronized void onChallengeVerified(long j2) {
        this.f60309h = a();
    }

    @Override // com.amazonaws.waf.mobilesdk.token.WAFTokenRefreshObserver
    public final synchronized void onRefreshEnd(long j2) {
        this.f60305d = a();
    }

    @Override // com.amazonaws.waf.mobilesdk.token.WAFTokenRefreshObserver
    public final synchronized void onRefreshFailed(long j2, SDKError sDKError) {
        String string;
        try {
            this.f60306e = a();
            boolean z = sDKError != null;
            if (sDKError == null || (string = sDKError.toString()) == null) {
                string = "";
            }
            if (z) {
                this.f60303a.a("onRefreshFailed", string, "");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.amazonaws.waf.mobilesdk.token.WAFTokenRefreshObserver
    public final synchronized void onRefreshStart(long j2) {
        this.f60304c = a();
        this.f60305d = -1L;
        this.f60306e = -1L;
        this.f60307f = -1L;
        this.f60308g = -1L;
        this.f60309h = -1L;
    }
}
