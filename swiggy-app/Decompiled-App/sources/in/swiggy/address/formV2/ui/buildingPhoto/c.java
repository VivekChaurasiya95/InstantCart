package in.swiggy.address.formV2.ui.buildingPhoto;

import androidx.compose.runtime.h1;
import in.swiggy.address.formV2.data.ImageSourceType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28147a;
    public final /* synthetic */ in.swiggy.address.formV2.actionHandler.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f28148c;

    public /* synthetic */ c(in.swiggy.address.formV2.actionHandler.b bVar, h1 h1Var, int i2) {
        this.f28147a = i2;
        this.b = bVar;
        this.f28148c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f28147a;
        h1 h1Var = this.f28148c;
        in.swiggy.address.formV2.actionHandler.b bVar = this.b;
        ImageSourceType imageSourceType = (ImageSourceType) obj;
        imageSourceType.getClass();
        switch (i2) {
            case 0:
                h1Var.setValue(Boolean.FALSE);
                bVar.getClass();
                bVar.f27832a.Q3(imageSourceType);
                break;
            default:
                h1Var.setValue(Boolean.FALSE);
                bVar.getClass();
                bVar.f27832a.Q3(imageSourceType);
                break;
        }
        return Unit.f87273a;
    }
}
