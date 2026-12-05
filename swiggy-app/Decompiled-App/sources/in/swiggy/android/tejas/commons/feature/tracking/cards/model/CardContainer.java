package in.swiggy.android.tejas.commons.feature.tracking.cards.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001d\u001eB+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardContainer;", "", "type", "", "subtype", "card", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/Card;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/Card;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getSubtype", "setSubtype", "getCard", "()Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/Card;", "setCard", "(Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/Card;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Types", "SubTypes", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CardContainer {

    @SerializedName("data")
    private Card card;

    @SerializedName("subtype")
    private String subtype;

    @SerializedName("type")
    private String type;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardContainer$SubTypes;", "", "<init>", "()V", "SUBTYPE_BASIC", "", "SUBTYPE_MEDIA_IMAGE", "SUBTYPE_MEDIA_VIDEO", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class SubTypes {

        @NotNull
        public static final SubTypes INSTANCE = new SubTypes();

        @NotNull
        public static final String SUBTYPE_BASIC = "basic";

        @NotNull
        public static final String SUBTYPE_MEDIA_IMAGE = "image";

        @NotNull
        public static final String SUBTYPE_MEDIA_VIDEO = "video";

        private SubTypes() {
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardContainer$Types;", "", "<init>", "()V", "TYPE_SMALL", "", "TYPE_DECORATED", "TYPE_LARGE", "TYPE_EXTRA_LARGE", "TYPE_DOUBLE_EXTRA_LARGE", "TYPE_MEDIA_COLLECTION", "TYPE_MEDIA", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Types {

        @NotNull
        public static final Types INSTANCE = new Types();

        @NotNull
        public static final String TYPE_DECORATED = "smallCardV2";

        @NotNull
        public static final String TYPE_DOUBLE_EXTRA_LARGE = "doubleExtraLargeCard";

        @NotNull
        public static final String TYPE_EXTRA_LARGE = "extraLargeCard";

        @NotNull
        public static final String TYPE_LARGE = "largeCard";

        @NotNull
        public static final String TYPE_MEDIA = "mediaCard";

        @NotNull
        public static final String TYPE_MEDIA_COLLECTION = "mediaCollectionCard";

        @NotNull
        public static final String TYPE_SMALL = "smallCard";

        private Types() {
        }
    }

    public /* synthetic */ CardContainer(String str, String str2, Card card, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : card);
    }

    public static /* synthetic */ CardContainer copy$default(CardContainer cardContainer, String str, String str2, Card card, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cardContainer.type;
        }
        if ((i2 & 2) != 0) {
            str2 = cardContainer.subtype;
        }
        if ((i2 & 4) != 0) {
            card = cardContainer.card;
        }
        return cardContainer.copy(str, str2, card);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtype() {
        return this.subtype;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Card getCard() {
        return this.card;
    }

    @NotNull
    public final CardContainer copy(String type, String subtype, Card card) {
        return new CardContainer(type, subtype, card);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardContainer)) {
            return false;
        }
        CardContainer cardContainer = (CardContainer) other;
        return Intrinsics.e(this.type, cardContainer.type) && Intrinsics.e(this.subtype, cardContainer.subtype) && Intrinsics.e(this.card, cardContainer.card);
    }

    public final Card getCard() {
        return this.card;
    }

    public final String getSubtype() {
        return this.subtype;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtype;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Card card = this.card;
        return iHashCode2 + (card != null ? card.hashCode() : 0);
    }

    public final void setCard(Card card) {
        this.card = card;
    }

    public final void setSubtype(String str) {
        this.subtype = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    @NotNull
    public String toString() {
        String str = this.type;
        String str2 = this.subtype;
        Card card = this.card;
        StringBuilder sbW = w.w("CardContainer(type=", str, ", subtype=", str2, ", card=");
        sbW.append(card);
        sbW.append(")");
        return sbW.toString();
    }

    public CardContainer(String str, String str2, Card card) {
        this.type = str;
        this.subtype = str2;
        this.card = card;
    }

    public CardContainer() {
        this(null, null, null, 7, null);
    }
}
