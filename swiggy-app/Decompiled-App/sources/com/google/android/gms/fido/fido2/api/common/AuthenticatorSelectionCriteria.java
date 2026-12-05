package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class AuthenticatorSelectionCriteria extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorSelectionCriteria> CREATOR = new com.google.android.gms.common.moduleinstall.a(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Attachment f20970a;
    public final Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzay f20971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ResidentKeyRequirement f20972d;

    public AuthenticatorSelectionCriteria(String str, String str2, String str3, Boolean bool) {
        Attachment attachmentFromString;
        if (str == null) {
            attachmentFromString = null;
        } else {
            try {
                attachmentFromString = Attachment.fromString(str);
            } catch (Attachment.UnsupportedAttachmentException | ResidentKeyRequirement.UnsupportedResidentKeyRequirementException | zzax e2) {
                com.google.gson.internal.c.q(e2);
                throw null;
            }
        }
        this.f20970a = attachmentFromString;
        this.b = bool;
        this.f20971c = str2 == null ? null : zzay.zza(str2);
        this.f20972d = str3 == null ? null : ResidentKeyRequirement.fromString(str3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorSelectionCriteria)) {
            return false;
        }
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) obj;
        return j.t(this.f20970a, authenticatorSelectionCriteria.f20970a) && j.t(this.b, authenticatorSelectionCriteria.b) && j.t(this.f20971c, authenticatorSelectionCriteria.f20971c) && j.t(this.f20972d, authenticatorSelectionCriteria.f20972d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20970a, this.b, this.f20971c, this.f20972d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        Attachment attachment = this.f20970a;
        x.Y0(parcel, 2, attachment == null ? null : attachment.toString(), false);
        Boolean bool = this.b;
        if (bool != null) {
            x.d1(parcel, 3, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        zzay zzayVar = this.f20971c;
        x.Y0(parcel, 4, zzayVar == null ? null : zzayVar.toString(), false);
        ResidentKeyRequirement residentKeyRequirement = this.f20972d;
        x.Y0(parcel, 5, residentKeyRequirement != null ? residentKeyRequirement.toString() : null, false);
        x.f1(iE1, parcel);
    }
}
