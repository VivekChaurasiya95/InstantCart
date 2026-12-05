package in.swiggy.android.dagger;

import android.content.Intent;
import android.os.Bundle;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.view.fullscreenvideo.FullScreenVideoActivityV2;
import in.swiggy.android.dash.additionaldetail.AdditionalDetailFragment;
import in.swiggy.android.dash.alternativeselection.AlternativeSelectionFragment;
import in.swiggy.android.dash.bulletText.BulletTextFragment;
import in.swiggy.android.dash.expandedImage.ExpandedImageFragment;
import in.swiggy.android.dash.itemdetail.ItemDetailFragment;
import in.swiggy.android.dash.photosdetailbottomsheet.PhotosDetailFragment;
import in.swiggy.android.dash.tracking.bottomsheet.CalloutBottomSheetFragment;
import in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.ExclusivityCommsBottomSheetFragment;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import in.swiggy.android.tejas.feature.timeline.model.ItemInfo;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40086a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.android.b f40087c;

    public /* synthetic */ p(dagger.android.b bVar, int i2, int i3) {
        this.f40086a = i3;
        this.f40087c = bVar;
        this.b = i2;
    }

    @Override // javax.inject.a
    public final Object get() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String string;
        ArrayList<String> stringArrayList;
        ArrayList parcelableArrayList;
        int i2 = this.f40086a;
        int i3 = this.b;
        dagger.android.b bVar = this.f40087c;
        switch (i2) {
            case 0:
                AdditionalDetailFragment additionalDetailFragment = (AdditionalDetailFragment) ((q) bVar).f40162e;
                if (i3 == 0) {
                    additionalDetailFragment.getClass();
                    Bundle arguments = additionalDetailFragment.getArguments();
                    if (arguments != null) {
                        return arguments.getString("arg_package_price");
                    }
                    return null;
                }
                if (i3 == 1) {
                    additionalDetailFragment.getClass();
                    Bundle arguments2 = additionalDetailFragment.getArguments();
                    if (arguments2 != null) {
                        return arguments2.getString("arg_additional_text");
                    }
                    return null;
                }
                if (i3 != 2) {
                    defpackage.e.d(i3);
                    return null;
                }
                additionalDetailFragment.getClass();
                Bundle arguments3 = additionalDetailFragment.getArguments();
                if (arguments3 != null) {
                    return arguments3.getString("arg_image_ID");
                }
                return null;
            case 1:
                AlternativeSelectionFragment alternativeSelectionFragment = (AlternativeSelectionFragment) ((x) bVar).f40522d;
                if (i3 == 0) {
                    alternativeSelectionFragment.getClass();
                    Bundle arguments4 = alternativeSelectionFragment.getArguments();
                    if (arguments4 != null) {
                        return arguments4.getParcelableArrayList("arg_dash_item_list");
                    }
                    return null;
                }
                if (i3 == 1) {
                    alternativeSelectionFragment.getClass();
                    Bundle arguments5 = alternativeSelectionFragment.getArguments();
                    if (arguments5 != null) {
                        return (DashItem) arguments5.getParcelable("arg_dash_item");
                    }
                    return null;
                }
                if (i3 == 2) {
                    alternativeSelectionFragment.getClass();
                    Bundle arguments6 = alternativeSelectionFragment.getArguments();
                    if (arguments6 != null) {
                        return arguments6.getString("arg_order_job_id");
                    }
                    return null;
                }
                if (i3 != 3) {
                    if (i3 == 4) {
                        in.swiggy.android.tejas.feature.statusupdate.b bVar2 = in.swiggy.android.tejas.feature.statusupdate.b.INSTANCE;
                        return new in.swiggy.android.tejas.transformer.b();
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                alternativeSelectionFragment.getClass();
                Bundle arguments7 = alternativeSelectionFragment.getArguments();
                if (arguments7 != null) {
                    return arguments7.getString("arg_de_contact");
                }
                return null;
            case 2:
                BulletTextFragment bulletTextFragment = (BulletTextFragment) ((a0) bVar).b;
                if (i3 == 0) {
                    bulletTextFragment.getClass();
                    Bundle arguments8 = bulletTextFragment.getArguments();
                    return (arguments8 == null || (string = arguments8.getString("arg_title")) == null) ? "" : string;
                }
                if (i3 != 1) {
                    defpackage.e.d(i3);
                    return null;
                }
                bulletTextFragment.getClass();
                Bundle arguments9 = bulletTextFragment.getArguments();
                return (arguments9 == null || (stringArrayList = arguments9.getStringArrayList("arg_bullet_text_list")) == null) ? kotlin.collections.a0.e("") : stringArrayList;
            case 3:
                CalloutBottomSheetFragment calloutBottomSheetFragment = (CalloutBottomSheetFragment) ((a0) bVar).b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        calloutBottomSheetFragment.getClass();
                        return new in.swiggy.android.dash.tracking.bottomsheet.b(calloutBottomSheetFragment);
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                calloutBottomSheetFragment.getClass();
                Bundle arguments10 = calloutBottomSheetFragment.getArguments();
                String string2 = arguments10 != null ? arguments10.getString("arg_callout_type") : null;
                if (Intrinsics.e(string2, "BATCHING_NO_RUSH") || Intrinsics.e(string2, "BATCHING_ON_DEMAND")) {
                    return in.swiggy.android.dash.b.f40762a;
                }
                return null;
            case 4:
                ExpandedImageFragment expandedImageFragment = (ExpandedImageFragment) ((f0) bVar).f39572c;
                if (i3 == 0) {
                    expandedImageFragment.getClass();
                    Bundle arguments11 = expandedImageFragment.getArguments();
                    if (arguments11 != null) {
                        return arguments11.getString("arg_image_array");
                    }
                    return null;
                }
                if (i3 != 1) {
                    defpackage.e.d(i3);
                    return null;
                }
                expandedImageFragment.getClass();
                Bundle arguments12 = expandedImageFragment.getArguments();
                if (arguments12 != null) {
                    return arguments12.getString("arg_title");
                }
                return null;
            case 5:
                f0 f0Var = (f0) bVar;
                if (i3 == 0) {
                    return new in.swiggy.android.commonsui.ui.view.fullscreenvideo.b((in.swiggy.android.commonsui.ui.arch.navigation.a) ((dagger.internal.e) f0Var.f39573d).get(), new in.swiggy.android.dagger.exoplayer.a((in.swiggy.android.analytics.interfaces.a) f0Var.b.N.get()), (in.swiggy.android.commonsui.ui.view.fullscreenvideo.a) f0Var.f39574e.get());
                }
                if (i3 == 1) {
                    return new in.swiggy.android.commonsui.ui.arch.navigation.a();
                }
                if (i3 != 2) {
                    defpackage.e.d(i3);
                    return null;
                }
                FullScreenVideoActivityV2 fullScreenVideoActivityV2 = (FullScreenVideoActivityV2) f0Var.f39572c;
                fullScreenVideoActivityV2.getClass();
                kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(in.swiggy.android.commonsui.ui.view.fullscreenvideo.a.class);
                Intent intent = fullScreenVideoActivityV2.getIntent();
                if (intent == null) {
                    androidx.core.view.d2.o(fullScreenVideoActivityV2, "Activity ", " has a null Intent");
                    return null;
                }
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    androidx.core.view.d2.i("Activity ", fullScreenVideoActivityV2, " has null extras in ", intent);
                    return null;
                }
                androidx.collection.g gVar = androidx.navigation.h.b;
                Method method = (Method) gVar.get(fVarA);
                if (method == null) {
                    method = com.facebook.appevents.internal.e.u(fVarA).getMethod("fromBundle", (Class[]) Arrays.copyOf(androidx.navigation.h.f10983a, 1));
                    gVar.put(fVarA, method);
                    method.getClass();
                }
                Object objInvoke = method.invoke(null, extras);
                objInvoke.getClass();
                return (in.swiggy.android.commonsui.ui.view.fullscreenvideo.a) ((androidx.navigation.g) objInvoke);
            case 6:
                ItemDetailFragment itemDetailFragment = (ItemDetailFragment) ((f0) bVar).f39572c;
                if (i3 == 0) {
                    itemDetailFragment.getClass();
                    Bundle arguments13 = itemDetailFragment.getArguments();
                    if (arguments13 != null) {
                        return arguments13.getParcelableArrayList("arg_item_array");
                    }
                    return null;
                }
                if (i3 != 1) {
                    defpackage.e.d(i3);
                    return null;
                }
                itemDetailFragment.getClass();
                Bundle arguments14 = itemDetailFragment.getArguments();
                if (arguments14 != null) {
                    return (ItemInfo) arguments14.getParcelable("arg_item_detail_info");
                }
                return null;
            case 7:
                f0 f0Var2 = (f0) bVar;
                if (i3 != 0) {
                    if (i3 != 1) {
                        defpackage.e.d(i3);
                        return null;
                    }
                    ExclusivityCommsBottomSheetFragment exclusivityCommsBottomSheetFragment = (ExclusivityCommsBottomSheetFragment) f0Var2.f39572c;
                    exclusivityCommsBottomSheetFragment.getClass();
                    return new in.swiggy.android.menupage.subpages.exclusivitycomms.services.a(exclusivityCommsBottomSheetFragment);
                }
                in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.c cVar = new in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.c((in.swiggy.android.menupage.subpages.exclusivitycomms.services.a) f0Var2.f39574e.get());
                w1 w1Var = f0Var2.b;
                cVar.f56590g = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                cVar.f56591h = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                cVar.f56592i = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                cVar.f56593j = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                return cVar;
            case 8:
                f0 f0Var3 = (f0) bVar;
                if (i3 != 0) {
                    if (i3 != 1) {
                        defpackage.e.d(i3);
                        return null;
                    }
                    ExclusivityCommsBottomSheetFragment exclusivityCommsBottomSheetFragment2 = (ExclusivityCommsBottomSheetFragment) f0Var3.f39572c;
                    exclusivityCommsBottomSheetFragment2.getClass();
                    return new in.swiggy.android.menupage.subpages.exclusivitycomms.services.a(exclusivityCommsBottomSheetFragment2);
                }
                in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.c cVar2 = new in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.c((in.swiggy.android.menupage.subpages.exclusivitycomms.services.a) f0Var3.f39574e.get());
                w1 w1Var2 = f0Var3.b;
                cVar2.f56590g = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                cVar2.f56591h = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
                cVar2.f56592i = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                cVar2.f56593j = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                return cVar2;
            case 9:
                PhotosDetailFragment photosDetailFragment = (PhotosDetailFragment) ((f0) bVar).f39572c;
                if (i3 == 0) {
                    photosDetailFragment.getClass();
                    Bundle arguments15 = photosDetailFragment.getArguments();
                    return (arguments15 == null || (parcelableArrayList = arguments15.getParcelableArrayList("arg_image_list")) == null) ? new ArrayList() : parcelableArrayList;
                }
                if (i3 != 1) {
                    defpackage.e.d(i3);
                    return null;
                }
                photosDetailFragment.getClass();
                in.swiggy.android.dash.photosdetailbottomsheet.a aVar = new in.swiggy.android.dash.photosdetailbottomsheet.a();
                aVar.f40933a = photosDetailFragment;
                return aVar;
            default:
                w1 w1Var3 = (w1) ((a0) bVar).b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new in.swiggy.android.referral.search.b();
                    }
                    if (i3 == 2) {
                        return new in.swiggy.android.referral.b0();
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                in.swiggy.android.tejas.feature.referral.repository.a aVar2 = new in.swiggy.android.tejas.feature.referral.repository.a(new in.swiggy.android.tejas.feature.referral.repository.f(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var3.G3.get())));
                in.swiggy.android.tejas.feature.referral.b bVar3 = new in.swiggy.android.tejas.feature.referral.b(new in.swiggy.android.tejas.feature.referral.repository.h(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var3.G3.get())));
                in.swiggy.android.commoninterfaces.d dVar = (in.swiggy.android.commoninterfaces.d) w1Var3.f40461f.get();
                dVar.getClass();
                in.swiggy.android.referral.c0 c0Var = new in.swiggy.android.referral.c0(aVar2, bVar3, dVar);
                c0Var.f62594h = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                c0Var.f62595i = (in.swiggy.android.referral.t) w1Var3.Pb.get();
                c0Var.f62596j = (IFeatureFlags) w1Var3.f40463h.get();
                return c0Var;
        }
    }
}
