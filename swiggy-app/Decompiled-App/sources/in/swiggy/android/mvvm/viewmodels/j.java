package in.swiggy.android.mvvm.viewmodels;

import android.os.Handler;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EdpEntityMastHeadWidgetItem;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EntityMastHeadWidgetItem;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.view.SwiggyToolbar;
import in.swiggy.dls.componentkit.overlay.FreebieAnimationState;
import in.swiggy.dls.componentkit.overlay.Overlay;
import in.swiggy.dls.componentkit.reels.ReelView;
import in.swiggy.dls.componentkit.reels.v2.BytesDetailOverlayLayout;
import in.swiggy.dls.componentkit.reels.v2.FoodReelView;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58125a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i2) {
        this.f58125a = i2;
        this.b = obj;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) throws JSONException {
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        String strO;
        String string;
        in.swiggy.koordinates.core.e eVar;
        String str;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        int i3 = this.f58125a;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z = false;
        Object obj = this.b;
        switch (i3) {
            case 0:
                nVar.getClass();
                k kVar = (k) obj;
                ObservableField observableField = kVar.B;
                if (Boolean.valueOf(kVar.v.b).equals(Boolean.TRUE) && com.bumptech.glide.d.e0((CharSequence) observableField.b)) {
                    kVar.b4().a(kVar.b4().t("menu", "impression-offer-nudge", (String) observableField.b, 9999));
                    return;
                }
                return;
            case 1:
                o oVar = (o) obj;
                if (!oVar.K.b && !oVar.L.b) {
                    z = true;
                }
                oVar.M.f(z);
                return;
            case 2:
                in.swiggy.android.mvvm.viewmodels.address.g gVar = (in.swiggy.android.mvvm.viewmodels.address.g) obj;
                String str2 = (String) gVar.f58045i.b;
                if (str2 != null) {
                    gVar.f58046j.setValue(Integer.valueOf(str2.length()));
                    return;
                }
                return;
            case 3:
                EdpEntityMastHeadWidgetItem edpEntityMastHeadWidgetItem = (EdpEntityMastHeadWidgetItem) obj;
                in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar = edpEntityMastHeadWidgetItem.f58505g;
                if (bVar != null && (observableBoolean = bVar.E) != null && observableBoolean.b) {
                    z = true;
                }
                edpEntityMastHeadWidgetItem.f58500a = z;
                edpEntityMastHeadWidgetItem.b();
                return;
            case 4:
                EntityMastHeadWidgetItem entityMastHeadWidgetItem = (EntityMastHeadWidgetItem) obj;
                in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar2 = entityMastHeadWidgetItem.model;
                if (bVar2 != null && (observableBoolean2 = bVar2.E) != null && observableBoolean2.b) {
                    z = true;
                }
                entityMastHeadWidgetItem.p = z;
                return;
            case 5:
                in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d dVar = (in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d) obj;
                com.google.android.exoplayer2.r rVar = dVar.x;
                if (rVar == null) {
                    Intrinsics.l("simpleExoPlayer");
                    throw null;
                }
                if (!dVar.z.b) {
                    f2 = 1.0f;
                }
                rVar.T(f2);
                return;
            case 6:
                if (nVar instanceof ObservableBoolean) {
                    boolean z2 = ((ObservableBoolean) nVar).b;
                    in.swiggy.android.mxn.feature.floatingwidget.viewmodel.e eVar2 = (in.swiggy.android.mxn.feature.floatingwidget.viewmodel.e) obj;
                    ObservableFloat observableFloat = eVar2.x;
                    if (z2) {
                        observableFloat.f(eVar2.a() * 85.0f);
                        return;
                    } else {
                        observableFloat.f(eVar2.a() * 22.0f);
                        return;
                    }
                }
                return;
            case 7:
                nVar.getClass();
                in.swiggy.android.mxn.feature.home.offer.d dVar2 = (in.swiggy.android.mxn.feature.home.offer.d) obj;
                if (!Intrinsics.e(dVar2.H.b, Boolean.TRUE)) {
                    dVar2.J = true;
                    return;
                }
                boolean z3 = dVar2.V;
                StringBuilder sb = new StringBuilder();
                String str3 = (String) dVar2.L.b;
                sb.append(str3 != null ? StringsKt.u0(str3).toString() : null);
                if (!StringsKt.T(StringsKt.u0(dVar2.Q0()).toString())) {
                    sb.append(StringsKt.u0(dVar2.Q0()).toString());
                }
                if (dVar2.W) {
                    String str4 = (String) dVar2.S.b;
                    sb.append(str4 != null ? StringsKt.u0(str4).toString() : null);
                }
                if (dVar2.K) {
                    sb.append((z3 && ((strO = dVar2.I.o()) == null || StringsKt.T(strO))) ? dVar2.R0().getString(in.swiggy.android.mxn.n.new_expired_a11y_string) : dVar2.R0().getString(in.swiggy.android.mxn.n.expired));
                }
                String string2 = sb.toString();
                in.swiggy.android.commons.utils.contextservice.c cVar = dVar2.z;
                if (cVar == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(in.swiggy.android.mxn.feature.home.offer.d.class, string2);
                if (z3 || dVar2.U > 0) {
                    return;
                }
                String string3 = dVar2.R0().getString(in.swiggy.android.mxn.n.menu_stub_double_tap_a11y_string);
                in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar2.z;
                if (cVar2 != null) {
                    ((in.swiggy.android.commons.utils.contextservice.b) cVar2).M(in.swiggy.android.mxn.feature.home.offer.d.class, string3);
                    return;
                } else {
                    Intrinsics.l("contextService");
                    throw null;
                }
            case 8:
                in.swiggy.android.overlays.imRatingCrouton.ui.b bVar3 = (in.swiggy.android.overlays.imRatingCrouton.ui.b) obj;
                ObservableFloat observableFloat2 = bVar3.f61398d;
                float f3 = observableFloat2.b;
                if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    in.swiggy.android.overlays.imRatingCrouton.util.a.e(bVar3.f61396a, bVar3.b, bVar3.f61402h, (int) f3, null);
                    Function1 function1 = bVar3.f61406l;
                    if (function1 != null) {
                        function1.invoke(new in.swiggy.android.overlays.imRatingCrouton.ui.c(bVar3.f61400f, bVar3.f61403i, bVar3.f61404j, observableFloat2.b, bVar3.f61401g));
                    }
                    bVar3.f61399e.invoke();
                    return;
                }
                return;
            case 9:
                ReelsFragment reelsFragment = (ReelsFragment) obj;
                ObservableBoolean observableBoolean3 = reelsFragment.x1;
                if (observableBoolean3 == null) {
                    Intrinsics.l("isMuted");
                    throw null;
                }
                boolean z4 = observableBoolean3.b;
                reelsFragment.B1().o(z4);
                in.swiggy.android.reels.view.c cVarA1 = reelsFragment.A1();
                z = cVarA1.f62509g != z4;
                cVarA1.f62509g = z4;
                if (z) {
                    cVarA1.A(new in.swiggy.android.nux.login.b(cVarA1, 13));
                    return;
                }
                return;
            case 10:
                ((in.swiggy.android.restaurantlistingpage.i) obj).r4();
                return;
            case 11:
                in.swiggy.android.searchcommons.tabs.k kVar2 = (in.swiggy.android.searchcommons.tabs.k) obj;
                kVar2.b(kVar2.q.b);
                return;
            case 12:
                nVar.getClass();
                in.swiggy.android.swiggylynx.utils.k kVar3 = (in.swiggy.android.swiggylynx.utils.k) obj;
                ObservableField observableField2 = kVar3.f66072g;
                in.swiggy.koordinates.core.e eVar3 = (in.swiggy.koordinates.core.e) observableField2.b;
                if (eVar3 == null) {
                    return;
                }
                if ((eVar3.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar3.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) || eVar3 == null) {
                    return;
                }
                in.swiggy.koordinates.compass.core.b bVar4 = kVar3.f66067a;
                List listP = ((in.swiggy.android.repositories.saveablecontexts.f) kVar3.f66068c).p();
                listP.getClass();
                in.swiggy.android.swiggylocation.helpers.a aVarM = in.swiggy.android.utils.toolargetool.d.m(bVar4, listP, kVar3.f66070e);
                String str5 = "";
                if (aVarM == null || (string = aVarM.f64732a) == null) {
                    string = "";
                }
                if (com.bumptech.glide.d.a0(string)) {
                    string = kVar3.b.getString(in.swiggy.android.swiggylynx.g.listing_toolbar_default_title);
                }
                if (aVarM != null && (str = aVarM.f64733c) != null) {
                    str5 = str;
                }
                kVar3.f66077l = new in.swiggy.android.swiggylynx.model.a(string, str5);
                in.swiggy.koordinates.core.e eVar4 = (in.swiggy.koordinates.core.e) observableField2.b;
                if (eVar4 != null && (eVar = kVar3.f66071f) != null && eVar4.f85061a == eVar.f85061a && eVar4.b == eVar.b) {
                    z = true;
                }
                if (!z) {
                    kVar3.f66073h.t(eVar3);
                }
                boolean zE = Intrinsics.e(kVar3.f66077l, kVar3.f66076k);
                if (!zE) {
                    kVar3.f66074i.t(kVar3.f66077l);
                    kVar3.f66076k = kVar3.f66077l;
                }
                if (zE || !z) {
                    return;
                }
                kVar3.f66075j.t(kVar3.f66077l);
                return;
            case 13:
                ((in.swiggy.android.track.v4.viewmodels.p) obj).J4();
                return;
            case 14:
                SwiggyToolbar swiggyToolbar = (SwiggyToolbar) obj;
                swiggyToolbar.W.x.setContentDescription((CharSequence) swiggyToolbar.U.b);
                return;
            case 15:
                in.swiggy.android.widget.animated.carousel.compose.factory.b bVar5 = (in.swiggy.android.widget.animated.carousel.compose.factory.b) obj;
                if (bVar5.x) {
                    return;
                }
                bVar5.q.l(null, Boolean.FALSE);
                return;
            case 16:
                ((in.swiggy.android.widget.stackedDiscovery.viewmodels.f) obj).b();
                return;
            case 17:
                in.swiggy.android.widgetitem.dishfirst.o oVar2 = (in.swiggy.android.widgetitem.dishfirst.o) obj;
                Handler handler = oVar2.M;
                if ((nVar instanceof ObservableBoolean) && ((ObservableBoolean) nVar).b) {
                    in.swiggy.android.widget.multisizemxn.item.e eVar5 = oVar2.N;
                    if (eVar5 != null) {
                        handler.removeCallbacks(eVar5);
                    }
                    in.swiggy.android.widget.multisizemxn.item.e eVar6 = new in.swiggy.android.widget.multisizemxn.item.e(oVar2, 3);
                    oVar2.N = eVar6;
                    handler.postDelayed(eVar6, 500L);
                    return;
                }
                return;
            case 18:
                if (((Overlay) obj).b != null) {
                    try {
                        FreebieAnimationState freebieAnimationState = FreebieAnimationState.DEFAULT;
                        return;
                    } catch (Exception e2) {
                        LogInstrumentation.d("Overlay", e2.toString());
                        return;
                    }
                }
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((ReelView) obj).l();
                return;
            case 20:
                BytesDetailOverlayLayout bytesDetailOverlayLayout = (BytesDetailOverlayLayout) obj;
                in.swiggy.dls.componentkit.reels.v2.c model = bytesDetailOverlayLayout.getModel();
                if (model == null || (observableInt = model.f81717m) == null) {
                    return;
                }
                bytesDetailOverlayLayout.getBinding().b.B(observableInt.b);
                return;
            case 21:
                FoodReelView foodReelView = (FoodReelView) obj;
                in.swiggy.dls.componentkit.reels.v2.c model2 = foodReelView.getModel();
                if (model2 == null || (observableInt2 = model2.f81717m) == null) {
                    return;
                }
                foodReelView.getBinding().b.B(observableInt2.b);
                return;
            default:
                ObservableBoolean observableBoolean4 = nVar instanceof ObservableBoolean ? (ObservableBoolean) nVar : null;
                ((in.swiggy.android.discovery.contextualtrigger.triggers.usecase.b) obj).invoke(Boolean.valueOf(Intrinsics.e(observableBoolean4 != null ? Boolean.valueOf(observableBoolean4.b) : null, Boolean.TRUE)));
                return;
        }
    }
}
