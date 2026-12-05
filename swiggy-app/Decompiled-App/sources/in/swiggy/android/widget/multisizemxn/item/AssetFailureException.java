package in.swiggy.android.widget.multisizemxn.item;

import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/widget/multisizemxn/item/AssetFailureException;", "", "widget-multisize-mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AssetFailureException extends Throwable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75893a;

    public AssetFailureException(String str) {
        super(str);
        this.f75893a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AssetFailureException) && Intrinsics.e(this.f75893a, ((AssetFailureException) obj).f75893a);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f75893a;
    }

    public final int hashCode() {
        return this.f75893a.hashCode();
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return w.D("AssetFailureException(message=", this.f75893a, ")");
    }
}
