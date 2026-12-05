package com.google.android.gms.maps.model;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.network.interceptors.v;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class MapStyleOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MapStyleOptions> CREATOR = new com.google.android.gms.identity.intents.model.b(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21235a;

    public MapStyleOptions(String str) {
        c0.j(str, "json must not be null");
        this.f21235a = str;
    }

    public static MapStyleOptions a(Context context, int i2) {
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i2);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int i3 = inputStreamOpenRawResource.read(bArr, 0, 1024);
                    if (i3 == -1) {
                        v.g(inputStreamOpenRawResource);
                        v.g(byteArrayOutputStream);
                        return new MapStyleOptions(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                } catch (Throwable th) {
                    v.g(inputStreamOpenRawResource);
                    v.g(byteArrayOutputStream);
                    throw th;
                }
            }
        } catch (IOException e2) {
            throw new Resources.NotFoundException(androidx.activity.a.i(i2, "Failed to read resource ", ComposeSessionReplayConstants.Formats.COLON_SPACE, e2.toString()));
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 2, this.f21235a, false);
        x.f1(iE1, parcel);
    }
}
