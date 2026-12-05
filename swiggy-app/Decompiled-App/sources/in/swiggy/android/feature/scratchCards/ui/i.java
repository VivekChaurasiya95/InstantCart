package in.swiggy.android.feature.scratchCards.ui;

import android.content.Intent;
import android.net.Uri;
import androidx.activity.d0;
import in.swiggy.android.commons.utils.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50109a;
    public final /* synthetic */ ScratchCardsActivity b;

    public /* synthetic */ i(ScratchCardsActivity scratchCardsActivity, int i2) {
        this.f50109a = i2;
        this.b = scratchCardsActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f50109a) {
            case 0:
                d dVar = (d) obj;
                boolean z = dVar instanceof b;
                ScratchCardsActivity scratchCardsActivity = this.b;
                if (z) {
                    androidx.camera.core.imagecapture.k kVar = scratchCardsActivity.M;
                    if (kVar == null) {
                        Intrinsics.l("scratchCardsService");
                        throw null;
                    }
                    b bVar = (b) dVar;
                    ScratchCardsActivity$observeScratchCardEvents$1$1 scratchCardsActivity$observeScratchCardEvents$1$1 = new ScratchCardsActivity$observeScratchCardEvents$1$1(0, scratchCardsActivity, ScratchCardsActivity.class, "handleScreenDismiss", "handleScreenDismiss()V", 0);
                    ScratchCardsActivity scratchCardsActivity2 = (ScratchCardsActivity) kVar.f1366d;
                    try {
                        kVar.x(bVar.b);
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(bVar.f50103a));
                        intent.addFlags(268435456);
                        if (scratchCardsActivity2.getPackageManager().resolveActivity(intent, 0) != null) {
                            scratchCardsActivity2.startActivity(intent);
                            scratchCardsActivity$observeScratchCardEvents$1$1.invoke();
                        }
                    } catch (Exception e2) {
                        w.l("ScratchCardsActivity", e2);
                    }
                    break;
                } else {
                    if (!(dVar instanceof c)) {
                        int i2 = ScratchCardsActivity.O;
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    androidx.camera.core.imagecapture.k kVar2 = scratchCardsActivity.M;
                    if (kVar2 == null) {
                        Intrinsics.l("scratchCardsService");
                        throw null;
                    }
                    kVar2.x(((c) dVar).f50104a);
                }
                return Unit.f87273a;
            default:
                int i3 = ScratchCardsActivity.O;
                ((d0) obj).getClass();
                this.b.W0();
                return Unit.f87273a;
        }
    }
}
