package in.swiggy.android.tejas.feature.dataplatform.model;

import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.tejas.feature.dataplatform.model.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/dataplatform/model/a;", "Lin/swiggy/android/tejas/feature/dataplatform/model/b;", "T", "", "Lin/swiggy/android/tejas/feature/dataplatform/model/c;", "header", "Lin/swiggy/android/tejas/feature/dataplatform/model/c;", "b", "()Lin/swiggy/android/tejas/feature/dataplatform/model/c;", LoggingConstants.THREE_DS_EVENT, "Lin/swiggy/android/tejas/feature/dataplatform/model/b;", "a", "()Lin/swiggy/android/tejas/feature/dataplatform/model/b;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a<T extends b> {

    @SerializedName(LoggingConstants.THREE_DS_EVENT)
    @NotNull
    private final T event;

    @SerializedName("header")
    @NotNull
    private final c header;

    /* JADX WARN: Multi-variable type inference failed */
    public a(c cVar, b bVar) {
        cVar.getClass();
        bVar.getClass();
        this.header = cVar;
        this.event = bVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final c getHeader() {
        return this.header;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.header, aVar.header) && Intrinsics.e(this.event, aVar.event);
    }

    public final int hashCode() {
        return this.event.hashCode() + (this.header.hashCode() * 31);
    }

    public final String toString() {
        return "Message(header=" + this.header + ", event=" + this.event + ")";
    }
}
