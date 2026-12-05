package in.swiggy.android.docombinedinventory.ui;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.google.android.exoplayer2.ui.b0;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.l;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.composer.common.m;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dinersone.navigation.b;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.docombinedinventory.c;
import in.swiggy.android.dogallery.ui.DineoutMenuActivity;
import in.swiggy.android.fragments.combinedinventory.OfferAlertDialogFragment;
import in.swiggy.android.mndutils.interfaces.f;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mndutils.navigation.c1;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.mndutils.navigation.u4;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.perfmetrics.g;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.PopUpDialog;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.utils.e;
import in.swiggy.android.view.DineoutToolbar;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.dialog.OfferAlertConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/docombinedinventory/ui/CombinedInventoryFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/docombinedinventory/viewmodels/a;", "Lin/swiggy/android/docombinedinventory/databinding/g;", "<init>", "()V", "androidx/camera/core/c", "do-combined-inventory"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CombinedInventoryFragment extends BaseFragment {
    public static final /* synthetic */ int e1 = 0;
    public b A0;
    public d0 C0;
    public in.swiggy.android.discovery.services.b c0;
    public final in.swiggy.android.commonapp.navigator.a c1;
    public p p0;

    public CombinedInventoryFragment() {
        super(c.fragment_combined_inventory, q.a(in.swiggy.android.docombinedinventory.viewmodels.a.class));
        this.c1 = new in.swiggy.android.commonapp.navigator.a(9);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        in.swiggy.android.docombinedinventory.viewmodels.a aVar = (in.swiggy.android.docombinedinventory.viewmodels.a) u1();
        Bundle arguments = getArguments();
        aVar.getClass();
        if (arguments != null) {
            try {
                Uri uri = Uri.parse(String.valueOf(arguments.getString("deeplink")));
                String queryParameter = uri.getQueryParameter(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID);
                String str = "";
                if (queryParameter == null && (queryParameter = uri.getLastPathSegment()) == null) {
                    queryParameter = "";
                }
                aVar.u = queryParameter;
                String queryParameter2 = uri.getQueryParameter("date");
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                aVar.z = queryParameter2;
                String queryParameter3 = uri.getQueryParameter("dineIn-st");
                if (queryParameter3 == null) {
                    queryParameter3 = "";
                }
                aVar.A = queryParameter3;
                String queryParameter4 = uri.getQueryParameter("datesCount");
                if (queryParameter4 == null) {
                    queryParameter4 = "";
                }
                aVar.y = queryParameter4;
                if (queryParameter4.length() == 0) {
                    aVar.y = "5";
                }
                String queryParameter5 = uri.getQueryParameter("subPage");
                if (queryParameter5 == null) {
                    queryParameter5 = "";
                }
                aVar.x = queryParameter5;
                String queryParameter6 = uri.getQueryParameter("source");
                if (queryParameter6 == null) {
                    queryParameter6 = "";
                }
                aVar.t = queryParameter6;
                String string = arguments.getString("INTENT_KEY_EXTRA_SOURCE");
                if (string == null) {
                    string = "";
                }
                aVar.s = string;
                String queryParameter7 = uri.getQueryParameter("referrerId");
                if (queryParameter7 == null) {
                    queryParameter7 = "";
                }
                aVar.v = queryParameter7;
                String queryParameter8 = uri.getQueryParameter("referrer");
                if (queryParameter8 != null) {
                    str = queryParameter8;
                }
                aVar.w = str;
                if (Boolean.parseBoolean(uri.getQueryParameter("force_update"))) {
                    in.swiggy.android.perfmetrics.b bVar = h.f62120a;
                    h.b(new g("-", "DO-DealSelection"));
                    aVar.J.f(false);
                    aVar.b4();
                    aVar.R3();
                }
            } catch (Exception e2) {
                w.l("a", e2);
                aVar.U3().a("combined_inventory_arg_exception", p0.i(new Pair("combined_inventory_arg_exception", e2)));
            }
        }
        aVar.V3().n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        p pVar;
        MutableLiveData mutableLiveDataF;
        DlsTextView dlsTextView;
        DlsTextView dlsTextView2;
        AppCompatImageView appCompatImageView;
        FrameLayout frameLayout;
        view.getClass();
        super.onViewCreated(view, bundle);
        DineoutToolbar dineoutToolbar = ((in.swiggy.android.docombinedinventory.databinding.g) t1()).A;
        dineoutToolbar.getClass();
        d0 d0Var = this.C0;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        boolean zI = d0Var.i();
        in.swiggy.android.dataencryption.c cVar = new in.swiggy.android.dataencryption.c(this, 25);
        this.c1.getClass();
        dineoutToolbar.setNavigationOnClickListener(new b0(cVar, 25));
        in.swiggy.android.doutils.databinding.a aVar = dineoutToolbar.U;
        if (aVar != null && (frameLayout = aVar.w) != null) {
            frameLayout.setVisibility(8);
        }
        if (zI) {
            dineoutToolbar.D(in.swiggy.android.commonsui.ui.h.share_20dp);
            dineoutToolbar.C(i.dls_generic_nav_arrow_back_20dp);
            dineoutToolbar.setNavigationUpImageBg(in.swiggy.android.doutils.i.bg_round_drak);
            dineoutToolbar.setShareBg(in.swiggy.android.doutils.i.bg_round_drak);
            dineoutToolbar.y();
        } else {
            dineoutToolbar.D(in.swiggy.android.commonsui.ui.h.share_20dp);
            dineoutToolbar.C(i.dls_generic_nav_arrow_back_20dp);
            dineoutToolbar.setShareBg(in.swiggy.android.doutils.i.bg_round_image);
            dineoutToolbar.setNavigationUpImageBg(in.swiggy.android.doutils.i.bg_round_image);
            dineoutToolbar.setFavoriteBg(in.swiggy.android.doutils.i.bg_round_image);
            dineoutToolbar.B();
        }
        dineoutToolbar.setNavigationUpImageBg(in.swiggy.android.doutils.i.bg_round_dineout_v2_toolbar_icon);
        in.swiggy.android.doutils.databinding.a aVar2 = dineoutToolbar.U;
        if (aVar2 != null && (appCompatImageView = aVar2.A) != null) {
            appCompatImageView.setVisibility(8);
        }
        dineoutToolbar.C(i.dls_generic_nav_arrow_back_20dp);
        TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
        TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        in.swiggy.android.doutils.databinding.a aVar3 = dineoutToolbar.U;
        if (aVar3 != null && (dlsTextView2 = aVar3.D) != null) {
            if (textStyleV2 == null) {
                textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            }
            dlsTextView2.setTextStyleV2(textStyleV2);
            dlsTextView2.setTextColor(textColor);
        }
        TextStyleV2 textStyleV3 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
        TextColor textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
        in.swiggy.android.doutils.databinding.a aVar4 = dineoutToolbar.U;
        if (aVar4 != null && (dlsTextView = aVar4.E) != null) {
            dlsTextView.setTextStyleV2(textStyleV3);
            dlsTextView.setTextColor(textColor2);
        }
        ObservableBoolean observableBoolean = ((in.swiggy.android.docombinedinventory.viewmodels.a) u1()).V;
        Context f30397e = getF30397e();
        final int i2 = 1;
        final int i3 = 0;
        observableBoolean.f((f30397e == null || in.swiggy.android.widget.instamart.grid.di.a.p(f30397e)) ? false : true);
        ((in.swiggy.android.docombinedinventory.viewmodels.a) u1()).O.z(new m(7, this, view));
        ((in.swiggy.android.docombinedinventory.viewmodels.a) u1()).H.observe(getViewLifecycleOwner(), new l(16, new a(this, i3)));
        ((in.swiggy.android.docombinedinventory.viewmodels.a) u1()).M.observe(getViewLifecycleOwner(), new l(15, new a(this, i2)));
        SharedPreferences sharedPreferences = ((in.swiggy.android.docombinedinventory.viewmodels.a) u1()).f45749j;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        sharedPreferences.edit().putBoolean("deals_screen_refresh_flag", false).apply();
        final b bVar = this.A0;
        if (bVar == null) {
            Intrinsics.l("combinedInventoryNavigator");
            throw null;
        }
        in.swiggy.android.discovery.services.b bVar2 = this.c0;
        if (bVar2 == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        p pVar2 = this.p0;
        if (pVar2 == null) {
            Intrinsics.l("clickActionVMNavigation");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        FragmentActivity activity = getActivity();
        bVar.f41561d = bVar2;
        bVar.f41562e = pVar2;
        bVar.f41563f = viewLifecycleOwner;
        bVar.f41564g = activity;
        MutableLiveData mutableLiveData = bVar2.b;
        if (mutableLiveData != null) {
            mutableLiveData.observe(viewLifecycleOwner, new in.swiggy.android.commons.utils.m(new Function1() { // from class: in.swiggy.android.dinersone.navigation.a
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    List<CTA> cta;
                    CTA cta2;
                    GridHeaderData header;
                    GridHeaderData header2;
                    in.swiggy.android.navigation.a aVar5;
                    FragmentActivity fragmentActivity;
                    in.swiggy.android.navigation.a aVar6;
                    int i4 = i3;
                    b bVar3 = bVar;
                    String text = null;
                    text = null;
                    text = null;
                    switch (i4) {
                        case 0:
                            in.swiggy.android.mndutils.interfaces.g gVar = (in.swiggy.android.mndutils.interfaces.g) obj;
                            gVar.getClass();
                            if (gVar instanceof in.swiggy.android.mndutils.interfaces.b) {
                                in.swiggy.android.mndutils.interfaces.b bVar4 = (in.swiggy.android.mndutils.interfaces.b) gVar;
                                String str = bVar4.f57133a;
                                if (str != null && (StringsKt.K(str, "http", false) || StringsKt.K(str, "swiggy://", false) || StringsKt.K(str, "swiggydiners://", false) || StringsKt.K(str, "swiggyirctc://", false) || StringsKt.K(str, "toing://", false))) {
                                    HashMap map = bVar4.b;
                                    FragmentActivity fragmentActivity2 = bVar3.f41564g;
                                    if (fragmentActivity2 != null) {
                                        Intent intent = new Intent(fragmentActivity2, (Class<?>) HomeActivity.class);
                                        intent.setAction("android.intent.action.VIEW");
                                        Uri uri = Uri.parse(str);
                                        intent.setData(uri != null ? e.b(uri, map) : null);
                                        intent.addFlags(603979776);
                                        in.swiggy.android.deeplink.c cVar2 = bVar3.b;
                                        if (cVar2 != null) {
                                            cVar2.a(intent, (AppCompatActivity) fragmentActivity2, true);
                                        }
                                    }
                                }
                            } else if (gVar.equals(in.swiggy.android.mndutils.interfaces.c.f57134a)) {
                                FragmentActivity fragmentActivity3 = bVar3.f41564g;
                                if (fragmentActivity3 != null) {
                                    bVar3.f41560c.getClass();
                                    int i5 = LoginActivity.I;
                                    in.swiggy.android.mxn_common.helpers.b.d(fragmentActivity3, "", false);
                                }
                            } else if (gVar instanceof in.swiggy.android.mndutils.interfaces.e) {
                                OfferAlertConfig offerAlertConfig = ((in.swiggy.android.mndutils.interfaces.e) gVar).f57136a;
                                FragmentActivity fragmentActivity4 = bVar3.f41564g;
                                if (fragmentActivity4 != null) {
                                    OfferAlertDialogFragment.c2.getClass();
                                    OfferAlertDialogFragment offerAlertDialogFragment = new OfferAlertDialogFragment();
                                    offerAlertDialogFragment.Z1.O(offerAlertDialogFragment, OfferAlertDialogFragment.d2[0], offerAlertConfig);
                                    q1 q1VarBeginTransaction = fragmentActivity4.getSupportFragmentManager().beginTransaction();
                                    q1VarBeginTransaction.g(0, offerAlertDialogFragment, "OfferAlertDialog", 1);
                                    q1VarBeginTransaction.f();
                                }
                            } else if (gVar instanceof f) {
                                in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar = ((f) gVar).f57137a;
                                FragmentActivity fragmentActivity5 = bVar3.f41564g;
                                if (fragmentActivity5 != null && (aVar5 = bVar3.f41560c) != null) {
                                    aVar5.a(fragmentActivity5, fVar);
                                }
                            } else if (gVar instanceof in.swiggy.android.mndutils.interfaces.d) {
                                List list = ((in.swiggy.android.mndutils.interfaces.d) gVar).f57135a;
                                in.swiggy.android.analytics.gtm.b bVar5 = bVar3.f41559a;
                                FragmentActivity fragmentActivity6 = bVar3.f41564g;
                                list.getClass();
                                if (fragmentActivity6 != null) {
                                    List list2 = list;
                                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                                    Iterator it = list2.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(new Media("IMAGE", null, null, null, null, null, (String) it.next(), null, null, null, null, null, null, 8126, null));
                                    }
                                    Intent intent2 = new Intent(fragmentActivity6, (Class<?>) DineoutMenuActivity.class);
                                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                                    CollectionsKt.A0(arrayList, arrayList2);
                                    intent2.putParcelableArrayListExtra("menu_images", arrayList2);
                                    fragmentActivity6.startActivity(intent2);
                                }
                            } else {
                                if (!(gVar instanceof in.swiggy.android.mndutils.interfaces.a)) {
                                    androidx.work.impl.model.p.j();
                                    return null;
                                }
                                PopUpDialog popUpDialog = ((in.swiggy.android.mndutils.interfaces.a) gVar).f57132a;
                                FragmentActivity fragmentActivity7 = bVar3.f41564g;
                                if (fragmentActivity7 != null) {
                                    String title = (popUpDialog == null || (header2 = popUpDialog.getHeader()) == null) ? null : header2.getTitle();
                                    String subtitle = (popUpDialog == null || (header = popUpDialog.getHeader()) == null) ? null : header.getSubtitle();
                                    if (popUpDialog != null && (cta = popUpDialog.getCta()) != null && (cta2 = (CTA) CollectionsKt.W(0, cta)) != null) {
                                        text = cta2.getText();
                                    }
                                    CustomDialogV4 customDialogV4M = in.swiggy.android.commonsui.ui.fragment.e.M(1, title, subtitle, null, text, false, false, false, true, null, null, 28672);
                                    customDialogV4M.Q = new com.google.android.exoplayer2.text.cea.i(fragmentActivity7, 27);
                                    in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4M, fragmentActivity7.getSupportFragmentManager(), "dialog", false);
                                }
                            }
                            return Unit.f87273a;
                        default:
                            u4 u4Var = (u4) obj;
                            u4Var.getClass();
                            if (u4Var instanceof r0) {
                                r0 r0Var = (r0) u4Var;
                                String str2 = r0Var.f57366a;
                                if (utils.a.b(str2)) {
                                    FragmentActivity fragmentActivity8 = bVar3.f41564g;
                                    AppCompatActivity appCompatActivity = fragmentActivity8 instanceof AppCompatActivity ? (AppCompatActivity) fragmentActivity8 : null;
                                    if (appCompatActivity != null && (aVar6 = bVar3.f41560c) != null) {
                                        aVar6.e(str2, appCompatActivity, false);
                                    }
                                } else {
                                    in.swiggy.android.discovery.services.b bVar6 = bVar3.f41561d;
                                    if (bVar6 != null) {
                                        bVar6.a(str2, r0Var.b);
                                    }
                                }
                            } else if ((u4Var instanceof c1) && (fragmentActivity = bVar3.f41564g) != null) {
                                in.swiggy.android.navigation.a aVar7 = bVar3.f41560c;
                                String str3 = ((c1) u4Var).f57239a;
                                aVar7.getClass();
                                str3.getClass();
                                int i6 = LoginActivity.I;
                                in.swiggy.android.mxn_common.helpers.b.d(fragmentActivity, str3, false);
                            }
                            return Unit.f87273a;
                    }
                }
            }));
        }
        LifecycleOwner lifecycleOwner = bVar.f41563f;
        if (lifecycleOwner == null || (pVar = bVar.f41562e) == null || (mutableLiveDataF = pVar.f()) == null) {
            return;
        }
        mutableLiveDataF.observe(lifecycleOwner, new in.swiggy.android.commons.utils.m(new Function1() { // from class: in.swiggy.android.dinersone.navigation.a
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List<CTA> cta;
                CTA cta2;
                GridHeaderData header;
                GridHeaderData header2;
                in.swiggy.android.navigation.a aVar5;
                FragmentActivity fragmentActivity;
                in.swiggy.android.navigation.a aVar6;
                int i4 = i2;
                b bVar3 = bVar;
                String text = null;
                text = null;
                text = null;
                switch (i4) {
                    case 0:
                        in.swiggy.android.mndutils.interfaces.g gVar = (in.swiggy.android.mndutils.interfaces.g) obj;
                        gVar.getClass();
                        if (gVar instanceof in.swiggy.android.mndutils.interfaces.b) {
                            in.swiggy.android.mndutils.interfaces.b bVar4 = (in.swiggy.android.mndutils.interfaces.b) gVar;
                            String str = bVar4.f57133a;
                            if (str != null && (StringsKt.K(str, "http", false) || StringsKt.K(str, "swiggy://", false) || StringsKt.K(str, "swiggydiners://", false) || StringsKt.K(str, "swiggyirctc://", false) || StringsKt.K(str, "toing://", false))) {
                                HashMap map = bVar4.b;
                                FragmentActivity fragmentActivity2 = bVar3.f41564g;
                                if (fragmentActivity2 != null) {
                                    Intent intent = new Intent(fragmentActivity2, (Class<?>) HomeActivity.class);
                                    intent.setAction("android.intent.action.VIEW");
                                    Uri uri = Uri.parse(str);
                                    intent.setData(uri != null ? e.b(uri, map) : null);
                                    intent.addFlags(603979776);
                                    in.swiggy.android.deeplink.c cVar2 = bVar3.b;
                                    if (cVar2 != null) {
                                        cVar2.a(intent, (AppCompatActivity) fragmentActivity2, true);
                                    }
                                }
                            }
                        } else if (gVar.equals(in.swiggy.android.mndutils.interfaces.c.f57134a)) {
                            FragmentActivity fragmentActivity3 = bVar3.f41564g;
                            if (fragmentActivity3 != null) {
                                bVar3.f41560c.getClass();
                                int i5 = LoginActivity.I;
                                in.swiggy.android.mxn_common.helpers.b.d(fragmentActivity3, "", false);
                            }
                        } else if (gVar instanceof in.swiggy.android.mndutils.interfaces.e) {
                            OfferAlertConfig offerAlertConfig = ((in.swiggy.android.mndutils.interfaces.e) gVar).f57136a;
                            FragmentActivity fragmentActivity4 = bVar3.f41564g;
                            if (fragmentActivity4 != null) {
                                OfferAlertDialogFragment.c2.getClass();
                                OfferAlertDialogFragment offerAlertDialogFragment = new OfferAlertDialogFragment();
                                offerAlertDialogFragment.Z1.O(offerAlertDialogFragment, OfferAlertDialogFragment.d2[0], offerAlertConfig);
                                q1 q1VarBeginTransaction = fragmentActivity4.getSupportFragmentManager().beginTransaction();
                                q1VarBeginTransaction.g(0, offerAlertDialogFragment, "OfferAlertDialog", 1);
                                q1VarBeginTransaction.f();
                            }
                        } else if (gVar instanceof f) {
                            in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar = ((f) gVar).f57137a;
                            FragmentActivity fragmentActivity5 = bVar3.f41564g;
                            if (fragmentActivity5 != null && (aVar5 = bVar3.f41560c) != null) {
                                aVar5.a(fragmentActivity5, fVar);
                            }
                        } else if (gVar instanceof in.swiggy.android.mndutils.interfaces.d) {
                            List list = ((in.swiggy.android.mndutils.interfaces.d) gVar).f57135a;
                            in.swiggy.android.analytics.gtm.b bVar5 = bVar3.f41559a;
                            FragmentActivity fragmentActivity6 = bVar3.f41564g;
                            list.getClass();
                            if (fragmentActivity6 != null) {
                                List list2 = list;
                                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(new Media("IMAGE", null, null, null, null, null, (String) it.next(), null, null, null, null, null, null, 8126, null));
                                }
                                Intent intent2 = new Intent(fragmentActivity6, (Class<?>) DineoutMenuActivity.class);
                                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                                CollectionsKt.A0(arrayList, arrayList2);
                                intent2.putParcelableArrayListExtra("menu_images", arrayList2);
                                fragmentActivity6.startActivity(intent2);
                            }
                        } else {
                            if (!(gVar instanceof in.swiggy.android.mndutils.interfaces.a)) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            PopUpDialog popUpDialog = ((in.swiggy.android.mndutils.interfaces.a) gVar).f57132a;
                            FragmentActivity fragmentActivity7 = bVar3.f41564g;
                            if (fragmentActivity7 != null) {
                                String title = (popUpDialog == null || (header2 = popUpDialog.getHeader()) == null) ? null : header2.getTitle();
                                String subtitle = (popUpDialog == null || (header = popUpDialog.getHeader()) == null) ? null : header.getSubtitle();
                                if (popUpDialog != null && (cta = popUpDialog.getCta()) != null && (cta2 = (CTA) CollectionsKt.W(0, cta)) != null) {
                                    text = cta2.getText();
                                }
                                CustomDialogV4 customDialogV4M = in.swiggy.android.commonsui.ui.fragment.e.M(1, title, subtitle, null, text, false, false, false, true, null, null, 28672);
                                customDialogV4M.Q = new com.google.android.exoplayer2.text.cea.i(fragmentActivity7, 27);
                                in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4M, fragmentActivity7.getSupportFragmentManager(), "dialog", false);
                            }
                        }
                        return Unit.f87273a;
                    default:
                        u4 u4Var = (u4) obj;
                        u4Var.getClass();
                        if (u4Var instanceof r0) {
                            r0 r0Var = (r0) u4Var;
                            String str2 = r0Var.f57366a;
                            if (utils.a.b(str2)) {
                                FragmentActivity fragmentActivity8 = bVar3.f41564g;
                                AppCompatActivity appCompatActivity = fragmentActivity8 instanceof AppCompatActivity ? (AppCompatActivity) fragmentActivity8 : null;
                                if (appCompatActivity != null && (aVar6 = bVar3.f41560c) != null) {
                                    aVar6.e(str2, appCompatActivity, false);
                                }
                            } else {
                                in.swiggy.android.discovery.services.b bVar6 = bVar3.f41561d;
                                if (bVar6 != null) {
                                    bVar6.a(str2, r0Var.b);
                                }
                            }
                        } else if ((u4Var instanceof c1) && (fragmentActivity = bVar3.f41564g) != null) {
                            in.swiggy.android.navigation.a aVar7 = bVar3.f41560c;
                            String str3 = ((c1) u4Var).f57239a;
                            aVar7.getClass();
                            str3.getClass();
                            int i6 = LoginActivity.I;
                            in.swiggy.android.mxn_common.helpers.b.d(fragmentActivity, str3, false);
                        }
                        return Unit.f87273a;
                }
            }
        }));
    }
}
