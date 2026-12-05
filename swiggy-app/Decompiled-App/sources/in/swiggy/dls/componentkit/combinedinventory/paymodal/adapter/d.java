package in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter;

import androidx.recyclerview.widget.w1;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.t;
import in.swiggy.dls.componentkit.databinding.f0;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends w1 {
    public final f0 u;
    public final /* synthetic */ e v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, f0 f0Var) {
        super(f0Var.f10142e);
        this.v = eVar;
        this.u = f0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final void Q(in.swiggy.dls.componentkit.util.f fVar, int i2, boolean z) {
        ArrayList arrayList;
        TextColor textColor;
        DoTextInfoV2 doTextInfoV2;
        Long l2;
        DlsTextView dlsTextView = this.u.z;
        e eVar = this.v;
        ArrayList arrayList2 = eVar.f80259d;
        if (z) {
            in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.c cVar = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.c) CollectionsKt.W(i2, arrayList2);
            if (cVar != null) {
                arrayList = cVar.b;
            } else {
                arrayList = null;
            }
        } else {
            in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.c cVar2 = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.c) CollectionsKt.W(i2, arrayList2);
            if (cVar2 != null) {
                arrayList = cVar2.f80270d;
            } else {
                arrayList = null;
            }
        }
        in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar = arrayList != null ? (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) CollectionsKt.W(fVar.b, arrayList) : null;
        if ((dVar != null ? dVar.f80273d : null) == null) {
            in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.c cVar3 = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.c) CollectionsKt.W(i2, arrayList2);
            DoTextInfoV2 doTextInfoV3 = cVar3 != null ? cVar3.f80268a : null;
            dlsTextView.setText(doTextInfoV3 != null ? doTextInfoV3.f79601a : null);
            if (doTextInfoV3 == null || (textColor = doTextInfoV3.b) == null) {
                return;
            }
            dlsTextView.setTextColor(textColor);
            return;
        }
        t tVar = dVar.f80273d;
        in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.a aVar = dVar.f80276g;
        boolean z2 = ((tVar == null || (l2 = tVar.b) == null) ? 0L : l2.longValue() * 1000) < System.currentTimeMillis();
        if (tVar != null && tVar.f79684a && z2) {
            doTextInfoV2 = aVar.b;
        } else {
            DoTextInfoV2 doTextInfoV4 = aVar.f80265a;
            q0 q0Var = eVar.f80262g;
            if (q0Var != null) {
                q0Var.invoke(Integer.valueOf(i2));
            }
            doTextInfoV2 = doTextInfoV4;
        }
        String str = doTextInfoV2.f79601a;
        if (str == null || str.length() <= 0) {
            return;
        }
        dlsTextView.setText(str);
        dlsTextView.setTextColor(doTextInfoV2.b);
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
    }
}
