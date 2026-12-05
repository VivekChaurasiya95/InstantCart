package in.swiggy.android.discovery.pageviewmodels;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f42222a;
    public final /* synthetic */ in.swiggy.android.discovery.viewmodels.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f42223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f42224d;

    public h0(int i2, int i3, RecyclerView recyclerView, in.swiggy.android.discovery.viewmodels.e eVar) {
        this.f42222a = recyclerView;
        this.b = eVar;
        this.f42223c = i2;
        this.f42224d = i3;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        view.removeOnLayoutChangeListener(this);
        int i10 = this.f42223c;
        int i11 = this.f42224d;
        RecyclerView recyclerView = this.f42222a;
        recyclerView.post(new com.github.chrisbanes.photoview.m(i10, i11, recyclerView, this.b));
    }
}
