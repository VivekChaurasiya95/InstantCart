package in.swiggy.android.foodcart.activityservices.impl;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import androidx.databinding.ObservableField;
import androidx.work.impl.model.j;
import com.facebook.appevents.f;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.shape.i;
import com.google.android.material.shape.l;
import com.google.android.material.shape.o;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.deeplink.interfaces.e;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.menupage.d;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.util.HashMap;
import java.util.Optional;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f51124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Optional f51125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonapp.providers.b f51126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.foodcart.databinding.a f51127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BottomSheetBehavior f51128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.foodcart.viewmodels.b f51129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CartLynxFragment f51130k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Resources f51131l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ViewCartLynxActivity viewCartLynxActivity, c cVar, Optional optional, in.swiggy.android.commonapp.providers.b bVar) {
        super(viewCartLynxActivity);
        cVar.getClass();
        optional.getClass();
        bVar.getClass();
        this.f51124e = cVar;
        this.f51125f = optional;
        this.f51126g = bVar;
        this.f51131l = viewCartLynxActivity.getResources();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    public final void G(String str) {
        HashMap mapE;
        in.swiggy.android.menupage.navigator.b bVar;
        String scope;
        m mVar = (m) this.f12629a;
        ComponentCallbacks2 activity = mVar.getActivity();
        e eVar = activity instanceof e ? (e) activity : null;
        if (eVar == null || (scope = eVar.getScope()) == null) {
            mapE = null;
        } else {
            if (StringsKt.T(scope)) {
                scope = null;
            }
            if (scope != null) {
                mapE = p0.e(new Pair("extra_mro_cart_scope", scope));
            } else {
                mapE = null;
            }
        }
        Optional optional = this.f51125f;
        Optional optional2 = optional.isPresent() ? optional : null;
        if (optional2 == null || (bVar = (in.swiggy.android.menupage.navigator.b) optional2.get()) == null) {
            return;
        }
        Activity activity2 = mVar.getActivity();
        activity2.getClass();
        PostableMenuRequest postableMenuRequest = new PostableMenuRequest(null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554431);
        Object obj = bVar.f56473a.get();
        obj.getClass();
        d dVar = (d) obj;
        if (dVar.b(activity2, dVar.f(str, postableMenuRequest, "content-story", mapE, null, false), 289)) {
            return;
        }
        dVar.c(activity2, str, postableMenuRequest, "content-story", null, null, null, mapE, 0L, (880 & 512) != 0 ? postableMenuRequest.getFlowContext() : postableMenuRequest.getFlowContext());
    }

    public final void H(boolean z) {
        ObservableField observableField;
        int i2 = g.dimen_8dp;
        Resources resources = this.f51131l;
        float dimension = resources.getDimension(i2);
        float dimension2 = resources.getDimension(g.dimen_21dp);
        if (z) {
            dimension2 = dimension;
        }
        int i3 = !z ? 1 : 0;
        in.swiggy.android.foodcart.viewmodels.b bVar = this.f51129j;
        if (bVar == null || (observableField = bVar.U) == null) {
            return;
        }
        l lVar = new l();
        l lVar2 = new l();
        com.google.android.material.shape.a aVar = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int i4 = 0;
        com.google.android.material.shape.e eVar = new com.google.android.material.shape.e(i4);
        com.google.android.material.shape.e eVar2 = new com.google.android.material.shape.e(i4);
        com.google.android.material.shape.e eVar3 = new com.google.android.material.shape.e(i4);
        com.google.android.material.shape.e eVar4 = new com.google.android.material.shape.e(i4);
        f fVarL = com.facebook.appevents.internal.e.l(i3);
        com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(dimension2);
        f fVarL2 = com.facebook.appevents.internal.e.l(0);
        com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(dimension);
        o oVar = new o();
        oVar.f22339a = fVarL2;
        oVar.b = fVarL;
        oVar.f22340c = lVar;
        oVar.f22341d = lVar2;
        oVar.f22342e = aVar4;
        oVar.f22343f = aVar3;
        oVar.f22344g = aVar;
        oVar.f22345h = aVar2;
        oVar.f22346i = eVar;
        oVar.f22347j = eVar2;
        oVar.f22348k = eVar3;
        oVar.f22349l = eVar4;
        i iVar = new i(oVar);
        m mVar = (m) this.f12629a;
        mVar.getClass();
        Context context = mVar.getF30397e();
        iVar.l(context != null ? ColorStateList.valueOf(context.getColor(in.swiggy.android.commonsui.ui.f.white100)) : null);
        observableField.f(iVar);
    }
}
