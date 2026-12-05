package in.swiggy.android.discovery.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.icon.IconColor;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f43279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f43280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f43281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f43282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f43283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f43284i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f43285j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f43286k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f43287l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f43288m;
    public final ObservableBoolean n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final MutableLiveData r;
    public String s;
    public final in.swiggy.android.dataencryption.c t;

    public o(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z) {
        aVar.getClass();
        kVar.getClass();
        cVar.getClass();
        this.f43279d = aVar;
        this.f43280e = kVar;
        this.f43281f = cVar;
        this.f43282g = z;
        this.f43283h = "";
        this.f43284i = new ObservableField("");
        this.f43285j = new ObservableBoolean(false);
        this.f43286k = new ObservableField("");
        this.f43287l = new ObservableBoolean(false);
        this.f43288m = new ObservableField(IconColor.TEXT_COLOR_HIGH_EMPHASIS);
        this.n = new ObservableBoolean(true);
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.o = mutableLiveData;
        this.p = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.q = mutableLiveData2;
        this.r = mutableLiveData2;
        this.s = in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.REORDER_XP_KEY;
        this.t = new in.swiggy.android.dataencryption.c(this, 11);
    }

    public final void R3(boolean z) {
        this.f43288m.f(z ? IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : IconColor.TEXT_COLOR_HIGH_EMPHASIS);
    }

    public final void S3(in.swiggy.android.mndutils.model.g gVar) {
        gVar.getClass();
        this.f43284i.f(gVar.f57199a);
        String str = gVar.b;
        this.f43285j.f(!StringsKt.T(str));
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_20dp;
        in.swiggy.android.mvvm.services.k kVar = this.f43280e;
        this.f43286k.f(in.swiggy.android.commons.utils.contextservice.c.i(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp), kVar.n(i2), 224, this.f43281f, null, str, false, false));
    }
}
