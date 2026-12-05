package in.swiggy.android.tejas.deliveryInstructions;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    private final String edit_context;

    @NotNull
    private final c edit_details;

    @NotNull
    private final String order_id;

    public e(String str, c cVar, String str2) {
        str.getClass();
        this.order_id = str;
        this.edit_details = cVar;
        this.edit_context = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.order_id, eVar.order_id) && Intrinsics.e(this.edit_details, eVar.edit_details) && Intrinsics.e(this.edit_context, eVar.edit_context);
    }

    public final int hashCode() {
        return this.edit_context.hashCode() + ((this.edit_details.hashCode() + (this.order_id.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String str = this.order_id;
        c cVar = this.edit_details;
        String str2 = this.edit_context;
        StringBuilder sb = new StringBuilder("EditOrderRequest(order_id=");
        sb.append(str);
        sb.append(", edit_details=");
        sb.append(cVar);
        sb.append(", edit_context=");
        return l.v(sb, str2, ")");
    }
}
