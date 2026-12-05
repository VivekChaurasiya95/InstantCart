package in.swiggy.android.instamart_widgets.pdp.content;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f54758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.menuitem.rating.c f54759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f54760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextStyleV2 f54761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f54762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f54763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f54764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f54765k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f54766l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f54767m;
    public final ObservableInt n;
    public boolean o;

    public c(in.swiggy.android.instamart_widgets_kit.pdp.content.c cVar, Function0 function0, boolean z, in.swiggy.dls.componentkit.menuitem.rating.c cVar2, boolean z2, TextStyleV2 textStyleV2) {
        this.f54758d = function0;
        this.f54759e = cVar2;
        this.f54760f = z2;
        this.f54761g = textStyleV2 == null ? TextStyleV2.BODY3_NEUTRAL_REGULAR : textStyleV2;
        this.f54762h = new ObservableField(cVar.f55046a);
        this.f54763i = new ObservableBoolean(false);
        this.f54764j = new ObservableBoolean(z);
        this.f54765k = new ObservableBoolean(z2);
        this.f54766l = new ObservableInt(0);
        this.f54767m = (z2 || cVar2 == null) ? 0 : cVar2.b;
        this.n = new ObservableInt(0);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.dls.componentkit.menuitem.rating.c cVar = this.f54759e;
        if (cVar != null) {
            this.f54766l.f(cVar.f81134a);
            this.n.f(cVar.f81136d);
        }
    }
}
