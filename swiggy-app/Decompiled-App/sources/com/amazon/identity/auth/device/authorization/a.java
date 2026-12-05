package com.amazon.identity.auth.device.authorization;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements AmazonAuthorizationServiceInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f14754a;

    public a(IBinder iBinder) {
        this.f14754a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f14754a;
    }

    @Override // com.amazon.identity.auth.device.authorization.AmazonAuthorizationServiceInterface
    public final Bundle authorize(Bundle bundle, String str, String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(AmazonAuthorizationServiceInterface.DESCRIPTOR);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeString(str);
            parcelObtain.writeStringArray(strArr);
            if (!this.f14754a.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i2 = AmazonAuthorizationServiceInterface.Stub.f14737a;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.amazon.identity.auth.device.authorization.AmazonAuthorizationServiceInterface
    public final Bundle clearAuthorizationState(Bundle bundle, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(AmazonAuthorizationServiceInterface.DESCRIPTOR);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeString(str);
            if (!this.f14754a.transact(3, parcelObtain, parcelObtain2, 0)) {
                int i2 = AmazonAuthorizationServiceInterface.Stub.f14737a;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.amazon.identity.auth.device.authorization.AmazonAuthorizationServiceInterface
    public final Bundle getMetaData() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(AmazonAuthorizationServiceInterface.DESCRIPTOR);
            if (!this.f14754a.transact(5, parcelObtain, parcelObtain2, 0)) {
                int i2 = AmazonAuthorizationServiceInterface.Stub.f14737a;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.amazon.identity.auth.device.authorization.AmazonAuthorizationServiceInterface
    public final Bundle getToken(Bundle bundle, String str, String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(AmazonAuthorizationServiceInterface.DESCRIPTOR);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeString(str);
            parcelObtain.writeStringArray(strArr);
            if (!this.f14754a.transact(2, parcelObtain, parcelObtain2, 0)) {
                int i2 = AmazonAuthorizationServiceInterface.Stub.f14737a;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.amazon.identity.auth.device.authorization.AmazonAuthorizationServiceInterface
    public final Bundle openWorkflow(Bundle bundle, String str, String str2, String str3) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(AmazonAuthorizationServiceInterface.DESCRIPTOR);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            if (!this.f14754a.transact(4, parcelObtain, parcelObtain2, 0)) {
                int i2 = AmazonAuthorizationServiceInterface.Stub.f14737a;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
