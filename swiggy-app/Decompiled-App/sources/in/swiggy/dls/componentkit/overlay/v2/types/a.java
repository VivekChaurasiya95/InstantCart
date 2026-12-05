package in.swiggy.dls.componentkit.overlay.v2.types;

import android.content.res.Resources;
import in.swiggy.android.dls.h;
import in.swiggy.dls.componentkit.f;
import in.swiggy.dls.componentkit.overlay.j;
import in.swiggy.dls.componentkit.overlay.v2.d;
import in.swiggy.dls.componentkit.overlay.v2.e;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends e {
    public final /* synthetic */ int b;

    public /* synthetic */ a(int i2) {
        this.b = i2;
    }

    @Override // in.swiggy.dls.componentkit.overlay.v2.e
    public int a(Resources resources) {
        switch (this.b) {
            case 1:
                resources.getClass();
                return resources.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6);
            case 2:
            default:
                return super.a(resources);
            case 3:
                resources.getClass();
                return resources.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6);
        }
    }

    @Override // in.swiggy.dls.componentkit.overlay.v2.e
    public int b() {
        switch (this.b) {
            case 2:
                return 2;
            default:
                return super.b();
        }
    }

    @Override // in.swiggy.dls.componentkit.overlay.v2.e
    public final int c() {
        switch (this.b) {
            case 0:
                return f.dls_ck_ic_ad_medium;
            case 1:
                return f.dls_ck_ic_ad_small;
            case 2:
                return f.dls_ck_ic_ad_medium;
            default:
                return f.dls_ck_ic_ad_small;
        }
    }

    @Override // in.swiggy.dls.componentkit.overlay.v2.e
    public int d(Resources resources, j jVar, boolean z) {
        switch (this.b) {
            case 3:
                resources.getClass();
                jVar.getClass();
                return resources.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6);
            default:
                return super.d(resources, jVar, z);
        }
    }

    @Override // in.swiggy.dls.componentkit.overlay.v2.e
    public final int e() {
        switch (this.b) {
            case 0:
                return f.dls_ck_angular_regular;
            case 1:
                return f.dls_ck_angular_regular_small;
            case 2:
                return 0;
            default:
                return 0;
        }
    }

    @Override // in.swiggy.dls.componentkit.overlay.v2.e
    public final int f(d dVar) {
        int i2 = this.b;
        dVar.getClass();
        switch (i2) {
            case 0:
                return dVar.f81503h ? in.swiggy.dls.componentkit.e.dls_ck_overlay_medium_height : in.swiggy.dls.componentkit.e.dls_ck_overlay_medium_height;
            case 1:
                return in.swiggy.dls.componentkit.e.dls_ck_overlay_small_height;
            case 2:
                return dVar.f81503h ? in.swiggy.dls.componentkit.e.dls_ck_overlay_medium_height : in.swiggy.dls.componentkit.e.dls_ck_overlay_small_height;
            default:
                return dVar.f81503h ? in.swiggy.dls.componentkit.e.dls_ck_overlay_small_height : in.swiggy.dls.componentkit.e.dls_ck_overlay_small_height;
        }
    }

    @Override // in.swiggy.dls.componentkit.overlay.v2.e
    public int i(Resources resources, j jVar) {
        switch (this.b) {
            case 2:
                resources.getClass();
                jVar.getClass();
                return 0;
            default:
                return super.i(resources, jVar);
        }
    }

    @Override // in.swiggy.dls.componentkit.overlay.v2.e
    public final boolean k(d dVar) {
        int i2 = this.b;
        dVar.getClass();
        switch (i2) {
            case 0:
            case 1:
                return true;
            case 2:
                return dVar.f81502g;
            default:
                return dVar.f81502g;
        }
    }

    @Override // in.swiggy.dls.componentkit.overlay.v2.e
    public final int l() {
        switch (this.b) {
            case 0:
                return 0;
            case 1:
                return 0;
            case 2:
                return in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp;
            default:
                return in.swiggy.dls.componentkit.e.dls_ck_spacing_6;
        }
    }

    @Override // in.swiggy.dls.componentkit.overlay.v2.e
    public final int m() {
        switch (this.b) {
            case 0:
                return in.swiggy.dls.componentkit.e.dls_ck_spacing_10;
            case 1:
                return h.spacing_x_small;
            case 2:
                return in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp;
            default:
                return in.swiggy.dls.componentkit.e.dls_ck_spacing_6;
        }
    }
}
