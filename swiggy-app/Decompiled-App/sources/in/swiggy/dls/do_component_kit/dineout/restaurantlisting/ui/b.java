package in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.composer.common.m;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AutoScrollRecyclerView f82807a;
    public final ExoPlayerCustomVideoView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f82808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f82809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f82810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f82811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableField f82812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f82813h;

    public b(AutoScrollRecyclerView autoScrollRecyclerView, ExoPlayerCustomVideoView exoPlayerCustomVideoView, AppCompatImageView appCompatImageView) {
        this.f82807a = autoScrollRecyclerView;
        this.b = exoPlayerCustomVideoView;
        this.f82808c = appCompatImageView;
    }

    public final void a() {
        ObservableField observableField;
        m mVar = this.f82811f;
        if (mVar != null && (observableField = this.f82812g) != null) {
            observableField.y3(mVar);
        }
        this.f82811f = null;
        this.f82812g = null;
    }

    public final void b() {
        ObservableBoolean observableBoolean;
        m mVar = this.f82809d;
        if (mVar != null && (observableBoolean = this.f82810e) != null) {
            observableBoolean.y3(mVar);
        }
        this.f82809d = null;
        this.f82810e = null;
    }
}
