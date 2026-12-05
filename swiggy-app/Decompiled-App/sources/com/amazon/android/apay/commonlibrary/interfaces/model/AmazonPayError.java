package com.amazon.android.apay.commonlibrary.interfaces.model;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\u00060\u0001j\u0002`\u00022\u00020\u0003:\u0001\u001aB\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0011H\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonPayError;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Landroid/os/Parcelable;", "errorType", "", "errorMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "throwable", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getErrorMessage", "()Ljava/lang/String;", "getErrorType", "getThrowable", "()Ljava/lang/Throwable;", "describeContents", "", "fromIntent", "intent", "Landroid/content/Intent;", "writeToParcel", "", "out", "Landroid/os/Parcel;", "flags", "CREATOR", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AmazonPayError extends RuntimeException implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f14680a;

    @NotNull
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f14681c;

    /* JADX INFO: renamed from: com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayError$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonPayError$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonPayError;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonPayError;", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion implements Parcelable.Creator<AmazonPayError> {
        @Override // android.os.Parcelable.Creator
        public final AmazonPayError createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            return (string == null || string2 == null) ? new AmazonPayError("", "") : new AmazonPayError(string2, string);
        }

        @Override // android.os.Parcelable.Creator
        public final AmazonPayError[] newArray(int i2) {
            return new AmazonPayError[i2];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmazonPayError(@NotNull String str, @NotNull String str2, Throwable th) {
        super(str2);
        str.getClass();
        str2.getClass();
        this.f14680a = str;
        this.b = str2;
        this.f14681c = th;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final AmazonPayError fromIntent(@NotNull Intent intent) {
        intent.getClass();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            return (AmazonPayError) extras.getParcelable("ERROR");
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: getErrorMessage, reason: from getter */
    public final String getB() {
        return this.b;
    }

    @NotNull
    /* JADX INFO: renamed from: getErrorType, reason: from getter */
    public final String getF14680a() {
        return this.f14680a;
    }

    /* JADX INFO: renamed from: getThrowable, reason: from getter */
    public final Throwable getF14681c() {
        return this.f14681c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int flags) {
        out.getClass();
        out.writeString(this.b);
        out.writeString(this.f14680a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AmazonPayError(@NotNull String str, @NotNull String str2) {
        this(str, str2, null);
        str.getClass();
        str2.getClass();
    }
}
