package in.swiggy.android.mvvm.services;

import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.commonsui.ui.fragment.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57912a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MenuItem f57913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Restaurant f57914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MenuComboItem f57915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f57916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ThemeType f57917g;

    public /* synthetic */ d(g gVar, MenuItem menuItem, Restaurant restaurant, MenuComboItem menuComboItem, e0 e0Var, ThemeType themeType, int i2) {
        this.f57912a = i2;
        this.b = gVar;
        this.f57913c = menuItem;
        this.f57914d = restaurant;
        this.f57915e = menuComboItem;
        this.f57916f = e0Var;
        this.f57917g = themeType;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public final void c() {
        switch (this.f57912a) {
            case 0:
                this.b.P(this.f57916f, this.f57917g, this.f57915e, this.f57913c, this.f57914d);
                return;
            default:
                g gVar = this.b;
                in.swiggy.grouporder.m mVar = gVar.v;
                if (mVar == null) {
                    Intrinsics.l("groupOrderingSessionHandler");
                    throw null;
                }
                mVar.c();
                gVar.P(this.f57916f, this.f57917g, this.f57915e, this.f57913c, this.f57914d);
                return;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public final void e() {
        int i2 = this.f57912a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                gVar.r = false;
                break;
            default:
                gVar.r = false;
                break;
        }
    }
}
