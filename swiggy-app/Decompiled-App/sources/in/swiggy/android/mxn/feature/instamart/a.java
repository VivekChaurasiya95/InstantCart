package in.swiggy.android.mxn.feature.instamart;

import android.view.View;
import com.google.android.exoplayer2.video.s;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59088a;
    public final /* synthetic */ TooltipHighlightFragment b;

    public /* synthetic */ a(TooltipHighlightFragment tooltipHighlightFragment, int i2) {
        this.f59088a = i2;
        this.b = tooltipHighlightFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fS;
        int i2 = this.f59088a;
        TooltipHighlightFragment tooltipHighlightFragment = this.b;
        switch (i2) {
            case 0:
                String str = TooltipHighlightFragment.C0;
                boolean zD1 = tooltipHighlightFragment.D1();
                k kVar = tooltipHighlightFragment.N;
                if (zD1) {
                    if (kVar == null) {
                        Intrinsics.l("resourcesService");
                        throw null;
                    }
                    fS = kVar.s(g.dimen_5dp);
                } else {
                    if (kVar == null) {
                        Intrinsics.l("resourcesService");
                        throw null;
                    }
                    fS = kVar.s(g.dimen_10dp);
                }
                return Float.valueOf(fS);
            case 1:
                return TooltipHighlightFragment.v1(tooltipHighlightFragment);
            case 2:
                return TooltipHighlightFragment.u1(tooltipHighlightFragment);
            default:
                long j2 = tooltipHighlightFragment.Y;
                View view = tooltipHighlightFragment.getView();
                if (view != null) {
                    s sVar = new s(j2, tooltipHighlightFragment, view);
                    tooltipHighlightFragment.Z = view;
                    tooltipHighlightFragment.c0 = sVar;
                    view.post(sVar);
                }
                return Unit.f87273a;
        }
    }
}
