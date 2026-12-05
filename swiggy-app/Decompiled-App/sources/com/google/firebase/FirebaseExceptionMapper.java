package com.google.firebase;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseExceptionMapper implements u {
    @Override // com.google.android.gms.common.api.internal.u
    @NonNull
    public final Exception getException(@NonNull Status status) {
        int i2 = status.f20591a;
        int i3 = status.f20591a;
        String strX = status.b;
        if (i2 == 8) {
            if (strX == null) {
                strX = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.x(i3);
            }
            return new FirebaseException(strX);
        }
        if (strX == null) {
            strX = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.x(i3);
        }
        return new FirebaseApiNotAvailableException(strX);
    }
}
