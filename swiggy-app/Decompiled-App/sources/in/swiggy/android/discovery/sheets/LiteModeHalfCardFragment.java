package in.swiggy.android.discovery.sheets;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.activities.l;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.databinding.k0;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.mndutils.model.LiteModeConfig;
import in.swiggy.android.mvvm.viewmodels.s;
import in.swiggy.android.t;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/discovery/sheets/LiteModeHalfCardFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/mvvm/viewmodels/s;", "Lin/swiggy/android/databinding/k0;", "<init>", "()V", "in/swiggy/android/discovery/sheets/a", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LiteModeHalfCardFragment extends BaseBottomSheetDialogFragment<s, k0> {
    public final e Z1;
    public final e a2;
    public static final /* synthetic */ k[] c2 = {new MutablePropertyReference1Impl(LiteModeHalfCardFragment.class, "dataHolder", "getDataHolder()Lin/swiggy/android/mndutils/model/LiteModeConfig;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, LiteModeHalfCardFragment.class, "screenName", "getScreenName()Ljava/lang/String;", 0)};
    public static final a b2 = new a(0);

    public LiteModeHalfCardFragment() {
        super(t.fragment_lite_mode, q.a(s.class));
        this.Z1 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.a2 = in.swiggy.android.instamart_widgets.di.a.f(this);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        setCancelable(false);
        NormalButton normalButton = ((k0) D1()).z;
        k[] kVarArr = c2;
        k kVar = kVarArr[0];
        e eVar = this.Z1;
        normalButton.setVisibility(!StringsKt.T(((LiteModeConfig) eVar.getValue(this, kVar)).getF57187c()) ? 0 : 8);
        ((k0) D1()).y.setVisibility(StringsKt.T(((LiteModeConfig) eVar.getValue(this, kVarArr[0])).getF57188d()) ? 8 : 0);
        ((s) E1()).S3().observe(getViewLifecycleOwner(), new l(12, new in.swiggy.android.dinersone.ui.scenes.a(this, 8)));
        ((s) E1()).T3();
    }
}
