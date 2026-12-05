package in.swiggy.android.imOverlay.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.w1;
import com.google.android.gms.dynamite.f;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.q;
import in.swiggy.android.imOverlay.multivariant.viewmodel.j;
import in.swiggy.android.listingkit.interfaces.h;
import in.swiggy.dls.im.componentkit.items.AutoScrollRecyclerView;
import in.swiggy.dls.im.componentkit.items.d0;
import in.swiggy.dls.im.componentkit.items.p;
import in.swiggy.dls.im.componentkit.items.r;
import in.swiggy.dls.im.componentkit.items.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/imOverlay/ui/ImFullScreenPreviewFragment;", "Landroidx/fragment/app/Fragment;", "Lin/swiggy/android/listingkit/interfaces/h;", "<init>", "()V", "instamart-overlay"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class ImFullScreenPreviewFragment extends Fragment implements h, TraceFieldInterface {
    public in.swiggy.android.instamart_overlay_kit.data.a N;
    public int O;
    public int P;
    public p Q;
    public in.swiggy.android.imOverlay.databinding.a R;
    public z S;

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        f.t0(this);
    }

    @Override // in.swiggy.android.listingkit.interfaces.h
    public final boolean onBackPress() {
        getParentFragmentManager().popBackStack();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Window window;
        TraceMachine.startTracing("ImFullScreenPreviewFragment");
        try {
            TraceMachine.enterMethod(null, "ImFullScreenPreviewFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "ImFullScreenPreviewFragment#onCreate", null);
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.O = arguments.getInt("position", 0);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            this.P = window.getStatusBarColor();
            window.setStatusBarColor(-1);
        }
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(null, "ImFullScreenPreviewFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "ImFullScreenPreviewFragment#onCreateView", null);
        }
        layoutInflater.getClass();
        androidx.databinding.z zVarD = androidx.databinding.h.d(layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), u1().f54260a ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Instamart_Light)), in.swiggy.android.imOverlay.f.fragment_im_fullscreen_preview, viewGroup, false, null);
        zVarD.getClass();
        in.swiggy.android.imOverlay.databinding.a aVar = (in.swiggy.android.imOverlay.databinding.a) zVarD;
        aVar.getClass();
        this.R = aVar;
        View view = t1().f10142e;
        TraceMachine.exitMethod();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        Window window;
        w1();
        if (this.R != null) {
            t1().x.setAdapter(null);
        }
        this.Q = null;
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.setStatusBarColor(this.P);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        w1();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        e eVar;
        view.getClass();
        super.onViewCreated(view, bundle);
        if (u1().b != null) {
            List list = u1().f54262d;
            e eVar2 = u1().f54263e;
            if (eVar2 != null) {
                v1(list, eVar2.b, eVar2.f45174c);
            }
        }
        d0 d0Var = u1().f54265g;
        if (d0Var != null && (eVar = u1().f54264f) != null) {
            v1(kotlin.collections.z.c(d0Var), eVar.b, eVar.f45174c);
        }
        t1().w.setOnClickListener(new in.swiggy.android.dogallery.ui.a(this, 11));
    }

    public final in.swiggy.android.imOverlay.databinding.a t1() {
        in.swiggy.android.imOverlay.databinding.a aVar = this.R;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
        throw null;
    }

    public final in.swiggy.android.instamart_overlay_kit.data.a u1() {
        in.swiggy.android.instamart_overlay_kit.data.a aVar = this.N;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("fullScreenInfo");
        throw null;
    }

    public final void v1(List list, in.swiggy.android.dls.imageloading.h hVar, g gVar) {
        if (list.isEmpty()) {
            AutoScrollRecyclerView autoScrollRecyclerView = t1().x;
            autoScrollRecyclerView.getClass();
            autoScrollRecyclerView.setVisibility(4);
            AutoScrollRecyclerView autoScrollRecyclerView2 = t1().y;
            autoScrollRecyclerView2.getClass();
            autoScrollRecyclerView2.setVisibility(4);
            return;
        }
        this.Q = new p(u1().f54261c, list, hVar, gVar, getResources().getDisplayMetrics().widthPixels, t1().x.getHeight(), t1().x.getWidth(), new j(8), new ImFullScreenPreviewFragment$setMediaItems$2(1, this, ImFullScreenPreviewFragment.class, "handleCarouselItemVisibility", "handleCarouselItemVisibility(Lin/swiggy/dls/im/componentkit/items/ItemVisibilityHandle;)V", 0));
        t1().x.D0();
        p pVar = this.Q;
        final int i2 = 0;
        if (pVar != null) {
            pVar.f83952l = false;
        }
        t1().x.setAdapter(this.Q);
        AutoScrollRecyclerView autoScrollRecyclerView3 = t1().x;
        autoScrollRecyclerView3.getClass();
        autoScrollRecyclerView3.setVisibility(0);
        int size = ((getResources().getDisplayMetrics().widthPixels - (list.size() * getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp))) - getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp)) / list.size();
        r rVar = new r(list, hVar, gVar, size > 120 ? 120 : size, new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 10), new ImFullScreenPreviewFragment$setMediaItems$thumbnailAdapter$2(1, this, ImFullScreenPreviewFragment.class, "handleCarouselItemVisibility", "handleCarouselItemVisibility(Lin/swiggy/dls/im/componentkit/items/ItemVisibilityHandle;)V", 0));
        rVar.f83982j = false;
        rVar.x(this.O);
        t1().x.l(new in.swiggy.android.discovery.pageviewmodels.j(2, this, rVar));
        t1().x.post(new Runnable(this) { // from class: in.swiggy.android.imOverlay.ui.a
            public final /* synthetic */ ImFullScreenPreviewFragment b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                ImFullScreenPreviewFragment imFullScreenPreviewFragment = this.b;
                switch (i3) {
                    case 0:
                        imFullScreenPreviewFragment.t1().x.u0(imFullScreenPreviewFragment.O);
                        break;
                    default:
                        imFullScreenPreviewFragment.t1().y.u0(imFullScreenPreviewFragment.O);
                        break;
                }
            }
        });
        t1().y.D0();
        t1().y.setOnTouchListener(new in.swiggy.android.a(4));
        t1().y.setAdapter(rVar);
        AutoScrollRecyclerView autoScrollRecyclerView4 = t1().y;
        autoScrollRecyclerView4.getClass();
        autoScrollRecyclerView4.setVisibility(0);
        final int i3 = 1;
        t1().y.post(new Runnable(this) { // from class: in.swiggy.android.imOverlay.ui.a
            public final /* synthetic */ ImFullScreenPreviewFragment b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                ImFullScreenPreviewFragment imFullScreenPreviewFragment = this.b;
                switch (i4) {
                    case 0:
                        imFullScreenPreviewFragment.t1().x.u0(imFullScreenPreviewFragment.O);
                        break;
                    default:
                        imFullScreenPreviewFragment.t1().y.u0(imFullScreenPreviewFragment.O);
                        break;
                }
            }
        });
    }

    public final void w1() {
        if (this.R != null) {
            AutoScrollRecyclerView autoScrollRecyclerView = t1().x;
            autoScrollRecyclerView.getClass();
            int childCount = autoScrollRecyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                w1 w1VarR = autoScrollRecyclerView.R(autoScrollRecyclerView.getChildAt(i2));
                if (w1VarR instanceof in.swiggy.dls.im.componentkit.items.viewholder.f) {
                    ((in.swiggy.dls.im.componentkit.items.viewholder.f) w1VarR).S();
                }
            }
        }
        in.swiggy.android.instamart_overlay_kit.data.a aVarU1 = u1();
        z zVar = this.S;
        Function2 function2 = aVarU1.f54266h;
        if (function2 != null) {
            function2.invoke(zVar, Boolean.FALSE);
        }
    }
}
