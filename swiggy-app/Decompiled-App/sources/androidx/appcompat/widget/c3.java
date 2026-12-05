package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes3.dex */
public final class c3 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.view.menu.a f644a;
    public final /* synthetic */ d3 b;

    public c3(d3 d3Var) {
        this.b = d3Var;
        Context context = d3Var.f659a.getContext();
        CharSequence charSequence = d3Var.f665h;
        androidx.appcompat.view.menu.a aVar = new androidx.appcompat.view.menu.a();
        aVar.f423e = 4096;
        aVar.f425g = 4096;
        aVar.f430l = null;
        aVar.f431m = null;
        aVar.n = false;
        aVar.o = false;
        aVar.p = 16;
        aVar.f427i = context;
        aVar.f420a = charSequence;
        this.f644a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d3 d3Var = this.b;
        Window.Callback callback = d3Var.f668k;
        if (callback == null || !d3Var.f669l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f644a);
    }
}
