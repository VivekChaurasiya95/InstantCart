package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.common.internal.c0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class COSEAlgorithmIdentifier implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<COSEAlgorithmIdentifier> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f20977a;

    public static class UnsupportedAlgorithmIdentifierException extends Exception {
    }

    public COSEAlgorithmIdentifier(a aVar) {
        c0.i(aVar);
        this.f20977a = aVar;
    }

    public static COSEAlgorithmIdentifier a(int i2) throws UnsupportedAlgorithmIdentifierException {
        a aVar;
        if (i2 != RSAAlgorithm.LEGACY_RS1.getAlgoValue()) {
            for (RSAAlgorithm rSAAlgorithm : RSAAlgorithm.values()) {
                if (rSAAlgorithm.getAlgoValue() == i2) {
                    aVar = rSAAlgorithm;
                }
            }
            for (EC2Algorithm eC2Algorithm : EC2Algorithm.values()) {
                if (eC2Algorithm.getAlgoValue() == i2) {
                    aVar = eC2Algorithm;
                }
            }
            throw new UnsupportedAlgorithmIdentifierException(l.j(i2, "Algorithm with COSE value ", " not supported"));
        }
        aVar = RSAAlgorithm.RS1;
        return new COSEAlgorithmIdentifier(aVar);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof COSEAlgorithmIdentifier) && this.f20977a.getAlgoValue() == ((COSEAlgorithmIdentifier) obj).f20977a.getAlgoValue();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20977a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f20977a.getAlgoValue());
    }
}
