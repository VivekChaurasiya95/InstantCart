package in.swiggy.android.feature.appUpdate.data;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\n\u0010\u0005R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0007\u0010\u000e¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/feature/appUpdate/data/a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "illustration", "b", PayUAnalyticsConstant.PA_CT_DATA_PARAM, EntityTileTextContainer.TITLE, "c", "subtitle", "", "Ljava/util/List;", "()Ljava/util/List;", "newSection", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("illustration")
    @NotNull
    private final String illustration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("subtitle")
    @NotNull
    private final String subtitle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("newSection")
    @NotNull
    private final List<String> newSection;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getIllustration() {
        return this.illustration;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getNewSection() {
        return this.newSection;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.illustration, aVar.illustration) && Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.subtitle, aVar.subtitle) && Intrinsics.e(this.newSection, aVar.newSection);
    }

    public final int hashCode() {
        return this.newSection.hashCode() + w.b(w.b(this.illustration.hashCode() * 31, 31, this.title), 31, this.subtitle);
    }

    public final String toString() {
        String str = this.illustration;
        String str2 = this.title;
        return h.q(w.w("AppUpdatePopupData(illustration=", str, ", title=", str2, ", subtitle="), this.subtitle, ", newSection=", this.newSection, ")");
    }
}
