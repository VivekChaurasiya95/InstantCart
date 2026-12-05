package in.swiggy.android.dash.timeline.list.viewModel.component;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.camera.core.j1;
import androidx.core.view.h2;
import androidx.core.view.k2;
import androidx.core.view.x;
import androidx.fragment.app.l1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.discovery.pageviewmodels.z;
import in.swiggy.android.dish.dishviewmodels.f0;
import in.swiggy.android.docamerapaybill.fragments.CameraFragment;
import in.swiggy.android.docamerapaybill.fragments.PayBillDineoutFragment;
import in.swiggy.android.dochatbot.ui.ChatBotScreenFragment;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements io.reactivex.functions.b, l1, com.google.android.gms.tasks.f, OnCompleteListener, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41078a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n(Object obj, int i2) {
        this.f41078a = i2;
        this.b = obj;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f41078a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((m) obj2).invoke(obj);
                break;
            case 1:
                ((in.swiggy.android.commonsui.ui.arch.c) obj2).invoke(obj);
                break;
            case 2:
                ((in.swiggy.android.dash.tracking.map.b) obj2).invoke(obj);
                break;
            case 3:
                ((in.swiggy.android.dash.tracking.map.b) obj2).invoke(obj);
                break;
            case 4:
            case 5:
            case 16:
            case 17:
            case 18:
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
            case 21:
            case 26:
            default:
                ((in.swiggy.android.dorestaurantdetail.viewmodels.b) obj2).invoke(obj);
                break;
            case 6:
                ((z) obj2).invoke(obj);
                break;
            case 7:
                ((in.swiggy.android.discovery.viewmodels.g) obj2).invoke(obj);
                break;
            case 8:
                ((in.swiggy.android.dinersone.ui.scenes.a) obj2).invoke(obj);
                break;
            case 9:
                ((z) obj2).invoke(obj);
                break;
            case 10:
                ((in.swiggy.android.dinersone.ui.scenes.a) obj2).invoke(obj);
                break;
            case 11:
                ((f0) obj2).invoke(obj);
                break;
            case 12:
                ((in.swiggy.android.dinersone.ui.scenes.a) obj2).invoke(obj);
                break;
            case 13:
                ((f0) obj2).invoke(obj);
                break;
            case 14:
                ((in.swiggy.android.dinersone.ui.scenes.a) obj2).invoke(obj);
                break;
            case 15:
                ((f0) obj2).invoke(obj);
                break;
            case 20:
                ((in.swiggy.android.docamerapaybill.viewmodels.b) obj2).invoke(obj);
                break;
            case 22:
                ((in.swiggy.android.dinersone.ui.scenes.a) obj2).invoke(obj);
                break;
            case 23:
                ((in.swiggy.android.dinersone.ui.scenes.a) obj2).invoke(obj);
                break;
            case 24:
                ((in.swiggy.android.doeventdetail.viewmodels.a) obj2).invoke(obj);
                break;
            case 25:
                ((in.swiggy.android.dls.compose.addbutton.u) obj2).invoke(obj);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((in.swiggy.android.dls.compose.addbutton.u) obj2).invoke(obj);
                break;
            case 28:
                ((in.swiggy.android.dorestaurantdetail.viewmodels.b) obj2).invoke(obj);
                break;
        }
    }

    @Override // androidx.fragment.app.l1
    public void c(Bundle bundle, String str) {
        DineoutScenesFragment dineoutScenesFragment = (DineoutScenesFragment) this.b;
        int i2 = DineoutScenesFragment.C1;
        str.getClass();
        bundle.getClass();
        if (Intrinsics.e(bundle.getString("action"), "continue")) {
            ((in.swiggy.android.dinersone.viewmodel.scenes.i) dineoutScenesFragment.u1()).Q2 = true;
            dineoutScenesFragment.getChildFragmentManager().clearFragmentResultListener("ScenesOnboardingDialogFragmentResult");
            if (((in.swiggy.android.dinersone.viewmodel.scenes.i) dineoutScenesFragment.u1()).q2 || !((in.swiggy.android.dinersone.viewmodel.scenes.i) dineoutScenesFragment.u1()).x2.isEmpty()) {
                return;
            }
            ((in.swiggy.android.dinersone.viewmodel.scenes.i) dineoutScenesFragment.u1()).A4();
        }
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        int i2 = this.f41078a;
        Object obj = this.b;
        switch (i2) {
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                PayBillDineoutFragment payBillDineoutFragment = (PayBillDineoutFragment) obj;
                int i3 = PayBillDineoutFragment.C0;
                view.getClass();
                h2 h2Var = k2Var.f9964a;
                androidx.core.graphics.c cVarG = h2Var.g(8);
                int iMax = Math.max(cVarG.f9753d, com.airbnb.lottie.compose.a.d(cVarG, h2Var, 2).f9753d);
                ViewGroup.LayoutParams layoutParams = ((in.swiggy.android.docamerapaybill.databinding.e) payBillDineoutFragment.t1()).O.getLayoutParams();
                layoutParams.getClass();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = iMax;
                ((in.swiggy.android.docamerapaybill.databinding.e) payBillDineoutFragment.t1()).O.setLayoutParams(marginLayoutParams);
                break;
            default:
                ChatBotScreenFragment chatBotScreenFragment = (ChatBotScreenFragment) obj;
                int i4 = ChatBotScreenFragment.g1;
                view.getClass();
                h2 h2Var2 = k2Var.f9964a;
                androidx.core.graphics.c cVarG2 = h2Var2.g(8);
                cVarG2.getClass();
                int i5 = cVarG2.f9753d;
                int i6 = h2Var2.g(2).f9753d;
                boolean z = chatBotScreenFragment.C0;
                boolean z2 = i5 > 0;
                chatBotScreenFragment.C0 = z2;
                if (z != z2 || chatBotScreenFragment.A0 != i5) {
                    chatBotScreenFragment.A0 = i5;
                    LinearLayout linearLayout = ((in.swiggy.android.dochatbot.databinding.i) chatBotScreenFragment.t1()).C;
                    linearLayout.getClass();
                    View view2 = ((in.swiggy.android.dochatbot.databinding.i) chatBotScreenFragment.t1()).w.f10142e;
                    view2.getClass();
                    RecyclerView recyclerView = ((in.swiggy.android.dochatbot.databinding.i) chatBotScreenFragment.t1()).D;
                    recyclerView.getClass();
                    if (!z2) {
                        ((in.swiggy.android.dochatbot.databinding.i) chatBotScreenFragment.t1()).w.x.clearFocus();
                        if (!((in.swiggy.android.dochatbot.viewmodels.x) chatBotScreenFragment.u1()).A0) {
                            linearLayout.animate().alpha(1.0f).setDuration(300L).start();
                        }
                        view2.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).start();
                        recyclerView.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).start();
                    } else {
                        ((in.swiggy.android.dochatbot.viewmodels.x) chatBotScreenFragment.u1()).Y3();
                        LinearLayout linearLayout2 = ((in.swiggy.android.dochatbot.databinding.i) chatBotScreenFragment.t1()).C;
                        linearLayout2.getClass();
                        if (linearLayout2.getVisibility() == 0) {
                            linearLayout.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).start();
                        }
                        view2.animate().translationY(-(i5 - i6)).setDuration(300L).start();
                        RecyclerView recyclerView2 = ((in.swiggy.android.dochatbot.databinding.i) chatBotScreenFragment.t1()).D;
                        recyclerView2.getClass();
                        d1 layoutManager = recyclerView2.getLayoutManager();
                        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                        if (linearLayoutManager != null && linearLayoutManager.c1() >= linearLayoutManager.Q() - 2) {
                            recyclerView.animate().translationY(-i5).setDuration(300L).start();
                        }
                    }
                }
                break;
        }
        return k2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) throws Exception {
        j1 j1Var = (j1) this.b;
        task.getClass();
        j1Var.close();
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        int i2 = this.f41078a;
        Object obj2 = this.b;
        switch (i2) {
            case 5:
                ((in.swiggy.android.dinersone.ui.scenes.a) obj2).invoke(obj);
                break;
            case 16:
                int i3 = CameraFragment.g1;
                ((in.swiggy.android.dls.compose.addbutton.u) obj2).invoke(obj);
                break;
            default:
                ((androidx.activity.compose.c) obj2).invoke(obj);
                break;
        }
    }
}
