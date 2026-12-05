package in.swiggy.android.commonapp.prefetch;

import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31372a;

    public a(long j2) {
        this.f31372a = j2;
    }

    public final in.swiggy.android.commonsui.model.a a(int[] iArr) {
        char c2;
        long j2 = this.f31372a / FileUtils.ONE_MB;
        if (j2 >= 6000) {
            c2 = 0;
        } else {
            c2 = j2 >= 3000 ? (char) 1 : (char) 2;
        }
        return new in.swiggy.android.commonsui.model.a(0, iArr[c2]);
    }
}
