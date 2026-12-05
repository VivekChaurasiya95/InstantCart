package in.swiggy.android.view.overscroll.horizontal;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.network.f;
import in.swiggy.android.view.overscroll.base.c;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements View.OnTouchListener {
    public final com.google.net.cronet.okhttptransport.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f68285c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f68288f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f68295m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.view.overscroll.base.b f68284a = new in.swiggy.android.view.overscroll.base.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.perfkit.perfprofiling.network.a f68289g = new in.swiggy.android.perfkit.perfprofiling.network.a(25);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.perfkit.perfprofiling.network.a f68290h = new in.swiggy.android.perfkit.perfprofiling.network.a(26);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f68291i = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f68292j = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f68293k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f68294l = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.view.overscroll.base.a f68287e = new in.swiggy.android.view.overscroll.base.a(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.robinhood.ticker.c f68286d = new com.robinhood.ticker.c(this);

    public a(com.google.net.cronet.okhttptransport.b bVar) {
        this.b = bVar;
        f fVar = new f(this);
        this.f68285c = fVar;
        this.f68288f = fVar;
        RecyclerView recyclerView = (RecyclerView) bVar.f23455a;
        recyclerView.setOnTouchListener(this);
        recyclerView.setOverScrollMode(2);
    }

    public final b a() {
        return new b();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                return this.f68288f.h(motionEvent);
            }
            if (action != 3) {
                return false;
            }
        }
        return this.f68288f.c();
    }
}
