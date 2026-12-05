package in.swiggy.android.feature.progressivebanner;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.t;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.listingkit.widgets.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f49877a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f49878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f49879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f49880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f49881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f49882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.processors.a f49883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f49884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f49885j;

    public d(k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.listingkit.interfaces.k kVar2, SharedPreferences sharedPreferences, in.swiggy.android.cappingsdk.b bVar, io.reactivex.internal.disposables.a aVar2, io.reactivex.processors.a aVar3, MutableLiveData mutableLiveData) {
        kVar.getClass();
        aVar.getClass();
        cVar.getClass();
        kVar2.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        mutableLiveData.getClass();
        this.f49877a = kVar;
        this.b = aVar;
        this.f49878c = cVar;
        this.f49879d = kVar2;
        this.f49880e = sharedPreferences;
        this.f49881f = bVar;
        this.f49882g = aVar2;
        this.f49883h = aVar3;
        this.f49884i = mutableLiveData;
        this.f49885j = LazyKt.lazy(new in.swiggy.android.feature.landing.service.a(this, 7));
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final in.swiggy.android.listingkit.widgets.d a(int i2, String str, ListingCardEntity listingCardEntity, HashMap map, Function0 function0, HashMap map2, BusinessLine businessLine) {
        str.getClass();
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.progressivebanner.e)) {
            return null;
        }
        return new g((in.swiggy.android.tejas.feature.home.model.progressivebanner.e) listingCardEntity, str, i2, this.f49877a, this.f49878c, this.f49879d, (in.swiggy.android.tejas.feature.home.model.progressivebanner.d) this.f49885j.getF87262a(), this.b, this.f49881f, this.f49882g, this.f49883h, this.f49884i);
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final int b() {
        return t.widget_pb_entrypoint;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final Class c() {
        return g.class;
    }
}
