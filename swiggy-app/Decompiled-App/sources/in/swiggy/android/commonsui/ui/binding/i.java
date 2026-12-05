package in.swiggy.android.commonsui.ui.binding;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.recyclerview.widget.v0;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32416a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32417c;

    public /* synthetic */ i(int i2, int i3, int i4) {
        this.f32416a = i4;
        this.b = i2;
        this.f32417c = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f32416a;
        int i3 = this.f32417c;
        int i4 = this.b;
        switch (i2) {
            case 0:
                v0 v0Var = (v0) obj;
                v0Var.getClass();
                v0Var.l(i4, i3);
                return Unit.f87273a;
            case 1:
                v0 v0Var2 = (v0) obj;
                v0Var2.getClass();
                v0Var2.k(i4, i3);
                return Unit.f87273a;
            case 2:
                v0 v0Var3 = (v0) obj;
                v0Var3.getClass();
                v0Var3.f11568a.d(i4, i3, PaymentConstants.PAYLOAD);
                return Unit.f87273a;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue > i4) {
                    iIntValue += i3;
                }
                return Integer.valueOf(iIntValue);
            case 4:
                int iIntValue2 = ((Integer) obj).intValue();
                if (iIntValue2 > i4) {
                    iIntValue2 += i3;
                }
                return Integer.valueOf(iIntValue2);
            case 5:
                in.swiggy.android.menupage.c cVar = (in.swiggy.android.menupage.c) obj;
                cVar.getClass();
                cVar.k(i4, i3);
                return Unit.f87273a;
            case 6:
                in.swiggy.android.menupage.c cVar2 = (in.swiggy.android.menupage.c) obj;
                cVar2.getClass();
                if (cVar2.f56200f == i4) {
                    cVar2.h();
                } else {
                    cVar2.l(i3, i4);
                }
                return Unit.f87273a;
            case 7:
                in.swiggy.android.menupage.c cVar3 = (in.swiggy.android.menupage.c) obj;
                cVar3.getClass();
                cVar3.j(i4, i3);
                return Unit.f87273a;
            default:
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (i4 > i3) {
                    options.inDensity = i4;
                    options.inTargetDensity = i3;
                }
                Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length, options);
                bitmapDecodeByteArray.getClass();
                return new org.jetbrains.compose.resources.e(new androidx.compose.ui.graphics.i(bitmapDecodeByteArray));
        }
    }
}
