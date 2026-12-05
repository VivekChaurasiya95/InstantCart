package androidx.emoji2.viewsintegration;

import android.os.Handler;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends androidx.emoji2.text.g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f10617a;

    public h(EditText editText) {
        this.f10617a = new WeakReference(editText);
    }

    @Override // androidx.emoji2.text.g
    public final void b() {
        Handler handler;
        EditText editText = (EditText) this.f10617a.get();
        if (editText == null || (handler = editText.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        i.a((EditText) this.f10617a.get(), 1);
    }
}
