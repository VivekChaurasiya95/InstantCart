package in.swiggy.android.utils;

import android.view.View;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f67985a;

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f67985a;
        view.performAccessibilityAction(64, null);
        view.sendAccessibilityEvent(4);
    }
}
