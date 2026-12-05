package androidx.emoji2.text;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends in.swiggy.android.discovery.viewmodels.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.discovery.viewmodels.l f10581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f10582d;

    public k(in.swiggy.android.discovery.viewmodels.l lVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f10581c = lVar;
        this.f10582d = threadPoolExecutor;
    }

    @Override // in.swiggy.android.discovery.viewmodels.l
    public final void C(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f10582d;
        try {
            this.f10581c.C(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // in.swiggy.android.discovery.viewmodels.l
    public final void D(androidx.appcompat.view.f fVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f10582d;
        try {
            this.f10581c.D(fVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
