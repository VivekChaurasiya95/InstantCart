package in.swiggy.dls.componentkit.searchbar.hint;

import android.os.Handler;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchQueryHintLayout f82031a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f82032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Handler f82033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f82034e;

    public g(SearchQueryHintLayout searchQueryHintLayout, List list, long j2, Handler handler, long j3) {
        this.f82031a = searchQueryHintLayout;
        this.b = list;
        this.f82032c = j2;
        this.f82033d = handler;
        this.f82034e = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SearchQueryHintLayout searchQueryHintLayout = this.f82031a;
        if (searchQueryHintLayout.f82005e) {
            return;
        }
        List list = this.b;
        String str = (String) list.get(searchQueryHintLayout.f82003c.f82024a % list.size());
        searchQueryHintLayout.m(true);
        d dVar = searchQueryHintLayout.f82003c;
        DlsTextView dlsTextView = dVar.f82025c;
        DlsTextView dlsTextView2 = dVar.f82026d;
        androidx.compose.material.b bVar = new androidx.compose.material.b(searchQueryHintLayout, this.f82032c, str, this.b, this.f82033d, this, this.f82034e);
        if (dlsTextView == null || dlsTextView2 == null) {
            return;
        }
        bVar.invoke(dlsTextView, dlsTextView2);
    }
}
