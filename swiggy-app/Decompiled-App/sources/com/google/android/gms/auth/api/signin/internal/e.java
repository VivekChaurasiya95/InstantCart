package com.google.android.gms.auth.api.signin.internal;

import android.os.IInterface;
import android.os.Parcel;
import androidx.work.impl.model.p;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000authapi.zbb;
import com.google.android.gms.internal.p000authapi.zbc;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends zbb implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20519a;
    public final /* synthetic */ f b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, int i2) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
        this.f20519a = i2;
        this.b = fVar;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    public final boolean zba(int i2, Parcel parcel, Parcel parcel2, int i3) {
        f fVar = this.b;
        int i4 = this.f20519a;
        switch (i2) {
            case 101:
                zbc.zbb(parcel);
                p.k();
                return false;
            case 102:
                Status status = (Status) zbc.zba(parcel, Status.CREATOR);
                zbc.zbb(parcel);
                switch (i4) {
                    case 0:
                        fVar.setResult(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                Status status2 = (Status) zbc.zba(parcel, Status.CREATOR);
                zbc.zbb(parcel);
                switch (i4) {
                    case 1:
                        fVar.setResult(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
