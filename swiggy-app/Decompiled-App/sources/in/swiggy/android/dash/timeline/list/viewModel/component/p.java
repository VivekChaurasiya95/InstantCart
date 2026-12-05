package in.swiggy.android.dash.timeline.list.viewModel.component;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.Destination;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends z {
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f41090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f41091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f41092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f41093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f41094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f41095h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(TimelineState timelineState) {
        super("source-destination-info");
        timelineState.getClass();
        this.b = new ObservableField();
        this.f41090c = new ObservableField();
        this.f41091d = new ObservableInt(8);
        this.f41092e = new ObservableInt(8);
        this.f41093f = new ObservableBoolean(false);
        this.f41094g = new ObservableField();
        this.f41095h = new ObservableField();
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        return (!"Location".equals(this.f41090c.b)) & (!"Location".equals(this.b.b));
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        timelineState.getClass();
        Destination destinationZ = com.google.android.play.core.splitinstall.o.z(timelineState, 0);
        Destination destinationZ2 = com.google.android.play.core.splitinstall.o.z(timelineState, 1);
        this.b.f(com.google.android.play.core.splitinstall.o.G(destinationZ));
        this.f41090c.f(com.google.android.play.core.splitinstall.o.G(destinationZ2));
        String tag = destinationZ != null ? destinationZ.getTag() : null;
        ObservableInt observableInt = this.f41091d;
        if (tag != null) {
            observableInt.f(0);
            this.f41094g.f(destinationZ.getTag());
        } else {
            observableInt.f(8);
        }
        String tag2 = destinationZ2 != null ? destinationZ2.getTag() : null;
        ObservableBoolean observableBoolean = this.f41093f;
        ObservableInt observableInt2 = this.f41092e;
        if (tag2 == null) {
            observableInt2.f(8);
            observableBoolean.f(false);
        } else {
            this.f41095h.f(destinationZ2.getTag());
            observableInt2.f(0);
            observableBoolean.f(true);
        }
    }
}
