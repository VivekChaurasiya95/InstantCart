package in.swiggy.android.fragments;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.mvvm.services.k;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/fragments/ActiveConversationHalfFragment;", "Lin/swiggy/android/fragments/MvvmSwiggyBottomSheetFragment;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ActiveConversationHalfFragment extends MvvmSwiggyBottomSheetFragment {
    public static final /* synthetic */ int e1 = 0;
    public in.swiggy.android.mvvm.viewmodels.a c1;

    @Override // in.swiggy.android.fragments.MvvmSwiggyBottomSheetFragment, in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.feature.chatbubble.a.f47849a.observe(getViewLifecycleOwner(), new androidx.compose.runtime.livedata.a(this, 3));
    }

    @Override // in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment
    public final in.swiggy.android.mvvm.base.a x1() {
        if (this.c1 == null) {
            if (this.Z == null) {
                in.swiggy.android.mvvm.services.a aVar = new in.swiggy.android.mvvm.services.a(this);
                this.Z = aVar;
                SwiggyApplication swiggyApplication = (SwiggyApplication) this.Y;
                swiggyApplication.getClass();
                w1 w1Var = (w1) swiggyApplication.u();
                aVar.b = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                aVar.f12630c = (IFeatureFlags) w1Var.f40463h.get();
                aVar.f12631d = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                aVar.f57903f = (l) w1Var.e1.get();
            }
            in.swiggy.android.mvvm.services.j jVar = this.Z;
            jVar.getClass();
            in.swiggy.android.mvvm.viewmodels.a aVar2 = new in.swiggy.android.mvvm.viewmodels.a((in.swiggy.android.mvvm.services.a) jVar);
            this.c1 = aVar2;
            SwiggyApplication swiggyApplication2 = (SwiggyApplication) this.Y;
            swiggyApplication2.getClass();
            w1 w1Var2 = (w1) swiggyApplication2.u();
            aVar2.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
            w1Var2.B();
            aVar2.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var2.x1.get();
            aVar2.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var2.I5.get();
            aVar2.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
            aVar2.f30503k = (SharedPreferences) w1Var2.f40459d.get();
            aVar2.f30504l = (k) w1Var2.r.get();
            aVar2.f30505m = (k) w1Var2.r.get();
            aVar2.n = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
            aVar2.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
            aVar2.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
            aVar2.q = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
            aVar2.r = (in.swiggy.android.analytics.impl.a) w1Var2.Q.get();
            aVar2.s = (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get();
            aVar2.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var2.u5.get();
            aVar2.D = (in.swiggy.android.mvvm.e) w1Var2.G5.get();
        }
        in.swiggy.android.mvvm.viewmodels.a aVar3 = this.c1;
        aVar3.getClass();
        return aVar3;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment
    public final int y1() {
        return in.swiggy.android.commonapp.i.active_chat_half_card;
    }

    @Override // in.swiggy.android.fragments.MvvmSwiggyBottomSheetFragment
    public final void z1() {
    }
}
