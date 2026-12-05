package in.swiggy.android.composer.common;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37644a;
    public final /* synthetic */ androidx.compose.ui.graphics.drawscope.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f37645c;

    public /* synthetic */ c(androidx.compose.ui.graphics.drawscope.h hVar, long j2, int i2) {
        this.f37644a = i2;
        this.b = hVar;
        this.f37645c = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f37644a) {
            case 0:
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                androidx.compose.ui.graphics.drawscope.h hVar = this.b;
                androidx.compose.ui.graphics.drawscope.d.I(dVar, this.f37645c, (androidx.compose.ui.geometry.e.c(dVar.h()) / 2.0f) - (hVar.f7089a / 2.0f), 0L, hVar, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
                break;
            default:
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                androidx.compose.ui.graphics.drawscope.h hVar2 = this.b;
                androidx.compose.ui.graphics.drawscope.d.I(dVar2, this.f37645c, (androidx.compose.ui.geometry.e.c(dVar2.h()) / 2.0f) - (hVar2.f7089a / 2.0f), 0L, hVar2, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
                break;
        }
        return Unit.f87273a;
    }
}
