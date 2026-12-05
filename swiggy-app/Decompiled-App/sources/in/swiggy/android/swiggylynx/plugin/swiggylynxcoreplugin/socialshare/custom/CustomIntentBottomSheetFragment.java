package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment;
import kotlin.Metadata;
import kotlin.collections.a0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/socialshare/custom/CustomIntentBottomSheetFragment;", "Lin/swiggy/android/mvvm/view/bottomsheet/CustomBottomSheetDialogFragment;", "<init>", "()V", "Companion", "in/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/socialshare/custom/b", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CustomIntentBottomSheetFragment extends CustomBottomSheetDialogFragment {

    @NotNull
    public static final b Companion = new b();

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Bundle bundleRequireArguments = requireArguments();
        bundleRequireArguments.getClass();
        Uri uri = (Uri) com.bumptech.glide.e.v(bundleRequireArguments, "arg_uri", Uri.class);
        String string = bundleRequireArguments.getString("arg_title");
        String string2 = bundleRequireArguments.getString("arg_message");
        String string3 = bundleRequireArguments.getString("arg_facebook_app_id");
        if (string3 == null) {
            string3 = "";
        }
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (uri == null || appCompatActivity == null) {
            dismissAllowingStateLoss();
            return null;
        }
        in.swiggy.android.swiggylynx.databinding.a aVar = (in.swiggy.android.swiggylynx.databinding.a) androidx.databinding.h.d(layoutInflater, in.swiggy.android.swiggylynx.f.custom_intent_bottomsheet, viewGroup, false, null);
        SharedPreferences sharedPreferencesF = in.swiggy.android.feature.logout.a.F(requireContext());
        sharedPreferencesF.getClass();
        c cVar = new c(a0.j(new j(appCompatActivity, uri), new g(appCompatActivity, uri, string3), new p(appCompatActivity, uri, string2), new n(appCompatActivity, sharedPreferencesF, uri, string2), new l(appCompatActivity, uri, string2, string)), new in.swiggy.android.dls.titleBar.delegate.f(this, 19), string, uri);
        cVar.init();
        aVar.Z(cVar);
        return aVar.f10142e;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        this.R = new in.swiggy.android.searchpagecommons.l(this, 13);
    }
}
