package androidx.compose.ui.graphics;

import android.content.Context;
import android.view.View;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes.dex */
public final class f implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7097a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f7097a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f7097a) {
            case 0:
                h hVar = (h) this.b;
                Context context = view.getContext();
                if (!hVar.f7104d) {
                    context.getApplicationContext().registerComponentCallbacks(hVar.f7105e);
                    hVar.f7104d = true;
                }
                break;
            default:
                view.getClass();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i2 = this.f7097a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) obj;
                Context context = view.getContext();
                if (hVar.f7104d) {
                    context.getApplicationContext().unregisterComponentCallbacks(hVar.f7105e);
                    hVar.f7104d = false;
                }
                break;
            default:
                view.getClass();
                int[] iArr = DlsTextView.C;
                ((DlsTextView) obj).u();
                break;
        }
    }
}
