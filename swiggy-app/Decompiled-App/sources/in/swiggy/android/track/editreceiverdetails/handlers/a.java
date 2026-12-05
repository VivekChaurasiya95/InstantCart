package in.swiggy.android.track.editreceiverdetails.handlers;

import androidx.work.impl.model.p;
import in.swiggy.android.doutils.e;
import in.swiggy.android.track.editreceiverdetails.data.EditReceiverState;
import in.swiggy.android.track.editreceiverdetails.data.FieldUpdateState;
import in.swiggy.android.track.editreceiverdetails.data.HalfCardDismissEntryPoint;
import in.swiggy.android.track.editreceiverdetails.data.TextFieldFocusState;
import in.swiggy.android.track.editreceiverdetails.data.TextFieldUpdate;
import in.swiggy.android.track.editreceiverdetails.viewmodel.b;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f66314a;

    public a(b bVar) {
        bVar.getClass();
        this.f66314a = bVar;
    }

    public final void a(HalfCardDismissEntryPoint halfCardDismissEntryPoint) {
        halfCardDismissEntryPoint.getClass();
        b bVar = this.f66314a;
        bVar.getClass();
        int i2 = in.swiggy.android.track.editreceiverdetails.viewmodel.a.f66346a[halfCardDismissEntryPoint.ordinal()];
        if (i2 == 1) {
            e eVarT3 = bVar.T3();
            String str = bVar.u;
            String strV3 = bVar.V3();
            String str2 = bVar.x;
            e.c(eVarT3, "click-okay-receiver-details-change-fail", str, strV3, str2 != null ? str2 : "track_v4");
        } else if (i2 == 2) {
            e eVarT4 = bVar.T3();
            String str3 = bVar.u;
            String strV4 = bVar.V3();
            String str4 = bVar.x;
            e.c(eVarT4, "click-okay-receiver-details-change-successfull", str3, strV4, str4 != null ? str4 : "track_v4");
        }
        bVar.f66354k.k(EditReceiverState.Dismiss.INSTANCE);
    }

    public final void b(TextFieldFocusState textFieldFocusState) {
        b bVar = this.f66314a;
        q0 q0Var = bVar.r;
        q0 q0Var2 = bVar.q;
        if (textFieldFocusState.getIsFocused()) {
            if (textFieldFocusState instanceof TextFieldFocusState.ReceiverName) {
                e eVarT3 = bVar.T3();
                String str = bVar.u;
                String strV3 = bVar.V3();
                String str2 = bVar.x;
                e.c(eVarT3, "click-receiver-name-ts", str, strV3, str2 != null ? str2 : "track_v4");
                return;
            }
            if (!(textFieldFocusState instanceof TextFieldFocusState.ReceiverPhone)) {
                p.j();
                return;
            }
            e eVarT4 = bVar.T3();
            String str3 = bVar.u;
            String strV4 = bVar.V3();
            String str4 = bVar.x;
            e.c(eVarT4, "click-receiver-number-ts", str3, strV4, str4 != null ? str4 : "track_v4");
            return;
        }
        if (textFieldFocusState instanceof TextFieldFocusState.ReceiverName) {
            in.swiggy.android.widget.list.label.di.a aVarA4 = b.a4(((FieldUpdateState) q0Var2.getValue()).getFieldState().f37691a);
            q0Var2.k(FieldUpdateState.copy$default((FieldUpdateState) q0Var2.getValue(), in.swiggy.android.composer.common.generictextfield.data.a.a(((FieldUpdateState) q0Var2.getValue()).getFieldState(), null, aVarA4, 191), false, 2, null));
            if (((FieldUpdateState) q0Var2.getValue()).isFieldChanged()) {
                e eVarT5 = bVar.T3();
                String str5 = bVar.u;
                String strU3 = b.U3(((FieldUpdateState) q0Var2.getValue()).getFieldState().f37691a, aVarA4);
                String str6 = bVar.x;
                e.d(eVarT5, "filled-receiver-name-ts", str5, strU3, str6 != null ? str6 : "track_v4");
                return;
            }
            return;
        }
        if (textFieldFocusState instanceof TextFieldFocusState.ReceiverPhone) {
            in.swiggy.android.widget.list.label.di.a aVarB4 = b.b4(((FieldUpdateState) q0Var.getValue()).getFieldState().f37691a);
            q0Var.k(FieldUpdateState.copy$default((FieldUpdateState) q0Var.getValue(), in.swiggy.android.composer.common.generictextfield.data.a.a(((FieldUpdateState) q0Var.getValue()).getFieldState(), null, aVarB4, 191), false, 2, null));
            if (((FieldUpdateState) q0Var.getValue()).isFieldChanged()) {
                e eVarT6 = bVar.T3();
                String str7 = bVar.u;
                String strU4 = b.U3(((FieldUpdateState) q0Var.getValue()).getFieldState().f37691a, aVarB4);
                String str8 = bVar.x;
                e.d(eVarT6, "filled-receiver-number-ts", str7, strU4, str8 != null ? str8 : "track_v4");
            }
        }
    }

    public final void c(TextFieldUpdate textFieldUpdate) {
        b bVar = this.f66314a;
        bVar.getClass();
        if (!(textFieldUpdate instanceof TextFieldUpdate.ReceiverName)) {
            if (textFieldUpdate instanceof TextFieldUpdate.ReceiverPhone) {
                String value = ((TextFieldUpdate.ReceiverPhone) textFieldUpdate).getValue();
                in.swiggy.android.widget.list.label.di.a aVarB4 = b.b4(value);
                q0 q0Var = bVar.r;
                q0Var.k(((FieldUpdateState) q0Var.getValue()).copy(in.swiggy.android.composer.common.generictextfield.data.a.a(((FieldUpdateState) q0Var.getValue()).getFieldState(), value, aVarB4, 190), !value.equals(bVar.f66351h)));
                return;
            }
            return;
        }
        String value2 = ((TextFieldUpdate.ReceiverName) textFieldUpdate).getValue();
        q0 q0Var2 = bVar.q;
        String str = ((FieldUpdateState) q0Var2.getValue()).getFieldState().f37691a;
        q0Var2.k(((FieldUpdateState) q0Var2.getValue()).copy(in.swiggy.android.composer.common.generictextfield.data.a.a(((FieldUpdateState) q0Var2.getValue()).getFieldState(), value2, b.a4(value2), 190), !value2.equals(bVar.f66350g)));
        if (str.length() <= 0 || value2.length() != 0) {
            return;
        }
        e eVarT3 = bVar.T3();
        String str2 = bVar.u;
        String strV3 = bVar.V3();
        String str3 = bVar.x;
        if (str3 == null) {
            str3 = "track_v4";
        }
        e.c(eVarT3, "click-coss-button-reciever-name-ts", str2, strV3, str3);
    }
}
