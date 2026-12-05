package in.swiggy.android.menu.header;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ObservableLong;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends in.swiggy.android.mvvm.aarch.a {
    public final f A;
    public final f B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f55864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.menu.impl.a f55865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f55866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f55867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f55868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f55869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f55870j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f55871k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f55872l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f55873m;
    public final ObservableField n;
    public final ObservableBoolean o;
    public final ObservableLong p;
    public final ObservableLong q;
    public final ObservableField r;
    public final ObservableInt s;
    public final ObservableBoolean t;
    public HashMap u;
    public in.swiggy.android.mvvm.services.k v;
    public in.swiggy.android.analytics.interfaces.a w;
    public final Lazy x;
    public String y;
    public final ObservableBoolean z;

    public g(in.swiggy.android.menupage.viewmodel.i iVar, in.swiggy.android.menu.impl.a aVar) {
        iVar.getClass();
        this.f55864d = iVar;
        this.f55865e = aVar;
        this.f55866f = new ObservableBoolean(false);
        this.f55867g = new ObservableBoolean(false);
        this.f55868h = new ObservableField();
        this.f55869i = new ObservableField();
        this.f55870j = new ObservableField();
        this.f55871k = new ObservableBoolean(false);
        this.f55872l = new ObservableField(Float.valueOf(1.0f));
        this.f55873m = new ObservableField();
        this.n = new ObservableField();
        this.o = new ObservableBoolean(false);
        this.p = new ObservableLong();
        this.q = new ObservableLong();
        this.r = new ObservableField(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.s = new ObservableInt();
        int i2 = 1;
        this.t = new ObservableBoolean(true);
        this.x = LazyKt.lazy(new a(this, i2));
        this.z = new ObservableBoolean(false);
        this.A = new f(this, 0);
        this.B = new f(this, i2);
    }
}
