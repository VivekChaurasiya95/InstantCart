package in.swiggy.android.track.deliveryInstructions;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.facebook.appevents.j;
import com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.Instruction;
import com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.InstructionType;
import com.swiggy.pos.service.grpc.v1.DeliveryInstructions;
import dagger.android.support.DaggerDialogFragment;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dagger.b6;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.track.o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/track/deliveryInstructions/DeliveryInstructionsFragment;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DeliveryInstructionsFragment extends DaggerDialogFragment {
    public b6 O;
    public final ViewModelLazy P = new ViewModelLazy(q.a(in.swiggy.android.track.viewmodels.b.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.track.deliveryInstructions.DeliveryInstructionsFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.b.requireActivity().get$viewModelStore();
        }
    }, new in.swiggy.android.searchresults.shimmer.a(this, 18), new Function0<CreationExtras>() { // from class: in.swiggy.android.track.deliveryInstructions.DeliveryInstructionsFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.b.requireActivity().getDefaultViewModelCreationExtras();
        }
    });
    public com.bureau.backendconfig.di.c Q;
    public final Lazy R;
    public in.swiggy.android.navigation.a S;
    public in.swiggy.android.differentialapps.b T;
    public in.swiggy.android.track.v4.repository.e U;
    public final d V;

    public DeliveryInstructionsFragment() {
        g gVar = new g(this, q.a(c.class), this);
        Lazy lazy = p.f32020a;
        this.R = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) gVar);
        this.V = new d(this, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        DeliveryInstructions deliveryInstructions;
        if (this.Q != null && (deliveryInstructions = u1().F) != null) {
            ((in.swiggy.android.track.viewmodels.b) this.P.getF87262a()).f67851l.setValue(deliveryInstructions);
        }
        super.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        String str;
        String str2;
        String str3;
        super.onCreate(bundle);
        setStyle(0, o.DeliveryInstructionDialogStyle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("orderId") : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("addressId") : null;
        DeliveryInstructions deliveryInstructions = (DeliveryInstructions) ((in.swiggy.android.track.viewmodels.b) this.P.getF87262a()).f67851l.getValue();
        if (deliveryInstructions != null) {
            c cVarU1 = u1();
            in.swiggy.android.customisationsheets.analytics.interfaces.a aVar = cVarU1.f66294m;
            ArrayList arrayList = new ArrayList();
            for (Instruction instruction : deliveryInstructions.getInstructions()) {
                if (instruction.getSelected()) {
                    arrayList.add(instruction.getId());
                }
                cVarU1.E.put(instruction.getId(), instruction);
            }
            MutableLiveData mutableLiveData = cVarU1.G;
            ArrayList arrayList2 = new ArrayList();
            for (Instruction instruction2 : deliveryInstructions.getInstructions()) {
                if (!Intrinsics.e(instruction2.getType(), InstructionType.INSTRUCTION_TYPE_REACH.INSTANCE)) {
                    arrayList2.add(new in.swiggy.android.composer.feature.deliveryInstructions.data.e(instruction2.getId(), instruction2.getTitle(), instruction2.getEligible() ? instruction2.getInstruction_summary() : instruction2.getConditional_text(), cVarU1.L3(instruction2.getActive_icon_url_id(), instruction2.getId()), instruction2.getSelected(), instruction2.getEligible(), cVarU1.L3(instruction2.getInactive_icon_url_id(), instruction2.getId())));
                }
            }
            mutableLiveData.setValue(arrayList2);
            MutableLiveData mutableLiveData2 = cVarU1.x;
            Address address = cVarU1.f66289h;
            String voiceDirectionsUri = address != null ? address.getVoiceDirectionsUri() : null;
            boolean z2 = voiceDirectionsUri == null || voiceDirectionsUri.length() == 0;
            boolean z3 = !z2;
            List<Instruction> instructions = deliveryInstructions.getInstructions();
            if (instructions != null) {
                str2 = "";
                str3 = str2;
                String id = str3;
                for (Instruction instruction3 : instructions) {
                    if (Intrinsics.e(instruction3.getType(), InstructionType.INSTRUCTION_TYPE_REACH.INSTANCE)) {
                        id = instruction3.getId();
                        str3 = "4_0_Assets/Delivery_Instructions/deselected.svg";
                        str2 = "4_0_Assets/Delivery_Instructions/selected.svg";
                    }
                }
                str = id;
            } else {
                str = "";
                str2 = str;
                str3 = str2;
            }
            z = true;
            if (!z2) {
                String strM3 = cVarU1.M3();
                aVar.getClass();
                in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f39206a;
                aVar2.a(aVar2.f(9999, "delivery-instruction-screen", "impression-play-voice-instruction", "", strM3));
            }
            mutableLiveData2.setValue(new in.swiggy.android.composer.feature.deliveryInstructions.data.d(cVarU1.L3(str3, str), cVarU1.L3(str2, str), deliveryInstructions.getDirections_to_reach(), z3));
            cVarU1.F = deliveryInstructions;
            cVarU1.f66287f = string;
            cVarU1.f66288g = string2;
            aVar.getClass();
            in.swiggy.android.analytics.interfaces.a aVar3 = aVar.f39206a;
            if (string == null) {
                string = "-";
            }
            aVar3.a(aVar3.f(9999, "delivery-instruction-screen", "delivery-instruction", string, arrayList.toString()));
        } else {
            z = true;
        }
        if (string2 != null) {
            u1().O3(string2);
        }
        int i2 = u1().f66286e.getInt("track_voice_directions_tooltip_visibility_count", 0);
        String string3 = u1().f66286e.getString("show_voice_directions_track_tooltip", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (!j.O(string3 != null ? string3 : "", false) || i2 >= 4) {
            return;
        }
        u1().f66286e.edit().putInt("track_voice_directions_tooltip_visibility_count", i2 + 1).apply();
        c cVarU2 = u1();
        String str4 = (String) cVarU2.t.getF87262a();
        if (str4 == null) {
            str4 = "You can now add\nvoice instructions";
        }
        cVarU2.u = new in.swiggy.android.composer.feature.deliveryInstructions.data.f(z, str4);
        c cVarU3 = u1();
        in.swiggy.android.customisationsheets.analytics.interfaces.a aVar4 = cVarU3.f66294m;
        String strM4 = cVarU3.M3();
        aVar4.getClass();
        in.swiggy.android.analytics.interfaces.a aVar5 = aVar4.f39206a;
        aVar5.a(aVar5.f(9999, "delivery-instruction-screen", "impression-voice-directions-ftux-tool-tip", "", strM4));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        final int i2 = 0;
        u1().o.observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(10, new Function1(this) { // from class: in.swiggy.android.track.deliveryInstructions.e
            public final /* synthetic */ DeliveryInstructionsFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                DeliveryInstructionsFragment deliveryInstructionsFragment = this.b;
                Boolean bool = (Boolean) obj;
                switch (i3) {
                    case 0:
                        if (bool.booleanValue()) {
                            deliveryInstructionsFragment.dismiss();
                        }
                        break;
                    case 1:
                        Address address = deliveryInstructionsFragment.u1().f66289h;
                        if (address != null && bool.booleanValue()) {
                            deliveryInstructionsFragment.v1(true, address);
                        }
                        break;
                    default:
                        Address address2 = deliveryInstructionsFragment.u1().f66289h;
                        if (address2 != null && bool.booleanValue()) {
                            deliveryInstructionsFragment.v1(false, address2);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i3 = 1;
        u1().A.observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(10, new Function1(this) { // from class: in.swiggy.android.track.deliveryInstructions.e
            public final /* synthetic */ DeliveryInstructionsFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                DeliveryInstructionsFragment deliveryInstructionsFragment = this.b;
                Boolean bool = (Boolean) obj;
                switch (i4) {
                    case 0:
                        if (bool.booleanValue()) {
                            deliveryInstructionsFragment.dismiss();
                        }
                        break;
                    case 1:
                        Address address = deliveryInstructionsFragment.u1().f66289h;
                        if (address != null && bool.booleanValue()) {
                            deliveryInstructionsFragment.v1(true, address);
                        }
                        break;
                    default:
                        Address address2 = deliveryInstructionsFragment.u1().f66289h;
                        if (address2 != null && bool.booleanValue()) {
                            deliveryInstructionsFragment.v1(false, address2);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i4 = 2;
        u1().C.observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(10, new Function1(this) { // from class: in.swiggy.android.track.deliveryInstructions.e
            public final /* synthetic */ DeliveryInstructionsFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                DeliveryInstructionsFragment deliveryInstructionsFragment = this.b;
                Boolean bool = (Boolean) obj;
                switch (i5) {
                    case 0:
                        if (bool.booleanValue()) {
                            deliveryInstructionsFragment.dismiss();
                        }
                        break;
                    case 1:
                        Address address = deliveryInstructionsFragment.u1().f66289h;
                        if (address != null && bool.booleanValue()) {
                            deliveryInstructionsFragment.v1(true, address);
                        }
                        break;
                    default:
                        Address address2 = deliveryInstructionsFragment.u1().f66289h;
                        if (address2 != null && bool.booleanValue()) {
                            deliveryInstructionsFragment.v1(false, address2);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new androidx.compose.runtime.internal.f(new d(this, i3), true, -689194262));
        return composeView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        try {
            super.onStart();
            Dialog dialog = getDialog();
            if (dialog == null || (window = dialog.getWindow()) == null) {
                return;
            }
            window.setLayout(-1, -1);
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

    public final c u1() {
        return (c) this.R.getF87262a();
    }

    public final void v1(boolean z, Address address) {
        in.swiggy.android.navigation.a aVar = this.S;
        if (aVar == null) {
            Intrinsics.l("navigation");
            throw null;
        }
        FragmentActivity activity = getActivity();
        activity.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
        String str = u1().f66287f;
        in.swiggy.android.track.v4.repository.e eVar = this.U;
        if (eVar != null) {
            aVar.f(appCompatActivity, address, str, "track", this.V, z, f.f66297a[eVar.b.ordinal()] == 1 ? BusinessLine.Instamart : BusinessLine.Food);
        } else {
            Intrinsics.l("trackOrderRepository");
            throw null;
        }
    }
}
