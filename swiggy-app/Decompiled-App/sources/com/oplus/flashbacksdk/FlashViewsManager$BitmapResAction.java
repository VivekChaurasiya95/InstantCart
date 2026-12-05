package com.oplus.flashbacksdk;

import android.graphics.Bitmap;
import android.os.Parcel;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"com/oplus/flashbacksdk/FlashViewsManager$BitmapResAction", "Lcom/oplus/flashbacksdk/FlashViewsManager$Companion$ViewAction;", "CREATOR", "com/oplus/flashbacksdk/a", "FlashBackSdk_release"}, k = 1, mv = {1, 4, 2})
final class FlashViewsManager$BitmapResAction extends FlashViewsManager$Companion$ViewAction {

    @NotNull
    public static final a CREATOR = new a();
    public WeakReference b;

    public final String toString() {
        Bitmap bitmap;
        StringBuilder sb = new StringBuilder("BitmapAction: id=");
        sb.append(this.f25076a);
        sb.append(", bitmap=");
        WeakReference weakReference = this.b;
        sb.append((weakReference == null || (bitmap = (Bitmap) weakReference.get()) == null) ? null : Integer.valueOf(bitmap.getByteCount()));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        Bitmap bitmap;
        parcel.getClass();
        parcel.writeInt(this.f25076a);
        WeakReference weakReference = this.b;
        if (weakReference == null || (bitmap = (Bitmap) weakReference.get()) == null) {
            return;
        }
        bitmap.writeToParcel(parcel, i2);
    }
}
