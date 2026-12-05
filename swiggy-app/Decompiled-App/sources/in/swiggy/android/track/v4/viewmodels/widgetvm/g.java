package in.swiggy.android.track.v4.viewmodels.widgetvm;

import androidx.databinding.ObservableField;
import in.swiggy.android.track.v4.data.mapwidget.model.MapOverlayCalloutStyle;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67697a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f67698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.track.v4.data.mapwidget.model.b f67699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f67700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f67701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f67702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f67703h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f67704i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f67705j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f67706k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f67707l;

    public g(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        cVar.getClass();
        kVar.getClass();
        this.f67697a = cVar;
        this.b = kVar;
        this.f67698c = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
        Boolean bool = Boolean.FALSE;
        this.f67700e = new ObservableField(bool);
        this.f67701f = new ObservableField(new in.swiggy.android.dls.span.e());
        this.f67702g = new ObservableField("");
        this.f67703h = new ObservableField(bool);
        this.f67704i = new ObservableField(new f(null, cVar, kVar));
        this.f67705j = new ObservableField(new f(null, cVar, kVar));
        this.f67706k = new ObservableField(new f(null, cVar, kVar));
        this.f67707l = new ObservableField(MapOverlayCalloutStyle.NO_CALLOUT_STYLE);
    }
}
