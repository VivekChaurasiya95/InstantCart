package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.menucommons.intefaces.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77471a = 0;
    public final RestaurantEntity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f77472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f77473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f77474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f77475f;

    public d(e eVar) {
        this.b = eVar.z;
        this.f77472c = eVar.f77488l;
        this.f77473d = eVar.u;
        this.f77474e = eVar.p;
        this.f77475f = eVar.q;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final void A0(Map map) {
        switch (this.f77471a) {
            case 0:
                this.f77475f = map;
                break;
            case 1:
                this.f77475f = map;
                break;
            case 2:
                this.f77475f = map;
                break;
            default:
                this.f77475f = map;
                break;
        }
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final void B3(Map map) {
        switch (this.f77471a) {
            case 0:
                this.f77474e = map;
                break;
            case 1:
                this.f77474e = map;
                break;
            case 2:
                this.f77474e = map;
                break;
            default:
                this.f77474e = map;
                break;
        }
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.interfaces.k I() {
        switch (this.f77471a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f77472c;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Map f0() {
        switch (this.f77471a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f77475f;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final RestaurantEntity g1() {
        switch (this.f77471a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.b;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Map j2() {
        switch (this.f77471a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f77474e;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.handlers.a v3() {
        switch (this.f77471a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f77473d;
    }

    public d(q0 q0Var) {
        this.b = q0Var.u;
        this.f77472c = q0Var.f77567i;
        this.f77473d = q0Var.q;
        this.f77474e = q0Var.f77571m;
        this.f77475f = q0Var.n;
    }

    public d(u uVar) {
        this.b = uVar.C;
        this.f77472c = uVar.f77588l;
        this.f77473d = uVar.w;
        this.f77474e = uVar.o;
        this.f77475f = uVar.p;
    }

    public d(k0 k0Var) {
        this.b = k0Var.B;
        this.f77472c = k0Var.f77530k;
        this.f77473d = k0Var.v;
        this.f77474e = k0Var.n;
        this.f77475f = k0Var.o;
    }
}
