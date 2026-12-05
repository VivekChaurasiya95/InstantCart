package androidx.appcompat.view.menu;

import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f510a;

    public w(x xVar) {
        this.f510a = xVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f510a.c();
    }
}
