package in.swiggy.android.tejas.oldapi.models.order;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class k {

    @SerializedName("help_disabled")
    private boolean mHelpDisabled;

    @SerializedName("reorder_not_allowed")
    private boolean mReorderNotAllowed;

    public final boolean a() {
        return this.mHelpDisabled;
    }

    public final boolean b() {
        return !this.mReorderNotAllowed;
    }

    public final void c(boolean z) {
        this.mHelpDisabled = z;
    }

    public final void d(boolean z) {
        this.mReorderNotAllowed = z;
    }
}
