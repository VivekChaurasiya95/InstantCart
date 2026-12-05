package in.swiggy.android.searchlanding.pmm;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.feature.search.n;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mvvm.viewmodels.address.e;
import in.swiggy.android.searchlanding.x;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f63701a;
    public k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f63702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f63703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.cappingsdk.b f63704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a f63705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RemoteLottieEntity f63706g;
    public x n;
    public boolean o;
    public boolean p;
    public n q;
    public String r;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f63707h = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 23));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f63708i = new ObservableInt();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f63709j = new ObservableInt();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f63710k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f63711l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f63712m = new ObservableField("");
    public final e s = new e(this, 15);

    public final e a() {
        return this.s;
    }

    public final ObservableInt b() {
        return this.f63709j;
    }

    public final ObservableField c() {
        return this.f63712m;
    }

    public final Drawable d() {
        return (Drawable) this.f63707h.getF87262a();
    }

    public final RemoteLottieEntity e() {
        RemoteLottieEntity remoteLottieEntity = this.f63706g;
        if (remoteLottieEntity != null) {
            return remoteLottieEntity;
        }
        Intrinsics.l("remoteLottieEntity");
        throw null;
    }

    public final int f() {
        return this.f63711l;
    }

    public final int g() {
        return this.f63710k;
    }

    public final void h() {
        if (this.f63706g != null) {
            in.swiggy.android.cappingsdk.b bVar = this.f63704e;
            if (bVar == null) {
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            }
            CappingMode cappingMode = CappingMode.VIEW;
            String id = e().getData().getId();
            String entityType = e().getData().getEntityType();
            if (entityType == null) {
                entityType = "";
            }
            bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(id, entityType, e().getData().getFrequencyCapping(), false));
        }
    }
}
