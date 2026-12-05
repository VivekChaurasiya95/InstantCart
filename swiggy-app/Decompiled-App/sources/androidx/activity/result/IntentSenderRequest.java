package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/activity/result/IntentSenderRequest;", "Landroid/os/Parcelable;", "androidx/activity/result/i", "activity"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"BanParcelableUsage"})
public final class IntentSenderRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new com.google.android.gms.maps.model.j(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentSender f190a;
    public final Intent b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f192d;

    public IntentSenderRequest(IntentSender intentSender, Intent intent, int i2, int i3) {
        intentSender.getClass();
        this.f190a = intentSender;
        this.b = intent;
        this.f191c = i2;
        this.f192d = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Intent getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getF191c() {
        return this.f191c;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getF192d() {
        return this.f192d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final IntentSender getF190a() {
        return this.f190a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeParcelable(this.f190a, i2);
        parcel.writeParcelable(this.b, i2);
        parcel.writeInt(this.f191c);
        parcel.writeInt(this.f192d);
    }
}
