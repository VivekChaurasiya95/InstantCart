package in.swiggy.android.activities;

import android.view.View;
import android.view.ViewStub;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29872a;
    public final /* synthetic */ HomeActivity b;

    public /* synthetic */ t(HomeActivity homeActivity, int i2) {
        this.f29872a = i2;
        this.b = homeActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewStub viewStub;
        int i2 = this.f29872a;
        View viewInflate = null;
        HomeActivity homeActivity = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                int i3 = HomeActivity.r2;
                str.getClass();
                try {
                    dagger.a aVar = homeActivity.R;
                    if (aVar != null) {
                        return ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).d(str, "");
                    }
                    Intrinsics.l(PaymentConstants.Category.CONFIG);
                    throw null;
                } catch (Throwable unused) {
                    return null;
                }
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i4 = HomeActivity.r2;
                try {
                    androidx.compose.runtime.internal.b bVar = ((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).Y.y;
                    bVar.getClass();
                    if (bVar.m()) {
                        viewInflate = (View) bVar.f6553c;
                    } else if (zBooleanValue && (viewStub = (ViewStub) bVar.f6552a) != null) {
                        viewInflate = viewStub.inflate();
                    }
                    break;
                } catch (Exception unused2) {
                }
                return viewInflate;
        }
    }
}
