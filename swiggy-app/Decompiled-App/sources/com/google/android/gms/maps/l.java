package com.google.android.gms.maps;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.t;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements in.swiggy.android.commonsui.ui.fragment.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f21193a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f21194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f21195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f21196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f21197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f21198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f21199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f21200i;

    public l(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.repositories.interfaces.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.apputils.configurablerating.b bVar2, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.apputils.usecase.d dVar) {
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        iVar.getClass();
        jVar.getClass();
        this.f21193a = cVar;
        this.b = kVar;
        this.f21194c = bVar;
        this.f21195d = sharedPreferences;
        this.f21196e = bVar2;
        this.f21197f = iFeatureFlags;
        this.f21198g = iVar;
        this.f21199h = jVar;
        this.f21200i = dVar;
    }

    public static void b(MapView mapView) {
        com.google.android.gms.common.c cVar = com.google.android.gms.common.c.f20694d;
        Context context = mapView.getContext();
        int iC = cVar.c(context, com.google.android.gms.common.d.f20695a);
        String strC = t.c(context, iC);
        String strE = t.e(context, iC);
        LinearLayout linearLayout = new LinearLayout(mapView.getContext());
        int i2 = 1;
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        mapView.addView(linearLayout);
        TextView textView = new TextView(mapView.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strC);
        linearLayout.addView(textView);
        Intent intentB = cVar.b(context, iC, null);
        if (intentB != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strE);
            linearLayout.addView(button);
            button.setOnClickListener(new com.afollestad.materialdialogs.internal.button.a(i2, context, intentB));
        }
    }

    public in.swiggy.android.widget.rig.compose.kit.e a(String str) {
        return new in.swiggy.android.widget.rig.compose.kit.e(str, new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) this.f21199h, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b((in.swiggy.android.commonsui.utils.dls.i) this.f21198g, null, null, 3)), null);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        in.swiggy.android.mvvm.services.g gVar = (in.swiggy.android.mvvm.services.g) this.f21193a;
        gVar.Z("click-max-cart-reached", (String) this.b, false);
        MenuItem menuItem = (MenuItem) this.f21194c;
        Restaurant restaurant = (Restaurant) this.f21195d;
        MenuComboItem menuComboItem = (MenuComboItem) this.f21196e;
        e0 e0Var = (e0) this.f21197f;
        ThemeType themeType = (ThemeType) this.f21198g;
        MroCartEntry mroCartEntry = (MroCartEntry) this.f21199h;
        gVar.r = false;
        in.swiggy.android.constants.f.f39056d.clear();
        gVar.f57933i.clearFoodCart(new CartServiceProviderContext(mroCartEntry.getContext().getRestaurantId(), mroCartEntry.getContext().getScope()));
        gVar.f57932h.b();
        if (menuItem != null) {
            gVar.S(menuItem, restaurant, MenuItem.NON_VEG, themeType, e0Var);
        } else if (menuComboItem != null) {
            gVar.d(menuComboItem, restaurant, MenuItem.NON_VEG);
        }
    }

    public void d(int i2) {
        while (!((LinkedList) this.f21194c).isEmpty() && ((com.google.android.gms.dynamic.g) ((LinkedList) this.f21194c).getLast()).a() >= i2) {
            ((LinkedList) this.f21194c).removeLast();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        in.swiggy.android.mvvm.services.g gVar = (in.swiggy.android.mvvm.services.g) this.f21193a;
        gVar.Z("click-max-cart-reached", (String) this.f21200i, false);
        gVar.r = false;
    }

    public void f(Bundle bundle, com.google.android.gms.dynamic.g gVar) {
        if (((io.ktor.client.plugins.api.c) this.f21193a) != null) {
            gVar.b();
            return;
        }
        if (((LinkedList) this.f21194c) == null) {
            this.f21194c = new LinkedList();
        }
        ((LinkedList) this.f21194c).add(gVar);
        if (bundle != null) {
            Bundle bundle2 = (Bundle) this.b;
            if (bundle2 == null) {
                this.b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        this.f21196e = (com.google.android.gms.dynamic.d) this.f21195d;
        if (((io.ktor.client.plugins.api.c) this.f21193a) == null) {
            try {
                Context context = (Context) this.f21198g;
                h.b(context);
                com.google.android.gms.maps.internal.e eVarK = androidx.camera.core.impl.utils.executor.i.m0(context).k(new com.google.android.gms.dynamic.b(context), (GoogleMapOptions) this.f21199h);
                if (eVarK == null) {
                    return;
                }
                ((com.google.android.gms.dynamic.d) this.f21196e).m(new io.ktor.client.plugins.api.c((MapView) this.f21197f, eVarK));
                ArrayList arrayList = (ArrayList) this.f21200i;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((io.ktor.client.plugins.api.c) this.f21193a).Q((i) it.next());
                }
                arrayList.clear();
            } catch (RemoteException e2) {
                com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            } catch (GooglePlayServicesNotAvailableException unused) {
            }
        }
    }

    public l(MapView mapView, Context context, GoogleMapOptions googleMapOptions) {
        this.f21195d = new com.google.android.gms.dynamic.d(this, 0);
        this.f21200i = new ArrayList();
        this.f21197f = mapView;
        this.f21198g = context;
        this.f21199h = googleMapOptions;
    }

    public l(in.swiggy.android.mvvm.services.g gVar, String str, MenuItem menuItem, Restaurant restaurant, MenuComboItem menuComboItem, e0 e0Var, ThemeType themeType, MroCartEntry mroCartEntry, String str2) {
        this.f21193a = gVar;
        this.b = str;
        this.f21194c = menuItem;
        this.f21195d = restaurant;
        this.f21196e = menuComboItem;
        this.f21197f = e0Var;
        this.f21198g = themeType;
        this.f21199h = mroCartEntry;
        this.f21200i = str2;
    }
}
