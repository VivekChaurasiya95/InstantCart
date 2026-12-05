package com.wibmo.threeds2.sdk.ui;

import android.content.DialogInterface;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final class o implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27271a;
    public final /* synthetic */ a b;

    public /* synthetic */ o(a aVar, int i2) {
        this.f27271a = i2;
        this.b = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) throws JSONException {
        int i3 = this.f27271a;
        a aVar = this.b;
        switch (i3) {
            case 0:
                if (!t.h(aVar)) {
                    com.wibmo.threeds2.sdk.impl.e eVar = a.w;
                    if (eVar != null) {
                        eVar.f27232g.B(a.C0(aVar));
                    }
                    aVar.finish();
                } else {
                    aVar.K0();
                }
                break;
            default:
                if (!t.h(aVar)) {
                    com.wibmo.threeds2.sdk.impl.e eVar2 = a.w;
                    if (eVar2 != null) {
                        eVar2.f27232g.B(a.C0(aVar));
                    }
                    aVar.finish();
                } else {
                    aVar.D0(false);
                }
                break;
        }
    }
}
