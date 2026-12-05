package in.swiggy.android.view.filtergroup;

/* JADX INFO: loaded from: classes7.dex */
public class j extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.filterchip.dropdown.k f68237a;
    public final String b;

    public j(in.swiggy.android.dls.filterchip.dropdown.k kVar, String str) {
        str.getClass();
        this.f68237a = kVar;
        this.b = str;
    }

    @Override // in.swiggy.android.view.filtergroup.r
    public String b() {
        return this.b;
    }

    public final String d() {
        com.facebook.appevents.codeless.i iVar = this.f68237a.f45062a;
        if (iVar instanceof in.swiggy.android.dls.filterchip.dropdown.g) {
            return ((in.swiggy.android.dls.filterchip.dropdown.g) iVar).f45059d;
        }
        if (iVar instanceof in.swiggy.android.dls.filterchip.dropdown.h) {
            return b();
        }
        androidx.work.impl.model.p.j();
        return null;
    }
}
