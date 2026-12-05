package in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.model;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/feature/swiggygoogle/swiggyplacesearch/model/d;", "", "", "main_text", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/feature/swiggygoogle/swiggyplacesearch/model/a;", "main_text_matched_substrings", "Ljava/util/List;", "getMain_text_matched_substrings", "()Ljava/util/List;", "secondary_text", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("main_text")
    private final String main_text;

    @SerializedName("main_text_matched_substrings")
    @NotNull
    private final List<a> main_text_matched_substrings;

    @SerializedName("secondary_text")
    private final String secondary_text;

    public d(int i2) {
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        this.main_text = null;
        this.main_text_matched_substrings = emptyList;
        this.secondary_text = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMain_text() {
        return this.main_text;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSecondary_text() {
        return this.secondary_text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.main_text, dVar.main_text) && Intrinsics.e(this.main_text_matched_substrings, dVar.main_text_matched_substrings) && Intrinsics.e(this.secondary_text, dVar.secondary_text);
    }

    public final int hashCode() {
        String str = this.main_text;
        int iD = l.d((str == null ? 0 : str.hashCode()) * 31, 31, this.main_text_matched_substrings);
        String str2 = this.secondary_text;
        return iD + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.main_text;
        List<a> list = this.main_text_matched_substrings;
        return l.v(a1.q("StructuredFormatting(main_text=", str, ", main_text_matched_substrings=", list, ", secondary_text="), this.secondary_text, ")");
    }

    public d() {
        this(0);
    }
}
