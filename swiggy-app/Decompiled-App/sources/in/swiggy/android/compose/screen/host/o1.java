package in.swiggy.android.compose.screen.host;

import android.graphics.drawable.ColorDrawable;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public final class o1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f35320a;
    public final /* synthetic */ ComposeHostActivity b;

    public o1(View view, ComposeHostActivity composeHostActivity) {
        this.f35320a = view;
        this.b = composeHostActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.getWindow().setBackgroundDrawable(new ColorDrawable(0));
    }
}
