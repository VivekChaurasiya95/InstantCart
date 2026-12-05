package in.swiggy.android.track.addressUpdate.handlers;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/track/addressUpdate/handlers/AddressChangeDeclineBottomFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/track/addressUpdate/handlers/e;", "Lin/swiggy/android/track/databinding/d;", "<init>", "()V", "in/swiggy/android/mxn/feature/dineout/entityTile/ui/f", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressChangeDeclineBottomFragment extends BaseBottomSheetDialogFragment<e, in.swiggy.android.track.databinding.d> {
    public final in.swiggy.android.commonapp.navigator.a Z1;
    public final in.swiggy.android.commonapp.navigator.a a2;
    public final in.swiggy.android.commonapp.navigator.a b2;
    public final in.swiggy.android.commonapp.navigator.a c2;
    public final in.swiggy.android.commonapp.navigator.a d2;
    public Function1 e2;
    public in.swiggy.android.commons.utils.a f2;
    public static final /* synthetic */ k[] h2 = {new MutablePropertyReference1Impl(AddressChangeDeclineBottomFragment.class, "apiFailureCase", "getApiFailureCase()Lin/swiggy/android/track/addressUpdate/handlers/APIFailureCase;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, AddressChangeDeclineBottomFragment.class, "orderId", "getOrderId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(AddressChangeDeclineBottomFragment.class, "currentAddressId", "getCurrentAddressId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(AddressChangeDeclineBottomFragment.class, "declineReason", "getDeclineReason()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(AddressChangeDeclineBottomFragment.class, "screenName", "getScreenName()Ljava/lang/String;", 0)};
    public static final in.swiggy.android.mxn.feature.dineout.entityTile.ui.f g2 = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(7);

    public AddressChangeDeclineBottomFragment() {
        super(in.swiggy.android.track.k.fragment_address_change_decline_bottom_sheet, q.a(e.class));
        this.Z1 = new in.swiggy.android.commonapp.navigator.a(28);
        this.a2 = new in.swiggy.android.commonapp.navigator.a(28);
        this.b2 = new in.swiggy.android.commonapp.navigator.a(28);
        this.c2 = new in.swiggy.android.commonapp.navigator.a(28);
        this.d2 = new in.swiggy.android.commonapp.navigator.a(28);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        in.swiggy.android.commons.utils.a aVar = this.f2;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, in.swiggy.android.apputils.c.f(6, ((in.swiggy.android.dependencyconfig.d) aVar).a(), null)));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        Object failure;
        view.getClass();
        super.onViewCreated(view, bundle);
        ((in.swiggy.android.track.databinding.d) D1()).x.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.mvvm.viewmodels.address.e(this, 18), true, -2071949974));
        ((e) E1()).n.observe(getViewLifecycleOwner(), new m(new in.swiggy.android.swiggylynx.webchromeclient.a(this, 11)));
        e eVar = (e) E1();
        APIFailureCase aPIFailureCaseS3 = eVar.S3();
        int i2 = aPIFailureCaseS3 == null ? -1 : d.f66193a[aPIFailureCaseS3.ordinal()];
        String str2 = "impression-half-card-address-update-unsuccessful";
        if (i2 == 1) {
            str = str2;
        } else {
            if (i2 == 2) {
                str2 = "impression-half-card-lottie-api-fail";
            } else if (i2 == 3 || i2 != 4) {
                str = "impression-half-card-address-can-not-change";
            }
            str = str2;
        }
        in.swiggy.android.commonapp.navigator.e eVar2 = eVar.f66199i;
        k[] kVarArr = e.r;
        String str3 = (String) eVar2.getValue(eVar, kVarArr[1]);
        if (str3 == null || StringsKt.T(str3)) {
            str3 = null;
        }
        if (str3 == null) {
            str3 = "-";
        }
        try {
            kotlin.k kVar = Result.b;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("current_address_id", (String) eVar.f66201k.getValue(eVar, kVarArr[3]));
            jSONObject.put("error_subtype", str3);
            failure = JSONObjectInstrumentation.toString(jSONObject);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = "{}";
        }
        String str4 = (String) failure;
        in.swiggy.android.analytics.interfaces.a aVar = eVar.f66194d;
        in.swiggy.android.commonapp.navigator.e eVar3 = eVar.f66202l;
        k[] kVarArr2 = e.r;
        String str5 = (String) eVar3.getValue(eVar, kVarArr2[4]);
        if (str5 == null) {
            str5 = "track_v4";
        }
        String str6 = str5;
        String str7 = (String) eVar.f66198h.getValue(eVar, kVarArr2[0]);
        eVar.f66194d.a(aVar.f(9999, str6, str, str7 == null ? "-" : str7, str4));
    }
}
