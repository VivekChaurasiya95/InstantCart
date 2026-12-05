package rx.android.schedulers;

import android.os.Handler;
import android.os.Looper;
import rx.h;
import rx.i;
import rx.internal.schedulers.j;
import rx.internal.util.RxThreadFactory;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends i {
    public final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f90971c;

    public d(Looper looper) {
        this.f90971c = new Handler(looper);
    }

    @Override // rx.i
    public final h a() {
        int i2 = this.b;
        Object obj = this.f90971c;
        switch (i2) {
            case 0:
                return new b((Handler) obj);
            default:
                return new j((RxThreadFactory) obj);
        }
    }

    public d(RxThreadFactory rxThreadFactory) {
        this.f90971c = rxThreadFactory;
    }
}
