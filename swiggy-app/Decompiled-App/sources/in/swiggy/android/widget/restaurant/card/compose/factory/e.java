package in.swiggy.android.widget.restaurant.card.compose.factory;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76860a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f76861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f76862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.restaurant.commons.services.i f76863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.apputils.usecase.d f76864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.reactivex.disposables.a f76865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f76866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f76867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.reactivex.processors.c f76868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f76869k;

    public e(in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.widget.restaurant.commons.services.i iVar, in.swiggy.android.apputils.usecase.d dVar, io.reactivex.disposables.a aVar3, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, io.reactivex.processors.c cVar2) {
        aVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        aVar2.getClass();
        iVar.getClass();
        cVar.getClass();
        kVar.getClass();
        cVar2.getClass();
        this.f76860a = aVar;
        this.b = sharedPreferences;
        this.f76861c = iFeatureFlags;
        this.f76862d = aVar2;
        this.f76863e = iVar;
        this.f76864f = dVar;
        this.f76865g = aVar3;
        this.f76866h = cVar;
        this.f76867i = kVar;
        this.f76868j = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (Intrinsics.e(this.f76860a, eVar.f76860a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f76861c, eVar.f76861c) && Intrinsics.e(this.f76862d, eVar.f76862d) && Intrinsics.e(this.f76863e, eVar.f76863e) && this.f76864f == eVar.f76864f && this.f76865g == eVar.f76865g && Intrinsics.e(this.f76866h, eVar.f76866h) && Intrinsics.e(this.f76867i, eVar.f76867i) && Intrinsics.e(this.f76868j, eVar.f76868j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f76868j.hashCode() + ((this.f76867i.hashCode() + ((this.f76866h.hashCode() + ((this.f76865g.hashCode() + ((this.f76864f.hashCode() + ((this.f76863e.hashCode() + ((this.f76862d.hashCode() + ((this.f76861c.hashCode() + ((this.b.hashCode() + (this.f76860a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RestaurantCardComposeDependencies(eventHandler=" + this.f76860a + ", sharedPreferences=" + this.b + ", featureFlags=" + this.f76861c + ", user=" + this.f76862d + ", saveRestaurantService=" + this.f76863e + ", offerVisibilityMismatchAlertUseCase=" + this.f76864f + ", disposableContainer=" + this.f76865g + ", contextService=" + this.f76866h + ", resourcesService=" + this.f76867i + ", hideRestoSubmitFeedback=" + this.f76868j + ")";
    }
}
