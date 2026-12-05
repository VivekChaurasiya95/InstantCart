package in.swiggy.android.smart_filters;

import android.animation.ValueAnimator;
import android.app.Application;
import androidx.camera.view.l;
import androidx.concurrent.futures.q;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.feature.listing.facets.model.m;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class i {
    public static boolean z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f64453a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Application f64454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f64455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f64456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f64457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f64458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f64459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f64460i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f64461j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f64462k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.nux.login.b f64463l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f64464m;
    public final in.swiggy.android.imOverlay.ui.b n;
    public final ObservableBoolean o;
    public final ObservableBoolean p;
    public final ObservableFloat q;
    public ValueAnimator r;
    public boolean s;
    public final ObservableBoolean t;
    public m u;
    public u1 v;
    public int w;
    public int x;
    public int y;

    public i(in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commons.utils.contextservice.c cVar, Application application, q qVar, in.swiggy.android.cappingsdk.b bVar, g gVar, IFeatureFlags iFeatureFlags) {
        jVar.getClass();
        cVar.getClass();
        application.getClass();
        bVar.getClass();
        gVar.getClass();
        iFeatureFlags.getClass();
        this.f64453a = jVar;
        this.b = cVar;
        this.f64454c = application;
        this.f64455d = qVar;
        this.f64456e = bVar;
        this.f64457f = gVar;
        this.f64458g = iFeatureFlags;
        this.f64459h = new ObservableBoolean(false);
        this.f64460i = new ObservableField();
        this.f64461j = new ObservableInt(0);
        this.f64462k = new ObservableInt(0);
        int i2 = 22;
        this.f64463l = new in.swiggy.android.nux.login.b(this, i2);
        this.f64464m = new ObservableBoolean(false);
        this.n = new in.swiggy.android.imOverlay.ui.b(this, i2);
        this.o = new ObservableBoolean(false);
        this.p = new ObservableBoolean(false);
        this.q = new ObservableFloat(1.0f);
        this.t = new ObservableBoolean(false);
    }

    public final void a() {
        String str;
        String requestId;
        RequestContextMetadata contextMetadata;
        if (this.t.b) {
            if (this.s && (str = (String) this.f64460i.b) != null) {
                g gVar = this.f64457f;
                gVar.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar = gVar.f64449e;
                if (bVar == null || (contextMetadata = bVar.getContextMetadata()) == null || (requestId = contextMetadata.getRequestId()) == null) {
                    requestId = "";
                }
                linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId);
                gVar.c().d(gVar.c().i(gVar.f64448d, "click-pmm-dismissal", "", null, str, linkedHashMap));
            }
            this.f64464m.f(false);
            this.o.f(true);
            this.f64459h.f(false);
            this.p.f(false);
            ValueAnimator valueAnimator = this.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.r = null;
            this.q.f(1.0f);
            this.s = false;
        }
    }

    public final ObservableBoolean b() {
        return this.t;
    }

    public final in.swiggy.android.imOverlay.ui.b c() {
        return this.n;
    }

    public final ObservableFloat d() {
        return this.q;
    }

    public final ObservableInt e() {
        return this.f64461j;
    }

    public final ObservableField f() {
        return this.f64460i;
    }

    public final ObservableInt g() {
        return this.f64462k;
    }

    public final ObservableBoolean h() {
        return this.o;
    }

    public final ObservableBoolean i() {
        return this.f64464m;
    }

    public final ObservableBoolean j() {
        return this.f64459h;
    }

    public final ObservableBoolean k() {
        return this.p;
    }

    public final void l(int i2, boolean z2) {
        m mVar;
        RequestContextMetadata contextMetadata;
        String requestId;
        FrequencyCapping frequencyCapping;
        if (z || !z2 || (mVar = this.u) == null) {
            return;
        }
        GridImageItem gridImageItemA = mVar.a();
        String imageId = gridImageItemA != null ? gridImageItemA.getImageId() : null;
        if (imageId == null || imageId.length() == 0 || mVar.c() <= 0 || i2 < mVar.c()) {
            return;
        }
        final int i3 = 1;
        this.f64459h.f(true);
        this.f64464m.f(true);
        z = true;
        this.s = true;
        final int i4 = 0;
        this.t.f(false);
        com.bumptech.glide.f.n(150L, new Function0(this) { // from class: in.swiggy.android.smart_filters.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                i iVar = this.b;
                switch (i5) {
                    case 0:
                        if (iVar.f64459h.b) {
                            iVar.p.f(true);
                            ValueAnimator valueAnimator = iVar.r;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            iVar.r = null;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(iVar.q.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            valueAnimatorOfFloat.setDuration(100L);
                            valueAnimatorOfFloat.addUpdateListener(new l(iVar, 21));
                            valueAnimatorOfFloat.start();
                            iVar.r = valueAnimatorOfFloat;
                        }
                        break;
                    default:
                        iVar.t.f(true);
                        break;
                }
                return Unit.f87273a;
            }
        });
        com.bumptech.glide.f.n(com.facebook.appevents.j.U(Long.parseLong("1000"), this.f64458g.getValue("android_smart_filter_pmm_protection_duration_ms")), new Function0(this) { // from class: in.swiggy.android.smart_filters.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i3;
                i iVar = this.b;
                switch (i5) {
                    case 0:
                        if (iVar.f64459h.b) {
                            iVar.p.f(true);
                            ValueAnimator valueAnimator = iVar.r;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            iVar.r = null;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(iVar.q.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            valueAnimatorOfFloat.setDuration(100L);
                            valueAnimatorOfFloat.addUpdateListener(new l(iVar, 21));
                            valueAnimatorOfFloat.start();
                            iVar.r = valueAnimatorOfFloat;
                        }
                        break;
                    default:
                        iVar.t.f(true);
                        break;
                }
                return Unit.f87273a;
            }
        });
        GridImageItem gridImageItemA2 = mVar.a();
        String str = "";
        if (gridImageItemA2 != null && (frequencyCapping = gridImageItemA2.getFrequencyCapping()) != null && frequencyCapping.getCappingEnabled()) {
            String id = gridImageItemA2.getId();
            String entityType = gridImageItemA2.getEntityType();
            if (entityType == null) {
                entityType = "";
            }
            this.f64456e.c(CappingMode.VIEW, new in.swiggy.android.cappingsdk.a(id, entityType, new FrequencyCapping(true, frequencyCapping.getCappingMode()), false));
        }
        String str2 = (String) this.f64460i.b;
        if (str2 != null) {
            g gVar = this.f64457f;
            gVar.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar = gVar.f64449e;
            if (bVar != null && (contextMetadata = bVar.getContextMetadata()) != null && (requestId = contextMetadata.getRequestId()) != null) {
                str = requestId;
            }
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str);
            gVar.c().a(gVar.c().i(gVar.f64448d, "impression-pmm-takeover", "", null, str2, linkedHashMap));
        }
    }

    public final void m() {
        this.f64464m.f(false);
        this.t.f(false);
        this.o.f(false);
        this.p.f(false);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.r = null;
        this.q.f(1.0f);
        this.f64459h.f(false);
        this.s = false;
        this.w = 0;
        this.x = 0;
        this.y = 0;
    }
}
