package in.swiggy.android.dochatbot.viewmodels;

import android.content.Context;
import androidx.compose.ui.graphics.v0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45666a;
    public final /* synthetic */ RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f45667c;

    public /* synthetic */ m(RecyclerView recyclerView, int i2, int i3) {
        this.f45666a = i3;
        this.b = recyclerView;
        this.f45667c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayoutManager linearLayoutManager;
        int i2 = this.f45666a;
        int i3 = this.f45667c;
        RecyclerView recyclerView = this.b;
        switch (i2) {
            case 0:
                try {
                    d1 layoutManager = recyclerView.getLayoutManager();
                    linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (i3 < (linearLayoutManager != null ? linearLayoutManager.Q() : 0) && linearLayoutManager != null) {
                        Context context = recyclerView.getContext();
                        context.getClass();
                        in.swiggy.android.dochatbot.utils.a aVar = new in.swiggy.android.dochatbot.utils.a(context);
                        aVar.f11538a = i3;
                        linearLayoutManager.O0(aVar);
                        in.swiggy.android.commons.utils.w.h("SmoothScroll", "Started smooth scroll to position: " + i3);
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                try {
                    d1 layoutManager2 = recyclerView.getLayoutManager();
                    linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                    if (i3 < (linearLayoutManager != null ? linearLayoutManager.Q() : 0) && linearLayoutManager != null) {
                        linearLayoutManager.t1(i3, 0);
                        break;
                    }
                } catch (Exception unused2) {
                    return;
                }
                break;
            case 2:
                v0.a(recyclerView, i3);
                break;
            case 3:
                recyclerView.y0(i3);
                break;
            default:
                d1 layoutManager3 = recyclerView.getLayoutManager();
                linearLayoutManager = layoutManager3 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager3 : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.t1(i3, 0);
                }
                break;
        }
    }
}
