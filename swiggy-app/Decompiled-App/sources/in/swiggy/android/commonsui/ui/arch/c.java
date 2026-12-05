package in.swiggy.android.commonsui.ui.arch;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import androidx.activity.d0;
import androidx.compose.foundation.lazy.l;
import androidx.compose.foundation.text.f1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j1;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.q;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import androidx.recyclerview.widget.v0;
import androidx.work.impl.model.p;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.commonsui.ui.view.fullscreenvideo.FullScreenVideoActivityV2;
import in.swiggy.android.commonsui.view.video.ExoPlayerHandler;
import in.swiggy.android.compose.instamart.error.h;
import in.swiggy.android.compose.instamart.print.viewmodel.k;
import in.swiggy.android.compose.search.contract.m;
import in.swiggy.android.compose.search.presearch.i;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.compose.search.result.n0;
import in.swiggy.android.compose.search.screen.w;
import in.swiggy.android.composer.feature.customisationsheets.data.AddButtonClickType;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.customisationsheets.utils.j;
import in.swiggy.android.dash.expandedImage.ExpandedImageFragment;
import in.swiggy.android.dash.timeline.list.viewModel.u;
import in.swiggy.android.dinersone.dineoutHalfCard.DineoutHalfCardDialogFragment;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32394a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(n0 n0Var, in.swiggy.android.commonapp.search.compose.analytics.c cVar) {
        this.f32394a = 10;
        this.b = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        final int iP;
        List listO3;
        LambdaSubscriber lambdaSubscriber;
        int i2 = this.f32394a;
        int i3 = 4;
        int i4 = 3;
        char c2 = 1;
        int i5 = 0;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                BaseDialogFragment baseDialogFragment = (BaseDialogFragment) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i6 = BaseDialogFragment.c0;
                if (zBooleanValue) {
                    com.facebook.appevents.internal.e.E(baseDialogFragment.getF30397e(), baseDialogFragment.getView());
                }
                return Unit.f87273a;
            case 1:
                BaseFullScreenDialogFragment baseFullScreenDialogFragment = (BaseFullScreenDialogFragment) obj2;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i7 = BaseFullScreenDialogFragment.Y;
                if (zBooleanValue2) {
                    com.facebook.appevents.internal.e.E(baseFullScreenDialogFragment.getF30397e(), baseFullScreenDialogFragment.getView());
                }
                return Unit.f87273a;
            case 2:
                v0 v0Var = (v0) obj;
                v0Var.getClass();
                int size = ((q) obj2).size();
                in.swiggy.android.commonsui.ui.binding.g gVar = (in.swiggy.android.commonsui.ui.binding.g) v0Var;
                if (gVar.b() == 0 && size > 0) {
                    v0Var.k(0, size);
                } else if (gVar.b() > 0 && size == 0) {
                    v0Var.l(0, gVar.b());
                } else if (size == gVar.b()) {
                    v0Var.j(0, size);
                } else if (size > gVar.b()) {
                    v0Var.j(0, gVar.b());
                    v0Var.k(gVar.b(), size - gVar.b());
                } else {
                    v0Var.h();
                }
                return Unit.f87273a;
            case 3:
                CustomDialogV4 customDialogV4 = (CustomDialogV4) obj2;
                Integer num = (Integer) obj;
                num.getClass();
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    in.swiggy.android.commonsui.ui.fragment.f fVar = customDialogV4.Q;
                    if (fVar != null) {
                        fVar.e();
                    }
                    customDialogV4.dismiss();
                } else if (iIntValue == 1) {
                    in.swiggy.android.commonsui.ui.fragment.f fVar2 = customDialogV4.Q;
                    if (fVar2 != null) {
                        fVar2.c();
                    }
                    customDialogV4.dismiss();
                }
                return Unit.f87273a;
            case 4:
                FullScreenVideoActivityV2 fullScreenVideoActivityV2 = (FullScreenVideoActivityV2) obj2;
                d0 d0Var = (d0) obj;
                int i8 = FullScreenVideoActivityV2.v;
                d0Var.getClass();
                d0Var.setEnabled(false);
                ExoPlayerHandler exoPlayerHandler = (ExoPlayerHandler) ((in.swiggy.android.commonsui.ui.view.fullscreenvideo.b) fullScreenVideoActivityV2.D0()).R3().getValue();
                if (exoPlayerHandler != null) {
                    exoPlayerHandler.onDismiss();
                }
                fullScreenVideoActivityV2.onBackPressed();
                return Unit.f87273a;
            case 5:
                in.swiggy.dls.componentkit.basecrouton.ui.d dVar = (in.swiggy.dls.componentkit.basecrouton.ui.d) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                dVar.setBounds(0, 0, kotlin.math.c.b(Float.intBitsToFloat((int) (dVar2.h() >> 32))), kotlin.math.c.b(Float.intBitsToFloat((int) (dVar2.h() & 4294967295L))));
                dVar.draw(androidx.compose.ui.graphics.d.a(dVar2.x0().k()));
                return Unit.f87273a;
            case 6:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new h((AtomicBoolean) obj2, 0);
            case 7:
                k kVar = (k) obj2;
                if (((Boolean) obj).booleanValue()) {
                    kVar.e4();
                }
                return Unit.f87273a;
            case 8:
                androidx.compose.ui.graphics.drawscope.d dVar3 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar3.getClass();
                com.bumptech.glide.d.G(dVar3, (i0) obj2, new t0(a0.j(new androidx.compose.ui.graphics.a0(i0.b(1727093827)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7009e)), null, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.h() >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))), Float.intBitsToFloat((int) (dVar3.h() >> 32)) * 1.8f, 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 60);
                return Unit.f87273a;
            case 9:
                in.swiggy.android.compose.search.core.f fVar3 = (in.swiggy.android.compose.search.core.f) obj;
                fVar3.getClass();
                q0 q0Var = ((i) obj2).f36476g;
                q0Var.getClass();
                q0Var.l(null, fVar3);
                return Unit.f87273a;
            case 10:
                in.swiggy.android.commonapp.search.compose.analytics.c cVar = (in.swiggy.android.commonapp.search.compose.analytics.c) obj2;
                m mVar = (m) obj;
                mVar.getClass();
                try {
                    kotlin.k kVar2 = Result.b;
                    cVar.b(mVar);
                    break;
                } catch (Throwable th) {
                    kotlin.k kVar3 = Result.b;
                    new Result.Failure(th);
                }
                return Unit.f87273a;
            case 11:
                ((androidx.compose.ui.unit.d) obj).getClass();
                return new androidx.compose.ui.unit.k(((long) (-((int) ((w) obj2).b.a()))) & 4294967295L);
            case 12:
                f2 f2Var = (f2) obj2;
                ((f1) obj).getClass();
                if (f2Var != null) {
                    ((j1) f2Var).a();
                }
                return Unit.f87273a;
            case 13:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                String str = (String) ((in.swiggy.android.composer.feature.manageAddress.state.e) obj2).b.getValue();
                if (str == null) {
                    str = "";
                }
                y.h(b0Var, str);
                return Unit.f87273a;
            case 14:
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                y.h(b0Var2, ((in.swiggy.android.composer.feature.manageAddress.state.g) obj2).f38001g);
                return Unit.f87273a;
            case 15:
                in.swiggy.android.composer.feature.onboarding.data.c cVar2 = (in.swiggy.android.composer.feature.onboarding.data.c) obj2;
                b0 b0Var3 = (b0) obj;
                b0Var3.getClass();
                String str2 = cVar2.f38110c;
                String str3 = cVar2.f38111d;
                in.swiggy.android.composer.feature.onboarding.data.d dVar4 = cVar2.f38113f;
                String str4 = dVar4.f38119a;
                String str5 = dVar4.b;
                String str6 = dVar4.f38120c;
                String str7 = dVar4.f38121d;
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                sb.append(". ");
                sb.append(str3);
                sb.append(" ");
                sb.append(str4);
                androidx.compose.ui.unit.a.z(sb, ". ", str5, " ", str6);
                sb.append(". ");
                sb.append(str7);
                y.h(b0Var3, sb.toString());
                return Unit.f87273a;
            case 16:
                in.swiggy.android.composer.feature.pockethero.a aVar = (in.swiggy.android.composer.feature.pockethero.a) obj2;
                l lVar = (l) obj;
                lVar.getClass();
                List list = aVar.b;
                l.o(lVar, list != null ? list.size() : 0, null, new androidx.compose.runtime.internal.f(new in.swiggy.address.formV2.ui.buildingPhoto.e(aVar, 2), true, 1584342634), 6);
                return Unit.f87273a;
            case 17:
                in.swiggy.android.composer.feature.restaurantclosing.b bVar = (in.swiggy.android.composer.feature.restaurantclosing.b) obj2;
                b0 b0Var4 = (b0) obj;
                b0Var4.getClass();
                y.h(b0Var4, bVar.f38843a + ", " + bVar.b);
                return Unit.f87273a;
            case 18:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                int iIntValue2 = ((Integer) obj).intValue();
                Pair pair = (Pair) snapshotStateList.get(iIntValue2);
                snapshotStateList.set(iIntValue2, new Pair((String) pair.f87263a, Boolean.valueOf(!((Boolean) pair.b).booleanValue())));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                IndividualItemsBottomSheet individualItemsBottomSheet = (IndividualItemsBottomSheet) obj2;
                in.swiggy.android.customisationsheets.utils.k kVar4 = (in.swiggy.android.customisationsheets.utils.k) obj;
                in.swiggy.android.commonapp.navigator.e eVar = IndividualItemsBottomSheet.f2;
                kVar4.getClass();
                if (kVar4 instanceof in.swiggy.android.customisationsheets.utils.g) {
                    individualItemsBottomSheet.E1().U3(((in.swiggy.android.customisationsheets.utils.g) kVar4).f39270a, AddButtonClickType.Increment, 0);
                } else if (kVar4 instanceof in.swiggy.android.customisationsheets.utils.d) {
                    individualItemsBottomSheet.E1().U3(((in.swiggy.android.customisationsheets.utils.d) kVar4).f39267a, AddButtonClickType.Decrement, 0);
                } else if (kVar4 instanceof in.swiggy.android.customisationsheets.utils.i) {
                    in.swiggy.android.customisationsheets.utils.i iVar = (in.swiggy.android.customisationsheets.utils.i) kVar4;
                    individualItemsBottomSheet.E1().U3(iVar.f39272a, AddButtonClickType.ChangeQuantity, iVar.b);
                } else if (kVar4 instanceof in.swiggy.android.customisationsheets.utils.c) {
                    final in.swiggy.android.customisationsheets.sheets.viewmodels.k kVarE1 = individualItemsBottomSheet.E1();
                    String str8 = individualItemsBottomSheet.W1;
                    kVarE1.getClass();
                    str8.getClass();
                    if (kVarE1.R3() && (lambdaSubscriber = kVarE1.B) != null) {
                        SubscriptionHelper.cancel(lambdaSubscriber);
                    }
                    String str9 = kVarE1.f39264l;
                    MenuItem menuItem = kVarE1.p;
                    in.swiggy.android.customisationsheets.sheets.viewmodels.d dVar5 = new in.swiggy.android.customisationsheets.sheets.viewmodels.d(kVarE1, c2 == true ? 1 : 0);
                    if (str9 != null && menuItem != null) {
                        dVar5.invoke(str9, menuItem);
                    }
                    kVarE1.K = kVarE1.C.size();
                    final boolean zR3 = kVarE1.R3();
                    if (!zR3 || (listO3 = kVarE1.O3()) == null) {
                        iP = 0;
                    } else {
                        Iterator it = listO3.iterator();
                        iP = 0;
                        while (it.hasNext()) {
                            iP += ((MenuItemInCart) it.next()).p();
                        }
                    }
                    final boolean z = zR3 && kVarE1.D.b;
                    in.swiggy.android.commonsFeature.interfaces.a aVar2 = kVarE1.M3().b.b ? kVarE1.o : kVarE1.t;
                    if (aVar2 != null) {
                        aVar2.q(kVarE1.p, kVarE1.q, new e0() { // from class: in.swiggy.android.customisationsheets.sheets.viewmodels.j
                            @Override // in.swiggy.android.commons.utils.e0
                            public final void run() {
                                int iP2;
                                k kVar5 = kVarE1;
                                kVar5.S3();
                                if (zR3) {
                                    List listO4 = kVar5.O3();
                                    boolean z2 = false;
                                    if (listO4 != null) {
                                        Iterator it2 = listO4.iterator();
                                        iP2 = 0;
                                        while (it2.hasNext()) {
                                            iP2 += ((MenuItemInCart) it2.next()).p();
                                        }
                                    } else {
                                        iP2 = 0;
                                    }
                                    int i9 = iP;
                                    if (iP2 > i9) {
                                        kVar5.J3();
                                    }
                                    ObservableBoolean observableBoolean = kVar5.D;
                                    if (z && iP2 == i9) {
                                        z2 = true;
                                    }
                                    observableBoolean.f(z2);
                                }
                            }
                        }, true, str8);
                    }
                } else if (kVar4 instanceof in.swiggy.android.customisationsheets.utils.e) {
                    individualItemsBottomSheet.dismissAllowingStateLoss();
                } else {
                    if (kVar4 instanceof in.swiggy.android.customisationsheets.utils.f) {
                        in.swiggy.android.customisationsheets.sheets.viewmodels.k kVarE2 = individualItemsBottomSheet.E1();
                        String str10 = ((in.swiggy.android.customisationsheets.utils.f) kVar4).f39269a;
                        String str11 = individualItemsBottomSheet.W1;
                        ArrayList<in.swiggy.android.composer.feature.customisationsheets.data.a> arrayList = kVarE2.C;
                        str10.getClass();
                        str11.getClass();
                        in.swiggy.android.commonsFeature.interfaces.a aVar3 = kVarE2.M3().b.b ? kVarE2.o : kVarE2.t;
                        l0 l0Var = new l0(23, kVarE2, str10);
                        kVarE2.A.dispose();
                        kVarE2.A = new io.reactivex.disposables.a();
                        MenuItem menuItem2 = kVarE2.p;
                        if (aVar3 != null && menuItem2 != null) {
                            String str12 = menuItem2.mId;
                            str12.getClass();
                            io.reactivex.d dVarN3 = kVarE2.N3(str12);
                            if (dVarN3 != null) {
                                io.reactivex.disposables.a aVar4 = kVarE2.A;
                                io.reactivex.disposables.b bVarL = dVarN3.i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.commonsui.utils.dls.f(l0Var, i3), new in.swiggy.android.commonsui.utils.dls.f(new in.swiggy.android.customisationsheets.sheets.viewmodels.e(kVarE2, 0), 5));
                                kVarE2.B = (LambdaSubscriber) bVarL;
                                aVar4.b(bVarL);
                            }
                        }
                        for (in.swiggy.android.composer.feature.customisationsheets.data.a aVar5 : arrayList) {
                            if (Intrinsics.e(aVar5.f37850d, str10)) {
                                String str13 = kVarE2.f39264l;
                                MenuItem menuItem3 = kVarE2.p;
                                in.swiggy.android.customisationsheets.sheets.viewmodels.h hVar = new in.swiggy.android.customisationsheets.sheets.viewmodels.h(i5, kVarE2, aVar5);
                                if (str13 != null && menuItem3 != null) {
                                    hVar.invoke(str13, menuItem3);
                                }
                                kVarE2.K = arrayList.size() - 1;
                                if (aVar3 != null) {
                                    MenuItemInCart menuItemInCart = (MenuItemInCart) kVarE2.y.get(str10);
                                    Restaurant restaurant = kVarE2.q;
                                    aVar3.o(menuItemInCart, restaurant != null ? restaurant.mId : null, new in.swiggy.android.customisationsheets.sheets.viewmodels.i(0), str11, restaurant);
                                }
                            }
                        }
                        com.google.gson.internal.c.u("Collection contains no element matching the predicate.");
                        return null;
                    }
                    if (kVar4 instanceof in.swiggy.android.customisationsheets.utils.h) {
                        View view = individualItemsBottomSheet.getView();
                        if (view != null) {
                            view.postDelayed(new in.swiggy.android.commonsui.swipeslider.e(individualItemsBottomSheet, i4), 200L);
                        }
                    } else {
                        if (!(kVar4 instanceof j)) {
                            p.j();
                            return null;
                        }
                        View view2 = individualItemsBottomSheet.getView();
                        if (view2 != null) {
                            com.facebook.appevents.internal.e.E(view2.getContext(), view2);
                        }
                    }
                }
                return Unit.f87273a;
            case 20:
                NudgeOfferDetails nudgeOfferDetails = (NudgeOfferDetails) obj2;
                ((SharedPreferences) obj).getClass();
                return nudgeOfferDetails;
            case 21:
                in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.listingkit.interfaces.k) obj2, "deeplink", (String) obj, null, 4);
                return Unit.f87273a;
            case 22:
                List list2 = (List) obj;
                list2.getClass();
                return t.b(((in.swiggy.android.dash.orderdetails.refund.b) obj2).a(list2));
            case 23:
                in.swiggy.android.dash.photosdetailbottomsheet.a aVar6 = (in.swiggy.android.dash.photosdetailbottomsheet.a) obj2;
                String str14 = (String) obj;
                str14.getClass();
                aVar6.getClass();
                FragmentActivity activity = aVar6.f40933a.getActivity();
                if (activity != null) {
                    q1 q1VarBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
                    q1VarBeginTransaction.getClass();
                    if (activity.getSupportFragmentManager().findFragmentByTag("in.swiggy.android.dash.expandedImage.ExpandedImageFragment") == null) {
                        String string = activity.getResources().getString(in.swiggy.android.dash.l.view_photos);
                        ExpandedImageFragment expandedImageFragment = new ExpandedImageFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("arg_image_array", str14);
                        bundle.putString("arg_title", string);
                        expandedImageFragment.setArguments(bundle);
                        q1VarBeginTransaction.g(in.swiggy.android.commonsui.ui.j.container, expandedImageFragment, "in.swiggy.android.dash.expandedImage.ExpandedImageFragment", 1);
                        q1VarBeginTransaction.d("in.swiggy.android.dash.expandedImage.ExpandedImageFragment");
                    } else {
                        activity.getSupportFragmentManager().popBackStack("in.swiggy.android.dash.expandedImage.ExpandedImageFragment", 0);
                    }
                    ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                }
                return Unit.f87273a;
            case 24:
                in.swiggy.android.dash.timeline.c.k(3, (in.swiggy.android.dash.timeline.c) obj2, null);
                return Unit.f87273a;
            case 25:
                String str15 = (String) obj;
                str15.getClass();
                ((in.swiggy.android.dash.timeline.list.viewModel.j) obj2).I.invoke(str15);
                return Unit.f87273a;
            case 26:
                u uVar = (u) obj2;
                com.google.android.gms.maps.g gVar2 = (com.google.android.gms.maps.g) obj;
                gVar2.getClass();
                uVar.g1 = gVar2;
                uVar.j();
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.dash.timeline.list.viewModel.component.k kVar5 = (in.swiggy.android.dash.timeline.list.viewModel.component.k) obj2;
                com.google.android.gms.maps.g gVar3 = (com.google.android.gms.maps.g) obj;
                gVar3.getClass();
                kVar5.y = gVar3;
                kVar5.i();
                return Unit.f87273a;
            case 28:
                in.swiggy.android.dash.tracking.cards.viewmodels.j jVar = (in.swiggy.android.dash.tracking.cards.viewmodels.j) obj2;
                jVar.e(jVar.r, jVar.s, jVar.t, jVar.u, jVar.v);
                return Unit.f87273a;
            default:
                DineoutHalfCardDialogFragment dineoutHalfCardDialogFragment = (DineoutHalfCardDialogFragment) obj2;
                in.swiggy.android.commonapp.navigator.a aVar7 = DineoutHalfCardDialogFragment.e2;
                if (((Boolean) obj).booleanValue()) {
                    dineoutHalfCardDialogFragment.dismissAllowingStateLoss();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(Object obj, int i2) {
        this.f32394a = i2;
        this.b = obj;
    }
}
