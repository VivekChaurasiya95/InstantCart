package in.swiggy.android.track.editreceiverdetails.ui;

import androidx.compose.material.b2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.address.formV2.ui.u;
import in.swiggy.android.composer.feature.voiceSearch.ui.f;
import in.swiggy.android.track.editreceiverdetails.data.EditReceiverState;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.e0;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static final void a(in.swiggy.android.track.editreceiverdetails.handlers.a aVar, e0 e0Var, e0 e0Var2, e0 e0Var3, e0 e0Var4, e0 e0Var5, e0 e0Var6, String str, Function0 function0, Function0 function1, m mVar, int i2) {
        aVar.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(569027965);
        int i3 = i2 | (i0Var.g(aVar) ? 4 : 2) | (i0Var.i(e0Var) ? 32 : 16) | (i0Var.i(e0Var2) ? 256 : 128) | (i0Var.i(e0Var3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(e0Var4) ? 16384 : 8192) | (i0Var.i(e0Var5) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(e0Var6) ? 1048576 : 524288) | (i0Var.g(str) ? 8388608 : 4194304) | (i0Var.i(function0) ? 67108864 : 33554432) | (i0Var.i(function1) ? 536870912 : 268435456);
        if (i0Var.Z(i3 & 1, (306783379 & i3) != 306783378)) {
            int i4 = i3 >> 3;
            h1 h1VarD = t.d(e0Var, i0Var, i4 & 14);
            EditReceiverState editReceiverState = (EditReceiverState) h1VarD.getValue();
            if (editReceiverState instanceof EditReceiverState.EditReceiverHalfCardOpen) {
                i0Var.j0(-323172186);
                d.a(aVar, e0Var2, e0Var3, e0Var4, e0Var5, e0Var6, str, null, i0Var, (i3 & 14) | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
                i0Var.s(false);
            } else if (editReceiverState instanceof EditReceiverState.EditReceiverStateError) {
                i0Var.j0(-322676589);
                Object value = h1VarD.getValue();
                value.getClass();
                String reason = ((EditReceiverState.EditReceiverStateError) value).getReason();
                Object value2 = h1VarD.getValue();
                value2.getClass();
                in.swiggy.android.dovoucher.di.a.a(aVar, reason, ((EditReceiverState.EditReceiverStateError) value2).getIllus(), null, i0Var, i3 & 14);
                i0Var.s(false);
            } else if (editReceiverState instanceof EditReceiverState.EditReceiverStateSuccess) {
                i0Var.j0(-322316896);
                g.d(e0Var2, e0Var3, aVar, null, i0Var, ((i3 >> 6) & 126) | ((i3 << 6) & 896));
                i0Var.s(false);
            } else if (editReceiverState instanceof EditReceiverState.ShowPhonePermissionDialog) {
                i0Var.j0(-322019978);
                List listJ = a0.j("Go to settings", "Select Contacts", "Grant permission to Swiggy");
                boolean z = (234881024 & i3) == 67108864;
                Object objU = i0Var.U();
                w0 w0Var = l.f6605a;
                if (z || objU == w0Var) {
                    objU = new b2(18, function0);
                    i0Var.t0(objU);
                }
                Function1 function2 = (Function1) objU;
                boolean z2 = (i3 & 1879048192) == 536870912;
                Object objU2 = i0Var.U();
                if (z2 || objU2 == w0Var) {
                    objU2 = new f(28, function1);
                    i0Var.t0(objU2);
                }
                in.swiggy.android.widget.list.expandable.cta.di.a.b(438, i0Var, null, null, listJ, (Function0) objU2, function2);
                i0Var.s(false);
            } else {
                i0Var.j0(-321464551);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u(aVar, e0Var, e0Var2, e0Var3, e0Var4, e0Var5, e0Var6, str, function0, function1, i2, 1);
        }
    }
}
