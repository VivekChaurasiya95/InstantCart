package com.github.chrisbanes.photoview;

import android.content.Context;
import android.widget.OverScroller;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import com.google.android.play.core.splitinstall.p;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16498a = 2;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f16500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f16501e;

    public m(n nVar, Context context) {
        this.f16501e = nVar;
        this.f16500d = new OverScroller(context);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f16498a;
        Object obj = this.f16501e;
        Object obj2 = this.f16500d;
        switch (i2) {
            case 0:
                n nVar = (n) obj;
                OverScroller overScroller = (OverScroller) obj2;
                if (!overScroller.isFinished() && overScroller.computeScrollOffset()) {
                    int currX = overScroller.getCurrX();
                    int currY = overScroller.getCurrY();
                    nVar.f16513m.postTranslate(this.b - currX, this.f16499c - currY);
                    nVar.a();
                    this.b = currX;
                    this.f16499c = currY;
                    nVar.f16508h.postOnAnimation(this);
                }
                break;
            case 1:
                com.google.android.play.core.splitinstall.b bVar = (com.google.android.play.core.splitinstall.b) obj2;
                ((p) obj).c(new com.google.android.play.core.splitinstall.b(bVar.f22762a, this.b, this.f16499c, bVar.f22764d, bVar.f22765e, bVar.f22766f, bVar.f22767g, bVar.f22768h, bVar.f22769i));
                break;
            default:
                in.swiggy.android.discovery.viewmodels.e eVar = (in.swiggy.android.discovery.viewmodels.e) obj2;
                ObservableInt observableInt = eVar.U1;
                int i3 = this.b;
                observableInt.f(i3);
                ObservableInt observableInt2 = eVar.V1;
                int i4 = this.f16499c;
                observableInt2.f(i4);
                d1 layoutManager = ((RecyclerView) obj).getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.t1(i3, i4);
                }
                break;
        }
    }

    public m(p pVar, com.google.android.play.core.splitinstall.b bVar, int i2, int i3) {
        this.f16501e = pVar;
        this.f16500d = bVar;
        this.b = i2;
        this.f16499c = i3;
    }

    public m(int i2, int i3, RecyclerView recyclerView, in.swiggy.android.discovery.viewmodels.e eVar) {
        this.f16500d = eVar;
        this.b = i2;
        this.f16499c = i3;
        this.f16501e = recyclerView;
    }
}
