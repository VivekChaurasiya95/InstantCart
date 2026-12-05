package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import android.content.Context;
import android.graphics.Rect;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59277a;
    public final /* synthetic */ s b;

    public /* synthetic */ l(s sVar, int i2) {
        this.f59277a = i2;
        this.b = sVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float left;
        float fFloatValue;
        float right;
        Padding paddingA;
        Padding paddingA2;
        Padding paddingA3;
        Padding paddingA4;
        int i2 = this.f59277a;
        s sVar = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) sVar;
                mVar.f59276h.invoke(mVar.f59279j.getId());
                return Unit.f87273a;
            case 1:
                ((m) sVar).onClick();
                return Unit.f87273a;
            default:
                c cVar = (c) sVar;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = cVar.f59232e;
                in.swiggy.android.tejas.feature.home.model.stackedwidget.c cVarB = cVar.f59235h.b();
                d dVarB = cVar.b(cVarB != null ? cVarB.b() : null, "button_background_primary", 2.0f);
                d dVarB2 = cVar.b(cVarB != null ? cVarB.c() : null, "border_secondary", 1.0f);
                float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (cVarB == null || (paddingA4 = cVarB.a()) == null) {
                    left = 0.0f;
                } else {
                    left = paddingA4.getLeft();
                    if (left < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        left = 0.0f;
                    }
                }
                Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a;
                int iQ = com.google.android.play.core.appupdate.b.Q(left, context);
                if (cVarB == null || (paddingA3 = cVarB.a()) == null) {
                    fFloatValue = 8.0f;
                } else {
                    float top = paddingA3.getTop();
                    Float fValueOf = top >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.valueOf(top) : null;
                    if (fValueOf != null) {
                        fFloatValue = fValueOf.floatValue();
                    } else {
                        fFloatValue = 8.0f;
                    }
                }
                int iQ2 = com.google.android.play.core.appupdate.b.Q(fFloatValue, context);
                if (cVarB == null || (paddingA2 = cVarB.a()) == null) {
                    right = 0.0f;
                } else {
                    right = paddingA2.getRight();
                    if (right < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        right = 0.0f;
                    }
                }
                int iQ3 = com.google.android.play.core.appupdate.b.Q(right, context);
                if (cVarB != null && (paddingA = cVarB.a()) != null) {
                    float bottom = paddingA.getBottom();
                    if (bottom >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        f2 = bottom;
                    }
                }
                return new e(dVarB, dVarB2, new Rect(iQ, iQ2, iQ3, com.google.android.play.core.appupdate.b.Q(f2, context)));
        }
    }
}
