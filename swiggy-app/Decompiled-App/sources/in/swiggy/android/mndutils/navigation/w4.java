package in.swiggy.android.mndutils.navigation;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import in.swiggy.android.apputils.OFOAddressFormFieldsConfig;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;
import in.swiggy.android.feature.themedrop.ThemeDropPopupDialog;
import in.swiggy.android.fragments.OFOEntryPointBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.fragments.locationgps.LocationGPSHalfcardFragment;
import in.swiggy.android.locationhalfcard.LocationAddressHalfFragment;
import in.swiggy.android.mndutils.locationhalfcard.LocationGPSFragmentDataHolder;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.commons.listing.grid.model.PopupInfo;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x4 f57415a;
    public final in.swiggy.android.discovery.services.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LifecycleOwner f57416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f57417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mndutils.interfaces.s f57418e;

    public w4(x4 x4Var, in.swiggy.android.discovery.services.a aVar, LifecycleOwner lifecycleOwner, in.swiggy.android.cartkit.interfaces.a aVar2) {
        x4Var.getClass();
        aVar.getClass();
        lifecycleOwner.getClass();
        this.f57415a = x4Var;
        this.b = aVar;
        this.f57416c = lifecycleOwner;
        this.f57417d = aVar2;
        this.f57418e = x4Var.f57426a;
    }

    public final void a(u4 u4Var) throws Throwable {
        View viewZ;
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1;
        in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT4;
        in.swiggy.android.discovery.category.h hVarX3;
        in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT5;
        in.swiggy.android.discovery.category.c cVarS3;
        Window window;
        in.swiggy.android.commonapp.navigator.c cVarE;
        Boolean boolValueOf;
        in.swiggy.android.mvvm.home.viewmodel.w wVarW;
        if (u4Var instanceof z1) {
            this.f57418e.getClass();
            return;
        }
        int i2 = 1;
        View viewE = null;
        Integer numValueOf = null;
        if (u4Var instanceof b1) {
            in.swiggy.android.mndutils.interfaces.s sVar = this.f57418e;
            b1 b1Var = (b1) u4Var;
            in.swiggy.koordinates.addressDefaulting.models.i iVar = b1Var.f57232a;
            BusinessLine businessLine = b1Var.b;
            in.swiggy.android.discovery.services.o oVar = (in.swiggy.android.discovery.services.o) sVar;
            oVar.getClass();
            iVar.getClass();
            businessLine.getClass();
            Fragment fragment = oVar.f42409a;
            if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment)) {
                Fragment fragmentFindFragmentByTag = fragment.getChildFragmentManager().findFragmentByTag("LocationAddressHalfFragment");
                if ((fragmentFindFragmentByTag instanceof LocationAddressHalfFragment ? (LocationAddressHalfFragment) fragmentFindFragmentByTag : null) == null) {
                    LocationAddressHalfFragment locationAddressHalfFragment = new LocationAddressHalfFragment();
                    Bundle bundle = new Bundle();
                    in.swiggy.android.instamart_widgets.di.a.F(bundle, "extra_business_line", businessLine);
                    locationAddressHalfFragment.setArguments(bundle);
                    locationAddressHalfFragment.H1(false, false, false, true);
                    in.swiggy.android.dodineoutwidgets.di.a.M(locationAddressHalfFragment, fragment.getChildFragmentManager(), "LocationAddressHalfFragment", false);
                    return;
                }
                return;
            }
            return;
        }
        if (u4Var instanceof k0) {
            Fragment fragmentFindFragmentByTag2 = ((in.swiggy.android.discovery.services.o) this.f57418e).f42409a.getChildFragmentManager().findFragmentByTag("LocationAddressHalfFragment");
            LocationAddressHalfFragment locationAddressHalfFragment2 = fragmentFindFragmentByTag2 instanceof LocationAddressHalfFragment ? (LocationAddressHalfFragment) fragmentFindFragmentByTag2 : null;
            if (locationAddressHalfFragment2 != null) {
                locationAddressHalfFragment2.dismiss();
                return;
            }
            return;
        }
        if (u4Var instanceof d4) {
            in.swiggy.android.mndutils.interfaces.t tVar = ((in.swiggy.android.discovery.services.o) this.f57418e).E;
            if (tVar == null || (wVarW = ((in.swiggy.android.mvvm.home.services.o) tVar).w()) == null) {
                return;
            }
            wVarW.s5().b();
            return;
        }
        if (u4Var instanceof p1) {
            in.swiggy.android.mndutils.interfaces.s sVar2 = this.f57418e;
            BusinessLine businessLine2 = ((p1) u4Var).f57353a;
            in.swiggy.android.discovery.services.o oVar2 = (in.swiggy.android.discovery.services.o) sVar2;
            oVar2.getClass();
            businessLine2.getClass();
            if (oVar2.E() != null) {
                Fragment fragment2 = oVar2.f42409a;
                fragment2.getClass();
                in.swiggy.android.utils.c.s(fragment2, 145, false, false, businessLine2, 92);
                return;
            }
            return;
        }
        if (u4Var instanceof v0) {
            in.swiggy.android.mndutils.interfaces.s sVar3 = this.f57418e;
            v0 v0Var = (v0) u4Var;
            Function0 function0 = v0Var.f57403a;
            Function0 function1 = v0Var.b;
            Function0 function2 = v0Var.f57404c;
            in.swiggy.android.discovery.services.o oVar3 = (in.swiggy.android.discovery.services.o) sVar3;
            synchronized (oVar3) {
                try {
                    if (in.swiggy.android.dodineoutwidgets.di.a.z(oVar3.f42409a)) {
                        FragmentManager childFragmentManager = oVar3.f42409a.getChildFragmentManager();
                        childFragmentManager.getClass();
                        Fragment fragmentFindFragmentByTag3 = childFragmentManager.findFragmentByTag("LocationGPSHalfcardFragment");
                        if ((fragmentFindFragmentByTag3 instanceof LocationGPSHalfcardFragment ? (LocationGPSHalfcardFragment) fragmentFindFragmentByTag3 : null) == null) {
                            Object obj = oVar3.H().get();
                            obj.getClass();
                            SharedPreferences sharedPreferences = (SharedPreferences) obj;
                            int i3 = in.swiggy.android.mndutils.i.ic_unknown_location;
                            String string = sharedPreferences.getString("gps_off_two_steps_cta_primary_text", "Location permission is off");
                            String str = string == null ? "" : string;
                            String string2 = sharedPreferences.getString("gps_off_two_steps_cta_secondary_text", "Please grant us location permission for \n faster, more accurate deliveries");
                            String str2 = string2 == null ? "" : string2;
                            String string3 = sharedPreferences.getString("gps_off_two_steps_cta_positive_action_text", "Grant Location Permission");
                            String str3 = string3 == null ? "" : string3;
                            String string4 = sharedPreferences.getString("gps_off_two_steps_cta_negative_action_text", "Enter Location Manually");
                            LocationGPSFragmentDataHolder locationGPSFragmentDataHolder = new LocationGPSFragmentDataHolder(str, str2, i3, str3, string4 == null ? "" : string4, false);
                            LocationGPSHalfcardFragment locationGPSHalfcardFragmentA = in.swiggy.android.commonapp.navigator.e.A(LocationGPSHalfcardFragment.c2, locationGPSFragmentDataHolder, "GPS_OFF_TWO_STEPS", 4);
                            childFragmentManager.setFragmentResultListener("LocationGPSHalfcardFragment", oVar3.f42409a, new in.swiggy.android.discovery.services.g(locationGPSFragmentDataHolder, function0, function1, function2, 0));
                            in.swiggy.android.dodineoutwidgets.di.a.M(locationGPSHalfcardFragmentA, childFragmentManager, "LocationGPSHalfcardFragment", true);
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (u4Var instanceof h0) {
            Fragment fragmentFindFragmentByTag4 = ((in.swiggy.android.discovery.services.o) this.f57418e).f42409a.getChildFragmentManager().findFragmentByTag("LocationGPSHalfcardFragment");
            LocationGPSHalfcardFragment locationGPSHalfcardFragment = fragmentFindFragmentByTag4 instanceof LocationGPSHalfcardFragment ? (LocationGPSHalfcardFragment) fragmentFindFragmentByTag4 : null;
            if (locationGPSHalfcardFragment != null) {
                locationGPSHalfcardFragment.dismiss();
                return;
            }
            return;
        }
        if (u4Var instanceof h1) {
            in.swiggy.android.mndutils.interfaces.s sVar4 = this.f57418e;
            h1 h1Var = (h1) u4Var;
            Address address = h1Var.f57289a;
            OperationType operationType = h1Var.b;
            kotlin.jvm.functions.c cVar = h1Var.f57290c;
            BusinessLine businessLine3 = h1Var.f57291d;
            in.swiggy.android.discovery.services.o oVar4 = (in.swiggy.android.discovery.services.o) sVar4;
            oVar4.getClass();
            address.getClass();
            operationType.getClass();
            businessLine3.getClass();
            Fragment fragment3 = oVar4.f42409a;
            if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment3)) {
                Fragment fragmentFindFragmentByTag5 = fragment3.getChildFragmentManager().findFragmentByTag("OFOEntryPointBottomDialogFragment");
                if ((fragmentFindFragmentByTag5 instanceof OFOEntryPointBottomDialogFragment ? (OFOEntryPointBottomDialogFragment) fragmentFindFragmentByTag5 : null) == null) {
                    OFOEntryPointBottomDialogFragment.g2.getClass();
                    OFOEntryPointBottomDialogFragment oFOEntryPointBottomDialogFragment = new OFOEntryPointBottomDialogFragment();
                    in.swiggy.android.commonapp.navigator.e eVar = oFOEntryPointBottomDialogFragment.a2;
                    kotlin.reflect.k[] kVarArr = OFOEntryPointBottomDialogFragment.h2;
                    eVar.O(oFOEntryPointBottomDialogFragment, kVarArr[0], address);
                    oFOEntryPointBottomDialogFragment.b2.O(oFOEntryPointBottomDialogFragment, kVarArr[1], operationType);
                    oFOEntryPointBottomDialogFragment.c2.O(oFOEntryPointBottomDialogFragment, kVarArr[2], "home");
                    oFOEntryPointBottomDialogFragment.e2.O(oFOEntryPointBottomDialogFragment, kVarArr[3], businessLine3);
                    dagger.b bVar = oVar4.u;
                    if (bVar == null) {
                        Intrinsics.l("ofoEntryPointBottomDialogFragmentMembersInjector");
                        throw null;
                    }
                    bVar.injectMembers(oFOEntryPointBottomDialogFragment);
                    in.swiggy.android.utils.w.f68107g = true;
                    oFOEntryPointBottomDialogFragment.f2 = cVar;
                    FragmentManager childFragmentManager2 = fragment3.getChildFragmentManager();
                    childFragmentManager2.getClass();
                    in.swiggy.android.dodineoutwidgets.di.a.M(oFOEntryPointBottomDialogFragment, childFragmentManager2, "OFOEntryPointBottomDialogFragment", true);
                    return;
                }
                return;
            }
            return;
        }
        if (u4Var instanceof t) {
            Fragment fragmentFindFragmentByTag6 = ((in.swiggy.android.discovery.services.o) this.f57418e).f42409a.getChildFragmentManager().findFragmentByTag("OFOEntryPointBottomDialogFragment");
            OFOEntryPointBottomDialogFragment oFOEntryPointBottomDialogFragment2 = fragmentFindFragmentByTag6 instanceof OFOEntryPointBottomDialogFragment ? (OFOEntryPointBottomDialogFragment) fragmentFindFragmentByTag6 : null;
            if (oFOEntryPointBottomDialogFragment2 != null) {
                oFOEntryPointBottomDialogFragment2.d2 = false;
            }
            if (oFOEntryPointBottomDialogFragment2 != null) {
                oFOEntryPointBottomDialogFragment2.dismiss();
                return;
            }
            return;
        }
        if (u4Var instanceof o1) {
            in.swiggy.android.mndutils.interfaces.s sVar5 = this.f57418e;
            o1 o1Var = (o1) u4Var;
            Address address2 = o1Var.f57345a;
            OperationType operationType2 = o1Var.b;
            kotlin.jvm.functions.c cVar2 = o1Var.f57346c;
            BusinessLine businessLine4 = o1Var.f57347d;
            in.swiggy.android.discovery.services.o oVar5 = (in.swiggy.android.discovery.services.o) sVar5;
            oVar5.getClass();
            address2.getClass();
            operationType2.getClass();
            businessLine4.getClass();
            in.swiggy.android.commonapp.navigator.c cVarE2 = oVar5.E();
            if (cVarE2 != null) {
                Fragment fragment4 = oVar5.f42409a;
                fragment4.getClass();
                if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment4)) {
                    Fragment fragmentFindFragmentByTag7 = fragment4.getChildFragmentManager().findFragmentByTag("SaveRecipientDetailsBottomDialogFragment");
                    if ((fragmentFindFragmentByTag7 instanceof SaveRecipientDetailsBottomDialogFragment ? (SaveRecipientDetailsBottomDialogFragment) fragmentFindFragmentByTag7 : null) == null) {
                        SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragmentX = in.swiggy.android.commonapp.navigator.a.x(SaveRecipientDetailsBottomDialogFragment.i2, address2, operationType2, businessLine4, 4);
                        dagger.b bVar2 = cVarE2.f31355g;
                        if (bVar2 == null) {
                            Intrinsics.l("saveRecipientDetailsBottomDialogFragmentMembersInjector");
                            throw null;
                        }
                        bVar2.injectMembers(saveRecipientDetailsBottomDialogFragmentX);
                        saveRecipientDetailsBottomDialogFragmentX.d2 = cVar2;
                        FragmentManager childFragmentManager3 = fragment4.getChildFragmentManager();
                        childFragmentManager3.getClass();
                        in.swiggy.android.dodineoutwidgets.di.a.M(saveRecipientDetailsBottomDialogFragmentX, childFragmentManager3, "SaveRecipientDetailsBottomDialogFragment", true);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (u4Var instanceof t1) {
            in.swiggy.android.mndutils.interfaces.s sVar6 = this.f57418e;
            t1 t1Var = (t1) u4Var;
            PopupInfo popupInfo = t1Var.f57384a;
            String str4 = t1Var.b;
            in.swiggy.android.discovery.services.o oVar6 = (in.swiggy.android.discovery.services.o) sVar6;
            oVar6.getClass();
            str4.getClass();
            Fragment fragment5 = oVar6.f42409a;
            DiscoveryFragment discoveryFragment = fragment5 instanceof DiscoveryFragment ? (DiscoveryFragment) fragment5 : null;
            if (discoveryFragment == null || (cVarE = oVar6.E()) == null || !in.swiggy.android.dodineoutwidgets.di.a.z(discoveryFragment)) {
                return;
            }
            HomeActivity homeActivityQ = in.swiggy.android.widget.list.expandable.cta.di.a.Q(discoveryFragment);
            in.swiggy.android.mndutils.interfaces.t tVar2 = homeActivityQ != null ? (in.swiggy.android.mndutils.interfaces.t) homeActivityQ.u1().get() : null;
            Boolean boolValueOf2 = tVar2 != null ? Boolean.valueOf(((in.swiggy.android.mvvm.home.services.o) tVar2).f57674a.hasWindowFocus()) : null;
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.e(boolValueOf2, bool)) {
                View view = discoveryFragment.getView();
                if (Intrinsics.e(view != null ? Boolean.valueOf(view.hasWindowFocus()) : null, bool)) {
                    if (tVar2 != null) {
                        Fragment fragmentFindFragmentByTag8 = ((in.swiggy.android.mvvm.home.services.o) tVar2).f57674a.getSupportFragmentManager().findFragmentByTag("FloatingVideoFragment");
                        boolValueOf = fragmentFindFragmentByTag8 == null ? Boolean.FALSE : Boolean.valueOf(fragmentFindFragmentByTag8.isVisible());
                    } else {
                        boolValueOf = null;
                    }
                    if (com.facebook.appevents.j.C(boolValueOf)) {
                        FragmentManager childFragmentManager4 = discoveryFragment.getChildFragmentManager();
                        ThemeDropPopupDialog.f2.getClass();
                        String str5 = ThemeDropPopupDialog.h2;
                        Fragment fragmentFindFragmentByTag9 = childFragmentManager4.findFragmentByTag(str5);
                        if ((fragmentFindFragmentByTag9 instanceof ThemeDropPopupDialog ? (ThemeDropPopupDialog) fragmentFindFragmentByTag9 : null) == null) {
                            ThemeDropPopupDialog themeDropPopupDialog = new ThemeDropPopupDialog();
                            in.swiggy.android.commonapp.navigator.a aVar = themeDropPopupDialog.d2;
                            kotlin.reflect.k[] kVarArr2 = ThemeDropPopupDialog.g2;
                            aVar.C(themeDropPopupDialog, kVarArr2[0], popupInfo);
                            themeDropPopupDialog.e2.C(themeDropPopupDialog, kVarArr2[1], str4);
                            dagger.b bVar3 = cVarE.f31354f;
                            if (bVar3 == null) {
                                Intrinsics.l("themeDropPopupDialogMembersInjector");
                                throw null;
                            }
                            bVar3.injectMembers(themeDropPopupDialog);
                            in.swiggy.android.dodineoutwidgets.di.a.M(themeDropPopupDialog, discoveryFragment.getChildFragmentManager(), str5, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (u4Var instanceof n1) {
            in.swiggy.android.mndutils.interfaces.s sVar7 = this.f57418e;
            n1 n1Var = (n1) u4Var;
            List list = n1Var.f57337a;
            String str6 = n1Var.b;
            int i4 = n1Var.f57338c;
            in.swiggy.android.discovery.services.o oVar7 = (in.swiggy.android.discovery.services.o) sVar7;
            oVar7.getClass();
            list.getClass();
            str6.getClass();
            in.swiggy.android.commonapp.navigator.c cVarE3 = oVar7.E();
            if (cVarE3 != null) {
                Fragment fragment6 = oVar7.f42409a;
                fragment6.getClass();
                if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment6)) {
                    FragmentManager childFragmentManager5 = fragment6.getChildFragmentManager();
                    FtuePopupDialog.f2.getClass();
                    String str7 = FtuePopupDialog.h2;
                    if (childFragmentManager5.findFragmentByTag(str7) == null) {
                        FtuePopupDialog ftuePopupDialogT = in.swiggy.android.commonapp.navigator.a.t(str6, i4, list);
                        dagger.b bVar4 = cVarE3.f31351c;
                        if (bVar4 == null) {
                            Intrinsics.l("restoWarningPopupMembersInjector");
                            throw null;
                        }
                        bVar4.injectMembers(ftuePopupDialogT);
                        in.swiggy.android.dodineoutwidgets.di.a.M(ftuePopupDialogT, fragment6.getChildFragmentManager(), str7, true);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (u4Var instanceof b) {
            in.swiggy.android.mndutils.interfaces.s sVar8 = this.f57418e;
            b bVar5 = (b) u4Var;
            Address address3 = bVar5.f57230a;
            BusinessLine businessLine5 = bVar5.b;
            in.swiggy.android.discovery.services.o oVar8 = (in.swiggy.android.discovery.services.o) sVar8;
            oVar8.getClass();
            address3.getClass();
            businessLine5.getClass();
            if (oVar8.E() != null) {
                Fragment fragment7 = oVar8.f42409a;
                fragment7.getClass();
                in.swiggy.android.utils.c.l(fragment7, new OFOAddressFormFieldsConfig(new AddressFormConfiguration(false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 16383, null), "ofo-add-address", new SearchedLocationUiDataConfiguration(address3.getArea(), ""), false, null), 149, address3.t1(), businessLine5);
                return;
            }
            return;
        }
        if (u4Var instanceof c0) {
            in.swiggy.android.mndutils.interfaces.s sVar9 = this.f57418e;
            Function1 function3 = ((c0) u4Var).f57238a;
            in.swiggy.android.discovery.services.o oVar9 = (in.swiggy.android.discovery.services.o) sVar9;
            oVar9.getClass();
            in.swiggy.android.mndutils.interfaces.t tVar3 = oVar9.E;
            if (tVar3 != null) {
                in.swiggy.android.mvvm.home.services.o oVar10 = (in.swiggy.android.mvvm.home.services.o) tVar3;
                String str8 = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar10.p().get())).b;
                in.swiggy.android.overlay.handler.b bVar6 = (in.swiggy.android.overlay.handler.b) oVar10.q().get();
                if (com.facebook.appevents.cloudbridge.c.D(str8)) {
                    bVar6.getClass();
                    i2 = 0;
                } else if (com.facebook.appevents.cloudbridge.c.C(str8)) {
                    bVar6.getClass();
                } else {
                    oVar10.j();
                    if (in.swiggy.android.apputils.bottombar.c.a(str8)) {
                        bVar6.getClass();
                        i2 = 3;
                    } else {
                        oVar10.j();
                        if (in.swiggy.android.apputils.bottombar.c.b(str8)) {
                            bVar6.getClass();
                            i2 = 2;
                        } else {
                            dagger.a aVar2 = oVar10.T;
                            if (aVar2 == null) {
                                Intrinsics.l("dinersLinkResolver");
                                throw null;
                            }
                            if (((DinersLinkResolver) aVar2.get()).resolve(str8)) {
                                bVar6.getClass();
                                i2 = 4;
                            } else {
                                i2 = -1;
                            }
                        }
                    }
                }
                numValueOf = Integer.valueOf(i2);
            }
            function3.invoke(Integer.valueOf(numValueOf != null ? numValueOf.intValue() : -1));
            return;
        }
        if (u4Var instanceof f) {
            in.swiggy.android.mndutils.interfaces.s sVar10 = this.f57418e;
            String str9 = ((f) u4Var).f57262a;
            in.swiggy.android.discovery.services.o oVar11 = (in.swiggy.android.discovery.services.o) sVar10;
            oVar11.getClass();
            AppCompatActivity appCompatActivityO = in.swiggy.android.widget.list.expandable.cta.di.a.O(oVar11.f42409a);
            if (appCompatActivityO != null) {
                ((in.swiggy.android.feature.rating.b) ((in.swiggy.android.ratingkit.interfaces.a) oVar11.f42410c.get())).a(appCompatActivityO, str9);
                return;
            }
            return;
        }
        if (u4Var instanceof g3) {
            in.swiggy.android.mndutils.interfaces.s sVar11 = this.f57418e;
            BusinessLine businessLine6 = ((g3) u4Var).f57285a;
            in.swiggy.android.discovery.services.o oVar12 = (in.swiggy.android.discovery.services.o) sVar11;
            oVar12.getClass();
            businessLine6.getClass();
            Fragment fragment8 = oVar12.f42409a;
            FragmentActivity fragmentActivityRequireActivity = fragment8.requireActivity();
            HomeActivity homeActivity = fragmentActivityRequireActivity instanceof HomeActivity ? (HomeActivity) fragmentActivityRequireActivity : null;
            boolean z = fragment8 instanceof DiscoveryFragment ? ((in.swiggy.android.discovery.pageviewmodels.k) ((DiscoveryFragment) fragment8).u1()).t4().g3.b : false;
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar7 = oVar12.y;
            if (bVar7 == null) {
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            }
            if (((in.swiggy.android.discovery.datamanager.c) bVar7).q() || z) {
                return;
            }
            if (homeActivity != null && (window = homeActivity.getWindow()) != null) {
                window.setNavigationBarColor(0);
            }
            if (homeActivity == null || (wVarV1 = homeActivity.v1()) == null || (c0VarT4 = wVarV1.T4()) == null || (hVarX3 = c0VarT4.X3()) == null) {
                return;
            }
            hVarX3.a4(businessLine6);
            in.swiggy.android.mvvm.home.viewmodel.w wVarV2 = homeActivity.v1();
            if (wVarV2 == null || (c0VarT5 = wVarV2.T4()) == null || (cVarS3 = c0VarT5.S3()) == null || !hVarX3.T.b) {
                return;
            }
            cVarS3.n = false;
            return;
        }
        if (u4Var instanceof w2) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).A0(((w2) u4Var).f57412a);
            return;
        }
        if (u4Var instanceof y1) {
            FragmentActivity activity = ((in.swiggy.android.discovery.services.o) this.f57418e).f42409a.getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        if (u4Var instanceof j3) {
            in.swiggy.android.mndutils.interfaces.s sVar12 = this.f57418e;
            in.swiggy.android.mndutils.model.e eVar2 = ((j3) u4Var).f57307a;
            HomeActivity homeActivityQ2 = in.swiggy.android.widget.list.expandable.cta.di.a.Q(((in.swiggy.android.discovery.services.o) sVar12).f42409a);
            if (homeActivityQ2 != null) {
                homeActivityQ2.M1(eVar2);
                return;
            }
            return;
        }
        if (u4Var instanceof a0) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).B(false);
            return;
        }
        if (u4Var instanceof p3) {
            HomeActivity homeActivityQ3 = in.swiggy.android.widget.list.expandable.cta.di.a.Q(((in.swiggy.android.discovery.services.o) this.f57418e).f42409a);
            if (homeActivityQ3 != null) {
                homeActivityQ3.N1(null, null);
                return;
            }
            return;
        }
        if (u4Var instanceof j0) {
            HomeActivity homeActivityQ4 = in.swiggy.android.widget.list.expandable.cta.di.a.Q(((in.swiggy.android.discovery.services.o) this.f57418e).f42409a);
            if (homeActivityQ4 != null) {
                homeActivityQ4.v1().q = false;
                homeActivityQ4.v1().Z5(8);
                return;
            }
            return;
        }
        if (u4Var instanceof o3) {
            HomeActivity homeActivityQ5 = in.swiggy.android.widget.list.expandable.cta.di.a.Q(((in.swiggy.android.discovery.services.o) this.f57418e).f42409a);
            if (homeActivityQ5 != null) {
                homeActivityQ5.K1();
                return;
            }
            return;
        }
        if (u4Var instanceof r0) {
            r0 r0Var = (r0) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).Q(r0Var.f57366a, r0Var.f57367c, r0Var.b);
            return;
        }
        if (u4Var instanceof t0) {
            t0 t0Var = (t0) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).R(t0Var.f57382a, t0Var.b, t0Var.f57383c);
            return;
        }
        if (u4Var instanceof u0) {
            u0 u0Var = (u0) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).S(u0Var.f57393f, u0Var.f57395h, u0Var.f57391d, u0Var.f57389a, u0Var.f57390c, u0Var.f57394g, u0Var.b, u0Var.f57392e);
            return;
        }
        if (u4Var instanceof e4) {
            e4 e4Var = (e4) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).U0(e4Var.f57258a, e4Var.d(), e4Var.c(), e4Var.a(), e4Var.b());
            return;
        }
        if (u4Var instanceof i2) {
            i2 i2Var = (i2) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).l0(i2Var.b(), i2Var.a(), false);
            return;
        }
        if (u4Var instanceof i) {
            i iVar2 = (i) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).n(iVar2.b(), iVar2.a());
            return;
        }
        if (u4Var instanceof u3) {
            u3 u3Var = (u3) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).W(u3Var.a(), u3Var.d(), u3Var.e(), u3Var.b(), u3Var.c());
            return;
        }
        if (u4Var instanceof a2) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).e0();
            return;
        }
        if (u4Var instanceof g) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).k();
            return;
        }
        if (u4Var instanceof e) {
            e eVar3 = (e) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).i(eVar3.b(), eVar3.a(), eVar3.c());
            return;
        }
        if (u4Var instanceof d) {
            d dVar = (d) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).g(dVar.c(), dVar.a(), dVar.b());
            return;
        }
        if (u4Var instanceof f0) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).L();
            return;
        }
        if (u4Var instanceof a) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).d(((a) u4Var).a());
            return;
        }
        if (u4Var instanceof r4) {
            r4 r4Var = (r4) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).h1(r4Var.d(), r4Var.b(), r4Var.c(), r4Var.a());
            return;
        }
        if (u4Var instanceof c3) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).H0(((c3) u4Var).a());
            return;
        }
        if (u4Var instanceof e0) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).K();
            return;
        }
        if (u4Var instanceof v) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).w(((v) u4Var).a());
            return;
        }
        if (u4Var instanceof c4) {
            in.swiggy.android.mndutils.interfaces.s sVar13 = this.f57418e;
            in.swiggy.dls.componentkit.snackbar.datamodels.g gVarA = ((c4) u4Var).a();
            in.swiggy.android.discovery.services.o oVar13 = (in.swiggy.android.discovery.services.o) sVar13;
            oVar13.getClass();
            gVarA.getClass();
            in.swiggy.android.mndutils.interfaces.r rVar = (in.swiggy.android.mndutils.interfaces.r) oVar13.b.get();
            in.swiggy.android.mndutils.interfaces.t tVar4 = oVar13.E;
            if (tVar4 != null && (viewZ = in.swiggy.android.foodcartcommons.services.c.z((in.swiggy.android.mvvm.home.services.o) tVar4)) != null) {
                viewE = viewZ;
            } else if (tVar4 != null) {
                viewE = ((in.swiggy.android.mvvm.home.services.o) tVar4).b.e();
            }
            rVar.j(gVarA, viewE);
            return;
        }
        if (u4Var instanceof e3) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).I0(((e3) u4Var).a());
            return;
        }
        if (u4Var instanceof u) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).v();
            return;
        }
        if (u4Var instanceof c) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).f(((c) u4Var).a());
            return;
        }
        if (u4Var instanceof f3) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).J0(((f3) u4Var).a());
            return;
        }
        if (u4Var instanceof b4) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).T0(((b4) u4Var).a());
            return;
        }
        if (u4Var instanceof z2) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).E0(((z2) u4Var).a());
            return;
        }
        if (u4Var instanceof m4) {
            m4 m4Var = (m4) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).a1(m4Var.c(), m4Var.b(), m4Var.a());
            return;
        }
        if (u4Var instanceof k2) {
            k2 k2Var = (k2) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).m0(k2Var.c(), k2Var.b(), k2Var.a());
            return;
        }
        if (u4Var instanceof n4) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).b1();
            return;
        }
        if (u4Var instanceof g4) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).W0(((g4) u4Var).a());
            return;
        }
        if (u4Var instanceof k4) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).Y0(((k4) u4Var).a());
            return;
        }
        if (u4Var instanceof d3) {
            this.b.o(((d3) u4Var).a());
            return;
        }
        if (u4Var instanceof x2) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).B0(((x2) u4Var).a());
            return;
        }
        if (u4Var instanceof l0) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).O(((l0) u4Var).a());
            return;
        }
        if (u4Var instanceof h4) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).X0();
            return;
        }
        if (u4Var instanceof l1) {
            l1 l1Var = (l1) u4Var;
            in.swiggy.android.mndutils.interfaces.s.a(this.f57418e, l1Var.a(), false, l1Var.b());
            return;
        }
        if (u4Var instanceof a4) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).S0();
            return;
        }
        if (u4Var instanceof r2) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).u0(((r2) u4Var).a());
            return;
        }
        if (u4Var instanceof s2) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).v0(((s2) u4Var).a());
            return;
        }
        if (u4Var instanceof v2) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).y0(((v2) u4Var).a());
            return;
        }
        if (u4Var instanceof a1) {
            a1 a1Var = (a1) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).V(a1Var.a(), a1Var.b());
            return;
        }
        if (u4Var instanceof s) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).u();
            return;
        }
        if (u4Var instanceof s3) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).O0();
            return;
        }
        if (u4Var instanceof n2) {
            n2 n2Var = (n2) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).o0(n2Var.b(), n2Var.c(), n2Var.a());
            return;
        }
        if (u4Var instanceof z) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).A();
            return;
        }
        if (u4Var instanceof q4) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).e1();
            return;
        }
        if (u4Var instanceof p4) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).d1();
            return;
        }
        if (u4Var instanceof m) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).s();
            return;
        }
        if (u4Var instanceof b0) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).D(((b0) u4Var).a());
            return;
        }
        if (u4Var instanceof l) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).q();
            return;
        }
        if (u4Var instanceof y3) {
            in.swiggy.android.cartkit.interfaces.a aVar3 = this.f57417d;
            if (aVar3 != null) {
                y3 y3Var = (y3) u4Var;
                this.b.p(y3Var.c(), y3Var.a(), y3Var.d(), aVar3, true, y3Var.b());
                return;
            }
            return;
        }
        if (u4Var instanceof q0) {
            q0 q0Var = (q0) u4Var;
            in.swiggy.android.discovery.services.a.b(this.b, q0Var.b(), q0Var.a());
            return;
        }
        if (u4Var instanceof m1) {
            m1 m1Var = (m1) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).a0(m1Var.c(), m1Var.a(), "explore", m1Var.d(), m1Var.e(), m1Var.b());
            return;
        }
        if (u4Var instanceof y2) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).C0(((y2) u4Var).a());
            return;
        }
        if (u4Var instanceof s4) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).k1("IM_SLA", ((s4) u4Var).a());
            return;
        }
        if (u4Var instanceof t3) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).P0();
            return;
        }
        if (u4Var instanceof x0) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).T(false);
            return;
        }
        if (u4Var instanceof y0) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).U(((y0) u4Var).a());
            return;
        }
        if (u4Var instanceof w) {
            w wVar = (w) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).x(wVar.b(), wVar.a());
            return;
        }
        if (u4Var instanceof x) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).y(((x) u4Var).a());
            return;
        }
        if (u4Var instanceof h2) {
            h2 h2Var = (h2) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).k0(h2Var.a(), h2Var.b(), h2Var.c());
            return;
        }
        if (u4Var instanceof g1) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).Y(((g1) u4Var).a());
            return;
        }
        if (u4Var instanceof w3) {
            w3 w3Var = (w3) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).R0(w3Var.a(), w3Var.b(), w3Var.c());
            return;
        }
        if (u4Var instanceof w1) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).j1(((w1) u4Var).a());
            return;
        }
        if (u4Var instanceof g0) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).M(((g0) u4Var).a());
            return;
        }
        if (u4Var instanceof d0) {
            d0 d0Var = (d0) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).J(d0Var.c(), d0Var.a(), d0Var.b());
            return;
        }
        if (u4Var instanceof q2) {
            q2 q2Var = (q2) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).j(q2Var.b(), q2Var.d(), q2Var.a(), q2Var.c());
            return;
        }
        if (u4Var instanceof l3) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).L0(((l3) u4Var).a());
            return;
        }
        if (u4Var instanceof i0) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).N();
            return;
        }
        if (u4Var instanceof r1) {
            r1 r1Var = (r1) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).g0(r1Var.b(), r1Var.a(), null);
            return;
        }
        if (u4Var instanceof m2) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).n0(((m2) u4Var).a());
            return;
        }
        if (u4Var instanceof y) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).z(((y) u4Var).a());
            return;
        }
        if (u4Var instanceof o4) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).c1();
            return;
        }
        if (u4Var instanceof j2) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).d0();
            return;
        }
        if (u4Var instanceof f4) {
            f4 f4Var = (f4) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).V0(f4Var.c(), f4Var.f(), f4Var.h(), f4Var.e(), f4Var.a(), f4Var.b(), f4Var.g(), f4Var.d());
            return;
        }
        if (u4Var instanceof e1) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).X(((e1) u4Var).a());
            return;
        }
        if (u4Var instanceof v3) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).Q0(((v3) u4Var).a());
            return;
        }
        if (u4Var instanceof j1) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).Z(((j1) u4Var).a());
            return;
        }
        if (u4Var instanceof t4) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).l1(((t4) u4Var).a());
            return;
        }
        if (u4Var instanceof h3) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).K0();
            return;
        }
        if (u4Var instanceof o0) {
            ((in.swiggy.android.feature.dineout.loyalty.a) ((o0) u4Var).a()).invoke(((in.swiggy.android.discovery.services.o) this.f57418e).F());
            return;
        }
        if (u4Var instanceof q) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).i1(((q) u4Var).a());
            return;
        }
        if (u4Var instanceof u2) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).w0(((u2) u4Var).a());
            return;
        }
        if (u4Var instanceof p) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).f1(((p) u4Var).a(), true);
            return;
        }
        if (u4Var instanceof j4) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).p0();
            return;
        }
        if (u4Var instanceof m3) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).M0();
            return;
        }
        if (u4Var instanceof k) {
            k kVar = (k) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).p(kVar.b(), kVar.a());
            return;
        }
        if (u4Var instanceof h) {
            ((in.swiggy.android.discovery.pageviewmodels.t) ((h) u4Var).a()).invoke(Boolean.valueOf(((in.swiggy.android.discovery.services.o) this.f57418e).l()));
            return;
        }
        if (u4Var instanceof n0) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).c0(((n0) u4Var).a());
            return;
        }
        if (u4Var instanceof l2) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).x0(((l2) u4Var).a());
            return;
        }
        if (u4Var instanceof n) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).t();
            return;
        }
        if (u4Var instanceof r3) {
            r3 r3Var = (r3) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).j0(r3Var.c(), r3Var.a(), r3Var.b());
            return;
        }
        if (u4Var instanceof l4) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).Z0(((l4) u4Var).a());
            return;
        }
        if (u4Var instanceof a3) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).F0();
            return;
        }
        if (u4Var instanceof b3) {
            b3 b3Var = (b3) u4Var;
            ((in.swiggy.android.discovery.services.o) this.f57418e).G0(b3Var.a(), b3Var.c(), b3Var.b());
        } else if (u4Var instanceof j) {
            ((in.swiggy.android.discovery.services.o) this.f57418e).o(((j) u4Var).a());
        }
    }

    public final void b(MutableLiveData mutableLiveData) {
        mutableLiveData.getClass();
        mutableLiveData.observe(this.f57416c, new in.swiggy.android.commons.utils.m(new v4(this, 0)));
    }

    public final void c(MediatorLiveData mediatorLiveData) {
        mediatorLiveData.getClass();
        mediatorLiveData.observe(this.f57416c, new in.swiggy.android.commons.utils.m(new v4(this, 3)));
    }

    public final void d(LiveData liveData) {
        liveData.getClass();
        liveData.observe(this.f57416c, new in.swiggy.android.commons.utils.m(new v4(this, 2)));
    }

    public final void e(LiveData liveData) {
        liveData.getClass();
        liveData.observe(this.f57416c, new in.swiggy.android.commons.utils.m(new v4(this, 1)));
    }

    public final void f(MediatorLiveData mediatorLiveData) {
        mediatorLiveData.getClass();
        mediatorLiveData.observe(this.f57416c, new in.swiggy.android.commons.utils.m(new DiscoveryFragmentNavigator$listenToFloatyEventHandler$1(1, this, w4.class, "handleDiscoveryEvent", "handleDiscoveryEvent(Lin/swiggy/android/mndutils/navigation/DiscoveryEventHandler;)V", 0)));
    }

    public final void g(LiveData liveData) {
        liveData.observe(this.f57416c, new in.swiggy.android.commons.utils.m(new v4(this, 5)));
    }

    public final void h(MediatorLiveData mediatorLiveData) {
        mediatorLiveData.getClass();
        mediatorLiveData.observe(this.f57416c, new in.swiggy.android.commons.utils.m(new v4(this, 4)));
    }

    public final void i(MediatorLiveData mediatorLiveData) {
        mediatorLiveData.getClass();
        mediatorLiveData.observe(this.f57416c, new in.swiggy.android.commons.utils.m(new v4(this, 6)));
    }

    public /* synthetic */ w4(x4 x4Var, in.swiggy.android.discovery.services.a aVar, LifecycleOwner lifecycleOwner) {
        this(x4Var, aVar, lifecycleOwner, null);
    }
}
