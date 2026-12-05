package androidx.core.app;

import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f9633a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JobIntentService f9634c;

    public m(JobIntentService jobIntentService, Intent intent, int i2) {
        this.f9634c = jobIntentService;
        this.f9633a = intent;
        this.b = i2;
    }

    @Override // androidx.core.app.n
    public final void a() {
        this.f9634c.stopSelf(this.b);
    }

    @Override // androidx.core.app.n
    public final Intent getIntent() {
        return this.f9633a;
    }
}
