package in.swiggy.android.tejas.feature.home.transformers.pageconfig.productexpiryalert;

import com.swiggy.gandalf.widgets.v2.PopUpWidget;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButtonPosition;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c crossButtonPositionTransformer;

    public a(in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.c cVar) {
        this.crossButtonPositionTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String position;
        String creativeId;
        in.swiggy.android.tejas.feature.home.model.pageconfig.productexpiryalert.a aVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.productexpiryalert.a) obj;
        aVar.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.crossButtonPositionTransformer;
        PopUpWidget.CrossButtonPosition.Companion companion = PopUpWidget.CrossButtonPosition.b;
        in.swiggy.android.tejas.oldapi.models.track.pageconfig.b bVarC = aVar.c();
        if (bVarC == null || (position = bVarC.getPosition()) == null) {
            position = "UNRECOGNIZED";
        }
        Object objTransform = cVar.transform(b.valueOf(companion, position));
        objTransform.getClass();
        CrossButtonPosition crossButtonPosition = (CrossButtonPosition) objTransform;
        in.swiggy.android.tejas.oldapi.models.track.pageconfig.b bVarC2 = aVar.c();
        CrossButton crossButton = new CrossButton(crossButtonPosition, (bVarC2 == null || (creativeId = bVarC2.getCreativeId()) == null) ? "" : creativeId, (PaddingInfo) null, 4, (DefaultConstructorMarker) null);
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarD = aVar.d();
        CTAInfo cTAInfoA = aVar.a();
        cTAInfoA.getClass();
        TextInfo textInfoH = aVar.h();
        textInfoH.getClass();
        String strI = aVar.i();
        String str = strI == null ? "" : strI;
        String strG = aVar.g();
        if (strG == null) {
            strG = "";
        }
        String strB = aVar.b();
        if (strB == null) {
            strB = "";
        }
        Long lE = aVar.e();
        long jLongValue = lE != null ? lE.longValue() : -1L;
        String strJ = aVar.j();
        if (strJ == null) {
            strJ = "";
        }
        return new in.swiggy.android.tejas.oldapi.models.track.pageconfig.e(bVarD, crossButton, cTAInfoA, textInfoH, str, strG, strB, jLongValue, strJ, aVar.f());
    }
}
