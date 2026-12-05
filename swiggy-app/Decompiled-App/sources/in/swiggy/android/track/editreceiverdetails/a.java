package in.swiggy.android.track.editreceiverdetails;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import com.facebook.appevents.internal.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66309a;
    public final /* synthetic */ EditReceiverDetailsFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f66310c;

    public /* synthetic */ a(EditReceiverDetailsFragment editReceiverDetailsFragment, Ref$ObjectRef ref$ObjectRef, int i2) {
        this.f66309a = i2;
        this.b = editReceiverDetailsFragment;
        this.f66310c = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f66309a;
        Ref$ObjectRef ref$ObjectRef = this.f66310c;
        EditReceiverDetailsFragment editReceiverDetailsFragment = this.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i4 = EditReceiverDetailsFragment.C1;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.commons.utils.a aVar = editReceiverDetailsFragment.A0;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    e.e(in.swiggy.android.apputils.c.h(null, ((in.swiggy.android.dependencyconfig.d) aVar).a(), null, 29), g.d(1206520440, new a(editReceiverDetailsFragment, ref$ObjectRef, i3), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i5 = EditReceiverDetailsFragment.C1;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.track.editreceiverdetails.handlers.a aVar2 = (in.swiggy.android.track.editreceiverdetails.handlers.a) editReceiverDetailsFragment.C0.getF87262a();
                    e0 e0VarD = i.d(((in.swiggy.android.track.editreceiverdetails.viewmodel.b) editReceiverDetailsFragment.v1()).f66354k);
                    e0 e0VarD2 = i.d(((in.swiggy.android.track.editreceiverdetails.viewmodel.b) editReceiverDetailsFragment.v1()).q);
                    e0 e0VarD3 = i.d(((in.swiggy.android.track.editreceiverdetails.viewmodel.b) editReceiverDetailsFragment.v1()).r);
                    e0 e0VarD4 = i.d(((in.swiggy.android.track.editreceiverdetails.viewmodel.b) editReceiverDetailsFragment.v1()).f66355l);
                    e0 e0VarD5 = i.d(((in.swiggy.android.track.editreceiverdetails.viewmodel.b) editReceiverDetailsFragment.v1()).s);
                    e0 e0VarD6 = i.d(((in.swiggy.android.track.editreceiverdetails.viewmodel.b) editReceiverDetailsFragment.v1()).t);
                    String str = (String) ref$ObjectRef.f87429a;
                    boolean zI = i0Var2.i(editReceiverDetailsFragment);
                    Object objU = i0Var2.U();
                    w0 w0Var = l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new b(editReceiverDetailsFragment, 1);
                        i0Var2.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    boolean zI2 = i0Var2.i(editReceiverDetailsFragment);
                    Object objU2 = i0Var2.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new b(editReceiverDetailsFragment, 2);
                        i0Var2.t0(objU2);
                    }
                    in.swiggy.android.track.editreceiverdetails.ui.e.a(aVar2, e0VarD, e0VarD2, e0VarD3, e0VarD4, e0VarD5, e0VarD6, str, function0, (Function0) objU2, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }
}
