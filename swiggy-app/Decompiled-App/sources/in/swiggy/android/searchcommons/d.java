package in.swiggy.android.searchcommons;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f63487a;
    public final /* synthetic */ Runnable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f63488c;

    public /* synthetic */ d(boolean z, Runnable runnable, View view) {
        this.f63487a = z;
        this.b = runnable;
        this.f63488c = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f63487a) {
            return true;
        }
        this.b.run();
        this.f63488c.setOnTouchListener(null);
        return false;
    }
}
