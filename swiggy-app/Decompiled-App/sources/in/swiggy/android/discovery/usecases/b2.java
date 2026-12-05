package in.swiggy.android.discovery.usecases;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;

/* JADX INFO: loaded from: classes6.dex */
public final class b2 extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f42783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f42784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f42785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f42786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f42787h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f42788i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f42789j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f42790k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f42791l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f42792m;
    public final ObservableInt n;
    public final ObservableField o;
    public boolean p;

    public b2(boolean z, MediatorLiveData mediatorLiveData, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.interfaces.a aVar2, boolean z2) {
        mediatorLiveData.getClass();
        aVar.getClass();
        sharedPreferences.getClass();
        this.f42783d = z;
        this.f42784e = mediatorLiveData;
        this.f42785f = iFeatureFlags;
        this.f42786g = aVar;
        this.f42787h = sharedPreferences;
        this.f42788i = aVar2;
        this.f42789j = z2;
        this.f42790k = new ObservableBoolean(false);
        this.f42791l = new ObservableBoolean(false);
        this.f42792m = new ObservableInt(0);
        this.n = new ObservableInt(-16777216);
        this.o = new ObservableField(-16777216);
    }

    public final void R3() {
        this.f42792m.f(0);
        this.n.f(-16777216);
        this.o.f(-16777216);
    }

    public final void S3() {
        boolean zY = in.swiggy.android.widget.rxcards.viewmodels.rig.o.Y(this.f42785f, this.f42786g, this.f42783d);
        ObservableBoolean observableBoolean = this.f42790k;
        if (zY) {
            observableBoolean.f(true);
        } else {
            observableBoolean.f(false);
        }
    }
}
