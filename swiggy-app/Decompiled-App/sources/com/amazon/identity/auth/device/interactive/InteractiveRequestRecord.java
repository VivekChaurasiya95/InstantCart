package com.amazon.identity.auth.device.interactive;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class InteractiveRequestRecord implements Parcelable {
    public static final Parcelable.Creator<InteractiveRequestRecord> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14822a;
    public final Bundle b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f14823c;

    public class a implements Parcelable.Creator<InteractiveRequestRecord> {
        @Override // android.os.Parcelable.Creator
        public final InteractiveRequestRecord createFromParcel(Parcel parcel) {
            return new InteractiveRequestRecord(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final InteractiveRequestRecord[] newArray(int i2) {
            return new InteractiveRequestRecord[i2];
        }
    }

    public InteractiveRequestRecord(Parcel parcel) {
        this.f14822a = parcel.readString();
        this.b = parcel.readBundle();
        this.f14823c = parcel.readBundle();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || InteractiveRequestRecord.class != obj.getClass()) {
            return false;
        }
        InteractiveRequestRecord interactiveRequestRecord = (InteractiveRequestRecord) obj;
        Bundle bundle = this.f14823c;
        Bundle bundle2 = interactiveRequestRecord.f14823c;
        if (bundle == null) {
            if (bundle2 != null) {
                return false;
            }
        } else if (!bundle.equals(bundle2)) {
            return false;
        }
        Bundle bundle3 = this.b;
        Bundle bundle4 = interactiveRequestRecord.b;
        if (bundle3 == null) {
            if (bundle4 != null) {
                return false;
            }
        } else if (!bundle3.equals(bundle4)) {
            return false;
        }
        String str = this.f14822a;
        String str2 = interactiveRequestRecord.f14822a;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public Bundle getRequestExtras() {
        return this.b;
    }

    public String getRequestId() {
        return this.f14822a;
    }

    public int hashCode() {
        Bundle bundle = this.f14823c;
        int iHashCode = ((bundle == null ? 0 : bundle.hashCode()) + 31) * 31;
        Bundle bundle2 = this.b;
        int iHashCode2 = (iHashCode + (bundle2 == null ? 0 : bundle2.hashCode())) * 31;
        String str = this.f14822a;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" id=");
        sb.append(this.f14822a);
        sb.append(" hasFragment=");
        sb.append(this.f14823c != null);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f14822a);
        parcel.writeBundle(this.b);
        parcel.writeBundle(this.f14823c);
    }

    public InteractiveRequestRecord(String str, Bundle bundle) {
        this.f14822a = str;
        this.b = bundle;
    }
}
