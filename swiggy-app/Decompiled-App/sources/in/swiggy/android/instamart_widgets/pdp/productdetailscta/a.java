package in.swiggy.android.instamart_widgets.pdp.productdetailscta;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.instamart_widgets.g;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f54827a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f54828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f54829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f54830e = new ObservableBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f54831f = new ObservableBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f54832g = new ObservableBoolean(true);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f54833h = new ObservableBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f54834i = new ObservableField(IconColor.SPECIAL_PRIMARY);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f54835j = new ObservableInt();

    public a(Function2 function2, boolean z, boolean z2, Function2 function3) {
        this.f54827a = function2;
        this.b = z;
        this.f54828c = z2;
        this.f54829d = function3;
    }

    public final void a() {
        this.f54832g.f(false);
    }

    public final void b() {
        this.f54832g.f(true);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        boolean z = this.b;
        ObservableInt observableInt = this.f54835j;
        if (!z) {
            observableInt.f(g.pdp_loader_blue);
        } else {
            this.f54834i.f(IconColor.COLOR_PRIMARY);
            observableInt.f(g.pdp_loader);
        }
    }
}
