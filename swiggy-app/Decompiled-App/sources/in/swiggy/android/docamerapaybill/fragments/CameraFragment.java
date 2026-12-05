package in.swiggy.android.docamerapaybill.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.contract.k;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.google.android.exoplayer2.ui.b0;
import com.google.android.gms.tasks.j;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import com.google.mlkit.vision.common.InputImage;
import in.swiggy.android.activities.l;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.dash.timeline.list.viewModel.component.n;
import in.swiggy.android.dls.compose.addbutton.u;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.utils.g0;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/docamerapaybill/fragments/CameraFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/docamerapaybill/viewmodels/e;", "Lin/swiggy/android/docamerapaybill/databinding/c;", "<init>", "()V", "do-camera-paybill"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CameraFragment extends BaseFragment {
    public static final /* synthetic */ int g1 = 0;
    public androidx.camera.view.h A0;
    public androidx.activity.result.b C0;
    public SharedPreferences c0;
    public androidx.activity.result.b c1;
    public final long e1;
    public androidx.camera.core.impl.utils.futures.b p0;

    public CameraFragment() {
        super(in.swiggy.android.docamerapaybill.d.fragment_camera, q.a(in.swiggy.android.docamerapaybill.viewmodels.e.class));
        this.e1 = 1500L;
    }

    public final void A1() {
        Context context;
        Executor executorD;
        Context context2;
        SharedPreferences sharedPreferences = this.c0;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        if (sharedPreferences.getBoolean("prefs_camera_permission", true) && ((context2 = getF30397e()) == null || androidx.compose.ui.graphics.b.a(context2, "android.permission.CAMERA") != 0)) {
            SharedPreferences sharedPreferences2 = this.c0;
            if (sharedPreferences2 == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            sharedPreferences2.edit().putBoolean("prefs_camera_permission", false).apply();
            ((in.swiggy.android.docamerapaybill.databinding.c) t1()).G.l();
            ((in.swiggy.android.docamerapaybill.databinding.c) t1()).F.setBackgroundTransparent(false);
            return;
        }
        Context context3 = getF30397e();
        if (context3 == null || androidx.compose.ui.graphics.b.a(context3, "android.permission.CAMERA") != 0) {
            ((in.swiggy.android.docamerapaybill.databinding.c) t1()).G.m();
            ((in.swiggy.android.docamerapaybill.databinding.c) t1()).F.setBackgroundTransparent(false);
            return;
        }
        androidx.camera.core.impl.utils.futures.b bVar = this.p0;
        if (bVar == null || (context = getF30397e()) == null || (executorD = androidx.compose.ui.graphics.b.d(context)) == null) {
            return;
        }
        bVar.addListener(new in.swiggy.android.commonsui.bindingadapters.b(12, this, bVar), executorD);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intent intent;
        layoutInflater.getClass();
        in.swiggy.android.docamerapaybill.viewmodels.e eVar = (in.swiggy.android.docamerapaybill.viewmodels.e) u1();
        Bundle arguments = getArguments();
        FragmentActivity activity = getActivity();
        eVar.X3(arguments, (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getDataString());
        Context context = getF30397e();
        if (context != null) {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(32.0f, context)), kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(32.0f, context)), Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                int i2 = 0;
                InputImage inputImageFromBitmap = InputImage.fromBitmap(bitmapCreateBitmap, 0);
                inputImageFromBitmap.getClass();
                try {
                    BarcodeScanner client = BarcodeScanning.getClient();
                    client.getClass();
                    client.process(inputImageFromBitmap).g(new n(new u(13), 16)).e(j.f21803a, new a(i2));
                } catch (Exception e2) {
                    w.i("CameraFragment", "MLKit not ready yet, will initialize later", e2);
                }
            } catch (Exception e3) {
                w.i("CameraFragment", "Error in warmup", e3);
            }
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        androidx.camera.core.impl.utils.futures.b bVarA;
        view.getClass();
        super.onViewCreated(view, bundle);
        ((in.swiggy.android.docamerapaybill.databinding.c) t1()).Z(((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).Z3());
        androidx.camera.view.h hVar = new androidx.camera.view.h(requireContext());
        hVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.A0 = hVar;
        FrameLayout cameraPreviewContainer = ((in.swiggy.android.docamerapaybill.databinding.c) t1()).G.getCameraPreviewContainer();
        androidx.camera.view.h hVar2 = this.A0;
        if (hVar2 == null) {
            Intrinsics.l("previewView");
            throw null;
        }
        cameraPreviewContainer.addView(hVar2);
        Context context = getF30397e();
        if (context != null) {
            androidx.camera.lifecycle.h hVar3 = androidx.camera.lifecycle.h.f1969g;
            bVarA = androidx.camera.lifecycle.g.a(context);
        } else {
            bVarA = null;
        }
        this.p0 = bVarA;
        final int i2 = 1;
        final int i3 = 0;
        androidx.activity.result.b bVarRegisterForActivityResult = registerForActivityResult(new k(i2), new androidx.activity.result.a(this) { // from class: in.swiggy.android.docamerapaybill.fragments.b
            public final /* synthetic */ CameraFragment b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                Context f30397e;
                Executor executorD;
                int i4 = i3;
                CameraFragment cameraFragment = this.b;
                switch (i4) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        int i5 = CameraFragment.g1;
                        bool.getClass();
                        if (!bool.booleanValue()) {
                            ((in.swiggy.android.docamerapaybill.databinding.c) cameraFragment.t1()).G.m();
                            break;
                        } else {
                            androidx.camera.core.impl.utils.futures.b bVar = cameraFragment.p0;
                            if (bVar != null && (f30397e = cameraFragment.getF30397e()) != null && (executorD = androidx.compose.ui.graphics.b.d(f30397e)) != null) {
                                bVar.addListener(new in.swiggy.android.commonsui.bindingadapters.b(12, cameraFragment, bVar), executorD);
                                break;
                            }
                        }
                        break;
                    default:
                        int i6 = CameraFragment.g1;
                        ((ActivityResult) obj).getClass();
                        cameraFragment.A1();
                        break;
                }
            }
        });
        bVarRegisterForActivityResult.getClass();
        this.C0 = bVarRegisterForActivityResult;
        int i4 = 2;
        this.c1 = registerForActivityResult(new k(i4), new androidx.activity.result.a(this) { // from class: in.swiggy.android.docamerapaybill.fragments.b
            public final /* synthetic */ CameraFragment b;

            {
                this.b = this;
            }

            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                Context f30397e;
                Executor executorD;
                int i5 = i2;
                CameraFragment cameraFragment = this.b;
                switch (i5) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        int i6 = CameraFragment.g1;
                        bool.getClass();
                        if (!bool.booleanValue()) {
                            ((in.swiggy.android.docamerapaybill.databinding.c) cameraFragment.t1()).G.m();
                            break;
                        } else {
                            androidx.camera.core.impl.utils.futures.b bVar = cameraFragment.p0;
                            if (bVar != null && (f30397e = cameraFragment.getF30397e()) != null && (executorD = androidx.compose.ui.graphics.b.d(f30397e)) != null) {
                                bVar.addListener(new in.swiggy.android.commonsui.bindingadapters.b(12, cameraFragment, bVar), executorD);
                                break;
                            }
                        }
                        break;
                    default:
                        int i7 = CameraFragment.g1;
                        ((ActivityResult) obj).getClass();
                        cameraFragment.A1();
                        break;
                }
            }
        });
        LayoutInflater.Factory activity = getActivity();
        g0 g0Var = activity instanceof g0 ? (g0) activity : null;
        if (g0Var != null) {
            g0Var.a(-16777216, true);
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = new in.swiggy.android.accounts.fragmentservices.impl.e(viewLifecycleOwner, this.c1, getActivity());
        p pVar = ((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).t;
        if (pVar == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        MutableLiveData mutableLiveDataF = pVar.f();
        mutableLiveDataF.getClass();
        mutableLiveDataF.observe(viewLifecycleOwner, new m(new in.swiggy.android.dinersone.ui.scenes.a(eVar, 23)));
        ((MutableLiveData) eVar.f29600e).observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(9, new c(this, i4)));
        ((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).V.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(9, new c(this, i3)));
        ((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).Z3().f47370e.observe(getViewLifecycleOwner(), new l(14, new c(this, i2)));
        ((in.swiggy.android.docamerapaybill.databinding.c) t1()).w.setOnClickListener(new b0(this, 22));
    }
}
