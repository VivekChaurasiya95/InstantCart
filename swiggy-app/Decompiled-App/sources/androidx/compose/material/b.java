package androidx.compose.material;

import android.os.Handler;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.searchbar.hint.SearchQueryHintLayout;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5446a = 0;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f5447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f5451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f5452h;

    public /* synthetic */ b(androidx.compose.runtime.internal.f fVar, androidx.compose.ui.q qVar, Function2 function2, Function2 function3, androidx.compose.ui.graphics.z0 z0Var, long j2, long j3, int i2) {
        this.f5448d = fVar;
        this.f5449e = qVar;
        this.f5450f = function2;
        this.f5451g = function3;
        this.f5452h = z0Var;
        this.b = j2;
        this.f5447c = j3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    /* JADX WARN: Code duplicated, block: B:16:0x0057  */
    /* JADX WARN: Code duplicated, block: B:17:0x005c  */
    /* JADX WARN: Code duplicated, block: B:20:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x00be  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x00c3  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        float dimensionPixelSize;
        long j2;
        float f2;
        int i2 = this.f5446a;
        Object obj3 = this.f5452h;
        Object obj4 = this.f5451g;
        Object obj5 = this.f5450f;
        Object obj6 = this.f5449e;
        Object obj7 = this.f5448d;
        final int i3 = 1;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                j.b((androidx.compose.runtime.internal.f) obj7, (androidx.compose.ui.q) obj6, (Function2) obj5, (Function2) obj4, (androidx.compose.ui.graphics.z0) obj3, this.b, this.f5447c, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                final SearchQueryHintLayout searchQueryHintLayout = (SearchQueryHintLayout) obj7;
                in.swiggy.dls.componentkit.searchbar.hint.d dVar = searchQueryHintLayout.f82003c;
                String str = (String) obj6;
                List list = (List) obj5;
                Handler handler = (Handler) obj4;
                in.swiggy.dls.componentkit.searchbar.hint.g gVar = (in.swiggy.dls.componentkit.searchbar.hint.g) obj3;
                final DlsTextView dlsTextView = (DlsTextView) obj;
                final DlsTextView dlsTextView2 = (DlsTextView) obj2;
                dlsTextView.getClass();
                dlsTextView2.getClass();
                if (this.b == 0) {
                    z = dVar.f82024a == 0;
                    float y = dlsTextView.getY();
                    if (z) {
                        dimensionPixelSize = 0.0f;
                    } else {
                        dimensionPixelSize = searchQueryHintLayout.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp);
                    }
                    if (z) {
                        j2 = 0;
                    } else {
                        j2 = 400;
                    }
                    dlsTextView.setAlpha(1.0f);
                    dlsTextView2.setText(str);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    dlsTextView2.setAlpha(f2);
                    dlsTextView2.setY(y + dimensionPixelSize);
                    final int i4 = 0;
                    dlsTextView.animate().setDuration(j2).alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(-dimensionPixelSize).withEndAction(new Runnable() { // from class: in.swiggy.dls.componentkit.searchbar.hint.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = i4;
                            DlsTextView dlsTextView3 = dlsTextView;
                            SearchQueryHintLayout searchQueryHintLayout2 = searchQueryHintLayout;
                            switch (i5) {
                                case 0:
                                    searchQueryHintLayout2.f82003c.f82026d = dlsTextView3;
                                    break;
                                default:
                                    searchQueryHintLayout2.f82003c.f82025c = dlsTextView3;
                                    break;
                            }
                        }
                    }).start();
                    dlsTextView2.animate().setDuration(j2).alpha(1.0f).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).withEndAction(new Runnable() { // from class: in.swiggy.dls.componentkit.searchbar.hint.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = i3;
                            DlsTextView dlsTextView3 = dlsTextView2;
                            SearchQueryHintLayout searchQueryHintLayout2 = searchQueryHintLayout;
                            switch (i5) {
                                case 0:
                                    searchQueryHintLayout2.f82003c.f82026d = dlsTextView3;
                                    break;
                                default:
                                    searchQueryHintLayout2.f82003c.f82025c = dlsTextView3;
                                    break;
                            }
                        }
                    }).start();
                    dVar.f82024a++;
                    if (list.size() == 1) {
                        if (handler != null) {
                            handler.postDelayed(gVar, this.f5447c);
                        }
                    }
                } else {
                    int i5 = SearchQueryHintLayout.f82001j;
                }
                float y2 = dlsTextView.getY();
                if (z) {
                    dimensionPixelSize = 0.0f;
                } else {
                    dimensionPixelSize = searchQueryHintLayout.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp);
                }
                if (z) {
                    j2 = 0;
                } else {
                    j2 = 400;
                }
                dlsTextView.setAlpha(1.0f);
                dlsTextView2.setText(str);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                dlsTextView2.setAlpha(f2);
                dlsTextView2.setY(y2 + dimensionPixelSize);
                final int i6 = 0;
                dlsTextView.animate().setDuration(j2).alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(-dimensionPixelSize).withEndAction(new Runnable() { // from class: in.swiggy.dls.componentkit.searchbar.hint.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i7 = i6;
                        DlsTextView dlsTextView3 = dlsTextView;
                        SearchQueryHintLayout searchQueryHintLayout2 = searchQueryHintLayout;
                        switch (i7) {
                            case 0:
                                searchQueryHintLayout2.f82003c.f82026d = dlsTextView3;
                                break;
                            default:
                                searchQueryHintLayout2.f82003c.f82025c = dlsTextView3;
                                break;
                        }
                    }
                }).start();
                dlsTextView2.animate().setDuration(j2).alpha(1.0f).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).withEndAction(new Runnable() { // from class: in.swiggy.dls.componentkit.searchbar.hint.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i7 = i3;
                        DlsTextView dlsTextView3 = dlsTextView2;
                        SearchQueryHintLayout searchQueryHintLayout2 = searchQueryHintLayout;
                        switch (i7) {
                            case 0:
                                searchQueryHintLayout2.f82003c.f82026d = dlsTextView3;
                                break;
                            default:
                                searchQueryHintLayout2.f82003c.f82025c = dlsTextView3;
                                break;
                        }
                    }
                }).start();
                dVar.f82024a++;
                if (list.size() == 1) {
                    if (handler != null) {
                        handler.postDelayed(gVar, this.f5447c);
                    }
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(SearchQueryHintLayout searchQueryHintLayout, long j2, String str, List list, Handler handler, in.swiggy.dls.componentkit.searchbar.hint.g gVar, long j3) {
        this.f5448d = searchQueryHintLayout;
        this.b = j2;
        this.f5449e = str;
        this.f5450f = list;
        this.f5451g = handler;
        this.f5452h = gVar;
        this.f5447c = j3;
    }
}
