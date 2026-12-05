package in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0016\u0010\fR \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\f¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/feature/swiggygoogle/swiggyplacesearch/model/i;", "", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/feature/swiggygoogle/swiggyplacesearch/model/b;", "matched_substrings", "Ljava/util/List;", "getMatched_substrings", "()Ljava/util/List;", "place_id", "b", "Lin/swiggy/android/tejas/feature/swiggygoogle/swiggyplacesearch/model/d;", "structured_formatting", "Lin/swiggy/android/tejas/feature/swiggygoogle/swiggyplacesearch/model/d;", "c", "()Lin/swiggy/android/tejas/feature/swiggygoogle/swiggyplacesearch/model/d;", "Lin/swiggy/android/tejas/feature/swiggygoogle/swiggyplacesearch/model/j;", "terms", "getTerms", "types", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i {

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description;

    @SerializedName("matched_substrings")
    @NotNull
    private final List<b> matched_substrings;

    @SerializedName("place_id")
    private final String place_id;

    @SerializedName("structured_formatting")
    @NotNull
    private final d structured_formatting;

    @SerializedName("terms")
    @NotNull
    private final List<j> terms;

    @SerializedName("types")
    @NotNull
    private final List<String> types;

    public i() {
        EmptyList emptyList = EmptyList.f87280a;
        d dVar = new d(0);
        emptyList.getClass();
        this.description = null;
        this.matched_substrings = emptyList;
        this.place_id = null;
        this.structured_formatting = dVar;
        this.terms = emptyList;
        this.types = emptyList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPlace_id() {
        return this.place_id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final d getStructured_formatting() {
        return this.structured_formatting;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getTypes() {
        return this.types;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.description, iVar.description) && Intrinsics.e(this.matched_substrings, iVar.matched_substrings) && Intrinsics.e(this.place_id, iVar.place_id) && Intrinsics.e(this.structured_formatting, iVar.structured_formatting) && Intrinsics.e(this.terms, iVar.terms) && Intrinsics.e(this.types, iVar.types);
    }

    public final int hashCode() {
        String str = this.description;
        int iD = l.d((str == null ? 0 : str.hashCode()) * 31, 31, this.matched_substrings);
        String str2 = this.place_id;
        return this.types.hashCode() + l.d((this.structured_formatting.hashCode() + ((iD + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31, 31, this.terms);
    }

    public final String toString() {
        String str = this.description;
        List<b> list = this.matched_substrings;
        String str2 = this.place_id;
        d dVar = this.structured_formatting;
        List<j> list2 = this.terms;
        List<String> list3 = this.types;
        StringBuilder sbQ = a1.q("SwiggyPlacesAutoCompleteDataObject(description=", str, ", matched_substrings=", list, ", place_id=");
        sbQ.append(str2);
        sbQ.append(", structured_formatting=");
        sbQ.append(dVar);
        sbQ.append(", terms=");
        sbQ.append(list2);
        sbQ.append(", types=");
        sbQ.append(list3);
        sbQ.append(")");
        return sbQ.toString();
    }
}
