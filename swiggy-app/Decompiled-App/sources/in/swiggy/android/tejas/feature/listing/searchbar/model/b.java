package in.swiggy.android.tejas.feature.listing.searchbar.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/searchbar/model/b;", "", "", "initialPlaceHolder", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "tokens", "Ljava/util/List;", "c", "()Ljava/util/List;", "staticPlaceholder", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("initialPlaceHolder")
    @NotNull
    private final String initialPlaceHolder;

    @SerializedName("staticPlaceholder")
    @NotNull
    private final String staticPlaceholder;

    @SerializedName("tokens")
    @NotNull
    private final List<String> tokens;

    public b(String str, List list, String str2) {
        str.getClass();
        list.getClass();
        this.initialPlaceHolder = str;
        this.tokens = list;
        this.staticPlaceholder = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getInitialPlaceHolder() {
        return this.initialPlaceHolder;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getStaticPlaceholder() {
        return this.staticPlaceholder;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getTokens() {
        return this.tokens;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.initialPlaceHolder, bVar.initialPlaceHolder) && Intrinsics.e(this.tokens, bVar.tokens) && Intrinsics.e(this.staticPlaceholder, bVar.staticPlaceholder);
    }

    public final int hashCode() {
        return this.staticPlaceholder.hashCode() + l.d(this.initialPlaceHolder.hashCode() * 31, 31, this.tokens);
    }

    public final String toString() {
        String str = this.initialPlaceHolder;
        List<String> list = this.tokens;
        return l.v(a1.q("SearchHintPlaceholderData(initialPlaceHolder=", str, ", tokens=", list, ", staticPlaceholder="), this.staticPlaceholder, ")");
    }

    public b(int i2) {
        this("", EmptyList.f87280a, "");
    }

    public b() {
        this(0);
    }
}
