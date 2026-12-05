package in.swiggy.android.tejas.commons.feature.dineout.offers.model;

import androidx.activity.a;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OfferTermsAndConditions;", "", EntityTileTextContainer.TITLE, "", "texts", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getTexts", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OfferTermsAndConditions {

    @NotNull
    private final List<String> texts;

    @NotNull
    private final String title;

    public OfferTermsAndConditions(@NotNull String str, @NotNull List<String> list) {
        str.getClass();
        list.getClass();
        this.title = str;
        this.texts = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OfferTermsAndConditions copy$default(OfferTermsAndConditions offerTermsAndConditions, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = offerTermsAndConditions.title;
        }
        if ((i2 & 2) != 0) {
            list = offerTermsAndConditions.texts;
        }
        return offerTermsAndConditions.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<String> component2() {
        return this.texts;
    }

    @NotNull
    public final OfferTermsAndConditions copy(@NotNull String title, @NotNull List<String> texts) {
        title.getClass();
        texts.getClass();
        return new OfferTermsAndConditions(title, texts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferTermsAndConditions)) {
            return false;
        }
        OfferTermsAndConditions offerTermsAndConditions = (OfferTermsAndConditions) other;
        return Intrinsics.e(this.title, offerTermsAndConditions.title) && Intrinsics.e(this.texts, offerTermsAndConditions.texts);
    }

    @NotNull
    public final List<String> getTexts() {
        return this.texts;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.texts.hashCode() + (this.title.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return a.j("OfferTermsAndConditions(title=", this.title, ", texts=", this.texts, ")");
    }
}
