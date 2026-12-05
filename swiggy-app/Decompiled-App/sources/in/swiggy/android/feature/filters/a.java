package in.swiggy.android.feature.filters;

import android.content.Context;
import android.content.SharedPreferences;
import android.widget.FrameLayout;
import androidx.compose.runtime.s0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.android.material.datepicker.z;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.feature.search.facets.f;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48769a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f48771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f48772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f48773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f48774g;

    public /* synthetic */ a(FrameLayout frameLayout, in.swiggy.android.widget.commons.helpers.a aVar, String str, int i2, int i3, SharedPreferences sharedPreferences) {
        this.f48771d = frameLayout;
        this.f48772e = aVar;
        this.f48773f = str;
        this.b = i2;
        this.f48770c = i3;
        this.f48774g = sharedPreferences;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s0 s0Var;
        int i2 = this.f48769a;
        Object obj = this.f48774g;
        Object obj2 = this.f48773f;
        Object obj3 = this.f48772e;
        Object obj4 = this.f48771d;
        switch (i2) {
            case 0:
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) obj4;
                SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) obj3;
                b bVar = (b) obj2;
                int i3 = this.f48770c;
                f fVar = (f) obj;
                try {
                    int iY0 = linearLayoutManager.Y0();
                    int iC1 = linearLayoutManager.c1();
                    int i4 = this.b;
                    if (iY0 == -1 || iC1 == -1 || iY0 > i4 || i4 > iC1) {
                        Context context = swiggyCommonRecyclerView.getContext();
                        context.getClass();
                        z zVar = new z(context, 10);
                        zVar.f11538a = i4;
                        linearLayoutManager.O0(zVar);
                    } else {
                        swiggyCommonRecyclerView.p0(bVar);
                        swiggyCommonRecyclerView.setTag(i3, null);
                        if (fVar != null && (s0Var = fVar.N) != null) {
                            s0Var.invoke(in.swiggy.android.notificationkit.processors.b.p(swiggyCommonRecyclerView, i4));
                        }
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                in.swiggy.android.widget.commons.helpers.a aVar = (in.swiggy.android.widget.commons.helpers.a) obj3;
                String str = (String) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                Object tag = ((FrameLayout) obj4).getTag(n.add_item);
                StyledPlayerView styledPlayerView = tag instanceof StyledPlayerView ? (StyledPlayerView) tag : null;
                if (styledPlayerView != null) {
                    in.swiggy.android.dovoucher.di.a.z(aVar, str, styledPlayerView, this.b, this.f48770c, sharedPreferences);
                }
                break;
        }
    }

    public /* synthetic */ a(LinearLayoutManager linearLayoutManager, int i2, SwiggyCommonRecyclerView swiggyCommonRecyclerView, b bVar, int i3, f fVar) {
        this.f48771d = linearLayoutManager;
        this.b = i2;
        this.f48772e = swiggyCommonRecyclerView;
        this.f48773f = bVar;
        this.f48770c = i3;
        this.f48774g = fVar;
    }
}
