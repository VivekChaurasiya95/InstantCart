package com.oplus.flashbacksdk;

import android.os.Bundle;
import android.os.Parcel;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 2})
@Instrumented
final class FlashViewsManager$addViewAction$1 extends Lambda implements Function0<Object> {
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FlashViewsManager$Companion$ViewAction f25078c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashViewsManager$addViewAction$1(m mVar, FlashViewsManager$Companion$ViewAction flashViewsManager$Companion$ViewAction) {
        super(0);
        this.b = mVar;
        this.f25078c = flashViewsManager$Companion$ViewAction;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            Bundle bundle = new Bundle();
            bundle.putParcelable("ViewAction", this.f25078c);
            m mVar = this.b;
            p pVar = mVar.f25088g;
            if (pVar == null) {
                return Integer.valueOf(LogInstrumentation.e("FlashViews", "wtf, service already bind but is a null bind?"));
            }
            l lVar = mVar.f25091j;
            n nVar = (n) pVar;
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.oplus.flashbacksdk.IViewsService");
                if (lVar == null) {
                    lVar = null;
                }
                parcelObtain.writeStrongBinder(lVar);
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
                if (!nVar.f25095a.transact(6, parcelObtain, null, 1)) {
                    int i2 = o.f25096a;
                }
                return Unit.f87273a;
            } finally {
                parcelObtain.recycle();
            }
        } catch (Exception e2) {
            return Integer.valueOf(LogInstrumentation.e("FlashViews", "addViewAction failed for: " + e2));
        }
    }
}
