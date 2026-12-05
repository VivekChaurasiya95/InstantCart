package in.swiggy.android.splashcommon.viewmodels.location.base;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModel;
import in.swiggy.android.commons.utils.AppType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f64603a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.splashcommon.models.a f64604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppType f64605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f64606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f64607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f64608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f64609h;

    public c(boolean z, float f2, in.swiggy.android.splashcommon.models.a aVar, AppType appType, Function0 function0) {
        aVar.getClass();
        appType.getClass();
        this.f64603a = z;
        this.b = f2;
        this.f64604c = aVar;
        this.f64605d = appType;
        this.f64606e = function0;
        Lazy lazy = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(21));
        this.f64607f = lazy;
        this.f64608g = new ObservableBoolean(!((Boolean) lazy.getF87262a()).booleanValue());
        this.f64609h = new ObservableBoolean(((Boolean) lazy.getF87262a()).booleanValue());
    }

    public final ObservableBoolean J3() {
        return this.f64608g;
    }
}
