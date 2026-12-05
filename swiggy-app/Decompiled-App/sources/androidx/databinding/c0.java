package androidx.databinding;

import android.view.View;
import android.view.ViewStub;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements ViewStub.OnInflateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.b f10117a;

    public c0(androidx.compose.runtime.internal.b bVar) {
        this.f10117a = bVar;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        androidx.compose.runtime.internal.b bVar = this.f10117a;
        bVar.f6553c = view;
        bVar.b = h.f10124a.b(((z) bVar.f6555e).f10147j, view, viewStub.getLayoutResource());
        bVar.f6552a = null;
        ViewStub.OnInflateListener onInflateListener = (ViewStub.OnInflateListener) bVar.f6554d;
        if (onInflateListener != null) {
            onInflateListener.onInflate(viewStub, view);
            bVar.f6554d = null;
        }
        ((z) bVar.f6555e).t();
        ((z) bVar.f6555e).g();
    }
}
