package in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter;

import android.os.CountDownTimer;
import com.google.android.exoplayer2.ui.g0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.f f80255a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0 f80256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f80257d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.f fVar, b bVar, g0 g0Var, Function0 function0, long j2) {
        super(j2, 1000L);
        this.f80255a = fVar;
        this.b = bVar;
        this.f80256c = g0Var;
        this.f80257d = function0;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        androidx.compose.ui.input.pointer.util.d dVar = (androidx.compose.ui.input.pointer.util.d) this.f80256c.f19410h;
        dVar.getClass();
        in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.f fVar = this.f80255a;
        in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.e eVarE = androidx.compose.ui.input.pointer.util.d.e(fVar);
        if (eVarE != null) {
            this.b.Q(eVarE);
        }
        in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar2 = fVar.f80284e;
        dVar.getClass();
        Function1 function1 = (Function1) dVar.f7586d;
        if (function1 != null) {
            function1.invoke(dVar2);
        }
        Function0 function0 = this.f80257d;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j2) {
        t tVar = this.f80255a.f80281a;
        DoTextInfoV2 doTextInfoV2 = tVar.f79686d.f79683a;
        in.swiggy.dls.componentkit.databinding.g0 g0Var = this.b.u;
        g0Var.z.setTextColor(doTextInfoV2.b);
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 != null) {
            g0Var.z.setTextStyleV2(textStyleV2);
        }
        DlsTextView dlsTextView = g0Var.z;
        ((androidx.compose.ui.input.pointer.util.d) this.f80256c.f19410h).getClass();
        long j3 = j2 / 1000;
        dlsTextView.setText(g.m(j3 / 3600, (j3 % 3600) / 60, j3 % 60, tVar.f79685c));
    }
}
