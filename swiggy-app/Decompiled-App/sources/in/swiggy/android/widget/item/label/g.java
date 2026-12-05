package in.swiggy.android.widget.item.label;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends in.swiggy.android.listingkit.widgets.d implements in.swiggy.android.widget.item.label.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WidgetVariant f74495a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f74497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f74498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f74499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f74500g;

    public g(LabelEntity labelEntity, WidgetVariant widgetVariant, k kVar) {
        String string;
        kVar.getClass();
        this.f74495a = widgetVariant;
        this.b = kVar;
        this.f74496c = labelEntity.getData().getPreString();
        String postString = labelEntity.getData().getPostString();
        this.f74497d = (postString == null || (string = StringsKt.u0(postString).toString()) == null) ? "" : string;
        this.f74498e = new ObservableInt();
        this.f74499f = new ObservableInt();
        this.f74500g = new ObservableBoolean(true);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        WidgetVariant widgetVariant = this.f74495a;
        int i2 = widgetVariant == null ? -1 : f.f74494a[widgetVariant.ordinal()];
        k kVar = this.b;
        int iN = (i2 == 1 || i2 == 2) ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        this.f74498e.f(iN);
        this.f74499f.f(iN);
    }
}
