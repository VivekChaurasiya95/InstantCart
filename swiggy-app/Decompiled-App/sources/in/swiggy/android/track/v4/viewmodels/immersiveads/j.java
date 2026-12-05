package in.swiggy.android.track.v4.viewmodels.immersiveads;

import androidx.databinding.ObservableField;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackDisplayState;
import kotlin.collections.builders.MapBuilder;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67564a;
    public final in.swiggy.android.track.v4.repository.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f67565c;

    public j(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.track.v4.repository.e eVar, String str) {
        aVar.getClass();
        eVar.getClass();
        str.getClass();
        this.f67564a = aVar;
        this.b = eVar;
        this.f67565c = str;
    }

    public final void a(boolean z, boolean z2) {
        if (z) {
            MapBuilder mapBuilder = new MapBuilder();
            mapBuilder.put("current_map_expanded", String.valueOf(z2));
            MapBuilder mapBuilderB = mapBuilder.b();
            this.f67564a.a(this.f67564a.s(this.f67565c, "immersive-ads-auto-switch-complete", this.b.f66964a, 9999, "-", mapBuilderB));
        }
    }

    public final void b(TrackDisplayState trackDisplayState, boolean z, boolean z2, long j2, in.swiggy.android.track.v4.data.immersiveads.model.a aVar, boolean z3, ObservableField observableField, d0 d0Var) {
        aVar.getClass();
        observableField.getClass();
        d0Var.getClass();
        n.w(d0Var, in.swiggy.android.commons.utils.f.b().R0(), null, new TrackImmersiveAdsHelper$logImmersiveAdsVisibilityCall$1(this, observableField, trackDisplayState, z, z2, j2, aVar, z3, null), 2);
    }
}
