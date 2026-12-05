package in.swiggy.android.crosspollination;

import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.accounts.components.ui.screen.c f39121a;
    public long b;

    public f(in.swiggy.android.accounts.components.ui.screen.c cVar) {
        this.f39121a = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        view.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = jCurrentTimeMillis - this.b < 1000;
        this.b = jCurrentTimeMillis;
        if (z) {
            return;
        }
        this.f39121a.onClick(view);
    }
}
