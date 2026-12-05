package in.swiggy.android.mxn.feature.container;

import in.swiggy.android.discovery.usecases.e0;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58444a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f58444a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iQ;
        Padding containerPadding;
        Padding containerPadding2;
        Padding containerPadding3;
        int i2 = this.f58444a;
        float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        f fVar = this.b;
        switch (i2) {
            case 0:
                e0 e0Var = fVar.w;
                if (e0Var != null) {
                    e0Var.invoke();
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.commons.utils.contextservice.c cVarI0 = fVar.I0();
                ContainerStyle style = fVar.f58453j.getStyle();
                if (style != null && (containerPadding = style.getContainerPadding()) != null) {
                    left = containerPadding.getLeft();
                }
                iQ = com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVarI0).f31949a);
                break;
            case 2:
                in.swiggy.android.commons.utils.contextservice.c cVarI1 = fVar.I0();
                ContainerStyle style2 = fVar.f58453j.getStyle();
                if (style2 != null && (containerPadding2 = style2.getContainerPadding()) != null) {
                    left = containerPadding2.getTop();
                }
                iQ = com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVarI1).f31949a);
                break;
            case 3:
                in.swiggy.android.commons.utils.contextservice.c cVarI2 = fVar.I0();
                ContainerStyle style3 = fVar.f58453j.getStyle();
                if (style3 != null && (containerPadding3 = style3.getContainerPadding()) != null) {
                    left = containerPadding3.getRight();
                }
                iQ = com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVarI2).f31949a);
                break;
            case 4:
                iQ = com.google.android.play.core.appupdate.b.Q(180.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar.I0()).f31949a);
                break;
            case 5:
                iQ = com.google.android.play.core.appupdate.b.Q(130.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar.I0()).f31949a);
                break;
            default:
                iQ = com.google.android.play.core.appupdate.b.Q(235.0f, ((in.swiggy.android.commons.utils.contextservice.b) fVar.I0()).f31949a);
                break;
        }
        return Integer.valueOf(iQ);
    }
}
