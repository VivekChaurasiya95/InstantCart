package in.swiggy.android.commonsFeature.floatingbubble;

import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsFeature.utils.FloatyOrderType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32060a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f32062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f32063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f32064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f32065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f32066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f32067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final FloatyOrderType f32068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f32069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f32070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f32071m;
    public final String n;
    public final long o;

    public b(a aVar) {
        this.f32060a = aVar.f32048a;
        this.b = aVar.b;
        this.f32061c = aVar.f32049c;
        this.f32062d = aVar.f32050d;
        if (aVar.f32051e == null) {
            Intrinsics.l(LogCategory.CONTEXT);
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f32052f;
        if (aVar2 == null) {
            Intrinsics.l("mEventHandler");
            throw null;
        }
        this.f32064f = aVar2;
        String str = aVar.f32053g;
        if (str == null) {
            Intrinsics.l("redirectionUrl");
            throw null;
        }
        this.f32065g = str;
        this.f32063e = aVar.f32054h;
        this.f32066h = aVar.f32055i;
        this.f32067i = aVar.f32056j;
        this.f32068j = aVar.f32057k;
        this.f32069k = aVar.f32058l;
        this.f32070l = aVar.f32059m;
        this.f32071m = aVar.n;
        this.n = aVar.o;
        this.o = aVar.p;
    }

    public final String a() {
        return this.f32061c;
    }

    public final String b() {
        return this.f32062d;
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.f32060a;
    }

    public final in.swiggy.android.analytics.interfaces.a e() {
        return this.f32064f;
    }

    public final String f() {
        return this.f32065g;
    }
}
