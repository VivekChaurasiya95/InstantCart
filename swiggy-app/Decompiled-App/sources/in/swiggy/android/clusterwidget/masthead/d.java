package in.swiggy.android.clusterwidget.masthead;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f31244a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f31249g;

    public d(in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        this.f31244a = cVar;
        this.f31246d = true;
    }

    public final int a() {
        if (!this.b) {
            return 0;
        }
        if (!this.f31245c) {
            return b();
        }
        Integer numValueOf = Integer.valueOf(this.f31248f);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : com.google.android.play.core.appupdate.b.Q(20.0f, ((in.swiggy.android.commons.utils.contextservice.b) this.f31244a).f31949a);
    }

    public final int b() {
        if (!this.b) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(this.f31247e);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : com.google.android.play.core.appupdate.b.Q(20.0f, ((in.swiggy.android.commons.utils.contextservice.b) this.f31244a).f31949a);
    }

    public final boolean c() {
        return this.b && this.f31245c;
    }
}
