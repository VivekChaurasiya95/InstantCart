package in.swiggy.android.tejas.feature.instamart.pathways.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayBackgroundScrollMasthead;", "Ljava/io/Serializable;", "", "textColor", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "scrolledSelectedPathwayColor", "b", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b$b;", "linearGradient", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b$b;", "a", "()Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b$b;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PathwayBackgroundScrollMasthead implements Serializable {

    @SerializedName("linearGradient")
    @NotNull
    private final in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b linearGradient;

    @SerializedName("textColor")
    private final String textColor = in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_TEXT_COLOR;

    @SerializedName("scrolledSelectedPathwayColor")
    private final String scrolledSelectedPathwayColor = in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR;

    public PathwayBackgroundScrollMasthead(in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b) {
        this.linearGradient = c0105b;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b getLinearGradient() {
        return this.linearGradient;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getScrolledSelectedPathwayColor() {
        return this.scrolledSelectedPathwayColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathwayBackgroundScrollMasthead)) {
            return false;
        }
        PathwayBackgroundScrollMasthead pathwayBackgroundScrollMasthead = (PathwayBackgroundScrollMasthead) obj;
        return Intrinsics.e(this.textColor, pathwayBackgroundScrollMasthead.textColor) && Intrinsics.e(this.scrolledSelectedPathwayColor, pathwayBackgroundScrollMasthead.scrolledSelectedPathwayColor) && Intrinsics.e(this.linearGradient, pathwayBackgroundScrollMasthead.linearGradient);
    }

    public final int hashCode() {
        String str = this.textColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scrolledSelectedPathwayColor;
        return this.linearGradient.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.textColor;
        String str2 = this.scrolledSelectedPathwayColor;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b = this.linearGradient;
        StringBuilder sbW = w.w("PathwayBackgroundScrollMasthead(textColor=", str, ", scrolledSelectedPathwayColor=", str2, ", linearGradient=");
        sbW.append(c0105b);
        sbW.append(")");
        return sbW.toString();
    }
}
