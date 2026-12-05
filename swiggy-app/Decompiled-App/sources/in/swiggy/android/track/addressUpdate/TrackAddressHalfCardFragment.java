package in.swiggy.android.track.addressUpdate;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import dagger.android.support.DaggerDialogFragment;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.swiggylynx.plugin.decx_chat.OrderType;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.track.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/track/addressUpdate/TrackAddressHalfCardFragment;", "Ldagger/android/support/DaggerDialogFragment;", "", "<init>", "()V", "in/swiggy/android/mxn_common/helpers/b", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackAddressHalfCardFragment extends DaggerDialogFragment {
    public final in.swiggy.android.commonapp.navigator.a O;
    public final in.swiggy.android.commonapp.navigator.a P;
    public final in.swiggy.android.commonapp.navigator.a Q;
    public final in.swiggy.android.commonapp.navigator.a R;
    public dagger.internal.e S;
    public final Lazy T;
    public Function0 U;
    public Function1 V;
    public Function1 W;
    public final in.swiggy.android.commonapp.navigator.a X;
    public String Y;
    public in.swiggy.android.navigation.a Z;
    public in.swiggy.android.commons.utils.a c0;
    public boolean p0;
    public static final /* synthetic */ kotlin.reflect.k[] C0 = {new MutablePropertyReference1Impl(TrackAddressHalfCardFragment.class, "orderId", "getOrderId()Ljava/lang/String;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, TrackAddressHalfCardFragment.class, "locationBundle", "getLocationBundle()Lin/swiggy/android/swiggylocation/utils/LocationBundle;", 0), new MutablePropertyReference1Impl(TrackAddressHalfCardFragment.class, "deliveryAddress", "getDeliveryAddress()Lin/swiggy/android/tejas/feature/address/model/Address;", 0), new MutablePropertyReference1Impl(TrackAddressHalfCardFragment.class, "distanceLimit", "getDistanceLimit()Ljava/lang/Float;", 0), new MutablePropertyReference1Impl(TrackAddressHalfCardFragment.class, "orderType", "getOrderType()Lin/swiggy/android/swiggylynx/plugin/decx_chat/OrderType;", 0)};
    public static final in.swiggy.android.mxn_common.helpers.b A0 = new in.swiggy.android.mxn_common.helpers.b(6);

    public TrackAddressHalfCardFragment() {
        int i2 = 28;
        this.O = new in.swiggy.android.commonapp.navigator.a(i2);
        this.P = new in.swiggy.android.commonapp.navigator.a(i2);
        this.Q = new in.swiggy.android.commonapp.navigator.a(i2);
        this.R = new in.swiggy.android.commonapp.navigator.a(i2);
        k kVar = new k(this, q.a(l.class), this);
        Lazy lazy = p.f32020a;
        this.T = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) kVar);
        this.X = new in.swiggy.android.commonapp.navigator.a(i2);
        this.Y = "track_v4";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        Bundle extras;
        if (i3 == -1 && i2 == 146) {
            String string = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString(EditReceiverDetailsProcessor.KEY_ADDRESS_ID);
            if (string != null) {
                v1().W3(string, LocationHalfCardAction.ENTER_LOCATION_MANUALLY);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, o.BottomSheetDialogStyle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        l lVarV1 = v1();
        kotlin.reflect.k[] kVarArr = C0;
        int i2 = 0;
        String str = (String) this.O.getValue(this, kVarArr[0]);
        Address addressU1 = u1();
        Float f2 = (Float) this.R.getValue(this, kVarArr[3]);
        float fFloatValue = f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        String str2 = this.Y;
        OrderType orderType = (OrderType) this.X.getValue(this, kVarArr[4]);
        lVarV1.getClass();
        str2.getClass();
        lVarV1.f66213f = str2;
        lVarV1.f66214g = str;
        lVarV1.f66215h = addressU1;
        lVarV1.B = orderType;
        lVarV1.f66217j = fFloatValue;
        lVarV1.f66216i = fFloatValue * 1000.0f;
        lVarV1.u.setValue(in.swiggy.android.composer.feature.poac.ui.event.b.f38124a);
        lVarV1.V3();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new androidx.compose.runtime.internal.f(new g(this, i2), true, -1739393006));
        return composeView;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        boolean z = v1().u.getValue() instanceof in.swiggy.android.composer.feature.poac.ui.event.e;
        if (!this.p0) {
            this.p0 = true;
            Function1 function1 = this.W;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z));
            }
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        try {
            super.onStart();
        } catch (WindowManager.BadTokenException unused) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        } catch (IllegalStateException unused2) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        m mVar = new m(viewLifecycleOwner, this);
        MutableLiveData mutableLiveData = v1().r;
        mutableLiveData.getClass();
        mutableLiveData.observe(viewLifecycleOwner, new in.swiggy.android.commons.utils.m(new in.swiggy.android.swiggylynx.webchromeclient.a(mVar, 8)));
    }

    public final Address u1() {
        return (Address) this.Q.getValue(this, C0[2]);
    }

    public final l v1() {
        return (l) this.T.getF87262a();
    }
}
