package in.swiggy.android.dodineoutwidgets.viewmodels.footer;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f46777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f46778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f46779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f46780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f46781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f46782i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f46783j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f46784k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f46785l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f46786m;
    public CTA n;
    public CtaListEntity o;
    public HashMap p;
    public final ObservableField q;

    public e(k kVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.accounts.fragmentservices.impl.e eVar) {
        kVar.getClass();
        aVar.getClass();
        kVar2.getClass();
        this.f46777d = kVar;
        this.f46778e = aVar;
        this.f46779f = kVar2;
        this.f46780g = eVar;
        this.f46781h = new MutableLiveData();
        this.f46782i = LazyKt.lazy(new c(this, 0));
        this.f46783j = new ObservableBoolean(false);
        this.f46784k = "";
        this.f46785l = "";
        this.q = new ObservableField();
    }
}
