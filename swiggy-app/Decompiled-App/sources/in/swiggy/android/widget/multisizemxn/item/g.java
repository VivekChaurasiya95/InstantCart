package in.swiggy.android.widget.multisizemxn.item;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieProperties;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.android.widget.instamart.item.component.l0;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.listingkit.interfaces.f, in.swiggy.android.listingkit.interfaces.d {
    public final Lazy A;
    public long B;
    public boolean C;
    public final in.swiggy.android.dogallery.ui.gallery.tab.a D;
    public final j0 E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.staggeredgrid.g f75930a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f75931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f75932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mndutils.h f75933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mndutils.n f75934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AnalyticsData f75936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l f75937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f75938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l f75939k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f75940l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f75941m;
    public final String n;
    public final e o;
    public final ObservableBoolean p;
    public final int q;
    public final int r;
    public final Lazy s;
    public final String t;
    public final ObservableBoolean u;
    public final String v;
    public final String w;
    public final int x;
    public final int y;
    public final in.swiggy.android.widget.instamart.item.component.carousel.b z;

    public g(in.swiggy.android.tejas.feature.home.model.staggeredgrid.g gVar, int i2, int i3, in.swiggy.android.mvvm.services.k kVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.mndutils.h hVar, in.swiggy.android.mndutils.n nVar, in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData, l lVar, k kVar2, l lVar2) {
        RemoteLottieProperties remoteLottieProperties;
        RemoteLottieProperties remoteLottieProperties2;
        AccessibilityData accessibility;
        AccessibilityData accessibility2;
        String lottieUrl;
        RemoteLottieEntity remoteLottieEntityD;
        Handler handler = new Handler(Looper.getMainLooper());
        kVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        bVar2.getClass();
        hVar.getClass();
        nVar.getClass();
        aVar.getClass();
        this.f75930a = gVar;
        this.b = kVar;
        this.f75931c = sharedPreferences;
        this.f75932d = bVar;
        this.f75933e = hVar;
        this.f75934f = nVar;
        this.f75935g = aVar;
        this.f75936h = analyticsData;
        this.f75937i = lVar;
        this.f75938j = kVar2;
        this.f75939k = lVar2;
        this.f75940l = handler;
        this.n = "SGExpiryLottieViewModel";
        this.o = new e(this, 0);
        this.p = new ObservableBoolean(false);
        this.q = i2;
        this.r = i3;
        this.s = LazyKt.lazy(new l0(18));
        RemoteLottieRepeatMode repeatMode = null;
        RemoteLottieItem data = (gVar == null || (remoteLottieEntityD = gVar.d()) == null) ? null : remoteLottieEntityD.getData();
        this.t = (data == null || (lottieUrl = data.getLottieUrl()) == null) ? "" : lottieUrl;
        int repeatCount = 1;
        this.u = new ObservableBoolean(true);
        this.v = (data == null || (accessibility2 = data.getAccessibility()) == null) ? null : accessibility2.getAltText();
        this.w = (data == null || (accessibility = data.getAccessibility()) == null) ? null : accessibility.getAltTextCta();
        if (data != null && (remoteLottieProperties2 = data.getRemoteLottieProperties()) != null) {
            repeatMode = remoteLottieProperties2.getRepeatMode();
        }
        this.x = (repeatMode == null ? -1 : f.f75929a[repeatMode.ordinal()]) != 1 ? 1 : 2;
        if (data != null && (remoteLottieProperties = data.getRemoteLottieProperties()) != null) {
            repeatCount = remoteLottieProperties.getRepeatCount();
        }
        this.y = repeatCount;
        this.z = new in.swiggy.android.widget.instamart.item.component.carousel.b(this, 3);
        this.A = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 7));
        this.B = (gVar != null ? gVar.c() : 0L) * 1000;
        this.D = new in.swiggy.android.dogallery.ui.gallery.tab.a(this, 22);
        this.E = new j0(this, 12);
    }

    @Override // in.swiggy.android.listingkit.interfaces.f
    public final void a(boolean z) {
        if (this.f75930a != null) {
            this.u.f(z);
            if (z) {
                return;
            }
            this.f75933e.f57131c = true;
            this.f75940l.removeCallbacksAndMessages(null);
            this.f75941m = true;
            this.p.f(false);
            this.f75939k.invoke(100);
            this.f75937i.invoke(in.swiggy.android.widget.multisizemxn.rvaction.a.f75992a);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        this.f75938j.invoke();
    }
}
