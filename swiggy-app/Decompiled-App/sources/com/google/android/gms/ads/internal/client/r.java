package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.internal.ads.zzbic;
import com.google.android.gms.internal.ads.zzbti;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.ktor.http.Url;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements in.swiggy.android.commonsui.ui.fragment.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20122a = 0;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f20123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f20124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f20125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f20126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f20127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f20128h;

    public r(Url url, io.ktor.http.r rVar, io.ktor.http.o oVar, io.ktor.http.content.c cVar, kotlinx.coroutines.g1 g1Var, io.ktor.util.e eVar) {
        Object objKeySet;
        rVar.getClass();
        g1Var.getClass();
        eVar.getClass();
        this.b = url;
        this.f20123c = rVar;
        this.f20124d = oVar;
        this.f20125e = cVar;
        this.f20126f = g1Var;
        this.f20127g = eVar;
        Map map = (Map) eVar.d(io.ktor.client.engine.e.f85842a);
        this.f20128h = (map == null || (objKeySet = map.keySet()) == null) ? EmptySet.f87282a : objKeySet;
    }

    public static void d(Context context, String str) {
        Bundle bundleG = androidx.appcompat.widget.a1.g("action", "no_ads_fallback", "flow", str);
        u uVar = u.f20132e;
        com.google.android.gms.ads.internal.util.client.c cVar = uVar.f20133a;
        String str2 = uVar.f20134c.f20212a;
        cVar.getClass();
        com.google.android.gms.ads.internal.util.client.c.h(context, str2, bundleG);
    }

    public Object a() {
        Map map = (Map) ((io.ktor.util.e) this.f20127g).d(io.ktor.client.engine.e.f85842a);
        if (map != null) {
            return map.get(io.ktor.client.plugins.e0.f86007a);
        }
        return null;
    }

    public void b(MutableLiveData mutableLiveData) {
        mutableLiveData.getClass();
        mutableLiveData.observe((MenuItemDetailsBottomSheetV4Fragment) this.f20123c, new in.swiggy.android.commons.utils.m(new in.swiggy.android.dinersone.ui.scenes.a(this, 17)));
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        in.swiggy.android.foodcartcommons.services.b bVar = (in.swiggy.android.foodcartcommons.services.b) this.f20128h;
        MenuItem menuItem = (MenuItem) this.b;
        Restaurant restaurant = (Restaurant) this.f20123c;
        MenuComboItem menuComboItem = (MenuComboItem) this.f20124d;
        String str = (String) this.f20125e;
        in.swiggy.android.commons.utils.e0 e0Var = (in.swiggy.android.commons.utils.e0) this.f20126f;
        List list = (List) this.f20127g;
        bVar.f51321m = false;
        in.swiggy.android.constants.f.f39056d.clear();
        in.swiggy.android.instamart_widgets.di.b.q(bVar.f51316h, list);
        bVar.f51315g.b();
        if (menuItem != null) {
            bVar.A(menuItem, restaurant, str, e0Var);
        } else if (menuComboItem != null) {
            bVar.d(menuComboItem, restaurant, str);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        ((in.swiggy.android.foodcartcommons.services.b) this.f20128h).f51321m = false;
    }

    public String toString() {
        switch (this.f20122a) {
            case 4:
                return "HttpRequestData(url=" + ((Url) this.b) + ", method=" + ((io.ktor.http.r) this.f20123c) + ')';
            default:
                return super.toString();
        }
    }

    public r(MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment, MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment2, in.swiggy.android.commonsFeature.interfaces.a aVar, in.swiggy.android.dish.impl.c cVar, in.swiggy.android.menupage.menuclickservice.a aVar2, String str, Function0 function0) {
        aVar2.getClass();
        str.getClass();
        this.b = menuItemDetailsBottomSheetV4Fragment;
        this.f20123c = menuItemDetailsBottomSheetV4Fragment2;
        this.f20124d = aVar;
        this.f20125e = cVar;
        this.f20126f = aVar2;
        this.f20127g = str;
        this.f20128h = function0;
    }

    public r(in.swiggy.android.mxn.feature.floatingwidget.a aVar, kotlinx.coroutines.d0 d0Var, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.instamartcommons.fragments.b bVar, in.swiggy.android.mxn.feature.floatingwidget.capping.a aVar2, in.swiggy.android.web.intentChooser.a aVar3) {
        aVar.getClass();
        d0Var.getClass();
        jVar.getClass();
        iVar.getClass();
        this.b = aVar;
        this.f20123c = d0Var;
        this.f20124d = jVar;
        this.f20125e = iVar;
        this.f20126f = bVar;
        this.f20127g = aVar2;
        this.f20128h = aVar3;
    }

    public r(q2 q2Var, f2 f2Var, f2 f2Var2, zzbic zzbicVar, zzbti zzbtiVar, f2 f2Var3) {
        this.b = q2Var;
        this.f20123c = f2Var;
        this.f20124d = f2Var2;
        this.f20125e = zzbicVar;
        this.f20126f = zzbtiVar;
        this.f20128h = f2Var3;
    }

    public r(in.swiggy.android.foodcartcommons.services.b bVar, MenuItem menuItem, Restaurant restaurant, MenuComboItem menuComboItem, String str, in.swiggy.android.commons.utils.e0 e0Var, List list) {
        this.f20128h = bVar;
        this.b = menuItem;
        this.f20123c = restaurant;
        this.f20124d = menuComboItem;
        this.f20125e = str;
        this.f20126f = e0Var;
        this.f20127g = list;
    }
}
