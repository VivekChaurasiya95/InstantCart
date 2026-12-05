package com.oplus.flashbacksdk;

import android.os.Parcel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"com/oplus/flashbacksdk/FlashViewsManager$TextColorAction", "Lcom/oplus/flashbacksdk/FlashViewsManager$Companion$ViewAction;", "CREATOR", "com/oplus/flashbacksdk/e", "FlashBackSdk_release"}, k = 1, mv = {1, 4, 2})
final class FlashViewsManager$TextColorAction extends FlashViewsManager$Companion$ViewAction {

    @NotNull
    public static final e CREATOR = new e();
    public int b;

    public final String toString() {
        return "TextColorAction: id=" + this.f25076a + ", textColor=" + this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.f25076a);
        parcel.writeInt(this.b);
    }
}
