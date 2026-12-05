package in.swiggy.android.instamartcommons.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.f;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import dagger.android.support.DaggerDialogFragment;
import in.swiggy.android.commonapp.n;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.compose.filterchip.c;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/instamartcommons/fragments/ItemPassInvalidHalfCardFragment;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", "instamart-commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class ItemPassInvalidHalfCardFragment extends DaggerDialogFragment {
    public in.swiggy.android.analytics.interfaces.a O;
    public IFeatureFlags P;
    public String Q;
    public String R;
    public Function0 S;

    public static Unit u1(ItemPassInvalidHalfCardFragment itemPassInvalidHalfCardFragment) {
        super.onStart();
        return Unit.f87273a;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, n.BottomSheetDialogStyle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setViewCompositionStrategy(n2.f8101a);
        composeView.setContent(new f(new c(this, 25), true, -833687308));
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.S = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        in.swiggy.android.dodineoutwidgets.di.a.r(this, new a(this, 0));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.analytics.interfaces.a aVar = this.O;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        String str = this.Q;
        if (str == null) {
            str = "-";
        }
        String str2 = str;
        JSONObject jSONObject = new JSONObject();
        String str3 = this.R;
        if (str3 != null) {
            jSONObject.put("itemId", str3);
        }
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        aVar.a(aVar.i(str2, "impression-price-reduced-halfcard", "-", null, string, o0.b(new Pair("bl", "IM"))));
    }
}
