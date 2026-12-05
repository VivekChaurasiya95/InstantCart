package in.swiggy.android.dogallery.ui;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.v;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.compose.addbutton.u;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dogallery.databinding.l;
import in.swiggy.android.dogallery.views.DineoutToolbarV2;
import in.swiggy.android.mndutils.interfaces.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/dogallery/ui/DineoutGalleryFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/dogallery/viewmodel/c;", "Lin/swiggy/android/dogallery/databinding/g;", "<init>", "()V", "androidx/transition/o", "do-gallery"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutGalleryFragment extends BaseFragment {
    public static final /* synthetic */ int c1 = 0;
    public in.swiggy.android.deeplink.c A0;
    public in.swiggy.android.navigation.a C0;
    public in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a c0;
    public in.swiggy.android.discovery.services.a p0;

    public DineoutGalleryFragment() {
        super(in.swiggy.android.dogallery.f.fragment_dineout_gallery, q.a(in.swiggy.android.dogallery.viewmodel.c.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        in.swiggy.android.dogallery.viewmodel.c cVar = (in.swiggy.android.dogallery.viewmodel.c) u1();
        Bundle arguments = getArguments();
        cVar.getClass();
        if (arguments != null) {
            try {
                Uri uri = Uri.parse(String.valueOf(arguments.getString("deeplink")));
                List<String> pathSegments = uri.getPathSegments();
                pathSegments.getClass();
                String str = (String) CollectionsKt.W(0, pathSegments);
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                cVar.s = str;
                String queryParameter = uri.getQueryParameter("eventId");
                if (queryParameter == null) {
                    queryParameter = "";
                }
                cVar.t = queryParameter;
                String queryParameter2 = uri.getQueryParameter("subPage");
                if (queryParameter2 != null) {
                    str2 = queryParameter2;
                }
                cVar.u = str2;
            } catch (Exception e2) {
                w.l("c", e2);
            }
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        com.facebook.appevents.cloudbridge.c m2Var;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        AppCompatImageView appCompatImageView3;
        TextButton textButton;
        FrameLayout frameLayout;
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.dogallery.databinding.g gVar = (in.swiggy.android.dogallery.databinding.g) t1();
        in.swiggy.android.doutils.viewmodels.a aVar = ((in.swiggy.android.dogallery.viewmodel.c) u1()).f47148f;
        if (aVar == null) {
            Intrinsics.l("dineoutErrorViewModel");
            throw null;
        }
        gVar.Z(aVar);
        in.swiggy.android.discovery.services.d dVar = ((in.swiggy.android.dogallery.viewmodel.c) u1()).f47152j;
        if (dVar == null) {
            Intrinsics.l("dineoutRestaurantNavigationService");
            throw null;
        }
        in.swiggy.android.discovery.services.a aVar2 = this.p0;
        if (aVar2 == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        in.swiggy.android.deeplink.c cVar = this.A0;
        if (cVar == null) {
            Intrinsics.l("deeplinkHandler");
            throw null;
        }
        in.swiggy.android.navigation.a aVar3 = this.C0;
        if (aVar3 == null) {
            Intrinsics.l("navigation");
            throw null;
        }
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar4 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(dVar, aVar2, viewLifecycleOwner, cVar, aVar3, getActivity());
        dVar.b.observe(viewLifecycleOwner, new m(new in.swiggy.android.dodigitalmenu.navigator.b(aVar4, 8)));
        p pVar = ((in.swiggy.android.dogallery.viewmodel.c) u1()).f47153k;
        if (pVar == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        MutableLiveData mutableLiveDataF = pVar.f();
        mutableLiveDataF.getClass();
        mutableLiveDataF.observe(viewLifecycleOwner, new m(new u(28)));
        this.c0 = aVar4;
        DineoutToolbarV2 dineoutToolbarV2 = ((in.swiggy.android.dogallery.databinding.g) t1()).E;
        dineoutToolbarV2.getClass();
        int i2 = 1;
        in.swiggy.android.dochatbot.databinding.b bVar = new in.swiggy.android.dochatbot.databinding.b(1);
        bVar.b = dineoutToolbarV2;
        int i3 = 0;
        dineoutToolbarV2.setNavigationOnClickListener(new a(this, i3));
        ((in.swiggy.android.dogallery.viewmodel.c) u1()).y.observe(getViewLifecycleOwner(), new b(i3, new in.swiggy.android.dls.span.d(6, bVar, this)));
        l lVar = dineoutToolbarV2.U;
        if (lVar != null && (frameLayout = lVar.w) != null) {
            frameLayout.setVisibility(8);
        }
        boolean z = ((in.swiggy.android.dogallery.viewmodel.c) u1()).R3() != BusinessLine.Events;
        l lVar2 = dineoutToolbarV2.U;
        if (lVar2 != null && (textButton = lVar2.C) != null) {
            textButton.setVisibility(z ? 0 : 8);
        }
        l lVar3 = dineoutToolbarV2.U;
        if (lVar3 != null && (appCompatImageView3 = lVar3.z) != null) {
            appCompatImageView3.setVisibility(8);
        }
        DineoutToolbarV2 dineoutToolbarV3 = ((in.swiggy.android.dogallery.databinding.g) t1()).E;
        int i4 = in.swiggy.android.dogallery.d.ic_back_white;
        l lVar4 = dineoutToolbarV3.U;
        if (lVar4 != null && (appCompatImageView2 = lVar4.y) != null) {
            appCompatImageView2.setVisibility(0);
        }
        l lVar5 = dineoutToolbarV3.U;
        if (lVar5 != null && (appCompatImageView = lVar5.y) != null) {
            appCompatImageView.setImageResource(i4);
        }
        dineoutToolbarV3.setNavigationUpImageBg(in.swiggy.android.dogallery.d.bg_track_v4_status_card_transparent);
        dineoutToolbarV3.setTitleColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
        dineoutToolbarV3.setSubtitleColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        FragmentActivity activity = getActivity();
        Window window = activity != null ? activity.getWindow() : null;
        View decorView = window != null ? window.getDecorView() : null;
        if (window != null && decorView != null) {
            v vVar = new v(decorView);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i5 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i5 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.B();
            m2Var.Z(false);
        }
        ((in.swiggy.android.dogallery.viewmodel.c) u1()).x.observe(getViewLifecycleOwner(), new b(i2, new in.swiggy.android.dodigitalmenu.navigator.b(this, 9)));
    }
}
